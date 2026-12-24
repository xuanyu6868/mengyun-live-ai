package io.dcloud.common.DHInterface;

import android.view.ViewGroup;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public interface IUniNView {
    void beginPullRefresh();

    void endPullToRefresh();

    String evalJs(String str, int i);

    boolean fireGlobalEvent(String str, Map<String, Object> map);

    String getType();

    void initRefresh(JSONObject jSONObject);

    void loadTemplate(JSONObject jSONObject);

    ViewGroup obtainMainView();

    void onDestroy();

    void reload();

    void titleNViewRefresh();
}
