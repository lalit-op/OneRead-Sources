package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends w {
    public u0() {
        super(85, null, 0, null, 1);
    }

    public u0(Rectangle rectangle, int i10, Point[] pointArr) {
        super(85, rectangle, i10, pointArr, 1);
    }

    @Override // f3.w, e3.e
    public final e3.e c(e3.c cVar, int i10) throws EOFException {
        Rectangle rectangleM = cVar.M();
        int iM = (int) cVar.m();
        return new u0(rectangleM, iM, cVar.J(iM));
    }
}
