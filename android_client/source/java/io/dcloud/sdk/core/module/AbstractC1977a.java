package io.dcloud.sdk.core.module;

import android.app.Activity;
import androidx.core.app.NotificationCompat;
import com.taobao.weex.adapter.IWXUserTrackAdapter;
import com.taobao.weex.common.Constants;
import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.p038p.AbstractC1801d3;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.util.Const;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.sdk.core.module.a */
/* loaded from: classes2.dex */
public abstract class AbstractC1977a extends DCBaseAOL {
    private int adStatus;
    private JSONObject errorJson;
    private String errorMsg;
    private long loadTotalTime;
    private boolean needReport;
    private long startLoadTime;

    public AbstractC1977a(DCloudAOLSlot dCloudAOLSlot, Activity activity) {
        super(dCloudAOLSlot, activity);
        this.loadTotalTime = 0L;
        this.adStatus = -1;
        this.errorMsg = "";
        this.needReport = true;
        this.startLoadTime = 0L;
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOL
    public int getAdStatus() {
        return this.adStatus;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    protected final long getLoadTotalTime() {
        return this.loadTotalTime;
    }

    public JSONObject getResult() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.Value.TIME, this.loadTotalTime);
            jSONObject.put("ret", this.adStatus);
            if (this.adStatus == 0) {
                jSONObject.put(IWXUserTrackAdapter.MONITOR_ERROR_MSG, this.errorJson);
            }
            jSONObject.put("tid", getTid());
            jSONObject.put("mediaId", getAppId());
            jSONObject.put("slotId", getSlotId());
            jSONObject.put("provider", getType());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public boolean isNeedReport() {
        return this.needReport;
    }

    public void setFail(int i, String str) {
        this.needReport = i != -9999;
        AbstractC1801d3.m1863b("uniAD", getDCloudId() + ":" + getType() + ":" + i + ":" + str + ";id:" + getSlotId());
        this.adStatus = 0;
        this.loadTotalTime = System.currentTimeMillis() - this.startLoadTime;
        JSONObject jSONObject = new JSONObject();
        this.errorJson = jSONObject;
        try {
            jSONObject.put("code", i);
            this.errorJson.put(NotificationCompat.CATEGORY_MESSAGE, str);
        } catch (JSONException unused) {
        }
        if (getType().equals(Const.TYPE_GDT) && i == 6000) {
            this.errorMsg = getType() + ":" + i + Operators.BRACKET_START_STR + str + Operators.BRACKET_END_STR;
            return;
        }
        if (getType().equals(Const.TYPE_BD) && i == -1) {
            this.errorMsg = getType() + ":" + str;
            return;
        }
        this.errorMsg = getType() + ":" + i;
    }

    protected void setSlotTimeout() {
        this.loadTotalTime = System.currentTimeMillis() - this.startLoadTime;
    }

    protected void setStatus(int i) {
        this.adStatus = i;
    }

    public void setSuccess() {
        AbstractC1801d3.m1863b("uniAD", getDCloudId() + ":" + getType() + ":success;id:" + getSlotId());
        this.adStatus = 1;
        this.loadTotalTime = System.currentTimeMillis() - this.startLoadTime;
    }

    @Override // io.dcloud.sdk.core.module.DCBaseAOL
    public void startLoadTime() {
        this.startLoadTime = System.currentTimeMillis();
    }
}
