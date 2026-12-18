package y8;

/* JADX INFO: loaded from: classes.dex */
public class d implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18984c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f18987g;

    public d(long j10, long j11, int i10, int i11, boolean z10) {
        long jMax;
        this.f18982a = j10;
        this.f18983b = j11;
        this.f18984c = i11 == -1 ? 1 : i11;
        this.f18985e = i10;
        this.f18987g = z10;
        if (j10 == -1) {
            this.d = -1L;
            jMax = -9223372036854775807L;
        } else {
            long j12 = j10 - j11;
            this.d = j12;
            jMax = ((Math.max(0L, j12) * 8) * 1000000) / ((long) i10);
        }
        this.f18986f = jMax;
    }

    @Override // y8.u
    public final boolean c() {
        return this.d != -1 || this.f18987g;
    }

    @Override // y8.u
    public final u.a h(long j10) {
        long j11 = this.f18983b;
        long j12 = this.d;
        if (j12 == -1 && !this.f18987g) {
            v vVar = new v(0L, j11);
            return new u.a(vVar, vVar);
        }
        int i10 = this.f18985e;
        long j13 = this.f18984c;
        long jMin = (((((long) i10) * j10) / 8000000) / j13) * j13;
        if (j12 != -1) {
            jMin = Math.min(jMin, j12 - j13);
        }
        long jMax = Math.max(jMin, 0L) + j11;
        long jMax2 = ((Math.max(0L, jMax - j11) * 8) * 1000000) / ((long) i10);
        v vVar2 = new v(jMax2, jMax);
        if (j12 != -1 && jMax2 < j10) {
            long j14 = j13 + jMax;
            if (j14 < this.f18982a) {
                return new u.a(vVar2, new v(((Math.max(0L, j14 - j11) * 8) * 1000000) / ((long) i10), j14));
            }
        }
        return new u.a(vVar2, vVar2);
    }

    @Override // y8.u
    public final long i() {
        return this.f18986f;
    }
}
