package io.dcloud.sdk.core.module;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import io.dcloud.p038p.AbstractC1801d3;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import io.dcloud.sdk.core.util.Const;
import io.dcloud.sdk.core.util.TidUtil;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public abstract class DCBaseAOL {
    private int acpt;
    private String appId;
    private String appKey;
    protected AOLLoader.FeedAOLInteractionListener feedAdCallback;
    private int feedType;
    private boolean isEnd;
    private String loadId;
    private final Activity mActivity;
    private String miniRequestType;
    private int miniType;
    private JSONObject params;
    private String path;
    protected String plat;
    private final DCloudAOLSlot slot;
    private String slotId;
    private DCBaseAOL subAd;
    protected int type;
    protected AOLLoader.VAOLInteractionListener videoAdCallback;
    private int ECpm = -1;
    protected int showSort = -1;
    protected int level = -1;
    private boolean isSlotSupportBidding = false;
    private int intersType = 1;
    private boolean isExpressAd = true;
    private Map<Integer, Object> extraData = new HashMap();

    public DCBaseAOL(DCloudAOLSlot dCloudAOLSlot, Activity activity) {
        this.slot = dCloudAOLSlot;
        this.mActivity = activity;
    }

    public void biddingFail(int i, int i2, int i3) {
        AbstractC1801d3.m1863b("uniAd", "bidding fail:" + getType() + ",Win:" + i + ",second:" + i2 + ",slot:" + getSlotId());
    }

    public void biddingSuccess(int i, int i2) {
        AbstractC1801d3.m1863b("uniAd", "bidding success:" + getType() + ",Win:" + i + ",second:" + i2 + ",slot:" + getSlotId());
    }

    public abstract void destroy();

    public int getAcpt() {
        return this.acpt;
    }

    public Activity getActivity() {
        return this.mActivity;
    }

    public int getAdStatus() {
        return -1;
    }

    public int getAdType() {
        return this.type;
    }

    public String getAppId() {
        return this.appId;
    }

    protected String getAppKey() {
        return this.appKey;
    }

    public int getBiddingECPM() {
        return this.ECpm;
    }

    public String getDCloudId() {
        return this.slot.getAdpid();
    }

    public String getEI() {
        return this.slot.getEI();
    }

    public View getExpressAdView(Activity activity) {
        return null;
    }

    public Map<Integer, Object> getExtraData() {
        return this.extraData;
    }

    public AOLLoader.FeedAOLInteractionListener getFeedAdCallback() {
        return this.feedAdCallback;
    }

    public int getFeedType() {
        return this.feedType;
    }

    public int getIntersType() {
        return this.intersType;
    }

    public String getLoadId() {
        return this.loadId;
    }

    public String getMiniRequestType() {
        return this.miniRequestType;
    }

    public int getMiniType() {
        return this.miniType;
    }

    public SparseArray<Object> getNativeAdInfo() {
        return null;
    }

    public JSONObject getParams() {
        return this.params;
    }

    public String getPath() {
        return this.path;
    }

    public void getRetryRewardResult(AOLLoader.GetConvertResultListener getConvertResultListener) {
        if (getConvertResultListener != null) {
            getConvertResultListener.onError(-5100, "type:" + getType() + ";code:-1;message:暂无缓存任务");
        }
    }

    public int getShowSort() {
        return this.showSort;
    }

    public DCloudAOLSlot getSlot() {
        return this.slot;
    }

    public String getSlotId() {
        return this.slotId;
    }

    public DCBaseAOL getSubAd() {
        return this.subAd;
    }

    public String getTid() {
        return TidUtil.getTid(getType(), getAdType());
    }

    public String getType() {
        return this.plat;
    }

    public AOLLoader.VAOLInteractionListener getVideoAdCallback() {
        return this.videoAdCallback;
    }

    public boolean isCustom() {
        return false;
    }

    public boolean isEnd() {
        return this.isEnd;
    }

    public boolean isExpressAd() {
        return this.isExpressAd;
    }

    public final boolean isPlatformSupportBidding() {
        return Const.TYPE_GDT.equals(getType()) || Const.TYPE_BD.equals(getType()) || Const.TYPE_KS.equals(getType());
    }

    public boolean isSlotSupportBidding() {
        return this.isSlotSupportBidding;
    }

    public abstract boolean isValid();

    public void render() {
    }

    public void requestRetryRewardConvert(AOLLoader.RequestConvertResultListener requestConvertResultListener) {
        if (requestConvertResultListener != null) {
            requestConvertResultListener.onError(-5100, "type:" + getType() + ";code:-1;message:暂无缓存任务");
        }
    }

    public void setAcpt(int i) {
        this.acpt = i;
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public void setAppKey(String str) {
        this.appKey = str;
    }

    public final void setBiddingECPM(int i) {
        if (i > 0) {
            AbstractC1801d3.m1864c(getType() + " current cpm:" + i);
            this.ECpm = i;
        }
    }

    public void setEnd(boolean z) {
        this.isEnd = z;
    }

    public void setExpressAd(boolean z) {
        this.isExpressAd = z;
    }

    public void setExtraData(Map<Integer, Object> map) {
        this.extraData = map;
    }

    public final void setFeedAdCallback(AOLLoader.FeedAOLInteractionListener feedAOLInteractionListener) {
        this.feedAdCallback = feedAOLInteractionListener;
    }

    public void setFeedType(int i) {
        this.feedType = i;
    }

    public void setIntersType(int i) {
        this.intersType = i;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public void setLoadId(String str) {
        this.loadId = str;
    }

    public void setMiniRequestType(String str) {
        this.miniRequestType = str;
    }

    public void setMiniType(int i) {
        this.miniType = i;
    }

    public void setParams(JSONObject jSONObject) {
        this.params = jSONObject;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setShowSort(int i) {
        this.showSort = i;
    }

    public final void setSlot(String str) {
        this.slotId = str;
    }

    public void setSlotSupportBidding(boolean z) {
        this.isSlotSupportBidding = z;
    }

    public void setSubAd(DCBaseAOL dCBaseAOL) {
        this.subAd = dCBaseAOL;
    }

    public final void setVideoAdCallback(AOLLoader.VAOLInteractionListener vAOLInteractionListener) {
        this.videoAdCallback = vAOLInteractionListener;
    }

    public void startLoadTime() {
    }
}
