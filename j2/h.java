package j2;

import a.m;
import android.graphics.Canvas;
import android.graphics.Rect;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.DataFormatRecord;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.util.ArrayList;
import m3.l;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a implements d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f12710p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i2.f f12711q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public g2.d f12714u;
    public c t = new c();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public g f12713s = new g();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public f f12712r = new f();

    public h(g2.d dVar, i2.j jVar) {
        this.f12711q = jVar;
        this.f12714u = dVar;
    }

    @Override // j2.a, j2.e
    public final long C(int i10, int i11, boolean z10) {
        int i12 = i10 - this.f12660b;
        int i13 = i11 - this.f12661c;
        e eVarL = this.f12670m;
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

    public final void G() {
        boolean z10;
        m.I(this.f12712r, ((i2.a) this.f12711q.j()).f12266c);
        f fVar = this.f12712r;
        int i10 = fVar.f12690e;
        int i11 = fVar.f12689c;
        this.f12663f = i11;
        this.f12665h = i10;
        int iMax = Math.max(5, ((this.f12710p ? fVar.f12687a : com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER) - i10) - fVar.f12691f);
        int i12 = 0;
        boolean z11 = !this.f12710p || this.f12712r.f12693h == 1;
        int i13 = (((z11 ? 0 : -1) >>> 3) | 1) << 3;
        int i14 = z11 ? i13 | 0 : (~i13) & 0;
        long jE = this.f12711q.e();
        i2.g gVarD = this.f12711q.d(0);
        l lVar = (l) m.y(this.f12714u.getControl(), gVarD, null, 5);
        D(lVar);
        lVar.f12667j = 0L;
        lVar.f12668k = ((i2.a) gVarD).f12265b;
        int iF = this.f12711q.f(jE);
        l lVar2 = lVar;
        long j10 = 0;
        i2.g gVar = gVarD;
        boolean z12 = true;
        int i15 = 1;
        int iMax2 = 0;
        int i16 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        int i17 = 0;
        while (true) {
            if (i16 <= 0 || j10 >= jE) {
                z10 = true;
                iMax2 = iMax2;
                break;
            }
            lVar2.f12660b = i10;
            lVar2.f12661c = i11;
            m.J(this.f12714u.getControl(), this.f12713s, ((i2.a) gVar).f12266c);
            if (this.f12714u.getEditType() == 2) {
                if (z12) {
                    this.f12713s.f12702f = i12;
                }
                if (iF == i15) {
                    this.f12713s.f12703g = i12;
                }
            }
            int i18 = i10;
            int i19 = i15;
            l lVar3 = lVar2;
            long j11 = jE;
            int i20 = iMax;
            int i21 = iMax;
            l lVar4 = lVar3;
            z10 = true;
            rb.a.Q(this.f12714u.getControl(), this.f12711q, this.t, this.f12712r, this.f12713s, lVar3, j10, i20, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, i14);
            int iA = lVar4.a((byte) 1);
            i11 += iA;
            long j12 = lVar4.f12668k;
            i16 -= iA;
            i17 += iA;
            z12 = false;
            iMax2 = Math.max(iMax2, lVar4.a((byte) 0));
            if (i16 > 0 && j12 < j11) {
                int i22 = i19 + 1;
                i2.g gVarD2 = this.f12711q.d(i19);
                if (gVarD2 == null) {
                    break;
                }
                lVar4 = (l) m.y(this.f12714u.getControl(), gVarD2, null, 5);
                lVar4.f12667j = j12;
                D(lVar4);
                gVar = gVarD2;
                i19 = i22;
            }
            lVar2 = lVar4;
            iMax = i21;
            i10 = i18;
            jE = j11;
            i12 = 0;
            j10 = j12;
            i15 = i19;
        }
        f fVar2 = this.f12712r;
        byte b10 = fVar2.f12693h;
        if (b10 == 0) {
            int i23 = b10 == z10 ? iMax2 : (fVar2.f12687a - fVar2.f12690e) - fVar2.f12691f;
            if (!this.f12710p) {
                for (e eVarL = this.f12670m; eVarL != null; eVarL = eVarL.l()) {
                    g gVar2 = this.f12713s;
                    int iB = ((i2.b) ((i2.a) eVarL.getElement()).f12266c).b(DataFormatRecord.sid, z10);
                    if (iB == Integer.MIN_VALUE) {
                        iB = 0;
                    }
                    gVar2.f12704h = (byte) iB;
                    for (e eVarX = eVarL.x(); eVarX != null; eVarX = eVarX.l()) {
                        if (eVarX.getType() == 6) {
                            ((m3.g) eVarX).G(this.f12712r, this.f12713s, ((l) eVarL).f14329p, i23, 0, false);
                        }
                    }
                }
            }
        }
        f fVar3 = this.f12712r;
        int i24 = (fVar3.f12688b - fVar3.f12689c) - fVar3.d;
        byte b11 = fVar3.f12692g;
        int i25 = b11 != z10 ? b11 != 2 ? 0 : i24 - i17 : (i24 - i17) / 2;
        this.f12661c = i25;
        this.f12663f = i25;
        if (fVar3.f12693h == z10) {
            int i26 = (((fVar3.f12687a - fVar3.f12690e) - fVar3.f12691f) - iMax2) / 2;
            for (e eVarL2 = this.f12670m; eVarL2 != null; eVarL2 = eVarL2.l()) {
                g gVar3 = this.f12713s;
                int iB2 = ((i2.b) ((i2.a) eVarL2.getElement()).f12266c).b(DataFormatRecord.sid, z10);
                if (iB2 == Integer.MIN_VALUE) {
                    iB2 = 0;
                }
                gVar3.f12704h = (byte) iB2;
                for (e eVarX2 = eVarL2.x(); eVarX2 != null && eVarX2.getType() == 6; eVarX2 = eVarX2.l()) {
                    ((m3.g) eVarX2).G(this.f12712r, this.f12713s, ((l) eVarL2).f14329p, iMax2, 0, false);
                    eVarX2.y(eVarX2.getX() + i26);
                }
            }
        }
    }

    @Override // j2.a, j2.e
    public final void dispose() {
        super.dispose();
        this.f12711q = null;
        this.f12714u = null;
        this.f12712r = null;
        this.f12713s = null;
        this.t = null;
    }

    @Override // j2.a, j2.e
    public final androidx.appcompat.widget.wps.system.g getControl() {
        return this.f12714u.getControl();
    }

    @Override // j2.a, j2.e
    public final i2.f getDocument() {
        return this.f12711q;
    }

    @Override // j2.e
    public final short getType() {
        return (short) 3;
    }

    @Override // j2.d
    public final void i() {
    }

    @Override // j2.d
    public final k j() {
        return null;
    }

    @Override // j2.a, j2.e
    public final g2.d k() {
        return this.f12714u;
    }

    @Override // j2.d
    public final boolean o() {
        return false;
    }

    @Override // j2.a, j2.e
    public final void s(int i10, int i11, float f10, Canvas canvas) {
        new ArrayList(10);
        if (this.f12714u == null) {
            super.s(i10, i11, f10, canvas);
            return;
        }
        int i12 = ((int) (this.f12660b * f10)) + i10;
        int i13 = ((int) (this.f12661c * f10)) + i11;
        Rect clipBounds = canvas.getClipBounds();
        int i14 = 0;
        for (e eVarL = this.f12670m; eVarL != null; eVarL = eVarL.l()) {
            if (eVarL.f(clipBounds, i12, i13, f10)) {
                a2.b bVarA = this.f12714u.a(i14);
                if (bVarA != null) {
                    a2.c cVarB = bVarA.b();
                    int i15 = cVarB.f113a;
                    int i16 = cVarB.f114b;
                    if ((i15 == -2 && i16 == -2) || ((i15 == -1 && i16 == -1) || (i15 >= 0 && i16 >= 0 && i14 >= i15 && i14 <= i16))) {
                        eVarL.n(i12, f10, i13);
                        bVarA.a();
                        bVarA.getDuration();
                        bVarA.c();
                        throw null;
                    }
                } else {
                    eVarL.s(i12, i13, f10, canvas);
                }
            }
            i14++;
        }
    }

    @Override // j2.a, j2.e
    public final Rectangle z(long j10, Rectangle rectangle, boolean z10) {
        e eVarV = v(j10, 5, z10);
        if (eVarV != null) {
            eVarV.z(j10, rectangle, z10);
        }
        rectangle.x += this.f12660b;
        rectangle.f2535y += this.f12661c;
        return rectangle;
    }
}
