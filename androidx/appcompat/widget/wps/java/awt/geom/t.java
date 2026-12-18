package androidx.appcompat.widget.wps.java.awt.geom;

import androidx.appcompat.widget.wps.java.awt.Rectangle;

/* JADX INFO: loaded from: classes.dex */
public abstract class t implements androidx.appcompat.widget.wps.java.awt.b, Cloneable {
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public boolean contains(Point2D point2D) {
        return contains(point2D.getX(), point2D.getY());
    }

    public boolean contains(Rectangle2D rectangle2D) {
        return contains(rectangle2D.getX(), rectangle2D.getY(), rectangle2D.getWidth(), rectangle2D.getHeight());
    }

    public Rectangle getBounds() {
        double width = getWidth();
        double height = getHeight();
        if (width < 0.0d || height < 0.0d) {
            return new Rectangle();
        }
        double x = getX();
        double y7 = getY();
        double dFloor = Math.floor(x);
        double dFloor2 = Math.floor(y7);
        return new Rectangle((int) dFloor, (int) dFloor2, (int) (Math.ceil(x + width) - dFloor), (int) (Math.ceil(y7 + height) - dFloor2));
    }

    public double getCenterX() {
        return (getWidth() / 2.0d) + getX();
    }

    public double getCenterY() {
        return (getHeight() / 2.0d) + getY();
    }

    public Rectangle2D getFrame() {
        return new Rectangle2D.Double(getX(), getY(), getWidth(), getHeight());
    }

    public abstract double getHeight();

    public double getMaxX() {
        return getWidth() + getX();
    }

    public double getMaxY() {
        return getHeight() + getY();
    }

    public double getMinX() {
        return getX();
    }

    public double getMinY() {
        return getY();
    }

    public q getPathIterator(AffineTransform affineTransform, double d) {
        return new k(getPathIterator(affineTransform), d);
    }

    public abstract double getWidth();

    public abstract double getX();

    public abstract double getY();

    public boolean intersects(Rectangle2D rectangle2D) {
        return intersects(rectangle2D.getX(), rectangle2D.getY(), rectangle2D.getWidth(), rectangle2D.getHeight());
    }

    public abstract boolean isEmpty();

    public abstract void setFrame(double d, double d10, double d11, double d12);

    public void setFrame(Point2D point2D, h hVar) {
        setFrame(point2D.getX(), point2D.getY(), hVar.getWidth(), hVar.getHeight());
    }

    public void setFrame(Rectangle2D rectangle2D) {
        setFrame(rectangle2D.getX(), rectangle2D.getY(), rectangle2D.getWidth(), rectangle2D.getHeight());
    }

    public void setFrameFromCenter(double d, double d10, double d11, double d12) {
        double dAbs = Math.abs(d11 - d);
        double dAbs2 = Math.abs(d12 - d10);
        setFrame(d - dAbs, d10 - dAbs2, dAbs * 2.0d, dAbs2 * 2.0d);
    }

    public void setFrameFromCenter(Point2D point2D, Point2D point2D2) {
        setFrameFromCenter(point2D.getX(), point2D.getY(), point2D2.getX(), point2D2.getY());
    }

    public void setFrameFromDiagonal(double d, double d10, double d11, double d12) {
        double d13;
        double d14;
        double d15;
        double d16;
        if (d11 < d) {
            d14 = d;
            d13 = d11;
        } else {
            d13 = d;
            d14 = d11;
        }
        if (d12 < d10) {
            d16 = d10;
            d15 = d12;
        } else {
            d15 = d10;
            d16 = d12;
        }
        double d17 = d16 - d15;
        setFrame(d13, d15, d14 - d13, d17);
    }

    public void setFrameFromDiagonal(Point2D point2D, Point2D point2D2) {
        setFrameFromDiagonal(point2D.getX(), point2D.getY(), point2D2.getX(), point2D2.getY());
    }
}
