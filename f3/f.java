package f3;

import android.graphics.Canvas;
import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rectangle f10868c;
    public final int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Point[][] f10869e;

    public f(int i10, Rectangle rectangle, int[] iArr, Point[][] pointArr) {
        super(i10);
        this.f10868c = rectangle;
        this.d = iArr;
        this.f10869e = pointArr;
    }

    @Override // e3.e, f3.j0
    public void a(e3.d dVar) {
        d(dVar, true);
    }

    public final void d(e3.d dVar, boolean z10) {
        GeneralPath generalPath = new GeneralPath(dVar.f10548n);
        int i10 = 0;
        while (true) {
            int[] iArr = this.d;
            if (i10 >= iArr.length) {
                break;
            }
            GeneralPath generalPath2 = new GeneralPath(dVar.f10548n);
            for (int i11 = 0; i11 < iArr[i10]; i11++) {
                Point point = this.f10869e[i10][i11];
                float f10 = point.x;
                float f11 = point.y;
                if (i11 > 0) {
                    generalPath2.lineTo(f10, f11);
                } else {
                    generalPath2.moveTo(f10, f11);
                }
            }
            if (z10) {
                generalPath2.closePath();
            }
            generalPath.append((androidx.appcompat.widget.wps.java.awt.b) generalPath2, false);
            i10++;
        }
        if (z10) {
            dVar.e(generalPath);
            return;
        }
        Canvas canvas = dVar.f10541g;
        if (dVar.a(generalPath)) {
            return;
        }
        dVar.d(canvas, generalPath);
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  bounds: " + this.f10868c + "\n  #polys: " + this.d.length;
    }
}
