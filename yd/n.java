package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends b0.e.d.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0<b0.e.d.a.b.AbstractC0231d> f19511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0.e.d.a.b.AbstractC0230b f19512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0.a f19513c;
    public final b0.e.d.a.b.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c0<b0.e.d.a.b.AbstractC0228a> f19514e;

    public n() {
        throw null;
    }

    public n(c0 c0Var, b0.e.d.a.b.AbstractC0230b abstractC0230b, b0.a aVar, b0.e.d.a.b.c cVar, c0 c0Var2) {
        this.f19511a = c0Var;
        this.f19512b = abstractC0230b;
        this.f19513c = aVar;
        this.d = cVar;
        this.f19514e = c0Var2;
    }

    @Override // yd.b0.e.d.a.b
    public final b0.a a() {
        return this.f19513c;
    }

    @Override // yd.b0.e.d.a.b
    public final c0<b0.e.d.a.b.AbstractC0228a> b() {
        return this.f19514e;
    }

    @Override // yd.b0.e.d.a.b
    public final b0.e.d.a.b.AbstractC0230b c() {
        return this.f19512b;
    }

    @Override // yd.b0.e.d.a.b
    public final b0.e.d.a.b.c d() {
        return this.d;
    }

    @Override // yd.b0.e.d.a.b
    public final c0<b0.e.d.a.b.AbstractC0231d> e() {
        return this.f19511a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.e.d.a.b)) {
            return false;
        }
        b0.e.d.a.b bVar = (b0.e.d.a.b) obj;
        c0<b0.e.d.a.b.AbstractC0231d> c0Var = this.f19511a;
        if (c0Var != null ? c0Var.equals(bVar.e()) : bVar.e() == null) {
            b0.e.d.a.b.AbstractC0230b abstractC0230b = this.f19512b;
            if (abstractC0230b != null ? abstractC0230b.equals(bVar.c()) : bVar.c() == null) {
                b0.a aVar = this.f19513c;
                if (aVar != null ? aVar.equals(bVar.a()) : bVar.a() == null) {
                    if (this.d.equals(bVar.d()) && this.f19514e.equals(bVar.b())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        c0<b0.e.d.a.b.AbstractC0231d> c0Var = this.f19511a;
        int iHashCode = ((c0Var == null ? 0 : c0Var.hashCode()) ^ 1000003) * 1000003;
        b0.e.d.a.b.AbstractC0230b abstractC0230b = this.f19512b;
        int iHashCode2 = (iHashCode ^ (abstractC0230b == null ? 0 : abstractC0230b.hashCode())) * 1000003;
        b0.a aVar = this.f19513c;
        return (((((aVar != null ? aVar.hashCode() : 0) ^ iHashCode2) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.f19514e.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.f19511a + ", exception=" + this.f19512b + ", appExitInfo=" + this.f19513c + ", signal=" + this.d + ", binaries=" + this.f19514e + "}";
    }
}
