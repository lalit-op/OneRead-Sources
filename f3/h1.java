package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public class h1 extends h {
    public h1() {
        super(6, null, 0, null);
    }

    public h1(Rectangle rectangle, int i10, Point[] pointArr) {
        super(6, rectangle, i10, pointArr);
    }

    public h1(Rectangle rectangle, int i10, Point[] pointArr, int i11) {
        super(89, rectangle, i10, pointArr);
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        GeneralPath generalPath = dVar.f10536a;
        Point[] pointArr = this.f10872e;
        if (pointArr != null) {
            for (int i10 = 0; i10 < this.d; i10++) {
                Point point = pointArr[i10];
                generalPath.lineTo(point.x, point.y);
            }
        }
    }

    @Override // e3.e
    public e3.e c(e3.c cVar, int i10) throws EOFException {
        Rectangle rectangleM = cVar.M();
        int iM = (int) cVar.m();
        return new h1(rectangleM, iM, cVar.I(iM));
    }
}
