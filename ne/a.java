package ne;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f14876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f14877c;

    public a(String str, long j10, long j11) {
        this.f14875a = str;
        this.f14876b = j10;
        this.f14877c = j11;
    }

    @Override // ne.g
    public final String a() {
        return this.f14875a;
    }

    @Override // ne.g
    public final long b() {
        return this.f14877c;
    }

    @Override // ne.g
    public final long c() {
        return this.f14876b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f14875a.equals(gVar.a()) && this.f14876b == gVar.c() && this.f14877c == gVar.b();
    }

    public final int hashCode() {
        int iHashCode = (this.f14875a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f14876b;
        long j11 = this.f14877c;
        return ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public final String toString() {
        return "InstallationTokenResult{token=" + this.f14875a + ", tokenExpirationTimestamp=" + this.f14876b + ", tokenCreationTimestamp=" + this.f14877c + "}";
    }
}
