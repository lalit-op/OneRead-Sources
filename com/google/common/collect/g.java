package com.google.common.collect;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public static void a(int i10, Object[] objArr) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (objArr[i11] == null) {
                throw new NullPointerException(alldocumentreader.office.viewer.filereader.utils.d.a(20, "at index ", i11));
            }
        }
    }

    public static Object b(int i10) {
        if (i10 < 2 || i10 > 1073741824 || Integer.highestOneBit(i10) != i10) {
            throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.a(52, "must be power of 2 between 2^1 and 2^30: ", i10));
        }
        if (i10 <= 256) {
            return new byte[i10];
        }
        return i10 <= 65536 ? new short[i10] : new int[i10];
    }

    public static int c(int i10) {
        return (i10 + 1) * (i10 < 32 ? 4 : 2);
    }

    public static int d(@CheckForNull Object obj, @CheckForNull Object obj2, int i10, Object obj3, int[] iArr, Object[] objArr, @CheckForNull Object[] objArr2) {
        int iB = l.b(obj);
        int i11 = iB & i10;
        int iE = e(i11, obj3);
        if (iE == 0) {
            return -1;
        }
        int i12 = ~i10;
        int i13 = iB & i12;
        int i14 = -1;
        while (true) {
            int i15 = iE - 1;
            int i16 = iArr[i15];
            if ((i16 & i12) == i13 && com.google.common.base.e.a(obj, objArr[i15]) && (objArr2 == null || com.google.common.base.e.a(obj2, objArr2[i15]))) {
                int i17 = i16 & i10;
                if (i14 == -1) {
                    f(i11, i17, obj3);
                } else {
                    iArr[i14] = (i17 & i10) | (iArr[i14] & i12);
                }
                return i15;
            }
            int i18 = i16 & i10;
            if (i18 == 0) {
                return -1;
            }
            i14 = i15;
            iE = i18;
        }
    }

    public static int e(int i10, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i10] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i10] & 65535 : ((int[]) obj)[i10];
    }

    public static void f(int i10, int i11, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i10] = (byte) i11;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i10] = (short) i11;
        } else {
            ((int[]) obj)[i10] = i11;
        }
    }

    public static int g(int i10) {
        int iMax = Math.max(i10 + 1, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax > ((int) (1.0d * ((double) iHighestOneBit)))) {
            int i11 = iHighestOneBit << 1;
            iHighestOneBit = i11 > 0 ? i11 : 1073741824;
        }
        return Math.max(4, iHighestOneBit);
    }
}
