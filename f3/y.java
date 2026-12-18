package f3;

import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.geom.Ellipse2D;

/* JADX INFO: loaded from: classes.dex */
public final class y extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rectangle f10989c;

    public y() {
        super(42);
    }

    public y(Rectangle rectangle) {
        this();
        this.f10989c = rectangle;
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        Rectangle rectangle = this.f10989c;
        dVar.e(new Ellipse2D.Double(rectangle.x, rectangle.f2535y, rectangle.getWidth(), rectangle.getHeight()));
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        return new y(cVar.M());
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  bounds: " + this.f10989c;
    }
}
