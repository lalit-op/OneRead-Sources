package m3;

import android.graphics.Canvas;
import androidx.appcompat.widget.wps.java.awt.Rectangle;

/* JADX INFO: loaded from: classes.dex */
public final class c extends j2.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f14291p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f14292q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public short f14293r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f14294s = -1;

    public c(i2.g gVar) {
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

    public final boolean G() {
        j2.e eVar = this.f12672o;
        if (eVar == null) {
            return true;
        }
        c cVar = (c) eVar;
        if (this.f14292q) {
            return cVar.G();
        }
        if (cVar.f12667j == 0 && cVar.f12668k == 0) {
            return cVar.G();
        }
        return false;
    }

    @Override // j2.a, j2.e
    public final void dispose() {
        super.dispose();
    }

    @Override // j2.e
    public final short getType() {
        return (short) 11;
    }

    @Override // j2.a, j2.e
    public final void s(int i10, int i11, float f10, Canvas canvas) {
        super.s(i10, i11, f10, canvas);
    }

    @Override // j2.a, j2.e
    public final Rectangle z(long j10, Rectangle rectangle, boolean z10) {
        j2.e eVarV = v(j10, 6, z10);
        if (eVarV != null) {
            eVarV.z(j10, rectangle, z10);
        }
        rectangle.x = this.f12660b + this.f12665h + rectangle.x;
        rectangle.f2535y = this.f12661c + this.f12663f + rectangle.f2535y;
        return rectangle;
    }
}
