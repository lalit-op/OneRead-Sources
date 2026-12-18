package u5;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f16475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f16476c;
    public final boolean d;

    public b(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f16474a = z10;
        this.f16475b = z11;
        this.f16476c = z12;
        this.d = z13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f16474a == bVar.f16474a && this.f16475b == bVar.f16475b && this.f16476c == bVar.f16476c && this.d == bVar.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean, int] */
    public final int hashCode() {
        boolean z10 = this.f16475b;
        ?? r3 = this.f16474a;
        int i10 = r3;
        if (z10) {
            i10 = r3 + 16;
        }
        int i11 = i10;
        if (this.f16476c) {
            i11 = i10 + 256;
        }
        return this.d ? i11 + 4096 : i11;
    }

    public final String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.f16474a), Boolean.valueOf(this.f16475b), Boolean.valueOf(this.f16476c), Boolean.valueOf(this.d));
    }
}
