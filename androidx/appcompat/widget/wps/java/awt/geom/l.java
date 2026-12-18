package androidx.appcompat.widget.wps.java.awt.geom;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class l implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Line2D f2623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AffineTransform f2624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2625c;

    public l(Line2D line2D, AffineTransform affineTransform) {
        this.f2623a = line2D;
        this.f2624b = affineTransform;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int a(double[] dArr) {
        if (isDone()) {
            throw new NoSuchElementException("line iterator out of bounds");
        }
        int i10 = this.f2625c;
        int i11 = 1;
        Line2D line2D = this.f2623a;
        if (i10 == 0) {
            dArr[0] = line2D.getX1();
            dArr[1] = line2D.getY1();
            i11 = 0;
        } else {
            dArr[0] = line2D.getX2();
            dArr[1] = line2D.getY2();
        }
        AffineTransform affineTransform = this.f2624b;
        if (affineTransform != null) {
            affineTransform.transform(dArr, 0, dArr, 0, 1);
        }
        return i11;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int b(float[] fArr) {
        if (isDone()) {
            throw new NoSuchElementException("line iterator out of bounds");
        }
        int i10 = this.f2625c;
        int i11 = 0;
        Line2D line2D = this.f2623a;
        if (i10 == 0) {
            fArr[0] = (float) line2D.getX1();
            fArr[1] = (float) line2D.getY1();
        } else {
            fArr[0] = (float) line2D.getX2();
            fArr[1] = (float) line2D.getY2();
            i11 = 1;
        }
        AffineTransform affineTransform = this.f2624b;
        if (affineTransform != null) {
            affineTransform.transform(fArr, 0, fArr, 0, 1);
        }
        return i11;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int c() {
        return 1;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final boolean isDone() {
        return this.f2625c > 1;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final void next() {
        this.f2625c++;
    }
}
