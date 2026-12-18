package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rectangle f10871c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Point[] f10872e;

    public h(int i10, Rectangle rectangle, int i11, Point[] pointArr) {
        super(i10);
        this.f10871c = rectangle;
        this.d = i11;
        this.f10872e = pointArr;
    }

    @Override // e3.e
    public final String toString() {
        String strH = super.toString() + "\n  bounds: " + this.f10871c + "\n  #points: " + this.d;
        Point[] pointArr = this.f10872e;
        if (pointArr != null) {
            strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, "\n  points: ");
            for (int i10 = 0; i10 < pointArr.length; i10++) {
                StringBuilder sbK = a.a.k(strH, "[");
                sbK.append(pointArr[i10].x);
                sbK.append(",");
                strH = a.j.j(sbK, pointArr[i10].y, "]");
                if (i10 < pointArr.length - 1) {
                    strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, ", ");
                }
            }
        }
        return strH;
    }
}
