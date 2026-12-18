package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends b0.e.d.a.b.AbstractC0230b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0<b0.e.d.a.b.AbstractC0231d.AbstractC0232a> f19523c;
    public final b0.e.d.a.b.AbstractC0230b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19524e;

    public p() {
        throw null;
    }

    public p(String str, String str2, c0 c0Var, b0.e.d.a.b.AbstractC0230b abstractC0230b, int i10) {
        this.f19521a = str;
        this.f19522b = str2;
        this.f19523c = c0Var;
        this.d = abstractC0230b;
        this.f19524e = i10;
    }

    @Override // yd.b0.e.d.a.b.AbstractC0230b
    public final b0.e.d.a.b.AbstractC0230b a() {
        return this.d;
    }

    @Override // yd.b0.e.d.a.b.AbstractC0230b
    public final c0<b0.e.d.a.b.AbstractC0231d.AbstractC0232a> b() {
        return this.f19523c;
    }

    @Override // yd.b0.e.d.a.b.AbstractC0230b
    public final int c() {
        return this.f19524e;
    }

    @Override // yd.b0.e.d.a.b.AbstractC0230b
    public final String d() {
        return this.f19522b;
    }

    @Override // yd.b0.e.d.a.b.AbstractC0230b
    public final String e() {
        return this.f19521a;
    }

    public final boolean equals(Object obj) {
        String str;
        b0.e.d.a.b.AbstractC0230b abstractC0230b;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.e.d.a.b.AbstractC0230b)) {
            return false;
        }
        b0.e.d.a.b.AbstractC0230b abstractC0230b2 = (b0.e.d.a.b.AbstractC0230b) obj;
        return this.f19521a.equals(abstractC0230b2.e()) && ((str = this.f19522b) != null ? str.equals(abstractC0230b2.d()) : abstractC0230b2.d() == null) && this.f19523c.equals(abstractC0230b2.b()) && ((abstractC0230b = this.d) != null ? abstractC0230b.equals(abstractC0230b2.a()) : abstractC0230b2.a() == null) && this.f19524e == abstractC0230b2.c();
    }

    public final int hashCode() {
        int iHashCode = (this.f19521a.hashCode() ^ 1000003) * 1000003;
        String str = this.f19522b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f19523c.hashCode()) * 1000003;
        b0.e.d.a.b.AbstractC0230b abstractC0230b = this.d;
        return ((iHashCode2 ^ (abstractC0230b != null ? abstractC0230b.hashCode() : 0)) * 1000003) ^ this.f19524e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Exception{type=");
        sb2.append(this.f19521a);
        sb2.append(", reason=");
        sb2.append(this.f19522b);
        sb2.append(", frames=");
        sb2.append(this.f19523c);
        sb2.append(", causedBy=");
        sb2.append(this.d);
        sb2.append(", overflowCount=");
        return a.j.j(sb2, this.f19524e, "}");
    }
}
