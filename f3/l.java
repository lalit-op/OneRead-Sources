package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;

/* JADX INFO: loaded from: classes.dex */
public final class l extends b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10895f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(int i10) {
        super(55, null, null, null);
        this.f10895f = i10;
        if (i10 != 1) {
        } else {
            super(46, null, null, null);
        }
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        switch (this.f10895f) {
            case 0:
                dVar.f10536a.append((androidx.appcompat.widget.wps.java.awt.b) e(dVar, 0), true);
                break;
            default:
                dVar.e(e(dVar, 1));
                break;
        }
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        switch (this.f10895f) {
            case 0:
                return new l(cVar.M(), cVar.G(), cVar.G(), 0);
            default:
                return new l(cVar.M(), cVar.G(), cVar.G(), 1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Rectangle rectangle, Point point, Point point2, int i10) {
        super(55, rectangle, point, point2);
        this.f10895f = i10;
        if (i10 != 1) {
        } else {
            super(46, rectangle, point, point2);
        }
    }
}
