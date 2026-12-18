package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class d1 extends w {
    public d1() {
        super(86, null, 0, null, 0);
    }

    public d1(Rectangle rectangle, int i10, Point[] pointArr) {
        super(86, rectangle, i10, pointArr, 0);
    }

    @Override // f3.w, e3.e
    public final e3.e c(e3.c cVar, int i10) throws EOFException {
        Rectangle rectangleM = cVar.M();
        int iM = (int) cVar.m();
        return new d1(rectangleM, iM, cVar.J(iM));
    }
}
