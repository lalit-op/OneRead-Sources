package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u9.n.b f6480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6482c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6485g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f6486h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f6487i;

    public q0(u9.n.b bVar, long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = false;
        ka.a.c(!z13 || z11);
        ka.a.c(!z12 || z11);
        if (!z10 || (!z11 && !z12 && !z13)) {
            z14 = true;
        }
        ka.a.c(z14);
        this.f6480a = bVar;
        this.f6481b = j10;
        this.f6482c = j11;
        this.d = j12;
        this.f6483e = j13;
        this.f6484f = z10;
        this.f6485g = z11;
        this.f6486h = z12;
        this.f6487i = z13;
    }

    public final q0 a(long j10) {
        return j10 == this.f6482c ? this : new q0(this.f6480a, this.f6481b, j10, this.d, this.f6483e, this.f6484f, this.f6485g, this.f6486h, this.f6487i);
    }

    public final q0 b(long j10) {
        return j10 == this.f6481b ? this : new q0(this.f6480a, j10, this.f6482c, this.d, this.f6483e, this.f6484f, this.f6485g, this.f6486h, this.f6487i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q0.class != obj.getClass()) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return this.f6481b == q0Var.f6481b && this.f6482c == q0Var.f6482c && this.d == q0Var.d && this.f6483e == q0Var.f6483e && this.f6484f == q0Var.f6484f && this.f6485g == q0Var.f6485g && this.f6486h == q0Var.f6486h && this.f6487i == q0Var.f6487i && ka.z.a(this.f6480a, q0Var.f6480a);
    }

    public final int hashCode() {
        return ((((((((((((((((this.f6480a.hashCode() + 527) * 31) + ((int) this.f6481b)) * 31) + ((int) this.f6482c)) * 31) + ((int) this.d)) * 31) + ((int) this.f6483e)) * 31) + (this.f6484f ? 1 : 0)) * 31) + (this.f6485g ? 1 : 0)) * 31) + (this.f6486h ? 1 : 0)) * 31) + (this.f6487i ? 1 : 0);
    }
}
