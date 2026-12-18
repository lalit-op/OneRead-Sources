package u9;

import alldocumentreader.office.viewer.filereader.viewer.pdf.g0;
import android.net.Uri;
import android.os.Looper;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.l1;
import com.google.android.exoplayer2.n0;

/* JADX INFO: loaded from: classes.dex */
public final class w extends u9.a implements v.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n0 f16673h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n0.g f16674i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ja.h.a f16675j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final u.a f16676k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.d f16677l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.b f16678m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f16679n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f16680o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f16681p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f16682q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f16683r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ja.x f16684s;

    public class a extends f {
        public a(c0 c0Var) {
            super(c0Var);
        }

        @Override // com.google.android.exoplayer2.l1
        public final l1.b f(int i10, l1.b bVar, boolean z10) {
            this.f16570b.f(i10, bVar, z10);
            bVar.f6250f = true;
            return bVar;
        }

        @Override // com.google.android.exoplayer2.l1
        public final l1.c n(int i10, l1.c cVar, long j10) {
            this.f16570b.n(i10, cVar, j10);
            cVar.f6264l = true;
            return cVar;
        }
    }

    public w(n0 n0Var, ja.h.a aVar, u.a aVar2, com.google.android.exoplayer2.drm.d dVar, com.google.android.exoplayer2.upstream.b bVar, int i10) {
        n0.g gVar = n0Var.f6346b;
        gVar.getClass();
        this.f16674i = gVar;
        this.f16673h = n0Var;
        this.f16675j = aVar;
        this.f16676k = aVar2;
        this.f16677l = dVar;
        this.f16678m = bVar;
        this.f16679n = i10;
        this.f16680o = true;
        this.f16681p = -9223372036854775807L;
    }

    @Override // u9.n
    public final n0 c() {
        return this.f16673h;
    }

    @Override // u9.n
    public final void f(l lVar) {
        v vVar = (v) lVar;
        if (vVar.f16649v) {
            for (y yVar : vVar.f16647s) {
                yVar.i();
                DrmSession drmSession = yVar.f16700h;
                if (drmSession != null) {
                    drmSession.c(yVar.f16697e);
                    yVar.f16700h = null;
                    yVar.f16699g = null;
                }
            }
        }
        vVar.f16639k.c(vVar);
        vVar.f16644p.removeCallbacksAndMessages(null);
        vVar.f16645q = null;
        vVar.L = true;
    }

    @Override // u9.n
    public final void g() {
    }

    @Override // u9.n
    public final l k(n.b bVar, ja.b bVar2, long j10) {
        ja.h hVarA = this.f16675j.a();
        ja.x xVar = this.f16684s;
        if (xVar != null) {
            hVarA.b(xVar);
        }
        n0.g gVar = this.f16674i;
        Uri uri = gVar.f6384a;
        ka.a.f(this.f16527g);
        return new v(uri, hVarA, new f6.g((y8.l) ((g0) this.f16676k).f1369b), this.f16677l, new com.google.android.exoplayer2.drm.c.a(this.d.f6064c, 0, bVar), this.f16678m, new t.a(this.f16524c.f16627c, 0, bVar), this, bVar2, gVar.f6387e, this.f16679n);
    }

    @Override // u9.a
    public final void q(ja.x xVar) {
        this.f16684s = xVar;
        com.google.android.exoplayer2.drm.d dVar = this.f16677l;
        dVar.a();
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        u8.x xVar2 = this.f16527g;
        ka.a.f(xVar2);
        dVar.e(looperMyLooper, xVar2);
        t();
    }

    @Override // u9.a
    public final void s() {
        this.f16677l.release();
    }

    public final void t() {
        long j10 = this.f16681p;
        boolean z10 = this.f16682q;
        boolean z11 = this.f16683r;
        n0 n0Var = this.f16673h;
        c0 c0Var = new c0(-9223372036854775807L, -9223372036854775807L, j10, j10, 0L, 0L, z10, false, false, null, n0Var, z11 ? n0Var.f6347c : null);
        r(this.f16680o ? new a(c0Var) : c0Var);
    }

    public final void u(long j10, boolean z10, boolean z11) {
        if (j10 == -9223372036854775807L) {
            j10 = this.f16681p;
        }
        if (!this.f16680o && this.f16681p == j10 && this.f16682q == z10 && this.f16683r == z11) {
            return;
        }
        this.f16681p = j10;
        this.f16682q = z10;
        this.f16683r = z11;
        this.f16680o = false;
        t();
    }
}
