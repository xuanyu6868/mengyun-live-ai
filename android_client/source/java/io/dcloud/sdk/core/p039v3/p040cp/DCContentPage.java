package io.dcloud.sdk.core.p039v3.p040cp;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import io.dcloud.p038p.C1845k0;
import io.dcloud.p038p.InterfaceC1925x2;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import io.dcloud.sdk.core.p039v3.base.DCBaseAOL;
import io.dcloud.sdk.core.util.AOLErrorUtil;
import org.json.JSONArray;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class DCContentPage extends DCBaseAOL implements AOLLoader.ContentPageVideoListener {

    /* renamed from: b */
    private C1845k0 f2842b;

    /* renamed from: c */
    private DCContentPageVideoListener f2843c;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public static class ContentPageItem {

        /* renamed from: a */
        private String f2846a;

        /* renamed from: b */
        private String f2847b;

        /* renamed from: c */
        private String f2848c;

        /* renamed from: d */
        private String f2849d;

        /* renamed from: e */
        private String f2850e;

        public String getDuration() {
            return this.f2848c;
        }

        public String getErrorCode() {
            return this.f2849d;
        }

        public String getErrorMsg() {
            return this.f2850e;
        }

        public String getId() {
            return this.f2846a;
        }

        public String getType() {
            return this.f2847b;
        }

        public void setDuration(String str) {
            this.f2848c = str;
        }

        public void setErrorCode(String str) {
            this.f2849d = str;
        }

        public void setErrorMsg(String str) {
            this.f2850e = str;
        }

        public void setId(String str) {
            this.f2846a = str;
        }

        public void setType(String str) {
            this.f2847b = str;
        }
    }

    public DCContentPage(Activity activity) {
        super(activity);
        this.f2842b = new C1845k0(activity, 14);
    }

    public Fragment getContentPage() {
        C1845k0 c1845k0 = this.f2842b;
        if (c1845k0 == null) {
            return null;
        }
        return c1845k0.m2240s();
    }

    @Deprecated
    public void load(DCloudAOLSlot dCloudAOLSlot, final DCContentPageLoadListener dCContentPageLoadListener) throws ClassNotFoundException {
        if (getContext() == null || dCloudAOLSlot == null) {
            if (dCContentPageLoadListener != null) {
                dCContentPageLoadListener.onError(-5014, AOLErrorUtil.getErrorMsg(-5014), null);
                return;
            }
            return;
        }
        C1845k0 c1845k0 = this.f2842b;
        if (c1845k0 != null) {
            c1845k0.mo1760a(dCloudAOLSlot, new InterfaceC1925x2() { // from class: io.dcloud.sdk.core.v3.cp.DCContentPage.1
                @Override // io.dcloud.p038p.InterfaceC1925x2
                public void onError(int i, String str, JSONArray jSONArray) {
                    dCContentPageLoadListener.onError(i, str, jSONArray);
                }

                @Override // io.dcloud.p038p.InterfaceC1925x2
                public void onLoaded() {
                    dCContentPageLoadListener.onContentPageLoad();
                }
            });
        } else if (dCContentPageLoadListener != null) {
            dCContentPageLoadListener.onError(-5015, AOLErrorUtil.getErrorMsg(-5015), null);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onClick() {
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onClose() {
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.ContentPageVideoListener
    public void onComplete(ContentPageItem contentPageItem) {
        DCContentPageVideoListener dCContentPageVideoListener = this.f2843c;
        if (dCContentPageVideoListener != null) {
            dCContentPageVideoListener.onComplete(contentPageItem);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.ContentPageVideoListener
    public void onError(ContentPageItem contentPageItem) {
        DCContentPageVideoListener dCContentPageVideoListener = this.f2843c;
        if (dCContentPageVideoListener != null) {
            dCContentPageVideoListener.onError(contentPageItem);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onPaidGet(long j, String str, int i) {
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.ContentPageVideoListener
    public void onPause(ContentPageItem contentPageItem) {
        DCContentPageVideoListener dCContentPageVideoListener = this.f2843c;
        if (dCContentPageVideoListener != null) {
            dCContentPageVideoListener.onPause(contentPageItem);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.ContentPageVideoListener
    public void onResume(ContentPageItem contentPageItem) {
        DCContentPageVideoListener dCContentPageVideoListener = this.f2843c;
        if (dCContentPageVideoListener != null) {
            dCContentPageVideoListener.onResume(contentPageItem);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onShow() {
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onShowError(int i, String str) {
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onSkip() {
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.ContentPageVideoListener
    public void onStart(ContentPageItem contentPageItem) {
        DCContentPageVideoListener dCContentPageVideoListener = this.f2843c;
        if (dCContentPageVideoListener != null) {
            dCContentPageVideoListener.onStart(contentPageItem);
        }
    }

    @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
    public void onVideoPlayEnd() {
    }

    public void setContentPageVideoListener(DCContentPageVideoListener dCContentPageVideoListener) {
        this.f2843c = dCContentPageVideoListener;
        C1845k0 c1845k0 = this.f2842b;
        if (c1845k0 != null) {
            c1845k0.m1836a(this);
        }
    }

    public void show(Activity activity) {
        C1845k0 c1845k0 = this.f2842b;
        if (c1845k0 != null) {
            c1845k0.m1834a(activity);
        }
    }
}
