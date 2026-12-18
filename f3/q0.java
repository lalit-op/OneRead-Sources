package f3;

import androidx.appcompat.widget.wps.java.awt.Color;

/* JADX INFO: loaded from: classes.dex */
public final class q0 extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10957c;
    public final Color d;

    public q0(int i10, Color color) {
        this.f10956b = i10;
        this.f10957c = 1;
        this.d = color;
    }

    public q0(e3.c cVar) {
        this.f10956b = (int) cVar.m();
        this.f10957c = (int) cVar.m();
        cVar.m();
        this.d = cVar.D();
    }

    @Override // f3.j0
    public final void a(e3.d dVar) {
        dVar.f10550p = true;
        dVar.f10545k.setColor(this.d.getRGB());
        dVar.f10543i = e.b(dVar, this.f10956b, null, this.f10957c);
    }

    public final String toString() {
        return "  LogPen\n    penstyle: " + this.f10956b + "\n    width: " + this.f10957c + "\n    color: " + this.d;
    }
}
