package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends b0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19455c;
    public final Long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f19456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b0.e.a f19457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b0.e.f f19458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b0.e.AbstractC0235e f19459h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b0.e.c f19460i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c0<b0.e.d> f19461j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f19462k;

    public static final class a extends b0.e.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f19463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f19464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Long f19465c;
        public Long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Boolean f19466e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public b0.e.a f19467f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public b0.e.f f19468g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public b0.e.AbstractC0235e f19469h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public b0.e.c f19470i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public c0<b0.e.d> f19471j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Integer f19472k;

        public a() {
        }

        public a(b0.e eVar) {
            this.f19463a = eVar.e();
            this.f19464b = eVar.g();
            this.f19465c = Long.valueOf(eVar.i());
            this.d = eVar.c();
            this.f19466e = Boolean.valueOf(eVar.k());
            this.f19467f = eVar.a();
            this.f19468g = eVar.j();
            this.f19469h = eVar.h();
            this.f19470i = eVar.b();
            this.f19471j = eVar.d();
            this.f19472k = Integer.valueOf(eVar.f());
        }

        public final h a() {
            String strH = this.f19463a == null ? " generator" : "";
            if (this.f19464b == null) {
                strH = strH.concat(" identifier");
            }
            if (this.f19465c == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " startedAt");
            }
            if (this.f19466e == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " crashed");
            }
            if (this.f19467f == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " app");
            }
            if (this.f19472k == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " generatorType");
            }
            if (strH.isEmpty()) {
                return new h(this.f19463a, this.f19464b, this.f19465c.longValue(), this.d, this.f19466e.booleanValue(), this.f19467f, this.f19468g, this.f19469h, this.f19470i, this.f19471j, this.f19472k.intValue());
            }
            throw new IllegalStateException("Missing required properties:".concat(strH));
        }
    }

    public h() {
        throw null;
    }

    public h(String str, String str2, long j10, Long l10, boolean z10, b0.e.a aVar, b0.e.f fVar, b0.e.AbstractC0235e abstractC0235e, b0.e.c cVar, c0 c0Var, int i10) {
        this.f19453a = str;
        this.f19454b = str2;
        this.f19455c = j10;
        this.d = l10;
        this.f19456e = z10;
        this.f19457f = aVar;
        this.f19458g = fVar;
        this.f19459h = abstractC0235e;
        this.f19460i = cVar;
        this.f19461j = c0Var;
        this.f19462k = i10;
    }

    @Override // yd.b0.e
    public final b0.e.a a() {
        return this.f19457f;
    }

    @Override // yd.b0.e
    public final b0.e.c b() {
        return this.f19460i;
    }

    @Override // yd.b0.e
    public final Long c() {
        return this.d;
    }

    @Override // yd.b0.e
    public final c0<b0.e.d> d() {
        return this.f19461j;
    }

    @Override // yd.b0.e
    public final String e() {
        return this.f19453a;
    }

    public final boolean equals(Object obj) {
        Long l10;
        b0.e.f fVar;
        b0.e.AbstractC0235e abstractC0235e;
        b0.e.c cVar;
        c0<b0.e.d> c0Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.e)) {
            return false;
        }
        b0.e eVar = (b0.e) obj;
        return this.f19453a.equals(eVar.e()) && this.f19454b.equals(eVar.g()) && this.f19455c == eVar.i() && ((l10 = this.d) != null ? l10.equals(eVar.c()) : eVar.c() == null) && this.f19456e == eVar.k() && this.f19457f.equals(eVar.a()) && ((fVar = this.f19458g) != null ? fVar.equals(eVar.j()) : eVar.j() == null) && ((abstractC0235e = this.f19459h) != null ? abstractC0235e.equals(eVar.h()) : eVar.h() == null) && ((cVar = this.f19460i) != null ? cVar.equals(eVar.b()) : eVar.b() == null) && ((c0Var = this.f19461j) != null ? c0Var.equals(eVar.d()) : eVar.d() == null) && this.f19462k == eVar.f();
    }

    @Override // yd.b0.e
    public final int f() {
        return this.f19462k;
    }

    @Override // yd.b0.e
    public final String g() {
        return this.f19454b;
    }

    @Override // yd.b0.e
    public final b0.e.AbstractC0235e h() {
        return this.f19459h;
    }

    public final int hashCode() {
        int iHashCode = (((this.f19453a.hashCode() ^ 1000003) * 1000003) ^ this.f19454b.hashCode()) * 1000003;
        long j10 = this.f19455c;
        int i10 = (iHashCode ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003;
        Long l10 = this.d;
        int iHashCode2 = (((((i10 ^ (l10 == null ? 0 : l10.hashCode())) * 1000003) ^ (this.f19456e ? 1231 : 1237)) * 1000003) ^ this.f19457f.hashCode()) * 1000003;
        b0.e.f fVar = this.f19458g;
        int iHashCode3 = (iHashCode2 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        b0.e.AbstractC0235e abstractC0235e = this.f19459h;
        int iHashCode4 = (iHashCode3 ^ (abstractC0235e == null ? 0 : abstractC0235e.hashCode())) * 1000003;
        b0.e.c cVar = this.f19460i;
        int iHashCode5 = (iHashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        c0<b0.e.d> c0Var = this.f19461j;
        return ((iHashCode5 ^ (c0Var != null ? c0Var.hashCode() : 0)) * 1000003) ^ this.f19462k;
    }

    @Override // yd.b0.e
    public final long i() {
        return this.f19455c;
    }

    @Override // yd.b0.e
    public final b0.e.f j() {
        return this.f19458g;
    }

    @Override // yd.b0.e
    public final boolean k() {
        return this.f19456e;
    }

    @Override // yd.b0.e
    public final a l() {
        return new a(this);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Session{generator=");
        sb2.append(this.f19453a);
        sb2.append(", identifier=");
        sb2.append(this.f19454b);
        sb2.append(", startedAt=");
        sb2.append(this.f19455c);
        sb2.append(", endedAt=");
        sb2.append(this.d);
        sb2.append(", crashed=");
        sb2.append(this.f19456e);
        sb2.append(", app=");
        sb2.append(this.f19457f);
        sb2.append(", user=");
        sb2.append(this.f19458g);
        sb2.append(", os=");
        sb2.append(this.f19459h);
        sb2.append(", device=");
        sb2.append(this.f19460i);
        sb2.append(", events=");
        sb2.append(this.f19461j);
        sb2.append(", generatorType=");
        return a.j.j(sb2, this.f19462k, "}");
    }
}
