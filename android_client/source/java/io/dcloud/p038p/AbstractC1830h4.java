package io.dcloud.p038p;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.h4 */
/* loaded from: classes2.dex */
public abstract class AbstractC1830h4 {

    /* renamed from: a */
    private static WeakReference f1990a = null;

    /* renamed from: b */
    private static File f1991b = null;

    /* renamed from: c */
    private static final HandlerThread f1992c;

    /* renamed from: d */
    private static final Handler f1993d;

    /* renamed from: e */
    private static final Handler f1994e;

    /* renamed from: f */
    private static boolean f1995f = false;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.h4$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ o f1996a;

        a(o oVar) {
            this.f1996a = oVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1996a.mo2170a(null, null);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.h4$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ o f1997a;

        /* renamed from: b */
        final /* synthetic */ Bitmap f1998b;

        b(o oVar, Bitmap bitmap) {
            this.f1997a = oVar;
            this.f1998b = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1997a.mo2170a(null, this.f1998b);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.h4$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ o f1999a;

        c(o oVar) {
            this.f1999a = oVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1999a.mo2170a(null, null);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.h4$d */
    class d implements PixelCopy.OnPixelCopyFinishedListener {

        /* renamed from: a */
        final /* synthetic */ List f2000a;

        /* renamed from: b */
        final /* synthetic */ Bitmap f2001b;

        /* renamed from: c */
        final /* synthetic */ List f2002c;

        /* renamed from: d */
        final /* synthetic */ int f2003d;

        /* renamed from: e */
        final /* synthetic */ Bitmap f2004e;

        /* renamed from: f */
        final /* synthetic */ o f2005f;

        d(List list, Bitmap bitmap, List list2, int i, Bitmap bitmap2, o oVar) {
            this.f2000a = list;
            this.f2001b = bitmap;
            this.f2002c = list2;
            this.f2003d = i;
            this.f2004e = bitmap2;
            this.f2005f = oVar;
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public void onPixelCopyFinished(int i) {
            if (i == 0) {
                this.f2000a.add(this.f2001b);
            } else {
                this.f2000a.add(Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888));
            }
            AbstractC1830h4.m2083b(this.f2002c, this.f2003d + 1, this.f2004e, this.f2000a, this.f2005f);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.h4$e */
    class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ File f2006a;

        e(File file) {
            this.f2006a = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            File[] fileArrListFiles;
            try {
                File file = this.f2006a;
                if (file != null && file.exists() && (fileArrListFiles = this.f2006a.listFiles()) != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    for (File file2 : fileArrListFiles) {
                        if (jCurrentTimeMillis - file2.lastModified() > 604800000) {
                            AbstractC1830h4.m2084c(file2);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.h4$f */
    class f implements o {

        /* renamed from: a */
        final /* synthetic */ View f2007a;

        /* renamed from: b */
        final /* synthetic */ Activity f2008b;

        /* renamed from: c */
        final /* synthetic */ String f2009c;

        f(View view, Activity activity, String str) {
            this.f2007a = view;
            this.f2008b = activity;
            this.f2009c = str;
        }

        @Override // io.dcloud.p038p.AbstractC1830h4.o
        /* renamed from: a */
        public void mo2170a(Bitmap bitmap, Bitmap bitmap2) {
            AbstractC1830h4.m2081b("captureAndSaveAuto", bitmap, bitmap2, this.f2007a, this.f2008b, this.f2009c);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.h4$g */
    class g implements o {

        /* renamed from: a */
        final /* synthetic */ Activity f2010a;

        /* renamed from: b */
        final /* synthetic */ String f2011b;

        g(Activity activity, String str) {
            this.f2010a = activity;
            this.f2011b = str;
        }

        @Override // io.dcloud.p038p.AbstractC1830h4.o
        /* renamed from: a */
        public void mo2170a(Bitmap bitmap, Bitmap bitmap2) {
            AbstractC1830h4.m2081b("captureTopAndSaveAuto", bitmap, bitmap2, null, this.f2010a, this.f2011b);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.h4$h */
    class h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ View f2012a;

        /* renamed from: b */
        final /* synthetic */ Activity f2013b;

        /* renamed from: c */
        final /* synthetic */ boolean f2014c;

        /* renamed from: d */
        final /* synthetic */ o f2015d;

        h(View view, Activity activity, boolean z, o oVar) {
            this.f2012a = view;
            this.f2013b = activity;
            this.f2014c = z;
            this.f2015d = oVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1830h4.m2078b(this.f2012a, this.f2013b, this.f2014c, this.f2015d);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.h4$i */
    class i implements Application.ActivityLifecycleCallbacks {
        i() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (AbstractC1830h4.f1990a == null || AbstractC1830h4.f1990a.get() != activity) {
                return;
            }
            WeakReference unused = AbstractC1830h4.f1990a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            WeakReference unused = AbstractC1830h4.f1990a = new WeakReference(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.h4$j */
    class j implements o {

        /* renamed from: a */
        final /* synthetic */ Bitmap f2016a;

        /* renamed from: b */
        final /* synthetic */ View f2017b;

        /* renamed from: c */
        final /* synthetic */ List f2018c;

        /* renamed from: d */
        final /* synthetic */ int f2019d;

        /* renamed from: e */
        final /* synthetic */ o f2020e;

        j(Bitmap bitmap, View view, List list, int i, o oVar) {
            this.f2016a = bitmap;
            this.f2017b = view;
            this.f2018c = list;
            this.f2019d = i;
            this.f2020e = oVar;
        }

        @Override // io.dcloud.p038p.AbstractC1830h4.o
        /* renamed from: a */
        public void mo2170a(Bitmap bitmap, Bitmap bitmap2) {
            if (bitmap2 != null) {
                bitmap = bitmap2;
            }
            if (bitmap != null) {
                Canvas canvas = new Canvas(this.f2016a);
                this.f2017b.getLocationOnScreen(new int[2]);
                canvas.drawBitmap(bitmap, r1[0], r1[1], (Paint) null);
            }
            AbstractC1830h4.m2082b(this.f2018c, this.f2019d + 1, this.f2016a, this.f2020e);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.h4$k */
    class k implements Runnable {

        /* renamed from: a */
        final /* synthetic */ o f2021a;

        k(o oVar) {
            this.f2021a = oVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2021a.mo2170a(null, null);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.h4$l */
    class l implements Runnable {

        /* renamed from: a */
        final /* synthetic */ o f2022a;

        /* renamed from: b */
        final /* synthetic */ Bitmap f2023b;

        l(o oVar, Bitmap bitmap) {
            this.f2022a = oVar;
            this.f2023b = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2022a.mo2170a(null, this.f2023b);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.h4$m */
    class m implements PixelCopy.OnPixelCopyFinishedListener {

        /* renamed from: a */
        final /* synthetic */ o f2024a;

        /* renamed from: b */
        final /* synthetic */ Bitmap f2025b;

        /* renamed from: c */
        final /* synthetic */ View f2026c;

        m(o oVar, Bitmap bitmap, View view) {
            this.f2024a = oVar;
            this.f2025b = bitmap;
            this.f2026c = view;
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public void onPixelCopyFinished(int i) {
            if (i == 0) {
                this.f2024a.mo2170a(null, this.f2025b);
            } else {
                AbstractC1830h4.m2079b(this.f2026c, this.f2024a);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.h4$n */
    class n implements PixelCopy.OnPixelCopyFinishedListener {

        /* renamed from: a */
        final /* synthetic */ o f2027a;

        /* renamed from: b */
        final /* synthetic */ Bitmap f2028b;

        /* renamed from: c */
        final /* synthetic */ View f2029c;

        n(o oVar, Bitmap bitmap, View view) {
            this.f2027a = oVar;
            this.f2028b = bitmap;
            this.f2029c = view;
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public void onPixelCopyFinished(int i) {
            if (i == 0) {
                this.f2027a.mo2170a(null, this.f2028b);
            } else {
                AbstractC1830h4.m2079b(this.f2029c, this.f2027a);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.h4$o */
    private interface o {
        /* renamed from: a */
        void mo2170a(Bitmap bitmap, Bitmap bitmap2);
    }

    static {
        HandlerThread handlerThread = new HandlerThread("ScreenshotWorker");
        f1992c = handlerThread;
        handlerThread.start();
        f1993d = new Handler(handlerThread.getLooper());
        f1994e = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m2078b(View view, Activity activity, boolean z, o oVar) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            f1994e.post(new h(view, activity, z, oVar));
            return;
        }
        if (activity != null && view != null) {
            m2069a(view, activity.getWindow(), oVar);
        } else if (view != null) {
            m2069a(view, (Window) null, oVar);
        } else {
            m2063a(activity, z, oVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m2084c(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                m2084c(file2);
            }
        }
        file.delete();
    }

    /* renamed from: a */
    public static void m2067a(View view, Activity activity, String str) {
        m2078b(view, activity, false, (o) new f(view, activity, str));
    }

    /* renamed from: a */
    public static void m2064a(Activity activity, boolean z, String str) {
        m2078b((View) null, activity, z, new g(activity, str));
    }

    /* renamed from: a */
    public static void m2065a(Application application) {
        if (f1995f) {
            return;
        }
        f1995f = true;
        File externalFilesDir = application.getExternalFilesDir("feedback");
        if (externalFilesDir != null) {
            f1991b = externalFilesDir;
            m2080b(externalFilesDir);
        }
        application.registerActivityLifecycleCallbacks(new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m2082b(List list, int i2, Bitmap bitmap, o oVar) {
        if (i2 >= list.size()) {
            m2076a(list, bitmap, oVar);
        } else {
            View view = (View) list.get(i2);
            m2069a(view, m2059a(view), new j(bitmap, view, list, i2, oVar));
        }
    }

    /* renamed from: a */
    private static void m2063a(Activity activity, boolean z, o oVar) {
        WeakReference weakReference = f1990a;
        Activity activity2 = weakReference != null ? (Activity) weakReference.get() : null;
        if (activity2 != null) {
            activity = activity2;
        }
        ArrayList arrayList = new ArrayList();
        if (!z) {
            arrayList.addAll(m2077b());
            if (arrayList.isEmpty() && activity != null) {
                arrayList.add(activity.getWindow().getDecorView());
            }
        } else if (activity != null) {
            arrayList.add(activity.getWindow().getDecorView());
        }
        if (arrayList.isEmpty()) {
            oVar.mo2170a(null, null);
            return;
        }
        View view = (View) arrayList.get(0);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) view.getContext().getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            displayMetrics = view.getResources().getDisplayMetrics();
        }
        int width = displayMetrics.widthPixels;
        int height = displayMetrics.heightPixels;
        if (width <= 0 || height <= 0) {
            width = view.getWidth();
            height = view.getHeight();
        }
        if (width > 0 && height > 0) {
            m2082b(arrayList, 0, Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888), oVar);
        } else {
            oVar.mo2170a(null, null);
        }
    }

    /* renamed from: b */
    private static List m2077b() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList = new ArrayList();
        try {
            Class<?> cls = Class.forName("android.view.WindowManagerGlobal");
            Object objInvoke = cls.getMethod("getInstance", null).invoke(null, null);
            Field declaredField = cls.getDeclaredField("mViews");
            declaredField.setAccessible(true);
            List list = (List) declaredField.get(objInvoke);
            Field declaredField2 = cls.getDeclaredField("mParams");
            declaredField2.setAccessible(true);
            List list2 = (List) declaredField2.get(objInvoke);
            if (list != null) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    View view = (View) list.get(i2);
                    if (view.getVisibility() == 0 && view.isShown() && view.getWidth() > 0 && view.getHeight() > 0 && (list2 == null || i2 >= list2.size() || ((WindowManager.LayoutParams) list2.get(i2)).type != 2005)) {
                        arrayList.add(view);
                    }
                }
            }
            return arrayList;
        } catch (Exception e2) {
            e2.printStackTrace();
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m2079b(View view, o oVar) {
        try {
            if (view.getWidth() > 0 && view.getHeight() > 0) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Drawable background = view.getBackground();
                if (background != null) {
                    background.draw(canvas);
                }
                view.draw(canvas);
                m2066a(canvas, view, view);
                f1993d.post(new b(oVar, bitmapCreateBitmap));
                return;
            }
            f1993d.post(new a(oVar));
        } catch (Exception e2) {
            e2.printStackTrace();
            f1993d.post(new c(oVar));
        }
    }

    /* renamed from: a */
    private static void m2069a(View view, Window window, o oVar) {
        View decorView;
        if (view.getWidth() > 0 && view.getHeight() > 0) {
            if (view instanceof TextureView) {
                f1993d.post(new l(oVar, ((TextureView) view).getBitmap()));
                return;
            }
            if (Build.VERSION.SDK_INT >= 24 && (view instanceof SurfaceView)) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
                try {
                    PixelCopy.request((SurfaceView) view, bitmapCreateBitmap, new m(oVar, bitmapCreateBitmap, view), f1993d);
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            if (Build.VERSION.SDK_INT >= 26) {
                if (window == null) {
                    window = m2059a(view);
                }
                if (window != null && (decorView = window.getDecorView()) != null && view.getWindowToken() != decorView.getWindowToken()) {
                    window = null;
                }
                if (window != null && window.getDecorView() != null) {
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int i2 = iArr[0];
                    try {
                        PixelCopy.request(window, new Rect(i2, iArr[1], view.getWidth() + i2, iArr[1] + view.getHeight()), bitmapCreateBitmap2, new n(oVar, bitmapCreateBitmap2, view), f1993d);
                        return;
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
            }
            m2079b(view, oVar);
            return;
        }
        f1993d.post(new k(oVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m2083b(List list, int i2, Bitmap bitmap, List list2, o oVar) {
        Bitmap bitmapCreateBitmap;
        if (i2 >= list.size()) {
            if (list2.isEmpty()) {
                bitmapCreateBitmap = null;
            } else {
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    Bitmap bitmap2 = (Bitmap) it.next();
                    height += bitmap2.getHeight();
                    if (bitmap2.getWidth() > width) {
                        width = bitmap2.getWidth();
                    }
                }
                try {
                    bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    canvas.drawColor(-16777216);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    int height2 = bitmap.getHeight();
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        Bitmap bitmap3 = (Bitmap) it2.next();
                        canvas.drawBitmap(bitmap3, 0.0f, height2, (Paint) null);
                        height2 += bitmap3.getHeight();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    bitmapCreateBitmap = bitmap;
                }
            }
            if (!list2.isEmpty()) {
                try {
                    Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                    Canvas canvas2 = new Canvas(bitmapCopy);
                    Paint paint = new Paint();
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    for (int size = list.size() - 1; size >= 0; size--) {
                        SurfaceView surfaceView = (SurfaceView) list.get(size);
                        Bitmap bitmap4 = (Bitmap) list2.get(size);
                        surfaceView.getLocationOnScreen(new int[2]);
                        canvas2.drawBitmap(bitmap4, r9[0], r9[1], paint);
                    }
                    bitmap = bitmapCopy;
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            oVar.mo2170a(bitmapCreateBitmap, bitmap);
            return;
        }
        SurfaceView surfaceView2 = (SurfaceView) list.get(i2);
        if (surfaceView2.getWidth() > 0 && surfaceView2.getHeight() > 0) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(surfaceView2.getWidth(), surfaceView2.getHeight(), Bitmap.Config.ARGB_8888);
            try {
                PixelCopy.request(surfaceView2, bitmapCreateBitmap2, new d(list2, bitmapCreateBitmap2, list, i2, bitmap, oVar), f1993d);
                return;
            } catch (Exception e4) {
                e4.printStackTrace();
                list2.add(Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888));
                m2083b(list, i2 + 1, bitmap, list2, oVar);
                return;
            }
        }
        m2083b(list, i2 + 1, bitmap, list2, oVar);
    }

    /* renamed from: a */
    private static Window m2059a(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow();
            }
        }
        return null;
    }

    /* renamed from: a */
    private static void m2066a(Canvas canvas, View view, View view2) {
        Bitmap bitmap;
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                m2066a(canvas, view, viewGroup.getChildAt(childCount));
            }
            return;
        }
        if ((view2 instanceof TextureView) && view2.getVisibility() == 0 && (bitmap = ((TextureView) view2).getBitmap()) != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int[] iArr2 = new int[2];
            view2.getLocationOnScreen(iArr2);
            float f2 = iArr2[0] - iArr[0];
            float f3 = iArr2[1] - iArr[1];
            Paint paint = new Paint();
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
            canvas.drawBitmap(bitmap, f2, f3, paint);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static void m2081b(String str, Bitmap bitmap, Bitmap bitmap2, View view, Activity activity, String str2) {
        File fileM2060a;
        File fileM2060a2;
        WeakReference weakReference;
        if (bitmap == null && bitmap2 == null) {
            Log.w("ScreenshotHelper", str + ": capture failed");
            return;
        }
        if (activity == 0 && (weakReference = f1990a) != null) {
            activity = (Context) weakReference.get();
        }
        if (activity == 0 && view != null) {
            activity = view.getContext();
        }
        if (activity == 0 && f1991b == null) {
            Log.w("ScreenshotHelper", str + ": no context available to save");
            return;
        }
        try {
            File externalFilesDir = f1991b;
            if (externalFilesDir == null && activity != 0) {
                externalFilesDir = activity.getExternalFilesDir("feedback");
            }
            if (externalFilesDir == null) {
                return;
            }
            if (!externalFilesDir.exists()) {
                externalFilesDir.mkdirs();
            }
            String str3 = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS", Locale.getDefault()).format(new Date());
            if (str2 == null || str2.isEmpty()) {
                str2 = "screenshot";
            }
            File file = new File(externalFilesDir, str3 + "_" + str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            if (bitmap != null && (fileM2060a2 = m2060a(bitmap, new File(file, "appended.png"))) != null) {
                Log.i("ScreenshotHelper", str + ": appended saved at " + fileM2060a2.getAbsolutePath());
            }
            if (bitmap2 == null || (fileM2060a = m2060a(bitmap2, new File(file, "layered.png"))) == null) {
                return;
            }
            Log.i("ScreenshotHelper", str + ": layered saved at " + fileM2060a.getAbsolutePath());
        } catch (Exception e2) {
            e2.printStackTrace();
            Log.w("ScreenshotHelper", str + ": save failed " + e2.getMessage());
        }
    }

    /* renamed from: a */
    private static void m2076a(List list, Bitmap bitmap, o oVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m2071a((View) it.next(), arrayList);
        }
        if (arrayList.isEmpty()) {
            oVar.mo2170a(null, bitmap);
        } else {
            m2083b(arrayList, 0, bitmap, new ArrayList(), oVar);
        }
    }

    /* renamed from: a */
    private static void m2071a(View view, List list) {
        if ((view instanceof SurfaceView) && view.getVisibility() == 0) {
            list.add((SurfaceView) view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                m2071a(viewGroup.getChildAt(i2), list);
            }
        }
    }

    /* renamed from: a */
    private static File m2060a(Bitmap bitmap, File file) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return file;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    private static void m2080b(File file) {
        f1993d.post(new e(file));
    }
}
