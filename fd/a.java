package fd;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f11327c;

    public a(long j10, long j11, long j12) {
        this.f11325a = j10;
        this.f11326b = j11;
        this.f11327c = j12;
    }

    @Override // fd.g
    public final long a() {
        return this.f11326b;
    }

    @Override // fd.g
    public final long b() {
        return this.f11325a;
    }

    @Override // fd.g
    public final long c() {
        return this.f11327c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f11325a == gVar.b() && this.f11326b == gVar.a() && this.f11327c == gVar.c();
    }

    public final int hashCode() {
        long j10 = this.f11325a;
        long j11 = this.f11326b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f11327c;
        return ((int) ((j12 >>> 32) ^ j12)) ^ i10;
    }

    public final String toString() {
        return "StartupTime{epochMillis=" + this.f11325a + ", elapsedRealtime=" + this.f11326b + ", uptimeMillis=" + this.f11327c + "}";
    }
}
