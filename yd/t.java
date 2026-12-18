package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends b0.e.d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Double f19539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19541c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f19542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f19543f;

    public static final class a extends b0.e.d.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Double f19544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f19545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Boolean f19546c;
        public Integer d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Long f19547e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Long f19548f;

        public final t a() {
            String strH = this.f19545b == null ? " batteryVelocity" : "";
            if (this.f19546c == null) {
                strH = strH.concat(" proximityOn");
            }
            if (this.d == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " orientation");
            }
            if (this.f19547e == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " ramUsed");
            }
            if (this.f19548f == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " diskUsed");
            }
            if (strH.isEmpty()) {
                return new t(this.f19544a, this.f19545b.intValue(), this.f19546c.booleanValue(), this.d.intValue(), this.f19547e.longValue(), this.f19548f.longValue());
            }
            throw new IllegalStateException("Missing required properties:".concat(strH));
        }
    }

    public t(Double d, int i10, boolean z10, int i11, long j10, long j11) {
        this.f19539a = d;
        this.f19540b = i10;
        this.f19541c = z10;
        this.d = i11;
        this.f19542e = j10;
        this.f19543f = j11;
    }

    @Override // yd.b0.e.d.c
    public final Double a() {
        return this.f19539a;
    }

    @Override // yd.b0.e.d.c
    public final int b() {
        return this.f19540b;
    }

    @Override // yd.b0.e.d.c
    public final long c() {
        return this.f19543f;
    }

    @Override // yd.b0.e.d.c
    public final int d() {
        return this.d;
    }

    @Override // yd.b0.e.d.c
    public final long e() {
        return this.f19542e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.e.d.c)) {
            return false;
        }
        b0.e.d.c cVar = (b0.e.d.c) obj;
        Double d = this.f19539a;
        if (d != null ? d.equals(cVar.a()) : cVar.a() == null) {
            if (this.f19540b == cVar.b() && this.f19541c == cVar.f() && this.d == cVar.d() && this.f19542e == cVar.e() && this.f19543f == cVar.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // yd.b0.e.d.c
    public final boolean f() {
        return this.f19541c;
    }

    public final int hashCode() {
        Double d = this.f19539a;
        int iHashCode = ((((((((d == null ? 0 : d.hashCode()) ^ 1000003) * 1000003) ^ this.f19540b) * 1000003) ^ (this.f19541c ? 1231 : 1237)) * 1000003) ^ this.d) * 1000003;
        long j10 = this.f19542e;
        long j11 = this.f19543f;
        return ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public final String toString() {
        return "Device{batteryLevel=" + this.f19539a + ", batteryVelocity=" + this.f19540b + ", proximityOn=" + this.f19541c + ", orientation=" + this.d + ", ramUsed=" + this.f19542e + ", diskUsed=" + this.f19543f + "}";
    }
}
