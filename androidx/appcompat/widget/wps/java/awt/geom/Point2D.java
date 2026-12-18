package androidx.appcompat.widget.wps.java.awt.geom;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class Point2D implements Cloneable {

    public static class Double extends Point2D implements Serializable {
        private static final long serialVersionUID = 6150783262733311327L;
        public double x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public double f2562y;

        public Double() {
        }

        public Double(double d, double d10) {
            this.x = d;
            this.f2562y = d10;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Point2D
        public double getX() {
            return this.x;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Point2D
        public double getY() {
            return this.f2562y;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Point2D
        public void setLocation(double d, double d10) {
            this.x = d;
            this.f2562y = d10;
        }

        public String toString() {
            return "Point2D.Double[" + this.x + ", " + this.f2562y + "]";
        }
    }

    public static class Float extends Point2D implements Serializable {
        private static final long serialVersionUID = -2870572449815403710L;
        public float x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f2563y;

        public Float() {
        }

        public Float(float f10, float f11) {
            this.x = f10;
            this.f2563y = f11;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Point2D
        public double getX() {
            return this.x;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Point2D
        public double getY() {
            return this.f2563y;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Point2D
        public void setLocation(double d, double d10) {
            this.x = (float) d;
            this.f2563y = (float) d10;
        }

        public void setLocation(float f10, float f11) {
            this.x = f10;
            this.f2563y = f11;
        }

        public String toString() {
            return "Point2D.Float[" + this.x + ", " + this.f2563y + "]";
        }
    }

    public static double distance(double d, double d10, double d11, double d12) {
        double d13 = d - d11;
        double d14 = d10 - d12;
        return Math.sqrt((d14 * d14) + (d13 * d13));
    }

    public static double distanceSq(double d, double d10, double d11, double d12) {
        double d13 = d - d11;
        double d14 = d10 - d12;
        return (d14 * d14) + (d13 * d13);
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public double distance(double d, double d10) {
        double x = d - getX();
        double y7 = d10 - getY();
        return Math.sqrt((y7 * y7) + (x * x));
    }

    public double distance(Point2D point2D) {
        double x = point2D.getX() - getX();
        double y7 = point2D.getY() - getY();
        return Math.sqrt((y7 * y7) + (x * x));
    }

    public double distanceSq(double d, double d10) {
        double x = d - getX();
        double y7 = d10 - getY();
        return (y7 * y7) + (x * x);
    }

    public double distanceSq(Point2D point2D) {
        double x = point2D.getX() - getX();
        double y7 = point2D.getY() - getY();
        return (y7 * y7) + (x * x);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Point2D)) {
            return super.equals(obj);
        }
        Point2D point2D = (Point2D) obj;
        return getX() == point2D.getX() && getY() == point2D.getY();
    }

    public abstract double getX();

    public abstract double getY();

    public int hashCode() {
        long jDoubleToLongBits = java.lang.Double.doubleToLongBits(getX()) ^ (java.lang.Double.doubleToLongBits(getY()) * 31);
        return ((int) jDoubleToLongBits) ^ ((int) (jDoubleToLongBits >> 32));
    }

    public abstract void setLocation(double d, double d10);

    public void setLocation(Point2D point2D) {
        setLocation(point2D.getX(), point2D.getY());
    }
}
