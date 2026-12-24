package org.mozilla.universalchardet;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class EncodingDetectorInputStream extends InputStream {
    private final UniversalDetector detector = new UniversalDetector(null);

    /* renamed from: in */
    private InputStream f3015in;

    public EncodingDetectorInputStream(InputStream inputStream) {
        this.f3015in = inputStream;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f3015in.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3015in.close();
    }

    public String getDetectedCharset() {
        return this.detector.getDetectedCharset();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f3015in.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f3015in.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) >= 0) {
            return bArr[0];
        }
        return -1;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.f3015in.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        if (this.detector.isDone()) {
            return this.f3015in.skip(j);
        }
        int i = 0;
        long j2 = -1;
        for (long j3 = 0; j3 < j && i >= 0; j3++) {
            i = this.f3015in.read();
            j2++;
        }
        return j2;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f3015in.read(bArr, i, i2);
        if (!this.detector.isDone() && i3 > 0) {
            this.detector.handleData(bArr, i, i3);
        }
        if (i3 == -1) {
            this.detector.dataEnd();
        }
        return i3;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
}
