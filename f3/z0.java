package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class z0 extends f {
    public z0() {
        super(91, null, null, null);
    }

    public z0(Rectangle rectangle, int[] iArr, Point[][] pointArr) {
        super(91, rectangle, iArr, pointArr);
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) throws EOFException {
        Rectangle rectangleM = cVar.M();
        int iM = (int) cVar.m();
        cVar.m();
        int[] iArr = new int[iM];
        Point[][] pointArr = new Point[iM][];
        for (int i11 = 0; i11 < iM; i11++) {
            int iM2 = (int) cVar.m();
            iArr[i11] = iM2;
            pointArr[i11] = new Point[iM2];
        }
        for (int i12 = 0; i12 < iM; i12++) {
            pointArr[i12] = cVar.J(iArr[i12]);
        }
        return new z0(rectangleM, iArr, pointArr);
    }
}
