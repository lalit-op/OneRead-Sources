package p1;

import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15146f;

    public f(int i10, int[] iArr, float[] fArr) {
        super(fArr, iArr);
        this.f15146f = i10;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0060 A[LOOP:0: B:18:0x005c->B:20:0x0060, LOOP_END] */
    @Override // p1.a
    public final Shader a(androidx.appcompat.widget.wps.system.g gVar, int i10, Rect rect) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int length;
        int i11;
        int iCeil = (int) Math.ceil(Math.sqrt(Math.pow(100.0d, 2.0d) * 2.0d));
        int i12 = this.f15146f;
        if (i12 == 1) {
            iArr = new int[]{100, 0, iCeil};
        } else {
            if (i12 != 2) {
                if (i12 != 3) {
                    iArr2 = new int[3];
                    if (i12 != 4) {
                        iArr2[0] = 0;
                        iArr2[1] = 0;
                        iArr2[2] = iCeil;
                    } else {
                        iArr2[0] = 50;
                        iArr2[1] = 50;
                        iArr2[2] = iCeil / 2;
                    }
                } else {
                    iArr = new int[]{100, 100, iCeil};
                }
                if (i12 == 4 && this.f15142e == 0) {
                    iArr3 = this.f15141c;
                    length = iArr3.length;
                    for (i11 = 0; i11 < length / 2; i11++) {
                        int i13 = iArr3[i11];
                        int i14 = (length - 1) - i11;
                        iArr3[i11] = iArr3[i14];
                        iArr3[i14] = i13;
                    }
                }
                RadialGradient radialGradient = new RadialGradient(iArr2[0], iArr2[1], iArr2[2], this.f15141c, this.d, Shader.TileMode.REPEAT);
                this.f15135b = radialGradient;
                return radialGradient;
            }
            iArr = new int[]{0, 100, iCeil};
        }
        iArr2 = iArr;
        if (i12 == 4) {
            iArr3 = this.f15141c;
            length = iArr3.length;
            while (i11 < length / 2) {
                int i15 = iArr3[i11];
                int i16 = (length - 1) - i11;
                iArr3[i11] = iArr3[i16];
                iArr3[i16] = i15;
            }
        }
        RadialGradient radialGradient2 = new RadialGradient(iArr2[0], iArr2[1], iArr2[2], this.f15141c, this.d, Shader.TileMode.REPEAT);
        this.f15135b = radialGradient2;
        return radialGradient2;
    }
}
