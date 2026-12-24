package io.dcloud.p038p;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import io.dcloud.sdk.core.module.DCBaseAOL;
import io.dcloud.sdk.core.util.Const;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.z3 */
/* loaded from: classes2.dex */
public abstract class AbstractC1938z3 {

    /* renamed from: a */
    private boolean f2588a = false;

    /* renamed from: a */
    protected abstract Activity mo2260a();

    /* renamed from: a */
    protected void mo3016a(int i, final String str, String str2, String str3, JSONArray jSONArray, long j) {
        String str4;
        if (jSONArray == null || jSONArray.length() == 0 || i == 14) {
            return;
        }
        this.f2588a = true;
        if (mo2263b()) {
            final HashMap map = new HashMap();
            if (i == 1) {
                str4 = "splash";
            } else if (i == 7) {
                str4 = "full_screen_video";
            } else if (i == 15) {
                str4 = "interstitial";
            } else if (i == 4) {
                str4 = "template";
            } else if (i != 5) {
                switch (i) {
                    case 9:
                        str4 = "rewarded";
                        break;
                    case 10:
                        str4 = "draw_flow";
                        break;
                    case 11:
                        str4 = "drama";
                        break;
                    default:
                        str4 = "";
                        break;
                }
            } else {
                str4 = "video_paste";
            }
            map.put("type", str4);
            map.put("adpid", str);
            map.put("ord", str2);
            if (!TextUtils.isEmpty(str3)) {
                map.put("ext", str3);
            }
            map.put("rsp", jSONArray);
            map.put("tid", 60);
            map.put("lt", Long.valueOf(j));
            C1933y4.m2993a().m2994a(new Runnable() { // from class: io.dcloud.p.z3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() throws UnsupportedEncodingException {
                    this.f$0.m3015a(str, map);
                }
            });
        }
    }

    /* renamed from: b */
    protected void m3019b(Activity activity, DCBaseAOL dCBaseAOL) {
        AbstractC1801d3.m1860a("on ad show");
        if (dCBaseAOL == null) {
            return;
        }
        if (dCBaseAOL.getSubAd() != null) {
            dCBaseAOL = dCBaseAOL.getSubAd();
        }
        DCBaseAOL dCBaseAOL2 = dCBaseAOL;
        m3013a(activity, 40, dCBaseAOL2, dCBaseAOL2.getLoadId(), String.valueOf(dCBaseAOL2.getBiddingECPM()), AbstractC1862n.m2486b(dCBaseAOL2), AbstractC1862n.m2476a(dCBaseAOL2));
    }

    /* renamed from: b */
    protected abstract boolean mo2263b();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m3015a(String str, HashMap map) throws UnsupportedEncodingException {
        AbstractC1798d0.m1844a(mo2260a(), C1893s0.m2671d().m2676b().getAppId(), C1893s0.m2671d().m2676b().getAdId(), 60, str, map);
    }

    /* renamed from: a */
    private void m3013a(final Context context, final int i, final DCBaseAOL dCBaseAOL, final String str, final String str2, final String str3, final String str4) throws JSONException {
        if (i == 40) {
            AbstractC1862n.m2482a(context, dCBaseAOL.getDCloudId(), dCBaseAOL.getType());
        }
        final HashMap map = new HashMap();
        if (!TextUtils.isEmpty(dCBaseAOL.getEI())) {
            map.put("ext", dCBaseAOL.getEI());
        }
        C1933y4.m2993a().m2994a(new Runnable() { // from class: io.dcloud.p.z3$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() throws NoSuchMethodException, SecurityException, UnsupportedEncodingException {
                AbstractC1938z3.m3014a(context, dCBaseAOL, i, map, str, str2, str3, str4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m3014a(Context context, DCBaseAOL dCBaseAOL, int i, HashMap map, String str, String str2, String str3, String str4) throws NoSuchMethodException, SecurityException, UnsupportedEncodingException {
        AbstractC1798d0.m1848a(context, dCBaseAOL.getAppId(), dCBaseAOL.getSlotId(), dCBaseAOL.getTid(), C1893s0.m2671d().m2676b().getAppId(), C1893s0.m2671d().m2676b().getAdId(), i, dCBaseAOL.getDCloudId(), map, str, str2, str3, str4);
    }

    /* renamed from: a */
    protected void m3017a(Activity activity, DCBaseAOL dCBaseAOL) {
        AbstractC1801d3.m1860a("on ad click");
        if (dCBaseAOL == null) {
            return;
        }
        if (dCBaseAOL.getSubAd() != null) {
            dCBaseAOL = dCBaseAOL.getSubAd();
        }
        DCBaseAOL dCBaseAOL2 = dCBaseAOL;
        m3013a(activity, 41, dCBaseAOL2, null, null, AbstractC1862n.m2486b(dCBaseAOL2), AbstractC1862n.m2476a(dCBaseAOL2));
    }

    /* renamed from: a */
    protected void m3018a(final Activity activity, final DCBaseAOL dCBaseAOL, long j, final String str, final int i) {
        if (dCBaseAOL != null && Const.TYPE_GG.equals(dCBaseAOL.getType())) {
            final float f = j / 1000000.0f;
            AbstractC1801d3.m1860a("on ad paid");
            C1933y4.m2993a().m2994a(new Runnable() { // from class: io.dcloud.p.z3$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() throws UnsupportedEncodingException {
                    AbstractC1938z3.m3012a(activity, dCBaseAOL, f, str, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m3012a(Activity activity, DCBaseAOL dCBaseAOL, float f, String str, int i) throws UnsupportedEncodingException {
        AbstractC1798d0.m1849a(activity, C1893s0.m2671d().m2676b().getAppId(), dCBaseAOL.getDCloudId(), C1893s0.m2671d().m2676b().getAdId(), dCBaseAOL.getAppId(), dCBaseAOL.getSlotId(), String.format(Locale.ENGLISH, "%f", Float.valueOf(f)), str, i, dCBaseAOL.getLoadId());
    }
}
