package androidx.appcompat.widget.wps.java.awt.geom;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class RoundRectangle2D extends t {

    public static class Double extends RoundRectangle2D implements Serializable {
        private static final long serialVersionUID = 1048939333485206117L;
        public double archeight;
        public double arcwidth;
        public double height;
        public double width;
        public double x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public double f2566y;

        public Double() {
        }

        public Double(double d, double d10, double d11, double d12, double d13, double d14) {
            setRoundRect(d, d10, d11, d12, d13, d14);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.RoundRectangle2D
        public double getArcHeight() {
            return this.archeight;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.RoundRectangle2D
        public double getArcWidth() {
            return this.arcwidth;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.b
        public Rectangle2D getBounds2D() {
            return new Rectangle2D.Double(this.x, this.f2566y, this.width, this.height);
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
            return this.f2566y;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public boolean isEmpty() {
            return this.width <= 0.0d || this.height <= 0.0d;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.RoundRectangle2D
        public void setRoundRect(double d, double d10, double d11, double d12, double d13, double d14) {
            this.x = d;
            this.f2566y = d10;
            this.width = d11;
            this.height = d12;
            this.arcwidth = d13;
            this.archeight = d14;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.RoundRectangle2D
        public void setRoundRect(RoundRectangle2D roundRectangle2D) {
            this.x = roundRectangle2D.getX();
            this.f2566y = roundRectangle2D.getY();
            this.width = roundRectangle2D.getWidth();
            this.height = roundRectangle2D.getHeight();
            this.arcwidth = roundRectangle2D.getArcWidth();
            this.archeight = roundRectangle2D.getArcHeight();
        }
    }

    public static class Float extends RoundRectangle2D implements Serializable {
        private static final long serialVersionUID = -3423150618393866922L;
        public float archeight;
        public float arcwidth;
        public float height;
        public float width;
        public float x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f2567y;

        public Float() {
        }

        public Float(float f10, float f11, float f12, float f13, float f14, float f15) {
            setRoundRect(f10, f11, f12, f13, f14, f15);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.RoundRectangle2D
        public double getArcHeight() {
            return this.archeight;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.RoundRectangle2D
        public double getArcWidth() {
            return this.arcwidth;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.b
        public Rectangle2D getBounds2D() {
            return new Rectangle2D.Float(this.x, this.f2567y, this.width, this.height);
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
            return this.f2567y;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public boolean isEmpty() {
            return this.width <= 0.0f || this.height <= 0.0f;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.RoundRectangle2D
        public void setRoundRect(double d, double d10, double d11, double d12, double d13, double d14) {
            this.x = (float) d;
            this.f2567y = (float) d10;
            this.width = (float) d11;
            this.height = (float) d12;
            this.arcwidth = (float) d13;
            this.archeight = (float) d14;
        }

        public void setRoundRect(float f10, float f11, float f12, float f13, float f14, float f15) {
            this.x = f10;
            this.f2567y = f11;
            this.width = f12;
            this.height = f13;
            this.arcwidth = f14;
            this.archeight = f15;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.RoundRectangle2D
        public void setRoundRect(RoundRectangle2D roundRectangle2D) {
            this.x = (float) roundRectangle2D.getX();
            this.f2567y = (float) roundRectangle2D.getY();
            this.width = (float) roundRectangle2D.getWidth();
            this.height = (float) roundRectangle2D.getHeight();
            this.arcwidth = (float) roundRectangle2D.getArcWidth();
            this.archeight = (float) roundRectangle2D.getArcHeight();
        }
    }

    public static int a(double d, double d10, double d11, double d12) {
        if (d < d10) {
            return 0;
        }
        if (d < d10 + d12) {
            return 1;
        }
        if (d < d11 - d12) {
            return 2;
        }
        return d < d11 ? 3 : 4;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public boolean contains(double d, double d10) {
        if (isEmpty()) {
            return false;
        }
        double x = getX();
        double y7 = getY();
        double width = getWidth() + x;
        double height = getHeight() + y7;
        if (d < x || d10 < y7 || d >= width || d10 >= height) {
            return false;
        }
        double dMin = Math.min(getWidth(), Math.abs(getArcWidth())) / 2.0d;
        double dMin2 = Math.min(getHeight(), Math.abs(getArcHeight())) / 2.0d;
        double d11 = x + dMin;
        if (d >= d11) {
            d11 = width - dMin;
            if (d < d11) {
                return true;
            }
        }
        double d12 = y7 + dMin2;
        if (d10 >= d12) {
            d12 = height - dMin2;
            if (d10 < d12) {
                return true;
            }
        }
        double d13 = (d - d11) / dMin;
        double d14 = (d10 - d12) / dMin2;
        return (d14 * d14) + (d13 * d13) <= 1.0d;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public boolean contains(double d, double d10, double d11, double d12) {
        if (isEmpty() || d11 <= 0.0d || d12 <= 0.0d || !contains(d, d10)) {
            return false;
        }
        double d13 = d11 + d;
        if (!contains(d13, d10)) {
            return false;
        }
        double d14 = d10 + d12;
        return contains(d, d14) && contains(d13, d14);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RoundRectangle2D)) {
            return false;
        }
        RoundRectangle2D roundRectangle2D = (RoundRectangle2D) obj;
        return getX() == roundRectangle2D.getX() && getY() == roundRectangle2D.getY() && getWidth() == roundRectangle2D.getWidth() && getHeight() == roundRectangle2D.getHeight() && getArcWidth() == roundRectangle2D.getArcWidth() && getArcHeight() == roundRectangle2D.getArcHeight();
    }

    public abstract double getArcHeight();

    public abstract double getArcWidth();

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public q getPathIterator(AffineTransform affineTransform) {
        return new u(this, affineTransform);
    }

    public int hashCode() {
        long jDoubleToLongBits = (java.lang.Double.doubleToLongBits(getArcHeight()) * 59) + (java.lang.Double.doubleToLongBits(getArcWidth()) * 53) + (java.lang.Double.doubleToLongBits(getHeight()) * 47) + (java.lang.Double.doubleToLongBits(getWidth()) * 43) + (java.lang.Double.doubleToLongBits(getY()) * 37) + java.lang.Double.doubleToLongBits(getX());
        return ((int) jDoubleToLongBits) ^ ((int) (jDoubleToLongBits >> 32));
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public boolean intersects(double d, double d10, double d11, double d12) {
        if (!isEmpty() && d11 > 0.0d && d12 > 0.0d) {
            double x = getX();
            double y7 = getY();
            double width = getWidth() + x;
            double height = getHeight() + y7;
            double d13 = d + d11;
            if (d13 > x && d < width) {
                double d14 = d10 + d12;
                if (d14 > y7 && d10 < height) {
                    double dMin = Math.min(getWidth(), Math.abs(getArcWidth())) / 2.0d;
                    double dMin2 = Math.min(getHeight(), Math.abs(getArcHeight())) / 2.0d;
                    int iA = a(d, x, width, dMin);
                    int iA2 = a(d13, x, width, dMin);
                    int iA3 = a(d10, y7, height, dMin2);
                    int iA4 = a(d14, y7, height, dMin2);
                    if (iA == 2 || iA2 == 2 || iA3 == 2 || iA4 == 2) {
                        return true;
                    }
                    if ((iA < 2 && iA2 > 2) || (iA3 < 2 && iA4 > 2)) {
                        return true;
                    }
                    double d15 = (iA2 == 1 ? d13 - (x + dMin) : d - (width - dMin)) / dMin;
                    double d16 = (iA4 == 1 ? d14 - (y7 + dMin2) : d10 - (height - dMin2)) / dMin2;
                    return (d16 * d16) + (d15 * d15) <= 1.0d;
                }
            }
        }
        return false;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.t
    public void setFrame(double d, double d10, double d11, double d12) {
        setRoundRect(d, d10, d11, d12, getArcWidth(), getArcHeight());
    }

    public abstract void setRoundRect(double d, double d10, double d11, double d12, double d13, double d14);

    public void setRoundRect(RoundRectangle2D roundRectangle2D) {
        setRoundRect(roundRectangle2D.getX(), roundRectangle2D.getY(), roundRectangle2D.getWidth(), roundRectangle2D.getHeight(), roundRectangle2D.getArcWidth(), roundRectangle2D.getArcHeight());
    }
}
