package androidx.appcompat.widget.wps.java.awt.geom;

import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public final class b implements androidx.appcompat.widget.wps.java.awt.b, Cloneable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Vector f2578c = new Vector();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Vector f2579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rectangle2D.Double f2580b;

    public b() {
        this.f2579a = f2578c;
    }

    public b(androidx.appcompat.widget.wps.java.awt.b bVar) {
        Vector vectorB;
        double[] dArr;
        Vector vector;
        Vector vector2;
        double d;
        double d10;
        if (bVar instanceof b) {
            vectorB = ((b) bVar).f2579a;
        } else {
            q pathIterator = bVar.getPathIterator(null);
            Vector vector3 = new Vector();
            int iC = pathIterator.c();
            double[] dArr2 = new double[23];
            double d11 = 0.0d;
            double d12 = 0.0d;
            double d13 = 0.0d;
            double d14 = 0.0d;
            while (!pathIterator.isDone()) {
                int iA = pathIterator.a(dArr2);
                if (iA != 0) {
                    if (iA != 1) {
                        if (iA == 2) {
                            vector2 = vector3;
                            dArr = dArr2;
                            d = dArr[2];
                            d10 = dArr[3];
                            if (d12 > d10) {
                                o.B(vector2, dArr, d, d10, dArr[0], dArr[1], d11, d12, -1);
                            } else if (d12 != d10 || d12 != dArr[1]) {
                                o.B(vector2, dArr, d11, d12, dArr[0], dArr[1], d, d10, 1);
                            }
                        } else if (iA == 3) {
                            d = dArr2[4];
                            d10 = dArr2[5];
                            if (d12 > d10) {
                                Vector vector4 = vector3;
                                dArr = dArr2;
                                vector2 = vector4;
                                p.A(vector4, dArr, d, d10, dArr2[2], dArr2[3], dArr2[0], dArr2[1], d11, d12, -1);
                            } else {
                                vector2 = vector3;
                                dArr = dArr2;
                                if (d12 != d10 || d12 != dArr[1] || d12 != dArr[3]) {
                                    p.A(vector2, dArr, d11, d12, dArr[0], dArr[1], dArr[2], dArr[3], d, d10, 1);
                                }
                            }
                        } else if (iA != 4) {
                            vector = vector3;
                            dArr = dArr2;
                        } else {
                            f.w(vector3, d11, d12, d13, d14);
                            vector = vector3;
                            dArr = dArr2;
                            d11 = d13;
                            d12 = d14;
                        }
                        d11 = d;
                        d12 = d10;
                    } else {
                        vector2 = vector3;
                        dArr = dArr2;
                        double d15 = dArr[0];
                        double d16 = dArr[1];
                        f.w(vector2, d11, d12, d15, d16);
                        d11 = d15;
                        d12 = d16;
                    }
                    vector = vector2;
                } else {
                    Vector vector5 = vector3;
                    dArr = dArr2;
                    f.w(vector5, d11, d12, d13, d14);
                    double d17 = dArr[0];
                    double d18 = dArr[1];
                    vector = vector5;
                    vector.add(new m(d17, d18));
                    d11 = d17;
                    d13 = d11;
                    d12 = d18;
                    d14 = d12;
                }
                pathIterator.next();
                vector3 = vector;
                dArr2 = dArr;
            }
            Vector vector6 = vector3;
            f.w(vector6, d11, d12, d13, d14);
            vectorB = (iC == 0 ? new d.c() : new d.C0018d()).b(vector6, f2578c);
        }
        this.f2579a = vectorB;
    }

    public final Object clone() {
        return new b(this);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public final Rectangle2D getBounds2D() {
        Rectangle2D.Double r0 = this.f2580b;
        if (r0 == null) {
            r0 = new Rectangle2D.Double();
            if (this.f2579a.size() > 0) {
                f fVar = (f) this.f2579a.get(0);
                r0.setRect(fVar.n(), fVar.s(), 0.0d, 0.0d);
                for (int i10 = 1; i10 < this.f2579a.size(); i10++) {
                    ((f) this.f2579a.get(i10)).g(r0);
                }
            }
            this.f2580b = r0;
        }
        return r0.getBounds2D();
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public final q getPathIterator(AffineTransform affineTransform) {
        return new c(this.f2579a, affineTransform);
    }
}
