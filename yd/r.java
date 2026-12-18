package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends b0.e.d.a.b.AbstractC0231d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0<b0.e.d.a.b.AbstractC0231d.AbstractC0232a> f19530c;

    public r() {
        throw null;
    }

    public r(String str, int i10, c0 c0Var) {
        this.f19528a = str;
        this.f19529b = i10;
        this.f19530c = c0Var;
    }

    @Override // yd.b0.e.d.a.b.AbstractC0231d
    public final c0<b0.e.d.a.b.AbstractC0231d.AbstractC0232a> a() {
        return this.f19530c;
    }

    @Override // yd.b0.e.d.a.b.AbstractC0231d
    public final int b() {
        return this.f19529b;
    }

    @Override // yd.b0.e.d.a.b.AbstractC0231d
    public final String c() {
        return this.f19528a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.e.d.a.b.AbstractC0231d)) {
            return false;
        }
        b0.e.d.a.b.AbstractC0231d abstractC0231d = (b0.e.d.a.b.AbstractC0231d) obj;
        return this.f19528a.equals(abstractC0231d.c()) && this.f19529b == abstractC0231d.b() && this.f19530c.equals(abstractC0231d.a());
    }

    public final int hashCode() {
        return ((((this.f19528a.hashCode() ^ 1000003) * 1000003) ^ this.f19529b) * 1000003) ^ this.f19530c.hashCode();
    }

    public final String toString() {
        return "Thread{name=" + this.f19528a + ", importance=" + this.f19529b + ", frames=" + this.f19530c + "}";
    }
}
