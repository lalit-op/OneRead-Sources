package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends b0.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19475c;
    public final b0.e.a.AbstractC0226a d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f19477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f19478g;

    public i(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f19473a = str;
        this.f19474b = str2;
        this.f19475c = str3;
        this.f19476e = str4;
        this.f19477f = str5;
        this.f19478g = str6;
    }

    @Override // yd.b0.e.a
    public final String a() {
        return this.f19477f;
    }

    @Override // yd.b0.e.a
    public final String b() {
        return this.f19478g;
    }

    @Override // yd.b0.e.a
    public final String c() {
        return this.f19475c;
    }

    @Override // yd.b0.e.a
    public final String d() {
        return this.f19473a;
    }

    @Override // yd.b0.e.a
    public final String e() {
        return this.f19476e;
    }

    public final boolean equals(Object obj) {
        String str;
        b0.e.a.AbstractC0226a abstractC0226a;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.e.a)) {
            return false;
        }
        b0.e.a aVar = (b0.e.a) obj;
        if (this.f19473a.equals(aVar.d()) && this.f19474b.equals(aVar.g()) && ((str = this.f19475c) != null ? str.equals(aVar.c()) : aVar.c() == null) && ((abstractC0226a = this.d) != null ? abstractC0226a.equals(aVar.f()) : aVar.f() == null) && ((str2 = this.f19476e) != null ? str2.equals(aVar.e()) : aVar.e() == null) && ((str3 = this.f19477f) != null ? str3.equals(aVar.a()) : aVar.a() == null)) {
            String str4 = this.f19478g;
            String strB = aVar.b();
            if (str4 == null) {
                if (strB == null) {
                    return true;
                }
            } else if (str4.equals(strB)) {
                return true;
            }
        }
        return false;
    }

    @Override // yd.b0.e.a
    public final b0.e.a.AbstractC0226a f() {
        return this.d;
    }

    @Override // yd.b0.e.a
    public final String g() {
        return this.f19474b;
    }

    public final int hashCode() {
        int iHashCode = (((this.f19473a.hashCode() ^ 1000003) * 1000003) ^ this.f19474b.hashCode()) * 1000003;
        String str = this.f19475c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        b0.e.a.AbstractC0226a abstractC0226a = this.d;
        int iHashCode3 = (iHashCode2 ^ (abstractC0226a == null ? 0 : abstractC0226a.hashCode())) * 1000003;
        String str2 = this.f19476e;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f19477f;
        int iHashCode5 = (iHashCode4 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f19478g;
        return iHashCode5 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Application{identifier=");
        sb2.append(this.f19473a);
        sb2.append(", version=");
        sb2.append(this.f19474b);
        sb2.append(", displayVersion=");
        sb2.append(this.f19475c);
        sb2.append(", organization=");
        sb2.append(this.d);
        sb2.append(", installationUuid=");
        sb2.append(this.f19476e);
        sb2.append(", developmentPlatform=");
        sb2.append(this.f19477f);
        sb2.append(", developmentPlatformVersion=");
        return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, this.f19478g, "}");
    }
}
