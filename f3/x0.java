package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class x0 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rectangle f10987c;
    public final Point[] d;

    public x0() {
        super(92);
    }

    public x0(Rectangle rectangle, Point[] pointArr) {
        this();
        this.f10987c = rectangle;
        this.d = pointArr;
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) throws EOFException {
        Rectangle rectangleM = cVar.M();
        int iM = (int) cVar.m();
        Point[] pointArrJ = cVar.J(iM);
        cVar.u(iM);
        return new x0(rectangleM, pointArrJ);
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  bounds: " + this.f10987c + "\n  #points: " + this.d.length;
    }
}
