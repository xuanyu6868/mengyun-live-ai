package io.dcloud.sdk.core.module;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public abstract class DCDramaLoader extends DCBaseAOLLoader {

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public interface AOLDramaPage {
        void destroy();

        Fragment getFragment();

        void setDramaAdListener(AOLLoader.DramaRewardListener dramaRewardListener);

        void setDramaListener(AOLLoader.DramaListener dramaListener);

        void setDramaUnlockListener(AOLLoader.DramaUnlockListener dramaUnlockListener);

        void setHideBack(boolean z);

        void setLoadListener(AOLLoader.DramaPageLoaderListener dramaPageLoaderListener);
    }

    public DCDramaLoader(DCloudAOLSlot dCloudAOLSlot, Activity activity) {
        super(dCloudAOLSlot, activity);
    }

    public abstract void getDramaCollectionList(int i, int i2, AOLLoader.DramaResultListener dramaResultListener);

    public abstract AOLDramaPage getDramaDetailPage(long j, int i, int i2, int i3, Map<String, Object> map);

    public abstract void getDramaHistoryList(int i, int i2, AOLLoader.DramaResultListener dramaResultListener);

    public abstract AOLDramaPage getDramaHomePage();

    public abstract AOLDramaPage getDramaHomePage(int i, int i2, Map<String, Object> map);

    public abstract void getDramaInfo(List<Long> list, AOLLoader.DramaResultListener dramaResultListener);

    public abstract void getDramaList(int i, int i2, String str, AOLLoader.DramaResultListener dramaResultListener);

    public abstract void getDramaRecommendedList(int i, int i2, AOLLoader.DramaResultListener dramaResultListener);

    public abstract void openDramaDetailPage(Activity activity, long j, int i, int i2, int i3, Map<String, Object> map, AOLLoader.DramaPageLoaderListener dramaPageLoaderListener);

    public abstract void searchDrama(String str, int i, int i2, boolean z, AOLLoader.DramaResultListener dramaResultListener);
}
