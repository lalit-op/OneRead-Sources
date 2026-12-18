package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Dimension;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;

/* JADX INFO: loaded from: classes.dex */
public final class r1 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10964c;
    public final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(int i10) {
        super(13);
        this.f10964c = i10;
        if (i10 == 1) {
            super(11);
        } else if (i10 != 2) {
        } else {
            super(63);
        }
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        switch (this.f10964c) {
            case 0:
                break;
            case 1:
                dVar.d = (Dimension) this.d;
                dVar.g();
                dVar.i(dVar.f10541g);
                break;
            default:
                GeneralPath generalPath = dVar.f10554u;
                if (generalPath != null) {
                    dVar.f(generalPath);
                    dVar.d(dVar.f10541g, generalPath);
                    dVar.f10554u = null;
                }
                break;
        }
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        switch (this.f10964c) {
            case 0:
                return new r1(cVar.G());
            case 1:
                return new r1(cVar.N());
            default:
                return new r1(cVar.M());
        }
    }

    @Override // e3.e
    public final String toString() {
        int i10 = this.f10964c;
        Object obj = this.d;
        switch (i10) {
            case 0:
                return super.toString() + "\n  point: " + ((Point) obj);
            case 1:
                return super.toString() + "\n  size: " + ((Dimension) obj);
            default:
                return super.toString() + "\n  bounds: " + ((Rectangle) obj);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r1(Point point) {
        this(0);
        this.f10964c = 0;
        this.d = point;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r1(Dimension dimension) {
        this(1);
        this.f10964c = 1;
        this.d = dimension;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r1(Rectangle rectangle) {
        this(2);
        this.f10964c = 2;
        this.d = rectangle;
    }
}
