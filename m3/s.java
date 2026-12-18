package m3;

import android.graphics.Canvas;
import androidx.appcompat.widget.wps.java.awt.Rectangle;

/* JADX INFO: loaded from: classes.dex */
public final class s extends j2.a implements j2.d {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final o f14354w = new o();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f14355p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i2.f f14356q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public g2.d f14359u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f14360v;
    public j2.c t = new j2.c();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j2.g f14358s = new j2.g();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public j2.f f14357r = new j2.f();

    public s(g2.d dVar, i2.f fVar, int i10) {
        this.f14356q = fVar;
        this.f14359u = dVar;
    }

    @Override // j2.a, j2.e
    public final long C(int i10, int i11, boolean z10) {
        int i12 = i10 - this.f12660b;
        int i13 = i11 - this.f12661c;
        j2.e eVarL = this.f12670m;
        while (eVarL != null) {
            if (i13 >= eVarL.getY()) {
                if (i13 < eVarL.a((byte) 1) + eVarL.getY()) {
                    break;
                }
            }
            eVarL = eVarL.l();
        }
        if (eVarL != null) {
            return eVarL.C(i12, i13, z10);
        }
        return -1L;
    }

    @Override // j2.a, j2.e
    public final void dispose() {
        super.dispose();
        this.f14356q = null;
        this.f14359u = null;
        this.f14357r = null;
        this.f14358s = null;
        this.t = null;
    }

    @Override // j2.a, j2.e
    public final androidx.appcompat.widget.wps.system.g getControl() {
        return this.f14359u.getControl();
    }

    @Override // j2.a, j2.e
    public final i2.f getDocument() {
        return this.f14356q;
    }

    @Override // j2.e
    public final short getType() {
        return (short) 3;
    }

    @Override // j2.d
    public final void i() {
    }

    @Override // j2.d
    public final j2.k j() {
        return null;
    }

    @Override // j2.a, j2.e
    public final g2.d k() {
        return this.f14359u;
    }

    @Override // j2.d
    public final boolean o() {
        return false;
    }

    @Override // j2.a, j2.e
    public final void s(int i10, int i11, float f10, Canvas canvas) {
        canvas.save();
        float f11 = i10;
        float f12 = i11;
        j2.f fVar = this.f14357r;
        canvas.clipRect(f11, f12, (fVar.f12687a * f10) + f11, ((fVar.f12688b - fVar.d) * f10) + f12);
        super.s(i10, i11, f10, canvas);
        canvas.restore();
    }

    @Override // j2.a, j2.e
    public final Rectangle z(long j10, Rectangle rectangle, boolean z10) {
        j2.e eVarV = v(j10, 5, z10);
        if (eVarV != null) {
            eVarV.z(j10, rectangle, z10);
        }
        rectangle.x += this.f12660b;
        rectangle.f2535y += this.f12661c;
        return rectangle;
    }
}
