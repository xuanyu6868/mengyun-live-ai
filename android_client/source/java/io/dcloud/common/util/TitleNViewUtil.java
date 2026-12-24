package io.dcloud.common.util;

import android.graphics.Color;
import android.text.TextUtils;
import com.taobao.weex.common.Constants;
import com.taobao.weex.p022el.parse.Operators;
import com.taobao.weex.performance.WXInstanceApm;
import io.dcloud.common.DHInterface.AbsMgr;
import io.dcloud.common.DHInterface.IFrameView;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.ITitleNView;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.p028ui.AdaFrameItem;
import io.dcloud.common.adapter.p028ui.AdaFrameView;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.core.p030ui.C1398l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class TitleNViewUtil {
    public static final String TRANSPARENT_BUTTON_BACKGROUND_COLOR = "#7F333333";
    public static final String TRANSPARENT_BUTTON_TEXT_COLOR = "#FFFFFF";

    public static boolean backButtonIsChanged(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null || jSONObject2 == null) {
            if (jSONObject != null && jSONObject2 != null) {
                if (jSONObject2.has("titleColor")) {
                    return true;
                }
                if (jSONObject.has("autoBackButton") || jSONObject.has("backButton")) {
                    if (jSONObject.has("autoBackButton")) {
                        boolean zOptBoolean = jSONObject.optBoolean("autoBackButton");
                        if (jSONObject2.has("autoBackButton")) {
                            if (zOptBoolean != jSONObject2.optBoolean("autoBackButton")) {
                                return true;
                            }
                        } else if (jSONObject2.has("backButton") && ((zOptBoolean && (jSONObject2.optJSONObject("backButton") == null || Constants.Name.UNDEFINED == jSONObject2.optString("backButton"))) || jSONObject2.optJSONObject("backButton") != null)) {
                            return true;
                        }
                    } else if (jSONObject.has("backButton")) {
                        boolean z = jSONObject.optJSONObject("backButton") != null;
                        if (jSONObject2.has("autoBackButton")) {
                            if (z != jSONObject2.optBoolean("autoBackButton")) {
                                return true;
                            }
                        } else if (jSONObject2.has("backButton") && ((z && (jSONObject2.optJSONObject("backButton") == null || Constants.Name.UNDEFINED == jSONObject2.optString("backButton"))) || jSONObject2.optJSONObject("backButton") != null)) {
                            return true;
                        }
                    }
                } else {
                    if (jSONObject2.has("autoBackButton") && jSONObject2.optBoolean("autoBackButton")) {
                        return true;
                    }
                    if (jSONObject2.has("backButton") && jSONObject2.optJSONObject("backButton") != null) {
                        return true;
                    }
                }
            }
        } else {
            if (jSONObject2.has("autoBackButton")) {
                return true;
            }
            if ((jSONObject2.has("backButton") && (jSONObject2.optJSONObject("backButton") != null || Constants.Name.UNDEFINED != jSONObject2.optString("backButton"))) || jSONObject2.has("titleColor")) {
                return true;
            }
        }
        return false;
    }

    public static boolean backgroundImageIsChanged(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null && jSONObject2.has(Constants.Name.BACKGROUND_IMAGE)) {
            if (jSONObject == null) {
                return jSONObject2.has(Constants.Name.BACKGROUND_IMAGE);
            }
            String strOptString = jSONObject.optString(Constants.Name.BACKGROUND_IMAGE);
            String strOptString2 = jSONObject2.optString(Constants.Name.BACKGROUND_IMAGE);
            if (!jSONObject.has(Constants.Name.BACKGROUND_IMAGE) && jSONObject2.has(Constants.Name.BACKGROUND_IMAGE)) {
                return true;
            }
            if (jSONObject.has(Constants.Name.BACKGROUND_IMAGE) && jSONObject2.has(Constants.Name.BACKGROUND_IMAGE) && !strOptString.equals(strOptString2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean backgroundIsChanged(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null && jSONObject2.has("backgroundColor")) {
            if (jSONObject == null) {
                if (!TextUtils.isEmpty(jSONObject2.optString("backgroundColor"))) {
                    return true;
                }
            } else if (jSONObject != null) {
                String strOptString = jSONObject.optString("backgroundColor");
                String strOptString2 = jSONObject2.optString("backgroundColor");
                if (TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                    return true;
                }
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && !strOptString.equals(strOptString2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int changeColorAlpha(int i, float f) {
        if (0.0f > f || f > 1.0f) {
            return -1;
        }
        return Color.argb((int) (f * 255.0f), Color.red(i), Color.green(i), Color.blue(i));
    }

    private static boolean checkKeyValueIsModify(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (!jSONObject2.has(str)) {
            return false;
        }
        if (jSONObject == null || !jSONObject.has(str)) {
            return true;
        }
        return !jSONObject.optString(str).equals(jSONObject2.optString(str));
    }

    public static String color2Color(String str, String str2, float f) {
        try {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || 0.0f > f || f > 1.0f) {
                return null;
            }
            if (!str.startsWith("#") || !str2.startsWith("#")) {
                if (!str.startsWith("rgba") || !str.contains(Operators.BRACKET_START_STR) || !str.contains(Operators.BRACKET_END_STR) || !str.contains(",") || !str2.startsWith("rgba") || !str2.contains(Operators.BRACKET_START_STR) || !str2.contains(Operators.BRACKET_END_STR) || !str2.contains(",")) {
                    return null;
                }
                String strSubstring = str.substring(str.indexOf(Operators.BRACKET_START_STR) + 1, str.indexOf(Operators.BRACKET_END_STR));
                String strSubstring2 = str2.substring(str2.indexOf(Operators.BRACKET_START_STR) + 1, str2.indexOf(Operators.BRACKET_END_STR));
                String[] strArrStringSplit = PdrUtil.stringSplit(strSubstring, ",");
                String[] strArrStringSplit2 = PdrUtil.stringSplit(strSubstring2, ",");
                if (strArrStringSplit == null || 4 != strArrStringSplit.length || strArrStringSplit2 == null || 4 != strArrStringSplit2.length) {
                    return null;
                }
                int iIntValue = Integer.valueOf(strArrStringSplit[0]).intValue();
                int iIntValue2 = Integer.valueOf(strArrStringSplit[1]).intValue();
                int iIntValue3 = Integer.valueOf(strArrStringSplit[2]).intValue();
                int iIntValue4 = Integer.valueOf(strArrStringSplit2[0]).intValue();
                int iIntValue5 = Integer.valueOf(strArrStringSplit2[1]).intValue();
                int iIntValue6 = Integer.valueOf(strArrStringSplit2[2]).intValue();
                String str3 = strArrStringSplit[3];
                float f2 = iIntValue;
                if (iIntValue != iIntValue4) {
                    f2 = iIntValue > iIntValue4 ? f2 - ((iIntValue - iIntValue4) * f) : f2 + ((iIntValue - iIntValue4) * f);
                }
                float f3 = iIntValue2;
                if (iIntValue2 != iIntValue5) {
                    f3 = iIntValue2 > iIntValue5 ? f3 - ((iIntValue2 - iIntValue5) * f) : f3 + ((iIntValue5 - iIntValue2) * f);
                }
                float f4 = iIntValue3;
                if (iIntValue3 != iIntValue6) {
                    f4 = iIntValue3 > iIntValue6 ? f4 - ((iIntValue3 - iIntValue6) * f) : f4 + ((iIntValue6 - iIntValue3) * f);
                }
                return "rgba(" + ((int) f2) + "," + ((int) f3) + "," + ((int) f4) + "," + str3 + Operators.BRACKET_END_STR;
            }
            String strSubstring3 = str.substring(1, str.length());
            String strSubstring4 = str2.substring(1, str2.length());
            if (strSubstring3.length() == 3) {
                str = "#" + strSubstring3.charAt(0) + strSubstring3.charAt(0) + strSubstring3.charAt(1) + strSubstring3.charAt(1) + strSubstring3.charAt(2) + strSubstring3.charAt(2);
            }
            if (strSubstring4.length() == 3) {
                str2 = "#" + strSubstring4.charAt(0) + strSubstring4.charAt(0) + strSubstring4.charAt(1) + strSubstring4.charAt(1) + strSubstring4.charAt(2) + strSubstring4.charAt(2);
            }
            int color = Color.parseColor(str);
            int iRed = Color.red(color);
            int iGreen = Color.green(color);
            int iBlue = Color.blue(color);
            int color2 = Color.parseColor(str2);
            int iRed2 = Color.red(color2);
            int iGreen2 = Color.green(color2);
            int iBlue2 = Color.blue(color2);
            String hexString = Integer.toHexString(Color.alpha(color));
            if (1 == hexString.length()) {
                hexString = WXInstanceApm.VALUE_ERROR_CODE_DEFAULT + hexString;
            }
            float f5 = iRed;
            if (iRed != iRed2) {
                f5 = iRed > iRed2 ? f5 - ((iRed - iRed2) * f) : f5 + ((iRed - iRed2) * f);
            }
            String hexString2 = Integer.toHexString((int) f5);
            if (1 == hexString2.length()) {
                hexString2 = WXInstanceApm.VALUE_ERROR_CODE_DEFAULT + hexString2;
            }
            float f6 = iGreen;
            if (iGreen != iGreen2) {
                f6 = iGreen > iGreen2 ? f6 - ((iGreen - iGreen2) * f) : f6 + ((iGreen2 - iGreen) * f);
            }
            String hexString3 = Integer.toHexString((int) f6);
            if (1 == hexString3.length()) {
                hexString3 = WXInstanceApm.VALUE_ERROR_CODE_DEFAULT + hexString3;
            }
            float f7 = iBlue;
            if (iBlue != iBlue2) {
                f7 = iBlue > iBlue2 ? f7 - ((iBlue - iBlue2) * f) : f7 + ((iBlue2 - iBlue) * f);
            }
            String hexString4 = Integer.toHexString((int) f7);
            if (1 == hexString4.length()) {
                hexString4 = WXInstanceApm.VALUE_ERROR_CODE_DEFAULT + hexString4;
            }
            return "#" + hexString + hexString2 + hexString3 + hexString4;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean compareColor(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (str.startsWith("#") && str2.startsWith("#")) {
                    String strSubstring = str.substring(1, str.length());
                    String strSubstring2 = str2.substring(1, str2.length());
                    if (strSubstring.length() == 3) {
                        str = "#" + strSubstring.charAt(0) + strSubstring.charAt(0) + strSubstring.charAt(1) + strSubstring.charAt(1) + strSubstring.charAt(2) + strSubstring.charAt(2);
                    }
                    if (strSubstring2.length() == 3) {
                        str2 = "#" + strSubstring2.charAt(0) + strSubstring2.charAt(0) + strSubstring2.charAt(1) + strSubstring2.charAt(1) + strSubstring2.charAt(2) + strSubstring2.charAt(2);
                    }
                    int color = Color.parseColor(str);
                    int color2 = Color.parseColor(str2);
                    return Color.rgb(Color.red(color), Color.green(color), Color.blue(color)) == Color.rgb(Color.red(color2), Color.green(color2), Color.blue(color2));
                }
                if (str.startsWith("rgba") && str.contains(Operators.BRACKET_START_STR) && str.contains(Operators.BRACKET_END_STR) && str.contains(",") && str2.startsWith("rgba") && str2.contains(Operators.BRACKET_START_STR) && str2.contains(Operators.BRACKET_END_STR) && str2.contains(",")) {
                    String strSubstring3 = str.substring(str.indexOf(Operators.BRACKET_START_STR) + 1, str.indexOf(Operators.BRACKET_END_STR));
                    String strSubstring4 = str2.substring(str2.indexOf(Operators.BRACKET_START_STR) + 1, str2.indexOf(Operators.BRACKET_END_STR));
                    String[] strArrStringSplit = PdrUtil.stringSplit(strSubstring3, ",");
                    String[] strArrStringSplit2 = PdrUtil.stringSplit(strSubstring4, ",");
                    return strArrStringSplit != null && 4 == strArrStringSplit.length && strArrStringSplit2 != null && 4 == strArrStringSplit2.length && Color.rgb(Integer.valueOf(strArrStringSplit[0]).intValue(), Integer.valueOf(strArrStringSplit[1]).intValue(), Integer.valueOf(strArrStringSplit[2]).intValue()) == Color.rgb(Integer.valueOf(strArrStringSplit2[0]).intValue(), Integer.valueOf(strArrStringSplit2[1]).intValue(), Integer.valueOf(strArrStringSplit2[2]).intValue());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static void drawTitle(IFrameView iFrameView, final ITitleNView iTitleNView, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10, final String str11, final String str12) {
        if (iFrameView == null || iTitleNView == null) {
            return;
        }
        if (!BaseInfo.sDoingAnimation) {
            iTitleNView.setTitle(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12);
        } else if (iFrameView.obtainWebView().obtainFrameView() instanceof AdaFrameView) {
            ((AdaFrameView) iFrameView.obtainWebView().obtainFrameView()).obtainWindowMgr().processEvent(IMgr.MgrType.WindowMgr, 71, new C1398l.m() { // from class: io.dcloud.common.util.TitleNViewUtil.1
                @Override // io.dcloud.common.core.p030ui.C1398l.m
                public void onAnimationEnd() {
                    iTitleNView.setTitle(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12);
                }
            });
        }
    }

    private static int getColorAlpha(String str) throws NumberFormatException {
        int iStringToColor;
        try {
            iStringToColor = Color.parseColor(str);
        } catch (Exception unused) {
            iStringToColor = PdrUtil.stringToColor(str);
        }
        return Color.alpha(iStringToColor);
    }

    public static Object getTitleNView(AbsMgr absMgr, IWebview iWebview, IFrameView iFrameView, String str) {
        if (absMgr == null || iWebview == null || iFrameView == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return absMgr.processEvent(IMgr.MgrType.FeatureMgr, 10, new Object[]{iWebview, "nativeobj", "getNativeView", new Object[]{iFrameView, str}});
    }

    public static String getTitleNViewId(IFrameView iFrameView) {
        if (iFrameView == null || iFrameView.obtainWebView() == null || iFrameView.obtainWebView().obtainWindowView() == null) {
            return null;
        }
        return (2 == iFrameView.getFrameType() || 4 == iFrameView.getFrameType() || 5 == iFrameView.getFrameType()) ? String.valueOf(iFrameView.obtainWebView().obtainWindowView().hashCode()) : iFrameView.obtainWebView().getWebviewUUID();
    }

    public static String getTitleNViewSearchInputText(ITitleNView iTitleNView) {
        return iTitleNView.getTitleNViewSearchInputText();
    }

    public static String intColor2String(int i, boolean z) {
        StringBuilder sb = new StringBuilder("#");
        String hexString = Integer.toHexString(Color.alpha(i));
        String hexString2 = Integer.toHexString(Color.red(i));
        String hexString3 = Integer.toHexString(Color.green(i));
        String hexString4 = Integer.toHexString(Color.blue(i));
        if (hexString.length() == 1) {
            hexString = WXInstanceApm.VALUE_ERROR_CODE_DEFAULT + hexString;
        }
        if (hexString2.length() == 1) {
            hexString2 = WXInstanceApm.VALUE_ERROR_CODE_DEFAULT + hexString2;
        }
        if (hexString3.length() == 1) {
            hexString3 = WXInstanceApm.VALUE_ERROR_CODE_DEFAULT + hexString3;
        }
        if (hexString4.length() == 1) {
            hexString4 = WXInstanceApm.VALUE_ERROR_CODE_DEFAULT + hexString4;
        }
        if (z) {
            sb.append(hexString);
        }
        sb.append(hexString2);
        sb.append(hexString3);
        sb.append(hexString4);
        return sb.toString();
    }

    public static boolean isButtonsIsChanged(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject2.has("buttons");
    }

    public static boolean isSearchInputChange(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null && jSONObject2.has("searchInput")) {
            JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("searchInput") : null;
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("searchInput");
            if (jSONObjectOptJSONObject == null && jSONObjectOptJSONObject2 != null) {
                return true;
            }
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 == null) {
                return true;
            }
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2.length() > 0 && (!jSONObjectOptJSONObject.optString(AbsoluteConst.JSON_KEY_ALIGN).equalsIgnoreCase(jSONObjectOptJSONObject2.optString(AbsoluteConst.JSON_KEY_ALIGN)) || !jSONObjectOptJSONObject.optString("backgroundColor").equalsIgnoreCase(jSONObjectOptJSONObject2.optString("backgroundColor")) || !jSONObjectOptJSONObject.optString(Constants.Name.BORDER_RADIUS).equalsIgnoreCase(jSONObjectOptJSONObject2.optString(Constants.Name.BORDER_RADIUS)) || !jSONObjectOptJSONObject.optString(Constants.Name.PLACEHOLDER).equalsIgnoreCase(jSONObjectOptJSONObject2.optString(Constants.Name.PLACEHOLDER)) || !jSONObjectOptJSONObject.optString(Constants.Name.PLACEHOLDER_COLOR).equalsIgnoreCase(jSONObjectOptJSONObject2.optString(Constants.Name.PLACEHOLDER_COLOR)) || !jSONObjectOptJSONObject.optString("color").equalsIgnoreCase(jSONObjectOptJSONObject2.optString("color")) || jSONObjectOptJSONObject.optBoolean(Constants.Name.DISABLED) == jSONObjectOptJSONObject2.optBoolean(Constants.Name.DISABLED) || jSONObjectOptJSONObject.optBoolean("autoFocus") == jSONObjectOptJSONObject2.optBoolean("autoFocus"))) {
                return true;
            }
        }
        return false;
    }

    public static boolean isShadowChanged(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject2 != null && jSONObject2.has("shadow")) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("shadow");
            if (jSONObject == null && jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has("color")) {
                return true;
            }
            if (jSONObject != null) {
                if (jSONObject.has("shadow")) {
                    if (jSONObject.has("shadow") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("shadow")) != null && jSONObjectOptJSONObject2 != null && !jSONObjectOptJSONObject2.optString("color").equals(jSONObjectOptJSONObject.optString("color"))) {
                        return true;
                    }
                } else if (jSONObjectOptJSONObject2 != null) {
                    return !TextUtils.isEmpty(jSONObjectOptJSONObject2.optString("color"));
                }
            }
        }
        return false;
    }

    public static boolean isTitleTypeForDef(JSONObject jSONObject) {
        if (jSONObject != null) {
            return !jSONObject.has("type") || "default".equals(jSONObject.opt("type"));
        }
        return false;
    }

    private void jsonCompare(JSONObject jSONObject, JSONObject jSONObject2) {
        jSONObject.keys();
    }

    public static boolean paddingIsChanged(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2.has("padding")) {
            return checkKeyValueIsModify("padding", jSONObject, jSONObject2);
        }
        if (jSONObject2.has(Constants.Name.PADDING_RIGHT)) {
            return checkKeyValueIsModify(Constants.Name.PADDING_RIGHT, jSONObject, jSONObject2);
        }
        if (jSONObject2.has(Constants.Name.PADDING_LEFT)) {
            return checkKeyValueIsModify(Constants.Name.PADDING_LEFT, jSONObject, jSONObject2);
        }
        if (jSONObject2.has(AbsoluteConst.JSON_KEY_PADDING_LEFT)) {
            return checkKeyValueIsModify(AbsoluteConst.JSON_KEY_PADDING_LEFT, jSONObject, jSONObject2);
        }
        if (jSONObject2.has(AbsoluteConst.JSON_KEY_PADDING_RIGHT)) {
            return checkKeyValueIsModify(AbsoluteConst.JSON_KEY_PADDING_RIGHT, jSONObject, jSONObject2);
        }
        return false;
    }

    public static boolean progressIsChanged(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null && jSONObject2.has("progress") && jSONObject != null) {
            if (jSONObject.has("progress") || !jSONObject2.has("progress")) {
                if (jSONObject.has("progress") && jSONObject2.has("progress")) {
                    if ((jSONObject.optJSONObject("progress") == null || Constants.Name.UNDEFINED.equals(jSONObject.optString("progress"))) && jSONObject2.optJSONObject("progress") != null && !Constants.Name.UNDEFINED.equals(jSONObject2.optString("progress"))) {
                        return true;
                    }
                    if (jSONObject.optJSONObject("progress") != null && !Constants.Name.UNDEFINED.equals(jSONObject.optString("progress")) && (jSONObject2.optJSONObject("progress") == null || Constants.Name.UNDEFINED.equals(jSONObject2.optString("progress")))) {
                        return true;
                    }
                    if (jSONObject.optJSONObject("progress") != null && !Constants.Name.UNDEFINED.equals(jSONObject.optString("progress"))) {
                        if ((!Constants.Name.UNDEFINED.equals(jSONObject2.optString("progress"))) & (jSONObject2.optJSONObject("progress") != null)) {
                            String strOptString = jSONObject.optString("height");
                            String strOptString2 = jSONObject.optString("color");
                            String strOptString3 = jSONObject2.optString("height");
                            String strOptString4 = jSONObject2.optString("color");
                            if (!strOptString.equals(strOptString3) || !strOptString2.equals(strOptString4)) {
                                return true;
                            }
                        }
                    }
                }
            } else if (jSONObject2.optJSONObject("progress") != null && Constants.Name.UNDEFINED.equals(jSONObject2.optString("progress"))) {
                return true;
            }
        }
        return false;
    }

    public static boolean redDotChange(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null && jSONObject2.has("redDotColor")) {
            if (jSONObject == null) {
                if (!TextUtils.isEmpty(jSONObject2.optString("redDotColor"))) {
                    return true;
                }
            } else if (jSONObject != null) {
                String strOptString = jSONObject.optString("redDotColor");
                String strOptString2 = jSONObject2.optString("redDotColor");
                if (TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                    return true;
                }
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && !strOptString.equals(strOptString2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void setBackButton(ITitleNView iTitleNView, JSONObject jSONObject, int i) {
        if (iTitleNView != null) {
            if (!jSONObject.has("autoBackButton")) {
                iTitleNView.removeBackButton();
                return;
            }
            if (!jSONObject.optBoolean("autoBackButton")) {
                iTitleNView.removeBackButton();
                return;
            }
            JSONObject jSONObjectOptJSONObject = (!jSONObject.has("backButton") || jSONObject.optJSONObject("backButton") == null || Constants.Name.UNDEFINED.equalsIgnoreCase(jSONObject.optString("backButton"))) ? null : jSONObject.optJSONObject("backButton");
            String strOptString = jSONObject.optString("titlecolor");
            if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("color")) {
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = jSONObject.optString("titleColor");
                }
                if (!TextUtils.isEmpty(strOptString) && strOptString.startsWith("#") && strOptString.length() == 9) {
                    strOptString = "#" + strOptString.substring(3, strOptString.length());
                }
            } else {
                strOptString = jSONObjectOptJSONObject.optString("color");
            }
            if (!TextUtils.isEmpty(strOptString) || strOptString.startsWith("#")) {
                iTitleNView.addBackButton(strOptString, (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("colorPressed")) ? changeColorAlpha(strOptString, 0.3f) : jSONObjectOptJSONObject.optString("colorPressed"), jSONObject.optString("type"), jSONObjectOptJSONObject);
            }
        }
    }

    public static void setBackgroundImage(ITitleNView iTitleNView, JSONObject jSONObject) {
        if (jSONObject != null) {
            iTitleNView.setBackgroundImage(jSONObject.optString(Constants.Name.BACKGROUND_IMAGE));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void setButtons(ITitleNView iTitleNView, JSONObject jSONObject, IWebview iWebview) {
        String str;
        String strOptString;
        String str2;
        int i;
        if (iTitleNView != null && jSONObject.has("buttons")) {
            String strOptString2 = jSONObject.optString("titleColor");
            if (TextUtils.isEmpty(strOptString2)) {
                strOptString2 = jSONObject.optString("titlecolor");
            }
            String strChangeColorAlpha = changeColorAlpha(strOptString2, 1.0f);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("buttons");
            String str3 = "type";
            String strOptString3 = jSONObject.optString("type");
            if (jSONArrayOptJSONArray != null) {
                int i2 = 0;
                while (i2 < jSONArrayOptJSONArray.length()) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                    String strOptString4 = jSONObjectOptJSONObject.optString(str3, "none");
                    String strOptString5 = jSONObjectOptJSONObject.optString("color");
                    String strOptString6 = jSONObjectOptJSONObject.optString("colorPressed");
                    String strOptString7 = jSONObjectOptJSONObject.optString("width");
                    String strOptString8 = jSONObjectOptJSONObject.optString("background", TRANSPARENT_BUTTON_BACKGROUND_COLOR);
                    if ("transparent".equals(strOptString3)) {
                        strOptString5 = TRANSPARENT_BUTTON_TEXT_COLOR;
                        strOptString6 = changeColorAlpha(TRANSPARENT_BUTTON_TEXT_COLOR, 0.3f);
                    } else if (TextUtils.isEmpty(strOptString5)) {
                        strOptString6 = changeColorAlpha(strChangeColorAlpha, 0.3f);
                        strOptString5 = strChangeColorAlpha;
                    } else if (TextUtils.isEmpty(strOptString6)) {
                        strOptString6 = changeColorAlpha(strOptString5, 0.3f);
                    }
                    if (jSONObjectOptJSONObject.has("__cb__")) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("__cb__");
                        strOptString = jSONObjectOptJSONObject2.optString("id");
                        jSONObjectOptJSONObject2.optString("htmlId");
                    } else if (jSONObjectOptJSONObject.has("onClick")) {
                        strOptString = jSONObjectOptJSONObject.optString("onClick");
                    } else if (jSONObjectOptJSONObject.has("onclick")) {
                        strOptString = jSONObjectOptJSONObject.optString("onclick");
                    } else {
                        str = null;
                        String str4 = strOptString3;
                        JSONArray jSONArray = jSONArrayOptJSONArray;
                        String str5 = strChangeColorAlpha;
                        String str6 = str3;
                        int i3 = i2;
                        if ("left".equals(jSONObjectOptJSONObject.optString("float"))) {
                            str2 = str4;
                            i = i3;
                            iTitleNView.addRightButton(jSONObjectOptJSONObject.optString("text"), jSONObjectOptJSONObject.optString(AbsoluteConst.JSON_KEY_TITLE), strOptString5, strOptString6, jSONObjectOptJSONObject.optString(Constants.Name.FONT_WEIGHT), jSONObjectOptJSONObject.optString(Constants.Name.FONT_SIZE), jSONObjectOptJSONObject.optString("fontSrc"), strOptString4, strOptString7, str, iWebview, str2, strOptString8, jSONObjectOptJSONObject.optBoolean("redDot"), jSONObjectOptJSONObject.has("badgeText") ? jSONObjectOptJSONObject.optString("badgeText") : null, jSONObjectOptJSONObject.optBoolean("select", false), jSONObjectOptJSONObject.optString(Constants.Name.MAX_WIDTH));
                        } else {
                            str2 = str4;
                            i = i3;
                            iTitleNView.addLeftButton(jSONObjectOptJSONObject.optString("text"), jSONObjectOptJSONObject.optString(AbsoluteConst.JSON_KEY_TITLE), strOptString5, strOptString6, jSONObjectOptJSONObject.optString(Constants.Name.FONT_WEIGHT), jSONObjectOptJSONObject.optString(Constants.Name.FONT_SIZE), jSONObjectOptJSONObject.optString("fontSrc"), strOptString4, strOptString7, str, iWebview, str2, strOptString8, jSONObjectOptJSONObject.optBoolean("redDot"), jSONObjectOptJSONObject.has("badgeText") ? jSONObjectOptJSONObject.optString("badgeText") : null, jSONObjectOptJSONObject.optBoolean("select", false), jSONObjectOptJSONObject.optString(Constants.Name.MAX_WIDTH));
                        }
                        i2 = i + 1;
                        strOptString3 = str2;
                        jSONArrayOptJSONArray = jSONArray;
                        strChangeColorAlpha = str5;
                        str3 = str6;
                    }
                    str = strOptString;
                    String str42 = strOptString3;
                    JSONArray jSONArray2 = jSONArrayOptJSONArray;
                    String str52 = strChangeColorAlpha;
                    String str62 = str3;
                    int i32 = i2;
                    if ("left".equals(jSONObjectOptJSONObject.optString("float"))) {
                    }
                    i2 = i + 1;
                    strOptString3 = str2;
                    jSONArrayOptJSONArray = jSONArray2;
                    strChangeColorAlpha = str52;
                    str3 = str62;
                }
            }
        }
    }

    public static void setCapsuleButtonStyle(ITitleNView iTitleNView, JSONObject jSONObject) {
        if (iTitleNView == null || jSONObject == null || !jSONObject.has("capsuleButtonStyle")) {
            return;
        }
        iTitleNView.setCapsuleButtonStyle(jSONObject.optJSONObject("capsuleButtonStyle"));
    }

    public static void setHomeButton(ITitleNView iTitleNView, JSONObject jSONObject, int i) {
        if (iTitleNView != null) {
            if (!((jSONObject.has("homeButton") && jSONObject.optBoolean("homeButton")) ? true : i == 5)) {
                iTitleNView.removeHomeButton();
                return;
            }
            String strOptString = jSONObject.optString("titlecolor");
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = jSONObject.optString("titleColor");
            }
            if (!TextUtils.isEmpty(strOptString) && strOptString.startsWith("#") && strOptString.length() == 9) {
                strOptString = "#" + strOptString.substring(3, strOptString.length());
            }
            if (!TextUtils.isEmpty(strOptString) || strOptString.startsWith("#")) {
                iTitleNView.addHomeButton(strOptString, changeColorAlpha(strOptString, 0.3f), jSONObject.optString("type"));
            }
        }
    }

    public static void setProgress(ITitleNView iTitleNView, JSONObject jSONObject) {
        if (iTitleNView != null && jSONObject.has("progress")) {
            if (jSONObject.optJSONObject("progress") == null || Constants.Name.UNDEFINED.equalsIgnoreCase(jSONObject.optString("progress"))) {
                iTitleNView.setProgress("", "");
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("progress");
            String strOptString = jSONObjectOptJSONObject.optString("height");
            if (!jSONObjectOptJSONObject.has("height") || "".equals(strOptString)) {
                strOptString = "2px";
            }
            String strOptString2 = jSONObjectOptJSONObject.optString("color");
            if (!jSONObjectOptJSONObject.has("color") || "".equals(strOptString2)) {
                strOptString2 = "#00FF00";
            }
            iTitleNView.setProgress(strOptString, strOptString2);
        }
    }

    public static void setRedDotColor(ITitleNView iTitleNView, JSONObject jSONObject) {
        if (jSONObject != null) {
            iTitleNView.setRedDotColor(PdrUtil.stringToColor(jSONObject.optString("redDotColor")));
        }
    }

    public static void setSearchInput(ITitleNView iTitleNView, JSONObject jSONObject, IWebview iWebview) {
        if (iTitleNView == null) {
            return;
        }
        if (!jSONObject.has("searchInput")) {
            iTitleNView.clearSearchInput();
        } else {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("searchInput");
            iTitleNView.addSearchInput(jSONObjectOptJSONObject.optString(AbsoluteConst.JSON_KEY_ALIGN), jSONObjectOptJSONObject.optString("backgroundColor"), jSONObjectOptJSONObject.optString(Constants.Name.BORDER_RADIUS, "0px"), jSONObjectOptJSONObject.optString(Constants.Name.PLACEHOLDER), jSONObjectOptJSONObject.optString(Constants.Name.PLACEHOLDER_COLOR, "#CCCCCC"), jSONObjectOptJSONObject.optString("color", "#000000"), jSONObjectOptJSONObject.optBoolean(Constants.Name.DISABLED, false), jSONObjectOptJSONObject.optBoolean("autoFocus", false), iWebview);
        }
    }

    public static void setShadow(ITitleNView iTitleNView, JSONObject jSONObject) {
        if (iTitleNView == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("shadow");
        if (jSONObjectOptJSONObject != null) {
            iTitleNView.setShadow(jSONObjectOptJSONObject);
        } else {
            iTitleNView.setShadow(new JSONObject());
        }
    }

    public static void setSplitLine(ITitleNView iTitleNView, IWebview iWebview, JSONObject jSONObject, JSONObject jSONObject2, boolean z, String str) throws JSONException {
        if (iTitleNView != null) {
            if (jSONObject2 == null) {
                if (jSONObject != null) {
                    iTitleNView.removeSplitLine();
                    return;
                }
                return;
            }
            JSONObject jSONObjectCombinJSONObject = JSONUtil.combinJSONObject(jSONObject, jSONObject2);
            String strOptString = jSONObjectCombinJSONObject.optString("color");
            if ((jSONObjectCombinJSONObject.has("color") && "".equals(strOptString)) || !jSONObjectCombinJSONObject.has("color")) {
                strOptString = "#CCCCCC";
            }
            if (z && "transparent".equals(str)) {
                strOptString = changeColorAlpha(strOptString, 0.0f);
            }
            try {
                if ("transparent".equals(str) && iWebview.obtainWindowView().getScrollY() == 0) {
                    strOptString = changeColorAlpha(strOptString, 0.0f);
                }
            } catch (Exception unused) {
            }
            String strOptString2 = jSONObjectCombinJSONObject.optString("height");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            if (TextUtils.isEmpty(strOptString2)) {
                strOptString2 = "1px";
            }
            iTitleNView.setSplitLine(strOptString2, strOptString);
        }
    }

    public static void setSubTitleIcon(ITitleNView iTitleNView, JSONObject jSONObject) {
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("titleColor");
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = jSONObject.optString("titlecolor");
            }
            iTitleNView.setIconSubTitleStyle(jSONObject.optString("titleIcon"), jSONObject.optString("titleIconRadius"), jSONObject.optString("subtitleText"), jSONObject.optString("subtitleColor"), jSONObject.optString("subtitleSize"), jSONObject.optString("subtitleOverflow"), strOptString, jSONObject.optString("titleAlign"), jSONObject.optString("titleIconWidth"));
        }
    }

    public static void setTitleAlign(ITitleNView iTitleNView, JSONObject jSONObject) {
        if (jSONObject != null) {
            iTitleNView.setTitleAlign(jSONObject.optString("titleAlign"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void setTitleNViewButtonStyle(ITitleNView iTitleNView, String str, JSONObject jSONObject, IFrameView iFrameView) throws JSONException, NumberFormatException {
        int i;
        String str2;
        String strOptString;
        JSONObject jSONObject2;
        JSONArray jSONArrayOptJSONArray;
        String str3;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        IWebview iWebviewObtainWebView;
        String strOptString8;
        JSONObject jSONObjectOptJSONObject;
        try {
            i = Integer.parseInt(str);
        } catch (Exception unused) {
            i = -1;
        }
        if (jSONObject != null) {
            String strOptString9 = "";
            String strOptString10 = jSONObject.optString("type", "");
            String strOptString11 = jSONObject.optString("color");
            String strOptString12 = jSONObject.optString("colorPressed");
            String strOptString13 = jSONObject.optString("width");
            String strOptString14 = jSONObject.optString("background");
            if (!PdrUtil.isEmpty(strOptString11) && PdrUtil.isEmpty(strOptString12)) {
                strOptString12 = changeColorAlpha(strOptString11, 0.3f);
            }
            String str4 = strOptString12;
            if (jSONObject.has("__cb__")) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("__cb__");
                strOptString = jSONObjectOptJSONObject2.optString("id");
                jSONObjectOptJSONObject2.optString("htmlId");
            } else if (jSONObject.has("onClick")) {
                strOptString = jSONObject.optString("onClick");
            } else {
                if (!jSONObject.has("onclick")) {
                    str2 = null;
                    AdaFrameItem adaFrameItem = (AdaFrameItem) iFrameView;
                    jSONObject2 = adaFrameItem.obtainFrameOptions().titleNView;
                    jSONArrayOptJSONArray = jSONObject2.optJSONArray("buttons");
                    if (jSONArrayOptJSONArray != null && i < jSONArrayOptJSONArray.length() && i >= 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i)) != null) {
                        strOptString9 = jSONObjectOptJSONObject.optString("width");
                    }
                    str3 = strOptString9;
                    strOptString2 = jSONObject.optString("text");
                    strOptString3 = jSONObject.optString(AbsoluteConst.JSON_KEY_TITLE);
                    strOptString4 = jSONObject.optString(Constants.Name.FONT_WEIGHT);
                    strOptString5 = jSONObject.optString(Constants.Name.FONT_SIZE);
                    strOptString6 = jSONObject.optString("fontSrc");
                    strOptString7 = null;
                    iWebviewObtainWebView = iFrameView.obtainWebView();
                    strOptString8 = jSONObject.optString("redDot");
                    if (jSONObject.has("badgeText")) {
                        strOptString7 = jSONObject.optString("badgeText");
                    }
                    if (iTitleNView.setTitleNViewButtonStyle(i, strOptString2, strOptString3, strOptString11, str4, strOptString4, strOptString5, strOptString6, strOptString10, str2, iWebviewObtainWebView, strOptString14, strOptString8, strOptString7, jSONObject.optString("select"), strOptString13, jSONObject2.optString("type"), jSONObject.optString(Constants.Name.MAX_WIDTH), str3) || jSONArrayOptJSONArray == null || i >= jSONArrayOptJSONArray.length() || i < 0) {
                        return;
                    }
                    JSONUtil.combinJSONObject(jSONArrayOptJSONArray.optJSONObject(i), jSONObject);
                    adaFrameItem.obtainFrameOptions().setTitleNView(jSONObject2, iFrameView.obtainWebView());
                    return;
                }
                strOptString = jSONObject.optString("onclick");
            }
            str2 = strOptString;
            AdaFrameItem adaFrameItem2 = (AdaFrameItem) iFrameView;
            jSONObject2 = adaFrameItem2.obtainFrameOptions().titleNView;
            jSONArrayOptJSONArray = jSONObject2.optJSONArray("buttons");
            if (jSONArrayOptJSONArray != null) {
                strOptString9 = jSONObjectOptJSONObject.optString("width");
            }
            str3 = strOptString9;
            strOptString2 = jSONObject.optString("text");
            strOptString3 = jSONObject.optString(AbsoluteConst.JSON_KEY_TITLE);
            strOptString4 = jSONObject.optString(Constants.Name.FONT_WEIGHT);
            strOptString5 = jSONObject.optString(Constants.Name.FONT_SIZE);
            strOptString6 = jSONObject.optString("fontSrc");
            strOptString7 = null;
            iWebviewObtainWebView = iFrameView.obtainWebView();
            strOptString8 = jSONObject.optString("redDot");
            if (jSONObject.has("badgeText")) {
            }
            if (iTitleNView.setTitleNViewButtonStyle(i, strOptString2, strOptString3, strOptString11, str4, strOptString4, strOptString5, strOptString6, strOptString10, str2, iWebviewObtainWebView, strOptString14, strOptString8, strOptString7, jSONObject.optString("select"), strOptString13, jSONObject2.optString("type"), jSONObject.optString(Constants.Name.MAX_WIDTH), str3)) {
            }
        }
    }

    public static void setTitleNViewPadding(ITitleNView iTitleNView, IWebview iWebview, JSONObject jSONObject) {
        int iConvertToScreenInt;
        int iConvertToScreenInt2;
        if (jSONObject.has("padding")) {
            iConvertToScreenInt2 = PdrUtil.convertToScreenInt(jSONObject.optString("padding"), 0, 0, iWebview.getScale());
            iConvertToScreenInt = PdrUtil.convertToScreenInt(jSONObject.optString("padding"), 0, 0, iWebview.getScale());
        } else {
            iConvertToScreenInt = 0;
            iConvertToScreenInt2 = 0;
        }
        if (jSONObject.has(Constants.Name.PADDING_LEFT)) {
            iConvertToScreenInt2 = PdrUtil.convertToScreenInt(jSONObject.optString(Constants.Name.PADDING_LEFT), 0, 0, iWebview.getScale());
        } else if (jSONObject.has(AbsoluteConst.JSON_KEY_PADDING_LEFT)) {
            iConvertToScreenInt2 = PdrUtil.convertToScreenInt(jSONObject.optString(AbsoluteConst.JSON_KEY_PADDING_LEFT), 0, 0, iWebview.getScale());
        }
        if (jSONObject.has(Constants.Name.PADDING_RIGHT)) {
            iConvertToScreenInt = PdrUtil.convertToScreenInt(jSONObject.optString(Constants.Name.PADDING_RIGHT), 0, 0, iWebview.getScale());
        } else if (jSONObject.has(AbsoluteConst.JSON_KEY_PADDING_RIGHT)) {
            iConvertToScreenInt = PdrUtil.convertToScreenInt(jSONObject.optString(AbsoluteConst.JSON_KEY_PADDING_RIGHT), 0, 0, iWebview.getScale());
        }
        iTitleNView.setTitleNViewPadding(iConvertToScreenInt2, 0, iConvertToScreenInt, 0);
    }

    public static void setTitleNViewSearchInputFocus(ITitleNView iTitleNView, String str) {
        iTitleNView.setSearchInputFocus(Boolean.parseBoolean(str));
    }

    public static void setTitleNViewSearchInputText(ITitleNView iTitleNView, String str) {
        iTitleNView.setTitleNViewSearchInputText(str);
    }

    public static boolean splitLineIsChanged(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null && jSONObject2.has("splitLine")) {
            JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("splitLine") : null;
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("splitLine");
            if (jSONObjectOptJSONObject == null && jSONObjectOptJSONObject2 != null) {
                return true;
            }
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 == null) {
                return true;
            }
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 != null) {
                String strOptString = jSONObjectOptJSONObject.optString("color");
                String strOptString2 = jSONObjectOptJSONObject2.optString("color");
                if (strOptString == null && strOptString2 != null) {
                    return true;
                }
                if (strOptString != null && strOptString2 != null && !strOptString.equals(strOptString2)) {
                    return true;
                }
                String strOptString3 = jSONObjectOptJSONObject.optString("height");
                String strOptString4 = jSONObjectOptJSONObject2.optString("height");
                if (strOptString3 == null && strOptString4 != null) {
                    return true;
                }
                if (strOptString3 != null && strOptString4 != null && !strOptString3.equals(strOptString4)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void startProcess(ITitleNView iTitleNView) {
        if (iTitleNView == null) {
            return;
        }
        iTitleNView.startProgress();
    }

    public static void stopProcess(ITitleNView iTitleNView) {
        if (iTitleNView == null) {
            return;
        }
        iTitleNView.stopProgress();
    }

    public static boolean subTitleIconChanged(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            return false;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return (jSONObject2.optString("titleIcon").equals(jSONObject.optString("titleIcon")) && jSONObject2.optString("titleIconRadius").equals(jSONObject.optString("titleIconRadius")) && jSONObject2.optString("subtitleText").equals(jSONObject.optString("subtitleText")) && jSONObject2.optString("subtitleColor").equals(jSONObject.optString("subtitleColor")) && jSONObject2.optString("subtitleSize").equals(jSONObject.optString("subtitleSize")) && jSONObject2.optString("subtitleOverflow").equals(jSONObject.optString("subtitleOverflow"))) ? false : true;
    }

    public static boolean titleAlignIsChanged(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null && jSONObject2.has("titleAlign")) {
            if (jSONObject == null) {
                return !TextUtils.isEmpty(jSONObject2.optString("titleAlign"));
            }
            String strOptString = jSONObject.optString("titleAlign");
            String strOptString2 = jSONObject2.optString("titleAlign");
            if (TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                return true;
            }
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && !strOptString.equals(strOptString2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean titleColorIsChanged(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null && (jSONObject2.has("titleColor") || jSONObject2.has("titlecolor"))) {
            if (jSONObject == null && ((jSONObject2.has("titleColor") && !TextUtils.isEmpty(jSONObject2.optString("titleColor"))) || (jSONObject2.has("titlecolor") && !TextUtils.isEmpty(jSONObject2.optString("titlecolor"))))) {
                return true;
            }
            if (jSONObject != null) {
                if (jSONObject.has("titleColor")) {
                    String strOptString = jSONObject.optString("titleColor");
                    if (jSONObject2.has("titleColor")) {
                        String strOptString2 = jSONObject2.optString("titleColor");
                        if (TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                            return true;
                        }
                        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && !strOptString.equals(strOptString2)) {
                            return true;
                        }
                    } else if (jSONObject2.has("titlecolor")) {
                        String strOptString3 = jSONObject2.optString("titlecolor");
                        if (TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString3)) {
                            return true;
                        }
                        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString3) && !strOptString.equals(strOptString3)) {
                            return true;
                        }
                    }
                } else if (jSONObject.has("titlecolor")) {
                    String strOptString4 = jSONObject.optString("titlecolor");
                    if (jSONObject2.has("titleColor")) {
                        String strOptString5 = jSONObject2.optString("titleColor");
                        if (TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString5)) {
                            return true;
                        }
                        if (!TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString5) && !strOptString4.equals(strOptString5)) {
                            return true;
                        }
                    } else if (jSONObject2.has("titlecolor")) {
                        String strOptString6 = jSONObject2.optString("titlecolor");
                        if (TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString6)) {
                            return true;
                        }
                        if (!TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString6) && !strOptString4.equals(strOptString6)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean titleIsChanged(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null && (jSONObject2.has("titleText") || jSONObject2.has("titletext"))) {
            if (jSONObject == null && ((jSONObject2.has("titleText") && !TextUtils.isEmpty(jSONObject2.optString("titleText"))) || (jSONObject2.has("titletext") && !TextUtils.isEmpty(jSONObject2.optString("titletext"))))) {
                return true;
            }
            if (jSONObject != null) {
                if (jSONObject.has("titleText")) {
                    String strOptString = jSONObject.optString("titleText");
                    if (jSONObject2.has("titleText")) {
                        String strOptString2 = jSONObject2.optString("titleText");
                        if ((!TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) && !TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                            strOptString.equals(strOptString2);
                            return true;
                        }
                    } else if (jSONObject2.has("titletext")) {
                        String strOptString3 = jSONObject2.optString("titletext");
                        if ((!TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString3)) && !TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString3)) {
                            strOptString.equals(strOptString3);
                            return true;
                        }
                    }
                } else if (jSONObject.has("titletext")) {
                    String strOptString4 = jSONObject.optString("titletext");
                    if (jSONObject2.has("titleText")) {
                        String strOptString5 = jSONObject2.optString("titleText");
                        if ((!TextUtils.isEmpty(strOptString4) || TextUtils.isEmpty(strOptString5)) && !TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString5)) {
                            strOptString4.equals(strOptString5);
                            return true;
                        }
                    } else if (jSONObject2.has("titletext")) {
                        String strOptString6 = jSONObject2.optString("titletext");
                        if ((!TextUtils.isEmpty(strOptString4) || TextUtils.isEmpty(strOptString6)) && !TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString6)) {
                            strOptString4.equals(strOptString6);
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static void titleNViewButtonBadge(ITitleNView iTitleNView, JSONObject jSONObject, boolean z) {
        iTitleNView.setBadgeText(jSONObject, z);
    }

    public static void titleNViewButtonRedDot(ITitleNView iTitleNView, JSONObject jSONObject, boolean z) {
        iTitleNView.setRedDot(jSONObject, z);
    }

    public static boolean titleNViewStyleNoTitle(JSONObject jSONObject) {
        if (jSONObject == null) {
            return true;
        }
        if (jSONObject.has("titleText") || jSONObject.has("titletext")) {
            return jSONObject.has("titleText") ? TextUtils.isEmpty(jSONObject.optString("titleText")) : jSONObject.has("titletext") && TextUtils.isEmpty(jSONObject.optString("titletext"));
        }
        return true;
    }

    public static boolean titleOverflowIsChanged(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null && jSONObject2.has("titleOverflow")) {
            if (jSONObject == null && jSONObject2.has("titleOverflow") && !TextUtils.isEmpty(jSONObject2.optString("titleOverflow"))) {
                return true;
            }
            if (jSONObject != null) {
                if (jSONObject.has("titleOverflow")) {
                    if (jSONObject.has("titleOverflow")) {
                        String strOptString = jSONObject.optString("titleOverflow");
                        if (jSONObject2.has("titleOverflow")) {
                            String strOptString2 = jSONObject2.optString("titleOverflow");
                            if (TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                                return true;
                            }
                            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && !strOptString.equals(strOptString2)) {
                                return true;
                            }
                        }
                    }
                } else if (jSONObject2.has("titleOverflow") && !TextUtils.isEmpty(jSONObject2.optString("titleOverflow"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean titleSizeIsChanged(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null && (jSONObject2.has("titleSize") || jSONObject2.has("titlesize"))) {
            if (jSONObject == null && ((jSONObject2.has("titleSize") && !TextUtils.isEmpty(jSONObject2.optString("titleSize"))) || (jSONObject2.has("titlesize") && !TextUtils.isEmpty(jSONObject2.optString("titlesize"))))) {
                return true;
            }
            if (jSONObject != null) {
                if (jSONObject.has("titleSize")) {
                    String strOptString = jSONObject.optString("titleSize");
                    if (jSONObject2.has("titleSize")) {
                        String strOptString2 = jSONObject2.optString("titleSize");
                        if (TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                            return true;
                        }
                        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && !strOptString.equals(strOptString2)) {
                            return true;
                        }
                    } else if (jSONObject2.has("titlesize")) {
                        String strOptString3 = jSONObject2.optString("titlesize");
                        if (TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString3)) {
                            return true;
                        }
                        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString3) && !strOptString.equals(strOptString3)) {
                            return true;
                        }
                    }
                } else if (jSONObject.has("titlesize")) {
                    String strOptString4 = jSONObject.optString("titlesize");
                    if (jSONObject2.has("titleSize")) {
                        String strOptString5 = jSONObject2.optString("titleSize");
                        if (TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString5)) {
                            return true;
                        }
                        if (!TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString5) && !strOptString4.equals(strOptString5)) {
                            return true;
                        }
                    } else if (jSONObject2.has("titlesize")) {
                        String strOptString6 = jSONObject2.optString("titlesize");
                        if (TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString6)) {
                            return true;
                        }
                        if (!TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString6) && !strOptString4.equals(strOptString6)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f A[Catch: Exception -> 0x02d7, TryCatch #1 {Exception -> 0x02d7, blocks: (B:4:0x0010, B:6:0x0033, B:11:0x0044, B:13:0x0052, B:15:0x005b, B:17:0x0065, B:21:0x0071, B:26:0x007f, B:41:0x00d3, B:42:0x00d6, B:44:0x00db, B:51:0x00eb, B:50:0x00e8, B:53:0x00f7, B:56:0x0109, B:58:0x010f, B:60:0x0115, B:62:0x011b, B:65:0x013a, B:67:0x0140, B:69:0x0146, B:74:0x0162, B:76:0x0170, B:78:0x0176, B:80:0x017c, B:82:0x018a, B:83:0x018f, B:85:0x0195, B:87:0x019c, B:90:0x01b3, B:92:0x01b9, B:94:0x01bf, B:96:0x01cd, B:100:0x01dd, B:97:0x01d3, B:99:0x01d9, B:101:0x01e0, B:102:0x01e3, B:104:0x01f5, B:106:0x01fb, B:108:0x0201, B:110:0x0207, B:112:0x0215, B:116:0x0225, B:118:0x022c, B:120:0x023f, B:122:0x024a, B:124:0x0259, B:126:0x0272, B:129:0x0279, B:131:0x027f, B:133:0x0285, B:135:0x0293, B:139:0x02a9, B:143:0x02ba, B:145:0x02c5, B:146:0x02cd, B:142:0x02b6, B:136:0x029c, B:138:0x02a5, B:125:0x0268, B:121:0x0247, B:113:0x021b, B:115:0x0221, B:27:0x0091, B:29:0x0097, B:31:0x00a5, B:33:0x00b2, B:35:0x00b8, B:39:0x00c9, B:38:0x00c5, B:8:0x0039, B:10:0x003f, B:47:0x00e3, B:140:0x02b1), top: B:154:0x0010, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091 A[Catch: Exception -> 0x02d7, TryCatch #1 {Exception -> 0x02d7, blocks: (B:4:0x0010, B:6:0x0033, B:11:0x0044, B:13:0x0052, B:15:0x005b, B:17:0x0065, B:21:0x0071, B:26:0x007f, B:41:0x00d3, B:42:0x00d6, B:44:0x00db, B:51:0x00eb, B:50:0x00e8, B:53:0x00f7, B:56:0x0109, B:58:0x010f, B:60:0x0115, B:62:0x011b, B:65:0x013a, B:67:0x0140, B:69:0x0146, B:74:0x0162, B:76:0x0170, B:78:0x0176, B:80:0x017c, B:82:0x018a, B:83:0x018f, B:85:0x0195, B:87:0x019c, B:90:0x01b3, B:92:0x01b9, B:94:0x01bf, B:96:0x01cd, B:100:0x01dd, B:97:0x01d3, B:99:0x01d9, B:101:0x01e0, B:102:0x01e3, B:104:0x01f5, B:106:0x01fb, B:108:0x0201, B:110:0x0207, B:112:0x0215, B:116:0x0225, B:118:0x022c, B:120:0x023f, B:122:0x024a, B:124:0x0259, B:126:0x0272, B:129:0x0279, B:131:0x027f, B:133:0x0285, B:135:0x0293, B:139:0x02a9, B:143:0x02ba, B:145:0x02c5, B:146:0x02cd, B:142:0x02b6, B:136:0x029c, B:138:0x02a5, B:125:0x0268, B:121:0x0247, B:113:0x021b, B:115:0x0221, B:27:0x0091, B:29:0x0097, B:31:0x00a5, B:33:0x00b2, B:35:0x00b8, B:39:0x00c9, B:38:0x00c5, B:8:0x0039, B:10:0x003f, B:47:0x00e3, B:140:0x02b1), top: B:154:0x0010, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3 A[Catch: Exception -> 0x02d7, TryCatch #1 {Exception -> 0x02d7, blocks: (B:4:0x0010, B:6:0x0033, B:11:0x0044, B:13:0x0052, B:15:0x005b, B:17:0x0065, B:21:0x0071, B:26:0x007f, B:41:0x00d3, B:42:0x00d6, B:44:0x00db, B:51:0x00eb, B:50:0x00e8, B:53:0x00f7, B:56:0x0109, B:58:0x010f, B:60:0x0115, B:62:0x011b, B:65:0x013a, B:67:0x0140, B:69:0x0146, B:74:0x0162, B:76:0x0170, B:78:0x0176, B:80:0x017c, B:82:0x018a, B:83:0x018f, B:85:0x0195, B:87:0x019c, B:90:0x01b3, B:92:0x01b9, B:94:0x01bf, B:96:0x01cd, B:100:0x01dd, B:97:0x01d3, B:99:0x01d9, B:101:0x01e0, B:102:0x01e3, B:104:0x01f5, B:106:0x01fb, B:108:0x0201, B:110:0x0207, B:112:0x0215, B:116:0x0225, B:118:0x022c, B:120:0x023f, B:122:0x024a, B:124:0x0259, B:126:0x0272, B:129:0x0279, B:131:0x027f, B:133:0x0285, B:135:0x0293, B:139:0x02a9, B:143:0x02ba, B:145:0x02c5, B:146:0x02cd, B:142:0x02b6, B:136:0x029c, B:138:0x02a5, B:125:0x0268, B:121:0x0247, B:113:0x021b, B:115:0x0221, B:27:0x0091, B:29:0x0097, B:31:0x00a5, B:33:0x00b2, B:35:0x00b8, B:39:0x00c9, B:38:0x00c5, B:8:0x0039, B:10:0x003f, B:47:0x00e3, B:140:0x02b1), top: B:154:0x0010, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00db A[Catch: Exception -> 0x02d7, TRY_LEAVE, TryCatch #1 {Exception -> 0x02d7, blocks: (B:4:0x0010, B:6:0x0033, B:11:0x0044, B:13:0x0052, B:15:0x005b, B:17:0x0065, B:21:0x0071, B:26:0x007f, B:41:0x00d3, B:42:0x00d6, B:44:0x00db, B:51:0x00eb, B:50:0x00e8, B:53:0x00f7, B:56:0x0109, B:58:0x010f, B:60:0x0115, B:62:0x011b, B:65:0x013a, B:67:0x0140, B:69:0x0146, B:74:0x0162, B:76:0x0170, B:78:0x0176, B:80:0x017c, B:82:0x018a, B:83:0x018f, B:85:0x0195, B:87:0x019c, B:90:0x01b3, B:92:0x01b9, B:94:0x01bf, B:96:0x01cd, B:100:0x01dd, B:97:0x01d3, B:99:0x01d9, B:101:0x01e0, B:102:0x01e3, B:104:0x01f5, B:106:0x01fb, B:108:0x0201, B:110:0x0207, B:112:0x0215, B:116:0x0225, B:118:0x022c, B:120:0x023f, B:122:0x024a, B:124:0x0259, B:126:0x0272, B:129:0x0279, B:131:0x027f, B:133:0x0285, B:135:0x0293, B:139:0x02a9, B:143:0x02ba, B:145:0x02c5, B:146:0x02cd, B:142:0x02b6, B:136:0x029c, B:138:0x02a5, B:125:0x0268, B:121:0x0247, B:113:0x021b, B:115:0x0221, B:27:0x0091, B:29:0x0097, B:31:0x00a5, B:33:0x00b2, B:35:0x00b8, B:39:0x00c9, B:38:0x00c5, B:8:0x0039, B:10:0x003f, B:47:0x00e3, B:140:0x02b1), top: B:154:0x0010, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f7 A[Catch: Exception -> 0x02d7, TRY_LEAVE, TryCatch #1 {Exception -> 0x02d7, blocks: (B:4:0x0010, B:6:0x0033, B:11:0x0044, B:13:0x0052, B:15:0x005b, B:17:0x0065, B:21:0x0071, B:26:0x007f, B:41:0x00d3, B:42:0x00d6, B:44:0x00db, B:51:0x00eb, B:50:0x00e8, B:53:0x00f7, B:56:0x0109, B:58:0x010f, B:60:0x0115, B:62:0x011b, B:65:0x013a, B:67:0x0140, B:69:0x0146, B:74:0x0162, B:76:0x0170, B:78:0x0176, B:80:0x017c, B:82:0x018a, B:83:0x018f, B:85:0x0195, B:87:0x019c, B:90:0x01b3, B:92:0x01b9, B:94:0x01bf, B:96:0x01cd, B:100:0x01dd, B:97:0x01d3, B:99:0x01d9, B:101:0x01e0, B:102:0x01e3, B:104:0x01f5, B:106:0x01fb, B:108:0x0201, B:110:0x0207, B:112:0x0215, B:116:0x0225, B:118:0x022c, B:120:0x023f, B:122:0x024a, B:124:0x0259, B:126:0x0272, B:129:0x0279, B:131:0x027f, B:133:0x0285, B:135:0x0293, B:139:0x02a9, B:143:0x02ba, B:145:0x02c5, B:146:0x02cd, B:142:0x02b6, B:136:0x029c, B:138:0x02a5, B:125:0x0268, B:121:0x0247, B:113:0x021b, B:115:0x0221, B:27:0x0091, B:29:0x0097, B:31:0x00a5, B:33:0x00b2, B:35:0x00b8, B:39:0x00c9, B:38:0x00c5, B:8:0x0039, B:10:0x003f, B:47:0x00e3, B:140:0x02b1), top: B:154:0x0010, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0109 A[Catch: Exception -> 0x02d7, TRY_ENTER, TryCatch #1 {Exception -> 0x02d7, blocks: (B:4:0x0010, B:6:0x0033, B:11:0x0044, B:13:0x0052, B:15:0x005b, B:17:0x0065, B:21:0x0071, B:26:0x007f, B:41:0x00d3, B:42:0x00d6, B:44:0x00db, B:51:0x00eb, B:50:0x00e8, B:53:0x00f7, B:56:0x0109, B:58:0x010f, B:60:0x0115, B:62:0x011b, B:65:0x013a, B:67:0x0140, B:69:0x0146, B:74:0x0162, B:76:0x0170, B:78:0x0176, B:80:0x017c, B:82:0x018a, B:83:0x018f, B:85:0x0195, B:87:0x019c, B:90:0x01b3, B:92:0x01b9, B:94:0x01bf, B:96:0x01cd, B:100:0x01dd, B:97:0x01d3, B:99:0x01d9, B:101:0x01e0, B:102:0x01e3, B:104:0x01f5, B:106:0x01fb, B:108:0x0201, B:110:0x0207, B:112:0x0215, B:116:0x0225, B:118:0x022c, B:120:0x023f, B:122:0x024a, B:124:0x0259, B:126:0x0272, B:129:0x0279, B:131:0x027f, B:133:0x0285, B:135:0x0293, B:139:0x02a9, B:143:0x02ba, B:145:0x02c5, B:146:0x02cd, B:142:0x02b6, B:136:0x029c, B:138:0x02a5, B:125:0x0268, B:121:0x0247, B:113:0x021b, B:115:0x0221, B:27:0x0091, B:29:0x0097, B:31:0x00a5, B:33:0x00b2, B:35:0x00b8, B:39:0x00c9, B:38:0x00c5, B:8:0x0039, B:10:0x003f, B:47:0x00e3, B:140:0x02b1), top: B:154:0x0010, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void updateTitleNViewStatus(ITitleNView iTitleNView, IWebview iWebview, float f, JSONObject jSONObject, float f2) throws JSONException {
        String strOptString;
        int titleColor;
        JSONObject jSONObjectOptJSONObject;
        String strOptString2;
        String str;
        float f3;
        String strChangeColorAlpha;
        int iChangeColorAlpha;
        String strChangeColorAlpha2;
        int iChangeColorAlpha2;
        String strOptString3;
        String strColor2Color;
        int iStringToColor;
        String strOptString4;
        String strOptString5;
        if (iTitleNView == null) {
            return;
        }
        try {
            String strOptString6 = jSONObject.optString("backgroundColor");
            JSONObject jSONObject2 = new JSONObject(iTitleNView.getStatusBarColor());
            int iOptInt = jSONObject2.optInt("color");
            boolean zOptBoolean = jSONObject2.optBoolean("alpha");
            String strOptString7 = jSONObject.optString("titleColor");
            if (jSONObject.has("titleColor")) {
                strOptString = jSONObject.optString("titleColor");
            } else {
                if (jSONObject.has("titlecolor")) {
                    strOptString = jSONObject.optString("titlecolor");
                }
                String str2 = strOptString7;
                titleColor = iTitleNView.getTitleColor();
                jSONObjectOptJSONObject = jSONObject.optJSONObject("splitLine");
                if (jSONObjectOptJSONObject != null || Constants.Name.UNDEFINED.equals(jSONObjectOptJSONObject)) {
                    strOptString2 = null;
                } else {
                    strOptString2 = jSONObjectOptJSONObject.optString("color");
                    if (!jSONObjectOptJSONObject.has("color") || "".equals(strOptString2)) {
                        strOptString2 = "#CCCCCC";
                    }
                }
                str = TextUtils.isEmpty(strOptString2) ? null : strOptString2;
                if (f != 0.0f) {
                    String strChangeColorAlpha3 = changeColorAlpha(strOptString6, 0.0f);
                    iOptInt = changeColorAlpha(iOptInt, 0.0f);
                    iChangeColorAlpha2 = changeColorAlpha(titleColor, 0.0f);
                    strChangeColorAlpha2 = changeColorAlpha(strOptString2, 0.0f);
                    strChangeColorAlpha = strChangeColorAlpha3;
                } else {
                    float f4 = f / f2;
                    if (f4 < 1.0f) {
                        f3 = 255.0f;
                        strChangeColorAlpha = ((float) getColorAlpha(strOptString6)) / 255.0f > f4 ? changeColorAlpha(strOptString6, f4) : strOptString6;
                        if (Color.alpha(iOptInt) / 255.0f > f4 || zOptBoolean) {
                            iOptInt = changeColorAlpha(iOptInt, f4);
                        }
                        iChangeColorAlpha = changeColorAlpha(titleColor, f4);
                        strChangeColorAlpha2 = changeColorAlpha(strOptString2, f4);
                        if (titleColor != iChangeColorAlpha) {
                            iTitleNView.setTitleColor(iChangeColorAlpha);
                        }
                        iTitleNView.setStatusBarColor(iOptInt);
                        if (str != null && !str.equalsIgnoreCase(strChangeColorAlpha2)) {
                            if (jSONObjectOptJSONObject != null) {
                                try {
                                    jSONObjectOptJSONObject.put("color", strChangeColorAlpha2);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                            setSplitLine(iTitleNView, iWebview, jSONObjectOptJSONObject, jSONObjectOptJSONObject, false, "");
                        }
                        if (strOptString6 != null) {
                            iTitleNView.setBackgroundColor(strChangeColorAlpha);
                        }
                        if (f == 0.0f) {
                            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("backButton");
                            iTitleNView.setBackButtonColor((jSONObjectOptJSONObject2 == null || !jSONObjectOptJSONObject2.has("background")) ? TRANSPARENT_BUTTON_BACKGROUND_COLOR : jSONObjectOptJSONObject2.optString("background"), changeColorAlpha(TRANSPARENT_BUTTON_TEXT_COLOR, 1.0f), changeColorAlpha(TRANSPARENT_BUTTON_TEXT_COLOR, 0.3f));
                            iTitleNView.setHomeButtonColor(TRANSPARENT_BUTTON_BACKGROUND_COLOR, changeColorAlpha(TRANSPARENT_BUTTON_TEXT_COLOR, 1.0f), changeColorAlpha(TRANSPARENT_BUTTON_TEXT_COLOR, 0.3f));
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("buttons");
                            if (jSONArrayOptJSONArray != null) {
                                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                                    if (jSONObjectOptJSONObject3 != null) {
                                        iTitleNView.setButtonColorByIndex(i, jSONObjectOptJSONObject3.optString("background", TRANSPARENT_BUTTON_BACKGROUND_COLOR), changeColorAlpha(TRANSPARENT_BUTTON_TEXT_COLOR, 1.0f), changeColorAlpha(TRANSPARENT_BUTTON_TEXT_COLOR, 0.3f));
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        if (f2 <= f) {
                            String strChangeColorAlpha4 = changeColorAlpha(str2, 1.0f);
                            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("backButton");
                            String strChangeColorAlpha5 = changeColorAlpha(strChangeColorAlpha4, 0.3f);
                            if (jSONObjectOptJSONObject4 == null || !(jSONObjectOptJSONObject4.has("color") || jSONObjectOptJSONObject4.has("colorPressed"))) {
                                strOptString4 = strChangeColorAlpha5;
                                strOptString5 = strChangeColorAlpha4;
                            } else {
                                strOptString5 = jSONObjectOptJSONObject4.optString("color");
                                strOptString4 = jSONObjectOptJSONObject4.optString("colorPressed");
                                if (TextUtils.isEmpty(strOptString5)) {
                                    strChangeColorAlpha5 = changeColorAlpha(strChangeColorAlpha4, 0.3f);
                                    strOptString4 = strChangeColorAlpha5;
                                    strOptString5 = strChangeColorAlpha4;
                                } else if (TextUtils.isEmpty(strOptString4)) {
                                    strOptString4 = changeColorAlpha(strOptString5, 0.3f);
                                }
                            }
                            iTitleNView.setBackButtonColor("#00333333", strOptString5, strOptString4);
                            iTitleNView.setHomeButtonColor("#00333333", changeColorAlpha(strChangeColorAlpha4, 1.0f), changeColorAlpha(strChangeColorAlpha4, 0.3f));
                            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("buttons");
                            if (jSONArrayOptJSONArray2 != null) {
                                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                    JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray2.optJSONObject(i2);
                                    if (jSONObjectOptJSONObject5 != null) {
                                        String strOptString8 = jSONObjectOptJSONObject5.optString("color");
                                        String strOptString9 = jSONObjectOptJSONObject5.optString("colorPressed");
                                        if (TextUtils.isEmpty(strOptString8)) {
                                            strOptString9 = changeColorAlpha(strChangeColorAlpha4, 0.3f);
                                            strOptString8 = strChangeColorAlpha4;
                                        } else if (TextUtils.isEmpty(strOptString9)) {
                                            strOptString9 = changeColorAlpha(strOptString8, 0.3f);
                                        }
                                        iTitleNView.setButtonColorByIndex(i2, "#00333333", strOptString8, strOptString9);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        float f5 = f / f2;
                        String strChangeColorAlpha6 = changeColorAlpha(str2, 1.0f);
                        String strColor2Color2 = color2Color(TRANSPARENT_BUTTON_TEXT_COLOR, strChangeColorAlpha6, f5);
                        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("backButton");
                        String strOptString10 = (jSONObjectOptJSONObject6 == null || !jSONObjectOptJSONObject6.has("background")) ? TRANSPARENT_BUTTON_BACKGROUND_COLOR : jSONObjectOptJSONObject6.optString("background");
                        String strChangeColorAlpha7 = changeColorAlpha(strColor2Color2, 0.3f);
                        if (jSONObjectOptJSONObject6 != null) {
                            String strOptString11 = jSONObjectOptJSONObject6.optString("color");
                            strOptString3 = jSONObjectOptJSONObject6.optString("colorPressed");
                            if (TextUtils.isEmpty(strOptString11)) {
                                strOptString3 = changeColorAlpha(strChangeColorAlpha6, 0.3f);
                                strOptString11 = strChangeColorAlpha6;
                            } else if (TextUtils.isEmpty(strOptString3)) {
                                strOptString3 = changeColorAlpha(strOptString11, 0.3f);
                            }
                            strColor2Color = color2Color(TRANSPARENT_BUTTON_TEXT_COLOR, strOptString11, f5);
                        } else {
                            strOptString3 = strChangeColorAlpha7;
                            strColor2Color = strColor2Color2;
                        }
                        float f6 = 1.0f - f5;
                        if (f6 < Color.alpha(Color.parseColor(strOptString10)) / f3) {
                            iTitleNView.setBackButtonColor(changeColorAlpha(strOptString10, f6), strColor2Color, strOptString3);
                        } else {
                            iTitleNView.setBackButtonColor(strOptString10, strColor2Color, strOptString3);
                        }
                        if (f6 < Color.alpha(Color.parseColor(TRANSPARENT_BUTTON_BACKGROUND_COLOR)) / f3) {
                            iTitleNView.setHomeButtonColor(changeColorAlpha(TRANSPARENT_BUTTON_BACKGROUND_COLOR, f6), strColor2Color2, changeColorAlpha(strColor2Color2, 0.3f));
                        } else {
                            iTitleNView.setHomeButtonColor(TRANSPARENT_BUTTON_BACKGROUND_COLOR, strColor2Color2, changeColorAlpha(strColor2Color2, 0.3f));
                        }
                        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("buttons");
                        if (jSONArrayOptJSONArray3 != null) {
                            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                                JSONObject jSONObjectOptJSONObject7 = jSONArrayOptJSONArray3.optJSONObject(i3);
                                if (jSONObjectOptJSONObject7 != null) {
                                    String strOptString12 = jSONObjectOptJSONObject7.optString("color");
                                    String strOptString13 = jSONObjectOptJSONObject7.optString("colorPressed");
                                    if (TextUtils.isEmpty(strOptString12)) {
                                        strOptString13 = changeColorAlpha(strChangeColorAlpha6, 0.3f);
                                        strOptString12 = strChangeColorAlpha6;
                                    } else if (TextUtils.isEmpty(strOptString13)) {
                                        strOptString13 = changeColorAlpha(strOptString12, 0.3f);
                                    }
                                    String strColor2Color3 = color2Color(TRANSPARENT_BUTTON_TEXT_COLOR, strOptString12, f5);
                                    String strOptString14 = jSONObjectOptJSONObject7.optString("background", TRANSPARENT_BUTTON_BACKGROUND_COLOR);
                                    try {
                                        iStringToColor = Color.parseColor(strOptString14);
                                    } catch (Exception unused) {
                                        iStringToColor = PdrUtil.stringToColor(strOptString14);
                                    }
                                    if (f6 < Color.alpha(iStringToColor) / f3) {
                                        iTitleNView.setButtonColorByIndex(i3, changeColorAlpha(strOptString14, f6), strColor2Color3, strOptString13);
                                    } else {
                                        iTitleNView.setButtonColorByIndex(i3, strOptString14, strColor2Color3, strOptString13);
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    }
                    iChangeColorAlpha2 = changeColorAlpha(titleColor, 1.0f);
                    strChangeColorAlpha2 = changeColorAlpha(strOptString2, 1.0f);
                    strChangeColorAlpha = strOptString6;
                }
                iChangeColorAlpha = iChangeColorAlpha2;
                f3 = 255.0f;
                if (titleColor != iChangeColorAlpha) {
                }
                iTitleNView.setStatusBarColor(iOptInt);
                if (str != null) {
                    if (jSONObjectOptJSONObject != null) {
                    }
                    setSplitLine(iTitleNView, iWebview, jSONObjectOptJSONObject, jSONObjectOptJSONObject, false, "");
                }
                if (strOptString6 != null) {
                }
                if (f == 0.0f) {
                }
            }
            strOptString7 = strOptString;
            String str22 = strOptString7;
            titleColor = iTitleNView.getTitleColor();
            jSONObjectOptJSONObject = jSONObject.optJSONObject("splitLine");
            if (jSONObjectOptJSONObject != null) {
                strOptString2 = null;
            }
            if (TextUtils.isEmpty(strOptString2)) {
            }
            if (f != 0.0f) {
            }
            iChangeColorAlpha = iChangeColorAlpha2;
            f3 = 255.0f;
            if (titleColor != iChangeColorAlpha) {
            }
            iTitleNView.setStatusBarColor(iOptInt);
            if (str != null) {
            }
            if (strOptString6 != null) {
            }
            if (f == 0.0f) {
            }
        } catch (Exception unused2) {
        }
    }

    public static String changeColorAlpha(String str, float f) {
        String[] strArrStringSplit;
        try {
            if (TextUtils.isEmpty(str) || 0.0f > f || f > 1.0f) {
                return null;
            }
            if (!str.startsWith("#")) {
                if (!str.startsWith("rgba") || !str.contains(Operators.BRACKET_START_STR) || !str.contains(Operators.BRACKET_END_STR) || !str.contains(",") || (strArrStringSplit = PdrUtil.stringSplit(str.substring(str.indexOf(Operators.BRACKET_START_STR) + 1, str.indexOf(Operators.BRACKET_END_STR)), ",")) == null || 4 != strArrStringSplit.length) {
                    return null;
                }
                return "rgba(" + strArrStringSplit[0] + "," + strArrStringSplit[1] + "," + strArrStringSplit[2] + "," + f + Operators.BRACKET_END_STR;
            }
            String strSubstring = str.substring(1, str.length());
            if (strSubstring.length() == 3) {
                str = "#" + strSubstring.charAt(0) + strSubstring.charAt(0) + strSubstring.charAt(1) + strSubstring.charAt(1) + strSubstring.charAt(2) + strSubstring.charAt(2);
            }
            int color = Color.parseColor(str);
            String hexString = Integer.toHexString((int) (f * 255.0f));
            if (1 == hexString.length()) {
                hexString = WXInstanceApm.VALUE_ERROR_CODE_DEFAULT + hexString;
            }
            String hexString2 = Integer.toHexString(Color.red(color));
            if (1 == hexString2.length()) {
                hexString2 = WXInstanceApm.VALUE_ERROR_CODE_DEFAULT + hexString2;
            }
            String hexString3 = Integer.toHexString(Color.green(color));
            if (1 == hexString3.length()) {
                hexString3 = WXInstanceApm.VALUE_ERROR_CODE_DEFAULT + hexString3;
            }
            String hexString4 = Integer.toHexString(Color.blue(color));
            if (1 == hexString4.length()) {
                hexString4 = WXInstanceApm.VALUE_ERROR_CODE_DEFAULT + hexString4;
            }
            return "#" + hexString + hexString2 + hexString3 + hexString4;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
