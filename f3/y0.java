package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rectangle f10990c;
    public final Point[] d;

    public y0() {
        super(56);
    }

    public y0(Rectangle rectangle, Point[] pointArr) {
        this();
        this.f10990c = rectangle;
        this.d = pointArr;
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) throws EOFException {
        Rectangle rectangleM = cVar.M();
        int iM = (int) cVar.m();
        Point[] pointArrI = cVar.I(iM);
        cVar.u(iM);
        return new y0(rectangleM, pointArrI);
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  bounds: " + this.f10990c + "\n  #points: " + this.d.length;
    }
}
