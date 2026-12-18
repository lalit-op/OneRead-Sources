package f3;

import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class m implements androidx.appcompat.widget.wps.java.awt.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10903c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f10904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f10905f;

    public m() {
        this(1.0f, 10.0f, 2, 0, null);
    }

    public m(float f10, float f11, int i10, int i11, float[] fArr) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("negative width");
        }
        boolean z10 = true;
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException("illegal end cap value");
        }
        if (i11 == 0) {
            if (f11 < 1.0f) {
                throw new IllegalArgumentException("miter limit < 1");
            }
        } else if (i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("illegal line join value");
        }
        if (fArr != null) {
            for (double d : fArr) {
                if (d > 0.0d) {
                    z10 = false;
                } else if (d < 0.0d) {
                    throw new IllegalArgumentException("negative dash length");
                }
            }
            if (z10) {
                throw new IllegalArgumentException("dash lengths all zero");
            }
        }
        this.f10901a = f10;
        this.f10903c = i10;
        this.f10902b = i11;
        this.d = f11;
        if (fArr != null) {
            this.f10904e = (float[]) fArr.clone();
        }
        this.f10905f = 0.0f;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.c
    public final void a(GeneralPath generalPath) {
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f10901a != mVar.f10901a || this.f10902b != mVar.f10902b || this.f10903c != mVar.f10903c || this.d != mVar.d) {
            return false;
        }
        float[] fArr = mVar.f10904e;
        float[] fArr2 = this.f10904e;
        if (fArr2 != null) {
            return this.f10905f == mVar.f10905f && Arrays.equals(fArr2, fArr);
        }
        return fArr == null;
    }

    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.d) + (((((Float.floatToIntBits(this.f10901a) * 31) + this.f10902b) * 31) + this.f10903c) * 31);
        float[] fArr = this.f10904e;
        if (fArr == null) {
            return iFloatToIntBits;
        }
        int iFloatToIntBits2 = Float.floatToIntBits(this.f10905f) + (iFloatToIntBits * 31);
        for (float f10 : fArr) {
            iFloatToIntBits2 = (iFloatToIntBits2 * 31) + Float.floatToIntBits(f10);
        }
        return iFloatToIntBits2;
    }
}
