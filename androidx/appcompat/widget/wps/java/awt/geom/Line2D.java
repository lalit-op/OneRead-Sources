package androidx.appcompat.widget.wps.java.awt.geom;

import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class Line2D implements androidx.appcompat.widget.wps.java.awt.b, Cloneable {

    public static class Double extends Line2D implements Serializable {
        private static final long serialVersionUID = 7979627399746467499L;

        /* JADX INFO: renamed from: x1, reason: collision with root package name */
        public double f2545x1;

        /* JADX INFO: renamed from: x2, reason: collision with root package name */
        public double f2546x2;

        /* JADX INFO: renamed from: y1, reason: collision with root package name */
        public double f2547y1;

        /* JADX INFO: renamed from: y2, reason: collision with root package name */
        public double f2548y2;

        public Double() {
        }

        public Double(double d, double d10, double d11, double d12) {
            setLine(d, d10, d11, d12);
        }

        public Double(Point2D point2D, Point2D point2D2) {
            setLine(point2D, point2D2);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.b
        public Rectangle2D getBounds2D() {
            double d;
            double d10;
            double d11;
            double d12;
            double d13 = this.f2545x1;
            double d14 = this.f2546x2;
            if (d13 < d14) {
                d10 = d13;
                d = d14 - d13;
            } else {
                d = d13 - d14;
                d10 = d14;
            }
            double d15 = this.f2547y1;
            double d16 = this.f2548y2;
            if (d15 < d16) {
                d12 = d15;
                d11 = d16 - d15;
            } else {
                d11 = d15 - d16;
                d12 = d16;
            }
            return new Rectangle2D.Double(d10, d12, d, d11);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Line2D
        public Point2D getP1() {
            return new Point2D.Double(this.f2545x1, this.f2547y1);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Line2D
        public Point2D getP2() {
            return new Point2D.Double(this.f2546x2, this.f2548y2);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Line2D
        public double getX1() {
            return this.f2545x1;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Line2D
        public double getX2() {
            return this.f2546x2;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Line2D
        public double getY1() {
            return this.f2547y1;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Line2D
        public double getY2() {
            return this.f2548y2;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Line2D
        public void setLine(double d, double d10, double d11, double d12) {
            this.f2545x1 = d;
            this.f2547y1 = d10;
            this.f2546x2 = d11;
            this.f2548y2 = d12;
        }
    }

    public static class Float extends Line2D implements Serializable {
        private static final long serialVersionUID = 6161772511649436349L;

        /* JADX INFO: renamed from: x1, reason: collision with root package name */
        public float f2549x1;

        /* JADX INFO: renamed from: x2, reason: collision with root package name */
        public float f2550x2;

        /* JADX INFO: renamed from: y1, reason: collision with root package name */
        public float f2551y1;

        /* JADX INFO: renamed from: y2, reason: collision with root package name */
        public float f2552y2;

        public Float() {
        }

        public Float(float f10, float f11, float f12, float f13) {
            setLine(f10, f11, f12, f13);
        }

        public Float(Point2D point2D, Point2D point2D2) {
            setLine(point2D, point2D2);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.b
        public Rectangle2D getBounds2D() {
            float f10;
            float f11;
            float f12 = this.f2549x1;
            float f13 = this.f2550x2;
            if (f12 < f13) {
                f10 = f13 - f12;
            } else {
                f10 = f12 - f13;
                f12 = f13;
            }
            float f14 = this.f2551y1;
            float f15 = this.f2552y2;
            if (f14 < f15) {
                f11 = f15 - f14;
            } else {
                f11 = f14 - f15;
                f14 = f15;
            }
            return new Rectangle2D.Float(f12, f14, f10, f11);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Line2D
        public Point2D getP1() {
            return new Point2D.Float(this.f2549x1, this.f2551y1);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Line2D
        public Point2D getP2() {
            return new Point2D.Float(this.f2550x2, this.f2552y2);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Line2D
        public double getX1() {
            return this.f2549x1;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Line2D
        public double getX2() {
            return this.f2550x2;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Line2D
        public double getY1() {
            return this.f2551y1;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Line2D
        public double getY2() {
            return this.f2552y2;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Line2D
        public void setLine(double d, double d10, double d11, double d12) {
            this.f2549x1 = (float) d;
            this.f2551y1 = (float) d10;
            this.f2550x2 = (float) d11;
            this.f2552y2 = (float) d12;
        }

        public void setLine(float f10, float f11, float f12, float f13) {
            this.f2549x1 = f10;
            this.f2551y1 = f11;
            this.f2550x2 = f12;
            this.f2552y2 = f13;
        }
    }

    public static boolean linesIntersect(double d, double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        return relativeCCW(d, d10, d11, d12, d13, d14) * relativeCCW(d, d10, d11, d12, d15, d16) <= 0 && relativeCCW(d13, d14, d15, d16, d, d10) * relativeCCW(d13, d14, d15, d16, d11, d12) <= 0;
    }

    public static double ptLineDist(double d, double d10, double d11, double d12, double d13, double d14) {
        return Math.sqrt(ptLineDistSq(d, d10, d11, d12, d13, d14));
    }

    public static double ptLineDistSq(double d, double d10, double d11, double d12, double d13, double d14) {
        double d15 = d11 - d;
        double d16 = d12 - d10;
        double d17 = d13 - d;
        double d18 = d14 - d10;
        double d19 = (d18 * d16) + (d17 * d15);
        double d20 = (d18 * d18) + (d17 * d17);
        double d21 = d20 - ((d19 * d19) / ((d16 * d16) + (d15 * d15)));
        if (d21 < 0.0d) {
            return 0.0d;
        }
        return d21;
    }

    public static double ptSegDist(double d, double d10, double d11, double d12, double d13, double d14) {
        return Math.sqrt(ptSegDistSq(d, d10, d11, d12, d13, d14));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f A[PHI: r10 r12
  0x000f: PHI (r10v5 double) = (r10v1 double), (r10v2 double) binds: [B:3:0x000d, B:6:0x001c] A[DONT_GENERATE, DONT_INLINE]
  0x000f: PHI (r12v7 double) = (r12v1 double), (r12v2 double) binds: [B:3:0x000d, B:6:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    public static double ptSegDistSq(double d, double d10, double d11, double d12, double d13, double d14) {
        double d15;
        double d16 = d11 - d;
        double d17 = d12 - d10;
        double d18 = d13 - d;
        double d19 = d14 - d10;
        if ((d19 * d17) + (d18 * d16) <= 0.0d) {
            d15 = 0.0d;
        } else {
            d18 = d16 - d18;
            d19 = d17 - d19;
            double d20 = (d19 * d17) + (d18 * d16);
            if (d20 <= 0.0d) {
                d15 = 0.0d;
            } else {
                d15 = (d20 * d20) / ((d17 * d17) + (d16 * d16));
            }
        }
        double d21 = ((d19 * d19) + (d18 * d18)) - d15;
        if (d21 < 0.0d) {
            return 0.0d;
        }
        return d21;
    }

    public static int relativeCCW(double d, double d10, double d11, double d12, double d13, double d14) {
        double d15 = d11 - d;
        double d16 = d12 - d10;
        double d17 = d13 - d;
        double d18 = d14 - d10;
        double d19 = (d17 * d16) - (d18 * d15);
        if (d19 == 0.0d) {
            d19 = (d17 * d15) + (d18 * d16);
            if (d19 > 0.0d) {
                d19 = ((d18 - d16) * d16) + ((d17 - d15) * d15);
                if (d19 < 0.0d) {
                    d19 = 0.0d;
                }
            }
        }
        if (d19 < 0.0d) {
            return -1;
        }
        return d19 > 0.0d ? 1 : 0;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public boolean contains(double d, double d10) {
        return false;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public boolean contains(double d, double d10, double d11, double d12) {
        return false;
    }

    public boolean contains(Point2D point2D) {
        return false;
    }

    public boolean contains(Rectangle2D rectangle2D) {
        return false;
    }

    public Rectangle getBounds() {
        return getBounds2D().getBounds();
    }

    public abstract Point2D getP1();

    public abstract Point2D getP2();

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public q getPathIterator(AffineTransform affineTransform) {
        return new l(this, affineTransform);
    }

    public q getPathIterator(AffineTransform affineTransform, double d) {
        return new l(this, affineTransform);
    }

    public abstract double getX1();

    public abstract double getX2();

    public abstract double getY1();

    public abstract double getY2();

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public boolean intersects(double d, double d10, double d11, double d12) {
        return intersects(new Rectangle2D.Double(d, d10, d11, d12));
    }

    public boolean intersects(Rectangle2D rectangle2D) {
        return rectangle2D.intersectsLine(getX1(), getY1(), getX2(), getY2());
    }

    public boolean intersectsLine(double d, double d10, double d11, double d12) {
        return linesIntersect(d, d10, d11, d12, getX1(), getY1(), getX2(), getY2());
    }

    public boolean intersectsLine(Line2D line2D) {
        return linesIntersect(line2D.getX1(), line2D.getY1(), line2D.getX2(), line2D.getY2(), getX1(), getY1(), getX2(), getY2());
    }

    public double ptLineDist(double d, double d10) {
        return ptLineDist(getX1(), getY1(), getX2(), getY2(), d, d10);
    }

    public double ptLineDist(Point2D point2D) {
        return ptLineDist(getX1(), getY1(), getX2(), getY2(), point2D.getX(), point2D.getY());
    }

    public double ptLineDistSq(double d, double d10) {
        return ptLineDistSq(getX1(), getY1(), getX2(), getY2(), d, d10);
    }

    public double ptLineDistSq(Point2D point2D) {
        return ptLineDistSq(getX1(), getY1(), getX2(), getY2(), point2D.getX(), point2D.getY());
    }

    public double ptSegDist(double d, double d10) {
        return ptSegDist(getX1(), getY1(), getX2(), getY2(), d, d10);
    }

    public double ptSegDist(Point2D point2D) {
        return ptSegDist(getX1(), getY1(), getX2(), getY2(), point2D.getX(), point2D.getY());
    }

    public double ptSegDistSq(double d, double d10) {
        return ptSegDistSq(getX1(), getY1(), getX2(), getY2(), d, d10);
    }

    public double ptSegDistSq(Point2D point2D) {
        return ptSegDistSq(getX1(), getY1(), getX2(), getY2(), point2D.getX(), point2D.getY());
    }

    public int relativeCCW(double d, double d10) {
        return relativeCCW(getX1(), getY1(), getX2(), getY2(), d, d10);
    }

    public int relativeCCW(Point2D point2D) {
        return relativeCCW(getX1(), getY1(), getX2(), getY2(), point2D.getX(), point2D.getY());
    }

    public abstract void setLine(double d, double d10, double d11, double d12);

    public void setLine(Line2D line2D) {
        setLine(line2D.getX1(), line2D.getY1(), line2D.getX2(), line2D.getY2());
    }

    public void setLine(Point2D point2D, Point2D point2D2) {
        setLine(point2D.getX(), point2D.getY(), point2D2.getX(), point2D2.getY());
    }
}
