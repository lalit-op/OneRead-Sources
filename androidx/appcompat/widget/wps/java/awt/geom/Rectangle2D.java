package androidx.appcompat.widget.wps.java.awt.geom;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class Rectangle2D extends t {
    public static final int OUT_BOTTOM = 8;
    public static final int OUT_LEFT = 1;
    public static final int OUT_RIGHT = 4;
    public static final int OUT_TOP = 2;

    public static class Double extends Rectangle2D implements Serializable {
        private static final long serialVersionUID = 7771313791441850493L;
        public double height;
        public double width;
        public double x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public double f2564y;

        public Double() {
        }

        public Double(double d, double d10, double d11, double d12) {
            setRect(d, d10, d11, d12);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D
        public Rectangle2D createIntersection(Rectangle2D rectangle2D) {
            Double r0 = new Double();
            Rectangle2D.intersect(this, rectangle2D, r0);
            return r0;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D
        public Rectangle2D createUnion(Rectangle2D rectangle2D) {
            Double r0 = new Double();
            Rectangle2D.union(this, rectangle2D, r0);
            return r0;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D, androidx.appcompat.widget.wps.java.awt.b
        public Rectangle2D getBounds2D() {
            return new Double(this.x, this.f2564y, this.width, this.height);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public double getHeight() {
            return this.height;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public double getWidth() {
            return this.width;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public double getX() {
            return this.x;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public double getY() {
            return this.f2564y;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public boolean isEmpty() {
            return this.width <= 0.0d || this.height <= 0.0d;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D
        public int outcode(double d, double d10) {
            int i10;
            double d11 = this.width;
            if (d11 <= 0.0d) {
                i10 = 5;
            } else {
                double d12 = this.x;
                if (d < d12) {
                    i10 = 1;
                } else {
                    i10 = d > d12 + d11 ? 4 : 0;
                }
            }
            double d13 = this.height;
            if (d13 <= 0.0d) {
                return i10 | 10;
            }
            double d14 = this.f2564y;
            if (d10 < d14) {
                return i10 | 2;
            }
            return d10 > d14 + d13 ? i10 | 8 : i10;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D
        public void setRect(double d, double d10, double d11, double d12) {
            this.x = d;
            this.f2564y = d10;
            this.width = d11;
            this.height = d12;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D
        public void setRect(Rectangle2D rectangle2D) {
            this.x = rectangle2D.getX();
            this.f2564y = rectangle2D.getY();
            this.width = rectangle2D.getWidth();
            this.height = rectangle2D.getHeight();
        }

        public String toString() {
            return getClass().getName() + "[x=" + this.x + ",y=" + this.f2564y + ",w=" + this.width + ",h=" + this.height + "]";
        }
    }

    public static class Float extends Rectangle2D implements Serializable {
        private static final long serialVersionUID = 3798716824173675777L;
        public float height;
        public float width;
        public float x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f2565y;

        public Float() {
        }

        public Float(float f10, float f11, float f12, float f13) {
            setRect(f10, f11, f12, f13);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D
        public Rectangle2D createIntersection(Rectangle2D rectangle2D) {
            Rectangle2D rectangle2D2 = rectangle2D instanceof Float ? new Float() : new Double();
            Rectangle2D.intersect(this, rectangle2D, rectangle2D2);
            return rectangle2D2;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D
        public Rectangle2D createUnion(Rectangle2D rectangle2D) {
            Rectangle2D rectangle2D2 = rectangle2D instanceof Float ? new Float() : new Double();
            Rectangle2D.union(this, rectangle2D, rectangle2D2);
            return rectangle2D2;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D, androidx.appcompat.widget.wps.java.awt.b
        public Rectangle2D getBounds2D() {
            return new Float(this.x, this.f2565y, this.width, this.height);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public double getHeight() {
            return this.height;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public double getWidth() {
            return this.width;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public double getX() {
            return this.x;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public double getY() {
            return this.f2565y;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public boolean isEmpty() {
            return this.width <= 0.0f || this.height <= 0.0f;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D
        public int outcode(double d, double d10) {
            int i10;
            float f10 = this.width;
            if (f10 <= 0.0f) {
                i10 = 5;
            } else {
                float f11 = this.x;
                if (d < f11) {
                    i10 = 1;
                } else {
                    i10 = d > ((double) f11) + ((double) f10) ? 4 : 0;
                }
            }
            float f12 = this.height;
            if (f12 <= 0.0f) {
                return i10 | 10;
            }
            float f13 = this.f2565y;
            if (d10 < f13) {
                return i10 | 2;
            }
            return d10 > ((double) f13) + ((double) f12) ? i10 | 8 : i10;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D
        public void setRect(double d, double d10, double d11, double d12) {
            this.x = (float) d;
            this.f2565y = (float) d10;
            this.width = (float) d11;
            this.height = (float) d12;
        }

        public void setRect(float f10, float f11, float f12, float f13) {
            this.x = f10;
            this.f2565y = f11;
            this.width = f12;
            this.height = f13;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D
        public void setRect(Rectangle2D rectangle2D) {
            this.x = (float) rectangle2D.getX();
            this.f2565y = (float) rectangle2D.getY();
            this.width = (float) rectangle2D.getWidth();
            this.height = (float) rectangle2D.getHeight();
        }

        public String toString() {
            return getClass().getName() + "[x=" + this.x + ",y=" + this.f2565y + ",w=" + this.width + ",h=" + this.height + "]";
        }
    }

    public static void intersect(Rectangle2D rectangle2D, Rectangle2D rectangle2D2, Rectangle2D rectangle2D3) {
        double dMax = Math.max(rectangle2D.getMinX(), rectangle2D2.getMinX());
        double dMax2 = Math.max(rectangle2D.getMinY(), rectangle2D2.getMinY());
        rectangle2D3.setFrame(dMax, dMax2, Math.min(rectangle2D.getMaxX(), rectangle2D2.getMaxX()) - dMax, Math.min(rectangle2D.getMaxY(), rectangle2D2.getMaxY()) - dMax2);
    }

    public static void union(Rectangle2D rectangle2D, Rectangle2D rectangle2D2, Rectangle2D rectangle2D3) {
        rectangle2D3.setFrameFromDiagonal(Math.min(rectangle2D.getMinX(), rectangle2D2.getMinX()), Math.min(rectangle2D.getMinY(), rectangle2D2.getMinY()), Math.max(rectangle2D.getMaxX(), rectangle2D2.getMaxX()), Math.max(rectangle2D.getMaxY(), rectangle2D2.getMaxY()));
    }

    public void add(double d, double d10) {
        double dMin = Math.min(getMinX(), d);
        double dMax = Math.max(getMaxX(), d);
        double dMin2 = Math.min(getMinY(), d10);
        setRect(dMin, dMin2, dMax - dMin, Math.max(getMaxY(), d10) - dMin2);
    }

    public void add(Point2D point2D) {
        add(point2D.getX(), point2D.getY());
    }

    public void add(Rectangle2D rectangle2D) {
        double dMin = Math.min(getMinX(), rectangle2D.getMinX());
        double dMax = Math.max(getMaxX(), rectangle2D.getMaxX());
        double dMin2 = Math.min(getMinY(), rectangle2D.getMinY());
        setRect(dMin, dMin2, dMax - dMin, Math.max(getMaxY(), rectangle2D.getMaxY()) - dMin2);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public boolean contains(double d, double d10) {
        double x = getX();
        double y7 = getY();
        return d >= x && d10 >= y7 && d < getWidth() + x && d10 < getHeight() + y7;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public boolean contains(double d, double d10, double d11, double d12) {
        if (isEmpty() || d11 <= 0.0d || d12 <= 0.0d) {
            return false;
        }
        double x = getX();
        double y7 = getY();
        return d >= x && d10 >= y7 && d + d11 <= getWidth() + x && d10 + d12 <= getHeight() + y7;
    }

    public abstract Rectangle2D createIntersection(Rectangle2D rectangle2D);

    public abstract Rectangle2D createUnion(Rectangle2D rectangle2D);

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Rectangle2D)) {
            return false;
        }
        Rectangle2D rectangle2D = (Rectangle2D) obj;
        return getX() == rectangle2D.getX() && getY() == rectangle2D.getY() && getWidth() == rectangle2D.getWidth() && getHeight() == rectangle2D.getHeight();
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public Rectangle2D getBounds2D() {
        return (Rectangle2D) clone();
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public q getPathIterator(AffineTransform affineTransform) {
        return new s(this, affineTransform);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.t
    public q getPathIterator(AffineTransform affineTransform, double d) {
        return new s(this, affineTransform);
    }

    public int hashCode() {
        long jDoubleToLongBits = (java.lang.Double.doubleToLongBits(getHeight()) * 47) + (java.lang.Double.doubleToLongBits(getWidth()) * 43) + (java.lang.Double.doubleToLongBits(getY()) * 37) + java.lang.Double.doubleToLongBits(getX());
        return ((int) jDoubleToLongBits) ^ ((int) (jDoubleToLongBits >> 32));
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public boolean intersects(double d, double d10, double d11, double d12) {
        if (isEmpty() || d11 <= 0.0d || d12 <= 0.0d) {
            return false;
        }
        double x = getX();
        double y7 = getY();
        return d11 + d > x && d12 + d10 > y7 && d < getWidth() + x && d10 < getHeight() + y7;
    }

    public boolean intersectsLine(double d, double d10, double d11, double d12) {
        int iOutcode = outcode(d11, d12);
        if (iOutcode == 0) {
            return true;
        }
        double d13 = d;
        double d14 = d10;
        while (true) {
            int iOutcode2 = outcode(d13, d14);
            if (iOutcode2 == 0) {
                return true;
            }
            if ((iOutcode2 & iOutcode) != 0) {
                return false;
            }
            if ((iOutcode2 & 5) != 0) {
                double x = getX();
                if ((iOutcode2 & 4) != 0) {
                    x = getWidth() + x;
                }
                d14 = (((d12 - d14) * (x - d13)) / (d11 - d13)) + d14;
                d13 = x;
            } else {
                double y7 = getY();
                if ((iOutcode2 & 8) != 0) {
                    y7 = getHeight() + y7;
                }
                d13 = (((d11 - d13) * (y7 - d14)) / (d12 - d14)) + d13;
                d14 = y7;
            }
        }
    }

    public boolean intersectsLine(Line2D line2D) {
        return intersectsLine(line2D.getX1(), line2D.getY1(), line2D.getX2(), line2D.getY2());
    }

    public abstract int outcode(double d, double d10);

    public int outcode(Point2D point2D) {
        return outcode(point2D.getX(), point2D.getY());
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.t
    public void setFrame(double d, double d10, double d11, double d12) {
        setRect(d, d10, d11, d12);
    }

    public abstract void setRect(double d, double d10, double d11, double d12);

    public void setRect(Rectangle2D rectangle2D) {
        setRect(rectangle2D.getX(), rectangle2D.getY(), rectangle2D.getWidth(), rectangle2D.getHeight());
    }
}
