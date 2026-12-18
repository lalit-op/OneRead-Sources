package com.google.android.exoplayer2;

import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class x0 {
    public static final u9.n.b t = new u9.n.b(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f6903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u9.n.b f6904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6905c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ExoPlaybackException f6907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6908g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u9.f0 f6909h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ia.o f6910i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<k9.a> f6911j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final u9.n.b f6912k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f6913l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f6914m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final y0 f6915n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f6916o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f6917p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f6918q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile long f6919r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile long f6920s;

    public x0(l1 l1Var, u9.n.b bVar, long j10, long j11, int i10, ExoPlaybackException exoPlaybackException, boolean z10, u9.f0 f0Var, ia.o oVar, List<k9.a> list, u9.n.b bVar2, boolean z11, int i11, y0 y0Var, long j12, long j13, long j14, boolean z12, boolean z13) {
        this.f6903a = l1Var;
        this.f6904b = bVar;
        this.f6905c = j10;
        this.d = j11;
        this.f6906e = i10;
        this.f6907f = exoPlaybackException;
        this.f6908g = z10;
        this.f6909h = f0Var;
        this.f6910i = oVar;
        this.f6911j = list;
        this.f6912k = bVar2;
        this.f6913l = z11;
        this.f6914m = i11;
        this.f6915n = y0Var;
        this.f6918q = j12;
        this.f6919r = j13;
        this.f6920s = j14;
        this.f6916o = z12;
        this.f6917p = z13;
    }

    public static x0 h(ia.o oVar) {
        l1.a aVar = l1.f6245a;
        u9.n.b bVar = t;
        return new x0(aVar, bVar, -9223372036854775807L, 0L, 1, null, false, u9.f0.d, oVar, ImmutableList.of(), bVar, false, 0, y0.d, 0L, 0L, 0L, false, false);
    }

    public final x0 a(u9.n.b bVar) {
        return new x0(this.f6903a, this.f6904b, this.f6905c, this.d, this.f6906e, this.f6907f, this.f6908g, this.f6909h, this.f6910i, this.f6911j, bVar, this.f6913l, this.f6914m, this.f6915n, this.f6918q, this.f6919r, this.f6920s, this.f6916o, this.f6917p);
    }

    public final x0 b(u9.n.b bVar, long j10, long j11, long j12, long j13, u9.f0 f0Var, ia.o oVar, List<k9.a> list) {
        return new x0(this.f6903a, bVar, j11, j12, this.f6906e, this.f6907f, this.f6908g, f0Var, oVar, list, this.f6912k, this.f6913l, this.f6914m, this.f6915n, this.f6918q, j13, j10, this.f6916o, this.f6917p);
    }

    public final x0 c(boolean z10) {
        return new x0(this.f6903a, this.f6904b, this.f6905c, this.d, this.f6906e, this.f6907f, this.f6908g, this.f6909h, this.f6910i, this.f6911j, this.f6912k, this.f6913l, this.f6914m, this.f6915n, this.f6918q, this.f6919r, this.f6920s, z10, this.f6917p);
    }

    public final x0 d(int i10, boolean z10) {
        return new x0(this.f6903a, this.f6904b, this.f6905c, this.d, this.f6906e, this.f6907f, this.f6908g, this.f6909h, this.f6910i, this.f6911j, this.f6912k, z10, i10, this.f6915n, this.f6918q, this.f6919r, this.f6920s, this.f6916o, this.f6917p);
    }

    public final x0 e(ExoPlaybackException exoPlaybackException) {
        return new x0(this.f6903a, this.f6904b, this.f6905c, this.d, this.f6906e, exoPlaybackException, this.f6908g, this.f6909h, this.f6910i, this.f6911j, this.f6912k, this.f6913l, this.f6914m, this.f6915n, this.f6918q, this.f6919r, this.f6920s, this.f6916o, this.f6917p);
    }

    public final x0 f(int i10) {
        return new x0(this.f6903a, this.f6904b, this.f6905c, this.d, i10, this.f6907f, this.f6908g, this.f6909h, this.f6910i, this.f6911j, this.f6912k, this.f6913l, this.f6914m, this.f6915n, this.f6918q, this.f6919r, this.f6920s, this.f6916o, this.f6917p);
    }

    public final x0 g(l1 l1Var) {
        return new x0(l1Var, this.f6904b, this.f6905c, this.d, this.f6906e, this.f6907f, this.f6908g, this.f6909h, this.f6910i, this.f6911j, this.f6912k, this.f6913l, this.f6914m, this.f6915n, this.f6918q, this.f6919r, this.f6920s, this.f6916o, this.f6917p);
    }
}
