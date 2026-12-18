package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends b0.e.d.a.b.AbstractC0231d.AbstractC0232a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19533c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19534e;

    public static final class a extends b0.e.d.a.b.AbstractC0231d.AbstractC0232a.AbstractC0233a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f19535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f19536b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f19537c;
        public Long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Integer f19538e;

        public final s a() {
            String strH = this.f19535a == null ? " pc" : "";
            if (this.f19536b == null) {
                strH = strH.concat(" symbol");
            }
            if (this.d == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " offset");
            }
            if (this.f19538e == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " importance");
            }
            if (strH.isEmpty()) {
                return new s(this.f19535a.longValue(), this.f19536b, this.f19537c, this.d.longValue(), this.f19538e.intValue());
            }
            throw new IllegalStateException("Missing required properties:".concat(strH));
        }
    }

    public s(long j10, String str, String str2, long j11, int i10) {
        this.f19531a = j10;
        this.f19532b = str;
        this.f19533c = str2;
        this.d = j11;
        this.f19534e = i10;
    }

    @Override // yd.b0.e.d.a.b.AbstractC0231d.AbstractC0232a
    public final String a() {
        return this.f19533c;
    }

    @Override // yd.b0.e.d.a.b.AbstractC0231d.AbstractC0232a
    public final int b() {
        return this.f19534e;
    }

    @Override // yd.b0.e.d.a.b.AbstractC0231d.AbstractC0232a
    public final long c() {
        return this.d;
    }

    @Override // yd.b0.e.d.a.b.AbstractC0231d.AbstractC0232a
    public final long d() {
        return this.f19531a;
    }

    @Override // yd.b0.e.d.a.b.AbstractC0231d.AbstractC0232a
    public final String e() {
        return this.f19532b;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.e.d.a.b.AbstractC0231d.AbstractC0232a)) {
            return false;
        }
        b0.e.d.a.b.AbstractC0231d.AbstractC0232a abstractC0232a = (b0.e.d.a.b.AbstractC0231d.AbstractC0232a) obj;
        return this.f19531a == abstractC0232a.d() && this.f19532b.equals(abstractC0232a.e()) && ((str = this.f19533c) != null ? str.equals(abstractC0232a.a()) : abstractC0232a.a() == null) && this.d == abstractC0232a.c() && this.f19534e == abstractC0232a.b();
    }

    public final int hashCode() {
        long j10 = this.f19531a;
        int iHashCode = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f19532b.hashCode()) * 1000003;
        String str = this.f19533c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j11 = this.d;
        return this.f19534e ^ ((iHashCode2 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Frame{pc=");
        sb2.append(this.f19531a);
        sb2.append(", symbol=");
        sb2.append(this.f19532b);
        sb2.append(", file=");
        sb2.append(this.f19533c);
        sb2.append(", offset=");
        sb2.append(this.d);
        sb2.append(", importance=");
        return a.j.j(sb2, this.f19534e, "}");
    }
}
