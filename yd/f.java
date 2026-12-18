package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends b0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0<b0.d.a> f19449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19450b;

    public f() {
        throw null;
    }

    public f(c0 c0Var, String str) {
        this.f19449a = c0Var;
        this.f19450b = str;
    }

    @Override // yd.b0.d
    public final c0<b0.d.a> a() {
        return this.f19449a;
    }

    @Override // yd.b0.d
    public final String b() {
        return this.f19450b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.d)) {
            return false;
        }
        b0.d dVar = (b0.d) obj;
        if (this.f19449a.equals(dVar.a())) {
            String str = this.f19450b;
            String strB = dVar.b();
            if (str == null) {
                if (strB == null) {
                    return true;
                }
            } else if (str.equals(strB)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f19449a.hashCode() ^ 1000003) * 1000003;
        String str = this.f19450b;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FilesPayload{files=");
        sb2.append(this.f19449a);
        sb2.append(", orgId=");
        return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, this.f19450b, "}");
    }
}
