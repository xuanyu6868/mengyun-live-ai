package io.dcloud.common.DHInterface;

import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public interface IVideoPlayer {
    void addEventListener(String str, String str2, String str3);

    void close();

    void exitFullScreen();

    boolean isFullScreen();

    boolean isPointInRect(float f, float f2);

    boolean isVideoHandleTouch();

    void pause();

    void play();

    void playbackRate(String str);

    void release();

    void requestFullScreen(String str);

    void resume();

    void seek(String str);

    void sendDanmu(JSONObject jSONObject);

    void setOptions(JSONObject jSONObject);

    void stop();
}
