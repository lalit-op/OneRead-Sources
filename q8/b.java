package q8;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f15472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j8.r f15473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j8.m f15474c;

    public b(long j10, j8.r rVar, j8.m mVar) {
        this.f15472a = j10;
        if (rVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f15473b = rVar;
        if (mVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f15474c = mVar;
    }

    @Override // q8.i
    public final j8.m a() {
        return this.f15474c;
    }

    @Override // q8.i
    public final long b() {
        return this.f15472a;
    }

    @Override // q8.i
    public final j8.r c() {
        return this.f15473b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f15472a == iVar.b() && this.f15473b.equals(iVar.c()) && this.f15474c.equals(iVar.a());
    }

    public final int hashCode() {
        long j10 = this.f15472a;
        return this.f15474c.hashCode() ^ ((((((int) ((j10 >>> 32) ^ j10)) ^ 1000003) * 1000003) ^ this.f15473b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f15472a + ", transportContext=" + this.f15473b + ", event=" + this.f15474c + "}";
    }
}
