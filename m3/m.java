package m3;

import android.graphics.Rect;
import androidx.appcompat.widget.wps.java.awt.Rectangle;

/* JADX INFO: loaded from: classes.dex */
public final class m extends j2.a {
    public m(i2.g gVar) {
        this.f12659a = gVar;
    }

    @Override // j2.a, j2.e
    public final long C(int i10, int i11, boolean z10) {
        int i12 = i10 - this.f12660b;
        int i13 = i11 - this.f12661c;
        j2.e eVarL = this.f12670m;
        if (eVarL != null && i13 > eVarL.getY()) {
            while (eVarL != null) {
                if (i13 >= eVarL.getY()) {
                    if (i13 < eVarL.a((byte) 1) + eVarL.getY() && i12 >= eVarL.getX()) {
                        if (i12 <= eVarL.a((byte) 0) + eVarL.getX()) {
                            break;
                        }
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
    public final void dispose() {
        super.dispose();
    }

    @Override // j2.a, j2.e
    public final boolean f(Rect rect, int i10, int i11, float f10) {
        return true;
    }

    @Override // j2.e
    public final short getType() {
        return (short) 10;
    }

    @Override // j2.a, j2.e
    public final Rectangle z(long j10, Rectangle rectangle, boolean z10) {
        j2.e eVarV = v(j10, 11, z10);
        if (eVarV != null) {
            eVarV.z(j10, rectangle, z10);
        }
        rectangle.x += this.f12660b;
        rectangle.f2535y += this.f12661c;
        return rectangle;
    }
}
