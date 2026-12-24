package org.mozilla.universalchardet;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class UnicodeBOMInputStream extends InputStream {
    private final BOM bom;

    /* renamed from: in */
    private final PushbackInputStream f3016in;
    private boolean skipped;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public static final class BOM {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        final byte[] bytes;
        private final String description;
        public static final BOM NONE = new BOM(new byte[0], "NONE");
        public static final BOM UTF_8 = new BOM(new byte[]{-17, -69, -65}, "UTF-8");
        public static final BOM UTF_16_LE = new BOM(new byte[]{-1, -2}, "UTF-16 little-endian");
        public static final BOM UTF_16_BE = new BOM(new byte[]{-2, -1}, "UTF-16 big-endian");
        public static final BOM UTF_32_LE = new BOM(new byte[]{-1, -2, 0, 0}, "UTF-32 little-endian");
        public static final BOM UTF_32_BE = new BOM(new byte[]{0, 0, -2, -1}, "UTF-32 big-endian");

        private BOM(byte[] bArr, String str) {
            this.bytes = bArr;
            this.description = str;
        }

        public final byte[] getBytes() {
            byte[] bArr = this.bytes;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            return bArr2;
        }

        public final String toString() {
            return this.description;
        }
    }

    public UnicodeBOMInputStream(InputStream inputStream) throws IOException {
        this(inputStream, true);
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f3016in.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3016in.close();
    }

    public final BOM getBOM() {
        return this.bom;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
        this.f3016in.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f3016in.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        this.skipped = true;
        return this.f3016in.read();
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f3016in.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        this.skipped = true;
        return this.f3016in.skip(j);
    }

    public final synchronized UnicodeBOMInputStream skipBOM() throws IOException {
        if (this.skipped) {
            return this;
        }
        long length = this.bom.bytes.length;
        for (long jSkip = this.f3016in.skip(length); jSkip < length; jSkip++) {
            this.f3016in.read();
        }
        this.skipped = true;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public UnicodeBOMInputStream(InputStream inputStream, boolean z) throws IOException {
        this.skipped = false;
        if (inputStream == null) {
            throw new NullPointerException("invalid input stream: null is not allowed");
        }
        PushbackInputStream pushbackInputStream = new PushbackInputStream(inputStream, 4);
        this.f3016in = pushbackInputStream;
        byte[] bArr = new byte[4];
        int i = pushbackInputStream.read(bArr);
        if (i == 2) {
            byte b = bArr[0];
            if (b == -1 && bArr[1] == -2) {
                this.bom = BOM.UTF_16_LE;
            } else if (b == -2 && bArr[1] == -1) {
                this.bom = BOM.UTF_16_BE;
            } else {
                this.bom = BOM.NONE;
            }
        } else if (i == 3) {
            if (bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65) {
                this.bom = BOM.UTF_8;
            }
        } else if (i == 4) {
            byte b2 = bArr[0];
            if (b2 == -1 && bArr[1] == -2 && bArr[2] == 0 && bArr[3] == 0) {
                this.bom = BOM.UTF_32_LE;
            } else if (b2 == 0 && bArr[1] == 0 && bArr[2] == -2 && bArr[3] == -1) {
                this.bom = BOM.UTF_32_BE;
            }
        }
        if (i > 0) {
            pushbackInputStream.unread(bArr, 0, i);
        }
        if (z) {
            skipBOM();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        this.skipped = true;
        return this.f3016in.read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        this.skipped = true;
        return this.f3016in.read(bArr, i, i2);
    }
}
