package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;

/* JADX INFO: loaded from: classes.dex */
public final class z extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11003c;
    public final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(int i10) {
        super(29);
        this.f11003c = i10;
        if (i10 == 1) {
            super(64);
        } else if (i10 != 2) {
        } else {
            super(12);
        }
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        switch (this.f11003c) {
            case 1:
                GeneralPath generalPath = dVar.f10554u;
                if (generalPath != null) {
                    dVar.d(dVar.f10541g, generalPath);
                    dVar.f10554u = null;
                }
                break;
            case 2:
                Point point = (Point) this.d;
                if (point != null) {
                    dVar.f10541g.translate(-point.x, -point.y);
                }
                break;
        }
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        switch (this.f11003c) {
            case 0:
                return new z(cVar.M(), 0);
            case 1:
                return new z(cVar.M(), 1);
            default:
                return new z(cVar.G());
        }
    }

    @Override // e3.e
    public final String toString() {
        int i10 = this.f11003c;
        Object obj = this.d;
        switch (i10) {
            case 0:
                return super.toString() + "\n  bounds: " + ((Rectangle) obj);
            case 1:
                return super.toString() + "\n  bounds: " + ((Rectangle) obj);
            default:
                return super.toString() + "\n  point: " + ((Point) obj);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z(Point point) {
        this(2);
        this.f11003c = 2;
        this.d = point;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z(Rectangle rectangle, int i10) {
        this(0);
        this.f11003c = i10;
        if (i10 != 1) {
            this.d = rectangle;
        } else {
            this(1);
            this.d = rectangle;
        }
    }
}
