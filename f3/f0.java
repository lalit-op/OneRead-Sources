package f3;

import androidx.appcompat.widget.wps.java.awt.Rectangle;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends c {
    public final t1.b d;

    public f0() {
        super(75, 5);
    }

    public f0(int i10, t1.b bVar) {
        super(75, i10);
        this.d = bVar;
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        Rectangle rectangle;
        t1.b bVar = this.d;
        if (bVar == null || (rectangle = (Rectangle) bVar.f16148b) == null) {
            return;
        }
        d(dVar, rectangle);
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        return new f0((int) cVar.m(), ((int) cVar.m()) > 8 ? new t1.b(cVar) : null);
    }
}
