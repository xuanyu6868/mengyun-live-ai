package kotlin.collections;

import kotlin.Metadata;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UArraySorting.kt */
@Metadata(m3275d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001e\u0010\u000b\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001f\u0010\u0010\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b \u0010\u0015\u001a'\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b!\u0010\u001a¨\u0006\""}, m3276d2 = {"partition", "", "array", "Lkotlin/UByteArray;", "left", "right", "partition-4UcCI2c", "([BII)I", "quickSort", "", "quickSort-4UcCI2c", "([BII)V", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "quickSort-Aa5vz7o", "([SII)V", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "quickSort-oBK06Vg", "([III)V", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "quickSort--nroSd4", "([JII)V", "sortArray", "fromIndex", "toIndex", "sortArray-4UcCI2c", "sortArray-Aa5vz7o", "sortArray-oBK06Vg", "sortArray--nroSd4", "kotlin-stdlib"}, m3277k = 2, m3278mv = {2, 2, 0}, m3280xi = 48)
/* loaded from: classes2.dex */
public final class UArraySortingKt {
    /* renamed from: partition-4UcCI2c, reason: not valid java name */
    private static final int m4243partition4UcCI2c(byte[] bArr, int i, int i2) {
        int i3;
        byte bM3859getw2LRezQ = UByteArray.m3859getw2LRezQ(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                i3 = bM3859getw2LRezQ & 255;
                if (Intrinsics.compare(UByteArray.m3859getw2LRezQ(bArr, i) & 255, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UByteArray.m3859getw2LRezQ(bArr, i2) & 255, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte bM3859getw2LRezQ2 = UByteArray.m3859getw2LRezQ(bArr, i);
                UByteArray.m3864setVurrAj0(bArr, i, UByteArray.m3859getw2LRezQ(bArr, i2));
                UByteArray.m3864setVurrAj0(bArr, i2, bM3859getw2LRezQ2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* renamed from: quickSort-4UcCI2c, reason: not valid java name */
    private static final void m4247quickSort4UcCI2c(byte[] bArr, int i, int i2) {
        int iM4243partition4UcCI2c = m4243partition4UcCI2c(bArr, i, i2);
        int i3 = iM4243partition4UcCI2c - 1;
        if (i < i3) {
            m4247quickSort4UcCI2c(bArr, i, i3);
        }
        if (iM4243partition4UcCI2c < i2) {
            m4247quickSort4UcCI2c(bArr, iM4243partition4UcCI2c, i2);
        }
    }

    /* renamed from: partition-Aa5vz7o, reason: not valid java name */
    private static final int m4244partitionAa5vz7o(short[] sArr, int i, int i2) {
        int i3;
        short sM4122getMh2AYeg = UShortArray.m4122getMh2AYeg(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int iM4122getMh2AYeg = UShortArray.m4122getMh2AYeg(sArr, i) & UShort.MAX_VALUE;
                i3 = sM4122getMh2AYeg & UShort.MAX_VALUE;
                if (Intrinsics.compare(iM4122getMh2AYeg, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UShortArray.m4122getMh2AYeg(sArr, i2) & UShort.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short sM4122getMh2AYeg2 = UShortArray.m4122getMh2AYeg(sArr, i);
                UShortArray.m4127set01HTLdE(sArr, i, UShortArray.m4122getMh2AYeg(sArr, i2));
                UShortArray.m4127set01HTLdE(sArr, i2, sM4122getMh2AYeg2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* renamed from: quickSort-Aa5vz7o, reason: not valid java name */
    private static final void m4248quickSortAa5vz7o(short[] sArr, int i, int i2) {
        int iM4244partitionAa5vz7o = m4244partitionAa5vz7o(sArr, i, i2);
        int i3 = iM4244partitionAa5vz7o - 1;
        if (i < i3) {
            m4248quickSortAa5vz7o(sArr, i, i3);
        }
        if (iM4244partitionAa5vz7o < i2) {
            m4248quickSortAa5vz7o(sArr, iM4244partitionAa5vz7o, i2);
        }
    }

    /* renamed from: partition-oBK06Vg, reason: not valid java name */
    private static final int m4245partitionoBK06Vg(int[] iArr, int i, int i2) {
        int iM3938getpVg5ArA = UIntArray.m3938getpVg5ArA(iArr, (i + i2) / 2);
        while (i <= i2) {
            while (Integer.compare(UIntArray.m3938getpVg5ArA(iArr, i) ^ Integer.MIN_VALUE, iM3938getpVg5ArA ^ Integer.MIN_VALUE) < 0) {
                i++;
            }
            while (Integer.compare(UIntArray.m3938getpVg5ArA(iArr, i2) ^ Integer.MIN_VALUE, iM3938getpVg5ArA ^ Integer.MIN_VALUE) > 0) {
                i2--;
            }
            if (i <= i2) {
                int iM3938getpVg5ArA2 = UIntArray.m3938getpVg5ArA(iArr, i);
                UIntArray.m3943setVXSXFK8(iArr, i, UIntArray.m3938getpVg5ArA(iArr, i2));
                UIntArray.m3943setVXSXFK8(iArr, i2, iM3938getpVg5ArA2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* renamed from: quickSort-oBK06Vg, reason: not valid java name */
    private static final void m4249quickSortoBK06Vg(int[] iArr, int i, int i2) {
        int iM4245partitionoBK06Vg = m4245partitionoBK06Vg(iArr, i, i2);
        int i3 = iM4245partitionoBK06Vg - 1;
        if (i < i3) {
            m4249quickSortoBK06Vg(iArr, i, i3);
        }
        if (iM4245partitionoBK06Vg < i2) {
            m4249quickSortoBK06Vg(iArr, iM4245partitionoBK06Vg, i2);
        }
    }

    /* renamed from: partition--nroSd4, reason: not valid java name */
    private static final int m4242partitionnroSd4(long[] jArr, int i, int i2) {
        long jM4017getsVKNKU = ULongArray.m4017getsVKNKU(jArr, (i + i2) / 2);
        while (i <= i2) {
            while (Long.compare(ULongArray.m4017getsVKNKU(jArr, i) ^ Long.MIN_VALUE, jM4017getsVKNKU ^ Long.MIN_VALUE) < 0) {
                i++;
            }
            while (Long.compare(ULongArray.m4017getsVKNKU(jArr, i2) ^ Long.MIN_VALUE, jM4017getsVKNKU ^ Long.MIN_VALUE) > 0) {
                i2--;
            }
            if (i <= i2) {
                long jM4017getsVKNKU2 = ULongArray.m4017getsVKNKU(jArr, i);
                ULongArray.m4022setk8EXiF4(jArr, i, ULongArray.m4017getsVKNKU(jArr, i2));
                ULongArray.m4022setk8EXiF4(jArr, i2, jM4017getsVKNKU2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* renamed from: quickSort--nroSd4, reason: not valid java name */
    private static final void m4246quickSortnroSd4(long[] jArr, int i, int i2) {
        int iM4242partitionnroSd4 = m4242partitionnroSd4(jArr, i, i2);
        int i3 = iM4242partitionnroSd4 - 1;
        if (i < i3) {
            m4246quickSortnroSd4(jArr, i, i3);
        }
        if (iM4242partitionnroSd4 < i2) {
            m4246quickSortnroSd4(jArr, iM4242partitionnroSd4, i2);
        }
    }

    /* renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m4251sortArray4UcCI2c(byte[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m4247quickSort4UcCI2c(array, i, i2 - 1);
    }

    /* renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m4252sortArrayAa5vz7o(short[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m4248quickSortAa5vz7o(array, i, i2 - 1);
    }

    /* renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m4253sortArrayoBK06Vg(int[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m4249quickSortoBK06Vg(array, i, i2 - 1);
    }

    /* renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m4250sortArraynroSd4(long[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m4246quickSortnroSd4(array, i, i2 - 1);
    }
}
