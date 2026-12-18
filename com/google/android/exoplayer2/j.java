package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes.dex */
public final class j implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f6161c;
    public long d = -9223372036854775807L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6162e = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6164g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6165h = -9223372036854775807L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f6168k = 0.97f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f6167j = 1.03f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f6169l = 1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f6170m = -9223372036854775807L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f6163f = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f6166i = -9223372036854775807L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f6171n = -9223372036854775807L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f6172o = -9223372036854775807L;

    public j(long j10, long j11, float f10) {
        this.f6159a = j10;
        this.f6160b = j11;
        this.f6161c = f10;
    }

    public final void a() {
        long j10 = this.d;
        if (j10 != -9223372036854775807L) {
            long j11 = this.f6162e;
            if (j11 != -9223372036854775807L) {
                j10 = j11;
            }
            long j12 = this.f6164g;
            if (j12 != -9223372036854775807L && j10 < j12) {
                j10 = j12;
            }
            long j13 = this.f6165h;
            if (j13 != -9223372036854775807L && j10 > j13) {
                j10 = j13;
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.f6163f == j10) {
            return;
        }
        this.f6163f = j10;
        this.f6166i = j10;
        this.f6171n = -9223372036854775807L;
        this.f6172o = -9223372036854775807L;
        this.f6170m = -9223372036854775807L;
    }
}
