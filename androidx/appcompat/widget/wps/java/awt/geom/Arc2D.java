package androidx.appcompat.widget.wps.java.awt.geom;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class Arc2D extends t {
    public static final int CHORD = 1;
    public static final int OPEN = 0;
    public static final int PIE = 2;
    private int type;

    public static class Double extends Arc2D implements Serializable {
        private static final long serialVersionUID = 728264085846882001L;
        public double extent;
        public double height;
        public double start;
        public double width;
        public double x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public double f2541y;

        public Double() {
            super(0);
        }

        public Double(double d, double d10, double d11, double d12, double d13, double d14, int i10) {
            super(i10);
            this.x = d;
            this.f2541y = d10;
            this.width = d11;
            this.height = d12;
            this.start = d13;
            this.extent = d14;
        }

        public Double(int i10) {
            super(i10);
        }

        public Double(Rectangle2D rectangle2D, double d, double d10, int i10) {
            super(i10);
            this.x = rectangle2D.getX();
            this.f2541y = rectangle2D.getY();
            this.width = rectangle2D.getWidth();
            this.height = rectangle2D.getHeight();
            this.start = d;
            this.extent = d10;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            try {
                setArcType(objectInputStream.readByte());
            } catch (IllegalArgumentException e4) {
                throw new InvalidObjectException(e4.getMessage());
            }
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeByte(getArcType());
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Arc2D
        public double getAngleExtent() {
            return this.extent;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Arc2D
        public double getAngleStart() {
            return this.start;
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
            return this.f2541y;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public boolean isEmpty() {
            return this.width <= 0.0d || this.height <= 0.0d;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Arc2D
        public Rectangle2D makeBounds(double d, double d10, double d11, double d12) {
            return new Rectangle2D.Double(d, d10, d11, d12);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Arc2D
        public void setAngleExtent(double d) {
            this.extent = d;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Arc2D
        public void setAngleStart(double d) {
            this.start = d;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Arc2D
        public void setArc(double d, double d10, double d11, double d12, double d13, double d14, int i10) {
            setArcType(i10);
            this.x = d;
            this.f2541y = d10;
            this.width = d11;
            this.height = d12;
            this.start = d13;
            this.extent = d14;
        }
    }

    public static class Float extends Arc2D implements Serializable {
        private static final long serialVersionUID = 9130893014586380278L;
        public float extent;
        public float height;
        public float start;
        public float width;
        public float x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f2542y;

        public Float() {
            super(0);
        }

        public Float(float f10, float f11, float f12, float f13, float f14, float f15, int i10) {
            super(i10);
            this.x = f10;
            this.f2542y = f11;
            this.width = f12;
            this.height = f13;
            this.start = f14;
            this.extent = f15;
        }

        public Float(int i10) {
            super(i10);
        }

        public Float(Rectangle2D rectangle2D, float f10, float f11, int i10) {
            super(i10);
            this.x = (float) rectangle2D.getX();
            this.f2542y = (float) rectangle2D.getY();
            this.width = (float) rectangle2D.getWidth();
            this.height = (float) rectangle2D.getHeight();
            this.start = f10;
            this.extent = f11;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            try {
                setArcType(objectInputStream.readByte());
            } catch (IllegalArgumentException e4) {
                throw new InvalidObjectException(e4.getMessage());
            }
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeByte(getArcType());
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Arc2D
        public double getAngleExtent() {
            return this.extent;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Arc2D
        public double getAngleStart() {
            return this.start;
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
            return this.f2542y;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.t
        public boolean isEmpty() {
            return ((double) this.width) <= 0.0d || ((double) this.height) <= 0.0d;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Arc2D
        public Rectangle2D makeBounds(double d, double d10, double d11, double d12) {
            return new Rectangle2D.Float((float) d, (float) d10, (float) d11, (float) d12);
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Arc2D
        public void setAngleExtent(double d) {
            this.extent = (float) d;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Arc2D
        public void setAngleStart(double d) {
            this.start = (float) d;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.Arc2D
        public void setArc(double d, double d10, double d11, double d12, double d13, double d14, int i10) {
            setArcType(i10);
            this.x = (float) d;
            this.f2542y = (float) d10;
            this.width = (float) d11;
            this.height = (float) d12;
            this.start = (float) d13;
            this.extent = (float) d14;
        }
    }

    public Arc2D() {
        this(0);
    }

    public Arc2D(int i10) {
        setArcType(i10);
    }

    public static double normalizeDegrees(double d) {
        if (d > 180.0d) {
            if (d <= 540.0d) {
                return d - 360.0d;
            }
            double dIEEEremainder = Math.IEEEremainder(d, 360.0d);
            if (dIEEEremainder != -180.0d) {
                return dIEEEremainder;
            }
        } else {
            if (d > -180.0d) {
                return d;
            }
            if (d > -540.0d) {
                return d + 360.0d;
            }
            double dIEEEremainder2 = Math.IEEEremainder(d, 360.0d);
            if (dIEEEremainder2 != -180.0d) {
                return dIEEEremainder2;
            }
        }
        return 180.0d;
    }

    public final boolean a(double d, double d10, double d11, double d12, Rectangle2D rectangle2D) {
        if (contains(d, d10)) {
            double d13 = d + d11;
            if (contains(d13, d10)) {
                double d14 = d10 + d12;
                if (contains(d, d14) && contains(d13, d14)) {
                    if (this.type != 2 || Math.abs(getAngleExtent()) <= 180.0d) {
                        return true;
                    }
                    Rectangle2D rectangle2D2 = rectangle2D == null ? new Rectangle2D.Double(d, d10, d11, d12) : rectangle2D;
                    double width = getWidth() / 2.0d;
                    double height = getHeight() / 2.0d;
                    double x = getX() + width;
                    double y7 = getY() + height;
                    double radians = Math.toRadians(-getAngleStart());
                    if (rectangle2D2.intersectsLine(x, y7, (Math.cos(radians) * width) + x, (Math.sin(radians) * height) + y7)) {
                        return false;
                    }
                    double radians2 = Math.toRadians(-getAngleExtent()) + radians;
                    return !rectangle2D2.intersectsLine(x, y7, (Math.cos(radians2) * width) + x, (Math.sin(radians2) * height) + y7);
                }
            }
        }
        return false;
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
        if ((y7 * y7) + (x * x) >= 0.25d) {
            return false;
        }
        double dAbs = Math.abs(getAngleExtent());
        if (dAbs >= 360.0d) {
            return true;
        }
        boolean zContainsAngle = containsAngle(-Math.toDegrees(Math.atan2(y7, x)));
        if (this.type == 2) {
            return zContainsAngle;
        }
        if (zContainsAngle) {
            if (dAbs >= 180.0d) {
                return true;
            }
        } else if (dAbs <= 180.0d) {
            return false;
        }
        double radians = Math.toRadians(-getAngleStart());
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double radians2 = Math.toRadians(-getAngleExtent()) + radians;
        double dCos2 = Math.cos(radians2);
        double dSin2 = Math.sin(radians2);
        boolean z10 = Line2D.relativeCCW(dCos, dSin, dCos2, dSin2, x * 2.0d, y7 * 2.0d) * Line2D.relativeCCW(dCos, dSin, dCos2, dSin2, 0.0d, 0.0d) >= 0;
        if (zContainsAngle) {
            return !z10;
        }
        return z10;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public boolean contains(double d, double d10, double d11, double d12) {
        return a(d, d10, d11, d12, null);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.t
    public boolean contains(Rectangle2D rectangle2D) {
        return a(rectangle2D.getX(), rectangle2D.getY(), rectangle2D.getWidth(), rectangle2D.getHeight(), rectangle2D);
    }

    public boolean containsAngle(double d) {
        double angleExtent = getAngleExtent();
        boolean z10 = angleExtent < 0.0d;
        if (z10) {
            angleExtent = -angleExtent;
        }
        if (angleExtent >= 360.0d) {
            return true;
        }
        double dNormalizeDegrees = normalizeDegrees(d) - normalizeDegrees(getAngleStart());
        if (z10) {
            dNormalizeDegrees = -dNormalizeDegrees;
        }
        if (dNormalizeDegrees < 0.0d) {
            dNormalizeDegrees += 360.0d;
        }
        return dNormalizeDegrees >= 0.0d && dNormalizeDegrees < angleExtent;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Arc2D)) {
            return false;
        }
        Arc2D arc2D = (Arc2D) obj;
        return getX() == arc2D.getX() && getY() == arc2D.getY() && getWidth() == arc2D.getWidth() && getHeight() == arc2D.getHeight() && getAngleStart() == arc2D.getAngleStart() && getAngleExtent() == arc2D.getAngleExtent() && getArcType() == arc2D.getArcType();
    }

    public abstract double getAngleExtent();

    public abstract double getAngleStart();

    public int getArcType() {
        return this.type;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public Rectangle2D getBounds2D() {
        double dMin;
        double d;
        if (isEmpty()) {
            return makeBounds(getX(), getY(), getWidth(), getHeight());
        }
        if (getArcType() == 2) {
            dMin = 0.0d;
            d = 0.0d;
        } else {
            dMin = 1.0d;
            d = -1.0d;
        }
        double d10 = d;
        double dMax = d10;
        int i10 = 0;
        double angleStart = 0.0d;
        double dMin2 = dMin;
        while (i10 < 6) {
            if (i10 < 4) {
                angleStart += 90.0d;
                if (!containsAngle(angleStart)) {
                }
                i10++;
            } else {
                angleStart = i10 == 4 ? getAngleStart() : angleStart + getAngleExtent();
            }
            double radians = Math.toRadians(-angleStart);
            double d11 = angleStart;
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            dMin = Math.min(dMin, dCos);
            dMin2 = Math.min(dMin2, dSin);
            double dMax2 = Math.max(d10, dCos);
            dMax = Math.max(dMax, dSin);
            d10 = dMax2;
            angleStart = d11;
            i10++;
        }
        double width = getWidth();
        double height = getHeight();
        return makeBounds((((dMin * 0.5d) + 0.5d) * width) + getX(), (((dMin2 * 0.5d) + 0.5d) * height) + getY(), (d10 - dMin) * 0.5d * width, (dMax - dMin2) * 0.5d * height);
    }

    public Point2D getEndPoint() {
        double radians = Math.toRadians((-getAngleStart()) - getAngleExtent());
        return new Point2D.Double((getWidth() * ((Math.cos(radians) * 0.5d) + 0.5d)) + getX(), (getHeight() * ((Math.sin(radians) * 0.5d) + 0.5d)) + getY());
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public q getPathIterator(AffineTransform affineTransform) {
        return new a(this, affineTransform);
    }

    public Point2D getStartPoint() {
        double radians = Math.toRadians(-getAngleStart());
        return new Point2D.Double((getWidth() * ((Math.cos(radians) * 0.5d) + 0.5d)) + getX(), (getHeight() * ((Math.sin(radians) * 0.5d) + 0.5d)) + getY());
    }

    public int hashCode() {
        long jDoubleToLongBits = (java.lang.Double.doubleToLongBits(getAngleExtent()) * 59) + (java.lang.Double.doubleToLongBits(getAngleStart()) * 53) + (java.lang.Double.doubleToLongBits(getHeight()) * 47) + (java.lang.Double.doubleToLongBits(getWidth()) * 43) + (java.lang.Double.doubleToLongBits(getY()) * 37) + java.lang.Double.doubleToLongBits(getX()) + ((long) (getArcType() * 61));
        return ((int) jDoubleToLongBits) ^ ((int) (jDoubleToLongBits >> 32));
    }

    @Override // androidx.appcompat.widget.wps.java.awt.b
    public boolean intersects(double d, double d10, double d11, double d12) {
        double width = getWidth();
        double height = getHeight();
        if (d11 <= 0.0d || d12 <= 0.0d || width <= 0.0d || height <= 0.0d) {
            return false;
        }
        double angleExtent = getAngleExtent();
        if (angleExtent == 0.0d) {
            return false;
        }
        double x = getX();
        double y7 = getY();
        double d13 = width + x;
        double d14 = y7 + height;
        double d15 = d + d11;
        double d16 = d10 + d12;
        if (d >= d13 || d10 >= d14 || d15 <= x || d16 <= y7) {
            return false;
        }
        double centerX = getCenterX();
        double centerY = getCenterY();
        Point2D startPoint = getStartPoint();
        Point2D endPoint = getEndPoint();
        double x6 = startPoint.getX();
        double y10 = startPoint.getY();
        double x10 = endPoint.getX();
        double y11 = endPoint.getY();
        if (centerY >= d10 && centerY <= d16 && ((x6 < d15 && x10 < d15 && centerX < d15 && d13 > d && containsAngle(0.0d)) || (x6 > d && x10 > d && centerX > d && x < d15 && containsAngle(180.0d)))) {
            return true;
        }
        if (centerX >= d && centerX <= d15 && ((y10 > d10 && y11 > d10 && centerY > d10 && y7 < d16 && containsAngle(90.0d)) || (y10 < d16 && y11 < d16 && centerY < d16 && d14 > d10 && containsAngle(270.0d)))) {
            return true;
        }
        Rectangle2D.Double r17 = new Rectangle2D.Double(d, d10, d11, d12);
        if (this.type == 2 || Math.abs(angleExtent) > 180.0d) {
            if (!r17.intersectsLine(centerX, centerY, x6, y10) && !r17.intersectsLine(centerX, centerY, x10, y11)) {
            }
        }
        if (r17.intersectsLine(x6, y10, x10, y11)) {
            return true;
        }
        return contains(d, d10) || contains(d15, d10) || contains(d, d16) || contains(d15, d16);
    }

    public abstract Rectangle2D makeBounds(double d, double d10, double d11, double d12);

    public abstract void setAngleExtent(double d);

    public abstract void setAngleStart(double d);

    public void setAngleStart(Point2D point2D) {
        setAngleStart(-Math.toDegrees(Math.atan2((point2D.getY() - getCenterY()) * getWidth(), (point2D.getX() - getCenterX()) * getHeight())));
    }

    public void setAngles(double d, double d10, double d11, double d12) {
        double centerX = getCenterX();
        double centerY = getCenterY();
        double width = getWidth();
        double height = getHeight();
        double dAtan2 = Math.atan2((centerY - d10) * width, (d - centerX) * height);
        double dAtan3 = Math.atan2((centerY - d12) * width, (d11 - centerX) * height) - dAtan2;
        if (dAtan3 <= 0.0d) {
            dAtan3 += 6.283185307179586d;
        }
        setAngleStart(Math.toDegrees(dAtan2));
        setAngleExtent(Math.toDegrees(dAtan3));
    }

    public void setAngles(Point2D point2D, Point2D point2D2) {
        setAngles(point2D.getX(), point2D.getY(), point2D2.getX(), point2D2.getY());
    }

    public abstract void setArc(double d, double d10, double d11, double d12, double d13, double d14, int i10);

    public void setArc(Arc2D arc2D) {
        setArc(arc2D.getX(), arc2D.getY(), arc2D.getWidth(), arc2D.getHeight(), arc2D.getAngleStart(), arc2D.getAngleExtent(), arc2D.type);
    }

    public void setArc(Point2D point2D, h hVar, double d, double d10, int i10) {
        setArc(point2D.getX(), point2D.getY(), hVar.getWidth(), hVar.getHeight(), d, d10, i10);
    }

    public void setArc(Rectangle2D rectangle2D, double d, double d10, int i10) {
        setArc(rectangle2D.getX(), rectangle2D.getY(), rectangle2D.getWidth(), rectangle2D.getHeight(), d, d10, i10);
    }

    public void setArcByCenter(double d, double d10, double d11, double d12, double d13, int i10) {
        double d14 = d11 * 2.0d;
        setArc(d - d11, d10 - d11, d14, d14, d12, d13, i10);
    }

    public void setArcByTangent(Point2D point2D, Point2D point2D2, Point2D point2D3, double d) {
        double d10;
        double d11;
        double dAtan2 = Math.atan2(point2D.getY() - point2D2.getY(), point2D.getX() - point2D2.getX());
        double dAtan3 = Math.atan2(point2D3.getY() - point2D2.getY(), point2D3.getX() - point2D2.getX());
        double d12 = dAtan3 - dAtan2;
        if (d12 > 3.141592653589793d) {
            dAtan3 -= 6.283185307179586d;
        } else if (d12 < -3.141592653589793d) {
            dAtan3 += 6.283185307179586d;
        }
        double d13 = (dAtan2 + dAtan3) / 2.0d;
        double dSin = d / Math.sin(Math.abs(dAtan3 - d13));
        double dCos = (Math.cos(d13) * dSin) + point2D2.getX();
        double y7 = point2D2.getY() + (Math.sin(d13) * dSin);
        if (dAtan2 < dAtan3) {
            d10 = dAtan2 - 1.5707963267948966d;
            d11 = dAtan3 + 1.5707963267948966d;
        } else {
            d10 = dAtan2 + 1.5707963267948966d;
            d11 = dAtan3 - 1.5707963267948966d;
        }
        double degrees = Math.toDegrees(-d10);
        double degrees2 = Math.toDegrees(-d11) - degrees;
        setArcByCenter(dCos, y7, d, degrees, degrees2 < 0.0d ? degrees2 + 360.0d : degrees2 - 360.0d, this.type);
    }

    public void setArcType(int i10) {
        if (i10 < 0 || i10 > 2) {
            throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.b("invalid type for Arc: ", i10));
        }
        this.type = i10;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.t
    public void setFrame(double d, double d10, double d11, double d12) {
        setArc(d, d10, d11, d12, getAngleStart(), getAngleExtent(), this.type);
    }
}
