package io.dcloud.p038p;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.r4 */
/* loaded from: classes2.dex */
class C1891r4 implements Closeable {

    /* renamed from: a */
    private final InputStream f2310a;

    /* renamed from: b */
    private final Charset f2311b;

    /* renamed from: c */
    private byte[] f2312c;

    /* renamed from: d */
    private int f2313d;

    /* renamed from: e */
    private int f2314e;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.r4$a */
    class a extends ByteArrayOutputStream {
        a(int i) {
            super(i);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i = ((ByteArrayOutputStream) this).count;
            if (i > 0) {
                int i2 = i - 1;
                if (((ByteArrayOutputStream) this).buf[i2] == 13) {
                    i = i2;
                }
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i, C1891r4.this.f2311b.name());
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        }
    }

    public C1891r4(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m2642b() {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.f2310a) {
            if (this.f2312c == null) {
                throw new IOException("LineReader is closed");
            }
            if (this.f2313d >= this.f2314e) {
                m2641a();
            }
            for (int i3 = this.f2313d; i3 != this.f2314e; i3++) {
                byte[] bArr2 = this.f2312c;
                if (bArr2[i3] == 10) {
                    int i4 = this.f2313d;
                    if (i3 != i4) {
                        i2 = i3 - 1;
                        if (bArr2[i2] != 13) {
                            i2 = i3;
                        }
                    }
                    String str = new String(bArr2, i4, i2 - i4, this.f2311b.name());
                    this.f2313d = i3 + 1;
                    return str;
                }
            }
            a aVar = new a((this.f2314e - this.f2313d) + 80);
            loop1: while (true) {
                byte[] bArr3 = this.f2312c;
                int i5 = this.f2313d;
                aVar.write(bArr3, i5, this.f2314e - i5);
                this.f2314e = -1;
                m2641a();
                i = this.f2313d;
                while (i != this.f2314e) {
                    bArr = this.f2312c;
                    if (bArr[i] == 10) {
                        break loop1;
                    }
                    i++;
                }
            }
            int i6 = this.f2313d;
            if (i != i6) {
                aVar.write(bArr, i6, i - i6);
            }
            this.f2313d = i + 1;
            return aVar.toString();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f2310a) {
            if (this.f2312c != null) {
                this.f2312c = null;
                this.f2310a.close();
            }
        }
    }

    public C1891r4(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(AbstractC1789b5.f1663a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f2310a = inputStream;
        this.f2311b = charset;
        this.f2312c = new byte[i];
    }

    /* renamed from: a */
    private void m2641a() throws IOException {
        InputStream inputStream = this.f2310a;
        byte[] bArr = this.f2312c;
        int i = inputStream.read(bArr, 0, bArr.length);
        if (i == -1) {
            throw new EOFException();
        }
        this.f2313d = 0;
        this.f2314e = i;
    }
}
