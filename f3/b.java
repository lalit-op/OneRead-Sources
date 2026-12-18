package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.geom.Arc2D;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rectangle f10840c;
    public final Point d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Point f10841e;

    public b(int i10, Rectangle rectangle, Point point, Point point2) {
        super(i10);
        this.f10840c = rectangle;
        this.d = point;
        this.f10841e = point2;
    }

    public final double d(Point point) {
        Rectangle rectangle = this.f10840c;
        double width = (rectangle.getWidth() / 2.0d) + rectangle.getX();
        double height = (rectangle.getHeight() / 2.0d) + rectangle.getY();
        double d = point.x;
        double d10 = point.y;
        if (d > width) {
            double dAtan = (Math.atan(Math.abs(d10 - height) / (d - width)) / 3.141592653589793d) * 180.0d;
            return d10 > height ? 360.0d - dAtan : dAtan;
        }
        if (d == width) {
            return d10 < height ? 90.0d : 270.0d;
        }
        double dAtan2 = (Math.atan(Math.abs(d10 - height) / (width - d)) / 3.141592653589793d) * 180.0d;
        return d10 < height ? 180.0d - dAtan2 : dAtan2 + 180.0d;
    }

    public final Arc2D.Double e(e3.d dVar, int i10) {
        double d;
        double d10;
        int i11 = dVar.x;
        Point point = this.f10841e;
        Point point2 = this.d;
        if (i11 == 2) {
            d = d(point);
            d10 = d(point2);
        } else {
            d = d(point2);
            d10 = d(point);
        }
        double d11 = d;
        double d12 = d10 > d11 ? d10 - d11 : 360.0d - (d11 - d10);
        Rectangle rectangle = this.f10840c;
        return new Arc2D.Double(rectangle.getX(), rectangle.getY(), rectangle.getWidth(), rectangle.getHeight(), d11, d12, i10);
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  bounds: " + this.f10840c + "\n  start: " + this.d + "\n  end: " + this.f10841e;
    }
}
