package y5;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18881b;

    public g(String str, int i10) {
        this.f18880a = str;
        this.f18881b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f18881b != gVar.f18881b) {
            return false;
        }
        return this.f18880a.equals(gVar.f18880a);
    }

    public final int hashCode() {
        return (this.f18880a.hashCode() * 31) + this.f18881b;
    }
}
