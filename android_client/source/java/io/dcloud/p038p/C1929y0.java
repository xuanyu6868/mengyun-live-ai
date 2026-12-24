package io.dcloud.p038p;

import com.facebook.cache.disk.DefaultDiskStorage;
import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.common.util.JSUtil;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.y0 */
/* loaded from: classes2.dex */
public final class C1929y0 implements Closeable {

    /* renamed from: o */
    static final Pattern f2517o = Pattern.compile("[a-z0-9_-]{1,64}");

    /* renamed from: p */
    private static final OutputStream f2518p = new b();

    /* renamed from: a */
    private final File f2519a;

    /* renamed from: b */
    private final File f2520b;

    /* renamed from: c */
    private final File f2521c;

    /* renamed from: d */
    private final File f2522d;

    /* renamed from: e */
    private final int f2523e;

    /* renamed from: f */
    private long f2524f;

    /* renamed from: g */
    private final int f2525g;

    /* renamed from: i */
    private Writer f2527i;

    /* renamed from: k */
    private int f2529k;

    /* renamed from: h */
    private long f2526h = 0;

    /* renamed from: j */
    private final LinkedHashMap f2528j = new LinkedHashMap(0, 0.75f, true);

    /* renamed from: l */
    private long f2530l = 0;

    /* renamed from: m */
    final ThreadPoolExecutor f2531m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: n */
    private final Callable f2532n = new a();

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.y0$a */
    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (C1929y0.this) {
                if (C1929y0.this.f2527i == null) {
                    return null;
                }
                C1929y0.this.m2942h();
                if (C1929y0.this.m2935d()) {
                    C1929y0.this.m2941g();
                    C1929y0.this.f2529k = 0;
                }
                return null;
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.y0$b */
    class b extends OutputStream {
        b() {
        }

        @Override // java.io.OutputStream
        public void write(int i) {
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.y0$c */
    public final class c {

        /* renamed from: a */
        private final d f2534a;

        /* renamed from: b */
        private final boolean[] f2535b;

        /* renamed from: c */
        private boolean f2536c;

        /* renamed from: d */
        private boolean f2537d;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.p.y0$c$a */
        private class a extends FilterOutputStream {
            /* synthetic */ a(c cVar, OutputStream outputStream, a aVar) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    c.this.f2536c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    c.this.f2536c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    c.this.f2536c = true;
                }
            }

            private a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    c.this.f2536c = true;
                }
            }
        }

        /* synthetic */ c(C1929y0 c1929y0, d dVar, a aVar) {
            this(dVar);
        }

        private c(d dVar) {
            this.f2534a = dVar;
            this.f2535b = dVar.f2542c ? null : new boolean[C1929y0.this.f2525g];
        }

        /* renamed from: b */
        public void m2953b() {
            if (this.f2536c) {
                C1929y0.this.m2925a(this, false);
                C1929y0.this.m2946d(this.f2534a.f2540a);
            } else {
                C1929y0.this.m2925a(this, true);
            }
            this.f2537d = true;
        }

