package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends b0.e.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0.e.d.a.b f19503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0<b0.c> f19504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0<b0.c> f19505c;
    public final Boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19506e;

    public static final class a extends b0.e.d.a.AbstractC0227a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b0.e.d.a.b f19507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c0<b0.c> f19508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c0<b0.c> f19509c;
        public Boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Integer f19510e;

        public a(b0.e.d.a aVar) {
            this.f19507a = aVar.c();
            this.f19508b = aVar.b();
            this.f19509c = aVar.d();
            this.d = aVar.a();
            this.f19510e = Integer.valueOf(aVar.e());
        }

        public final m a() {
            String strConcat = this.f19507a == null ? " execution" : "";
            if (this.f19510e == null) {
                strConcat = strConcat.concat(" uiOrientation");
            }
            if (strConcat.isEmpty()) {
                return new m(this.f19507a, this.f19508b, this.f19509c, this.d, this.f19510e.intValue());
            }
            throw new IllegalStateException("Missing required properties:".concat(strConcat));
        }
    }

    public m() {
        throw null;
    }

    public m(b0.e.d.a.b bVar, c0 c0Var, c0 c0Var2, Boolean bool, int i10) {
        this.f19503a = bVar;
        this.f19504b = c0Var;
        this.f19505c = c0Var2;
        this.d = bool;
        this.f19506e = i10;
    }

    @Override // yd.b0.e.d.a
    public final Boolean a() {
        return this.d;
    }

    @Override // yd.b0.e.d.a
    public final c0<b0.c> b() {
        return this.f19504b;
    }

    @Override // yd.b0.e.d.a
    public final b0.e.d.a.b c() {
        return this.f19503a;
    }

    @Override // yd.b0.e.d.a
    public final c0<b0.c> d() {
        return this.f19505c;
    }

    @Override // yd.b0.e.d.a
    public final int e() {
        return this.f19506e;
    }

    public final boolean equals(Object obj) {
        c0<b0.c> c0Var;
        c0<b0.c> c0Var2;
        Boolean bool;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.e.d.a)) {
            return false;
        }
        b0.e.d.a aVar = (b0.e.d.a) obj;
        return this.f19503a.equals(aVar.c()) && ((c0Var = this.f19504b) != null ? c0Var.equals(aVar.b()) : aVar.b() == null) && ((c0Var2 = this.f19505c) != null ? c0Var2.equals(aVar.d()) : aVar.d() == null) && ((bool = this.d) != null ? bool.equals(aVar.a()) : aVar.a() == null) && this.f19506e == aVar.e();
    }

    @Override // yd.b0.e.d.a
    public final a f() {
        return new a(this);
    }

    public final int hashCode() {
        int iHashCode = (this.f19503a.hashCode() ^ 1000003) * 1000003;
        c0<b0.c> c0Var = this.f19504b;
        int iHashCode2 = (iHashCode ^ (c0Var == null ? 0 : c0Var.hashCode())) * 1000003;
        c0<b0.c> c0Var2 = this.f19505c;
        int iHashCode3 = (iHashCode2 ^ (c0Var2 == null ? 0 : c0Var2.hashCode())) * 1000003;
        Boolean bool = this.d;
        return ((iHashCode3 ^ (bool != null ? bool.hashCode() : 0)) * 1000003) ^ this.f19506e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Application{execution=");
        sb2.append(this.f19503a);
        sb2.append(", customAttributes=");
        sb2.append(this.f19504b);
        sb2.append(", internalKeys=");
        sb2.append(this.f19505c);
        sb2.append(", background=");
        sb2.append(this.d);
        sb2.append(", uiOrientation=");
        return a.j.j(sb2, this.f19506e, "}");
    }
}
