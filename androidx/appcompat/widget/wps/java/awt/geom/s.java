package androidx.appcompat.widget.wps.java.awt.geom;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class s implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f2667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f2668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f2669c;
    public final double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AffineTransform f2670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2671f;

    public s(Rectangle2D rectangle2D, AffineTransform affineTransform) {
        this.f2667a = rectangle2D.getX();
        this.f2668b = rectangle2D.getY();
        double width = rectangle2D.getWidth();
        this.f2669c = width;
        double height = rectangle2D.getHeight();
        this.d = height;
        this.f2670e = affineTransform;
        if (width < 0.0d || height < 0.0d) {
            this.f2671f = 6;
        }
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int a(double[] dArr) {
        if (isDone()) {
            throw new NoSuchElementException("rect iterator out of bounds");
        }
        int i10 = this.f2671f;
        if (i10 == 5) {
            return 4;
        }
        double d = this.f2667a;
        dArr[0] = d;
        double d10 = this.f2668b;
        dArr[1] = d10;
        if (i10 == 1 || i10 == 2) {
            dArr[0] = d + this.f2669c;
        }
        if (i10 == 2 || i10 == 3) {
            dArr[1] = d10 + this.d;
        }
        AffineTransform affineTransform = this.f2670e;
        if (affineTransform != null) {
            affineTransform.transform(dArr, 0, dArr, 0, 1);
        }
        return this.f2671f == 0 ? 0 : 1;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int b(float[] fArr) {
        if (isDone()) {
            throw new NoSuchElementException("rect iterator out of bounds");
        }
        int i10 = this.f2671f;
        if (i10 == 5) {
            return 4;
        }
        float f10 = (float) this.f2667a;
        fArr[0] = f10;
        float f11 = (float) this.f2668b;
        fArr[1] = f11;
        if (i10 == 1 || i10 == 2) {
            fArr[0] = f10 + ((float) this.f2669c);
        }
        if (i10 == 2 || i10 == 3) {
            fArr[1] = f11 + ((float) this.d);
        }
        AffineTransform affineTransform = this.f2670e;
        if (affineTransform != null) {
            affineTransform.transform(fArr, 0, fArr, 0, 1);
        }
        return this.f2671f == 0 ? 0 : 1;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int c() {
        return 1;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final boolean isDone() {
        return this.f2671f > 5;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final void next() {
        this.f2671f++;
    }
}
