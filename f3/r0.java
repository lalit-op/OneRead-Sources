package f3;

import android.graphics.Matrix;
import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Color;
import androidx.appcompat.widget.wps.java.awt.geom.AffineTransform;
import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10963c;
    public final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(int i10) {
        super(27);
        this.f10963c = i10;
        if (i10 == 1) {
            super(25);
        } else if (i10 != 2) {
        } else {
            super(35);
        }
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        int i10 = this.f10963c;
        Object obj = this.d;
        switch (i10) {
            case 0:
                GeneralPath generalPath = new GeneralPath(dVar.f10548n);
                Point point = (Point) obj;
                generalPath.moveTo(point.x, point.y);
                dVar.f10536a = generalPath;
                break;
            case 1:
                break;
            default:
                if (dVar.f10554u == null) {
                    dVar.i(dVar.f10541g);
                    Matrix matrix = new Matrix();
                    matrix.setValues(e3.d.c((AffineTransform) obj));
                    dVar.f10541g.concat(matrix);
                } else {
                    dVar.f10555v = (AffineTransform) obj;
                }
                break;
        }
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        switch (this.f10963c) {
            case 0:
                return new r0(cVar.G());
            case 1:
                return new r0(cVar.D());
            default:
                return new r0(cVar.R());
        }
    }

    @Override // e3.e
    public final String toString() {
        int i10 = this.f10963c;
        Object obj = this.d;
        switch (i10) {
            case 0:
                return super.toString() + "\n  point: " + ((Point) obj);
            case 1:
                return super.toString() + "\n  color: " + ((Color) obj);
            default:
                return super.toString() + "\n  transform: " + ((AffineTransform) obj);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r0(Point point) {
        this(0);
        this.f10963c = 0;
        this.d = point;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r0(Color color) {
        this(1);
        this.f10963c = 1;
        this.d = color;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r0(AffineTransform affineTransform) {
        this(2);
        this.f10963c = 2;
        this.d = affineTransform;
    }
}
