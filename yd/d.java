package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends b0.a.AbstractC0225a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19446c;

    public d(String str, String str2, String str3) {
        this.f19444a = str;
        this.f19445b = str2;
        this.f19446c = str3;
    }

    @Override // yd.b0.a.AbstractC0225a
    public final String a() {
        return this.f19444a;
    }

    @Override // yd.b0.a.AbstractC0225a
    public final String b() {
        return this.f19446c;
    }

    @Override // yd.b0.a.AbstractC0225a
    public final String c() {
        return this.f19445b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.a.AbstractC0225a)) {
            return false;
        }
        b0.a.AbstractC0225a abstractC0225a = (b0.a.AbstractC0225a) obj;
        return this.f19444a.equals(abstractC0225a.a()) && this.f19445b.equals(abstractC0225a.c()) && this.f19446c.equals(abstractC0225a.b());
    }

    public final int hashCode() {
        return ((((this.f19444a.hashCode() ^ 1000003) * 1000003) ^ this.f19445b.hashCode()) * 1000003) ^ this.f19446c.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BuildIdMappingForArch{arch=");
        sb2.append(this.f19444a);
        sb2.append(", libraryName=");
        sb2.append(this.f19445b);
        sb2.append(", buildId=");
        return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, this.f19446c, "}");
    }
}
