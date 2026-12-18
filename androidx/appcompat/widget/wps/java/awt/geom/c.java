package androidx.appcompat.widget.wps.java.awt.geom;

import java.util.NoSuchElementException;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public final class c implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AffineTransform f2581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Vector f2582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2583c;
    public f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f2584e;

    public c(Vector vector, AffineTransform affineTransform) {
        this.f2582b = vector;
        this.f2581a = affineTransform;
        if (vector.size() >= 1) {
            this.f2584e = (f) vector.get(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int a(double[] dArr) {
        int i10;
        AffineTransform affineTransform;
        int i11 = 1;
        if (this.d == null) {
            f fVar = this.f2584e;
            if (fVar == null) {
                throw new NoSuchElementException("area iterator out of bounds");
            }
            int iL = fVar.l(dArr);
            int iJ = this.f2584e.j();
            i11 = iL;
            if (iJ != 0) {
                i10 = iJ;
            }
            affineTransform = this.f2581a;
            if (affineTransform != null) {
                affineTransform.transform(dArr, 0, dArr, 0, i10);
            }
            return i11;
        }
        f fVar2 = this.f2584e;
        if (fVar2 == null || fVar2.j() == 0) {
            return 4;
        }
        dArr[0] = this.f2584e.n();
        dArr[1] = this.f2584e.s();
        i10 = 1;
        affineTransform = this.f2581a;
        if (affineTransform != null) {
            affineTransform.transform(dArr, 0, dArr, 0, i10);
        }
        return i11;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int b(float[] fArr) {
        int i10;
        double[] dArr = new double[6];
        int iA = a(dArr);
        int i11 = 0;
        if (iA == 4) {
            i10 = 0;
        } else if (iA == 2) {
            i10 = 0;
            i11 = 2;
        } else if (iA == 3) {
            i10 = 0;
            i11 = 3;
        } else {
            i10 = 0;
            i11 = 1;
        }
        while (i10 < i11 * 2) {
            fArr[i10] = (float) dArr[i10];
            i10++;
        }
        return iA;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final int c() {
        return 1;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final boolean isDone() {
        return this.d == null && this.f2584e == null;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.q
    public final void next() {
        if (this.d == null) {
            this.d = this.f2584e;
            int i10 = this.f2583c + 1;
            this.f2583c = i10;
            Vector vector = this.f2582b;
            if (i10 >= vector.size()) {
                this.f2584e = null;
                return;
            }
            f fVar = (f) vector.get(this.f2583c);
            this.f2584e = fVar;
            if (fVar.j() == 0 || this.d.o() != this.f2584e.n() || this.d.t() != this.f2584e.s()) {
                return;
            }
        }
        this.d = null;
    }
}
