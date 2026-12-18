package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends b0.e.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0.e.d.a f19497c;
    public final b0.e.d.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b0.e.d.AbstractC0234d f19498e;

    public static final class a extends b0.e.d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f19499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f19500b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b0.e.d.a f19501c;
        public b0.e.d.c d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public b0.e.d.AbstractC0234d f19502e;

        public a() {
        }

        public a(b0.e.d dVar) {
            this.f19499a = Long.valueOf(dVar.d());
            this.f19500b = dVar.e();
            this.f19501c = dVar.a();
            this.d = dVar.b();
            this.f19502e = dVar.c();
        }

        public final l a() {
            String strH = this.f19499a == null ? " timestamp" : "";
            if (this.f19500b == null) {
                strH = strH.concat(" type");
            }
            if (this.f19501c == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " app");
            }
            if (this.d == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " device");
            }
            if (strH.isEmpty()) {
                return new l(this.f19499a.longValue(), this.f19500b, this.f19501c, this.d, this.f19502e);
            }
            throw new IllegalStateException("Missing required properties:".concat(strH));
        }
    }

    public l(long j10, String str, b0.e.d.a aVar, b0.e.d.c cVar, b0.e.d.AbstractC0234d abstractC0234d) {
        this.f19495a = j10;
        this.f19496b = str;
        this.f19497c = aVar;
        this.d = cVar;
        this.f19498e = abstractC0234d;
    }

    @Override // yd.b0.e.d
    public final b0.e.d.a a() {
        return this.f19497c;
    }

    @Override // yd.b0.e.d
    public final b0.e.d.c b() {
        return this.d;
    }

    @Override // yd.b0.e.d
    public final b0.e.d.AbstractC0234d c() {
        return this.f19498e;
    }

    @Override // yd.b0.e.d
    public final long d() {
        return this.f19495a;
    }

    @Override // yd.b0.e.d
    public final String e() {
        return this.f19496b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.e.d)) {
            return false;
        }
        b0.e.d dVar = (b0.e.d) obj;
        if (this.f19495a == dVar.d() && this.f19496b.equals(dVar.e()) && this.f19497c.equals(dVar.a()) && this.d.equals(dVar.b())) {
            b0.e.d.AbstractC0234d abstractC0234d = this.f19498e;
            b0.e.d.AbstractC0234d abstractC0234dC = dVar.c();
            if (abstractC0234d == null) {
                if (abstractC0234dC == null) {
                    return true;
                }
            } else if (abstractC0234d.equals(abstractC0234dC)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f19495a;
        int iHashCode = (((((((((int) ((j10 >>> 32) ^ j10)) ^ 1000003) * 1000003) ^ this.f19496b.hashCode()) * 1000003) ^ this.f19497c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        b0.e.d.AbstractC0234d abstractC0234d = this.f19498e;
        return (abstractC0234d == null ? 0 : abstractC0234d.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return "Event{timestamp=" + this.f19495a + ", type=" + this.f19496b + ", app=" + this.f19497c + ", device=" + this.d + ", log=" + this.f19498e + "}";
    }
}
