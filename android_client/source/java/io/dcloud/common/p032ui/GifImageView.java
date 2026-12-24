package io.dcloud.common.p032ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import io.dcloud.PdrR;
import io.dcloud.common.DHInterface.IReflectAble;
import java.math.BigDecimal;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class GifImageView extends View implements IReflectAble {

    /* renamed from: a */
    private float f854a;

    /* renamed from: b */
    private float f855b;

    /* renamed from: c */
    private float f856c;

    /* renamed from: d */
    private Movie f857d;

    /* renamed from: e */
    private long f858e;

    /* renamed from: f */
    private long f859f;

    /* renamed from: g */
    private long f860g;

    /* renamed from: h */
    float f861h;

    /* renamed from: i */
    private int f862i;

    /* renamed from: j */
    private volatile boolean f863j;

    /* renamed from: k */
    private volatile boolean f864k;

    /* renamed from: l */
    private volatile boolean f865l;

    /* renamed from: m */
    private boolean f866m;

    /* renamed from: n */
    private InterfaceC1400a f867n;

    /* renamed from: o */
    private int f868o;

    /* renamed from: p */
    private int f869p;

    /* renamed from: q */
    private int f870q;

    /* renamed from: r */
    private float f871r;

    /* renamed from: s */
    private float f872s;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.ui.GifImageView$a */
    public interface InterfaceC1400a {
        /* renamed from: a */
        void mo1196a();

        /* renamed from: a */
        void mo1197a(float f);

        /* renamed from: a */
        void mo1198a(boolean z);

        void onPlayEnd();

        void onPlayStart();
    }

    public GifImageView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    private void m1193a(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PdrR.STYLE_GIFVIEW, i, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(PdrR.STYLE_GIFVIEW_gifSrc, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(PdrR.STYLE_GIFVIEW_authPlay, true);
        this.f862i = typedArrayObtainStyledAttributes.getInt(PdrR.STYLE_GIFVIEW_playCount, -1);
        if (resourceId > 0) {
            setGifResource(resourceId, (InterfaceC1400a) null);
            if (z) {
                play(this.f862i);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        setLayerType(1, null);
    }

    /* renamed from: b */
    private void m1195b() {
        this.f863j = false;
        this.f858e = SystemClock.uptimeMillis();
        this.f864k = false;
        this.f865l = true;
        this.f859f = 0L;
        this.f860g = 0L;
    }

    private int getCurrentFrameTime() {
        if (this.f868o == 0) {
            return 0;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - this.f860g;
        int i = (int) ((jUptimeMillis - this.f858e) / this.f868o);
        int i2 = this.f862i;
        if (i2 != -1 && i >= i2) {
            this.f865l = false;
            InterfaceC1400a interfaceC1400a = this.f867n;
            if (interfaceC1400a != null) {
                interfaceC1400a.onPlayEnd();
            }
        }
        long j = jUptimeMillis - this.f858e;
        int i3 = this.f868o;
        float f = j % i3;
        this.f861h = f / i3;
        if (this.f867n != null && this.f865l) {
            double dDoubleValue = new BigDecimal(this.f861h).setScale(2, 4).doubleValue();
            if (dDoubleValue == 0.99d) {
                dDoubleValue = 1.0d;
            }
            this.f867n.mo1197a((float) dDoubleValue);
        }
        return (int) f;
    }

    public int getDuration() {
        Movie movie = this.f857d;
        if (movie != null) {
            return movie.duration();
        }
        return 0;
    }

    public boolean isPaused() {
        return this.f864k;
    }

    public boolean isPlaying() {
        return !this.f864k && this.f865l;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f857d != null) {
            if (this.f864k || !this.f865l) {
                m1194a(canvas);
                return;
            }
            if (this.f863j) {
                this.f857d.setTime(this.f868o - getCurrentFrameTime());
            } else {
                this.f857d.setTime(getCurrentFrameTime());
            }
            m1194a(canvas);
            m1192a();
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f871r = (getWidth() - this.f869p) / 2.0f;
        this.f872s = (getHeight() - this.f870q) / 2.0f;
        this.f866m = getVisibility() == 0;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        Movie movie = this.f857d;
        if (movie == null) {
            setMeasuredDimension(getSuggestedMinimumWidth(), getSuggestedMinimumHeight());
            return;
        }
        int iWidth = movie.width();
        int iHeight = this.f857d.height();
        int size = View.MeasureSpec.getSize(i);
        float f = 1.0f / (iWidth / size);
        this.f856c = f;
        this.f869p = size;
        int i3 = (int) (iHeight * f);
        this.f870q = i3;
        setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        this.f866m = i == 1;
        m1192a();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        this.f866m = i == 0;
        m1192a();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.f866m = i == 0;
        m1192a();
    }

    public void pause() {
        if (this.f857d == null || this.f864k || !this.f865l) {
            InterfaceC1400a interfaceC1400a = this.f867n;
            if (interfaceC1400a != null) {
                interfaceC1400a.mo1198a(false);
                return;
            }
            return;
        }
        this.f864k = true;
        invalidate();
        this.f859f = SystemClock.uptimeMillis();
        InterfaceC1400a interfaceC1400a2 = this.f867n;
        if (interfaceC1400a2 != null) {
            interfaceC1400a2.mo1198a(true);
        }
    }

    public void play(int i) {
        this.f862i = i;
        m1195b();
        InterfaceC1400a interfaceC1400a = this.f867n;
        if (interfaceC1400a != null) {
            interfaceC1400a.onPlayStart();
        }
        invalidate();
    }

    public void playOver() {
        if (this.f857d != null) {
            play(-1);
        }
    }

    public void playReverse() {
        if (this.f857d != null) {
            m1195b();
            this.f863j = true;
            InterfaceC1400a interfaceC1400a = this.f867n;
            if (interfaceC1400a != null) {
                interfaceC1400a.onPlayStart();
            }
            invalidate();
        }
    }

    public void setGifResource(int i, InterfaceC1400a interfaceC1400a) {
        if (interfaceC1400a != null) {
            this.f867n = interfaceC1400a;
        }
        m1195b();
        Movie movieDecodeStream = Movie.decodeStream(getResources().openRawResource(i));
        this.f857d = movieDecodeStream;
        this.f868o = movieDecodeStream.duration() == 0 ? 1000 : this.f857d.duration();
        requestLayout();
    }

    public void setOnPlayListener(InterfaceC1400a interfaceC1400a) {
        this.f867n = interfaceC1400a;
    }

    public void setPercent(float f) {
        int i;
        Movie movie = this.f857d;
        if (movie == null || (i = this.f868o) <= 0) {
            return;
        }
        this.f861h = f;
        movie.setTime((int) (i * f));
        m1192a();
        InterfaceC1400a interfaceC1400a = this.f867n;
        if (interfaceC1400a != null) {
            interfaceC1400a.mo1197a(f);
        }
    }

    public GifImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public GifImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f854a = 1.0f;
        this.f855b = 1.0f;
        this.f856c = 1.0f;
        this.f862i = -1;
        this.f863j = false;
        this.f866m = true;
        m1193a(context, attributeSet, i);
    }

    public void play() {
        if (this.f857d == null) {
            return;
        }
        if (this.f865l) {
            if (!this.f864k || this.f859f <= 0) {
                return;
            }
            this.f864k = false;
            this.f860g = (this.f860g + SystemClock.uptimeMillis()) - this.f859f;
            invalidate();
            InterfaceC1400a interfaceC1400a = this.f867n;
            if (interfaceC1400a != null) {
                interfaceC1400a.mo1196a();
                return;
            }
            return;
        }
        play(this.f862i);
    }

    public void setGifResource(int i) {
        setGifResource(i, (InterfaceC1400a) null);
    }

    public void setGifResource(String str, InterfaceC1400a interfaceC1400a) {
        this.f857d = Movie.decodeFile(str);
        this.f867n = interfaceC1400a;
        m1195b();
        this.f868o = this.f857d.duration() == 0 ? 1000 : this.f857d.duration();
        requestLayout();
        InterfaceC1400a interfaceC1400a2 = this.f867n;
        if (interfaceC1400a2 != null) {
            interfaceC1400a2.onPlayStart();
        }
    }

    /* renamed from: a */
    private void m1194a(Canvas canvas) {
        canvas.save();
        float f = this.f856c;
        canvas.scale(f, f);
        Movie movie = this.f857d;
        float f2 = this.f871r;
        float f3 = this.f856c;
        movie.draw(canvas, f2 / f3, this.f872s / f3);
        canvas.restore();
    }

    /* renamed from: a */
    private void m1192a() {
        if (this.f866m) {
            postInvalidateOnAnimation();
        }
    }
}
