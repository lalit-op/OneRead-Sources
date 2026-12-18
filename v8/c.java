package v8;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import ka.q;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f17023a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f17024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f17025b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f17026c;

        public a(int i10, int i11, int i12) {
            this.f17024a = i10;
            this.f17025b = i11;
            this.f17026c = i12;
        }
    }

    public static void a(int i10, q qVar) {
        qVar.y(7);
        byte[] bArr = qVar.f13436a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i10 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        bArr[5] = (byte) ((i10 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        bArr[6] = (byte) (i10 & FunctionEval.FunctionID.EXTERNAL_FUNC);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0091  */
    public static a b(i9.b bVar) {
        int i10;
        int i11;
        int iG = bVar.g(16);
        int iG2 = bVar.g(16);
        if (iG2 == 65535) {
            iG2 = bVar.g(24);
            i10 = 7;
        } else {
            i10 = 4;
        }
        int i12 = iG2 + i10;
        if (iG == 44097) {
            i12 += 2;
        }
        if (bVar.g(2) == 3) {
            do {
                bVar.g(2);
            } while (bVar.f());
        }
        int iG3 = bVar.g(10);
        if (bVar.f() && bVar.g(3) > 0) {
            bVar.m(2);
        }
        int i13 = bVar.f() ? 48000 : 44100;
        int iG4 = bVar.g(4);
        int[] iArr = f17023a;
        if (i13 == 44100 && iG4 == 13) {
            i11 = iArr[iG4];
        } else if (i13 != 48000 || iG4 >= 14) {
            i11 = 0;
        } else {
            int i14 = iArr[iG4];
            int i15 = iG3 % 5;
            if (i15 == 1) {
                if (iG4 != 3 || iG4 == 8) {
                    i14++;
                }
            } else if (i15 != 2) {
                if (i15 != 3) {
                    if (i15 == 4 && (iG4 == 3 || iG4 == 8 || iG4 == 11)) {
                        i14++;
                    }
                } else if (iG4 != 3) {
                    i14++;
                } else {
                    i14++;
                }
            } else if (iG4 == 8 || iG4 == 11) {
                i14++;
            }
            i11 = i14;
        }
        return new a(i13, i12, i11);
    }
}
