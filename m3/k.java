package m3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k extends j2.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Paint f14325p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f14326q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public q f14327r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public q f14328s;
    public ArrayList t;

    public k(i2.g gVar) {
        this.f12659a = gVar;
        Paint paint = new Paint();
        this.f14325p = paint;
        paint.setStrokeWidth(2.0f);
        b1.c.b(this.f14325p);
    }

    public static boolean H(q qVar, int i10) {
        if (qVar == null) {
            return false;
        }
        boolean z10 = false;
        for (j2.e eVarL = qVar.f12670m; eVarL != null; eVarL = eVarL.l()) {
            for (j2.e eVarX = eVarL.x(); eVarX != null; eVarX = eVarX.l()) {
                for (j2.e eVarX2 = eVarX.x(); eVarX2 != null; eVarX2 = eVarX2.l()) {
                    if (eVarX2 instanceof f) {
                        f fVar = (f) eVarX2;
                        j2.b bVar = fVar.f14300p;
                        if (bVar != null && bVar.f12685n == 2) {
                            if (bVar != null && bVar.f12685n == 2) {
                                fVar.f14302r = i10;
                            }
                            z10 = true;
                        }
                    }
                }
            }
        }
        return z10;
    }

    @Override // j2.a, j2.e
    public final long C(int i10, int i11, boolean z10) {
        int i12 = i10 - this.f12660b;
        int i13 = i11 - this.f12661c;
        j2.e eVarL = this.f12670m;
        if (eVarL != null && i13 > eVarL.getY()) {
            while (eVarL != null) {
                if (i13 >= eVarL.getY()) {
                    if (i13 < eVarL.getHeight() + eVarL.getY()) {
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

    public final void G(f fVar) {
        if (this.t == null) {
            this.t = new ArrayList();
        }
        this.t.add(fVar);
    }

    public final void I(int i10, int i11, float f10, Canvas canvas) {
        int i12 = ((int) (this.d * f10)) + i10;
        int i13 = ((int) (this.f12662e * f10)) + i11;
        Rect rect = new Rect(i10, i11, i12, i13);
        p1.b bVar = ((l3.e) getDocument()).f13715e;
        if (bVar != null) {
            b1.a.a(canvas, getControl(), this.f14326q, bVar, rect, f10);
        } else {
            this.f14325p.setColor(-1);
            canvas.drawRect(i10, i11, i12 + 1, i13 + 1, this.f14325p);
        }
    }

    public final void J(int i10, int i11, float f10, Canvas canvas) {
        b1.c.b(this.f14325p);
        int i12 = ((int) (this.f12660b * f10)) + i10;
        int i13 = ((int) (this.f12661c * f10)) + i11;
        I(i12, i13, f10, canvas);
        K(i12, i13, f10, canvas);
        q qVar = this.f14327r;
        if (qVar != null) {
            qVar.f12669l = this;
            qVar.s(i12, i13, f10, canvas);
        }
        q qVar2 = this.f14328s;
        if (qVar2 != null) {
            qVar2.f12669l = this;
            qVar2.s(i12, i13, f10, canvas);
        }
        L(canvas, i12, i13, f10, true);
        super.s(i10, i11, f10, canvas);
        L(canvas, i12, i13, f10, false);
    }

    public final void K(int i10, int i11, float f10, Canvas canvas) {
        float f11 = i10;
        float f12 = (this.f12665h * f10) + f11;
        float f13 = i11;
        float f14 = (this.f12663f * f10) + f13;
        this.f14325p.setColor(-7829368);
        float f15 = f12 - 1.0f;
        float f16 = 30;
        float f17 = f14 - f16;
        canvas.drawRect(f15, f17, f12, f14, this.f14325p);
        float f18 = f12 - f16;
        float f19 = f14 - 1.0f;
        canvas.drawRect(f18, f19, f12, f14, this.f14325p);
        float f20 = f11 + ((this.d - this.f12666i) * f10);
        float f21 = f20 + 1.0f;
        canvas.drawRect(f20, f17, f21, f14, this.f14325p);
        float f22 = f20 + f16;
        canvas.drawRect(f20, f19, f22, f14, this.f14325p);
        float f23 = f13 + ((this.f12662e - this.f12664g) * f10);
        float f24 = f23 + f16;
        canvas.drawRect(f15, f23, f12, f24, this.f14325p);
        float f25 = f23 + 1.0f;
        canvas.drawRect(f18, f23, f12, f25, this.f14325p);
        canvas.drawRect(f20, f23, f21, f24, this.f14325p);
        canvas.drawRect(f20, f23, f22, f25, this.f14325p);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007b, code lost:
    
        r5 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L(android.graphics.Canvas r8, int r9, int r10, float r11, boolean r12) {
        /*
            r7 = this;
            java.util.ArrayList r0 = r7.t
            if (r0 == 0) goto L9f
            int r0 = r0.size()
            if (r0 != 0) goto Lc
            goto L9f
        Lc:
            r0 = 6
            r1 = 1
            r2 = 0
            if (r12 == 0) goto L58
            java.util.ArrayList r12 = r7.t
            java.util.Iterator r12 = r12.iterator()
        L17:
            boolean r3 = r12.hasNext()
            if (r3 == 0) goto L9f
            java.lang.Object r3 = r12.next()
            m3.f r3 = (m3.f) r3
            boolean r4 = r3 instanceof m3.n
            if (r4 == 0) goto L43
            r4 = r3
            m3.n r4 = (m3.n) r4
            w1.p r5 = r4.f14331w
            w1.r r6 = r5.B
            if (r6 == 0) goto L38
            short r5 = r6.f17450n
            if (r5 != r0) goto L36
        L34:
            r5 = 1
            goto L3d
        L36:
            r5 = 0
            goto L3d
        L38:
            short r5 = r5.f17448y
            if (r5 != r0) goto L36
            goto L34
        L3d:
            if (r5 == 0) goto L43
            r4.M(r9, r10, r11, r8)
            goto L17
        L43:
            boolean r4 = r3 instanceof m3.i
            if (r4 == 0) goto L17
            m3.i r3 = (m3.i) r3
            w1.p r4 = r3.f14318w
            short r4 = r4.f17448y
            if (r4 != r0) goto L51
            r4 = 1
            goto L52
        L51:
            r4 = 0
        L52:
            if (r4 == 0) goto L17
            r3.M(r9, r10, r11, r8)
            goto L17
        L58:
            java.util.ArrayList r12 = r7.t
            java.util.Iterator r12 = r12.iterator()
        L5e:
            boolean r3 = r12.hasNext()
            if (r3 == 0) goto L9f
            java.lang.Object r3 = r12.next()
            m3.f r3 = (m3.f) r3
            boolean r4 = r3 instanceof m3.n
            if (r4 == 0) goto L8a
            r4 = r3
            m3.n r4 = (m3.n) r4
            w1.p r5 = r4.f14331w
            w1.r r6 = r5.B
            if (r6 == 0) goto L7f
            short r5 = r6.f17450n
            if (r5 != r0) goto L7d
        L7b:
            r5 = 1
            goto L84
        L7d:
            r5 = 0
            goto L84
        L7f:
            short r5 = r5.f17448y
            if (r5 != r0) goto L7d
            goto L7b
        L84:
            if (r5 != 0) goto L8a
            r4.M(r9, r10, r11, r8)
            goto L5e
        L8a:
            boolean r4 = r3 instanceof m3.i
            if (r4 == 0) goto L5e
            m3.i r3 = (m3.i) r3
            w1.p r4 = r3.f14318w
            short r4 = r4.f17448y
            if (r4 != r0) goto L98
            r4 = 1
            goto L99
        L98:
            r4 = 0
        L99:
            if (r4 != 0) goto L5e
            r3.M(r9, r10, r11, r8)
            goto L5e
        L9f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.k.L(android.graphics.Canvas, int, int, float, boolean):void");
    }

    @Override // j2.a, j2.e
    public final void dispose() {
        super.dispose();
        q qVar = this.f14327r;
        if (qVar != null) {
            qVar.dispose();
            this.f14327r = null;
        }
        q qVar2 = this.f14328s;
        if (qVar2 != null) {
            qVar2.dispose();
            this.f14328s = null;
        }
        ArrayList arrayList = this.t;
        if (arrayList != null) {
            arrayList.clear();
            this.t = null;
        }
        this.f14325p = null;
    }

    @Override // j2.e
    public final short getType() {
        return (short) 4;
    }

    @Override // j2.a, j2.e
    public final void s(int i10, int i11, float f10, Canvas canvas) {
        b1.c.b(this.f14325p);
        canvas.save();
        int i12 = ((int) (this.f12660b * f10)) + i10;
        int i13 = ((int) (this.f12661c * f10)) + i11;
        float f11 = i12;
        float f12 = i13;
        canvas.clipRect(f11, f12, (this.d * f10) + f11, (this.f12662e * f10) + f12);
        I(i12, i13, f10, canvas);
        canvas.save();
        int i14 = ((int) (this.d * f10)) + i12;
        int i15 = ((int) (this.f12662e * f10)) + i13;
        canvas.clipRect(i12, i13, i14 + 5, i15 + 5);
        this.f14325p.setColor(-16777216);
        float f13 = i14;
        canvas.drawLine(f11, f12, f13, f12, this.f14325p);
        float f14 = i15;
        canvas.drawLine(f11, f12, f11, f14, this.f14325p);
        canvas.drawLine(f13, f12, f13, f14, this.f14325p);
        canvas.drawLine(f11, f14, f13, f14, this.f14325p);
        canvas.restore();
        K(i12, i13, f10, canvas);
        q qVar = this.f14327r;
        if (qVar != null) {
            qVar.f12669l = this;
            qVar.s(i12, i13, f10, canvas);
        }
        q qVar2 = this.f14328s;
        if (qVar2 != null) {
            qVar2.f12669l = this;
            qVar2.s(i12, i13, f10, canvas);
        }
        L(canvas, i12, i13, f10, true);
        super.s(i10, i11, f10, canvas);
        L(canvas, i12, i13, f10, false);
        canvas.restore();
    }

    @Override // j2.a, j2.e
    public final j2.e v(long j10, int i10, boolean z10) {
        j2.e eVarL = this.f12670m;
        while (eVarL != null && !eVarL.B(j10, z10)) {
            eVarL = eVarL.l();
        }
        return (eVarL == null || eVarL.getType() == i10 || eVarL.getType() == 9) ? eVarL : eVarL.v(j10, i10, z10);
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
