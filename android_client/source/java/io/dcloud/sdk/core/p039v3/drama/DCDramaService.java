package io.dcloud.sdk.core.p039v3.drama;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import io.dcloud.p038p.C1785b1;
import io.dcloud.sdk.core.entry.DCDramaInfo;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import io.dcloud.sdk.core.module.DCDramaLoader;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class DCDramaService {

    /* renamed from: a */
    private final DCDramaLoader f2856a;

    /* renamed from: b */
    private final C1785b1 f2857b;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    private static class DramaPage implements DCDramaPage {

        /* renamed from: a */
        private final DCDramaLoader.AOLDramaPage f2860a;

        DramaPage(DCDramaLoader.AOLDramaPage aOLDramaPage) {
            this.f2860a = aOLDramaPage;
        }

        /* renamed from: a */
        static AOLLoader.DramaPageLoaderListener m3210a(final DCDramaPageLoaderListener dCDramaPageLoaderListener) {
            if (dCDramaPageLoaderListener == null) {
                return null;
            }
            return new AOLLoader.DramaPageLoaderListener() { // from class: io.dcloud.sdk.core.v3.drama.DCDramaService.DramaPage.1
                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaPageLoaderListener
                public void onError(int i, String str) {
                    dCDramaPageLoaderListener.onError(i, str);
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaPageLoaderListener
                public void onSuccess() {
                    dCDramaPageLoaderListener.onSuccess();
                }
            };
        }

        @Override // io.dcloud.sdk.core.p039v3.drama.DCDramaPage
        public void destroy() {
            DCDramaLoader.AOLDramaPage aOLDramaPage = this.f2860a;
            if (aOLDramaPage != null) {
                aOLDramaPage.destroy();
            }
        }

        @Override // io.dcloud.sdk.core.p039v3.drama.DCDramaPage
        public Fragment getFragment() {
            DCDramaLoader.AOLDramaPage aOLDramaPage = this.f2860a;
            if (aOLDramaPage == null) {
                return null;
            }
            return aOLDramaPage.getFragment();
        }

        @Override // io.dcloud.sdk.core.p039v3.drama.DCDramaPage
        public void setDramaAdListener(DCDramaAdListener dCDramaAdListener) {
            DCDramaLoader.AOLDramaPage aOLDramaPage = this.f2860a;
            if (aOLDramaPage != null) {
                aOLDramaPage.setDramaAdListener(m3211a(dCDramaAdListener));
            }
        }

        @Override // io.dcloud.sdk.core.p039v3.drama.DCDramaPage
        public void setDramaListener(DCDramaListener dCDramaListener) {
            DCDramaLoader.AOLDramaPage aOLDramaPage = this.f2860a;
            if (aOLDramaPage != null) {
                aOLDramaPage.setDramaListener(m3209a(dCDramaListener));
            }
        }

        @Override // io.dcloud.sdk.core.p039v3.drama.DCDramaPage
        public void setDramaUnlockListener(DCDramaUnlockListener dCDramaUnlockListener) {
            DCDramaLoader.AOLDramaPage aOLDramaPage = this.f2860a;
            if (aOLDramaPage != null) {
                aOLDramaPage.setDramaUnlockListener(m3212a(dCDramaUnlockListener));
            }
        }

        @Override // io.dcloud.sdk.core.p039v3.drama.DCDramaPage
        public void setHideBack(boolean z) {
            DCDramaLoader.AOLDramaPage aOLDramaPage = this.f2860a;
            if (aOLDramaPage != null) {
                aOLDramaPage.setHideBack(z);
            }
        }

        @Override // io.dcloud.sdk.core.p039v3.drama.DCDramaPage
        public void setLoadListener(DCDramaPageLoaderListener dCDramaPageLoaderListener) {
            DCDramaLoader.AOLDramaPage aOLDramaPage = this.f2860a;
            if (aOLDramaPage != null) {
                aOLDramaPage.setLoadListener(m3210a(dCDramaPageLoaderListener));
            }
        }

        /* renamed from: a */
        private AOLLoader.DramaListener m3209a(final DCDramaListener dCDramaListener) {
            if (dCDramaListener == null) {
                return null;
            }
            return new AOLLoader.DramaListener() { // from class: io.dcloud.sdk.core.v3.drama.DCDramaService.DramaPage.2
                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaListener
                public void onFullDisplay(int i) {
                    dCDramaListener.onFullDisplay(i);
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaListener
                public void onNextPlaylet() {
                    dCDramaListener.onNextPlaylet();
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaListener
                public void onPause() {
                    dCDramaListener.onPause();
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaListener
                public void onPlayComplete() {
                    dCDramaListener.onPlayComplete();
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaListener
                public void onPlayEnd() {
                    dCDramaListener.onPlayEnd();
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaListener
                public void onPlayError(int i, String str) {
                    dCDramaListener.onPlayError(i, str);
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaListener
                public void onPlayStart() {
                    dCDramaListener.onPlayStart();
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaListener
                public void onProgress(long j) {
                    dCDramaListener.onProgress(j);
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaListener
                public void onResume() {
                    dCDramaListener.onResume();
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaListener
                public void onSeek(long j, int i) {
                    dCDramaListener.onSeek(j, i);
                }
            };
        }

        /* renamed from: a */
        private AOLLoader.DramaRewardListener m3211a(final DCDramaAdListener dCDramaAdListener) {
            if (dCDramaAdListener == null) {
                return null;
            }
            return new AOLLoader.DramaRewardListener() { // from class: io.dcloud.sdk.core.v3.drama.DCDramaService.DramaPage.3
                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
                public void onClick() {
                    dCDramaAdListener.onClick();
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
                public void onClose() {
                    dCDramaAdListener.onClose();
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaRewardListener
                public void onLoadFail(int i, String str, JSONObject jSONObject) {
                    dCDramaAdListener.onLoadFail(i, str, jSONObject);
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaRewardListener
                public void onLoadSuccess() {
                    dCDramaAdListener.onLoadSuccess();
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
                public void onPaidGet(long j, String str, int i) {
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.RewVAOLInteractionListener
                public void onReward(JSONObject jSONObject) {
                    dCDramaAdListener.onReward(jSONObject);
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
                public void onShow() {
                    dCDramaAdListener.onShow();
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
                public void onShowError(int i, String str) {
                    dCDramaAdListener.onShowError(i, str);
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
                public void onSkip() {
                    dCDramaAdListener.onSkip();
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.VAOLInteractionListener
                public void onVideoPlayEnd() {
                    dCDramaAdListener.onVideoPlayEnd();
                }
            };
        }

        /* renamed from: a */
        private AOLLoader.DramaUnlockListener m3212a(final DCDramaUnlockListener dCDramaUnlockListener) {
            if (dCDramaUnlockListener == null) {
                return null;
            }
            return new AOLLoader.DramaUnlockListener() { // from class: io.dcloud.sdk.core.v3.drama.DCDramaService.DramaPage.4
                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaUnlockListener
                public void showCustomAd(DCDramaInfo dCDramaInfo) {
                    dCDramaUnlockListener.showCustomAd(dCDramaInfo);
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaUnlockListener
                public void unlockEnd(DCDramaInfo dCDramaInfo, boolean z, String str, Map<String, Object> map) {
                    dCDramaUnlockListener.unlockEnd(dCDramaInfo, z, str, map);
                }

                @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaUnlockListener
                public void unlockStart(DCDramaInfo dCDramaInfo, Map<String, Object> map) {
                    dCDramaUnlockListener.unlockStart(dCDramaInfo, map);
                }
            };
        }
    }

    DCDramaService(DCDramaLoader dCDramaLoader, C1785b1 c1785b1) {
        this.f2856a = dCDramaLoader;
        this.f2857b = c1785b1;
    }

    /* renamed from: a */
    private DCDramaPage m3208a(DCDramaLoader.AOLDramaPage aOLDramaPage) {
        if (aOLDramaPage == null) {
            return null;
        }
        return new DramaPage(aOLDramaPage);
    }

    public void getDramaCollectionList(int i, int i2, DCDramaResultListener dCDramaResultListener) {
        this.f2857b.m1757a(i, i2, m3207a(dCDramaResultListener));
    }

    public DCDramaPage getDramaDetailPage(long j, int i, int i2, int i3, Map<String, Object> map) {
        return m3208a(this.f2857b.m1756a(j, i, i2, i3, map));
    }

    public void getDramaHistoryList(int i, int i2, DCDramaResultListener dCDramaResultListener) {
        this.f2857b.m1763b(i, i2, m3207a(dCDramaResultListener));
    }

    public DCDramaPage getDramaHomePage() {
        return m3208a(this.f2857b.m1765t());
    }

    public void getDramaInfo(List<Long> list, DCDramaResultListener dCDramaResultListener) {
        this.f2857b.m1762a(list, m3207a(dCDramaResultListener));
    }

    public void getDramaList(int i, int i2, String str, DCDramaResultListener dCDramaResultListener) {
        this.f2857b.m1758a(i, i2, str, m3207a(dCDramaResultListener));
    }

    public DCDramaPage getDramaPage() {
        return getDramaHomePage();
    }

    public void getDramaRecommendedList(int i, int i2, DCDramaResultListener dCDramaResultListener) {
        this.f2857b.m1764c(i, i2, m3207a(dCDramaResultListener));
    }

    public void openDramaDetailPage(Activity activity, long j, int i, int i2, int i3, Map<String, Object> map, DCDramaPageLoaderListener dCDramaPageLoaderListener) {
        C1785b1 c1785b1 = this.f2857b;
        if (activity == null) {
            activity = this.f2856a.getContext();
        }
        c1785b1.m1759a(activity, j, i, i2, i3, map, m3206a(dCDramaPageLoaderListener));
    }

    public void searchDrama(String str, int i, int i2, boolean z, DCDramaResultListener dCDramaResultListener) {
        this.f2857b.m1761a(str, i, i2, z, m3207a(dCDramaResultListener));
    }

    /* renamed from: a */
    private AOLLoader.DramaPageLoaderListener m3206a(DCDramaPageLoaderListener dCDramaPageLoaderListener) {
        return DramaPage.m3210a(dCDramaPageLoaderListener);
    }

    public DCDramaPage getDramaHomePage(int i, int i2, Map<String, Object> map) {
        return m3208a(this.f2857b.m1755a(i, i2, map));
    }

    public DCDramaPage getDramaPage(int i, int i2, Map<String, Object> map) {
        return getDramaHomePage(i, i2, map);
    }

    /* renamed from: a */
    private AOLLoader.DramaResultListener m3207a(final DCDramaResultListener dCDramaResultListener) {
        if (dCDramaResultListener == null) {
            return null;
        }
        return new AOLLoader.DramaResultListener() { // from class: io.dcloud.sdk.core.v3.drama.DCDramaService.1
            @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaResultListener
            public void onError(int i, String str) {
                dCDramaResultListener.onError(i, str);
            }

            @Override // io.dcloud.sdk.core.interfaces.AOLLoader.DramaResultListener
            public void onSuccess(List<DCDramaInfo> list, Map<String, Object> map) {
                dCDramaResultListener.onSuccess(list, map);
            }
        };
    }
}
