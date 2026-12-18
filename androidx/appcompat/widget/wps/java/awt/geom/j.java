package androidx.appcompat.widget.wps.java.awt.geom;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class j implements q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final double[][] f2605g = {new double[]{1.0d, 0.7761423749153966d, 0.7761423749153966d, 1.0d, 0.5d, 1.0d}, new double[]{0.22385762508460333d, 1.0d, 0.0d, 0.7761423749153966d, 0.0d, 0.5d}, new double[]{0.0d, 0.22385762508460333d, 0.22385762508460333d, 0.0d, 0.5d, 0.0d}, new double[]{0.7761423749153966d, 0.0d, 1.0d, 0.22385762508460333d, 1.0d, 0.5d}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f2606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f2607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f2608c;
    public final double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AffineTransform f2609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2610f;

    public j(Ellipse2D ellipse2D, AffineTransform affineTransform) {
        this.f2606a = ellipse2D.getX();
        this.f2607b = ellipse2D.getY();
        double width = ellipse2D.getWidth();
        this.f2608c = width;
        double height = ellipse2D.getHeight();
        this.d = height;
        this.f2609e = affineTransform;
        if (width < 0.0d || height < 0.0d) {
            this.f2610f = 6;
        }
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int a(double[] dArr) {
        if (isDone()) {
            throw new NoSuchElementException("ellipse iterator out of bounds");
        }
        int i10 = this.f2610f;
        if (i10 == 5) {
            return 4;
        }
        double d = this.d;
        double d10 = this.f2607b;
        double d11 = this.f2608c;
        double d12 = this.f2606a;
        double[][] dArr2 = f2605g;
        if (i10 == 0) {
            double[] dArr3 = dArr2[3];
            dArr[0] = (dArr3[4] * d11) + d12;
            dArr[1] = (dArr3[5] * d) + d10;
            AffineTransform affineTransform = this.f2609e;
            if (affineTransform != null) {
                affineTransform.transform(dArr, 0, dArr, 0, 1);
            }
            return 0;
        }
        double[] dArr4 = dArr2[i10 - 1];
        dArr[0] = (dArr4[0] * d11) + d12;
        dArr[1] = (dArr4[1] * d) + d10;
        dArr[2] = (dArr4[2] * d11) + d12;
        dArr[3] = (dArr4[3] * d) + d10;
        dArr[4] = (dArr4[4] * d11) + d12;
        dArr[5] = (dArr4[5] * d) + d10;
        AffineTransform affineTransform2 = this.f2609e;
        if (affineTransform2 != null) {
            affineTransform2.transform(dArr, 0, dArr, 0, 3);
        }
        return 3;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int b(float[] fArr) {
        if (isDone()) {
            throw new NoSuchElementException("ellipse iterator out of bounds");
        }
        int i10 = this.f2610f;
        if (i10 == 5) {
            return 4;
        }
        double[][] dArr = f2605g;
        AffineTransform affineTransform = this.f2609e;
        double d = this.d;
        double d10 = this.f2607b;
        double d11 = this.f2608c;
        double d12 = this.f2606a;
        if (i10 == 0) {
            double[] dArr2 = dArr[3];
            fArr[0] = (float) ((dArr2[4] * d11) + d12);
            fArr[1] = (float) ((dArr2[5] * d) + d10);
            if (affineTransform != null) {
                affineTransform.transform(fArr, 0, fArr, 0, 1);
            }
            return 0;
        }
        double[] dArr3 = dArr[i10 - 1];
        fArr[0] = (float) ((dArr3[0] * d11) + d12);
        fArr[1] = (float) ((dArr3[1] * d) + d10);
        fArr[2] = (float) ((dArr3[2] * d11) + d12);
        fArr[3] = (float) ((dArr3[3] * d) + d10);
        fArr[4] = (float) ((dArr3[4] * d11) + d12);
        fArr[5] = (float) ((dArr3[5] * d) + d10);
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
        return this.f2610f > 5;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final void next() {
        this.f2610f++;
    }
}
