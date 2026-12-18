package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends b0.e.AbstractC0235e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19552c;
    public final boolean d;

    public static final class a extends b0.e.AbstractC0235e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f19553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f19554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f19555c;
        public Boolean d;

        public final v a() {
            String strH = this.f19553a == null ? " platform" : "";
            if (this.f19554b == null) {
                strH = strH.concat(" version");
            }
            if (this.f19555c == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " buildVersion");
            }
            if (this.d == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " jailbroken");
            }
            if (strH.isEmpty()) {
                return new v(this.f19553a.intValue(), this.f19554b, this.f19555c, this.d.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:".concat(strH));
        }
    }

    public v(int i10, String str, String str2, boolean z10) {
        this.f19550a = i10;
        this.f19551b = str;
        this.f19552c = str2;
        this.d = z10;
    }

    @Override // yd.b0.e.AbstractC0235e
    public final String a() {
        return this.f19552c;
    }

    @Override // yd.b0.e.AbstractC0235e
    public final int b() {
        return this.f19550a;
    }

    @Override // yd.b0.e.AbstractC0235e
    public final String c() {
        return this.f19551b;
    }

    @Override // yd.b0.e.AbstractC0235e
    public final boolean d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.e.AbstractC0235e)) {
            return false;
        }
        b0.e.AbstractC0235e abstractC0235e = (b0.e.AbstractC0235e) obj;
        return this.f19550a == abstractC0235e.b() && this.f19551b.equals(abstractC0235e.c()) && this.f19552c.equals(abstractC0235e.a()) && this.d == abstractC0235e.d();
    }

    public final int hashCode() {
        return ((((((this.f19550a ^ 1000003) * 1000003) ^ this.f19551b.hashCode()) * 1000003) ^ this.f19552c.hashCode()) * 1000003) ^ (this.d ? 1231 : 1237);
    }

    public final String toString() {
        return "OperatingSystem{platform=" + this.f19550a + ", version=" + this.f19551b + ", buildVersion=" + this.f19552c + ", jailbroken=" + this.d + "}";
    }
}
