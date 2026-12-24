package com.taobao.weex.p023ui.module;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.Toast;
import com.alibaba.fastjson.JSONObject;
import com.dcloud.android.widget.toast.ToastCompat;
import com.taobao.weex.WXSDKEngine;
import com.taobao.weex.annotation.JSMethod;
import com.taobao.weex.bridge.JSCallback;
import com.taobao.weex.utils.WXLogUtils;
import java.util.HashMap;

/* compiled from: r8-map-id-b4716a25f9920722ba6f2d7f7c6f40e43a654927e8ebe1c489894a7bc6a88ab4 */
/* loaded from: classes.dex */
public class WXModalUIModule extends WXSDKEngine.DestroyableModule {
    public static final String CANCEL = "Cancel";
    public static final String CANCEL_TITLE = "cancelTitle";
    public static final String DATA = "data";
    public static final String DEFAULT = "default";
    public static final String DURATION = "duration";
    public static final String GRAVITY = "gravity";
    public static final String MESSAGE = "message";

    /* renamed from: OK */
    public static final String f351OK = "OK";
    public static final String OK_TITLE = "okTitle";
    public static final String RESULT = "result";
    private Dialog activeDialog;
    private Toast toast;

    private void tracking(Dialog dialog) {
        this.activeDialog = dialog;
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.taobao.weex.ui.module.WXModalUIModule.6
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                WXModalUIModule.this.activeDialog = null;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    @JSMethod(uiThread = true)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void alert(JSONObject jSONObject, final JSCallback jSCallback) {
        String string;
        String string2;
        if (!(this.mWXSDKInstance.getContext() instanceof Activity)) {
            WXLogUtils.m786e("[WXModalUIModule] when call alert mWXSDKInstance.getContext() must instanceof Activity");
            return;
        }
        final String str = f351OK;
        if (jSONObject != null) {
            try {
                string = jSONObject.getString("message");
            } catch (Exception e) {
                e = e;
                string = "";
            }
            try {
                string2 = jSONObject.getString(OK_TITLE);
            } catch (Exception e2) {
                e = e2;
                WXLogUtils.m788e("[WXModalUIModule] alert param parse error ", e);
                string2 = f351OK;
                if (TextUtils.isEmpty(string)) {
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(this.mWXSDKInstance.getContext());
                builder.setMessage(str);
                if (!TextUtils.isEmpty(string2)) {
                }
                builder.setPositiveButton(str, new DialogInterface.OnClickListener() { // from class: com.taobao.weex.ui.module.WXModalUIModule.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        JSCallback jSCallback2 = jSCallback;
                        if (jSCallback2 != null) {
                            jSCallback2.invoke(str);
                        }
                    }
                });
                AlertDialog alertDialogCreate = builder.create();
                alertDialogCreate.setCanceledOnTouchOutside(false);
                alertDialogCreate.show();
                tracking(alertDialogCreate);
            }
        } else {
            string2 = f351OK;
            string = "";
        }
        String str2 = TextUtils.isEmpty(string) ? "" : string;
        AlertDialog.Builder builder2 = new AlertDialog.Builder(this.mWXSDKInstance.getContext());
        builder2.setMessage(str2);
        if (!TextUtils.isEmpty(string2)) {
            str = string2;
        }
        builder2.setPositiveButton(str, new DialogInterface.OnClickListener() { // from class: com.taobao.weex.ui.module.WXModalUIModule.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                JSCallback jSCallback2 = jSCallback;
                if (jSCallback2 != null) {
                    jSCallback2.invoke(str);
                }
            }
        });
        AlertDialog alertDialogCreate2 = builder2.create();
        alertDialogCreate2.setCanceledOnTouchOutside(false);
        alertDialogCreate2.show();
        tracking(alertDialogCreate2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005c  */
    @JSMethod(uiThread = true)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void confirm(JSONObject jSONObject, final JSCallback jSCallback) {
        String string;
        String string2;
        String string3;
        if (!(this.mWXSDKInstance.getContext() instanceof Activity)) {
            WXLogUtils.m786e("[WXModalUIModule] when call confirm mWXSDKInstance.getContext() must instanceof Activity");
            return;
        }
        final String str = CANCEL;
        final String str2 = f351OK;
        if (jSONObject != null) {
            try {
                string2 = jSONObject.getString("message");
                try {
                    string = jSONObject.getString(OK_TITLE);
                } catch (Exception e) {
                    e = e;
                    string = f351OK;
                }
            } catch (Exception e2) {
                e = e2;
                string = f351OK;
                string2 = "";
            }
            try {
                string3 = jSONObject.getString(CANCEL_TITLE);
            } catch (Exception e3) {
                e = e3;
                WXLogUtils.m788e("[WXModalUIModule] confirm param parse error ", e);
                string3 = CANCEL;
                if (TextUtils.isEmpty(string2)) {
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(this.mWXSDKInstance.getContext());
                builder.setMessage(str);
                if (!TextUtils.isEmpty(string)) {
                }
                if (!TextUtils.isEmpty(string3)) {
                }
                builder.setPositiveButton(str2, new DialogInterface.OnClickListener() { // from class: com.taobao.weex.ui.module.WXModalUIModule.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        JSCallback jSCallback2 = jSCallback;
                        if (jSCallback2 != null) {
                            jSCallback2.invoke(str2);
                        }
                    }
                });
                builder.setNegativeButton(str, new DialogInterface.OnClickListener() { // from class: com.taobao.weex.ui.module.WXModalUIModule.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        JSCallback jSCallback2 = jSCallback;
                        if (jSCallback2 != null) {
                            jSCallback2.invoke(str);
                        }
                    }
                });
                AlertDialog alertDialogCreate = builder.create();
                alertDialogCreate.setCanceledOnTouchOutside(false);
                alertDialogCreate.show();
                tracking(alertDialogCreate);
            }
        } else {
            string3 = CANCEL;
            string = f351OK;
            string2 = "";
        }
        String str3 = TextUtils.isEmpty(string2) ? "" : string2;
        AlertDialog.Builder builder2 = new AlertDialog.Builder(this.mWXSDKInstance.getContext());
        builder2.setMessage(str3);
        if (!TextUtils.isEmpty(string)) {
            str2 = string;
        }
        if (!TextUtils.isEmpty(string3)) {
            str = string3;
        }
        builder2.setPositiveButton(str2, new DialogInterface.OnClickListener() { // from class: com.taobao.weex.ui.module.WXModalUIModule.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                JSCallback jSCallback2 = jSCallback;
                if (jSCallback2 != null) {
                    jSCallback2.invoke(str2);
                }
            }
        });
        builder2.setNegativeButton(str, new DialogInterface.OnClickListener() { // from class: com.taobao.weex.ui.module.WXModalUIModule.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                JSCallback jSCallback2 = jSCallback;
                if (jSCallback2 != null) {
                    jSCallback2.invoke(str);
                }
            }
        });
        AlertDialog alertDialogCreate2 = builder2.create();
        alertDialogCreate2.setCanceledOnTouchOutside(false);
        alertDialogCreate2.show();
        tracking(alertDialogCreate2);
    }

    @Override // com.taobao.weex.common.Destroyable
    public void destroy() {
        Dialog dialog = this.activeDialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.activeDialog.dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0079  */
    @JSMethod(uiThread = true)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void prompt(JSONObject jSONObject, final JSCallback jSCallback) {
        String string;
        String string2;
        String string3;
        String string4;
        if (!(this.mWXSDKInstance.getContext() instanceof Activity)) {
            WXLogUtils.m786e("when call prompt mWXSDKInstance.getContext() must instanceof Activity");
            return;
        }
        final String str = CANCEL;
        final String str2 = f351OK;
        if (jSONObject != null) {
            try {
                string3 = jSONObject.getString("message");
                try {
                    string2 = jSONObject.getString(OK_TITLE);
                    try {
                        string = jSONObject.getString(CANCEL_TITLE);
                    } catch (Exception e) {
                        e = e;
                        string = CANCEL;
                    }
                } catch (Exception e2) {
                    e = e2;
                    string = CANCEL;
                    string2 = f351OK;
                }
                try {
                    string4 = jSONObject.getString("default");
                } catch (Exception e3) {
                    e = e3;
                    WXLogUtils.m788e("[WXModalUIModule] confirm param parse error ", e);
                    string4 = "";
                    if (TextUtils.isEmpty(string3)) {
                    }
                    AlertDialog.Builder builder = new AlertDialog.Builder(this.mWXSDKInstance.getContext());
                    builder.setMessage(str);
                    final EditText editText = new EditText(this.mWXSDKInstance.getContext());
                    editText.setText(string4);
                    builder.setView(editText);
                    if (!TextUtils.isEmpty(string2)) {
                    }
                    if (!TextUtils.isEmpty(string)) {
                    }
                    builder.setPositiveButton(str2, new DialogInterface.OnClickListener() { // from class: com.taobao.weex.ui.module.WXModalUIModule.5
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            if (jSCallback != null) {
                                HashMap map = new HashMap();
                                map.put("result", str2);
                                map.put("data", editText.getText().toString());
                                jSCallback.invoke(map);
                            }
                        }
                    }).setNegativeButton(str, new DialogInterface.OnClickListener() { // from class: com.taobao.weex.ui.module.WXModalUIModule.4
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            if (jSCallback != null) {
                                HashMap map = new HashMap();
                                map.put("result", str);
                                map.put("data", editText.getText().toString());
                                jSCallback.invoke(map);
                            }
                        }
                    });
                    AlertDialog alertDialogCreate = builder.create();
                    alertDialogCreate.setCanceledOnTouchOutside(false);
                    alertDialogCreate.show();
                    tracking(alertDialogCreate);
                }
            } catch (Exception e4) {
                e = e4;
                string = CANCEL;
                string2 = f351OK;
                string3 = "";
            }
        } else {
            string = CANCEL;
            string2 = f351OK;
            string4 = "";
            string3 = string4;
        }
        String str3 = TextUtils.isEmpty(string3) ? "" : string3;
        AlertDialog.Builder builder2 = new AlertDialog.Builder(this.mWXSDKInstance.getContext());
        builder2.setMessage(str3);
        final EditText editText2 = new EditText(this.mWXSDKInstance.getContext());
        editText2.setText(string4);
        builder2.setView(editText2);
        if (!TextUtils.isEmpty(string2)) {
            str2 = string2;
        }
        if (!TextUtils.isEmpty(string)) {
            str = string;
        }
        builder2.setPositiveButton(str2, new DialogInterface.OnClickListener() { // from class: com.taobao.weex.ui.module.WXModalUIModule.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (jSCallback != null) {
                    HashMap map = new HashMap();
                    map.put("result", str2);
                    map.put("data", editText2.getText().toString());
                    jSCallback.invoke(map);
                }
            }
        }).setNegativeButton(str, new DialogInterface.OnClickListener() { // from class: com.taobao.weex.ui.module.WXModalUIModule.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (jSCallback != null) {
                    HashMap map = new HashMap();
                    map.put("result", str);
                    map.put("data", editText2.getText().toString());
                    jSCallback.invoke(map);
                }
            }
        });
        AlertDialog alertDialogCreate2 = builder2.create();
        alertDialogCreate2.setCanceledOnTouchOutside(false);
        alertDialogCreate2.show();
        tracking(alertDialogCreate2);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004c A[PHI: r1 r4
  0x004c: PHI (r1v3 int) = (r1v2 int), (r1v5 int), (r1v5 int), (r1v5 int) binds: [B:23:0x0047, B:13:0x002e, B:15:0x0036, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x004c: PHI (r4v3 java.lang.String) = (r4v2 java.lang.String), (r4v4 java.lang.String), (r4v4 java.lang.String), (r4v4 java.lang.String) binds: [B:23:0x0047, B:13:0x002e, B:15:0x0036, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    @JSMethod(uiThread = true)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void toast(JSONObject jSONObject) {
        int iIntValue;
        int i;
        if (this.mWXSDKInstance.getContext() == null) {
            return;
        }
        String string = "";
        if (jSONObject != null) {
            try {
                string = jSONObject.getString("message");
                iIntValue = jSONObject.containsKey("duration") ? jSONObject.getInteger("duration").intValue() : 0;
            } catch (Exception e) {
                e = e;
                iIntValue = 0;
            }
            try {
            } catch (Exception e2) {
                e = e2;
                WXLogUtils.m788e("[WXModalUIModule] alert param parse error ", e);
                if (!TextUtils.isEmpty(string)) {
                }
            }
            if (jSONObject.containsKey(GRAVITY)) {
                String string2 = jSONObject.getString(GRAVITY);
                if (string2 instanceof String) {
                    i = string2.equals("bottom") ? 80 : 17;
                }
            }
        } else {
            i = 17;
            iIntValue = 0;
        }
        if (!TextUtils.isEmpty(string)) {
            WXLogUtils.m786e("[WXModalUIModule] toast param parse is null ");
            return;
        }
        int i2 = iIntValue > 3 ? 1 : 0;
        Toast toast = this.toast;
        if (toast == null) {
            this.toast = ToastCompat.makeText(this.mWXSDKInstance.getContext(), (CharSequence) string, i2);
        } else {
            toast.setDuration(i2);
            this.toast.setText(string);
        }
        if (17 == i) {
            this.toast.setGravity(i, 0, 0);
        }
        this.toast.show();
    }
}
