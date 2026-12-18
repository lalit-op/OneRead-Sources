package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends b0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19429c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f19430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f19431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f19432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f19433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c0<b0.a.AbstractC0225a> f19434i;

    public static final class a extends b0.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f19435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f19436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f19437c;
        public Integer d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Long f19438e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Long f19439f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Long f19440g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f19441h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public c0<b0.a.AbstractC0225a> f19442i;

        public final c a() {
            String strH = this.f19435a == null ? " pid" : "";
            if (this.f19436b == null) {
                strH = strH.concat(" processName");
            }
            if (this.f19437c == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " reasonCode");
            }
            if (this.d == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " importance");
            }
            if (this.f19438e == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " pss");
            }
            if (this.f19439f == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " rss");
            }
            if (this.f19440g == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " timestamp");
            }
            if (strH.isEmpty()) {
                return new c(this.f19435a.intValue(), this.f19436b, this.f19437c.intValue(), this.d.intValue(), this.f19438e.longValue(), this.f19439f.longValue(), this.f19440g.longValue(), this.f19441h, this.f19442i);
            }
            throw new IllegalStateException("Missing required properties:".concat(strH));
        }

        public final a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f19436b = str;
            return this;
        }
    }

    public c() {
        throw null;
    }

    public c(int i10, String str, int i11, int i12, long j10, long j11, long j12, String str2, c0 c0Var) {
        this.f19427a = i10;
        this.f19428b = str;
        this.f19429c = i11;
        this.d = i12;
        this.f19430e = j10;
        this.f19431f = j11;
        this.f19432g = j12;
        this.f19433h = str2;
        this.f19434i = c0Var;
    }

    @Override // yd.b0.a
    public final c0<b0.a.AbstractC0225a> a() {
        return this.f19434i;
    }

    @Override // yd.b0.a
    public final int b() {
        return this.d;
    }

    @Override // yd.b0.a
    public final int c() {
        return this.f19427a;
    }

    @Override // yd.b0.a
    public final String d() {
        return this.f19428b;
    }

    @Override // yd.b0.a
    public final long e() {
        return this.f19430e;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.a)) {
            return false;
        }
        b0.a aVar = (b0.a) obj;
        if (this.f19427a == aVar.c() && this.f19428b.equals(aVar.d()) && this.f19429c == aVar.f() && this.d == aVar.b() && this.f19430e == aVar.e() && this.f19431f == aVar.g() && this.f19432g == aVar.h() && ((str = this.f19433h) != null ? str.equals(aVar.i()) : aVar.i() == null)) {
            c0<b0.a.AbstractC0225a> c0Var = this.f19434i;
            c0<b0.a.AbstractC0225a> c0VarA = aVar.a();
            if (c0Var == null) {
                if (c0VarA == null) {
                    return true;
                }
            } else if (c0Var.equals(c0VarA)) {
                return true;
            }
        }
        return false;
    }

    @Override // yd.b0.a
    public final int f() {
        return this.f19429c;
    }

    @Override // yd.b0.a
    public final long g() {
        return this.f19431f;
    }

    @Override // yd.b0.a
    public final long h() {
        return this.f19432g;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f19427a ^ 1000003) * 1000003) ^ this.f19428b.hashCode()) * 1000003) ^ this.f19429c) * 1000003) ^ this.d) * 1000003;
        long j10 = this.f19430e;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f19431f;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f19432g;
        int i12 = (i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        String str = this.f19433h;
        int iHashCode2 = (i12 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        c0<b0.a.AbstractC0225a> c0Var = this.f19434i;
        return iHashCode2 ^ (c0Var != null ? c0Var.hashCode() : 0);
    }

    @Override // yd.b0.a
    public final String i() {
        return this.f19433h;
    }

    public final String toString() {
        return "ApplicationExitInfo{pid=" + this.f19427a + ", processName=" + this.f19428b + ", reasonCode=" + this.f19429c + ", importance=" + this.d + ", pss=" + this.f19430e + ", rss=" + this.f19431f + ", timestamp=" + this.f19432g + ", traceFile=" + this.f19433h + ", buildIdMappingForArch=" + this.f19434i + "}";
    }
}
