package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0.a f19557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0.c f19558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0.b f19559c;

    public x(y yVar, a0 a0Var, z zVar) {
        this.f19557a = yVar;
        this.f19558b = a0Var;
        this.f19559c = zVar;
    }

    @Override // yd.d0
    public final d0.a a() {
        return this.f19557a;
    }

    @Override // yd.d0
    public final d0.b b() {
        return this.f19559c;
    }

    @Override // yd.d0
    public final d0.c c() {
        return this.f19558b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f19557a.equals(d0Var.a()) && this.f19558b.equals(d0Var.c()) && this.f19559c.equals(d0Var.b());
    }

    public final int hashCode() {
        return ((((this.f19557a.hashCode() ^ 1000003) * 1000003) ^ this.f19558b.hashCode()) * 1000003) ^ this.f19559c.hashCode();
    }

    public final String toString() {
        return "StaticSessionData{appData=" + this.f19557a + ", osData=" + this.f19558b + ", deviceData=" + this.f19559c + "}";
    }
}
