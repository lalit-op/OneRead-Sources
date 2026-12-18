package androidx.appcompat.widget.wps.java.awt.geom;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class u implements q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final double[][] f2672i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f2673j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f2674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f2675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f2676c;
    public final double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f2677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f2678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AffineTransform f2679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2680h;

    static {
        double dCos = 1.0d - Math.cos(0.7853981633974483d);
        double dTan = Math.tan(0.7853981633974483d);
        double dSqrt = (1.0d - (((dCos * 1.3333333333333333d) * dTan) / ((Math.sqrt((dTan * dTan) + 1.0d) - 1.0d) + dCos))) / 2.0d;
        double d = -dSqrt;
        f2672i = new double[][]{new double[]{0.0d, 0.0d, 0.0d, 0.5d}, new double[]{0.0d, 0.0d, 1.0d, -0.5d}, new double[]{0.0d, 0.0d, 1.0d, d, 0.0d, dSqrt, 1.0d, 0.0d, 0.0d, 0.5d, 1.0d, 0.0d}, new double[]{1.0d, -0.5d, 1.0d, 0.0d}, new double[]{1.0d, d, 1.0d, 0.0d, 1.0d, 0.0d, 1.0d, d, 1.0d, 0.0d, 1.0d, -0.5d}, new double[]{1.0d, 0.0d, 0.0d, 0.5d}, new double[]{1.0d, 0.0d, 0.0d, dSqrt, 1.0d, d, 0.0d, 0.0d, 1.0d, -0.5d, 0.0d, 0.0d}, new double[]{0.0d, 0.5d, 0.0d, 0.0d}, new double[]{0.0d, dSqrt, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, dSqrt, 0.0d, 0.0d, 0.0d, 0.5d}, new double[0]};
        f2673j = new int[]{0, 1, 3, 1, 3, 1, 3, 1, 3, 4};
    }

    public u(RoundRectangle2D roundRectangle2D, AffineTransform affineTransform) {
        this.f2674a = roundRectangle2D.getX();
        this.f2675b = roundRectangle2D.getY();
        double width = roundRectangle2D.getWidth();
        this.f2676c = width;
        double height = roundRectangle2D.getHeight();
        this.d = height;
        double dMin = Math.min(width, Math.abs(roundRectangle2D.getArcWidth()));
        this.f2677e = dMin;
        double dMin2 = Math.min(height, Math.abs(roundRectangle2D.getArcHeight()));
        this.f2678f = dMin2;
        this.f2679g = affineTransform;
        if (dMin < 0.0d || dMin2 < 0.0d) {
            this.f2680h = f2672i.length;
        }
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int a(double[] dArr) {
        if (isDone()) {
            throw new NoSuchElementException("roundrect iterator out of bounds");
        }
        double[] dArr2 = f2672i[this.f2680h];
        int i10 = 0;
        for (int i11 = 0; i11 < dArr2.length; i11 += 4) {
            int i12 = i10 + 1;
            dArr[i10] = (dArr2[i11 + 1] * this.f2677e) + (dArr2[i11 + 0] * this.f2676c) + this.f2674a;
            i10 = i12 + 1;
            dArr[i12] = (dArr2[i11 + 3] * this.f2678f) + (dArr2[i11 + 2] * this.d) + this.f2675b;
        }
        AffineTransform affineTransform = this.f2679g;
        if (affineTransform != null) {
            affineTransform.transform(dArr, 0, dArr, 0, i10 / 2);
        }
        return f2673j[this.f2680h];
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int b(float[] fArr) {
        if (isDone()) {
            throw new NoSuchElementException("roundrect iterator out of bounds");
        }
        double[] dArr = f2672i[this.f2680h];
        int i10 = 0;
        for (int i11 = 0; i11 < dArr.length; i11 += 4) {
            int i12 = i10 + 1;
            fArr[i10] = (float) ((dArr[i11 + 1] * this.f2677e) + (dArr[i11 + 0] * this.f2676c) + this.f2674a);
            i10 = i12 + 1;
            fArr[i12] = (float) ((dArr[i11 + 3] * this.f2678f) + (dArr[i11 + 2] * this.d) + this.f2675b);
        }
        AffineTransform affineTransform = this.f2679g;
        if (affineTransform != null) {
            affineTransform.transform(fArr, 0, fArr, 0, i10 / 2);
        }
        return f2673j[this.f2680h];
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int c() {
        return 1;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final boolean isDone() {
        return this.f2680h >= f2672i.length;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final void next() {
        this.f2680h++;
    }
}
