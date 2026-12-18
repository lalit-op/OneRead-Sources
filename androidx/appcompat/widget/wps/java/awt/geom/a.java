package androidx.appcompat.widget.wps.java.awt.geom;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f2568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f2569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f2570c;
    public final double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f2571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f2572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f2573g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AffineTransform f2574h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2575i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2576j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2577k;

    /* JADX WARN: Code duplicated, block: B:20:0x00ab A[PHI: r4
  0x00ab: PHI (r4v1 int) = (r4v0 int), (r4v2 int) binds: [B:16:0x00a5, B:18:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    public a(Arc2D arc2D, AffineTransform affineTransform) {
        double width = arc2D.getWidth() / 2.0d;
        this.f2570c = width;
        double height = arc2D.getHeight() / 2.0d;
        this.d = height;
        this.f2568a = arc2D.getX() + width;
        this.f2569b = arc2D.getY() + height;
        this.f2571e = -Math.toRadians(arc2D.getAngleStart());
        this.f2574h = affineTransform;
        double d = -arc2D.getAngleExtent();
        if (d >= 360.0d || d <= -360.0d) {
            this.f2576j = 4;
            this.f2572f = 1.5707963267948966d;
            this.f2573g = 0.5522847498307933d;
            if (d < 0.0d) {
                this.f2572f = -1.5707963267948966d;
                this.f2573g = -0.5522847498307933d;
            }
        } else {
            int iCeil = (int) Math.ceil(Math.abs(d) / 90.0d);
            this.f2576j = iCeil;
            double radians = Math.toRadians(d / ((double) iCeil));
            this.f2572f = radians;
            double d10 = radians / 2.0d;
            double dSin = (Math.sin(d10) * 1.3333333333333333d) / (Math.cos(d10) + 1.0d);
            this.f2573g = dSin;
            if (dSin == 0.0d) {
                this.f2576j = 0;
            }
        }
        int arcType = arc2D.getArcType();
        if (arcType != 0) {
            int i10 = 1;
            if (arcType != 1) {
                i10 = 2;
                if (arcType == 2) {
                    this.f2577k = i10;
                }
            } else {
                this.f2577k = i10;
            }
        } else {
            this.f2577k = 0;
        }
        if (width < 0.0d || height < 0.0d) {
            this.f2577k = -1;
            this.f2576j = -1;
        }
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int a(double[] dArr) {
        if (isDone()) {
            throw new NoSuchElementException("arc iterator out of bounds");
        }
        int i10 = this.f2575i;
        double d = this.d;
        double d10 = this.f2570c;
        double d11 = this.f2569b;
        double d12 = this.f2568a;
        double d13 = this.f2571e;
        if (i10 == 0) {
            dArr[0] = (Math.cos(d13) * d10) + d12;
            dArr[1] = (Math.sin(d13) * d) + d11;
            AffineTransform affineTransform = this.f2574h;
            if (affineTransform != null) {
                affineTransform.transform(dArr, 0, dArr, 0, 1);
            }
            return 0;
        }
        int i11 = this.f2576j;
        if (i10 > i11) {
            if (i10 == i11 + this.f2577k) {
                return 4;
            }
            dArr[0] = d12;
            dArr[1] = d11;
            AffineTransform affineTransform2 = this.f2574h;
            if (affineTransform2 != null) {
                affineTransform2.transform(dArr, 0, dArr, 0, 1);
            }
            return 1;
        }
        double d14 = this.f2572f;
        double d15 = (((double) (i10 - 1)) * d14) + d13;
        double dCos = Math.cos(d15);
        double dSin = Math.sin(d15);
        double d16 = this.f2573g;
        dArr[0] = ((dCos - (d16 * dSin)) * d10) + d12;
        dArr[1] = (((dCos * d16) + dSin) * d) + d11;
        double d17 = d15 + d14;
        double dCos2 = Math.cos(d17);
        double dSin2 = Math.sin(d17);
        dArr[2] = (((d16 * dSin2) + dCos2) * d10) + d12;
        dArr[3] = ((dSin2 - (d16 * dCos2)) * d) + d11;
        dArr[4] = (dCos2 * d10) + d12;
        dArr[5] = (dSin2 * d) + d11;
        AffineTransform affineTransform3 = this.f2574h;
        if (affineTransform3 != null) {
            affineTransform3.transform(dArr, 0, dArr, 0, 3);
        }
        return 3;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int b(float[] fArr) {
        if (isDone()) {
            throw new NoSuchElementException("arc iterator out of bounds");
        }
        int i10 = this.f2575i;
        AffineTransform affineTransform = this.f2574h;
        double d = this.d;
        double d10 = this.f2570c;
        double d11 = this.f2569b;
        double d12 = this.f2568a;
        double d13 = this.f2571e;
        if (i10 == 0) {
            fArr[0] = (float) ((Math.cos(d13) * d10) + d12);
            fArr[1] = (float) ((Math.sin(d13) * d) + d11);
            if (affineTransform != null) {
                affineTransform.transform(fArr, 0, fArr, 0, 1);
            }
            return 0;
        }
        int i11 = this.f2576j;
        if (i10 > i11) {
            if (i10 == i11 + this.f2577k) {
                return 4;
            }
            fArr[0] = (float) d12;
            fArr[1] = (float) d11;
            if (affineTransform == null) {
                return 1;
            }
            affineTransform.transform(fArr, 0, fArr, 0, 1);
            return 1;
        }
        double d14 = i10 - 1;
        double d15 = this.f2572f;
        double d16 = (d14 * d15) + d13;
        double dCos = Math.cos(d16);
        double dSin = Math.sin(d16);
        double d17 = this.f2573g;
        fArr[0] = (float) (((dCos - (d17 * dSin)) * d10) + d12);
        fArr[1] = (float) ((((dCos * d17) + dSin) * d) + d11);
        double d18 = d16 + d15;
        double dCos2 = Math.cos(d18);
        double dSin2 = Math.sin(d18);
        fArr[2] = (float) ((((d17 * dSin2) + dCos2) * d10) + d12);
        fArr[3] = (float) (((dSin2 - (d17 * dCos2)) * d) + d11);
        fArr[4] = (float) ((dCos2 * d10) + d12);
        fArr[5] = (float) ((dSin2 * d) + d11);
        if (affineTransform != null) {
            affineTransform.transform(fArr, 0, fArr, 0, 3);
        }
        return 3;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int c() {
        return 1;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final boolean isDone() {
        return this.f2575i > this.f2576j + this.f2577k;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final void next() {
        this.f2575i++;
    }
}
