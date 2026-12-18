package androidx.appcompat.widget.wps.java.awt.geom;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ellipse2D extends t {

    public static class Double extends Ellipse2D implements Serializable {
        private static final long serialVersionUID = 5555464816372320683L;
        public double height;
        public double width;
        public double x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public double f2543y;

        public Double() {
        }

        public Double(double d, double d10, double d11, double d12) {
            setFrame(d, d10, d11, d12);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.b
        public Rectangle2D getBounds2D() {
            return new Rectangle2D.Double(this.x, this.f2543y, this.width, this.height);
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
            return this.f2543y;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public boolean isEmpty() {
            return this.width <= 0.0d || this.height <= 0.0d;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public void setFrame(double d, double d10, double d11, double d12) {
            this.x = d;
            this.f2543y = d10;
            this.width = d11;
            this.height = d12;
        }
    }

    public static class Float extends Ellipse2D implements Serializable {
        private static final long serialVersionUID = -6633761252372475977L;
        public float height;
        public float width;
        public float x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f2544y;

        public Float() {
        }

        public Float(float f10, float f11, float f12, float f13) {
            setFrame(f10, f11, f12, f13);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.b
        public Rectangle2D getBounds2D() {
            return new Rectangle2D.Float(this.x, this.f2544y, this.width, this.height);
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
            return this.f2544y;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public boolean isEmpty() {
            return ((double) this.width) <= 0.0d || ((double) this.height) <= 0.0d;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public void setFrame(double d, double d10, double d11, double d12) {
            this.x = (float) d;
            this.f2544y = (float) d10;
            this.width = (float) d11;
            this.height = (float) d12;
        }

        public void setFrame(float f10, float f11, float f12, float f13) {
            this.x = f10;
            this.f2544y = f11;
            this.width = f12;
            this.height = f13;
        }
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public boolean contains(double d, double d10) {
        double width = getWidth();
        if (width <= 0.0d) {
            return false;
        }
        double x = ((d - getX()) / width) - 0.5d;
        double height = getHeight();
        if (height <= 0.0d) {
            return false;
        }
        double y7 = ((d10 - getY()) / height) - 0.5d;
        return (y7 * y7) + (x * x) < 0.25d;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public boolean contains(double d, double d10, double d11, double d12) {
        if (contains(d, d10)) {
            double d13 = d11 + d;
            if (contains(d13, d10)) {
                double d14 = d10 + d12;
                if (contains(d, d14) && contains(d13, d14)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Ellipse2D)) {
            return false;
        }
        Ellipse2D ellipse2D = (Ellipse2D) obj;
        return getX() == ellipse2D.getX() && getY() == ellipse2D.getY() && getWidth() == ellipse2D.getWidth() && getHeight() == ellipse2D.getHeight();
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public q getPathIterator(AffineTransform affineTransform) {
        return new j(this, affineTransform);
    }

    public int hashCode() {
        long jDoubleToLongBits = (java.lang.Double.doubleToLongBits(getHeight()) * 47) + (java.lang.Double.doubleToLongBits(getWidth()) * 43) + (java.lang.Double.doubleToLongBits(getY()) * 37) + java.lang.Double.doubleToLongBits(getX());
        return ((int) jDoubleToLongBits) ^ ((int) (jDoubleToLongBits >> 32));
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public boolean intersects(double d, double d10, double d11, double d12) {
        double d13 = 0.0d;
        if (d11 <= 0.0d || d12 <= 0.0d) {
            return false;
        }
        double width = getWidth();
        if (width <= 0.0d) {
            return false;
        }
        double x = ((d - getX()) / width) - 0.5d;
        double d14 = (d11 / width) + x;
        double height = getHeight();
        if (height <= 0.0d) {
            return false;
        }
        double y7 = ((d10 - getY()) / height) - 0.5d;
        double d15 = (d12 / height) + y7;
        if (x <= 0.0d) {
            x = d14 < 0.0d ? d14 : 0.0d;
        }
        if (y7 > 0.0d) {
            d13 = y7;
        } else if (d15 < 0.0d) {
            d13 = d15;
        }
        return (d13 * d13) + (x * x) < 0.25d;
    }
}
