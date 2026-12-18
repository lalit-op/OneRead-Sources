package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;

/* JADX INFO: loaded from: classes.dex */
public final class k extends b {
    public k() {
        super(45, null, null, null);
    }

    public k(Rectangle rectangle, Point point, Point point2) {
        super(45, rectangle, point, point2);
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        dVar.e(e(dVar, 0));
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        return new k(cVar.M(), cVar.G(), cVar.G());
    }
}
