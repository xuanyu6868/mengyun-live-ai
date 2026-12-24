package io.dcloud.net;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.net.DownloadMgr;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class DownloadJSMgr {
    static final int DELETE = 2;
    static final int SAVE = 1;
    private static DownloadJSMgr mDownloadJSMgr;
    public HashMap<String, AppDownloadInfo> mAppsDownloadTasks;
    AppDownloadInfo curAppSharePref = null;
    Handler mHander = new Handler(Looper.getMainLooper()) { // from class: io.dcloud.net.DownloadJSMgr.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                String[] strArr = (String[]) message.obj;
                String str = strArr[0];
                String str2 = strArr[1];
                String str3 = strArr[2];
                SharedPreferences.Editor editorEdit = DownloadJSMgr.this.getAppTaskList(str).sharePref.edit();
                editorEdit.putString(str2, str3);
                editorEdit.commit();
                return;
            }
            if (i == 2) {
                String[] strArr2 = (String[]) message.obj;
                String str4 = strArr2[0];
                String str5 = strArr2[1];
                SharedPreferences sharedPreferences = DownloadJSMgr.this.getAppTaskList(str4).sharePref;
                if (TextUtils.isEmpty(sharedPreferences.getString(str5, ""))) {
                    return;
                }
                sharedPreferences.edit().remove(str5).commit();
            }
        }
    };

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    class AppDownloadInfo {
        String appid;
        ArrayList<JsDownload> mList;
        SharedPreferences sharePref;

        AppDownloadInfo(Context context, IWebview iWebview, String str) {
            this.mList = null;
            this.appid = str;
            this.sharePref = context.getSharedPreferences(str + JsDownload.DOWNLOAD_NAME, 0);
            this.mList = new ArrayList<>();
            Map<String, ?> all = this.sharePref.getAll();
            if (all != null) {
                Iterator<String> it = all.keySet().iterator();
                ArrayList<JsDownload> arrayList = this.mList;
                while (it.hasNext()) {
                    try {
                        arrayList.add(new JsDownload(DownloadJSMgr.this, iWebview, new JSONObject((String) all.get(it.next()))));
                    } catch (JSONException unused) {
                    }
                }
                this.mList = arrayList;
            }
        }
    }

    private DownloadJSMgr() {
        this.mAppsDownloadTasks = null;
        if (this.mAppsDownloadTasks == null) {
            this.mAppsDownloadTasks = new HashMap<>();
        }
    }

    private JsDownload createDownloadTask(IWebview iWebview, JSONObject jSONObject) {
        return new JsDownload(this, iWebview, jSONObject);
    }

    private void enumerate(IWebview iWebview, String str, String str2, String str3) throws NumberFormatException {
        String strEnumerateArr;
        AppDownloadInfo appTaskList = getAppTaskList(str3);
        try {
            int i = Integer.parseInt(str2);
            if (i == 0 || i == 1 || i == 2 || i == 3 || i == 4 || i == 5) {
                ArrayList<JsDownload> arrayList = new ArrayList<>();
                if (appTaskList != null && !appTaskList.mList.isEmpty()) {
                    int size = appTaskList.mList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        JsDownload jsDownload = appTaskList.mList.get(i2);
                        if (jsDownload.mWebview.obtainApp() == null) {
                            jsDownload.mWebview = iWebview;
                        }
                        if (i == jsDownload.mState) {
                            arrayList.add(jsDownload);
                        }
                    }
                }
                strEnumerateArr = enumerateArr(iWebview, arrayList);
            } else {
                strEnumerateArr = enumerateArr(iWebview, appTaskList.mList);
            }
        } catch (Exception unused) {
            ArrayList<JsDownload> arrayList2 = new ArrayList<>();
            if (appTaskList != null && !appTaskList.mList.isEmpty()) {
                int size2 = appTaskList.mList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    JsDownload jsDownload2 = appTaskList.mList.get(i3);
                    jsDownload2.mWebview = iWebview;
                    if (jsDownload2.mState != 4) {
                        arrayList2.add(jsDownload2);
                    }
                }
            }
            strEnumerateArr = enumerateArr(iWebview, arrayList2);
        }
        Deprecated_JSUtil.execCallback(iWebview, str, strEnumerateArr, JSUtil.f931OK, true, false);
    }

    private String enumerateArr(IWebview iWebview, ArrayList<JsDownload> arrayList) {
        StringBuffer stringBuffer = new StringBuffer(Operators.ARRAY_START_STR);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                JsDownload jsDownload = arrayList.get(i);
                stringBuffer.append(jsDownload.toSaveJSON());
                jsDownload.addRelWebview(iWebview);
                if (i != size - 1) {
                    stringBuffer.append(",");
                }
            }
        }
        stringBuffer.append(Operators.ARRAY_END_STR);
        return stringBuffer.toString();
    }

    private JsDownload findDownloadTask(IWebview iWebview, String str, String str2) {
        AppDownloadInfo appTaskList = getAppTaskList(str);
        if (appTaskList == null) {
            return null;
        }
        int size = appTaskList.mList.size();
        for (int i = 0; i < size; i++) {
            JsDownload jsDownload = appTaskList.mList.get(i);
            if (str2.equals(jsDownload.mUUID)) {
                if (jsDownload.mWebview.obtainApp() == null) {
                    jsDownload.mWebview = iWebview;
                }
                return jsDownload;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AppDownloadInfo getAppTaskList(String str) {
        return this.mAppsDownloadTasks.get(str);
    }

    protected static DownloadJSMgr getInstance() {
        if (mDownloadJSMgr == null) {
            mDownloadJSMgr = new DownloadJSMgr();
        }
        return mDownloadJSMgr;
    }

    private void initAppDownloadList(IWebview iWebview, String str) {
        if (this.mAppsDownloadTasks.containsKey(str)) {
            return;
        }
        this.mAppsDownloadTasks.put(str, new AppDownloadInfo(iWebview.getContext(), iWebview, str));
    }

    private void pushDownloadTask(IWebview iWebview, String str, JsDownload jsDownload) {
        AppDownloadInfo appDownloadInfo = this.mAppsDownloadTasks.get(str);
        if (appDownloadInfo == null) {
            appDownloadInfo = new AppDownloadInfo(iWebview.getContext(), iWebview, str);
            this.mAppsDownloadTasks.put(str, appDownloadInfo);
        }
        appDownloadInfo.mList.add(jsDownload);
    }

    void deleteDownloadTaskInfo(String str, String str2) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = new String[]{str, str2};
        this.mHander.sendMessage(messageObtain);
    }

    public void dispose() {
        Iterator<String> it = this.mAppsDownloadTasks.keySet().iterator();
        while (it.hasNext()) {
            ArrayList<JsDownload> arrayList = getAppTaskList(it.next()).mList;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                JsDownload jsDownload = arrayList.get(i);
                i++;
                jsDownload.saveInDatabase();
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f8 A[Catch: Exception -> 0x0132, TryCatch #0 {Exception -> 0x0132, blocks: (B:3:0x0001, B:4:0x0016, B:6:0x001b, B:8:0x0023, B:10:0x002b, B:12:0x0033, B:13:0x0041, B:15:0x0049, B:17:0x0051, B:48:0x00e7, B:50:0x00f8, B:52:0x0103, B:53:0x0107, B:55:0x010d, B:20:0x005b, B:22:0x0063, B:24:0x0075, B:26:0x007d, B:28:0x0089, B:30:0x0092, B:32:0x009d, B:39:0x00b0, B:38:0x00a8, B:40:0x00b3, B:42:0x00bb, B:44:0x00c7, B:46:0x00df, B:56:0x011b, B:58:0x0123), top: B:63:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String execute(IWebview iWebview, String str, String[] strArr) throws NumberFormatException {
        int i;
        String str2;
        try {
            String strObtainAppId = iWebview.obtainFrameView().obtainApp().obtainAppId();
            initAppDownloadList(iWebview, strObtainAppId);
            switch (str.hashCode()) {
                case -1944579676:
                    if (str.equals("createDownload")) {
                        pushDownloadTask(iWebview, strObtainAppId, createDownloadTask(iWebview, new JSONObject(strArr[0])));
                        break;
                    }
                    break;
                case -934426579:
                    if (str.equals(AbsoluteConst.EVENTS_RESUME)) {
                        JsDownload jsDownloadFindDownloadTask = findDownloadTask(iWebview, strObtainAppId, strArr[0]);
                        jsDownloadFindDownloadTask.start();
                        str2 = strArr[1];
                        if (!TextUtils.isEmpty(str2)) {
                            JSONObject jSONObject = new JSONObject(str2);
                            if (jSONObject.length() > 0) {
                                Iterator<String> itKeys = jSONObject.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    jsDownloadFindDownloadTask.setRequestHeader(next, jSONObject.getString(next));
                                }
                                break;
                            }
                        }
                    }
                    break;
                case 92611376:
                    if (str.equals("abort")) {
                        JsDownload jsDownloadFindDownloadTask2 = findDownloadTask(iWebview, strObtainAppId, strArr[0]);
                        if (!PdrUtil.isEmpty(jsDownloadFindDownloadTask2)) {
                            getAppTaskList(strObtainAppId).mList.remove(jsDownloadFindDownloadTask2);
                            jsDownloadFindDownloadTask2.mPause = true;
                            DownloadMgr.getDownloadMgr().removeTask(jsDownloadFindDownloadTask2.mDownloadNetWork);
                            jsDownloadFindDownloadTask2.abort();
                            break;
                        }
                    }
                    break;
                case 94746189:
                    if (str.equals("clear")) {
                        AppDownloadInfo appTaskList = getAppTaskList(strObtainAppId);
                        int i2 = Integer.parseInt(strArr[0]);
                        if (appTaskList != null) {
                            for (int size = appTaskList.mList.size() - 1; size >= 0; size--) {
                                JsDownload jsDownload = appTaskList.mList.get(size);
                                if (i2 == -1 || i2 == (i = jsDownload.mState) || (i2 == -10000 && i != 4)) {
                                    jsDownload.abort();
                                    appTaskList.mList.remove(size);
                                }
                            }
                            break;
                        }
                    }
                    break;
                case 106440182:
                    if (str.equals("pause")) {
                        JsDownload jsDownloadFindDownloadTask3 = findDownloadTask(iWebview, strObtainAppId, strArr[0]);
                        jsDownloadFindDownloadTask3.mPause = true;
                        DownloadMgr.getDownloadMgr().removeTask(jsDownloadFindDownloadTask3.mDownloadNetWork);
                        break;
                    }
                    break;
                case 109757538:
                    if (str.equals("start")) {
                        JsDownload jsDownloadFindDownloadTask4 = findDownloadTask(iWebview, strObtainAppId, strArr[0]);
                        jsDownloadFindDownloadTask4.start();
                        str2 = strArr[1];
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                    break;
                case 247395940:
                    if (str.equals("enumerate")) {
                        enumerate(iWebview, strArr[0], strArr[1], strObtainAppId);
                        break;
                    }
                    break;
                case 1316768223:
                    if (str.equals("startAll")) {
                        AppDownloadInfo appTaskList2 = getAppTaskList(strObtainAppId);
                        if (appTaskList2.mList != null) {
                            for (int i3 = 0; i3 < appTaskList2.mList.size(); i3++) {
                                appTaskList2.mList.get(i3).start();
                            }
                            break;
                        }
                    }
                    break;
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    void saveDownloadTaskInfo(String str, String str2, String str3) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = new String[]{str, str2, str3};
        this.mHander.sendMessage(messageObtain);
    }
}
