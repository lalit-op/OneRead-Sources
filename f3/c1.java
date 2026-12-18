package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends g {
    public c1() {
        super(7, null, null, null);
    }

    public c1(int i10, Rectangle rectangle, int[] iArr, Point[][] pointArr) {
        super(7, rectangle, iArr, pointArr);
        Math.min(i10, iArr.length - 1);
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
            pointArr[i12] = cVar.I(iArr[i12]);
        }
        return new c1(iM - 1, rectangleM, iArr, pointArr);
    }
}
