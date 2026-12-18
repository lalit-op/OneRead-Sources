package bi;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f4804b = new int[256];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f4805a = new int[3];

    static {
        for (int i10 = 0; i10 < 256; i10++) {
            int i11 = i10;
            for (int i12 = 0; i12 < 8; i12++) {
                int i13 = i11 & 1;
                i11 >>>= 1;
                if (i13 == 1) {
                    i11 ^= -306674912;
                }
            }
            f4804b[i10] = i11;
        }
    }

    public final byte a() {
        int i10 = this.f4805a[2] | 2;
        return (byte) ((i10 * (i10 ^ 1)) >>> 8);
    }

    public final void b(char[] cArr) {
        int[] iArr = this.f4805a;
        iArr[0] = 305419896;
        iArr[1] = 591751049;
        iArr[2] = 878082192;
        for (byte b10 : rb.a.o(cArr)) {
            c((byte) (b10 & 255));
        }
    }

    public final void c(byte b10) {
        int[] iArr = this.f4805a;
        int i10 = iArr[0];
        int[] iArr2 = f4804b;
        int i11 = iArr2[(b10 ^ i10) & FunctionEval.FunctionID.EXTERNAL_FUNC] ^ (i10 >>> 8);
        iArr[0] = i11;
        int i12 = iArr[1] + (i11 & FunctionEval.FunctionID.EXTERNAL_FUNC);
        iArr[1] = i12;
        int i13 = (i12 * 134775813) + 1;
        iArr[1] = i13;
        int i14 = iArr[2];
        iArr[2] = iArr2[(i14 ^ ((byte) (i13 >> 24))) & FunctionEval.FunctionID.EXTERNAL_FUNC] ^ (i14 >>> 8);
    }
}
