package i8;

/* JADX INFO: loaded from: classes.dex */
public final class f extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12427a;

    public f(long j10) {
        this.f12427a = j10;
    }

    @Override // i8.j
    public final long b() {
        return this.f12427a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof j) && this.f12427a == ((j) obj).b();
    }

    public final int hashCode() {
        long j10 = this.f12427a;
        return 1000003 ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public final String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f12427a + "}";
    }
}
