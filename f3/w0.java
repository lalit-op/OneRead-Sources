package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public class w0 extends h {
    public w0() {
        super(5, null, 0, null);
    }

    public w0(Rectangle rectangle, int i10, Point[] pointArr) {
        super(5, rectangle, i10, pointArr);
    }

    public w0(Rectangle rectangle, int i10, Point[] pointArr, int i11) {
        super(88, rectangle, i10, pointArr);
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        GeneralPath generalPath = dVar.f10536a;
        Point[] pointArr = this.f10872e;
        if (pointArr == null || pointArr.length <= 0) {
            return;
        }
        for (int i10 = 0; i10 < this.d; i10 += 3) {
            Point point = pointArr[i10];
            Point point2 = pointArr[i10 + 1];
            Point point3 = pointArr[i10 + 2];
            generalPath.curveTo(point.x, point.y, point2.x, point2.y, point3.x, point3.y);
        }
    }

    @Override // e3.e
    public e3.e c(e3.c cVar, int i10) throws EOFException {
        Rectangle rectangleM = cVar.M();
        int iM = (int) cVar.m();
        return new w0(rectangleM, iM, cVar.I(iM));
    }
}
