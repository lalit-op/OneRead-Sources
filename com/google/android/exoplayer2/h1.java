package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h1 f6148c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6150b;

    static {
        h1 h1Var = new h1(0L, 0L);
        new h1(Long.MAX_VALUE, Long.MAX_VALUE);
        new h1(Long.MAX_VALUE, 0L);
        new h1(0L, Long.MAX_VALUE);
        f6148c = h1Var;
    }

    public h1(long j10, long j11) {
        ka.a.c(j10 >= 0);
        ka.a.c(j11 >= 0);
        this.f6149a = j10;
        this.f6150b = j11;
    }

    public final long a(long j10, long j11, long j12) {
        long j13 = this.f6150b;
        long j14 = this.f6149a;
        if (j14 == 0 && j13 == 0) {
            return j10;
        }
        int i10 = ka.z.f13456a;
        long j15 = j10 - j14;
        if (((j14 ^ j10) & (j10 ^ j15)) < 0) {
            j15 = Long.MIN_VALUE;
        }
        long j16 = j10 + j13;
        if (((j13 ^ j16) & (j10 ^ j16)) < 0) {
            j16 = Long.MAX_VALUE;
        }
        boolean z10 = false;
        boolean z11 = j15 <= j11 && j11 <= j16;
        if (j15 <= j12 && j12 <= j16) {
            z10 = true;
        }
        if (z11 && z10) {
            return Math.abs(j11 - j10) <= Math.abs(j12 - j10) ? j11 : j12;
        }
        if (z11) {
            return j11;
        }
        return z10 ? j12 : j15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h1.class != obj.getClass()) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return this.f6149a == h1Var.f6149a && this.f6150b == h1Var.f6150b;
    }

    public final int hashCode() {
        return (((int) this.f6149a) * 31) + ((int) this.f6150b);
    }
}
