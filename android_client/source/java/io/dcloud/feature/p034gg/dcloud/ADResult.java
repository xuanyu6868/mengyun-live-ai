package io.dcloud.feature.p034gg.dcloud;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Process;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.android.bindingx.core.internal.BindingXConstants;
import io.dcloud.EntryProxy;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.adapter.util.CanvasHelper;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.feature.p034gg.AolSplashUtil;
import io.dcloud.feature.p034gg.dcloud.ADHandler;
import io.dcloud.feature.p034gg.dcloud.AolFeatureImpl;
import io.dcloud.p038p.C1788b4;
import io.dcloud.p038p.C1826h0;
import io.dcloud.p038p.C1893s0;
import io.dcloud.p038p.C1914v3;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class ADResult {

    /* renamed from: d */
    private String f1017d;
    private C1914v3 handler = (C1914v3) C1893s0.m2671d().m2672a();
    private IAolReceiver[] receivers;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public static class CADReceiver implements IAolReceiver {
        private Context context;

        public CADReceiver(Context context) {
            this.context = context;
        }

        public void checkPromptData(JSONArray jSONArray) throws JSONException {
            try {
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        if (jSONObject != null && jSONObject.length() > 0) {
                            if (jSONObject.optString("action").equals("prompt")) {
                                final String strOptString = jSONObject.optString("onclose");
                                AlertDialog alertDialogCreate = new AlertDialog.Builder(this.context).setTitle(jSONObject.optString(AbsoluteConst.JSON_KEY_TITLE)).setMessage(jSONObject.optString("message")).setCancelable(false).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: io.dcloud.feature.gg.dcloud.ADResult.CADReceiver.2
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public void onClick(DialogInterface dialogInterface, int i2) {
                                        if (strOptString.equals(BindingXConstants.STATE_EXIT)) {
                                            Process.killProcess(Process.myPid());
                                        } else {
                                            dialogInterface.dismiss();
                                        }
                                    }
                                }).create();
                                alertDialogCreate.setCanceledOnTouchOutside(false);
                                alertDialogCreate.show();
                            } else if (jSONObject.optString("action").equals("toast")) {
                                C1826h0 c1826h0 = new C1826h0((Activity) this.context, "");
                                TextView textView = new TextView(this.context);
                                textView.setAutoLinkMask(1);
                                textView.setClickable(true);
                                textView.setText(C1788b4.m1767a(this.context).m1769a(jSONObject.optString("message")));
                                LinearLayout linearLayout = new LinearLayout(this.context);
                                linearLayout.addView(textView);
                                c1826h0.m2042a(linearLayout, textView);
                                c1826h0.setDuration(1);
                                c1826h0.setGravity(80, c1826h0.getXOffset(), c1826h0.getYOffset());
                                int iDip2px = CanvasHelper.dip2px(this.context, 10.0f);
                                int iDip2px2 = CanvasHelper.dip2px(this.context, 8.0f);
                                linearLayout.setPadding(iDip2px, iDip2px2, iDip2px, iDip2px2);
                                GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setCornerRadius(iDip2px2);
                                gradientDrawable.setShape(0);
                                gradientDrawable.setColor(-1308622848);
                                linearLayout.setBackground(gradientDrawable);
                                textView.setGravity(17);
                                textView.setTextColor(Color.parseColor("#ffffffff"));
                                c1826h0.show();
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }

        @Override // io.dcloud.feature.p034gg.dcloud.IAolReceiver
        public void onError(String str, String str2) {
        }

        @Override // io.dcloud.feature.p034gg.dcloud.IAolReceiver
        public void onReceiver(JSONObject jSONObject) {
            final JSONArray jSONArrayOptJSONArray;
            if (!jSONObject.has("data") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) == null || jSONArrayOptJSONArray.length() <= 0) {
                return;
            }
            ((Activity) this.context).runOnUiThread(new Runnable() { // from class: io.dcloud.feature.gg.dcloud.ADResult.CADReceiver.1
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    CADReceiver.this.checkPromptData(jSONArrayOptJSONArray);
                }
            });
        }
    }

    public ADResult(IAolReceiver... iAolReceiverArr) {
        this.receivers = iAolReceiverArr;
    }

    /* renamed from: gd */
    private String m1335gd() {
        IApp iApp = (IApp) EntryProxy.getInstnace().getCoreHandler().dispatchEvent(IMgr.MgrType.AppMgr, 28, BaseInfo.sDefaultBootApp);
        if (iApp != null) {
            Activity activity = iApp.getActivity();
            this.f1017d = new JSONObject(this.handler.m2792b(activity)).toString();
            this.receivers[0] = new ADHandler.ADReceiver(activity);
            this.receivers[1] = new CADReceiver(activity);
            this.receivers[2] = new AolFeatureImpl.AdReceiver(activity, new Object[]{null, null, ""}, iApp.obtainAppId());
        }
        return this.f1017d;
    }

    public void cad(String str) {
        if (this.receivers != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("ret", -1);
                if (iOptInt == 0) {
                    for (IAolReceiver iAolReceiver : this.receivers) {
                        if ((iAolReceiver instanceof CADReceiver) || (iAolReceiver instanceof ADHandler.ADReceiver)) {
                            iAolReceiver.onReceiver(jSONObject);
                        }
                    }
                    return;
                }
                for (IAolReceiver iAolReceiver2 : this.receivers) {
                    if ((iAolReceiver2 instanceof CADReceiver) || (iAolReceiver2 instanceof ADHandler.ADReceiver)) {
                        iAolReceiver2.onError(String.valueOf(iOptInt), jSONObject.optString("desc"));
                    }
                }
            } catch (JSONException e) {
                for (IAolReceiver iAolReceiver3 : this.receivers) {
                    if ((iAolReceiver3 instanceof CADReceiver) || (iAolReceiver3 instanceof ADHandler.ADReceiver)) {
                        iAolReceiver3.onError("Exception", e.getMessage());
                    }
                }
            }
        }
    }

    /* renamed from: dc */
    public void m1336dc(String str, int i, int i2) {
        IAolReceiver[] iAolReceiverArr = this.receivers;
        if (iAolReceiverArr != null) {
            int i3 = 0;
            if (i != 0) {
                int length = iAolReceiverArr.length;
                while (i3 < length) {
                    IAolReceiver iAolReceiver = iAolReceiverArr[i3];
                    if (!(iAolReceiver instanceof CADReceiver)) {
                        iAolReceiver.onError("NotFountDataError", DOMException.MSG_NETWORK_ERROR);
                    }
                    i3++;
                }
                C1914v3 c1914v3 = this.handler;
                if (c1914v3 != null) {
                    c1914v3.m2790a(-5007, DOMException.MSG_NETWORK_ERROR);
                    return;
                }
                return;
            }
            if (i2 != 200) {
                int length2 = iAolReceiverArr.length;
                while (i3 < length2) {
                    IAolReceiver iAolReceiver2 = iAolReceiverArr[i3];
                    if (!(iAolReceiver2 instanceof CADReceiver)) {
                        iAolReceiver2.onError("NotFountDataError", String.valueOf(i2));
                    }
                    i3++;
                }
                C1914v3 c1914v32 = this.handler;
                if (c1914v32 != null) {
                    c1914v32.m2790a(-5007, String.valueOf(i2));
                    return;
                }
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("ret", -1);
                if (iOptInt == 0) {
                    for (IAolReceiver iAolReceiver3 : this.receivers) {
                        if (!(iAolReceiver3 instanceof CADReceiver)) {
                            AolSplashUtil.decodeChannel(jSONObject.optJSONObject("data"));
                            iAolReceiver3.onReceiver(jSONObject);
                        }
                    }
                    C1914v3 c1914v33 = this.handler;
                    if (c1914v33 != null) {
                        c1914v33.m2791a(jSONObject);
                        return;
                    }
                    return;
                }
                for (IAolReceiver iAolReceiver4 : this.receivers) {
                    if (!(iAolReceiver4 instanceof CADReceiver)) {
                        iAolReceiver4.onError(String.valueOf(iOptInt), jSONObject.optString("desc"));
                    }
                }
                C1914v3 c1914v34 = this.handler;
                if (c1914v34 != null) {
                    c1914v34.m2790a(-5007, String.valueOf(iOptInt) + ":" + jSONObject.optString("desc"));
                }
            } catch (Exception e) {
                IAolReceiver[] iAolReceiverArr2 = this.receivers;
                int length3 = iAolReceiverArr2.length;
                while (i3 < length3) {
                    IAolReceiver iAolReceiver5 = iAolReceiverArr2[i3];
                    if (!(iAolReceiver5 instanceof CADReceiver)) {
                        iAolReceiver5.onError("Exception", e.getMessage());
                    }
                    i3++;
                }
                C1914v3 c1914v35 = this.handler;
                if (c1914v35 != null) {
                    c1914v35.m2790a(-5007, e.getMessage());
                }
            }
        }
    }
}
