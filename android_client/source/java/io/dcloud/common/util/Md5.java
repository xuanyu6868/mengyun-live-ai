package io.dcloud.common.util;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.ByteCompanionObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class Md5 {
    public static final int BUFFERSIZE = 51200;
    static final byte[] PADDING = {ByteCompanionObject.MIN_VALUE, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    static final int S11 = 7;
    static final int S12 = 12;
    static final int S13 = 17;
    static final int S14 = 22;
    static final int S21 = 5;
    static final int S22 = 9;
    static final int S23 = 14;
    static final int S24 = 20;
    static final int S31 = 4;
    static final int S32 = 11;
    static final int S33 = 16;
    static final int S34 = 23;
    static final int S41 = 6;
    static final int S42 = 10;
    static final int S43 = 15;
    static final int S44 = 21;
    public String digestHexStr;
    private long[] state = new long[4];
    private long[] count = new long[2];
    private byte[] buffer = new byte[64];
    private byte[] digest = new byte[16];

    public Md5() {
        md5Init();
    }

    private void Decode(long[] jArr, byte[] bArr, int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3 += 4) {
            jArr[i2] = b2iu(bArr[i3]) | (b2iu(bArr[i3 + 1]) << 8) | (b2iu(bArr[i3 + 2]) << 16) | (b2iu(bArr[i3 + 3]) << 24);
            i2++;
        }
    }

    private void Encode(byte[] bArr, long[] jArr, int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3 += 4) {
            long j = jArr[i2];
            bArr[i3] = (byte) (j & 255);
            bArr[i3 + 1] = (byte) ((j >>> 8) & 255);
            bArr[i3 + 2] = (byte) ((j >>> 16) & 255);
            bArr[i3 + 3] = (byte) ((j >>> 24) & 255);
            i2++;
        }
    }

    /* renamed from: F */
    private long m1234F(long j, long j2, long j3) {
        return ((~j) & j3) | (j2 & j);
    }

    /* renamed from: FF */
    private long m1235FF(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        int iM1234F = (int) (j + m1234F(j2, j3, j4) + j5 + j7);
        return ((iM1234F << ((int) j6)) | (iM1234F >>> ((int) (32 - j6)))) + j2;
    }

    /* renamed from: G */
    private long m1236G(long j, long j2, long j3) {
        return (j & j3) | (j2 & (~j3));
    }

    /* renamed from: GG */
    private long m1237GG(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        int iM1236G = (int) (j + m1236G(j2, j3, j4) + j5 + j7);
        return ((iM1236G << ((int) j6)) | (iM1236G >>> ((int) (32 - j6)))) + j2;
    }

    /* renamed from: H */
    private long m1238H(long j, long j2, long j3) {
        return (j ^ j2) ^ j3;
    }

    /* renamed from: HH */
    private long m1239HH(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        int iM1238H = (int) (j + m1238H(j2, j3, j4) + j5 + j7);
        return ((iM1238H << ((int) j6)) | (iM1238H >>> ((int) (32 - j6)))) + j2;
    }

    /* renamed from: I */
    private long m1240I(long j, long j2, long j3) {
        return (j | (~j3)) ^ j2;
    }

    /* renamed from: II */
    private long m1241II(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        int iM1240I = (int) (j + m1240I(j2, j3, j4) + j5 + j7);
        return ((iM1240I << ((int) j6)) | (iM1240I >>> ((int) (32 - j6)))) + j2;
    }

    public static long b2iu(byte b) {
        return b < 0 ? b & 255 : b;
    }

    public static String byteHEX(byte b) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        return new String(new char[]{cArr[(b >>> 4) & 15], cArr[b & 15]});
    }

    private void md5Final() {
        byte[] bArr = new byte[8];
        Encode(bArr, this.count, 8);
        int i = ((int) (this.count[0] >>> 3)) & 63;
        md5Update(PADDING, i < 56 ? 56 - i : 120 - i);
        md5Update(bArr, 8);
        Encode(this.digest, this.state, 16);
    }

    private void md5Init() {
        long[] jArr = this.count;
        jArr[0] = 0;
        jArr[1] = 0;
        long[] jArr2 = this.state;
        jArr2[0] = 1732584193;
        jArr2[1] = 4023233417L;
        jArr2[2] = 2562383102L;
        jArr2[3] = 271733878;
    }

    private void md5Memcpy(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[i + i4] = bArr2[i2 + i4];
        }
    }

    private void md5Transform(byte[] bArr) {
        long[] jArr = this.state;
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long[] jArr2 = new long[16];
        Decode(jArr2, bArr, 64);
        long jM1235FF = m1235FF(j, j2, j3, j4, jArr2[0], 7L, 3614090360L);
        long jM1235FF2 = m1235FF(j4, jM1235FF, j2, j3, jArr2[1], 12L, 3905402710L);
        long jM1235FF3 = m1235FF(j3, jM1235FF2, jM1235FF, j2, jArr2[2], 17L, 606105819L);
        long jM1235FF4 = m1235FF(j2, jM1235FF3, jM1235FF2, jM1235FF, jArr2[3], 22L, 3250441966L);
        long jM1235FF5 = m1235FF(jM1235FF, jM1235FF4, jM1235FF3, jM1235FF2, jArr2[4], 7L, 4118548399L);
        long jM1235FF6 = m1235FF(jM1235FF2, jM1235FF5, jM1235FF4, jM1235FF3, jArr2[5], 12L, 1200080426L);
        long jM1235FF7 = m1235FF(jM1235FF3, jM1235FF6, jM1235FF5, jM1235FF4, jArr2[6], 17L, 2821735955L);
        long jM1235FF8 = m1235FF(jM1235FF4, jM1235FF7, jM1235FF6, jM1235FF5, jArr2[7], 22L, 4249261313L);
        long jM1235FF9 = m1235FF(jM1235FF5, jM1235FF8, jM1235FF7, jM1235FF6, jArr2[8], 7L, 1770035416L);
        long jM1235FF10 = m1235FF(jM1235FF6, jM1235FF9, jM1235FF8, jM1235FF7, jArr2[9], 12L, 2336552879L);
        long jM1235FF11 = m1235FF(jM1235FF7, jM1235FF10, jM1235FF9, jM1235FF8, jArr2[10], 17L, 4294925233L);
        long jM1235FF12 = m1235FF(jM1235FF8, jM1235FF11, jM1235FF10, jM1235FF9, jArr2[11], 22L, 2304563134L);
        long jM1235FF13 = m1235FF(jM1235FF9, jM1235FF12, jM1235FF11, jM1235FF10, jArr2[12], 7L, 1804603682L);
        long jM1235FF14 = m1235FF(jM1235FF10, jM1235FF13, jM1235FF12, jM1235FF11, jArr2[13], 12L, 4254626195L);
        long jM1235FF15 = m1235FF(jM1235FF11, jM1235FF14, jM1235FF13, jM1235FF12, jArr2[14], 17L, 2792965006L);
        long jM1235FF16 = m1235FF(jM1235FF12, jM1235FF15, jM1235FF14, jM1235FF13, jArr2[15], 22L, 1236535329L);
        long jM1237GG = m1237GG(jM1235FF13, jM1235FF16, jM1235FF15, jM1235FF14, jArr2[1], 5L, 4129170786L);
        long jM1237GG2 = m1237GG(jM1235FF14, jM1237GG, jM1235FF16, jM1235FF15, jArr2[6], 9L, 3225465664L);
        long jM1237GG3 = m1237GG(jM1235FF15, jM1237GG2, jM1237GG, jM1235FF16, jArr2[11], 14L, 643717713L);
        long jM1237GG4 = m1237GG(jM1235FF16, jM1237GG3, jM1237GG2, jM1237GG, jArr2[0], 20L, 3921069994L);
        long jM1237GG5 = m1237GG(jM1237GG, jM1237GG4, jM1237GG3, jM1237GG2, jArr2[5], 5L, 3593408605L);
        long jM1237GG6 = m1237GG(jM1237GG2, jM1237GG5, jM1237GG4, jM1237GG3, jArr2[10], 9L, 38016083L);
        long jM1237GG7 = m1237GG(jM1237GG3, jM1237GG6, jM1237GG5, jM1237GG4, jArr2[15], 14L, 3634488961L);
        long jM1237GG8 = m1237GG(jM1237GG4, jM1237GG7, jM1237GG6, jM1237GG5, jArr2[4], 20L, 3889429448L);
        long jM1237GG9 = m1237GG(jM1237GG5, jM1237GG8, jM1237GG7, jM1237GG6, jArr2[9], 5L, 568446438L);
        long jM1237GG10 = m1237GG(jM1237GG6, jM1237GG9, jM1237GG8, jM1237GG7, jArr2[14], 9L, 3275163606L);
        long jM1237GG11 = m1237GG(jM1237GG7, jM1237GG10, jM1237GG9, jM1237GG8, jArr2[3], 14L, 4107603335L);
        long jM1237GG12 = m1237GG(jM1237GG8, jM1237GG11, jM1237GG10, jM1237GG9, jArr2[8], 20L, 1163531501L);
        long jM1237GG13 = m1237GG(jM1237GG9, jM1237GG12, jM1237GG11, jM1237GG10, jArr2[13], 5L, 2850285829L);
        long jM1237GG14 = m1237GG(jM1237GG10, jM1237GG13, jM1237GG12, jM1237GG11, jArr2[2], 9L, 4243563512L);
        long jM1237GG15 = m1237GG(jM1237GG11, jM1237GG14, jM1237GG13, jM1237GG12, jArr2[7], 14L, 1735328473L);
        long jM1237GG16 = m1237GG(jM1237GG12, jM1237GG15, jM1237GG14, jM1237GG13, jArr2[12], 20L, 2368359562L);
        long jM1239HH = m1239HH(jM1237GG13, jM1237GG16, jM1237GG15, jM1237GG14, jArr2[5], 4L, 4294588738L);
        long jM1239HH2 = m1239HH(jM1237GG14, jM1239HH, jM1237GG16, jM1237GG15, jArr2[8], 11L, 2272392833L);
        long jM1239HH3 = m1239HH(jM1237GG15, jM1239HH2, jM1239HH, jM1237GG16, jArr2[11], 16L, 1839030562L);
        long jM1239HH4 = m1239HH(jM1237GG16, jM1239HH3, jM1239HH2, jM1239HH, jArr2[14], 23L, 4259657740L);
        long jM1239HH5 = m1239HH(jM1239HH, jM1239HH4, jM1239HH3, jM1239HH2, jArr2[1], 4L, 2763975236L);
        long jM1239HH6 = m1239HH(jM1239HH2, jM1239HH5, jM1239HH4, jM1239HH3, jArr2[4], 11L, 1272893353L);
        long jM1239HH7 = m1239HH(jM1239HH3, jM1239HH6, jM1239HH5, jM1239HH4, jArr2[7], 16L, 4139469664L);
        long jM1239HH8 = m1239HH(jM1239HH4, jM1239HH7, jM1239HH6, jM1239HH5, jArr2[10], 23L, 3200236656L);
        long jM1239HH9 = m1239HH(jM1239HH5, jM1239HH8, jM1239HH7, jM1239HH6, jArr2[13], 4L, 681279174L);
        long jM1239HH10 = m1239HH(jM1239HH6, jM1239HH9, jM1239HH8, jM1239HH7, jArr2[0], 11L, 3936430074L);
        long jM1239HH11 = m1239HH(jM1239HH7, jM1239HH10, jM1239HH9, jM1239HH8, jArr2[3], 16L, 3572445317L);
        long jM1239HH12 = m1239HH(jM1239HH8, jM1239HH11, jM1239HH10, jM1239HH9, jArr2[6], 23L, 76029189L);
        long jM1239HH13 = m1239HH(jM1239HH9, jM1239HH12, jM1239HH11, jM1239HH10, jArr2[9], 4L, 3654602809L);
        long jM1239HH14 = m1239HH(jM1239HH10, jM1239HH13, jM1239HH12, jM1239HH11, jArr2[12], 11L, 3873151461L);
        long jM1239HH15 = m1239HH(jM1239HH11, jM1239HH14, jM1239HH13, jM1239HH12, jArr2[15], 16L, 530742520L);
        long jM1239HH16 = m1239HH(jM1239HH12, jM1239HH15, jM1239HH14, jM1239HH13, jArr2[2], 23L, 3299628645L);
        long jM1241II = m1241II(jM1239HH13, jM1239HH16, jM1239HH15, jM1239HH14, jArr2[0], 6L, 4096336452L);
        long jM1241II2 = m1241II(jM1239HH14, jM1241II, jM1239HH16, jM1239HH15, jArr2[7], 10L, 1126891415L);
        long jM1241II3 = m1241II(jM1239HH15, jM1241II2, jM1241II, jM1239HH16, jArr2[14], 15L, 2878612391L);
        long jM1241II4 = m1241II(jM1239HH16, jM1241II3, jM1241II2, jM1241II, jArr2[5], 21L, 4237533241L);
        long jM1241II5 = m1241II(jM1241II, jM1241II4, jM1241II3, jM1241II2, jArr2[12], 6L, 1700485571L);
        long jM1241II6 = m1241II(jM1241II2, jM1241II5, jM1241II4, jM1241II3, jArr2[3], 10L, 2399980690L);
        long jM1241II7 = m1241II(jM1241II3, jM1241II6, jM1241II5, jM1241II4, jArr2[10], 15L, 4293915773L);
        long jM1241II8 = m1241II(jM1241II4, jM1241II7, jM1241II6, jM1241II5, jArr2[1], 21L, 2240044497L);
        long jM1241II9 = m1241II(jM1241II5, jM1241II8, jM1241II7, jM1241II6, jArr2[8], 6L, 1873313359L);
        long jM1241II10 = m1241II(jM1241II6, jM1241II9, jM1241II8, jM1241II7, jArr2[15], 10L, 4264355552L);
        long jM1241II11 = m1241II(jM1241II7, jM1241II10, jM1241II9, jM1241II8, jArr2[6], 15L, 2734768916L);
        long jM1241II12 = m1241II(jM1241II8, jM1241II11, jM1241II10, jM1241II9, jArr2[13], 21L, 1309151649L);
        long jM1241II13 = m1241II(jM1241II9, jM1241II12, jM1241II11, jM1241II10, jArr2[4], 6L, 4149444226L);
        long jM1241II14 = m1241II(jM1241II10, jM1241II13, jM1241II12, jM1241II11, jArr2[11], 10L, 3174756917L);
        long jM1241II15 = m1241II(jM1241II11, jM1241II14, jM1241II13, jM1241II12, jArr2[2], 15L, 718787259L);
        long jM1241II16 = m1241II(jM1241II12, jM1241II15, jM1241II14, jM1241II13, jArr2[9], 21L, 3951481745L);
        long[] jArr3 = this.state;
        jArr3[0] = jArr3[0] + jM1241II13;
        jArr3[1] = jArr3[1] + jM1241II16;
        jArr3[2] = jArr3[2] + jM1241II15;
        jArr3[3] = jArr3[3] + jM1241II14;
    }

    private void md5Update(byte[] bArr, int i) {
        int i2;
        int i3;
        byte[] bArr2 = new byte[64];
        long[] jArr = this.count;
        long j = jArr[0];
        int i4 = ((int) (j >>> 3)) & 63;
        long j2 = i << 3;
        long j3 = j + j2;
        jArr[0] = j3;
        if (j3 < j2) {
            jArr[1] = jArr[1] + 1;
        }
        jArr[1] = jArr[1] + (i >>> 29);
        int i5 = 64 - i4;
        if (i >= i5) {
            md5Memcpy(this.buffer, bArr, i4, 0, i5);
            md5Transform(this.buffer);
            i3 = i5;
            while (i3 + 63 < i) {
                md5Memcpy(bArr2, bArr, 0, i3, 64);
                md5Transform(bArr2);
                i3 += 64;
            }
            i2 = 0;
        } else {
            i2 = i4;
            i3 = 0;
        }
        md5Memcpy(this.buffer, bArr, i2, i3, i - i3);
    }

    public byte[] getMD5ofBytes(String str) {
        md5Init();
        byte[] bytes = str.getBytes();
        md5Update(bytes, bytes.length);
        md5Final();
        return this.digest;
    }

    public String getMD5ofStr(String str) {
        md5Init();
        md5Update(str.getBytes(), str.length());
        md5Final();
        this.digestHexStr = "";
        for (int i = 0; i < 16; i++) {
            this.digestHexStr += byteHEX(this.digest[i]);
        }
        return this.digestHexStr;
    }

    public byte[] getMD5ofStream(InputStream inputStream) throws IOException {
        md5Init();
        byte[] bArr = new byte[BUFFERSIZE];
        while (true) {
            try {
                int i = inputStream.read(bArr, 0, BUFFERSIZE);
                if (i == -1) {
                    md5Final();
                    return this.digest;
                }
                md5Update(bArr, i);
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }
    }
}
