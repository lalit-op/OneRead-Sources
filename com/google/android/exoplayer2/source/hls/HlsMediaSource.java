package com.google.android.exoplayer2.source.hls;

import android.os.Looper;
import android.os.SystemClock;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.i0;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.common.collect.ImmutableList;
import ja.x;
import ka.z;
import kotlinx.coroutines.u;
import u9.c0;
import u9.t;

/* JADX INFO: loaded from: classes.dex */
public final class HlsMediaSource extends u9.a implements HlsPlaylistTracker.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f6505h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n0.g f6506i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f6507j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final u f6508k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.d f6509l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.b f6510m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f6511n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f6512o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f6513p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final HlsPlaylistTracker f6514q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f6515r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final n0 f6516s;
    public n0.e t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public x f6517u;

    public static final class Factory implements u9.n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f6518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final x9.a f6519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final n4.m f6520c;
        public final u d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final com.google.android.exoplayer2.drm.a f6521e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final com.google.android.exoplayer2.upstream.a f6522f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f6523g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f6524h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f6525i;

        public Factory(c cVar) {
            this.f6521e = new com.google.android.exoplayer2.drm.a();
            this.f6519b = new x9.a();
            this.f6520c = com.google.android.exoplayer2.source.hls.playlist.a.f6680o;
            this.f6518a = h.f6563a;
            this.f6522f = new com.google.android.exoplayer2.upstream.a();
            this.d = new u();
            this.f6524h = 1;
            this.f6525i = -9223372036854775807L;
            this.f6523g = true;
        }

        public Factory(ja.h.a aVar) {
            this(new c(aVar));
        }
    }

    static {
        i0.a("goog.exo.hls");
    }

    public HlsMediaSource(n0 n0Var, g gVar, d dVar, u uVar, com.google.android.exoplayer2.drm.d dVar2, com.google.android.exoplayer2.upstream.a aVar, com.google.android.exoplayer2.source.hls.playlist.a aVar2, long j10, boolean z10, int i10) {
        n0.g gVar2 = n0Var.f6346b;
        gVar2.getClass();
        this.f6506i = gVar2;
        this.f6516s = n0Var;
        this.t = n0Var.f6347c;
        this.f6507j = gVar;
        this.f6505h = dVar;
        this.f6508k = uVar;
        this.f6509l = dVar2;
        this.f6510m = aVar;
        this.f6514q = aVar2;
        this.f6515r = j10;
        this.f6511n = z10;
        this.f6512o = i10;
        this.f6513p = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static com.google.android.exoplayer2.source.hls.playlist.c.a t(long j10, ImmutableList immutableList) {
        com.google.android.exoplayer2.source.hls.playlist.c.a aVar = null;
        for (int i10 = 0; i10 < immutableList.size(); i10++) {
            com.google.android.exoplayer2.source.hls.playlist.c.a aVar2 = (com.google.android.exoplayer2.source.hls.playlist.c.a) immutableList.get(i10);
            long j11 = aVar2.f6732e;
            if (j11 > j10 || !aVar2.f6722l) {
                if (j11 > j10) {
                    break;
                }
            } else {
                aVar = aVar2;
            }
        }
        return aVar;
    }

    @Override // u9.n
    public final n0 c() {
        return this.f6516s;
    }

    @Override // u9.n
    public final void f(u9.l lVar) {
        k kVar = (k) lVar;
        kVar.f6579b.b(kVar);
        for (m mVar : kVar.t) {
            if (mVar.D) {
                for (m.c cVar : mVar.f6626v) {
                    cVar.i();
                    DrmSession drmSession = cVar.f16700h;
                    if (drmSession != null) {
                        drmSession.c(cVar.f16697e);
                        cVar.f16700h = null;
                        cVar.f16699g = null;
                    }
                }
            }
            mVar.f6615j.c(mVar);
            mVar.f6623r.removeCallbacksAndMessages(null);
            mVar.H = true;
            mVar.f6624s.clear();
        }
        kVar.f6593q = null;
    }

    @Override // u9.n
    public final void g() {
        this.f6514q.k();
    }

    @Override // u9.n
    public final u9.l k(u9.n.b bVar, ja.b bVar2, long j10) {
        t.a aVar = new t.a(this.f16524c.f16627c, 0, bVar);
        com.google.android.exoplayer2.drm.c.a aVar2 = new com.google.android.exoplayer2.drm.c.a(this.d.f6064c, 0, bVar);
        h hVar = this.f6505h;
        HlsPlaylistTracker hlsPlaylistTracker = this.f6514q;
        g gVar = this.f6507j;
        x xVar = this.f6517u;
        com.google.android.exoplayer2.drm.d dVar = this.f6509l;
        com.google.android.exoplayer2.upstream.b bVar3 = this.f6510m;
        u uVar = this.f6508k;
        boolean z10 = this.f6511n;
        int i10 = this.f6512o;
        boolean z11 = this.f6513p;
        u8.x xVar2 = this.f16527g;
        ka.a.f(xVar2);
        return new k(hVar, hlsPlaylistTracker, gVar, xVar, dVar, aVar2, bVar3, aVar, bVar2, uVar, z10, i10, z11, xVar2);
    }

    @Override // u9.a
    public final void q(x xVar) {
        this.f6517u = xVar;
        com.google.android.exoplayer2.drm.d dVar = this.f6509l;
        dVar.a();
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        u8.x xVar2 = this.f16527g;
        ka.a.f(xVar2);
        dVar.e(looperMyLooper, xVar2);
        t.a aVar = new t.a(this.f16524c.f16627c, 0, null);
        this.f6514q.e(this.f6506i.f6384a, aVar, this);
    }

    @Override // u9.a
    public final void s() {
        this.f6514q.stop();
        this.f6509l.release();
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0163 A[PHI: r2
  0x0163: PHI (r2v11 com.google.android.exoplayer2.source.hls.playlist.c$d) = 
  (r2v22 com.google.android.exoplayer2.source.hls.playlist.c$d)
  (r2v23 com.google.android.exoplayer2.source.hls.playlist.c$d)
 binds: [B:67:0x013d, B:73:0x015e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void u(com.google.android.exoplayer2.source.hls.playlist.c cVar) {
        long j10;
        c0 c0Var;
        long jA;
        long j11;
        long jA2;
        long j12;
        boolean z10 = cVar.f6716p;
        long j13 = cVar.f6708h;
        long jH = z10 ? z.H(j13) : -9223372036854775807L;
        int i10 = cVar.d;
        long j14 = (i10 == 2 || i10 == 1) ? jH : -9223372036854775807L;
        HlsPlaylistTracker hlsPlaylistTracker = this.f6514q;
        com.google.android.exoplayer2.source.hls.playlist.d dVarI = hlsPlaylistTracker.i();
        dVarI.getClass();
        a.m mVar = new a.m(dVarI);
        boolean zF = hlsPlaylistTracker.f();
        long j15 = cVar.f6720u;
        boolean z11 = cVar.f6707g;
        ImmutableList immutableList = cVar.f6718r;
        long j16 = jH;
        long jA3 = cVar.f6705e;
        if (zF) {
            long jD = j13 - hlsPlaylistTracker.d();
            boolean z12 = cVar.f6715o;
            long j17 = z12 ? jD + j15 : -9223372036854775807L;
            if (cVar.f6716p) {
                int i11 = z.f13456a;
                long j18 = this.f6515r;
                jA = z.A(j18 == -9223372036854775807L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j18) - (j13 + j15);
            } else {
                jA = 0;
            }
            long j19 = this.t.f6376a;
            com.google.android.exoplayer2.source.hls.playlist.c.e eVar = cVar.f6721v;
            if (j19 != -9223372036854775807L) {
                jA2 = z.A(j19);
            } else {
                if (jA3 != -9223372036854775807L) {
                    j11 = j15 - jA3;
                } else {
                    long j20 = eVar.d;
                    if (j20 == -9223372036854775807L || cVar.f6714n == -9223372036854775807L) {
                        j11 = eVar.f6741c;
                        if (j11 == -9223372036854775807L) {
                            j11 = 3 * cVar.f6713m;
                        }
                    } else {
                        j11 = j20;
                    }
                }
                jA2 = j11 + jA;
            }
            long j21 = j15 + jA;
            long jI = z.i(jA2, jA, j21);
            n0.e eVar2 = this.f6516s.f6347c;
            boolean z13 = eVar2.d == -3.4028235E38f && eVar2.f6379e == -3.4028235E38f && eVar.f6741c == -9223372036854775807L && eVar.d == -9223372036854775807L;
            long jH2 = z.H(jI);
            this.t = new n0.e(jH2, -9223372036854775807L, -9223372036854775807L, z13 ? 1.0f : this.t.d, z13 ? 1.0f : this.t.f6379e);
            if (jA3 == -9223372036854775807L) {
                jA3 = j21 - z.A(jH2);
            }
            if (z11) {
                j12 = jA3;
            } else {
                com.google.android.exoplayer2.source.hls.playlist.c.a aVarT = t(jA3, cVar.f6719s);
                com.google.android.exoplayer2.source.hls.playlist.c.d dVar = aVarT;
                if (aVarT != null) {
                    j12 = dVar.f6732e;
                } else if (immutableList.isEmpty()) {
                    j12 = 0;
                } else {
                    com.google.android.exoplayer2.source.hls.playlist.c.C0063c c0063c = (com.google.android.exoplayer2.source.hls.playlist.c.C0063c) immutableList.get(z.d(immutableList, Long.valueOf(jA3), true));
                    com.google.android.exoplayer2.source.hls.playlist.c.a aVarT2 = t(jA3, c0063c.f6728m);
                    dVar = c0063c;
                    if (aVarT2 != null) {
                        j12 = aVarT2.f6732e;
                    } else {
                        j12 = dVar.f6732e;
                    }
                }
            }
            c0Var = new c0(j14, j16, j17, cVar.f6720u, jD, j12, true, !z12, i10 == 2 && cVar.f6706f, mVar, this.f6516s, this.t);
        } else {
            if (jA3 == -9223372036854775807L || immutableList.isEmpty()) {
                j10 = 0;
            } else {
                j10 = (z11 || jA3 == j15) ? jA3 : ((com.google.android.exoplayer2.source.hls.playlist.c.C0063c) immutableList.get(z.d(immutableList, Long.valueOf(jA3), true))).f6732e;
            }
            long j22 = cVar.f6720u;
            c0Var = new c0(j14, j16, j22, j22, 0L, j10, true, false, true, mVar, this.f6516s, null);
        }
        r(c0Var);
    }
}
