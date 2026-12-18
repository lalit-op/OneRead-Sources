package f3;

import androidx.appcompat.widget.wps.java.awt.Dimension;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.geom.RoundRectangle2D;

/* JADX INFO: loaded from: classes.dex */
public final class j1 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rectangle f10891c;
    public final Dimension d;

    public j1() {
        super(44);
    }

    public j1(Rectangle rectangle, Dimension dimension) {
        this();
        this.f10891c = rectangle;
        this.d = dimension;
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        Rectangle rectangle = this.f10891c;
        double d = rectangle.x;
        double width = rectangle.getWidth();
        double height = rectangle.getHeight();
        Dimension dimension = this.d;
        dVar.e(new RoundRectangle2D.Double(d, d, width, height, dimension.getWidth(), dimension.getHeight()));
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        return new j1(cVar.M(), cVar.N());
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  bounds: " + this.f10891c + "\n  corner: " + this.d;
    }
}