        /* renamed from: a */
        public OutputStream m2951a(int i) {
            FileOutputStream fileOutputStream;
            a aVar;
            synchronized (C1929y0.this) {
                if (this.f2534a.f2543d == this) {
                    if (!this.f2534a.f2542c) {
                        this.f2535b[i] = true;
                    }
                    File fileM2967b = this.f2534a.m2967b(i);
                    try {
                        fileOutputStream = new FileOutputStream(fileM2967b);
                    } catch (FileNotFoundException unused) {
                        C1929y0.this.f2519a.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileM2967b);
                        } catch (FileNotFoundException unused2) {
                            return C1929y0.f2518p;
                        }
                    }
                    aVar = new a(this, fileOutputStream, null);
                } else {
                    throw new IllegalStateException();
                }
            }
            return aVar;
        }

        /* renamed from: a */
        public void m2952a() {
            C1929y0.this.m2925a(this, false);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.y0$d */
    private final class d {

        /* renamed from: a */
        private final String f2540a;

        /* renamed from: b */
        private final long[] f2541b;

        /* renamed from: c */
        private boolean f2542c;

        /* renamed from: d */
        private c f2543d;

        /* renamed from: e */
        private long f2544e;

        /* synthetic */ d(C1929y0 c1929y0, String str, a aVar) {
            this(str);
        }

        private d(String str) {
            this.f2540a = str;
            this.f2541b = new long[C1929y0.this.f2525g];
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m2961b(String[] strArr) throws IOException {
            if (strArr.length != C1929y0.this.f2525g) {
                throw m2956a(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.f2541b[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw m2956a(strArr);
                }
            }
        }

        /* renamed from: a */
        public String m2966a() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.f2541b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* renamed from: a */
        private IOException m2956a(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: a */
        public File m2965a(int i) {
            return new File(C1929y0.this.f2519a, this.f2540a + Operators.DOT_STR + i);
        }

        /* renamed from: b */
        public File m2967b(int i) {
            return new File(C1929y0.this.f2519a, this.f2540a + Operators.DOT_STR + i + DefaultDiskStorage.FileType.TEMP);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.y0$e */
    public final class e implements Closeable {

        /* renamed from: a */
        private final String f2546a;

        /* renamed from: b */
        private final long f2547b;

        /* renamed from: c */
        private final InputStream[] f2548c;

        /* renamed from: d */
        private final long[] f2549d;

        /* synthetic */ e(C1929y0 c1929y0, String str, long j, InputStream[] inputStreamArr, long[] jArr, a aVar) {
            this(str, j, inputStreamArr, jArr);
        }

        /* renamed from: a */
        public InputStream m2968a(int i) {
            return this.f2548c[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            for (InputStream inputStream : this.f2548c) {
                AbstractC1789b5.m1771a(inputStream);
            }
        }

        public String getString(int i) {
            return C1929y0.m2929b(m2968a(i));
        }

        private e(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.f2546a = str;
            this.f2547b = j;
            this.f2548c = inputStreamArr;
            this.f2549d = jArr;
        }
    }

    private C1929y0(File file, int i, int i2, long j) {
        this.f2519a = file;
        this.f2523e = i;
        this.f2520b = new File(file, "journal");
        this.f2521c = new File(file, "journal.tmp");
        this.f2522d = new File(file, "journal.bkp");
        this.f2525g = i2;
        this.f2524f = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public synchronized void m2941g() {
        Writer writer = this.f2527i;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f2521c), AbstractC1789b5.f1663a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f2523e));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f2525g));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (d dVar : this.f2528j.values()) {
                if (dVar.f2543d != null) {
                    bufferedWriter.write("DIRTY " + dVar.f2540a + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + dVar.f2540a + dVar.m2966a() + '\n');
                }
            }
            bufferedWriter.close();
            if (this.f2520b.exists()) {
                m2928a(this.f2520b, this.f2522d, true);
            }
            m2928a(this.f2521c, this.f2520b, false);
            this.f2522d.delete();
            this.f2527i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f2520b, true), AbstractC1789b5.f1663a));
        } catch (Throwable th) {
            bufferedWriter.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m2942h() {
        while (this.f2526h > this.f2524f) {
            m2946d((String) ((Map.Entry) this.f2528j.entrySet().iterator().next()).getKey());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f2527i == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f2528j.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            d dVar = (d) obj;
            if (dVar.f2543d != null) {
                dVar.f2543d.m2952a();
            }
        }
        m2942h();
        this.f2527i.close();
        this.f2527i = null;
    }

    public synchronized void flush() {
        m2930b();
        m2942h();
        this.f2527i.flush();
    }

    /* renamed from: c */
    private void m2933c(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f2528j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        d dVar = (d) this.f2528j.get(strSubstring);
        a aVar = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, aVar);
            this.f2528j.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(Operators.SPACE_STR);
            dVar.f2542c = true;
            dVar.f2543d = null;
            dVar.m2961b(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f2543d = new c(this, dVar, aVar);
        } else {
            if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
                return;
            }
            throw new IOException("unexpected journal line: " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public boolean m2935d() {
        int i = this.f2529k;
        return i >= 2000 && i >= this.f2528j.size();
    }

    /* renamed from: e */
    private void m2936e() throws IOException {
        m2927a(this.f2521c);
        Iterator it = this.f2528j.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int i = 0;
            if (dVar.f2543d == null) {
                while (i < this.f2525g) {
                    this.f2526h += dVar.f2541b[i];
                    i++;
                }
            } else {
                dVar.f2543d = null;
                while (i < this.f2525g) {
                    m2927a(dVar.m2965a(i));
                    m2927a(dVar.m2967b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: f */
    private void m2939f() throws IOException {
        C1891r4 c1891r4 = new C1891r4(new FileInputStream(this.f2520b), AbstractC1789b5.f1663a);
        try {
            String strM2642b = c1891r4.m2642b();
            String strM2642b2 = c1891r4.m2642b();
            String strM2642b3 = c1891r4.m2642b();
            String strM2642b4 = c1891r4.m2642b();
            String strM2642b5 = c1891r4.m2642b();
            if (!"libcore.io.DiskLruCache".equals(strM2642b) || !"1".equals(strM2642b2) || !Integer.toString(this.f2523e).equals(strM2642b3) || !Integer.toString(this.f2525g).equals(strM2642b4) || !"".equals(strM2642b5)) {
                throw new IOException("unexpected journal header: [" + strM2642b + ", " + strM2642b2 + ", " + strM2642b4 + ", " + strM2642b5 + Operators.ARRAY_END_STR);
            }
            int i = 0;
            while (true) {
                try {
                    m2933c(c1891r4.m2642b());
                    i++;
                } catch (EOFException unused) {
                    this.f2529k = i - this.f2528j.size();
                    AbstractC1789b5.m1771a(c1891r4);
                    return;
                }
            }
        } catch (Throwable th) {
            AbstractC1789b5.m1771a(c1891r4);
            throw th;
        }
    }

    /* renamed from: b */
    public synchronized e m2944b(String str) throws Throwable {
        Throwable th;
        InputStream inputStream;
        try {
            m2930b();
            m2937e(str);
            d dVar = (d) this.f2528j.get(str);
            if (dVar == null) {
                return null;
            }
            if (!dVar.f2542c) {
                return null;
            }
            InputStream[] inputStreamArr = new InputStream[this.f2525g];
            for (int i = 0; i < this.f2525g; i++) {
                try {
                    try {
                        try {
                            inputStreamArr[i] = new FileInputStream(dVar.m2965a(i));
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    } catch (FileNotFoundException unused) {
                        for (int i2 = 0; i2 < this.f2525g && (inputStream = inputStreamArr[i2]) != null; i2++) {
                            AbstractC1789b5.m1771a(inputStream);
                        }
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            }
            this.f2529k++;
            this.f2527i.append((CharSequence) ("READ " + str + '\n'));
            if (m2935d()) {
                this.f2531m.submit(this.f2532n);
            }
            return new e(this, str, dVar.f2544e, inputStreamArr, dVar.f2541b, null);
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: d */
    public synchronized boolean m2946d(String str) {
        m2930b();
        m2937e(str);
        d dVar = (d) this.f2528j.get(str);
        if (dVar != null && dVar.f2543d == null) {
            for (int i = 0; i < this.f2525g; i++) {
                File fileM2965a = dVar.m2965a(i);
                if (fileM2965a.exists() && !fileM2965a.delete()) {
                    throw new IOException("failed to delete " + fileM2965a);
                }
                this.f2526h -= dVar.f2541b[i];
                dVar.f2541b[i] = 0;
            }
            this.f2529k++;
            this.f2527i.append((CharSequence) ("REMOVE " + str + '\n'));
            this.f2528j.remove(str);
            if (m2935d()) {
                this.f2531m.submit(this.f2532n);
            }
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public static C1929y0 m2921a(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    m2928a(file2, file3, false);
                }
            }
            C1929y0 c1929y0 = new C1929y0(file, i, i2, j);
            if (c1929y0.f2520b.exists()) {
                try {
                    c1929y0.m2939f();
                    c1929y0.m2936e();
                    c1929y0.f2527i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(c1929y0.f2520b, true), AbstractC1789b5.f1663a));
                    return c1929y0;
                } catch (IOException e2) {
                    System.out.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                    c1929y0.m2945c();
                }
            }
            file.mkdirs();
            C1929y0 c1929y02 = new C1929y0(file, i, i2, j);
            c1929y02.m2941g();
            return c1929y02;
        }
        throw new IllegalArgumentException("valueCount <= 0");
    }

    /* renamed from: e */
    private void m2937e(String str) {
        if (f2517o.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + JSUtil.QUOTE);
    }

    /* renamed from: c */
    public void m2945c() throws IOException {
        close();
        AbstractC1789b5.m1772a(this.f2519a);
    }

    /* renamed from: b */
    private void m2930b() {
        if (this.f2527i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m2929b(InputStream inputStream) {
        return AbstractC1789b5.m1770a((Reader) new InputStreamReader(inputStream, AbstractC1789b5.f1664b));
    }

    /* renamed from: a */
    private static void m2927a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    private static void m2928a(File file, File file2, boolean z) throws IOException {
        if (z) {
            m2927a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    public c m2943a(String str) {
        return m2920a(str, -1L);
    }

    /* renamed from: a */
    private synchronized c m2920a(String str, long j) {
        m2930b();
        m2937e(str);
        d dVar = (d) this.f2528j.get(str);
        a aVar = null;
        if (j != -1 && (dVar == null || dVar.f2544e != j)) {
            return null;
        }
        if (dVar != null) {
            if (dVar.f2543d != null) {
                return null;
            }
        } else {
            dVar = new d(this, str, aVar);
            this.f2528j.put(str, dVar);
        }
        c cVar = new c(this, dVar, aVar);
        dVar.f2543d = cVar;
        this.f2527i.write("DIRTY " + str + '\n');
        this.f2527i.flush();
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m2925a(c cVar, boolean z) {
        d dVar = cVar.f2534a;
        if (dVar.f2543d == cVar) {
            if (z && !dVar.f2542c) {
                for (int i = 0; i < this.f2525g; i++) {
                    if (cVar.f2535b[i]) {
                        if (!dVar.m2967b(i).exists()) {
                            cVar.m2952a();
                            return;
                        }
                    } else {
                        cVar.m2952a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f2525g; i2++) {
                File fileM2967b = dVar.m2967b(i2);
                if (z) {
                    if (fileM2967b.exists()) {
                        File fileM2965a = dVar.m2965a(i2);
                        fileM2967b.renameTo(fileM2965a);
                        long j = dVar.f2541b[i2];
                        long length = fileM2965a.length();
                        dVar.f2541b[i2] = length;
                        this.f2526h = (this.f2526h - j) + length;
                    }
                } else {
                    m2927a(fileM2967b);
                }
            }
            this.f2529k++;
            dVar.f2543d = null;
            if (!(dVar.f2542c | z)) {
                this.f2528j.remove(dVar.f2540a);
                this.f2527i.write("REMOVE " + dVar.f2540a + '\n');
            } else {
                dVar.f2542c = true;
                this.f2527i.write("CLEAN " + dVar.f2540a + dVar.m2966a() + '\n');
                if (z) {
                    long j2 = this.f2530l;
                    this.f2530l = 1 + j2;
                    dVar.f2544e = j2;
                }
            }
            this.f2527i.flush();
            if (this.f2526h > this.f2524f || m2935d()) {
                this.f2531m.submit(this.f2532n);
                return;
            }
            return;
        }
        throw new IllegalStateException();
    }
}
