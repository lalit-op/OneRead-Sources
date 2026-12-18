package m3;

import android.graphics.Canvas;
import androidx.appcompat.widget.wps.java.awt.Rectangle;

/* JADX INFO: loaded from: classes.dex */
public class l extends j2.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a f14329p;

    public l(i2.g gVar) {
        this.f12659a = gVar;
    }

    @Override // j2.a, j2.e
    public long C(int i10, int i11, boolean z10) {
        if (this.f12670m == null) {
            getDocument();
        }
        int i12 = i10 - this.f12660b;
        int i13 = i11 - this.f12661c;
        j2.e eVarL = this.f12670m;
        if (eVarL != null && i13 > eVarL.getY()) {
            while (eVarL != null) {
                if (i13 >= eVarL.getY()) {
                    if (i13 < eVarL.a((byte) 1) + eVarL.getY()) {
                        break;
                    }
                }
                eVarL = eVarL.l();
            }
        }
        if (eVarL == null) {
            eVarL = this.f12670m;
        }
        if (eVarL != null) {
            return eVarL.C(i12, i13, z10);
        }
        return -1L;
    }

    @Override // j2.a, j2.e
    public void dispose() {
        super.dispose();
        a aVar = this.f14329p;
        if (aVar != null) {
            aVar.dispose();
            this.f14329p = null;
        }
    }

    @Override // j2.e
    public short getType() {
        return (short) 5;
    }

    @Override // j2.a, j2.e
    public void s(int i10, int i11, float f10, Canvas canvas) {
        if (this.f12670m == null) {
            getDocument();
        }
        int i12 = ((int) (this.f12660b * f10)) + i10;
        int i13 = ((int) (this.f12661c * f10)) + i11;
        a aVar = this.f14329p;
        if (aVar != null) {
            aVar.s(i12, i13, f10, canvas);
        }
        super.s(i10, i11, f10, canvas);
    }

    @Override // j2.a, j2.e
    public Rectangle z(long j10, Rectangle rectangle, boolean z10) {
        if (this.f12670m == null) {
            getDocument();
        }
        j2.e eVarV = v(j10, 6, z10);
        if (eVarV != null) {
            eVarV.z(j10, rectangle, z10);
        }
        rectangle.x += this.f12660b;
        rectangle.f2535y += this.f12661c;
        return rectangle;
    }
}
