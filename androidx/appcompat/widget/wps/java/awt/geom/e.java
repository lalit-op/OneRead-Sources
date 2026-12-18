package androidx.appcompat.widget.wps.java.awt.geom;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f2590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f2591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f2592c;
    public int d;

    public e(g gVar, e eVar) {
        this.f2590a = gVar;
        this.f2591b = gVar;
        this.f2592c = eVar;
        this.d = gVar.d;
    }

    public final double a() {
        return (this.d == 1 ? this.f2591b : this.f2590a).b();
    }

    public final g b(e eVar) {
        int i10;
        e eVar2;
        e eVar3;
        int i11 = this.d;
        if (i11 == 0 || (i10 = eVar.d) == 0) {
            throw new InternalError("ChainEnd linked more than once!");
        }
        if (i11 == i10) {
            throw new InternalError("Linking chains of the same type!");
        }
        if (i11 == 1) {
            eVar3 = this;
            eVar2 = eVar;
        } else {
            eVar2 = this;
            eVar3 = eVar;
        }
        this.d = 0;
        eVar.d = 0;
        eVar3.f2591b.f2597e = eVar2.f2590a;
        g gVar = eVar2.f2591b;
        eVar3.f2591b = gVar;
        if (this.f2592c == eVar) {
            return eVar3.f2590a;
        }
        e eVar4 = eVar2.f2592c;
        e eVar5 = eVar3.f2592c;
        eVar4.f2592c = eVar5;
        eVar5.f2592c = eVar4;
        g gVar2 = eVar3.f2590a;
        double d = gVar2.f2595b;
        g gVar3 = eVar4.f2590a;
        if (d < gVar3.f2595b) {
            gVar.f2597e = gVar3;
            eVar4.f2590a = gVar2;
            return null;
        }
        eVar5.f2591b.f2597e = gVar2;
        eVar5.f2591b = gVar;
        return null;
    }
}
