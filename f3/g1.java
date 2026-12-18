package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class g1 extends h1 {
    public g1() {
        super(null, 0, null, 0);
    }

    public g1(Rectangle rectangle, int i10, Point[] pointArr) {
        super(rectangle, i10, pointArr, 0);
    }

    @Override // f3.h1, e3.e
    public final e3.e c(e3.c cVar, int i10) throws EOFException {
        Rectangle rectangleM = cVar.M();
        int iM = (int) cVar.m();
        return new g1(rectangleM, iM, cVar.J(iM));
    }
}
