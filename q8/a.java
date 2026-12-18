package q8;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15469c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f15470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15471f;

    public a(long j10, int i10, int i11, long j11, int i12) {
        this.f15468b = j10;
        this.f15469c = i10;
        this.d = i11;
        this.f15470e = j11;
        this.f15471f = i12;
    }

    @Override // q8.e
    public final int a() {
        return this.d;
    }

    @Override // q8.e
    public final long b() {
        return this.f15470e;
    }

    @Override // q8.e
    public final int c() {
        return this.f15469c;
    }

    @Override // q8.e
    public final int d() {
        return this.f15471f;
    }

    @Override // q8.e
    public final long e() {
        return this.f15468b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f15468b == eVar.e() && this.f15469c == eVar.c() && this.d == eVar.a() && this.f15470e == eVar.b() && this.f15471f == eVar.d();
    }

    public final int hashCode() {
        long j10 = this.f15468b;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f15469c) * 1000003) ^ this.d) * 1000003;
        long j11 = this.f15470e;
        return this.f15471f ^ ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb2.append(this.f15468b);
        sb2.append(", loadBatchSize=");
        sb2.append(this.f15469c);
        sb2.append(", criticalSectionEnterTimeoutMs=");
        sb2.append(this.d);
        sb2.append(", eventCleanUpAge=");
        sb2.append(this.f15470e);
        sb2.append(", maxBlobByteSizePerRow=");
        return a.j.j(sb2, this.f15471f, "}");
    }
}
