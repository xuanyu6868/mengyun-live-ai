package io.dcloud.feature.p035ui.nativeui;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.TimePicker;
import com.alibaba.android.bindingx.core.internal.BindingXConstants;
import com.dcloud.android.widget.dialog.DCloudAlertDialog;
import com.dcloud.android.widget.toast.ToastCompat;
import com.taobao.weex.common.Constants;
import com.taobao.weex.p022el.parse.Operators;
import com.taobao.weex.p023ui.component.WXBasicComponentType;
import com.taobao.weex.p023ui.module.WXModalUIModule;
import io.dcloud.base.C1271R;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IActivityHandler;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.IFeature;
import io.dcloud.common.DHInterface.IFrameView;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.util.AndroidResources;
import io.dcloud.common.adapter.util.CanvasHelper;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.adapter.util.PlatformUtil;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.constant.DataInterface;
import io.dcloud.common.util.AppRuntime;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.DialogUtil;
import io.dcloud.common.util.JSONUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.RuningAcitvityUtil;
import io.dcloud.feature.nativeObj.photoview.LongClickEventManager;
import io.dcloud.feature.p035ui.nativeui.AlertDialogC1617a;
import io.dcloud.p038p.C1826h0;
import io.src.dcloud.adapter.DCloudAdapterUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class NativeUIFeatureImpl implements IFeature {

    /* renamed from: d */
    int f1278d;

    /* renamed from: e */
    int f1279e;

    /* renamed from: f */
    int f1280f;

    /* renamed from: h */
    int f1282h;

    /* renamed from: i */
    int f1283i;

    /* renamed from: m */
    AbsMgr f1287m;

    /* renamed from: a */
    HashMap f1275a = null;

    /* renamed from: b */
    HashMap f1276b = null;

    /* renamed from: c */
    DatePickerDialog f1277c = null;

    /* renamed from: g */
    TimePickerDialog f1281g = null;

    /* renamed from: j */
    final byte f1284j = 0;

    /* renamed from: k */
    final byte f1285k = 1;

    /* renamed from: l */
    final byte f1286l = 2;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.NativeUIFeatureImpl$a */
    class DialogInterfaceOnClickListenerC1605a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ byte f1288a;

        /* renamed from: b */
        final /* synthetic */ EditText f1289b;

        /* renamed from: c */
        final /* synthetic */ IWebview f1290c;

        /* renamed from: d */
        final /* synthetic */ String f1291d;

        /* renamed from: e */
        final /* synthetic */ int f1292e;

        /* renamed from: f */
        final /* synthetic */ AlertDialog f1293f;

        DialogInterfaceOnClickListenerC1605a(byte b, EditText editText, IWebview iWebview, String str, int i, AlertDialog alertDialog) {
            this.f1288a = b;
            this.f1289b = editText;
            this.f1290c = iWebview;
            this.f1291d = str;
            this.f1292e = i;
            this.f1293f = alertDialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (this.f1288a == 2) {
                String jSONableString = JSONUtil.toJSONableString(this.f1289b.getText().toString());
                Deprecated_JSUtil.execCallback(this.f1290c, this.f1291d, "{index:" + this.f1292e + ",message:" + jSONableString + Operators.BLOCK_END_STR, JSUtil.f931OK, true, false);
            }
            if (this.f1288a == 1) {
                Deprecated_JSUtil.execCallback(this.f1290c, this.f1291d, String.valueOf(this.f1292e), JSUtil.f931OK, true, false);
            }
            this.f1293f.dismiss();
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.NativeUIFeatureImpl$b */
    class DialogInterfaceOnKeyListenerC1606b implements DialogInterface.OnKeyListener {

        /* renamed from: a */
        final /* synthetic */ byte f1295a;

        /* renamed from: b */
        final /* synthetic */ EditText f1296b;

        /* renamed from: c */
        final /* synthetic */ IWebview f1297c;

        /* renamed from: d */
        final /* synthetic */ String f1298d;

        /* renamed from: e */
        final /* synthetic */ AlertDialog f1299e;

        DialogInterfaceOnKeyListenerC1606b(byte b, EditText editText, IWebview iWebview, String str, AlertDialog alertDialog) {
            this.f1295a = b;
            this.f1296b = editText;
            this.f1297c = iWebview;
            this.f1298d = str;
            this.f1299e = alertDialog;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 1 || i != 4) {
                return false;
            }
            if (this.f1295a == 2) {
                String jSONableString = JSONUtil.toJSONableString(this.f1296b.getText().toString());
                Deprecated_JSUtil.execCallback(this.f1297c, this.f1298d, "{index:-1,message:" + jSONableString + Operators.BLOCK_END_STR, JSUtil.f931OK, true, false);
            }
            if (this.f1295a == 1) {
                Deprecated_JSUtil.execCallback(this.f1297c, this.f1298d, String.valueOf(-1), JSUtil.f931OK, true, false);
            }
            this.f1299e.dismiss();
            return true;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.NativeUIFeatureImpl$c */
    class C1607c extends LongClickEventManager.OnLongClickListener {
        C1607c(IWebview iWebview, String str) {
            super(iWebview, str);
        }

        @Override // io.dcloud.feature.nativeObj.photoview.LongClickEventManager.OnLongClickListener
        public void onLongClickListener(JSONObject jSONObject) {
            Deprecated_JSUtil.execCallback(getPwebview(), getCallbackIds(), jSONObject.toString(), JSUtil.f931OK, true, true);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.NativeUIFeatureImpl$d */
    class C1608d implements AlertDialogC1617a.b {

        /* renamed from: a */
        final /* synthetic */ IWebview f1302a;

        /* renamed from: b */
        final /* synthetic */ String f1303b;

        /* renamed from: c */
        final /* synthetic */ String f1304c;

        C1608d(IWebview iWebview, String str, String str2) {
            this.f1302a = iWebview;
            this.f1303b = str;
            this.f1304c = str2;
        }

        @Override // io.dcloud.feature.p035ui.nativeui.AlertDialogC1617a.b
        public void initCancelText(TextView textView) {
        }

        @Override // io.dcloud.feature.p035ui.nativeui.AlertDialogC1617a.b
        public void initTextItem(int i, TextView textView, String str) {
        }

        @Override // io.dcloud.feature.p035ui.nativeui.AlertDialogC1617a.b
        public boolean onDismiss(int i) {
            HashMap map = NativeUIFeatureImpl.this.f1276b;
            if (map == null || !map.containsKey(this.f1304c)) {
                return false;
            }
            NativeUIFeatureImpl.this.f1276b.remove(this.f1304c);
            return false;
        }

        @Override // io.dcloud.feature.p035ui.nativeui.AlertDialogC1617a.b
        public void onItemClick(int i) {
            Deprecated_JSUtil.execCallback(this.f1302a, this.f1303b, "" + i, JSUtil.f931OK, true, false);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.NativeUIFeatureImpl$e */
    class C1609e implements DatePickerDialog.OnDateSetListener {
        C1609e() {
        }

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
            NativeUIFeatureImpl nativeUIFeatureImpl = NativeUIFeatureImpl.this;
            nativeUIFeatureImpl.f1278d = i;
            nativeUIFeatureImpl.f1279e = i2;
            nativeUIFeatureImpl.f1280f = i3;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.NativeUIFeatureImpl$f */
    class DatePickerDialogC1610f extends DatePickerDialog {

        /* renamed from: a */
        int f1307a;

        /* renamed from: b */
        int f1308b;

        /* renamed from: c */
        int f1309c;

        /* renamed from: d */
        final /* synthetic */ int f1310d;

        /* renamed from: e */
        final /* synthetic */ int f1311e;

        /* renamed from: f */
        final /* synthetic */ int f1312f;

        /* renamed from: g */
        final /* synthetic */ boolean f1313g;

        /* renamed from: h */
        final /* synthetic */ IWebview f1314h;

        /* renamed from: i */
        final /* synthetic */ String f1315i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        DatePickerDialogC1610f(Context context, int i, DatePickerDialog.OnDateSetListener onDateSetListener, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, IWebview iWebview, String str) {
            super(context, i, onDateSetListener, i2, i3, i4);
            this.f1310d = i5;
            this.f1311e = i6;
            this.f1312f = i7;
            this.f1313g = z;
            this.f1314h = iWebview;
            this.f1315i = str;
            this.f1307a = i5;
            this.f1308b = i6;
            this.f1309c = i7;
        }

        @Override // android.app.DatePickerDialog, android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            super.onClick(dialogInterface, i);
            if (i == -2) {
                Deprecated_JSUtil.execCallback(this.f1314h, this.f1315i, DOMException.toJSON(-2, DOMException.MSG_USER_CANCEL), JSUtil.ERROR, true, false);
            } else if (i == -1) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
                if (DeviceInfo.sDeviceSdkVer >= 21) {
                    NativeUIFeatureImpl nativeUIFeatureImpl = NativeUIFeatureImpl.this;
                    gregorianCalendar.set(nativeUIFeatureImpl.f1278d, nativeUIFeatureImpl.f1279e, nativeUIFeatureImpl.f1280f, 0, 0, 0);
                } else {
                    gregorianCalendar.set(this.f1307a, this.f1308b, this.f1309c, 0, 0, 0);
                }
                Deprecated_JSUtil.execCallback(this.f1314h, this.f1315i, String.valueOf(gregorianCalendar.getTime().getTime()), JSUtil.f931OK, true, false);
            }
            NativeUIFeatureImpl.this.m1500a();
        }

        @Override // android.app.AlertDialog, android.app.Dialog
        protected void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            getWindow().setSoftInputMode(2);
        }

        @Override // android.app.DatePickerDialog, android.widget.DatePicker.OnDateChangedListener
        public void onDateChanged(DatePicker datePicker, int i, int i2, int i3) {
            this.f1307a = i;
            this.f1308b = i2;
            this.f1309c = i3;
            if (this.f1313g || DeviceInfo.sVersion_release.equals("4.0.3") || DeviceInfo.sVersion_release.equals("4.0.4")) {
                return;
            }
            super.onDateChanged(datePicker, i, i2, i3);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.NativeUIFeatureImpl$g */
    class DialogInterfaceOnDismissListenerC1611g implements DialogInterface.OnDismissListener {

        /* renamed from: a */
        final /* synthetic */ IWebview f1317a;

        /* renamed from: b */
        final /* synthetic */ String f1318b;

        DialogInterfaceOnDismissListenerC1611g(IWebview iWebview, String str) {
            this.f1317a = iWebview;
            this.f1318b = str;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (NativeUIFeatureImpl.this.f1277c != null) {
                Deprecated_JSUtil.execCallback(this.f1317a, this.f1318b, DOMException.toJSON(-2, DOMException.MSG_USER_CANCEL), JSUtil.ERROR, true, false);
                NativeUIFeatureImpl.this.m1500a();
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.NativeUIFeatureImpl$h */
    class C1612h implements TimePickerDialog.OnTimeSetListener {
        C1612h() {
        }

        @Override // android.app.TimePickerDialog.OnTimeSetListener
        public void onTimeSet(TimePicker timePicker, int i, int i2) {
            NativeUIFeatureImpl nativeUIFeatureImpl = NativeUIFeatureImpl.this;
            nativeUIFeatureImpl.f1282h = i;
            nativeUIFeatureImpl.f1283i = i2;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.NativeUIFeatureImpl$i */
    class TimePickerDialogC1613i extends TimePickerDialog {

        /* renamed from: a */
        int f1321a;

        /* renamed from: b */
        int f1322b;

        /* renamed from: c */
        final /* synthetic */ int f1323c;

        /* renamed from: d */
        final /* synthetic */ int f1324d;

        /* renamed from: e */
        final /* synthetic */ boolean f1325e;

        /* renamed from: f */
        final /* synthetic */ IWebview f1326f;

        /* renamed from: g */
        final /* synthetic */ String f1327g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        TimePickerDialogC1613i(Context context, int i, TimePickerDialog.OnTimeSetListener onTimeSetListener, int i2, int i3, boolean z, int i4, int i5, boolean z2, IWebview iWebview, String str) {
            super(context, i, onTimeSetListener, i2, i3, z);
            this.f1323c = i4;
            this.f1324d = i5;
            this.f1325e = z2;
            this.f1326f = iWebview;
            this.f1327g = str;
            this.f1321a = i4;
            this.f1322b = i5;
        }

        @Override // android.app.TimePickerDialog, android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            super.onClick(dialogInterface, i);
            if (i == -2) {
                Deprecated_JSUtil.execCallback(this.f1326f, this.f1327g, DOMException.toJSON(-2, DOMException.MSG_USER_CANCEL), JSUtil.ERROR, true, false);
            } else if (i == -1) {
                Date date = new Date();
                if (DeviceInfo.sDeviceSdkVer >= 21) {
                    date.setHours(NativeUIFeatureImpl.this.f1282h);
                    date.setMinutes(NativeUIFeatureImpl.this.f1283i);
                } else {
                    date.setHours(this.f1321a);
                    date.setMinutes(this.f1322b);
                }
                Deprecated_JSUtil.execCallback(this.f1326f, this.f1327g, String.valueOf(date.getTime()), JSUtil.f931OK, true, false);
            }
            NativeUIFeatureImpl.this.m1511b();
        }

        @Override // android.app.AlertDialog, android.app.Dialog
        protected void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            getWindow().setSoftInputMode(2);
        }

        @Override // android.app.TimePickerDialog, android.widget.TimePicker.OnTimeChangedListener
        public void onTimeChanged(TimePicker timePicker, int i, int i2) {
            this.f1321a = i;
            this.f1322b = i2;
            if (this.f1325e) {
                return;
            }
            setTitle(i + ":" + i2);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.NativeUIFeatureImpl$j */
    class DialogInterfaceOnDismissListenerC1614j implements DialogInterface.OnDismissListener {

        /* renamed from: a */
        final /* synthetic */ IWebview f1329a;

        /* renamed from: b */
        final /* synthetic */ String f1330b;

        DialogInterfaceOnDismissListenerC1614j(IWebview iWebview, String str) {
            this.f1329a = iWebview;
            this.f1330b = str;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (NativeUIFeatureImpl.this.f1281g != null) {
                Deprecated_JSUtil.execCallback(this.f1329a, this.f1330b, DOMException.toJSON(-2, DOMException.MSG_USER_CANCEL), JSUtil.ERROR, true, false);
                NativeUIFeatureImpl.this.m1511b();
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.NativeUIFeatureImpl$k */
    class DialogInterfaceOnClickListenerC1615k implements DialogInterface.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ AlertDialog f1332a;

        /* renamed from: b */
        final /* synthetic */ IWebview f1333b;

        /* renamed from: c */
        final /* synthetic */ String f1334c;

        DialogInterfaceOnClickListenerC1615k(AlertDialog alertDialog, IWebview iWebview, String str) {
            this.f1332a = alertDialog;
            this.f1333b = iWebview;
            this.f1334c = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.f1332a.dismiss();
            Deprecated_JSUtil.execCallback(this.f1333b, this.f1334c, "{index:0}", JSUtil.f931OK, true, false);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.NativeUIFeatureImpl$l */
    class DialogInterfaceOnKeyListenerC1616l implements DialogInterface.OnKeyListener {

        /* renamed from: a */
        final /* synthetic */ AlertDialog f1336a;

        /* renamed from: b */
        final /* synthetic */ IWebview f1337b;

        /* renamed from: c */
        final /* synthetic */ String f1338c;

        DialogInterfaceOnKeyListenerC1616l(AlertDialog alertDialog, IWebview iWebview, String str) {
            this.f1336a = alertDialog;
            this.f1337b = iWebview;
            this.f1338c = str;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 1 || i != 4) {
                return false;
            }
            this.f1336a.dismiss();
            Deprecated_JSUtil.execCallback(this.f1337b, this.f1338c, "{index:-1}", JSUtil.f931OK, true, false);
            return true;
        }
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void dispose(String str) {
        if (PdrUtil.isEmpty(str)) {
            this.f1287m = null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    @Override // io.dcloud.common.DHInterface.IFeature
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String execute(IWebview iWebview, String str, String[] strArr) throws Throwable {
        char c;
        IActivityHandler iActivityHandler;
        String strOptString;
        C1618b c1618b;
        String[] strArr2;
        IActivityHandler iActivityHandler2;
        NativeUIFeatureImpl nativeUIFeatureImpl;
        boolean z;
        AlertDialogC1617a alertDialogC1617a;
        NativeUIFeatureImpl nativeUIFeatureImpl2;
        String string;
        String string2;
        Object obj;
        String[] strArr3;
        C1618b c1618b2;
        IApp iAppObtainApp = iWebview.obtainApp();
        int i = 0;
        String str2 = strArr.length >= 1 ? strArr[0] : null;
        JSONArray jSONArrayCreateJSONArray = strArr.length >= 2 ? JSONUtil.createJSONArray(strArr[1]) : null;
        str.getClass();
        str.hashCode();
        switch (str.hashCode()) {
            case -2071870705:
                if (str.equals("closeToast")) {
                    c = 0;
                    break;
                } else {
                    c = 65535;
                    break;
                }
            case -1774127679:
                if (str.equals("hideMenu")) {
                    c = 1;
                    break;
                }
                break;
            case -1771264837:
                if (str.equals("setUiStyle")) {
                    c = 2;
                    break;
                }
                break;
            case -1727401845:
                if (str.equals("closePreviewImage")) {
                    c = 3;
                    break;
                }
                break;
            case -1383206285:
                if (str.equals("previewImage")) {
                    c = 4;
                    break;
                }
                break;
            case -1055312317:
                if (str.equals("WaitingView_setTitle")) {
                    c = 5;
                    break;
                }
                break;
            case -979805852:
                if (str.equals("prompt")) {
                    c = 6;
                    break;
                }
                break;
            case -739906705:
                if (str.equals("pickDate")) {
                    c = 7;
                    break;
                }
                break;
            case -739422578:
                if (str.equals("pickTime")) {
                    c = '\b';
                    break;
                }
                break;
            case -339042820:
                if (str.equals("showMenu")) {
                    c = '\t';
                    break;
                }
                break;
            case -228775627:
                if (str.equals("closeWaiting")) {
                    c = '\n';
                    break;
                }
                break;
            case -160355144:
                if (str.equals("getTitlebarHeight")) {
                    c = 11;
                    break;
                }
                break;
            case -92053387:
                if (str.equals("setTitlebarVisible")) {
                    c = '\f';
                    break;
                }
                break;
            case -49471494:
                if (str.equals("_NativeObj_close")) {
                    c = '\r';
                    break;
                }
                break;
            case 92899676:
                if (str.equals("alert")) {
                    c = 14;
                    break;
                }
                break;
            case 110532135:
                if (str.equals("toast")) {
                    c = 15;
                    break;
                }
                break;
            case 235955885:
                if (str.equals("isTitlebarVisible")) {
                    c = 16;
                    break;
                }
                break;
            case 951117504:
                if (str.equals("confirm")) {
                    c = 17;
                    break;
                }
                break;
            case 988815851:
                if (str.equals("WaitingView_close")) {
                    c = 18;
                    break;
                }
                break;
            case 1572298953:
                if (str.equals("actionSheet")) {
                    c = 19;
                    break;
                }
                break;
            case 2141060722:
                if (str.equals("WaitingView")) {
                    c = 20;
                    break;
                }
                break;
        }
        String str3 = null;
        switch (c) {
            case 0:
                C1826h0.m2041a(iAppObtainApp.obtainAppId());
                break;
            case 1:
                PlatformUtil.invokeMethod("io.dcloud.appstream.actionbar.StreamAppActionBarUtil", "hideMenu", null, new Class[]{Activity.class, String.class}, new Object[]{iWebview.getActivity(), iWebview.obtainApp().obtainAppId()});
                if (iWebview.getActivity() != null && (iActivityHandler = DCloudAdapterUtil.getIActivityHandler(iWebview.getActivity())) != null) {
                    iActivityHandler.sideBarHideMenu();
                    break;
                }
                break;
            case 2:
                AppRuntime.setAppDarkMode(iWebview.getActivity(), iWebview, strArr[0]);
                break;
            case 3:
                Activity activity = RuningAcitvityUtil.getActivity("io.dcloud.feature.nativeObj.photoview.PhotoActivity");
                if (activity != null) {
                    activity.onBackPressed();
                    break;
                } else {
                    str3 = null;
                    break;
                }
            case 4:
                JSONArray jSONArray = JSONUtil.getJSONArray(jSONArrayCreateJSONArray, 0);
                JSONObject jSONObject = JSONUtil.getJSONObject(jSONArrayCreateJSONArray, 1);
                if (jSONArray != null) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        try {
                            String string3 = jSONArray.getString(i2);
                            arrayList.add((PdrUtil.isNetPath(string3) || PdrUtil.isBase64ImagePath(string3)) ? string3 : iWebview.obtainApp().convert2AbsFullPath(iWebview.obtainFullUrl(), string3));
                            arrayList2.add(string3);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                    Intent intent = new Intent();
                    intent.setClassName(iAppObtainApp.getActivity().getPackageName(), "io.dcloud.feature.nativeObj.photoview.PhotoActivity");
                    intent.putExtra("image_urlList", arrayList);
                    intent.putExtra("original_image_urlArray", arrayList2);
                    if (jSONObject != null) {
                        intent.putExtra("image_current_index", jSONObject.optInt("current", 0));
                        if (jSONObject.has("background")) {
                            intent.putExtra("image_backgroud_color", PdrUtil.stringToColor(jSONObject.optString("background")));
                        }
                        if (jSONObject.has("loop")) {
                            intent.putExtra("image_loop", jSONObject.optBoolean("loop"));
                        }
                        if (jSONObject.has(WXBasicComponentType.INDICATOR)) {
                            intent.putExtra("image_indicator", jSONObject.optString(WXBasicComponentType.INDICATOR));
                        }
                    }
                    intent.putExtra("image_photo", true);
                    if (jSONArrayCreateJSONArray != null && jSONArrayCreateJSONArray.length() > 2 && (strOptString = jSONArrayCreateJSONArray.optString(2)) != null) {
                        intent.putExtra("preview_callback", strOptString);
                        LongClickEventManager.getInstance().addOnlongClickListener(strOptString, new C1607c(iWebview, strOptString));
                    }
                    intent.putExtra("screen_orientation", iAppObtainApp.getRequestedOrientation());
                    iAppObtainApp.getActivity().startActivity(intent);
                    iAppObtainApp.getActivity().overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                    break;
                }
                break;
            case 5:
                HashMap map = this.f1275a;
                if (map != null && (c1618b = (C1618b) map.get(str2)) != null) {
                    c1618b.m1558b(JSONUtil.getString(jSONArrayCreateJSONArray, 0));
                    break;
                }
                break;
            case 6:
                String string4 = JSONUtil.getString(jSONArrayCreateJSONArray, 0);
                String string5 = JSONUtil.getString(jSONArrayCreateJSONArray, 1);
                String string6 = JSONUtil.getString(jSONArrayCreateJSONArray, 2);
                String string7 = JSONUtil.getString(jSONArrayCreateJSONArray, 3);
                JSONArray jSONArray2 = JSONUtil.getJSONArray(jSONArrayCreateJSONArray, 4);
                if (jSONArray2 != null) {
                    int length = jSONArray2.length();
                    strArr2 = new String[length];
                    while (i < length) {
                        strArr2[i] = JSONUtil.getString(jSONArray2, i);
                        i++;
                    }
                } else {
                    strArr2 = null;
                }
                m1501a((byte) 2, string6, null, string4, strArr2, string7, iWebview, string5);
                break;
            case 7:
                m1506a(iWebview, JSONUtil.getString(jSONArrayCreateJSONArray, 0), JSONUtil.getJSONObject(jSONArrayCreateJSONArray, 1));
                break;
            case '\b':
                m1512b(iWebview, JSONUtil.getString(jSONArrayCreateJSONArray, 0), JSONUtil.getJSONObject(jSONArrayCreateJSONArray, 1));
                break;
            case '\t':
                PlatformUtil.invokeMethod("io.dcloud.appstream.actionbar.StreamAppActionBarUtil", "showMenu", null, new Class[]{Activity.class, String.class, String.class, String.class, IWebview.class, String.class}, new Object[]{iWebview.getActivity(), iWebview.obtainApp().obtainAppId(), JSONUtil.getString(jSONArrayCreateJSONArray, 0), JSONUtil.getString(jSONArrayCreateJSONArray, 1), iWebview, JSONUtil.getString(jSONArrayCreateJSONArray, 2)});
                if (iWebview.getActivity() != null && (iActivityHandler2 = DCloudAdapterUtil.getIActivityHandler(iWebview.getActivity())) != null) {
                    iActivityHandler2.sideBarShowMenu(JSONUtil.getString(jSONArrayCreateJSONArray, 0), JSONUtil.getString(jSONArrayCreateJSONArray, 1), iWebview, JSONUtil.getString(jSONArrayCreateJSONArray, 2));
                    break;
                } else {
                    break;
                }
                break;
            case '\n':
                nativeUIFeatureImpl = this;
                HashMap map2 = nativeUIFeatureImpl.f1275a;
                if (map2 != null) {
                    Iterator it = map2.values().iterator();
                    while (it.hasNext()) {
                        ((C1618b) it.next()).m1557a();
                    }
                    nativeUIFeatureImpl.f1275a.clear();
                    break;
                }
                break;
            case 11:
                Object objInvokeMethod = PlatformUtil.invokeMethod("io.dcloud.appstream.actionbar.StreamAppActionBarUtil", "getTitlebarHeight", null, new Class[]{Activity.class}, new Object[]{iWebview.getActivity()});
                break;
            case '\f':
                try {
                    z = jSONArrayCreateJSONArray.getBoolean(0);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    z = true;
                }
                PlatformUtil.invokeMethod("io.dcloud.appstream.actionbar.StreamAppActionBarUtil", "setTitlebarVisible", null, new Class[]{Activity.class, String.class, Boolean.TYPE}, new Object[]{iWebview.getActivity(), iWebview.obtainApp().obtainAppId(), Boolean.valueOf(z)});
                break;
            case '\r':
                nativeUIFeatureImpl = this;
                HashMap map3 = nativeUIFeatureImpl.f1276b;
                if (map3 != null && (alertDialogC1617a = (AlertDialogC1617a) map3.remove(str2)) != null) {
                    alertDialogC1617a.m1531a(-1);
                    alertDialogC1617a.f1341b.onItemClick(-1);
                    break;
                }
                break;
            case 14:
                m1501a((byte) 0, JSONUtil.getString(jSONArrayCreateJSONArray, 2), null, JSONUtil.getString(jSONArrayCreateJSONArray, 0), new String[]{JSONUtil.getString(jSONArrayCreateJSONArray, 3)}, null, iWebview, JSONUtil.getString(jSONArrayCreateJSONArray, 1));
                break;
            case 15:
                m1505a(iAppObtainApp, iWebview, JSONUtil.getString(jSONArrayCreateJSONArray, 0), JSONUtil.getJSONObject(jSONArrayCreateJSONArray, 1));
                break;
            case 16:
                Object objInvokeMethod2 = PlatformUtil.invokeMethod("io.dcloud.appstream.actionbar.StreamAppActionBarUtil", "isTitlebarVisible", null, new Class[]{Activity.class, String.class}, new Object[]{iWebview.getActivity(), iWebview.obtainApp().obtainAppId()});
                break;
            case 17:
                nativeUIFeatureImpl2 = this;
                try {
                    string = JSONUtil.getString(jSONArrayCreateJSONArray, 0);
                    string2 = JSONUtil.getString(jSONArrayCreateJSONArray, 1);
                    obj = jSONArrayCreateJSONArray.get(2);
                } catch (JSONException e3) {
                    e = e3;
                }
                try {
                    if (obj instanceof JSONObject) {
                        nativeUIFeatureImpl2.m1503a((byte) 1, string, (JSONObject) obj, iWebview, string2);
                        break;
                    } else if (obj instanceof String) {
                        String str4 = (String) obj;
                        JSONArray jSONArray3 = JSONUtil.getJSONArray(jSONArrayCreateJSONArray, 3);
                        if (jSONArray3 != null) {
                            int length2 = jSONArray3.length();
                            String[] strArr4 = new String[length2];
                            while (i < length2) {
                                strArr4[i] = JSONUtil.getString(jSONArray3, i);
                                i++;
                            }
                            strArr3 = strArr4;
                        } else {
                            strArr3 = null;
                        }
                        m1501a((byte) 1, str4, null, string, strArr3, null, iWebview, string2);
                        break;
                    } else {
                        nativeUIFeatureImpl2 = this;
                        nativeUIFeatureImpl2.m1501a((byte) 1, null, null, string, null, null, iWebview, string2);
                        break;
                    }
                } catch (JSONException e4) {
                    e = e4;
                    nativeUIFeatureImpl2 = this;
                    e.printStackTrace();
                    return str3;
                }
            case 18:
                nativeUIFeatureImpl2 = this;
                HashMap map4 = nativeUIFeatureImpl2.f1275a;
                if (map4 != null && (c1618b2 = (C1618b) map4.remove(str2)) != null) {
                    c1618b2.m1557a();
                    break;
                }
                break;
            case 19:
                nativeUIFeatureImpl2 = this;
                String string8 = JSONUtil.getString(jSONArrayCreateJSONArray, 2);
                AlertDialogC1617a alertDialogC1617aM1499a = nativeUIFeatureImpl2.m1499a(string8, JSONUtil.getJSONObject(jSONArrayCreateJSONArray, 0), JSONUtil.getString(jSONArrayCreateJSONArray, 1), iWebview);
                if (!PdrUtil.isEmpty(string8) && !PdrUtil.isEmpty(alertDialogC1617aM1499a)) {
                    if (nativeUIFeatureImpl2.f1276b == null) {
                        nativeUIFeatureImpl2.f1276b = new HashMap();
                    }
                    nativeUIFeatureImpl2.f1276b.put(string8, alertDialogC1617aM1499a);
                    break;
                }
                break;
            case 20:
                String string9 = JSONUtil.getString(jSONArrayCreateJSONArray, 0);
                JSONObject jSONObject2 = JSONUtil.getJSONObject(jSONArrayCreateJSONArray, 1);
                String string10 = JSONUtil.getString(jSONArrayCreateJSONArray, 2);
                Activity topRuningActivity = RuningAcitvityUtil.getTopRuningActivity(iWebview.getActivity());
                if (!topRuningActivity.isDestroyed()) {
                    C1618b c1618b3 = new C1618b(this, iWebview, string9, jSONObject2, string10, topRuningActivity);
                    if (this.f1275a == null) {
                        this.f1275a = new HashMap();
                    }
                    c1618b3.f1378f = str2;
                    this.f1275a.put(str2, c1618b3);
                    break;
                }
        }
        return null;
    }

    @Override // io.dcloud.common.DHInterface.IFeature
    public void init(AbsMgr absMgr, String str) {
        this.f1287m = absMgr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m1511b() {
        this.f1281g = null;
        this.f1282h = 0;
        this.f1283i = 0;
    }

    /* renamed from: a */
    void m1514a(String str) {
        this.f1275a.remove(str);
    }

    /* renamed from: b */
    private void m1512b(IWebview iWebview, String str, JSONObject jSONObject) throws NumberFormatException {
        int i;
        int i2;
        if (this.f1281g != null) {
            Deprecated_JSUtil.execCallback(iWebview, str, DOMException.toJSON(5, ""), JSUtil.ERROR, true, false);
            return;
        }
        Activity topRuningActivity = RuningAcitvityUtil.getTopRuningActivity(iWebview.getActivity());
        boolean z = (jSONObject == null || jSONObject.isNull(AbsoluteConst.JSON_KEY_TITLE)) ? false : true;
        boolean z2 = PdrUtil.parseBoolean(JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_IS24HOUR), true, false);
        String string = JSONUtil.getString(jSONObject, Constants.Value.TIME);
        String string2 = JSONUtil.getString(jSONObject, "__minutes");
        String string3 = JSONUtil.getString(jSONObject, "__hours");
        if (PdrUtil.isEmpty(string3)) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            PdrUtil.isEmpty(string);
            if (z2) {
                i = gregorianCalendar.get(11);
            } else {
                i = gregorianCalendar.get(10);
            }
            i2 = gregorianCalendar.get(12);
        } else {
            i = Integer.parseInt(string3);
            i2 = Integer.parseInt(string2);
        }
        int i3 = i;
        int i4 = i2;
        TimePickerDialogC1613i timePickerDialogC1613i = new TimePickerDialogC1613i(topRuningActivity, AppRuntime.getAppDarkMode(iWebview.getContext()) ? 4 : 0, new C1612h(), i3, i4, z2, i3, i4, z, iWebview, str);
        if (z) {
            timePickerDialogC1613i.setTitle(JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_TITLE));
        }
        timePickerDialogC1613i.setOnDismissListener(new DialogInterfaceOnDismissListenerC1614j(iWebview, str));
        timePickerDialogC1613i.show();
        this.f1281g = timePickerDialogC1613i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0278  */
    /* JADX WARN: Type inference failed for: r13v4, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v6, types: [io.dcloud.p.h0] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.widget.Toast] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r5v7, types: [io.dcloud.common.DHInterface.AbsMgr, io.dcloud.common.DHInterface.IMgr] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object[]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m1505a(IApp iApp, IWebview iWebview, String str, JSONObject jSONObject) throws Throwable {
        IApp iApp2;
        boolean zEquals;
        int i;
        int i2;
        int iStringToColor;
        Activity topRuningActivity;
        char c;
        Object toastCompat;
        boolean z;
        int i3;
        TextView textView;
        ToastCompat toastCompatMakeText;
        int i4;
        float scale = iWebview.getScale();
        int i5 = 80;
        String str2 = AbsoluteConst.JSON_VALUE_BLOCK;
        Bitmap bitmapDecodeStream = null;
        if (jSONObject != null) {
            zEquals = TextUtils.equals(WXBasicComponentType.RICHTEXT, jSONObject.optString("type"));
            if (!jSONObject.isNull("style") && !AbsoluteConst.JSON_VALUE_BLOCK.equals(JSONUtil.getString(jSONObject, "style").toLowerCase(Locale.ENGLISH))) {
                str2 = AbsoluteConst.JSON_VALUE_INLINE;
            }
            if (jSONObject.isNull(AbsoluteConst.JSON_KEY_ICON)) {
                iApp2 = iApp;
            } else {
                iApp2 = iApp;
                String strConvert2AbsFullPath = iApp2.convert2AbsFullPath(iWebview.obtainFullUrl(), JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_ICON));
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = false;
                bitmapDecodeStream = BitmapFactory.decodeStream(PlatformUtil.getInputStream(strConvert2AbsFullPath), null, options);
            }
            i = (jSONObject.isNull("duration") || !"long".equals(JSONUtil.getString(jSONObject, "duration").toLowerCase(Locale.ENGLISH))) ? 0 : 1;
            if (!jSONObject.isNull(AbsoluteConst.JSON_KEY_ALIGN)) {
                String string = JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_ALIGN);
                if ("left".equals(string)) {
                    i2 = 3;
                } else {
                    i2 = "right".equals(string) ? 5 : 1;
                }
                if (!jSONObject.isNull(AbsoluteConst.JSON_KEY_VERTICAL_ALIGN)) {
                    String string2 = JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_VERTICAL_ALIGN);
                    if ("top".equals(string2)) {
                        i5 = 48;
                    } else if (!"bottom".equals(string2)) {
                        i5 = 16;
                    }
                }
                if (!jSONObject.isNull("background")) {
                    String string3 = JSONUtil.getString(jSONObject, "background");
                    iStringToColor = PdrUtil.isEmpty(string3) ? 1 : PdrUtil.stringToColor(string3);
                }
            }
            topRuningActivity = RuningAcitvityUtil.getTopRuningActivity(iWebview.getActivity());
            if (topRuningActivity == null && topRuningActivity.isFinishing()) {
                return;
            }
            if (bitmapDecodeStream != null && !zEquals) {
                toastCompatMakeText = ToastCompat.makeText(topRuningActivity.getApplicationContext(), (CharSequence) str, i);
                toastCompatMakeText.setGravity(i2 | i5, toastCompatMakeText.getXOffset(), toastCompatMakeText.getYOffset());
                if (iStringToColor <= 0) {
                    toastCompatMakeText.getView().getBackground().setColorFilter(iStringToColor, PorterDuff.Mode.SRC);
                }
            } else {
                if (!zEquals) {
                    c = 3;
                    toastCompat = new C1826h0(topRuningActivity, iApp2.obtainAppId());
                } else {
                    c = 3;
                    toastCompat = new ToastCompat(topRuningActivity.getApplicationContext());
                }
                ?? linearLayout = new LinearLayout(topRuningActivity);
                int iDip2px = CanvasHelper.dip2px(topRuningActivity, 10.0f);
                int iDip2px2 = CanvasHelper.dip2px(topRuningActivity, 8.0f);
                linearLayout.setPadding(iDip2px, iDip2px2, iDip2px, iDip2px2);
                linearLayout.setGravity(17);
                int i6 = i5;
                if (Build.BRAND.equalsIgnoreCase("xiaomi")) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(iDip2px2);
                    gradientDrawable.setShape(0);
                    if (iStringToColor <= 0) {
                        gradientDrawable.setColor(iStringToColor);
                    } else {
                        gradientDrawable.setColor(-1308622848);
                    }
                    linearLayout.setBackground(gradientDrawable);
                } else if (iStringToColor <= 0) {
                    Drawable drawable = iWebview.getContext().getResources().getDrawable(R.drawable.toast_frame);
                    drawable.setColorFilter(iStringToColor, PorterDuff.Mode.SRC);
                    linearLayout.setBackground(drawable);
                } else {
                    String systemProperty = DataInterface.getSystemProperty();
                    String[] strArr = {"v11", "v12"};
                    if (!PdrUtil.isEmpty(systemProperty) && Arrays.binarySearch(strArr, systemProperty.toLowerCase(Locale.ENGLISH)) != -1) {
                        linearLayout.setBackgroundResource(C1271R.drawable.toast_bg);
                    } else {
                        linearLayout.setBackgroundResource(R.drawable.toast_frame);
                    }
                }
                if (bitmapDecodeStream == null) {
                    ImageView imageView = new ImageView(topRuningActivity);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 17;
                    String string4 = JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_ICON_WIDTH);
                    String string5 = JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_ICON_HEIGHT);
                    z = zEquals;
                    if (TextUtils.isEmpty(string4) || !string4.endsWith("px")) {
                        i3 = i2;
                        i4 = 0;
                    } else {
                        i3 = i2;
                        i4 = 0;
                        layoutParams.width = PdrUtil.convertToScreenInt(string4, 0, 0, scale);
                    }
                    if (!TextUtils.isEmpty(string5) && string5.endsWith("px")) {
                        layoutParams.height = PdrUtil.convertToScreenInt(string5, i4, i4, scale);
                    }
                    int iDip2px3 = CanvasHelper.dip2px(topRuningActivity, 7.0f);
                    if (str2.equals(AbsoluteConst.JSON_VALUE_INLINE)) {
                        linearLayout.setOrientation(i4);
                        layoutParams.setMargins(iDip2px3, iDip2px3, iDip2px3, iDip2px3);
                    } else {
                        int iDip2px4 = CanvasHelper.dip2px(topRuningActivity, 1.0f);
                        linearLayout.setOrientation(1);
                        layoutParams.setMargins(iDip2px3, iDip2px3, iDip2px3, iDip2px4);
                    }
                    imageView.setLayoutParams(layoutParams);
                    imageView.setImageBitmap(bitmapDecodeStream);
                    linearLayout.addView(imageView);
                } else {
                    z = zEquals;
                    i3 = i2;
                }
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 17;
                if (!z) {
                    ?? r5 = this.f1287m;
                    IMgr.MgrType mgrType = IMgr.MgrType.FeatureMgr;
                    IFrameView iFrameViewObtainFrameView = iWebview.obtainFrameView();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("richTextStyle");
                    ?? r9 = new Object[4];
                    r9[0] = iFrameViewObtainFrameView;
                    r9[1] = str;
                    r9[2] = jSONObjectOptJSONObject;
                    r9[c] = toastCompat;
                    ?? r1 = new Object[4];
                    r1[0] = iWebview;
                    r1[1] = "nativeobj";
                    r1[2] = "makeRichText";
                    r1[c] = r9;
                    textView = (TextView) r5.processEvent(mgrType, 10, r1);
                } else {
                    TextView textView2 = new TextView(topRuningActivity);
                    textView2.setText(str);
                    textView = textView2;
                }
                textView.setTextColor(Color.parseColor("#ffffffff"));
                textView.setLayoutParams(layoutParams2);
                linearLayout.addView(textView);
                if (!z) {
                    ((C1826h0) toastCompat).m2042a(linearLayout, textView);
                } else {
                    toastCompat.setView(linearLayout);
                }
                toastCompat.setGravity(i3 | i6, toastCompat.getXOffset(), toastCompat.getYOffset());
                toastCompat.setDuration(i);
                toastCompatMakeText = toastCompat;
            }
            toastCompatMakeText.show();
        }
        iApp2 = iApp;
        zEquals = false;
        i = 0;
        i2 = 1;
        topRuningActivity = RuningAcitvityUtil.getTopRuningActivity(iWebview.getActivity());
        if (topRuningActivity == null) {
        }
        if (bitmapDecodeStream != null) {
            if (!zEquals) {
            }
            ?? linearLayout2 = new LinearLayout(topRuningActivity);
            int iDip2px5 = CanvasHelper.dip2px(topRuningActivity, 10.0f);
            int iDip2px22 = CanvasHelper.dip2px(topRuningActivity, 8.0f);
            linearLayout2.setPadding(iDip2px5, iDip2px22, iDip2px5, iDip2px22);
            linearLayout2.setGravity(17);
            int i62 = i5;
            if (Build.BRAND.equalsIgnoreCase("xiaomi")) {
            }
            if (bitmapDecodeStream == null) {
            }
            LinearLayout.LayoutParams layoutParams22 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams22.gravity = 17;
            if (!z) {
            }
            textView.setTextColor(Color.parseColor("#ffffffff"));
            textView.setLayoutParams(layoutParams22);
            linearLayout2.addView(textView);
            if (!z) {
            }
            toastCompat.setGravity(i3 | i62, toastCompat.getXOffset(), toastCompat.getYOffset());
            toastCompat.setDuration(i);
            toastCompatMakeText = toastCompat;
        }
        toastCompatMakeText.show();
    }

    /* renamed from: a */
    private void m1506a(IWebview iWebview, String str, JSONObject jSONObject) throws JSONException {
        int i;
        int i2;
        if (this.f1277c != null) {
            Deprecated_JSUtil.execCallback(iWebview, str, DOMException.toJSON(5, ""), JSUtil.ERROR, true, false);
            return;
        }
        Activity topRuningActivity = RuningAcitvityUtil.getTopRuningActivity(iWebview.getActivity());
        int i3 = JSONUtil.getInt(jSONObject, AbsoluteConst.JSON_KEY_STARTYEAR);
        int i4 = JSONUtil.getInt(jSONObject, "startMonth");
        int i5 = JSONUtil.getInt(jSONObject, "startDay");
        int i6 = JSONUtil.getInt(jSONObject, AbsoluteConst.JSON_KEY_ENDYEAR);
        int i7 = JSONUtil.getInt(jSONObject, "endMonth");
        int i8 = JSONUtil.getInt(jSONObject, "endDay");
        int i9 = JSONUtil.getInt(jSONObject, "setYear");
        int i10 = JSONUtil.getInt(jSONObject, "setMonth");
        int i11 = JSONUtil.getInt(jSONObject, "setDay");
        if (i9 == 0) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTime(new Date());
            int i12 = gregorianCalendar.get(1);
            int i13 = gregorianCalendar.get(2);
            i11 = gregorianCalendar.get(5);
            i9 = i12;
            i10 = i13;
        }
        boolean z = (jSONObject == null || jSONObject.isNull(AbsoluteConst.JSON_KEY_TITLE)) ? false : true;
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        DatePickerDialogC1610f datePickerDialogC1610f = new DatePickerDialogC1610f(topRuningActivity, AppRuntime.getAppDarkMode(iWebview.getContext()) ? 4 : 0, new C1609e(), i9, i10, i11, i9, i10, i11, z, iWebview, str);
        if (DeviceInfo.sDeviceSdkVer >= 11) {
            if (i3 > 1900) {
                gregorianCalendar2.set(1, i3);
                i = 2;
                gregorianCalendar2.set(2, i4);
                i2 = 5;
                gregorianCalendar2.set(5, i5);
                datePickerDialogC1610f.getDatePicker().setMinDate(gregorianCalendar2.getTimeInMillis());
            } else {
                i = 2;
                i2 = 5;
            }
            if (i6 > 1900 && i6 >= i3) {
                gregorianCalendar2.set(1, i6);
                gregorianCalendar2.set(i, i7);
                gregorianCalendar2.set(i2, i8);
                datePickerDialogC1610f.getDatePicker().setMaxDate(gregorianCalendar2.getTimeInMillis());
            }
        }
        datePickerDialogC1610f.setOnDismissListener(new DialogInterfaceOnDismissListenerC1611g(iWebview, str));
        if (z) {
            datePickerDialogC1610f.setTitle(JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_TITLE));
        }
        datePickerDialogC1610f.show();
        this.f1277c = datePickerDialogC1610f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1500a() {
        this.f1277c = null;
        this.f1278d = 0;
        this.f1279e = 0;
        this.f1280f = 0;
    }

    /* renamed from: a */
    private AlertDialogC1617a m1499a(String str, JSONObject jSONObject, String str2, IWebview iWebview) throws JSONException, NumberFormatException {
        String strOptString = jSONObject.has(AbsoluteConst.JSON_KEY_TITLE) ? jSONObject.optString(AbsoluteConst.JSON_KEY_TITLE) : null;
        String strOptString2 = jSONObject.has(BindingXConstants.STATE_CANCEL) ? jSONObject.optString(BindingXConstants.STATE_CANCEL) : null;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("buttons");
        if (jSONArrayOptJSONArray == null || m1510a(jSONArrayOptJSONArray, iWebview.obtainApp(), str2, iWebview)) {
            return null;
        }
        C1608d c1608d = new C1608d(iWebview, str2, str);
        Activity topRuningActivity = RuningAcitvityUtil.getTopRuningActivity(iWebview.getActivity());
        topRuningActivity.setTheme(NativeUIR.ACTS_STYLE_ActionSheetStyleIOS7);
        iWebview.obtainApp().isFullScreen();
        AlertDialogC1617a alertDialogC1617a = new AlertDialogC1617a(topRuningActivity);
        alertDialogC1617a.m1533b(strOptString2);
        alertDialogC1617a.m1528a(strOptString);
        alertDialogC1617a.m1529a(jSONArrayOptJSONArray);
        alertDialogC1617a.m1527a(c1608d);
        alertDialogC1617a.m1530a(true);
        alertDialogC1617a.m1539j();
        return alertDialogC1617a;
    }

    /* renamed from: a */
    private void m1503a(byte b, String str, JSONObject jSONObject, IWebview iWebview, String str2) {
        String[] strArr;
        String strOptString = jSONObject.optString(AbsoluteConst.JSON_KEY_VERTICAL_ALIGN, "center");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("buttons");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = JSONUtil.getString(jSONArrayOptJSONArray, i);
            }
        } else {
            strArr = null;
        }
        String[] strArr2 = strArr;
        if (TextUtils.equals(strOptString, "center")) {
            m1502a(b, jSONObject.optString(AbsoluteConst.JSON_KEY_TITLE), null, str, strArr2, null, iWebview, str2, 17);
        } else if (TextUtils.equals(strOptString, "top")) {
            m1502a(b, jSONObject.optString(AbsoluteConst.JSON_KEY_TITLE), null, str, strArr2, null, iWebview, str2, 49);
        } else if (TextUtils.equals(strOptString, "bottom")) {
            m1502a(b, jSONObject.optString(AbsoluteConst.JSON_KEY_TITLE), null, str, strArr2, null, iWebview, str2, 81);
        }
    }

    /* renamed from: a */
    private void m1501a(byte b, String str, String str2, String str3, String[] strArr, String str4, IWebview iWebview, String str5) {
        m1502a(b, str, str2, str3, strArr, str4, iWebview, str5, 17);
    }

    /* renamed from: a */
    private void m1502a(byte b, String str, String str2, String str3, String[] strArr, String str4, IWebview iWebview, String str5, int i) {
        EditText editText;
        Activity topRuningActivity = RuningAcitvityUtil.getTopRuningActivity(iWebview.getActivity());
        if (b == 0) {
            if (m1509a(str3, iWebview.obtainApp(), iWebview, str5)) {
                return;
            }
            DCloudAlertDialog dCloudAlertDialogInitDialogTheme = DialogUtil.initDialogTheme(topRuningActivity, true);
            if (strArr != null && PdrUtil.isEmpty(strArr[0])) {
                strArr[0] = AndroidResources.getString(R.string.ok);
            }
            if (!PdrUtil.isEmpty(str)) {
                dCloudAlertDialogInitDialogTheme.setTitle(str);
            }
            dCloudAlertDialogInitDialogTheme.setCanceledOnTouchOutside(false);
            dCloudAlertDialogInitDialogTheme.setMessage(str3);
            dCloudAlertDialogInitDialogTheme.setButton(-1, strArr[0], new DialogInterfaceOnClickListenerC1615k(dCloudAlertDialogInitDialogTheme, iWebview, str5));
            dCloudAlertDialogInitDialogTheme.setOnKeyListener(new DialogInterfaceOnKeyListenerC1616l(dCloudAlertDialogInitDialogTheme, iWebview, str5));
            dCloudAlertDialogInitDialogTheme.show();
            return;
        }
        DCloudAlertDialog dCloudAlertDialogInitDialogTheme2 = DialogUtil.initDialogTheme(topRuningActivity, true);
        dCloudAlertDialogInitDialogTheme2.setMessage(str3);
        if (b == 2) {
            editText = new EditText(topRuningActivity);
            if (str4 != null) {
                editText.setHint(str4);
            }
            dCloudAlertDialogInitDialogTheme2.setView(editText);
            Editable text = editText.getText();
            if (text instanceof Spannable) {
                Selection.setSelection(text, text.length());
            }
        } else {
            editText = null;
        }
        if (b == 1) {
            Window window = dCloudAlertDialogInitDialogTheme2.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = i;
            window.setAttributes(attributes);
        }
        if (!PdrUtil.isEmpty(str)) {
            dCloudAlertDialogInitDialogTheme2.setTitle(str);
        }
        dCloudAlertDialogInitDialogTheme2.setCanceledOnTouchOutside(false);
        dCloudAlertDialogInitDialogTheme2.setMessage(str3);
        String[] strArr2 = strArr == null ? new String[]{AndroidResources.getString(R.string.ok), AndroidResources.getString(R.string.cancel)} : strArr;
        if (m1508a(b, str3, strArr2, iWebview.obtainApp(), iWebview, str5)) {
            return;
        }
        int i2 = 0;
        while (i2 < strArr2.length && i2 < 3) {
            DCloudAlertDialog dCloudAlertDialog = dCloudAlertDialogInitDialogTheme2;
            EditText editText2 = editText;
            DialogInterfaceOnClickListenerC1605a dialogInterfaceOnClickListenerC1605a = new DialogInterfaceOnClickListenerC1605a(b, editText2, iWebview, str5, i2, dCloudAlertDialog);
            int i3 = i2;
            if (i3 == 0) {
                dCloudAlertDialog.setButton(-1, strArr2[i3], dialogInterfaceOnClickListenerC1605a);
            } else if (i3 == 1) {
                dCloudAlertDialog.setButton(-2, strArr2[i3], dialogInterfaceOnClickListenerC1605a);
            } else if (i3 == 2) {
                dCloudAlertDialog.setButton(-3, strArr2[i3], dialogInterfaceOnClickListenerC1605a);
            }
            editText = editText2;
            dCloudAlertDialogInitDialogTheme2 = dCloudAlertDialog;
            i2 = i3 + 1;
        }
        DCloudAlertDialog dCloudAlertDialog2 = dCloudAlertDialogInitDialogTheme2;
        EditText editText3 = editText;
        dCloudAlertDialog2.setOnKeyListener(new DialogInterfaceOnKeyListenerC1606b(b, editText3, iWebview, str5, dCloudAlertDialog2));
        dCloudAlertDialog2.show();
        if (b != 2 || Build.FINGERPRINT.toLowerCase(Locale.ENGLISH).contains("flyme")) {
            return;
        }
        DeviceInfo.showIME(editText3);
    }

    /* renamed from: a */
    private boolean m1509a(String str, IApp iApp, IWebview iWebview, String str2) {
        if (TextUtils.isEmpty(str) || !BaseInfo.ISAMU) {
            return false;
        }
        if (!str.contains("更新") && !str.contains("升级") && !str.contains("版本")) {
            return false;
        }
        try {
            Deprecated_JSUtil.execCallback(iWebview, str2, "{index:0}", JSUtil.f931OK, true, false);
            m1504a(iApp);
            return true;
        } catch (JSONException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    private boolean m1508a(byte b, String str, String[] strArr, IApp iApp, IWebview iWebview, String str2) {
        if (!TextUtils.isEmpty(str) && strArr != null && BaseInfo.ISAMU) {
            for (int i = 0; i < strArr.length && i < 3; i++) {
                String str3 = strArr[i];
                if (str3.contains("更新") || str3.contains("升级") || ((str.contains("更新") || str.contains("升级") || str.contains("版本")) && (str3.equals(WXModalUIModule.f351OK) || str3.equals("是") || str3.equals("确定")))) {
                    try {
                        if (b == 2) {
                            Deprecated_JSUtil.execCallback(iWebview, str2, "{index:" + i + ",message:" + JSONUtil.toJSONableString("") + Operators.BLOCK_END_STR, JSUtil.f931OK, true, false);
                            m1504a(iApp);
                            return true;
                        }
                        if (b == 1) {
                            Deprecated_JSUtil.execCallback(iWebview, str2, String.valueOf(i), JSUtil.f931OK, true, false);
                            m1504a(iApp);
                            return true;
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m1510a(JSONArray jSONArray, IApp iApp, String str, IWebview iWebview) throws JSONException {
        String str2;
        IWebview iWebview2;
        String string;
        if (jSONArray != null && BaseInfo.ISAMU) {
            int i = 0;
            while (i < jSONArray.length()) {
                try {
                    string = jSONArray.getJSONObject(i).getString(AbsoluteConst.JSON_KEY_TITLE);
                } catch (JSONException e) {
                    e = e;
                    str2 = str;
                    iWebview2 = iWebview;
                }
                if (!string.contains("更新") && !string.contains("升级") && !string.contains("版本")) {
                    str2 = str;
                    iWebview2 = iWebview;
                    i++;
                    iWebview = iWebview2;
                    str = str2;
                }
                str2 = str;
                iWebview2 = iWebview;
                try {
                    Deprecated_JSUtil.execCallback(iWebview2, str2, "" + (i + 1), JSUtil.f931OK, true, false);
                    m1504a(iApp);
                    return true;
                } catch (JSONException e2) {
                    e = e2;
                    e.printStackTrace();
                    i++;
                    iWebview = iWebview2;
                    str = str2;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m1504a(IApp iApp) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "notify");
        jSONObject.put("appid", iApp.obtainOriginalAppId());
        jSONObject.put("version", iApp.obtainAppVersionName());
        Log.i(AbsoluteConst.HBUILDER_TAG, jSONObject.toString());
    }
}
