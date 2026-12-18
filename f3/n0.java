package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Color;
import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10913c;
    public final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(int i10) {
        super(54);
        this.f10913c = i10;
        if (i10 == 1) {
            super(26);
        } else if (i10 != 2) {
        } else {
            super(24);
        }
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        int i10 = this.f10913c;
        Object obj = this.d;
        switch (i10) {
            case 0:
                GeneralPath generalPath = dVar.f10536a;
                if (generalPath == null) {
                    GeneralPath generalPath2 = new GeneralPath(dVar.f10548n);
                    Point point = (Point) obj;
                    generalPath2.moveTo(point.x, point.y);
                    dVar.f10536a = generalPath2;
                } else {
                    Point point2 = (Point) obj;
                    generalPath.lineTo(point2.x, point2.y);
                    dVar.d(dVar.f10541g, generalPath);
                }
                break;
            case 2:
                dVar.f10547m = (Color) obj;
                break;
        }
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        switch (this.f10913c) {
            case 0:
                return new n0(cVar.G(), 0);
            case 1:
                return new n0(cVar.G(), 1);
            default:
                return new n0(cVar.D());
        }
    }

    @Override // e3.e
    public final String toString() {
        int i10 = this.f10913c;
        Object obj = this.d;
        switch (i10) {
            case 0:
                return super.toString() + "\n  point: " + ((Point) obj);
            case 1:
                return super.toString() + "\n  offset: " + ((Point) obj);
            default:
                return super.toString() + "\n  color: " + ((Color) obj);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n0(Point point, int i10) {
        this(0);
        this.f10913c = i10;
        if (i10 != 1) {
            this.d = point;
        } else {
            this(1);
            this.d = point;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n0(Color color) {
        this(2);
        this.f10913c = 2;
        this.d = color;
    }
}
