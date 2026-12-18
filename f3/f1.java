package f3;

import android.graphics.Canvas;
import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public class f1 extends h {
    public f1() {
        super(4, null, 0, null);
    }

    public f1(Rectangle rectangle, int i10, Point[] pointArr) {
        super(4, rectangle, i10, pointArr);
    }

    public f1(Rectangle rectangle, int i10, Point[] pointArr, int i11) {
        super(87, rectangle, i10, pointArr);
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        Point[] pointArr = this.f10872e;
        if (pointArr == null || pointArr.length <= 0) {
            return;
        }
        GeneralPath generalPath = new GeneralPath(dVar.f10548n);
        for (int i10 = 0; i10 < this.d; i10++) {
            Point point = pointArr[i10];
            float f10 = point.x;
            float f11 = point.y;
            if (i10 > 0) {
                generalPath.lineTo(f10, f11);
            } else {
                generalPath.moveTo(f10, f11);
            }
        }
        Canvas canvas = dVar.f10541g;
        if (dVar.a(generalPath)) {
            return;
        }
        dVar.d(canvas, generalPath);
    }

    @Override // e3.e
    public e3.e c(e3.c cVar, int i10) throws EOFException {
        Rectangle rectangleM = cVar.M();
        int iM = (int) cVar.m();
        return new f1(rectangleM, iM, cVar.I(iM));
    }
}
