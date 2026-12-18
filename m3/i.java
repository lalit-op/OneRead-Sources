package m3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public final class i extends f {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public j2.f f14317v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public w1.p f14318w;
    public final Rect x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f14319y;

    public i() {
        this.x = new Rect();
    }

    public i(i2.g gVar, i2.g gVar2, w1.p pVar) {
        super(gVar, gVar2);
        this.x = new Rect();
        this.f14318w = pVar;
    }

    @Override // m3.f, j2.a, j2.e
    public final long C(int i10, int i11, boolean z10) {
        return this.f12667j;
    }

    @Override // m3.f
    public final int G(j2.c cVar, j2.f fVar, int i10, int i11) {
        int i12;
        short s10;
        this.f14317v = fVar;
        this.f14319y = cVar.f12686a == 1 || !((s10 = this.f14318w.f17448y) == 3 || s10 == 6);
        w1.p pVar = this.f14318w;
        pVar.getClass();
        if (pVar instanceof t) {
            this.f14319y = false;
        } else {
            long j10 = (this.f12667j + 1) & (-1152921504606846976L);
            if (j10 == 1152921504606846976L || j10 == 2305843009213693952L) {
                this.f14319y = true;
            }
        }
        Rectangle bounds = this.f14318w.getBounds();
        if (this.f14319y) {
            i12 = bounds.width;
            int i13 = bounds.height;
            this.d = i12;
            this.f12662e = i13;
        } else {
            w1.p pVar2 = this.f14318w;
            pVar2.getClass();
            if (!(pVar2 instanceof t)) {
                a0.a.I(this, this.f14318w, fVar);
            }
            i12 = 0;
        }
        this.f12668k = this.f12667j + 1;
        return (!(((i11 >>> 0) & 1) == 1) && i12 > i10) ? 1 : 0;
    }

    @Override // m3.f
    public final int H() {
        w1.p pVar = this.f14318w;
        pVar.getClass();
        if ((pVar instanceof t) || !this.f14319y) {
            return 0;
        }
        return (int) ((w1.s) this.f14318w).C.d.getHeight();
    }

    @Override // m3.f
    public final float K() {
        w1.p pVar = this.f14318w;
        pVar.getClass();
        if (pVar instanceof t) {
            return this.f14318w.getBounds().width;
        }
        if (this.f14319y) {
            return (int) ((w1.s) this.f14318w).C.d.getWidth();
        }
        return 0.0f;
    }

    @Override // m3.f
    public final void L(i2.g gVar, i2.g gVar2) {
        this.f12659a = gVar;
        Paint paint = new Paint();
        this.f14301q = paint;
        paint.setFlags(1);
        this.f14301q.setTextSize(20.0f);
        b1.c.b(this.f14301q);
    }

    public final synchronized void M(int i10, int i11, float f10, Canvas canvas) {
        v1.b bVar;
        Rectangle bounds = this.f14318w.getBounds();
        androidx.appcompat.widget.wps.system.g control = getControl();
        float f11 = i10;
        int iRound = Math.round((this.f12660b * f10) + f11);
        float f12 = i11;
        int iRound2 = Math.round((this.f12661c * f10) + f12);
        double d = f10;
        this.x.set(iRound, iRound2, (int) Math.round((bounds.getWidth() * d) + ((double) ((this.f12660b * f10) + f11))), (int) Math.round((bounds.getHeight() * d) + ((double) ((this.f12661c * f10) + f12))));
        w1.p pVar = this.f14318w;
        pVar.getClass();
        if (pVar instanceof t) {
            j2.f fVar = this.f14317v;
            int i12 = fVar.f12687a;
            int i13 = fVar.f12690e;
            int i14 = (i12 - i13) - fVar.f12691f;
            int i15 = fVar.f12688b;
            int i16 = fVar.f12689c;
            float f13 = (((i14 / 2.0f) + i13) * f10) + f11;
            float f14 = (((((i15 - i16) - fVar.d) / 2.0f) + i16) * f10) + f12;
            int iRound3 = Math.round(f13 - ((bounds.width * f10) / 2.0f));
            int iRound4 = Math.round(f14 - ((bounds.height * f10) / 2.0f));
            u1.c cVar = u1.c.f16393c;
            int iJ = J();
            u1.a aVarI = control == null ? null : control.c().g().i(((t) this.f14318w).H);
            float f15 = iRound3;
            float f16 = iRound4;
            float fRound = Math.round(bounds.getWidth() * d);
            float fRound2 = Math.round(bounds.getHeight() * d);
            t tVar = (t) this.f14318w;
            if (tVar.C == 1) {
                if (tVar.J == null) {
                    v1.b bVar2 = new v1.b();
                    tVar.J = bVar2;
                    bVar2.f16811g = Integer.valueOf(Math.round(tVar.K * 255.0f));
                    tVar.J.d = Float.valueOf(Math.round(tVar.I * 255.0f));
                }
                bVar = tVar.J;
            } else {
                bVar = null;
            }
            cVar.e(canvas, control, iJ, aVarI, f15, f16, f10, fRound, fRound2, bVar);
        } else {
            b1.a.d(canvas, control, J(), ((w1.s) this.f14318w).C, this.x, f10);
            u1.c.f16393c.e(canvas, control, J(), ((w1.s) this.f14318w).C.n(getControl()), iRound, iRound2, f10, Math.round(bounds.getWidth() * d), Math.round(bounds.getHeight() * d), ((w1.s) this.f14318w).C.f17420l);
        }
    }

    @Override // m3.f, j2.a, j2.e
    public final void dispose() {
        super.dispose();
        this.f14318w = null;
    }

    @Override // m3.f, j2.e
    public final short getType() {
        return (short) 8;
    }

    @Override // m3.f, j2.a, j2.e
    public final synchronized void s(int i10, int i11, float f10, Canvas canvas) {
        if (this.f14319y) {
            androidx.appcompat.widget.wps.system.g control = getControl();
            float f11 = i10;
            int iRound = Math.round((this.f12660b * f10) + f11);
            float f12 = i11;
            int iRound2 = Math.round((this.f12661c * f10) + f12);
            this.x.set(iRound, iRound2, Math.round((this.d * f10) + (this.f12660b * f10) + f11), Math.round((this.f12662e * f10) + (this.f12661c * f10) + f12));
            w1.p pVar = this.f14318w;
            pVar.getClass();
            if (!(pVar instanceof t)) {
                b1.a.d(canvas, control, J(), ((w1.s) this.f14318w).C, this.x, f10);
                u1.c.f16393c.e(canvas, control, J(), ((w1.s) this.f14318w).C.n(getControl()), iRound, iRound2, f10, this.d * f10, this.f12662e * f10, ((w1.s) this.f14318w).C.f17420l);
            }
        }
    }

    @Override // m3.f, j2.a, j2.e
    public final Rectangle z(long j10, Rectangle rectangle, boolean z10) {
        rectangle.x += this.f12660b;
        rectangle.f2535y += this.f12661c;
        return rectangle;
    }
}
