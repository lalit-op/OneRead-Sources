package i;

import a.j;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f12254c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12256f;

    public g() {
        this(null, 0, null, null, 63);
    }

    public g(String str, int i10, CharSequence charSequence, String str2, int i11) {
        str = (i11 & 1) != 0 ? "" : str;
        i10 = (i11 & 2) != 0 ? 0 : i10;
        charSequence = (i11 & 4) != 0 ? "" : charSequence;
        str2 = (i11 & 8) != 0 ? "" : str2;
        kotlin.jvm.internal.f.f(str, fd.b.t("RWk1bGU=", "9k1AZBho"));
        kotlin.jvm.internal.f.f(charSequence, fd.b.t("B28jdAFudA==", "3TnoY4ux"));
        kotlin.jvm.internal.f.f(str2, fd.b.t("EGFn", "ou2Nwjpy"));
        this.f12252a = str;
        this.f12253b = i10;
        this.f12254c = charSequence;
        this.d = str2;
        this.f12255e = false;
        this.f12256f = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.f.a(this.f12252a, gVar.f12252a) && this.f12253b == gVar.f12253b && kotlin.jvm.internal.f.a(this.f12254c, gVar.f12254c) && kotlin.jvm.internal.f.a(this.d, gVar.d) && this.f12255e == gVar.f12255e && this.f12256f == gVar.f12256f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public final int hashCode() {
        int iG = j.g(this.d, (this.f12254c.hashCode() + (((this.f12252a.hashCode() * 31) + this.f12253b) * 31)) * 31, 31);
        boolean z10 = this.f12255e;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        int i10 = (iG + r3) * 31;
        boolean z11 = this.f12256f;
        return i10 + (z11 ? 1 : z11);
    }

    public final String toString() {
        return fd.b.t("NGEfTgpyN2E8SRZmPCgcaUdsVz0=", "jk3gZ70I") + this.f12252a + fd.b.t("XiAHYwpuPQ==", "L8Da7aOa") + this.f12253b + fd.b.t("XiANbwt0P24kPQ==", "i0RnfrGn") + ((Object) this.f12254c) + fd.b.t("HiBDYR09", "GK27zLpn") + this.d + fd.b.t("ZCA/cyF4BmVeZD0=", "vOHVdvpy") + this.f12255e + fd.b.t("XiAHcy1lNnA2dRQ9", "PdN2QASk") + this.f12256f + ')';
    }
}
