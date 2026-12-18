package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19411c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f19413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f19414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b0.e f19415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b0.d f19416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b0.a f19417j;

    public static final class a extends b0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f19418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f19419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f19420c;
        public String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f19421e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f19422f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public b0.e f19423g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public b0.d f19424h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public b0.a f19425i;

        public a() {
        }

        public a(b0 b0Var) {
            this.f19418a = b0Var.h();
            this.f19419b = b0Var.d();
            this.f19420c = Integer.valueOf(b0Var.g());
            this.d = b0Var.e();
            this.f19421e = b0Var.b();
            this.f19422f = b0Var.c();
            this.f19423g = b0Var.i();
            this.f19424h = b0Var.f();
            this.f19425i = b0Var.a();
        }

        public final b a() {
            String strH = this.f19418a == null ? " sdkVersion" : "";
            if (this.f19419b == null) {
                strH = strH.concat(" gmpAppId");
            }
            if (this.f19420c == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " platform");
            }
            if (this.d == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " installationUuid");
            }
            if (this.f19421e == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " buildVersion");
            }
            if (this.f19422f == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " displayVersion");
            }
            if (strH.isEmpty()) {
                return new b(this.f19418a, this.f19419b, this.f19420c.intValue(), this.d, this.f19421e, this.f19422f, this.f19423g, this.f19424h, this.f19425i);
            }
            throw new IllegalStateException("Missing required properties:".concat(strH));
        }
    }

    public b(String str, String str2, int i10, String str3, String str4, String str5, b0.e eVar, b0.d dVar, b0.a aVar) {
        this.f19410b = str;
        this.f19411c = str2;
        this.d = i10;
        this.f19412e = str3;
        this.f19413f = str4;
        this.f19414g = str5;
        this.f19415h = eVar;
        this.f19416i = dVar;
        this.f19417j = aVar;
    }

    @Override // yd.b0
    public final b0.a a() {
        return this.f19417j;
    }

    @Override // yd.b0
    public final String b() {
        return this.f19413f;
    }

    @Override // yd.b0
    public final String c() {
        return this.f19414g;
    }

    @Override // yd.b0
    public final String d() {
        return this.f19411c;
    }

    @Override // yd.b0
    public final String e() {
        return this.f19412e;
    }

    public final boolean equals(Object obj) {
        b0.e eVar;
        b0.d dVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (this.f19410b.equals(b0Var.h()) && this.f19411c.equals(b0Var.d()) && this.d == b0Var.g() && this.f19412e.equals(b0Var.e()) && this.f19413f.equals(b0Var.b()) && this.f19414g.equals(b0Var.c()) && ((eVar = this.f19415h) != null ? eVar.equals(b0Var.i()) : b0Var.i() == null) && ((dVar = this.f19416i) != null ? dVar.equals(b0Var.f()) : b0Var.f() == null)) {
            b0.a aVar = this.f19417j;
            b0.a aVarA = b0Var.a();
            if (aVar == null) {
                if (aVarA == null) {
                    return true;
                }
            } else if (aVar.equals(aVarA)) {
                return true;
            }
        }
        return false;
    }

    @Override // yd.b0
    public final b0.d f() {
        return this.f19416i;
    }

    @Override // yd.b0
    public final int g() {
        return this.d;
    }

    @Override // yd.b0
    public final String h() {
        return this.f19410b;
    }

    public final int hashCode() {
        int iHashCode = (((((((((((this.f19410b.hashCode() ^ 1000003) * 1000003) ^ this.f19411c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.f19412e.hashCode()) * 1000003) ^ this.f19413f.hashCode()) * 1000003) ^ this.f19414g.hashCode()) * 1000003;
        b0.e eVar = this.f19415h;
        int iHashCode2 = (iHashCode ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        b0.d dVar = this.f19416i;
        int iHashCode3 = (iHashCode2 ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003;
        b0.a aVar = this.f19417j;
        return iHashCode3 ^ (aVar != null ? aVar.hashCode() : 0);
    }

    @Override // yd.b0
    public final b0.e i() {
        return this.f19415h;
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f19410b + ", gmpAppId=" + this.f19411c + ", platform=" + this.d + ", installationUuid=" + this.f19412e + ", buildVersion=" + this.f19413f + ", displayVersion=" + this.f19414g + ", session=" + this.f19415h + ", ndkPayload=" + this.f19416i + ", appExitInfo=" + this.f19417j + "}";
    }
}
