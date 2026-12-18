package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends b0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19448b;

    public e(String str, String str2) {
        this.f19447a = str;
        this.f19448b = str2;
    }

    @Override // yd.b0.c
    public final String a() {
        return this.f19447a;
    }

    @Override // yd.b0.c
    public final String b() {
        return this.f19448b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.c)) {
            return false;
        }
        b0.c cVar = (b0.c) obj;
        return this.f19447a.equals(cVar.a()) && this.f19448b.equals(cVar.b());
    }

    public final int hashCode() {
        return ((this.f19447a.hashCode() ^ 1000003) * 1000003) ^ this.f19448b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CustomAttribute{key=");
        sb2.append(this.f19447a);
        sb2.append(", value=");
        return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, this.f19448b, "}");
    }
}
