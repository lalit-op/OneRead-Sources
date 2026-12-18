package f3;

import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f10853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10855c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f10858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s0 f10860i;

    public d0(e3.c cVar) throws EOFException {
        this.f10853a = new p0(cVar);
        this.f10854b = cVar.P(64);
        this.f10855c = cVar.P(32);
        this.d = (int) cVar.m();
        this.f10856e = (int) cVar.m();
        this.f10857f = (int) cVar.m();
        cVar.m();
        this.f10858g = cVar.u(4);
        this.f10859h = (int) cVar.m();
        this.f10860i = new s0(cVar);
        cVar.readUnsignedShort();
        cVar.q();
    }

    @Override // f3.j0
    public final void a(e3.d dVar) {
        p0 p0Var = this.f10853a;
        if (p0Var.f10945o == null) {
            int i10 = p0Var.f10936f ? 2 : 0;
            if (p0Var.f10935e > 400) {
                i10 |= 1;
            }
            p0Var.f10945o = new h2.a(p0Var.f10944n, i10, Math.abs(p0Var.f10932a));
        }
        dVar.l(p0Var.f10945o);
        dVar.f10558z = p0Var.f10934c;
    }

    public final String toString() {
        return super.toString() + "\n  LogFontW\n" + this.f10853a.toString() + "\n    fullname: " + this.f10854b + "\n    style: " + this.f10855c + "\n    version: " + this.d + "\n    stylesize: " + this.f10856e + "\n    match: " + this.f10857f + "\n    vendorID: " + this.f10858g + "\n    culture: " + this.f10859h + "\n" + this.f10860i.toString();
    }
}
