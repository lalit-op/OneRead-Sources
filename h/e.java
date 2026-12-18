package h;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11672c;
    public boolean d;

    public e(String str, int i10, String str2) {
        fd.b.t("BnU/aQFkA2FdZQ==", "Di48tnCb");
        fd.b.t("AmUsdBFyZQ==", "CzsTwe4C");
        this.f11670a = str;
        this.f11671b = i10;
        this.f11672c = str2;
        this.d = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.f.a(this.f11670a, eVar.f11670a) && this.f11671b == eVar.f11671b && kotlin.jvm.internal.f.a(this.f11672c, eVar.f11672c) && this.d == eVar.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public final int hashCode() {
        int iG = a.j.g(this.f11672c, ((this.f11670a.hashCode() * 31) + this.f11671b) * 31, 31);
        boolean z10 = this.d;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        return iG + r3;
    }

    public final String toString() {
        return fd.b.t("ImUsdBFyKE1fZChsfGI/cg9lMk4jbRY9", "xyddFGbb") + this.f11670a + fd.b.t("XiAHYwpuE2Q9", "aXrDvKSL") + this.f11671b + fd.b.t("XiAIZQR0L3I1PQ==", "LIfHShua") + this.f11672c + fd.b.t("XiAHczZlNmUzdD0=", "A0waN7xD") + this.d + ')';
    }
}
