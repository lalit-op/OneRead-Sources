package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends b0.e.d.a.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19527c;

    public q(String str, String str2, long j10) {
        this.f19525a = str;
        this.f19526b = str2;
        this.f19527c = j10;
    }

    @Override // yd.b0.e.d.a.b.c
    public final long a() {
        return this.f19527c;
    }

    @Override // yd.b0.e.d.a.b.c
    public final String b() {
        return this.f19526b;
    }

    @Override // yd.b0.e.d.a.b.c
    public final String c() {
        return this.f19525a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.e.d.a.b.c)) {
            return false;
        }
        b0.e.d.a.b.c cVar = (b0.e.d.a.b.c) obj;
        return this.f19525a.equals(cVar.c()) && this.f19526b.equals(cVar.b()) && this.f19527c == cVar.a();
    }

    public final int hashCode() {
        int iHashCode = (((this.f19525a.hashCode() ^ 1000003) * 1000003) ^ this.f19526b.hashCode()) * 1000003;
        long j10 = this.f19527c;
        return iHashCode ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public final String toString() {
        return "Signal{name=" + this.f19525a + ", code=" + this.f19526b + ", address=" + this.f19527c + "}";
    }
}
