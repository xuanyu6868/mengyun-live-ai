package io.dcloud.sdk.core.entry;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
@Deprecated
/* loaded from: classes2.dex */
public class SplashAOLConfig {

    /* renamed from: a */
    private int f2825a;

    /* renamed from: b */
    private int f2826b;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public static final class Builder {

        /* renamed from: a */
        private int f2827a;

        /* renamed from: b */
        private int f2828b;

        public SplashAOLConfig build() {
            return new SplashAOLConfig(this);
        }

        public Builder height(int i) {
            this.f2828b = i;
            return this;
        }

        public Builder width(int i) {
            this.f2827a = i;
            return this;
        }
    }

    public int getHeight() {
        return this.f2826b;
    }

    public int getWidth() {
        return this.f2825a;
    }

    private SplashAOLConfig(Builder builder) {
        this.f2825a = builder.f2827a;
        this.f2826b = builder.f2828b;
    }
}
