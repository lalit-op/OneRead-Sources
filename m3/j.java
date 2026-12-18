package m3;

import android.graphics.Canvas;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.wp.control.Word;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j extends j2.a implements j2.d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Word f14322r;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public e f14321q = new e(this);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public r f14323s = new r(this);
    public j2.k t = new j2.k();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f14324u = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f14320p = true;

    public j(Word word) {
        this.f14322r = word;
    }

    @Override // j2.a, j2.e
    public final long C(int i10, int i11, boolean z10) {
        int i12 = i10 - this.f12660b;
        int i13 = i11 - this.f12661c;
        j2.e eVarL = this.f12670m;
        if (eVarL != null && i13 > eVarL.getY()) {
            while (eVarL != null) {
                if (i13 >= eVarL.getY()) {
                    if (i13 <= eVarL.getHeight() + eVarL.getY() + 2) {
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
        try {
            getDocument().f(0L);
            this.f14323s.d();
            if (this.f14323s.e()) {
                androidx.appcompat.widget.wps.system.g control = this.f14322r.getControl();
                Boolean bool = Boolean.TRUE;
                control.h(805306376, bool);
                this.f14322r.getControl().h(22, bool);
            } else {
                this.f14322r.getControl().i().getClass();
                r rVar = this.f14323s;
                k kVar = (k) a.m.y(rVar.d.getControl(), rVar.f14345f, null, 4);
                rVar.d.D(kVar);
                rVar.g(kVar);
                this.f14321q.start();
                this.f14322r.getControl().h(26, Boolean.TRUE);
            }
        } catch (Exception e4) {
            this.f14322r.getControl().c().c().a(false, e4);
        }
    }

    public final int H() {
        ArrayList arrayList = this.f14324u;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 1;
    }

    public final k I(int i10) {
        if (i10 < 0 || i10 >= this.f14324u.size()) {
            return null;
        }
        return (k) this.f14324u.get(i10);
    }

    @Override // j2.a, j2.e
    public final synchronized void dispose() {
        super.dispose();
        this.f14320p = false;
        e eVar = this.f14321q;
        if (eVar != null) {
            eVar.f14298b = null;
            eVar.f14297a = true;
            this.f14321q = null;
        }
        r rVar = this.f14323s;
        if (rVar != null) {
            rVar.c();
            this.f14323s = null;
        }
        j2.k kVar = this.t;
        if (kVar != null) {
            kVar.c();
            this.t = null;
        }
        ArrayList arrayList = this.f14324u;
        if (arrayList != null) {
            arrayList.clear();
            this.f14324u = null;
        }
        this.f14322r = null;
    }

    @Override // j2.a, j2.e
    public final androidx.appcompat.widget.wps.system.g getControl() {
        return this.f14322r.getControl();
    }

    @Override // j2.a, j2.e
    public final i2.f getDocument() {
        return this.f14322r.getDocument();
    }

    @Override // j2.e
    public final short getType() {
        return (short) 0;
    }

    @Override // j2.d
    public final synchronized void i() {
        r rVar = this.f14323s;
        k kVar = (k) a.m.y(rVar.d.getControl(), rVar.f14345f, null, 4);
        rVar.d.D(kVar);
        rVar.g(kVar);
        this.f14322r.postInvalidate();
        if (this.f14323s.e()) {
            androidx.appcompat.widget.wps.system.g control = this.f14322r.getControl();
            Boolean bool = Boolean.TRUE;
            control.h(22, bool);
            this.f14322r.getControl().h(805306376, bool);
        }
        this.f14322r.getControl().h(20, null);
        rb.a.P(this, this.f14322r.getZoom());
        Word word = this.f14322r;
        word.getClass();
        word.post(new j3.h(word));
    }

    @Override // j2.d
    public final j2.k j() {
        return this.t;
    }

    @Override // j2.a, j2.e
    public final g2.d k() {
        return this.f14322r;
    }

    @Override // j2.d
    public final boolean o() {
        return this.f14320p && !this.f14323s.e();
    }

    @Override // j2.a, j2.e
    public final synchronized void s(int i10, int i11, float f10, Canvas canvas) {
        super.s(i10, i11, f10, canvas);
    }

    @Override // j2.a, j2.e
    public final Rectangle z(long j10, Rectangle rectangle, boolean z10) {
        j2.e eVarD = this.t.d(j10);
        if (eVarD != null) {
            eVarD.z(j10, rectangle, z10);
            for (j2.e eVarH = eVarD.h(); eVarH != null && eVarH.getType() != 0; eVarH = eVarH.h()) {
                rectangle.x = eVarH.getX() + rectangle.x;
                rectangle.f2535y = eVarH.getY() + rectangle.f2535y;
            }
        }
        rectangle.x += this.f12660b;
        rectangle.f2535y += this.f12661c;
        return rectangle;
    }
}
