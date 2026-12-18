package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends d0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19562c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final td.c f19564f;

    public y(String str, String str2, String str3, String str4, int i10, td.c cVar) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.f19560a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f19561b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.f19562c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.d = str4;
        this.f19563e = i10;
        if (cVar == null) {
            throw new NullPointerException("Null developmentPlatformProvider");
        }
        this.f19564f = cVar;
    }

    @Override // yd.d0.a
    public final String a() {
        return this.f19560a;
    }

    @Override // yd.d0.a
    public final int b() {
        return this.f19563e;
    }

    @Override // yd.d0.a
    public final td.c c() {
        return this.f19564f;
    }

    @Override // yd.d0.a
    public final String d() {
        return this.d;
    }

    @Override // yd.d0.a
    public final String e() {
        return this.f19561b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d0.a)) {
            return false;
        }
        d0.a aVar = (d0.a) obj;
        return this.f19560a.equals(aVar.a()) && this.f19561b.equals(aVar.e()) && this.f19562c.equals(aVar.f()) && this.d.equals(aVar.d()) && this.f19563e == aVar.b() && this.f19564f.equals(aVar.c());
    }

    @Override // yd.d0.a
    public final String f() {
        return this.f19562c;
    }

    public final int hashCode() {
        return ((((((((((this.f19560a.hashCode() ^ 1000003) * 1000003) ^ this.f19561b.hashCode()) * 1000003) ^ this.f19562c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.f19563e) * 1000003) ^ this.f19564f.hashCode();
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.f19560a + ", versionCode=" + this.f19561b + ", versionName=" + this.f19562c + ", installUuid=" + this.d + ", deliveryMechanism=" + this.f19563e + ", developmentPlatformProvider=" + this.f19564f + "}";
    }
}
