package f3;

import androidx.appcompat.widget.wps.java.awt.Dimension;

/* JADX INFO: loaded from: classes.dex */
public final class v1 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dimension f10983c;

    public v1() {
        super(9);
    }

    public v1(Dimension dimension) {
        this();
        this.f10983c = dimension;
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        dVar.f10538c = this.f10983c;
        dVar.g();
        dVar.i(dVar.f10541g);
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        return new v1(cVar.N());
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  size: " + this.f10983c;
    }
}
