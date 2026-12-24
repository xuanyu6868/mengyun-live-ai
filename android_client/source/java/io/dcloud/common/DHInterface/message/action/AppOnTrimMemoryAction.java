package io.dcloud.common.DHInterface.message.action;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class AppOnTrimMemoryAction implements IAction {
    private int level;

    public AppOnTrimMemoryAction(int i) {
        this.level = i;
    }

    public static AppOnTrimMemoryAction obtain(int i) {
        return new AppOnTrimMemoryAction(i);
    }

    public int getLevel() {
        return this.level;
    }
}
