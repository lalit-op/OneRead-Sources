package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends b0.e.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19481c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f19482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f19483f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f19484g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f19485h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f19486i;

    public static final class a extends b0.e.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f19487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f19488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f19489c;
        public Long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Long f19490e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Boolean f19491f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Integer f19492g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f19493h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f19494i;

        public final k a() {
            String strH = this.f19487a == null ? " arch" : "";
            if (this.f19488b == null) {
                strH = strH.concat(" model");
            }
            if (this.f19489c == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " cores");
            }
            if (this.d == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " ram");
            }
            if (this.f19490e == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " diskSpace");
            }
            if (this.f19491f == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " simulator");
            }
            if (this.f19492g == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " state");
            }
            if (this.f19493h == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " manufacturer");
            }
            if (this.f19494i == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " modelClass");
            }
            if (strH.isEmpty()) {
                return new k(this.f19487a.intValue(), this.f19488b, this.f19489c.intValue(), this.d.longValue(), this.f19490e.longValue(), this.f19491f.booleanValue(), this.f19492g.intValue(), this.f19493h, this.f19494i);
            }
            throw new IllegalStateException("Missing required properties:".concat(strH));
        }
    }

    public k(int i10, String str, int i11, long j10, long j11, boolean z10, int i12, String str2, String str3) {
        this.f19479a = i10;
        this.f19480b = str;
        this.f19481c = i11;
        this.d = j10;
        this.f19482e = j11;
        this.f19483f = z10;
        this.f19484g = i12;
        this.f19485h = str2;
        this.f19486i = str3;
    }

    @Override // yd.b0.e.c
    public final int a() {
        return this.f19479a;
    }

    @Override // yd.b0.e.c
    public final int b() {
        return this.f19481c;
    }

    @Override // yd.b0.e.c
    public final long c() {
        return this.f19482e;
    }

    @Override // yd.b0.e.c
    public final String d() {
        return this.f19485h;
    }

    @Override // yd.b0.e.c
    public final String e() {
        return this.f19480b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.e.c)) {
            return false;
        }
        b0.e.c cVar = (b0.e.c) obj;
        return this.f19479a == cVar.a() && this.f19480b.equals(cVar.e()) && this.f19481c == cVar.b() && this.d == cVar.g() && this.f19482e == cVar.c() && this.f19483f == cVar.i() && this.f19484g == cVar.h() && this.f19485h.equals(cVar.d()) && this.f19486i.equals(cVar.f());
    }

    @Override // yd.b0.e.c
    public final String f() {
        return this.f19486i;
    }

    @Override // yd.b0.e.c
    public final long g() {
        return this.d;
    }

    @Override // yd.b0.e.c
    public final int h() {
        return this.f19484g;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f19479a ^ 1000003) * 1000003) ^ this.f19480b.hashCode()) * 1000003) ^ this.f19481c) * 1000003;
        long j10 = this.d;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f19482e;
        return ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.f19483f ? 1231 : 1237)) * 1000003) ^ this.f19484g) * 1000003) ^ this.f19485h.hashCode()) * 1000003) ^ this.f19486i.hashCode();
    }

    @Override // yd.b0.e.c
    public final boolean i() {
        return this.f19483f;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Device{arch=");
        sb2.append(this.f19479a);
        sb2.append(", model=");
        sb2.append(this.f19480b);
        sb2.append(", cores=");
        sb2.append(this.f19481c);
        sb2.append(", ram=");
        sb2.append(this.d);
        sb2.append(", diskSpace=");
        sb2.append(this.f19482e);
        sb2.append(", simulator=");
        sb2.append(this.f19483f);
        sb2.append(", state=");
        sb2.append(this.f19484g);
        sb2.append(", manufacturer=");
        sb2.append(this.f19485h);
        sb2.append(", modelClass=");
        return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, this.f19486i, "}");
    }
}
