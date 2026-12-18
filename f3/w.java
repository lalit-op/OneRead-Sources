package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public class w extends h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10984f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(int i10) {
        super(3, null, 0, null);
        this.f10984f = i10;
        if (i10 != 1) {
        } else {
            super(2, null, 0, null);
        }
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        int i10 = this.f10984f;
        Point[] pointArr = this.f10872e;
        int i11 = 1;
        switch (i10) {
            case 0:
                if (pointArr.length > 1) {
                    GeneralPath generalPath = new GeneralPath(dVar.f10548n);
                    Point point = pointArr[0];
                    generalPath.moveTo(point.x, point.y);
                    while (i11 < pointArr.length) {
                        Point point2 = pointArr[i11];
                        generalPath.lineTo(point2.x, point2.y);
                        i11++;
                    }
                    generalPath.closePath();
                    dVar.e(generalPath);
                }
                break;
            default:
                if (pointArr != null && pointArr.length > 0) {
                    GeneralPath generalPath2 = new GeneralPath(dVar.f10548n);
                    Point point3 = pointArr[0];
                    generalPath2.moveTo(point3.x, point3.y);
                    while (i11 < this.d) {
                        Point point4 = pointArr[i11];
                        Point point5 = pointArr[i11 + 1];
                        Point point6 = pointArr[i11 + 2];
                        if (i11 > 0) {
                            generalPath2.curveTo(point4.x, point4.y, point5.x, point5.y, point6.x, point6.y);
                        }
                        i11 += 3;
                    }
                    dVar.e(generalPath2);
                    break;
                }
                break;
        }
    }

    @Override // e3.e
    public e3.e c(e3.c cVar, int i10) throws EOFException {
        switch (this.f10984f) {
            case 0:
                Rectangle rectangleM = cVar.M();
                int iM = (int) cVar.m();
                return new w(rectangleM, iM, cVar.I(iM), 0);
            default:
                Rectangle rectangleM2 = cVar.M();
                int iM2 = (int) cVar.m();
                return new w(rectangleM2, iM2, cVar.I(iM2), 1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(int i10, Rectangle rectangle, int i11, Point[] pointArr, int i12) {
        super(i10, rectangle, i11, pointArr);
        this.f10984f = i12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Rectangle rectangle, int i10, Point[] pointArr, int i11) {
        super(3, rectangle, i10, pointArr);
        this.f10984f = i11;
        if (i11 != 1) {
        } else {
            super(2, rectangle, i10, pointArr);
        }
    }
}
