package df;

import alldocumentreader.office.viewer.filereader.utils.d;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f10411a;

    static {
        int[] iArr = new int[103];
        f10411a = iArr;
        Arrays.fill(iArr, -1);
        iArr[48] = 0;
        iArr[49] = 1;
        iArr[50] = 2;
        iArr[51] = 3;
        iArr[52] = 4;
        iArr[53] = 5;
        iArr[54] = 6;
        iArr[55] = 7;
        iArr[56] = 8;
        iArr[57] = 9;
        iArr[65] = 10;
        iArr[66] = 11;
        iArr[67] = 12;
        iArr[68] = 13;
        iArr[69] = 14;
        iArr[70] = 15;
        iArr[97] = 10;
        iArr[98] = 11;
        iArr[99] = 12;
        iArr[100] = 13;
        iArr[101] = 14;
        iArr[102] = 15;
    }

    public static int a(int i10) {
        int i11;
        try {
            i11 = f10411a[i10];
        } catch (IndexOutOfBoundsException unused) {
            i11 = -1;
        }
        if (i11 != -1) {
            return i11;
        }
        throw new IllegalArgumentException(d.b("Invalid hex digit ", i10));
    }
}
