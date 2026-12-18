package f3;

import android.graphics.Point;

/* JADX INFO: loaded from: classes.dex */
public final class w1 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Point f10985c;

    public w1() {
        super(10);
    }

    public w1(Point point) {
        this();
        this.f10985c = point;
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        Point point = this.f10985c;
        if (point != null) {
            dVar.f10541g.translate(-point.x, -point.y);
        }
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        return new w1(cVar.G());
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  point: " + this.f10985c;
    }
}
