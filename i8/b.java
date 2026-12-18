package i8;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f12397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12399c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f12400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f12401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f12402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f12403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f12404i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f12405j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f12406k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f12407l;

    public b(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f12397a = num;
        this.f12398b = str;
        this.f12399c = str2;
        this.d = str3;
        this.f12400e = str4;
        this.f12401f = str5;
        this.f12402g = str6;
        this.f12403h = str7;
        this.f12404i = str8;
        this.f12405j = str9;
        this.f12406k = str10;
        this.f12407l = str11;
    }

    @Override // i8.a
    public final String a() {
        return this.f12407l;
    }

    @Override // i8.a
    public final String b() {
        return this.f12405j;
    }

    @Override // i8.a
    public final String c() {
        return this.d;
    }

    @Override // i8.a
    public final String d() {
        return this.f12403h;
    }

    @Override // i8.a
    public final String e() {
        return this.f12399c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        Integer num = this.f12397a;
        if (num != null ? num.equals(aVar.l()) : aVar.l() == null) {
            String str = this.f12398b;
            if (str != null ? str.equals(aVar.i()) : aVar.i() == null) {
                String str2 = this.f12399c;
                if (str2 != null ? str2.equals(aVar.e()) : aVar.e() == null) {
                    String str3 = this.d;
                    if (str3 != null ? str3.equals(aVar.c()) : aVar.c() == null) {
                        String str4 = this.f12400e;
                        if (str4 != null ? str4.equals(aVar.k()) : aVar.k() == null) {
                            String str5 = this.f12401f;
                            if (str5 != null ? str5.equals(aVar.j()) : aVar.j() == null) {
                                String str6 = this.f12402g;
                                if (str6 != null ? str6.equals(aVar.g()) : aVar.g() == null) {
                                    String str7 = this.f12403h;
                                    if (str7 != null ? str7.equals(aVar.d()) : aVar.d() == null) {
                                        String str8 = this.f12404i;
                                        if (str8 != null ? str8.equals(aVar.f()) : aVar.f() == null) {
                                            String str9 = this.f12405j;
                                            if (str9 != null ? str9.equals(aVar.b()) : aVar.b() == null) {
                                                String str10 = this.f12406k;
                                                if (str10 != null ? str10.equals(aVar.h()) : aVar.h() == null) {
                                                    String str11 = this.f12407l;
                                                    String strA = aVar.a();
                                                    if (str11 == null) {
                                                        if (strA == null) {
                                                            return true;
                                                        }
                                                    } else if (str11.equals(strA)) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // i8.a
    public final String f() {
        return this.f12404i;
    }

    @Override // i8.a
    public final String g() {
        return this.f12402g;
    }

    @Override // i8.a
    public final String h() {
        return this.f12406k;
    }

    public final int hashCode() {
        Integer num = this.f12397a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.f12398b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f12399c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f12400e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f12401f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.f12402g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.f12403h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.f12404i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.f12405j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.f12406k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.f12407l;
        return (str11 != null ? str11.hashCode() : 0) ^ iHashCode11;
    }

    @Override // i8.a
    public final String i() {
        return this.f12398b;
    }

    @Override // i8.a
    public final String j() {
        return this.f12401f;
    }

    @Override // i8.a
    public final String k() {
        return this.f12400e;
    }

    @Override // i8.a
    public final Integer l() {
        return this.f12397a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb2.append(this.f12397a);
        sb2.append(", model=");
        sb2.append(this.f12398b);
        sb2.append(", hardware=");
        sb2.append(this.f12399c);
        sb2.append(", device=");
        sb2.append(this.d);
        sb2.append(", product=");
        sb2.append(this.f12400e);
        sb2.append(", osBuild=");
        sb2.append(this.f12401f);
        sb2.append(", manufacturer=");
        sb2.append(this.f12402g);
        sb2.append(", fingerprint=");
        sb2.append(this.f12403h);
        sb2.append(", locale=");
        sb2.append(this.f12404i);
        sb2.append(", country=");
        sb2.append(this.f12405j);
        sb2.append(", mccMnc=");
        sb2.append(this.f12406k);
        sb2.append(", applicationBuild=");
        return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, this.f12407l, "}");
    }
}
