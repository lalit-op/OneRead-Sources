package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends b0.e.d.a.b.AbstractC0228a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19517c;
    public final String d;

    public static final class a extends b0.e.d.a.b.AbstractC0228a.AbstractC0229a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f19518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Long f19519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f19520c;
        public String d;

        public final o a() {
            String strH = this.f19518a == null ? " baseAddress" : "";
            if (this.f19519b == null) {
                strH = strH.concat(" size");
            }
            if (this.f19520c == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " name");
            }
            if (strH.isEmpty()) {
                return new o(this.f19518a.longValue(), this.f19519b.longValue(), this.f19520c, this.d);
            }
            throw new IllegalStateException("Missing required properties:".concat(strH));
        }
    }

    public o(long j10, long j11, String str, String str2) {
        this.f19515a = j10;
        this.f19516b = j11;
        this.f19517c = str;
        this.d = str2;
    }

    @Override // yd.b0.e.d.a.b.AbstractC0228a
    public final long a() {
        return this.f19515a;
    }

    @Override // yd.b0.e.d.a.b.AbstractC0228a
    public final String b() {
        return this.f19517c;
    }

    @Override // yd.b0.e.d.a.b.AbstractC0228a
    public final long c() {
        return this.f19516b;
    }

    @Override // yd.b0.e.d.a.b.AbstractC0228a
    public final String d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.e.d.a.b.AbstractC0228a)) {
            return false;
        }
        b0.e.d.a.b.AbstractC0228a abstractC0228a = (b0.e.d.a.b.AbstractC0228a) obj;
        if (this.f19515a == abstractC0228a.a() && this.f19516b == abstractC0228a.c() && this.f19517c.equals(abstractC0228a.b())) {
            String str = this.d;
            String strD = abstractC0228a.d();
            if (str == null) {
                if (strD == null) {
                    return true;
                }
            } else if (str.equals(strD)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f19515a;
        long j11 = this.f19516b;
        int iHashCode = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f19517c.hashCode()) * 1000003;
        String str = this.d;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BinaryImage{baseAddress=");
        sb2.append(this.f19515a);
        sb2.append(", size=");
        sb2.append(this.f19516b);
        sb2.append(", name=");
        sb2.append(this.f19517c);
        sb2.append(", uuid=");
        return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, this.d, "}");
    }
}
