package io.dcloud.common.DHInterface;

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public interface IBoot extends ISysEventListener {
    void onPause();

    void onRestart(Context context);

    void onResume();

    void onStart(Context context, Bundle bundle, String[] strArr);

    void onStop();
}
