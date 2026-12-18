package j2;

import android.graphics.Canvas;
import android.graphics.Rect;
import androidx.appcompat.widget.wps.java.awt.Rectangle;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i2.g f12659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12661c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12665h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12666i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f12667j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f12668k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f12669l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f12670m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public e f12671n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public e f12672o;

    @Override // j2.e
    public final e A() {
        return this.f12671n;
    }

    @Override // j2.e
    public final boolean B(long j10, boolean z10) {
        getDocument();
        long j11 = this.f12667j;
        long j12 = this.f12668k;
        return j10 >= j11 && (j10 < j12 || (j10 == j12 && z10));
    }

    @Override // j2.e
    public long C(int i10, int i11, boolean z10) {
        return 0L;
    }

    public final void D(a aVar) {
        aVar.f12669l = this;
        if (this.f12670m == null) {
            this.f12670m = aVar;
            return;
        }
        e eVarF = F();
        aVar.f12671n = eVarF;
        eVarF.e(aVar);
    }

    public final void E(e eVar) {
        eVar.d(null);
        if (eVar == this.f12670m) {
            this.f12670m = null;
        } else {
            e eVarA = eVar.A();
            e eVarL = eVar.l();
            eVarA.e(eVarL);
            if (eVarL != null) {
                eVarL.q(eVarA);
            }
        }
        eVar.dispose();
    }

    public final e F() {
        e eVarL = this.f12670m;
        if (eVarL == null) {
            return null;
        }
        while (eVarL.l() != null) {
            eVarL = eVarL.l();
        }
        return eVarL;
    }

    @Override // j2.e
    public final int a(byte b10) {
        int i10;
        int i11;
        if (b10 == 0) {
            i10 = this.f12666i + this.d;
            i11 = this.f12665h;
        } else {
            i10 = this.f12663f + this.f12662e;
            i11 = this.f12664g;
        }
        return i10 + i11;
    }

    @Override // j2.e
    public final long b() {
        return this.f12668k;
    }

    @Override // j2.e
    public final e c(int i10, int i11, boolean z10) {
        e eVarL = this.f12670m;
        while (eVarL != null && !eVarL.contains(i10, i11)) {
            eVarL = eVarL.l();
        }
        return (eVarL == null || eVarL.getType() == 7) ? eVarL : eVarL.c(i10 - this.f12660b, i11 - this.f12661c, z10);
    }

    @Override // j2.e
    public final boolean contains(int i10, int i11) {
        int i12;
        int i13 = this.f12660b;
        return i10 >= i13 && i10 < i13 + this.d && i11 >= (i12 = this.f12661c) && i11 < i12 + this.f12662e;
    }

    @Override // j2.e
    public final void d(a aVar) {
        this.f12669l = aVar;
    }

    @Override // j2.e
    public void dispose() {
        this.f12669l = null;
        this.f12659a = null;
        e eVar = this.f12670m;
        while (eVar != null) {
            e eVarL = eVar.l();
            eVar.dispose();
            eVar = eVarL;
        }
        this.f12671n = null;
        this.f12672o = null;
        this.f12670m = null;
    }

    @Override // j2.e
    public final void e(e eVar) {
        this.f12672o = eVar;
    }

    @Override // j2.e
    public boolean f(Rect rect, int i10, int i11, float f10) {
        int iA = (int) (a((byte) 0) * f10);
        int iA2 = (int) (a((byte) 1) * f10);
        int i12 = rect.right;
        int i13 = rect.left;
        int i14 = i12 - i13;
        int i15 = rect.bottom;
        int i16 = rect.top;
        int i17 = i15 - i16;
        if (i14 <= 0 || i17 <= 0 || iA <= 0 || iA2 <= 0) {
            return false;
        }
        int i18 = ((int) (this.f12660b * f10)) + i10;
        int i19 = ((int) (this.f12661c * f10)) + i11;
        int i20 = i14 + i13;
        int i21 = i17 + i16;
        int i22 = iA + i18;
        int i23 = iA2 + i19;
        if (i20 >= i13 && i20 <= i18) {
            return false;
        }
        if (i21 >= i16 && i21 <= i19) {
            return false;
        }
        if (i22 < i18 || i22 > i13) {
            return i23 < i19 || i23 > i16;
        }
        return false;
    }

    @Override // j2.e
    public final void g(long j10) {
        this.f12668k = j10;
    }

    @Override // j2.e
    public androidx.appcompat.widget.wps.system.g getControl() {
        e eVar = this.f12669l;
        if (eVar != null) {
            return eVar.getControl();
        }
        return null;
    }

    @Override // j2.e
    public i2.f getDocument() {
        e eVar = this.f12669l;
        if (eVar != null) {
            return eVar.getDocument();
        }
        return null;
    }

    @Override // j2.e
    public final i2.g getElement() {
        return this.f12659a;
    }

    @Override // j2.e
    public final int getHeight() {
        return this.f12662e;
    }

    @Override // j2.e
    public final int getWidth() {
        return this.d;
    }

    @Override // j2.e
    public final int getX() {
        return this.f12660b;
    }

    @Override // j2.e
    public final int getY() {
        return this.f12661c;
    }

    @Override // j2.e
    public final e h() {
        return this.f12669l;
    }

    @Override // j2.e
    public g2.d k() {
        e eVar = this.f12669l;
        if (eVar != null) {
            return eVar.k();
        }
        return null;
    }

    @Override // j2.e
    public final e l() {
        return this.f12672o;
    }

    @Override // j2.e
    public final void m(int i10, int i11) {
        this.f12660b = i10;
        this.f12661c = i11;
    }

    @Override // j2.e
    public final Rect n(int i10, float f10, int i11) {
        int iA = (int) (a((byte) 0) * f10);
        int iA2 = (int) (a((byte) 1) * f10);
        int i12 = ((int) (this.f12660b * f10)) + i10;
        int i13 = ((int) (this.f12661c * f10)) + i11;
        return new Rect(i12, i13, iA + i12, iA2 + i13);
    }

    @Override // j2.e
    public final int p() {
        return this.f12663f;
    }

    @Override // j2.e
    public final void q(e eVar) {
        this.f12671n = eVar;
    }

    @Override // j2.e
    public final long r() {
        return this.f12667j;
    }

    @Override // j2.e
    public void s(int i10, int i11, float f10, Canvas canvas) {
        int i12 = ((int) (this.f12660b * f10)) + i10;
        int i13 = ((int) (this.f12661c * f10)) + i11;
        Rect clipBounds = canvas.getClipBounds();
        for (e eVarL = this.f12670m; eVarL != null; eVarL = eVarL.l()) {
            if (eVarL.f(clipBounds, i12, i13, f10)) {
                eVarL.s(i12, i13, f10, canvas);
            }
        }
    }

    @Override // j2.e
    public final int t() {
        return this.f12664g;
    }

    @Override // j2.e
    public final void u(int i10) {
        this.d = i10;
    }

    @Override // j2.e
    public e v(long j10, int i10, boolean z10) {
        e eVarL = this.f12670m;
        while (eVarL != null && !eVarL.B(j10, z10)) {
            eVarL = eVarL.l();
        }
        return (eVarL == null || eVarL.getType() == i10) ? eVarL : eVarL.v(j10, i10, z10);
    }

    @Override // j2.e
    public final void w(int i10) {
        this.f12661c = i10;
    }

    @Override // j2.e
    public final e x() {
        return this.f12670m;
    }

    @Override // j2.e
    public final void y(int i10) {
        this.f12660b = i10;
    }

    @Override // j2.e
    public Rectangle z(long j10, Rectangle rectangle, boolean z10) {
        return null;
    }
}
