package m3;

import android.graphics.Canvas;
import android.graphics.Rect;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.wp.control.Word;

/* JADX INFO: loaded from: classes.dex */
public final class h extends j2.a implements j2.d {
    public o B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i2.f f14306q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Word f14307r;
    public j2.c t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public j2.f f14309u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public j2.g f14310v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public l f14311w;
    public final j2.k x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f14312y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f14313z;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f14305p = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public e f14308s = new e(this);
    public boolean A = true;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f14314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f14315b;

        public a(int i10, int i11) {
            this.f14314a = i10;
            this.f14315b = i11;
        }

        @Override // java.lang.Runnable
        public final void run() {
            h.this.f14307r.scrollTo(Math.max(0, this.f14314a), Math.max(0, this.f14315b));
        }
    }

    public h(Word word) {
        this.f14307r = word;
        this.f14306q = word.getDocument();
        j2.c cVar = new j2.c();
        this.t = cVar;
        cVar.f12686a = (byte) 1;
        this.f14309u = new j2.f();
        this.f14310v = new j2.g();
        this.x = new j2.k();
        this.B = new o();
    }

    @Override // j2.a, j2.e
    public final long C(int i10, int i11, boolean z10) {
        int i12 = i10 - this.f12660b;
        int i13 = i11 - this.f12661c;
        j2.e eVarL = this.f12670m;
        if (eVarL == null) {
            return -1L;
        }
        if (i13 > eVarL.getY()) {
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

    public final void G() {
        i2.f document = getDocument();
        this.x.b();
        I();
        if (this.f14312y < document.e()) {
            if (this.f14308s.getState() == Thread.State.NEW) {
                this.f14308s.start();
            }
            this.f14307r.getControl().h(26, Boolean.TRUE);
        }
        J();
    }

    public final synchronized void H() {
        super.dispose();
        this.B.a();
        this.f14307r.getControl().c().e().b();
        this.x.b();
        this.f14313z = 0;
        this.f14311w = null;
        this.f14312y = 0L;
        I();
        if (this.f14312y < this.f14306q.e()) {
            this.A = true;
            if (this.f14308s.getState() == Thread.State.NEW) {
                this.f14308s.start();
            }
            this.f14307r.getControl().h(26, Boolean.TRUE);
        }
        J();
        Word word = this.f14307r;
        if (word.f2894c && (this.f12662e * word.getZoom() >= this.f14307r.getScrollY() + this.f14307r.getHeight() || this.f14312y >= this.f14306q.e())) {
            this.f14307r.setExportImageAfterZoom(false);
            this.f14307r.getControl().h(536870922, null);
        }
    }

    public final void I() {
        l lVar;
        l lVar2;
        i2.f fVar;
        this.f14305p = true;
        l lVar3 = this.f14311w;
        int i10 = 5;
        int i11 = lVar3 == null ? 5 : lVar3.f12661c + lVar3.f12662e;
        this.f14307r.getControl().i().getClass();
        int zoom = ((int) (this.f14307r.getResources().getDisplayMetrics().widthPixels / this.f14307r.getZoom())) - 10;
        long jE = this.f14306q.e();
        i2.f document = this.f14307r.getDocument();
        int i12 = i11;
        h hVar = this;
        int i13 = 0;
        int i14 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        while (i13 < 20) {
            long j10 = hVar.f14312y;
            if (j10 >= jE || !hVar.f14305p) {
                return;
            }
            i2.g gVarI = document.i(j10);
            if (a.m.Z(((i2.a) gVarI).f12266c, (short) 4107)) {
                gVarI = ((l3.e) document).n(hVar.f14312y);
                lVar = (l) a.m.y(hVar.f14307r.getControl(), gVarI, null, 9);
                l lVar4 = hVar.f14311w;
                if (lVar4 != null && gVarI != lVar4.f12659a) {
                    hVar.B.a();
                }
            } else {
                lVar = (l) a.m.y(hVar.f14307r.getControl(), gVarI, null, i10);
            }
            l lVar5 = lVar;
            lVar5.f12669l = hVar;
            i2.a aVar = (i2.a) gVarI;
            lVar5.f12667j = aVar.f12264a;
            lVar5.f12668k = aVar.f12265b;
            l lVar6 = hVar.f14311w;
            if (lVar6 == null) {
                hVar.f12670m = lVar5;
            } else {
                lVar6.f12672o = lVar5;
                lVar5.f12671n = lVar6;
            }
            lVar5.f12660b = i10;
            lVar5.f12661c = i12;
            if (lVar5.getType() == 9) {
                lVar2 = lVar5;
                fVar = document;
                hVar.B.f(hVar.f14307r.getControl(), document, this, hVar.t, hVar.f14309u, hVar.f14310v, (p) lVar5, hVar.f14312y, zoom, i14, 1, false);
                hVar = this;
            } else {
                lVar2 = lVar5;
                fVar = document;
                hVar.B.a();
                a.m.J(hVar.f14307r.getControl(), hVar.f14310v, aVar.f12266c);
                j2.g gVar = hVar.f14310v;
                int i15 = gVar.f12699b;
                if (i15 < 0) {
                    i15 = 0;
                }
                gVar.f12699b = i15;
                int i16 = gVar.f12698a;
                if (i16 < 0) {
                    i16 = 0;
                }
                gVar.f12698a = i16;
                rb.a.Q(hVar.f14307r.getControl(), fVar, hVar.t, hVar.f14309u, hVar.f14310v, lVar2, hVar.f14312y, zoom, i14, 1);
            }
            l lVar7 = lVar2;
            int iA = lVar7.a((byte) 1);
            hVar.f14313z = Math.max(lVar7.a((byte) 0) + 5, hVar.f14313z);
            i12 += iA;
            i14 -= iA;
            hVar.f14312y = lVar7.f12668k;
            i13++;
            hVar.f14311w = lVar7;
            hVar.x.a(lVar7);
            document = fVar;
            i10 = 5;
        }
    }

    public final void J() {
        if (this.f14311w != null) {
            int iMax = Math.max(this.f14307r.getWidth(), this.f14313z);
            l lVar = this.f14311w;
            int i10 = lVar.f12661c + lVar.f12662e;
            this.d = iMax;
            this.f12662e = i10;
        }
    }

    @Override // j2.a, j2.e
    public final synchronized void dispose() {
        super.dispose();
        this.A = false;
        e eVar = this.f14308s;
        eVar.f14298b = null;
        eVar.f14297a = true;
        this.f14308s = null;
        this.f14307r = null;
        this.t.getClass();
        this.t = null;
        this.f14309u.getClass();
        this.f14309u = null;
        this.f14310v.getClass();
        this.f14310v = null;
        this.f14311w = null;
        this.f14306q = null;
        this.B = null;
    }

    @Override // j2.a, j2.e
    public final androidx.appcompat.widget.wps.system.g getControl() {
        return this.f14307r.getControl();
    }

    @Override // j2.a, j2.e
    public final i2.f getDocument() {
        return this.f14307r.getDocument();
    }

    @Override // j2.e
    public final short getType() {
        return (short) 1;
    }

    @Override // j2.d
    public final synchronized void i() {
        I();
        J();
        if (this.f14312y >= this.f14306q.e()) {
            this.f14307r.getControl().h(22, Boolean.TRUE);
            this.f14307r.getControl().h(26, Boolean.FALSE);
            Rectangle visibleRect = this.f14307r.getVisibleRect();
            int i10 = visibleRect.x;
            int i11 = visibleRect.f2535y;
            int zoom = (int) (this.d * this.f14307r.getZoom());
            int zoom2 = (int) (this.f12662e * this.f14307r.getZoom());
            int i12 = visibleRect.x;
            int i13 = visibleRect.width;
            if (i12 + i13 > zoom) {
                i10 = zoom - i13;
            }
            int i14 = visibleRect.f2535y;
            int i15 = visibleRect.height;
            if (i14 + i15 > zoom2) {
                i11 = zoom2 - i15;
            }
            if (i10 != i12 || i11 != i14) {
                this.f14307r.post(new a(i10, i11));
            }
        }
        this.f14307r.postInvalidate();
        Word word = this.f14307r;
        if (word.f2894c && (this.f12662e * word.getZoom() >= this.f14307r.getScrollY() + this.f14307r.getHeight() || this.f14312y >= this.f14306q.e())) {
            this.f14307r.setExportImageAfterZoom(false);
            this.f14307r.getControl().h(536870922, null);
        }
    }

    @Override // j2.d
    public final j2.k j() {
        return this.x;
    }

    @Override // j2.a, j2.e
    public final g2.d k() {
        return this.f14307r;
    }

    @Override // j2.d
    public final boolean o() {
        return this.A && this.f14312y < this.f14306q.e();
    }

    @Override // j2.a, j2.e
    public final void s(int i10, int i11, float f10, Canvas canvas) {
        canvas.drawColor(-1);
        int i12 = ((int) (this.f12660b * f10)) + i10;
        int i13 = ((int) (this.f12661c * f10)) + i11;
        Rect clipBounds = canvas.getClipBounds();
        boolean z10 = false;
        for (j2.e eVarL = this.f12670m; eVarL != null; eVarL = eVarL.l()) {
            if (eVarL.f(clipBounds, i12, i13, f10)) {
                eVarL.s(i12, i13, f10, canvas);
                z10 = true;
            } else if (z10) {
                return;
            }
        }
    }

    @Override // j2.a, j2.e
    public final Rectangle z(long j10, Rectangle rectangle, boolean z10) {
        j2.e eVarD = this.x.d(j10);
        if (eVarD != null) {
            eVarD.z(j10, rectangle, z10);
            for (j2.e eVarH = eVarD.h(); eVarH != null && eVarH.getType() != 1; eVarH = eVarH.h()) {
                rectangle.x = eVarH.getX() + rectangle.x;
                rectangle.f2535y = eVarH.getY() + rectangle.f2535y;
            }
        }
        rectangle.x += this.f12660b;
        rectangle.f2535y += this.f12661c;
        return rectangle;
    }
}
