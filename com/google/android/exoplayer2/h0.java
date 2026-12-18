package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements Handler.Callback, u9.l.a, v0.d, l.a, a1.a {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public int E;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public g K;
    public long L;
    public int M;
    public boolean N;
    public ExoPlaybackException O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d1[] f6108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<d1> f6109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e1[] f6110c;
    public final ia.n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ia.o f6111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m0 f6112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ja.d f6113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ka.j f6114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HandlerThread f6115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Looper f6116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l1.c f6117k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l1.b f6118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f6119m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f6120n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final l f6121o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList<c> f6122p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ka.c f6123q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final e f6124r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final s0 f6125s;
    public final v0 t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final l0 f6126u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final long f6127v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public h1 f6128w;
    public x0 x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public d f6129y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f6130z;
    public boolean F = false;
    public long P = -9223372036854775807L;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<v0.c> f6131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final u9.b0 f6132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6133c;
        public final long d;

        public a(ArrayList arrayList, u9.b0 b0Var, int i10, long j10) {
            this.f6131a = arrayList;
            this.f6132b = b0Var;
            this.f6133c = i10;
            this.d = j10;
        }
    }

    public static class b {
    }

    public static final class c implements Comparable<c> {
        public c() {
            throw null;
        }

        @Override // java.lang.Comparable
        public final int compareTo(c cVar) {
            cVar.getClass();
            return 0;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f6134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public x0 f6135b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6136c;
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f6137e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f6138f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6139g;

        public d(x0 x0Var) {
            this.f6135b = x0Var;
        }

        public final void a(int i10) {
            this.f6134a |= i10 > 0;
            this.f6136c += i10;
        }
    }

    public interface e {
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u9.n.b f6140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f6141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f6142c;
        public final boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f6143e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f6144f;

        public f(u9.n.b bVar, long j10, long j11, boolean z10, boolean z11, boolean z12) {
            this.f6140a = bVar;
            this.f6141b = j10;
            this.f6142c = j11;
            this.d = z10;
            this.f6143e = z11;
            this.f6144f = z12;
        }
    }

    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l1 f6145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f6147c;

        public g(l1 l1Var, int i10, long j10) {
            this.f6145a = l1Var;
            this.f6146b = i10;
            this.f6147c = j10;
        }
    }

    public h0(d1[] d1VarArr, ia.n nVar, ia.o oVar, m0 m0Var, ja.d dVar, int i10, u8.a aVar, h1 h1Var, j jVar, long j10, boolean z10, Looper looper, ka.c cVar, s6.b bVar, u8.x xVar) {
        this.f6124r = bVar;
        this.f6108a = d1VarArr;
        this.d = nVar;
        this.f6111e = oVar;
        this.f6112f = m0Var;
        this.f6113g = dVar;
        this.E = i10;
        this.f6128w = h1Var;
        this.f6126u = jVar;
        this.f6127v = j10;
        this.A = z10;
        this.f6123q = cVar;
        this.f6119m = m0Var.c();
        this.f6120n = m0Var.b();
        x0 x0VarH = x0.h(oVar);
        this.x = x0VarH;
        this.f6129y = new d(x0VarH);
        this.f6110c = new e1[d1VarArr.length];
        for (int i11 = 0; i11 < d1VarArr.length; i11++) {
            d1VarArr[i11].j(i11, xVar);
            this.f6110c[i11] = d1VarArr[i11].m();
        }
        this.f6121o = new l(this, cVar);
        this.f6122p = new ArrayList<>();
        this.f6109b = Collections.newSetFromMap(new IdentityHashMap());
        this.f6117k = new l1.c();
        this.f6118l = new l1.b();
        nVar.f12599a = dVar;
        this.N = true;
        Handler handler = new Handler(looper);
        this.f6125s = new s0(aVar, handler);
        this.t = new v0(this, aVar, handler, xVar);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f6115i = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f6116j = looper2;
        this.f6114h = cVar.c(looper2, this);
    }

    public static Pair<Object, Long> G(l1 l1Var, g gVar, boolean z10, int i10, boolean z11, l1.c cVar, l1.b bVar) {
        Object objH;
        l1 l1Var2 = gVar.f6145a;
        if (l1Var.p()) {
            return null;
        }
        l1 l1Var3 = l1Var2.p() ? l1Var : l1Var2;
        try {
            Pair<Object, Long> pairI = l1Var3.i(cVar, bVar, gVar.f6146b, gVar.f6147c);
            if (l1Var.equals(l1Var3)) {
                return pairI;
            }
            if (l1Var.b(pairI.first) != -1) {
                return (l1Var3.g(pairI.first, bVar).f6250f && l1Var3.m(bVar.f6248c, cVar).f6267o == l1Var3.b(pairI.first)) ? l1Var.i(cVar, bVar, l1Var.g(pairI.first, bVar).f6248c, gVar.f6147c) : pairI;
            }
            if (z10 && (objH = H(cVar, bVar, i10, z11, pairI.first, l1Var3, l1Var)) != null) {
                return l1Var.i(cVar, bVar, l1Var.g(objH, bVar).f6248c, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    public static Object H(l1.c cVar, l1.b bVar, int i10, boolean z10, Object obj, l1 l1Var, l1 l1Var2) {
        int iB = l1Var.b(obj);
        int iH = l1Var.h();
        int iD = iB;
        int iB2 = -1;
        for (int i11 = 0; i11 < iH && iB2 == -1; i11++) {
            iD = l1Var.d(iD, bVar, cVar, i10, z10);
            if (iD == -1) {
                break;
            }
            iB2 = l1Var2.b(l1Var.l(iD));
        }
        if (iB2 == -1) {
            return null;
        }
        return l1Var2.l(iB2);
    }

    public static void N(d1 d1Var, long j10) {
        d1Var.l();
        if (d1Var instanceof y9.l) {
            y9.l lVar = (y9.l) d1Var;
            ka.a.e(lVar.f6100k);
            lVar.A = j10;
        }
    }

    public static boolean r(d1 d1Var) {
        return d1Var.getState() != 0;
    }

    public final void A(int i10, int i11, u9.b0 b0Var) {
        this.f6129y.a(1);
        v0 v0Var = this.t;
        v0Var.getClass();
        ka.a.c(i10 >= 0 && i10 <= i11 && i11 <= v0Var.f6833b.size());
        v0Var.f6840j = b0Var;
        v0Var.f(i10, i11);
        l(v0Var.b(), false);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0041 A[EDGE_INSN: B:20:0x0041->B:21:0x0042 BREAK  A[LOOP:1: B:13:0x0032->B:18:0x003c]] */
    public final void B() throws ExoPlaybackException {
        boolean z10;
        float f10 = this.f6121o.f().f6923a;
        s0 s0Var = this.f6125s;
        p0 p0Var = s0Var.f6499h;
        p0 p0Var2 = s0Var.f6500i;
        boolean z11 = true;
        for (p0 p0Var3 = p0Var; p0Var3 != null && p0Var3.d; p0Var3 = p0Var3.f6475l) {
            ia.o oVarG = p0Var3.g(f10, this.x.f6903a);
            ia.o oVar = p0Var3.f6477n;
            if (oVar == null) {
                z10 = false;
                break;
            }
            int length = oVar.f12602c.length;
            ia.f[] fVarArr = oVarG.f12602c;
            if (length != fVarArr.length) {
                z10 = false;
                break;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= fVarArr.length) {
                    z10 = true;
                    break;
                } else {
                    if (!oVarG.a(oVar, i10)) {
                        z10 = false;
                        break;
                    }
                    i10++;
                }
            }
            if (!z10) {
                s0 s0Var2 = this.f6125s;
                if (z11) {
                    p0 p0Var4 = s0Var2.f6499h;
                    boolean zK = s0Var2.k(p0Var4);
                    boolean[] zArr = new boolean[this.f6108a.length];
                    long jA = p0Var4.a(oVarG, this.x.f6920s, zK, zArr);
                    x0 x0Var = this.x;
                    boolean z12 = (x0Var.f6906e == 4 || jA == x0Var.f6920s) ? false : true;
                    x0 x0Var2 = this.x;
                    this.x = p(x0Var2.f6904b, jA, x0Var2.f6905c, x0Var2.d, z12, 5);
                    if (z12) {
                        E(jA);
                    }
                    boolean[] zArr2 = new boolean[this.f6108a.length];
                    int i11 = 0;
                    while (true) {
                        d1[] d1VarArr = this.f6108a;
                        if (i11 >= d1VarArr.length) {
                            break;
                        }
                        d1 d1Var = d1VarArr[i11];
                        boolean zR = r(d1Var);
                        zArr2[i11] = zR;
                        u9.z zVar = p0Var4.f6467c[i11];
                        if (zR) {
                            if (zVar != d1Var.e()) {
                                b(d1Var);
                            } else if (zArr[i11]) {
                                d1Var.u(this.L);
                            }
                        }
                        i11++;
                    }
                    d(zArr2);
                } else {
                    s0Var2.k(p0Var3);
                    if (p0Var3.d) {
                        p0Var3.a(oVarG, Math.max(p0Var3.f6469f.f6481b, this.L - p0Var3.f6478o), false, new boolean[p0Var3.f6472i.length]);
                    }
                }
                k(true);
                if (this.x.f6906e != 4) {
                    t();
                    e0();
                    this.f6114h.i(2);
                    return;
                }
                return;
            }
            if (p0Var3 == p0Var2) {
                z11 = false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0097  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c8 A[PHI: r4 r5 r8
  0x00c8: PHI (r4v4 u9.n$b) = (r4v3 u9.n$b), (r4v10 u9.n$b) binds: [B:39:0x009b, B:41:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00c8: PHI (r5v2 long) = (r5v1 long), (r5v5 long) binds: [B:39:0x009b, B:41:0x00c0] A[DONT_GENERATE, DONT_INLINE]
  0x00c8: PHI (r8v2 long) = (r8v1 long), (r8v4 long) binds: [B:39:0x009b, B:41:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    public final void C(boolean z10, boolean z11, boolean z12, boolean z13) {
        long j10;
        u9.n.b bVar;
        long j11;
        long j12;
        this.f6114h.c();
        this.O = null;
        this.C = false;
        l lVar = this.f6121o;
        lVar.f6244f = false;
        ka.s sVar = lVar.f6240a;
        if (sVar.f13443b) {
            sVar.a(sVar.n());
            sVar.f13443b = false;
        }
        this.L = 1000000000000L;
        for (d1 d1Var : this.f6108a) {
            try {
                b(d1Var);
            } catch (ExoPlaybackException | RuntimeException e4) {
                ka.a.g("ExoPlayerImplInternal", "Disable failed.", e4);
            }
        }
        if (z10) {
            for (d1 d1Var2 : this.f6108a) {
                if (this.f6109b.remove(d1Var2)) {
                    try {
                        d1Var2.reset();
                    } catch (RuntimeException e10) {
                        ka.a.g("ExoPlayerImplInternal", "Reset failed.", e10);
                    }
                }
            }
        }
        this.J = 0;
        x0 x0Var = this.x;
        u9.n.b bVar2 = x0Var.f6904b;
        long jLongValue = x0Var.f6920s;
        boolean z14 = true;
        if (this.x.f6904b.a()) {
            j10 = this.x.f6905c;
        } else {
            x0 x0Var2 = this.x;
            l1.b bVar3 = this.f6118l;
            u9.n.b bVar4 = x0Var2.f6904b;
            l1 l1Var = x0Var2.f6903a;
            if (l1Var.p() || l1Var.g(bVar4.f16603a, bVar3).f6250f) {
                j10 = this.x.f6905c;
            } else {
                j10 = this.x.f6920s;
            }
        }
        if (z11) {
            this.K = null;
            Pair<u9.n.b, Long> pairH = h(this.x.f6903a);
            bVar2 = (u9.n.b) pairH.first;
            jLongValue = ((Long) pairH.second).longValue();
            j10 = -9223372036854775807L;
            if (bVar2.equals(this.x.f6904b)) {
                bVar = bVar2;
                j11 = jLongValue;
                j12 = j10;
                z14 = false;
            } else {
                bVar = bVar2;
                j11 = jLongValue;
                j12 = -9223372036854775807L;
            }
        } else {
            bVar = bVar2;
            j11 = jLongValue;
            j12 = j10;
            z14 = false;
        }
        this.f6125s.b();
        this.D = false;
        x0 x0Var3 = this.x;
        l1 l1Var2 = x0Var3.f6903a;
        int i10 = x0Var3.f6906e;
        ExoPlaybackException exoPlaybackException = z13 ? null : x0Var3.f6907f;
        u9.f0 f0Var = z14 ? u9.f0.d : x0Var3.f6909h;
        ia.o oVar = z14 ? this.f6111e : x0Var3.f6910i;
        List listOf = z14 ? ImmutableList.of() : x0Var3.f6911j;
        x0 x0Var4 = this.x;
        this.x = new x0(l1Var2, bVar, j12, j11, i10, exoPlaybackException, false, f0Var, oVar, listOf, bVar, x0Var4.f6913l, x0Var4.f6914m, x0Var4.f6915n, j11, 0L, j11, this.I, false);
        if (z12) {
            v0 v0Var = this.t;
            HashMap<v0.c, v0.b> map = v0Var.f6838h;
            for (v0.b bVar5 : map.values()) {
                try {
                    bVar5.f6846a.l(bVar5.f6847b);
                } catch (RuntimeException e11) {
                    ka.a.g("MediaSourceList", "Failed to release child source.", e11);
                }
                u9.n nVar = bVar5.f6846a;
                v0.a aVar = bVar5.f6848c;
                nVar.i(aVar);
                bVar5.f6846a.e(aVar);
            }
            map.clear();
            v0Var.f6839i.clear();
            v0Var.f6841k = false;
        }
    }

    public final void D() {
        p0 p0Var = this.f6125s.f6499h;
        this.B = p0Var != null && p0Var.f6469f.f6486h && this.A;
    }

    public final void E(long j10) {
        p0 p0Var = this.f6125s.f6499h;
        long j11 = j10 + (p0Var == null ? 1000000000000L : p0Var.f6478o);
        this.L = j11;
        this.f6121o.f6240a.a(j11);
        for (d1 d1Var : this.f6108a) {
            if (r(d1Var)) {
                d1Var.u(this.L);
            }
        }
        for (p0 p0Var2 = r0.f6499h; p0Var2 != null; p0Var2 = p0Var2.f6475l) {
            for (ia.f fVar : p0Var2.f6477n.f12602c) {
                if (fVar != null) {
                    fVar.q();
                }
            }
        }
    }

    public final void F(l1 l1Var, l1 l1Var2) {
        if (l1Var.p() && l1Var2.p()) {
            return;
        }
        ArrayList<c> arrayList = this.f6122p;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            arrayList.get(size).getClass();
            throw null;
        }
    }

    public final void I(boolean z10) throws ExoPlaybackException {
        u9.n.b bVar = this.f6125s.f6499h.f6469f.f6480a;
        long jK = K(bVar, this.x.f6920s, true, false);
        if (jK != this.x.f6920s) {
            x0 x0Var = this.x;
            this.x = p(bVar, jK, x0Var.f6905c, x0Var.d, z10, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a7 A[Catch: all -> 0x0144, TryCatch #0 {all -> 0x0144, blocks: (B:22:0x009d, B:24:0x00a7, B:27:0x00ad, B:29:0x00b3, B:30:0x00b6, B:32:0x00bb, B:34:0x00c5, B:36:0x00cb, B:40:0x00d3, B:42:0x00dd, B:44:0x00ed, B:48:0x00f7, B:53:0x010b, B:57:0x0114, B:61:0x011f), top: B:75:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ad A[Catch: all -> 0x0144, TryCatch #0 {all -> 0x0144, blocks: (B:22:0x009d, B:24:0x00a7, B:27:0x00ad, B:29:0x00b3, B:30:0x00b6, B:32:0x00bb, B:34:0x00c5, B:36:0x00cb, B:40:0x00d3, B:42:0x00dd, B:44:0x00ed, B:48:0x00f7, B:53:0x010b, B:57:0x0114, B:61:0x011f), top: B:75:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b3 A[Catch: all -> 0x0144, TryCatch #0 {all -> 0x0144, blocks: (B:22:0x009d, B:24:0x00a7, B:27:0x00ad, B:29:0x00b3, B:30:0x00b6, B:32:0x00bb, B:34:0x00c5, B:36:0x00cb, B:40:0x00d3, B:42:0x00dd, B:44:0x00ed, B:48:0x00f7, B:53:0x010b, B:57:0x0114, B:61:0x011f), top: B:75:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bb A[Catch: all -> 0x0144, TryCatch #0 {all -> 0x0144, blocks: (B:22:0x009d, B:24:0x00a7, B:27:0x00ad, B:29:0x00b3, B:30:0x00b6, B:32:0x00bb, B:34:0x00c5, B:36:0x00cb, B:40:0x00d3, B:42:0x00dd, B:44:0x00ed, B:48:0x00f7, B:53:0x010b, B:57:0x0114, B:61:0x011f), top: B:75:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5 A[Catch: all -> 0x0144, TryCatch #0 {all -> 0x0144, blocks: (B:22:0x009d, B:24:0x00a7, B:27:0x00ad, B:29:0x00b3, B:30:0x00b6, B:32:0x00bb, B:34:0x00c5, B:36:0x00cb, B:40:0x00d3, B:42:0x00dd, B:44:0x00ed, B:48:0x00f7, B:53:0x010b, B:57:0x0114, B:61:0x011f), top: B:75:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:52:0x010a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0111  */
    /* JADX WARN: Code duplicated, block: B:56:0x0113  */
    /* JADX WARN: Code duplicated, block: B:59:0x011c  */
    /* JADX WARN: Code duplicated, block: B:60:0x011e  */
    /* JADX WARN: Code duplicated, block: B:65:0x012b  */
    public final void J(g gVar) throws Throwable {
        long jLongValue;
        boolean z10;
        u9.n.b bVar;
        long j10;
        boolean z11;
        long j11;
        long j12;
        boolean z12;
        s0 s0Var;
        boolean z13;
        long jK;
        boolean z14;
        long j13;
        p0 p0Var;
        long jK2;
        x0 x0Var;
        int i10;
        this.f6129y.a(1);
        Pair<Object, Long> pairG = G(this.x.f6903a, gVar, true, this.E, this.F, this.f6117k, this.f6118l);
        long j14 = -9223372036854775807L;
        try {
            if (pairG != null) {
                Object obj = pairG.first;
                jLongValue = ((Long) pairG.second).longValue();
                long j15 = gVar.f6147c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
                u9.n.b bVarM = this.f6125s.m(this.x.f6903a, obj, jLongValue);
                if (bVarM.a()) {
                    this.x.f6903a.g(bVarM.f16603a, this.f6118l);
                    jLongValue = this.f6118l.e(bVarM.f16604b) == bVarM.f16605c ? this.f6118l.f6251g.f17099c : 0L;
                    j10 = j15;
                    z11 = true;
                    bVar = bVarM;
                } else {
                    z10 = gVar.f6147c == -9223372036854775807L;
                    j14 = j15;
                    bVar = bVarM;
                }
                if (this.x.f6903a.p()) {
                    if (pairG == null) {
                        if (this.x.f6906e != 1) {
                            X(4);
                        }
                        C(false, true, false, true);
                    } else {
                        if (bVar.equals(this.x.f6904b)) {
                            p0Var = this.f6125s.f6499h;
                            if (p0Var == null && p0Var.d && jLongValue != 0) {
                                jK2 = p0Var.f6465a.k(jLongValue, this.f6128w);
                            } else {
                                jK2 = jLongValue;
                            }
                            if (ka.z.H(jK2) == ka.z.H(this.x.f6920s) || !((i10 = (x0Var = this.x).f6906e) == 2 || i10 == 3)) {
                                j12 = jK2;
                            } else {
                                j13 = x0Var.f6920s;
                            }
                        } else {
                            j12 = jLongValue;
                        }
                        if (this.x.f6906e == 4) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        s0Var = this.f6125s;
                        if (s0Var.f6499h != s0Var.f6500i) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        jK = K(bVar, j12, z13, z12);
                        z14 = (jLongValue != jK) | z11;
                        try {
                            x0 x0Var2 = this.x;
                            l1 l1Var = x0Var2.f6903a;
                            f0(l1Var, bVar, l1Var, x0Var2.f6904b, j10);
                            z11 = z14;
                            j13 = jK;
                        } catch (Throwable th2) {
                            th = th2;
                            z11 = z14;
                            j11 = jK;
                            this.x = p(bVar, j11, j10, j11, z11, 2);
                            throw th;
                        }
                    }
                    this.x = p(bVar, j13, j10, j13, z11, 2);
                    return;
                }
                this.K = gVar;
                j13 = jLongValue;
                this.x = p(bVar, j13, j10, j13, z11, 2);
                return;
            }
            Pair<u9.n.b, Long> pairH = h(this.x.f6903a);
            bVar = (u9.n.b) pairH.first;
            jLongValue = ((Long) pairH.second).longValue();
            z10 = !this.x.f6903a.p();
            if (this.x.f6903a.p()) {
                if (pairG == null) {
                    if (this.x.f6906e != 1) {
                        X(4);
                    }
                    C(false, true, false, true);
                } else {
                    if (bVar.equals(this.x.f6904b)) {
                        p0Var = this.f6125s.f6499h;
                        if (p0Var == null) {
                            jK2 = jLongValue;
                        } else {
                            jK2 = jLongValue;
                        }
                        if (ka.z.H(jK2) == ka.z.H(this.x.f6920s)) {
                        }
                        j12 = jK2;
                    } else {
                        j12 = jLongValue;
                    }
                    if (this.x.f6906e == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    s0Var = this.f6125s;
                    if (s0Var.f6499h != s0Var.f6500i) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    jK = K(bVar, j12, z13, z12);
                    z14 = (jLongValue != jK) | z11;
                    x0 x0Var3 = this.x;
                    l1 l1Var2 = x0Var3.f6903a;
                    f0(l1Var2, bVar, l1Var2, x0Var3.f6904b, j10);
                    z11 = z14;
                    j13 = jK;
                }
                this.x = p(bVar, j13, j10, j13, z11, 2);
                return;
            }
            this.K = gVar;
            j13 = jLongValue;
            this.x = p(bVar, j13, j10, j13, z11, 2);
            return;
        } catch (Throwable th3) {
            th = th3;
            j11 = jLongValue;
        }
        j10 = j14;
        z11 = z10;
    }

    public final long K(u9.n.b bVar, long j10, boolean z10, boolean z11) throws ExoPlaybackException {
        c0();
        this.C = false;
        if (z11 || this.x.f6906e == 3) {
            X(2);
        }
        s0 s0Var = this.f6125s;
        p0 p0Var = s0Var.f6499h;
        p0 p0Var2 = p0Var;
        while (p0Var2 != null && !bVar.equals(p0Var2.f6469f.f6480a)) {
            p0Var2 = p0Var2.f6475l;
        }
        if (z10 || p0Var != p0Var2 || (p0Var2 != null && p0Var2.f6478o + j10 < 0)) {
            d1[] d1VarArr = this.f6108a;
            for (d1 d1Var : d1VarArr) {
                b(d1Var);
            }
            if (p0Var2 != null) {
                while (s0Var.f6499h != p0Var2) {
                    s0Var.a();
                }
                s0Var.k(p0Var2);
                p0Var2.f6478o = 1000000000000L;
                d(new boolean[d1VarArr.length]);
            }
        }
        if (p0Var2 != null) {
            s0Var.k(p0Var2);
            if (!p0Var2.d) {
                p0Var2.f6469f = p0Var2.f6469f.b(j10);
            } else if (p0Var2.f6468e) {
                u9.l lVar = p0Var2.f6465a;
                j10 = lVar.j(j10);
                lVar.t(j10 - this.f6119m, this.f6120n);
            }
            E(j10);
            t();
        } else {
            s0Var.b();
            E(j10);
        }
        k(false);
        this.f6114h.i(2);
        return j10;
    }

    public final void L(a1 a1Var) {
        Looper looper = a1Var.f5799f;
        Looper looper2 = this.f6116j;
        ka.j jVar = this.f6114h;
        if (looper != looper2) {
            jVar.k(15, a1Var).a();
            return;
        }
        synchronized (a1Var) {
        }
        try {
            a1Var.f5795a.r(a1Var.d, a1Var.f5798e);
            a1Var.b(true);
            int i10 = this.x.f6906e;
            if (i10 == 3 || i10 == 2) {
                jVar.i(2);
            }
        } catch (Throwable th2) {
            a1Var.b(true);
            throw th2;
        }
    }

    public final void M(a1 a1Var) {
        Looper looper = a1Var.f5799f;
        if (looper.getThread().isAlive()) {
            this.f6123q.c(looper, null).d(new alldocumentreader.office.viewer.filereader.viewer.pdf.h0(2, this, a1Var));
        } else {
            Log.w("TAG", "Trying to send message on a dead thread.");
            a1Var.b(false);
        }
    }

    public final void O(boolean z10, AtomicBoolean atomicBoolean) {
        if (this.G != z10) {
            this.G = z10;
            if (!z10) {
                for (d1 d1Var : this.f6108a) {
                    if (!r(d1Var) && this.f6109b.remove(d1Var)) {
                        d1Var.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void P(a aVar) {
        this.f6129y.a(1);
        int i10 = aVar.f6133c;
        u9.b0 b0Var = aVar.f6132b;
        List<v0.c> list = aVar.f6131a;
        if (i10 != -1) {
            this.K = new g(new b1(list, b0Var), aVar.f6133c, aVar.d);
        }
        v0 v0Var = this.t;
        ArrayList arrayList = v0Var.f6833b;
        v0Var.f(0, arrayList.size());
        l(v0Var.a(arrayList.size(), list, b0Var), false);
    }

    public final void Q(boolean z10) {
        if (z10 == this.I) {
            return;
        }
        this.I = z10;
        x0 x0Var = this.x;
        int i10 = x0Var.f6906e;
        if (z10 || i10 == 4 || i10 == 1) {
            this.x = x0Var.c(z10);
        } else {
            this.f6114h.i(2);
        }
    }

    public final void R(boolean z10) throws ExoPlaybackException {
        this.A = z10;
        D();
        if (this.B) {
            s0 s0Var = this.f6125s;
            if (s0Var.f6500i != s0Var.f6499h) {
                I(true);
                k(false);
            }
        }
    }

    public final void S(int i10, int i11, boolean z10, boolean z11) {
        this.f6129y.a(z11 ? 1 : 0);
        d dVar = this.f6129y;
        dVar.f6134a = true;
        dVar.f6138f = true;
        dVar.f6139g = i11;
        this.x = this.x.d(i10, z10);
        this.C = false;
        for (p0 p0Var = this.f6125s.f6499h; p0Var != null; p0Var = p0Var.f6475l) {
            for (ia.f fVar : p0Var.f6477n.f12602c) {
                if (fVar != null) {
                    fVar.a();
                }
            }
        }
        if (!Y()) {
            c0();
            e0();
            return;
        }
        int i12 = this.x.f6906e;
        if (i12 == 3) {
            a0();
        } else if (i12 != 2) {
            return;
        }
        this.f6114h.i(2);
    }

    public final void T(y0 y0Var) {
        l lVar = this.f6121o;
        lVar.g(y0Var);
        y0 y0VarF = lVar.f();
        o(y0VarF, y0VarF.f6923a, true, true);
    }

    public final void U(int i10) throws ExoPlaybackException {
        this.E = i10;
        l1 l1Var = this.x.f6903a;
        s0 s0Var = this.f6125s;
        s0Var.f6497f = i10;
        if (!s0Var.n(l1Var)) {
            I(true);
        }
        k(false);
    }

    public final void V(boolean z10) throws ExoPlaybackException {
        this.F = z10;
        l1 l1Var = this.x.f6903a;
        s0 s0Var = this.f6125s;
        s0Var.f6498g = z10;
        if (!s0Var.n(l1Var)) {
            I(true);
        }
        k(false);
    }

    public final void W(u9.b0 b0Var) {
        this.f6129y.a(1);
        v0 v0Var = this.t;
        int size = v0Var.f6833b.size();
        if (b0Var.getLength() != size) {
            b0Var = b0Var.g().e(size);
        }
        v0Var.f6840j = b0Var;
        l(v0Var.b(), false);
    }

    public final void X(int i10) {
        x0 x0Var = this.x;
        if (x0Var.f6906e != i10) {
            if (i10 != 2) {
                this.P = -9223372036854775807L;
            }
            this.x = x0Var.f(i10);
        }
    }

    public final boolean Y() {
        x0 x0Var = this.x;
        return x0Var.f6913l && x0Var.f6914m == 0;
    }

    public final boolean Z(l1 l1Var, u9.n.b bVar) {
        if (bVar.a() || l1Var.p()) {
            return false;
        }
        int i10 = l1Var.g(bVar.f16603a, this.f6118l).f6248c;
        l1.c cVar = this.f6117k;
        l1Var.m(i10, cVar);
        return cVar.a() && cVar.f6261i && cVar.f6258f != -9223372036854775807L;
    }

    public final void a(a aVar, int i10) {
        this.f6129y.a(1);
        v0 v0Var = this.t;
        if (i10 == -1) {
            i10 = v0Var.f6833b.size();
        }
        l(v0Var.a(i10, aVar.f6131a, aVar.f6132b), false);
    }

    public final void a0() {
        this.C = false;
        l lVar = this.f6121o;
        lVar.f6244f = true;
        ka.s sVar = lVar.f6240a;
        if (!sVar.f13443b) {
            sVar.d = sVar.f13442a.a();
            sVar.f13443b = true;
        }
        for (d1 d1Var : this.f6108a) {
            if (r(d1Var)) {
                d1Var.start();
            }
        }
    }

    public final void b(d1 d1Var) {
        if (d1Var.getState() != 0) {
            l lVar = this.f6121o;
            if (d1Var == lVar.f6242c) {
                lVar.d = null;
                lVar.f6242c = null;
                lVar.f6243e = true;
            }
            if (d1Var.getState() == 2) {
                d1Var.stop();
            }
            d1Var.d();
            this.J--;
        }
    }

    public final void b0(boolean z10, boolean z11) {
        C(z10 || !this.G, false, true, false);
        this.f6129y.a(z11 ? 1 : 0);
        this.f6112f.h();
        X(1);
    }

    /* JADX WARN: Code duplicated, block: B:232:0x0370  */
    /* JADX WARN: Code duplicated, block: B:313:0x049a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:384:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:387:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:389:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:395:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:400:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:402:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:403:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:405:0x0600  */
    /* JADX WARN: Code duplicated, block: B:407:0x0607  */
    /* JADX WARN: Code duplicated, block: B:411:0x061c  */
    /* JADX WARN: Code duplicated, block: B:414:0x0628  */
    /* JADX WARN: Code duplicated, block: B:416:0x062e  */
    /* JADX WARN: Code duplicated, block: B:427:0x0651  */
    /* JADX WARN: Code duplicated, block: B:430:0x0660  */
    /* JADX WARN: Code duplicated, block: B:434:0x066c  */
    /* JADX WARN: Code duplicated, block: B:437:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:455:0x05d3 A[EDGE_INSN: B:455:0x05d3->B:393:0x05d3 BREAK  A[LOOP:4: B:385:0x05ae->B:392:0x05d0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:457:0x05d0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0113  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void c() throws ExoPlaybackException {
        int i10;
        boolean z10;
        boolean z11;
        boolean zS;
        boolean z12;
        long j10;
        ka.c cVar;
        long jA;
        boolean z13;
        x0 x0Var;
        int i11;
        int i12;
        x0 x0Var2;
        int i13;
        int i14;
        d1[] d1VarArr;
        x0 x0Var3;
        boolean z14;
        boolean z15;
        boolean z16;
        p0 p0Var;
        p0 p0Var2;
        d1[] d1VarArr2;
        long jB = this.f6123q.b();
        int i15 = 0;
        if (!this.x.f6903a.p() && this.t.f6841k) {
            s0 s0Var = this.f6125s;
            long j11 = this.L;
            p0 p0Var3 = s0Var.f6501j;
            if (p0Var3 != null) {
                ka.a.e(p0Var3.f6475l == null);
                if (p0Var3.d) {
                    p0Var3.f6465a.e(j11 - p0Var3.f6478o);
                }
            }
            s0 s0Var2 = this.f6125s;
            p0 p0Var4 = s0Var2.f6501j;
            if (p0Var4 == null) {
                z14 = true;
            } else {
                if (!p0Var4.f6469f.f6487i) {
                    if ((p0Var4.d && (!p0Var4.f6468e || p0Var4.f6465a.d() == Long.MIN_VALUE)) && s0Var2.f6501j.f6469f.f6483e != -9223372036854775807L && s0Var2.f6502k < 100) {
                        z14 = true;
                    }
                }
                z14 = false;
            }
            if (z14) {
                s0 s0Var3 = this.f6125s;
                long j12 = this.L;
                x0 x0Var4 = this.x;
                p0 p0Var5 = s0Var3.f6501j;
                q0 q0VarD = p0Var5 == null ? s0Var3.d(x0Var4.f6903a, x0Var4.f6904b, x0Var4.f6905c, x0Var4.f6920s) : s0Var3.c(x0Var4.f6903a, p0Var5, j12);
                if (q0VarD != null) {
                    s0 s0Var4 = this.f6125s;
                    e1[] e1VarArr = this.f6110c;
                    ia.n nVar = this.d;
                    ja.k kVarG = this.f6112f.g();
                    v0 v0Var = this.t;
                    ia.o oVar = this.f6111e;
                    p0 p0Var6 = s0Var4.f6501j;
                    p0 p0Var7 = new p0(e1VarArr, p0Var6 == null ? 1000000000000L : (p0Var6.f6478o + p0Var6.f6469f.f6483e) - q0VarD.f6481b, nVar, kVarG, v0Var, q0VarD, oVar);
                    p0 p0Var8 = s0Var4.f6501j;
                    if (p0Var8 == null) {
                        s0Var4.f6499h = p0Var7;
                        s0Var4.f6500i = p0Var7;
                    } else if (p0Var7 != p0Var8.f6475l) {
                        p0Var8.b();
                        p0Var8.f6475l = p0Var7;
                        p0Var8.c();
                    }
                    s0Var4.f6503l = null;
                    s0Var4.f6501j = p0Var7;
                    s0Var4.f6502k++;
                    s0Var4.j();
                    p0Var7.f6465a.l(this, q0VarD.f6481b);
                    if (this.f6125s.f6499h == p0Var7) {
                        E(q0VarD.f6481b);
                    }
                    k(false);
                }
            }
            if (this.D) {
                this.D = q();
                d0();
            } else {
                t();
            }
            s0 s0Var5 = this.f6125s;
            p0 p0Var9 = s0Var5.f6500i;
            if (p0Var9 == null) {
                i10 = 1;
            } else {
                p0 p0Var10 = p0Var9.f6475l;
                d1[] d1VarArr3 = this.f6108a;
                if (p0Var10 == null || this.B) {
                    i10 = 1;
                    if (p0Var9.f6469f.f6487i || this.B) {
                        for (int i16 = 0; i16 < d1VarArr3.length; i16++) {
                            d1 d1Var = d1VarArr3[i16];
                            u9.z zVar = p0Var9.f6467c[i16];
                            if (zVar != null && d1Var.e() == zVar && d1Var.i()) {
                                long j13 = p0Var9.f6469f.f6483e;
                                N(d1Var, (j13 == -9223372036854775807L || j13 == Long.MIN_VALUE) ? -9223372036854775807L : j13 + p0Var9.f6478o);
                            }
                        }
                    }
                } else {
                    if (!p0Var9.d) {
                        z15 = false;
                        break;
                    }
                    int i17 = 0;
                    while (true) {
                        if (i17 >= d1VarArr3.length) {
                            z15 = true;
                            break;
                        }
                        d1 d1Var2 = d1VarArr3[i17];
                        u9.z zVar2 = p0Var9.f6467c[i17];
                        if (d1Var2.e() == zVar2) {
                            if (zVar2 != null && !d1Var2.i()) {
                                p0 p0Var11 = p0Var9.f6475l;
                                if (!(p0Var9.f6469f.f6484f && p0Var11.d && ((d1Var2 instanceof y9.l) || (d1Var2 instanceof k9.f) || d1Var2.t() >= p0Var11.e()))) {
                                }
                            }
                            i17++;
                        }
                        z15 = false;
                        break;
                    }
                    if (z15) {
                        p0 p0Var12 = p0Var9.f6475l;
                        if (p0Var12.d || this.L >= p0Var12.e()) {
                            ia.o oVar2 = p0Var9.f6477n;
                            p0 p0Var13 = s0Var5.f6500i;
                            ka.a.e((p0Var13 == null || p0Var13.f6475l == null) ? false : true);
                            s0Var5.f6500i = s0Var5.f6500i.f6475l;
                            s0Var5.j();
                            p0 p0Var14 = s0Var5.f6500i;
                            ia.o oVar3 = p0Var14.f6477n;
                            l1 l1Var = this.x.f6903a;
                            i10 = 1;
                            f0(l1Var, p0Var14.f6469f.f6480a, l1Var, p0Var9.f6469f.f6480a, -9223372036854775807L);
                            if (!p0Var14.d || p0Var14.f6465a.o() == -9223372036854775807L) {
                                for (int i18 = 0; i18 < d1VarArr3.length; i18++) {
                                    boolean zB = oVar2.b(i18);
                                    boolean zB2 = oVar3.b(i18);
                                    if (zB && !d1VarArr3[i18].v()) {
                                        boolean z17 = ((com.google.android.exoplayer2.f) this.f6110c[i18]).f6091a == -2;
                                        f1 f1Var = oVar2.f12601b[i18];
                                        f1 f1Var2 = oVar3.f12601b[i18];
                                        if (!zB2 || !f1Var2.equals(f1Var) || z17) {
                                            N(d1VarArr3[i18], p0Var14.e());
                                        }
                                    }
                                }
                            } else {
                                long jE = p0Var14.e();
                                for (d1 d1Var3 : d1VarArr3) {
                                    if (d1Var3.e() != null) {
                                        N(d1Var3, jE);
                                    }
                                }
                            }
                        }
                    }
                    i10 = 1;
                }
            }
            s0 s0Var6 = this.f6125s;
            p0 p0Var15 = s0Var6.f6500i;
            if (p0Var15 != null && s0Var6.f6499h != p0Var15 && !p0Var15.f6470g) {
                ia.o oVar4 = p0Var15.f6477n;
                int i19 = 0;
                boolean z18 = false;
                while (true) {
                    d1VarArr2 = this.f6108a;
                    if (i19 >= d1VarArr2.length) {
                        break;
                    }
                    d1 d1Var4 = d1VarArr2[i19];
                    if (r(d1Var4)) {
                        u9.z zVarE = d1Var4.e();
                        u9.z[] zVarArr = p0Var15.f6467c;
                        boolean z19 = zVarE != zVarArr[i19];
                        if (!oVar4.b(i19) || z19) {
                            if (!d1Var4.v()) {
                                ia.f fVar = oVar4.f12602c[i19];
                                int length = fVar != null ? fVar.length() : 0;
                                j0[] j0VarArr = new j0[length];
                                while (i15 < length) {
                                    j0VarArr[i15] = fVar.h(i15);
                                    i15++;
                                }
                                d1Var4.k(j0VarArr, zVarArr[i19], p0Var15.e(), p0Var15.f6478o);
                            } else if (d1Var4.c()) {
                                b(d1Var4);
                            } else {
                                z18 = true;
                            }
                        }
                    }
                    i19++;
                    i15 = 0;
                }
                if (!z18) {
                    d(new boolean[d1VarArr2.length]);
                }
            }
            boolean z20 = false;
            while (true) {
                boolean zY = Y();
                s0 s0Var7 = this.f6125s;
                if (!(zY && !this.B && (p0Var = s0Var7.f6499h) != null && (p0Var2 = p0Var.f6475l) != null && this.L >= p0Var2.e() && p0Var2.f6470g)) {
                    break;
                }
                if (z20) {
                    u();
                }
                p0 p0VarA = s0Var7.a();
                p0VarA.getClass();
                if (this.x.f6904b.f16603a.equals(p0VarA.f6469f.f6480a.f16603a)) {
                    u9.n.b bVar = this.x.f6904b;
                    if (bVar.f16604b == -1) {
                        u9.n.b bVar2 = p0VarA.f6469f.f6480a;
                        if (bVar2.f16604b != -1 || bVar.f16606e == bVar2.f16606e) {
                            z16 = false;
                        } else {
                            z16 = true;
                        }
                    } else {
                        z16 = false;
                    }
                } else {
                    z16 = false;
                }
                q0 q0Var = p0VarA.f6469f;
                u9.n.b bVar3 = q0Var.f6480a;
                long j14 = q0Var.f6481b;
                this.x = p(bVar3, j14, q0Var.f6482c, j14, !z16, 0);
                D();
                e0();
                z20 = true;
            }
        } else {
            i10 = 1;
        }
        int i20 = this.x.f6906e;
        if (i20 == i10 || i20 == 4) {
            this.f6114h.c();
            return;
        }
        p0 p0Var16 = this.f6125s.f6499h;
        if (p0Var16 == null) {
            ka.j jVar = this.f6114h;
            jVar.c();
            jVar.g(jB + 10);
            return;
        }
        a.m.l("doSomeWork");
        e0();
        if (p0Var16.d) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            p0Var16.f6465a.t(this.x.f6920s - this.f6119m, this.f6120n);
            z10 = true;
            int i21 = 0;
            z11 = true;
            while (true) {
                d1[] d1VarArr4 = this.f6108a;
                if (i21 >= d1VarArr4.length) {
                    break;
                }
                d1 d1Var5 = d1VarArr4[i21];
                if (r(d1Var5)) {
                    d1Var5.q(this.L, jElapsedRealtime);
                    z11 = z11 && d1Var5.c();
                    boolean z21 = p0Var16.f6467c[i21] != d1Var5.e();
                    boolean z22 = z21 || (!z21 && d1Var5.i()) || d1Var5.a() || d1Var5.c();
                    z10 = z10 && z22;
                    if (!z22) {
                        d1Var5.s();
                    }
                }
                i21++;
            }
        } else {
            p0Var16.f6465a.i();
            z10 = true;
            z11 = true;
        }
        long j15 = p0Var16.f6469f.f6483e;
        boolean z23 = z11 && p0Var16.d && (j15 == -9223372036854775807L || j15 <= this.x.f6920s);
        if (z23 && this.B) {
            this.B = false;
            S(this.x.f6914m, 5, false, false);
        }
        if (!z23 || !p0Var16.f6469f.f6487i) {
            x0 x0Var5 = this.x;
            if (x0Var5.f6906e == 2) {
                if (this.J == 0) {
                    zS = s();
                    z10 = z10;
                } else {
                    if (z10) {
                        if (x0Var5.f6908g) {
                            l1 l1Var2 = x0Var5.f6903a;
                            s0 s0Var8 = this.f6125s;
                            long j16 = Z(l1Var2, s0Var8.f6499h.f6469f.f6480a) ? ((j) this.f6126u).f6166i : -9223372036854775807L;
                            p0 p0Var17 = s0Var8.f6501j;
                            boolean z24 = (p0Var17.d && (!p0Var17.f6468e || (p0Var17.f6465a.d() > Long.MIN_VALUE ? 1 : (p0Var17.f6465a.d() == Long.MIN_VALUE ? 0 : -1)) == 0)) && p0Var17.f6469f.f6487i;
                            boolean z25 = p0Var17.f6469f.f6480a.a() && !p0Var17.d;
                            if (z24 || z25) {
                                z10 = z10;
                            } else {
                                m0 m0Var = this.f6112f;
                                long j17 = this.x.f6918q;
                                p0 p0Var18 = this.f6125s.f6501j;
                                if (m0Var.f(p0Var18 == null ? 0L : Math.max(0L, j17 - (this.L - p0Var18.f6478o)), this.f6121o.f().f6923a, this.C, j16)) {
                                }
                            }
                        } else {
                            z10 = z10;
                        }
                        zS = true;
                    } else {
                        z10 = z10;
                    }
                    zS = false;
                }
                if (zS) {
                    X(3);
                    this.O = null;
                    if (Y()) {
                        a0();
                    }
                }
                if (this.x.f6906e == 2) {
                    i14 = 0;
                    while (true) {
                        d1VarArr = this.f6108a;
                        if (i14 >= d1VarArr.length) {
                            break;
                        }
                        if (!r(d1VarArr[i14]) && this.f6108a[i14].e() == p0Var16.f6467c[i14]) {
                            this.f6108a[i14].s();
                        }
                        i14++;
                    }
                    x0Var3 = this.x;
                    if (x0Var3.f6908g && x0Var3.f6919r < 500000 && q()) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                } else {
                    z12 = false;
                }
                if (z12) {
                    j10 = this.P;
                    cVar = this.f6123q;
                    if (j10 == -9223372036854775807L) {
                        jA = cVar.a();
                    } else if (cVar.a() - this.P >= 4000) {
                        throw new IllegalStateException("Playback stuck buffering and not loading");
                    }
                    z13 = this.I;
                    x0Var = this.x;
                    if (z13 != x0Var.f6916o) {
                        this.x = x0Var.c(z13);
                    }
                    if ((Y() || this.x.f6906e != 3) && (i11 = this.x.f6906e) != 2) {
                        if (this.J != 0 || i11 == 4) {
                            this.f6114h.c();
                        } else {
                            ka.j jVar2 = this.f6114h;
                            jVar2.c();
                            jVar2.g(jB + 1000);
                        }
                        i12 = 0;
                    } else {
                        if (this.I && this.H) {
                            i13 = 0;
                        } else {
                            ka.j jVar3 = this.f6114h;
                            jVar3.c();
                            jVar3.g(jB + 10);
                            i13 = 1;
                        }
                        i12 = i13 ^ i10;
                    }
                    x0Var2 = this.x;
                    if (x0Var2.f6917p != i12) {
                        this.x = new x0(x0Var2.f6903a, x0Var2.f6904b, x0Var2.f6905c, x0Var2.d, x0Var2.f6906e, x0Var2.f6907f, x0Var2.f6908g, x0Var2.f6909h, x0Var2.f6910i, x0Var2.f6911j, x0Var2.f6912k, x0Var2.f6913l, x0Var2.f6914m, x0Var2.f6915n, x0Var2.f6918q, x0Var2.f6919r, x0Var2.f6920s, x0Var2.f6916o, i12);
                    }
                    this.H = false;
                    a.m.B();
                }
                jA = -9223372036854775807L;
                this.P = jA;
                z13 = this.I;
                x0Var = this.x;
                if (z13 != x0Var.f6916o) {
                    this.x = x0Var.c(z13);
                }
                if (Y()) {
                    if (this.J != 0) {
                        this.f6114h.c();
                    } else {
                        this.f6114h.c();
                    }
                    i12 = 0;
                } else {
                    if (this.J != 0) {
                        this.f6114h.c();
                    } else {
                        this.f6114h.c();
                    }
                    i12 = 0;
                }
                x0Var2 = this.x;
                if (x0Var2.f6917p != i12) {
                    this.x = new x0(x0Var2.f6903a, x0Var2.f6904b, x0Var2.f6905c, x0Var2.d, x0Var2.f6906e, x0Var2.f6907f, x0Var2.f6908g, x0Var2.f6909h, x0Var2.f6910i, x0Var2.f6911j, x0Var2.f6912k, x0Var2.f6913l, x0Var2.f6914m, x0Var2.f6915n, x0Var2.f6918q, x0Var2.f6919r, x0Var2.f6920s, x0Var2.f6916o, i12);
                }
                this.H = false;
                a.m.B();
            }
            z10 = z10;
            if (this.x.f6906e == 3 && (this.J != 0 ? !z10 : !s())) {
                this.C = Y();
                X(2);
                if (this.C) {
                    for (p0 p0Var19 = this.f6125s.f6499h; p0Var19 != null; p0Var19 = p0Var19.f6475l) {
                        for (ia.f fVar2 : p0Var19.f6477n.f12602c) {
                            if (fVar2 != null) {
                                fVar2.s();
                            }
                        }
                    }
                    j jVar4 = (j) this.f6126u;
                    long j18 = jVar4.f6166i;
                    if (j18 != -9223372036854775807L) {
                        long j19 = j18 + jVar4.f6160b;
                        jVar4.f6166i = j19;
                        long j20 = jVar4.f6165h;
                        if (j20 != -9223372036854775807L && j19 > j20) {
                            jVar4.f6166i = j20;
                        }
                        jVar4.f6170m = -9223372036854775807L;
                    }
                }
            }
            if (this.x.f6906e == 2) {
                i14 = 0;
                while (true) {
                    d1VarArr = this.f6108a;
                    if (i14 >= d1VarArr.length) {
                        break;
                        break;
                    } else {
                        if (!r(d1VarArr[i14])) {
                        }
                        i14++;
                    }
                }
                x0Var3 = this.x;
                if (x0Var3.f6908g) {
                    z12 = false;
                } else {
                    z12 = false;
                }
            } else {
                z12 = false;
            }
            if (z12) {
                j10 = this.P;
                cVar = this.f6123q;
                if (j10 == -9223372036854775807L) {
                    jA = cVar.a();
                } else if (cVar.a() - this.P >= 4000) {
                    throw new IllegalStateException("Playback stuck buffering and not loading");
                }
                z13 = this.I;
                x0Var = this.x;
                if (z13 != x0Var.f6916o) {
                    this.x = x0Var.c(z13);
                }
                if (Y()) {
                    if (this.J != 0) {
                        this.f6114h.c();
                    } else {
                        this.f6114h.c();
                    }
                    i12 = 0;
                } else {
                    if (this.J != 0) {
                        this.f6114h.c();
                    } else {
                        this.f6114h.c();
                    }
                    i12 = 0;
                }
                x0Var2 = this.x;
                if (x0Var2.f6917p != i12) {
                    this.x = new x0(x0Var2.f6903a, x0Var2.f6904b, x0Var2.f6905c, x0Var2.d, x0Var2.f6906e, x0Var2.f6907f, x0Var2.f6908g, x0Var2.f6909h, x0Var2.f6910i, x0Var2.f6911j, x0Var2.f6912k, x0Var2.f6913l, x0Var2.f6914m, x0Var2.f6915n, x0Var2.f6918q, x0Var2.f6919r, x0Var2.f6920s, x0Var2.f6916o, i12);
                }
                this.H = false;
                a.m.B();
            }
            jA = -9223372036854775807L;
            this.P = jA;
            z13 = this.I;
            x0Var = this.x;
            if (z13 != x0Var.f6916o) {
                this.x = x0Var.c(z13);
            }
            if (Y()) {
                if (this.J != 0) {
                    this.f6114h.c();
                } else {
                    this.f6114h.c();
                }
                i12 = 0;
            } else {
                if (this.J != 0) {
                    this.f6114h.c();
                } else {
                    this.f6114h.c();
                }
                i12 = 0;
            }
            x0Var2 = this.x;
            if (x0Var2.f6917p != i12) {
                this.x = new x0(x0Var2.f6903a, x0Var2.f6904b, x0Var2.f6905c, x0Var2.d, x0Var2.f6906e, x0Var2.f6907f, x0Var2.f6908g, x0Var2.f6909h, x0Var2.f6910i, x0Var2.f6911j, x0Var2.f6912k, x0Var2.f6913l, x0Var2.f6914m, x0Var2.f6915n, x0Var2.f6918q, x0Var2.f6919r, x0Var2.f6920s, x0Var2.f6916o, i12);
            }
            this.H = false;
            a.m.B();
        }
        X(4);
        c0();
        if (this.x.f6906e == 2) {
            i14 = 0;
            while (true) {
                d1VarArr = this.f6108a;
                if (i14 >= d1VarArr.length) {
                    break;
                    break;
                } else {
                    if (!r(d1VarArr[i14])) {
                    }
                    i14++;
                }
            }
            x0Var3 = this.x;
            if (x0Var3.f6908g) {
                z12 = false;
            } else {
                z12 = false;
            }
        } else {
            z12 = false;
        }
        if (z12) {
            j10 = this.P;
            cVar = this.f6123q;
            if (j10 == -9223372036854775807L) {
                jA = cVar.a();
            } else if (cVar.a() - this.P >= 4000) {
                throw new IllegalStateException("Playback stuck buffering and not loading");
            }
            z13 = this.I;
            x0Var = this.x;
            if (z13 != x0Var.f6916o) {
                this.x = x0Var.c(z13);
            }
            if (Y()) {
                if (this.J != 0) {
                    this.f6114h.c();
                } else {
                    this.f6114h.c();
                }
                i12 = 0;
            } else {
                if (this.J != 0) {
                    this.f6114h.c();
                } else {
                    this.f6114h.c();
                }
                i12 = 0;
            }
            x0Var2 = this.x;
            if (x0Var2.f6917p != i12) {
                this.x = new x0(x0Var2.f6903a, x0Var2.f6904b, x0Var2.f6905c, x0Var2.d, x0Var2.f6906e, x0Var2.f6907f, x0Var2.f6908g, x0Var2.f6909h, x0Var2.f6910i, x0Var2.f6911j, x0Var2.f6912k, x0Var2.f6913l, x0Var2.f6914m, x0Var2.f6915n, x0Var2.f6918q, x0Var2.f6919r, x0Var2.f6920s, x0Var2.f6916o, i12);
            }
            this.H = false;
            a.m.B();
        }
        jA = -9223372036854775807L;
        this.P = jA;
        z13 = this.I;
        x0Var = this.x;
        if (z13 != x0Var.f6916o) {
            this.x = x0Var.c(z13);
        }
        if (Y()) {
            if (this.J != 0) {
                this.f6114h.c();
            } else {
                this.f6114h.c();
            }
            i12 = 0;
        } else {
            if (this.J != 0) {
                this.f6114h.c();
            } else {
                this.f6114h.c();
            }
            i12 = 0;
        }
        x0Var2 = this.x;
        if (x0Var2.f6917p != i12) {
            this.x = new x0(x0Var2.f6903a, x0Var2.f6904b, x0Var2.f6905c, x0Var2.d, x0Var2.f6906e, x0Var2.f6907f, x0Var2.f6908g, x0Var2.f6909h, x0Var2.f6910i, x0Var2.f6911j, x0Var2.f6912k, x0Var2.f6913l, x0Var2.f6914m, x0Var2.f6915n, x0Var2.f6918q, x0Var2.f6919r, x0Var2.f6920s, x0Var2.f6916o, i12);
        }
        this.H = false;
        a.m.B();
    }

    public final void c0() {
        l lVar = this.f6121o;
        lVar.f6244f = false;
        ka.s sVar = lVar.f6240a;
        if (sVar.f13443b) {
            sVar.a(sVar.n());
            sVar.f13443b = false;
        }
        for (d1 d1Var : this.f6108a) {
            if (r(d1Var) && d1Var.getState() == 2) {
                d1Var.stop();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00da  */
    public final void d(boolean[] zArr) throws ExoPlaybackException {
        d1[] d1VarArr;
        Set<d1> set;
        d1[] d1VarArr2;
        ka.m mVar;
        s0 s0Var = this.f6125s;
        p0 p0Var = s0Var.f6500i;
        ia.o oVar = p0Var.f6477n;
        int i10 = 0;
        while (true) {
            d1VarArr = this.f6108a;
            int length = d1VarArr.length;
            set = this.f6109b;
            if (i10 >= length) {
                break;
            }
            if (!oVar.b(i10) && set.remove(d1VarArr[i10])) {
                d1VarArr[i10].reset();
            }
            i10++;
        }
        int i11 = 0;
        while (i11 < d1VarArr.length) {
            if (oVar.b(i11)) {
                boolean z10 = zArr[i11];
                d1 d1Var = d1VarArr[i11];
                if (r(d1Var)) {
                    d1VarArr2 = d1VarArr;
                } else {
                    p0 p0Var2 = s0Var.f6500i;
                    boolean z11 = p0Var2 == s0Var.f6499h;
                    ia.o oVar2 = p0Var2.f6477n;
                    f1 f1Var = oVar2.f12601b[i11];
                    ia.f fVar = oVar2.f12602c[i11];
                    int length2 = fVar != null ? fVar.length() : 0;
                    j0[] j0VarArr = new j0[length2];
                    for (int i12 = 0; i12 < length2; i12++) {
                        j0VarArr[i12] = fVar.h(i12);
                    }
                    boolean z12 = Y() && this.x.f6906e == 3;
                    boolean z13 = !z10 && z12;
                    this.J++;
                    set.add(d1Var);
                    d1VarArr2 = d1VarArr;
                    d1Var.h(f1Var, j0VarArr, p0Var2.f6467c[i11], this.L, z13, z11, p0Var2.e(), p0Var2.f6478o);
                    d1Var.r(11, new g0(this));
                    l lVar = this.f6121o;
                    lVar.getClass();
                    ka.m mVarW = d1Var.w();
                    if (mVarW != null && mVarW != (mVar = lVar.d)) {
                        if (mVar != null) {
                            throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
                        }
                        lVar.d = mVarW;
                        lVar.f6242c = d1Var;
                        mVarW.g(lVar.f6240a.f13445e);
                    }
                    if (z12) {
                        d1Var.start();
                    }
                }
            } else {
                d1VarArr2 = d1VarArr;
            }
            i11++;
            d1VarArr = d1VarArr2;
        }
        p0Var.f6470g = true;
    }

    public final void d0() {
        p0 p0Var = this.f6125s.f6501j;
        boolean z10 = this.D || (p0Var != null && p0Var.f6465a.c());
        x0 x0Var = this.x;
        if (z10 != x0Var.f6908g) {
            this.x = new x0(x0Var.f6903a, x0Var.f6904b, x0Var.f6905c, x0Var.d, x0Var.f6906e, x0Var.f6907f, z10, x0Var.f6909h, x0Var.f6910i, x0Var.f6911j, x0Var.f6912k, x0Var.f6913l, x0Var.f6914m, x0Var.f6915n, x0Var.f6918q, x0Var.f6919r, x0Var.f6920s, x0Var.f6916o, x0Var.f6917p);
        }
    }

    public final long e(l1 l1Var, Object obj, long j10) {
        l1.b bVar = this.f6118l;
        int i10 = l1Var.g(obj, bVar).f6248c;
        l1.c cVar = this.f6117k;
        l1Var.m(i10, cVar);
        if (cVar.f6258f == -9223372036854775807L || !cVar.a() || !cVar.f6261i) {
            return -9223372036854775807L;
        }
        long j11 = cVar.f6259g;
        int i11 = ka.z.f13456a;
        return ka.z.A((j11 == -9223372036854775807L ? System.currentTimeMillis() : j11 + SystemClock.elapsedRealtime()) - cVar.f6258f) - (j10 + bVar.f6249e);
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:67:0x0130  */
    /* JADX WARN: Code duplicated, block: B:69:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0137  */
    /* JADX WARN: Code duplicated, block: B:75:0x014f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0142 -> B:74:0x0144). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void e0() {
        /*
            Method dump skipped, instruction units count: 774
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.h0.e0():void");
    }

    public final long f() {
        p0 p0Var = this.f6125s.f6500i;
        if (p0Var == null) {
            return 0L;
        }
        long jMax = p0Var.f6478o;
        if (!p0Var.d) {
            return jMax;
        }
        int i10 = 0;
        while (true) {
            d1[] d1VarArr = this.f6108a;
            if (i10 >= d1VarArr.length) {
                return jMax;
            }
            if (r(d1VarArr[i10]) && d1VarArr[i10].e() == p0Var.f6467c[i10]) {
                long jT = d1VarArr[i10].t();
                if (jT == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jMax = Math.max(jT, jMax);
            }
            i10++;
        }
    }

    public final void f0(l1 l1Var, u9.n.b bVar, l1 l1Var2, u9.n.b bVar2, long j10) {
        if (!Z(l1Var, bVar)) {
            y0 y0Var = bVar.a() ? y0.d : this.x.f6915n;
            l lVar = this.f6121o;
            if (lVar.f().equals(y0Var)) {
                return;
            }
            lVar.g(y0Var);
            return;
        }
        Object obj = bVar.f16603a;
        l1.b bVar3 = this.f6118l;
        int i10 = l1Var.g(obj, bVar3).f6248c;
        l1.c cVar = this.f6117k;
        l1Var.m(i10, cVar);
        n0.e eVar = cVar.f6263k;
        int i11 = ka.z.f13456a;
        j jVar = (j) this.f6126u;
        jVar.getClass();
        jVar.d = ka.z.A(eVar.f6376a);
        jVar.f6164g = ka.z.A(eVar.f6377b);
        jVar.f6165h = ka.z.A(eVar.f6378c);
        float f10 = eVar.d;
        if (f10 == -3.4028235E38f) {
            f10 = 0.97f;
        }
        jVar.f6168k = f10;
        float f11 = eVar.f6379e;
        if (f11 == -3.4028235E38f) {
            f11 = 1.03f;
        }
        jVar.f6167j = f11;
        if (f10 == 1.0f && f11 == 1.0f) {
            jVar.d = -9223372036854775807L;
        }
        jVar.a();
        if (j10 != -9223372036854775807L) {
            jVar.f6162e = e(l1Var, obj, j10);
        } else {
            if (ka.z.a(!l1Var2.p() ? l1Var2.m(l1Var2.g(bVar2.f16603a, bVar3).f6248c, cVar).f6254a : null, cVar.f6254a)) {
                return;
            } else {
                jVar.f6162e = -9223372036854775807L;
            }
        }
        jVar.a();
    }

    @Override // u9.l.a
    public final void g(u9.l lVar) {
        this.f6114h.k(8, lVar).a();
    }

    public final synchronized void g0(r rVar, long j10) {
        long jA = this.f6123q.a() + j10;
        boolean z10 = false;
        while (!((Boolean) rVar.get()).booleanValue() && j10 > 0) {
            try {
                this.f6123q.d();
                wait(j10);
            } catch (InterruptedException unused) {
                z10 = true;
            }
            j10 = jA - this.f6123q.a();
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public final Pair<u9.n.b, Long> h(l1 l1Var) {
        if (l1Var.p()) {
            return Pair.create(x0.t, 0L);
        }
        Pair<Object, Long> pairI = l1Var.i(this.f6117k, this.f6118l, l1Var.a(this.F), -9223372036854775807L);
        u9.n.b bVarM = this.f6125s.m(l1Var, pairI.first, 0L);
        long jLongValue = ((Long) pairI.second).longValue();
        if (bVarM.a()) {
            Object obj = bVarM.f16603a;
            l1.b bVar = this.f6118l;
            l1Var.g(obj, bVar);
            jLongValue = bVarM.f16605c == bVar.e(bVarM.f16604b) ? bVar.f6251g.f17099c : 0L;
        }
        return Pair.create(bVarM, Long.valueOf(jLongValue));
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        ExoPlaybackException e4;
        int i10;
        IOException iOException;
        p0 p0Var;
        int i11 = 1000;
        try {
            switch (message.what) {
                case 0:
                    x();
                    break;
                case 1:
                    S(message.arg2, 1, message.arg1 != 0, true);
                    break;
                case 2:
                    c();
                    break;
                case 3:
                    J((g) message.obj);
                    break;
                case 4:
                    T((y0) message.obj);
                    break;
                case 5:
                    this.f6128w = (h1) message.obj;
                    break;
                case 6:
                    b0(false, true);
                    break;
                case 7:
                    z();
                    return true;
                case 8:
                    n((u9.l) message.obj);
                    break;
                case 9:
                    i((u9.l) message.obj);
                    break;
                case 10:
                    B();
                    break;
                case 11:
                    U(message.arg1);
                    break;
                case 12:
                    V(message.arg1 != 0);
                    break;
                case 13:
                    O(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    a1 a1Var = (a1) message.obj;
                    a1Var.getClass();
                    L(a1Var);
                    break;
                case 15:
                    M((a1) message.obj);
                    break;
                case 16:
                    y0 y0Var = (y0) message.obj;
                    o(y0Var, y0Var.f6923a, true, false);
                    break;
                case 17:
                    P((a) message.obj);
                    break;
                case 18:
                    a((a) message.obj, message.arg1);
                    break;
                case 19:
                    w((b) message.obj);
                    break;
                case 20:
                    A(message.arg1, message.arg2, (u9.b0) message.obj);
                    break;
                case 21:
                    W((u9.b0) message.obj);
                    break;
                case 22:
                    v();
                    break;
                case 23:
                    R(message.arg1 != 0);
                    break;
                case 24:
                    Q(message.arg1 == 1);
                    break;
                case 25:
                    I(true);
                    break;
                default:
                    return false;
            }
        } catch (ExoPlaybackException e10) {
            e4 = e10;
            if (e4.type == 1 && (p0Var = this.f6125s.f6500i) != null) {
                e4 = e4.copyWithMediaPeriodId(p0Var.f6469f.f6480a);
            }
            if (e4.isRecoverable && this.O == null) {
                ka.a.i("ExoPlayerImplInternal", "Recoverable renderer error", e4);
                this.O = e4;
                ka.j jVar = this.f6114h;
                jVar.j(jVar.k(25, e4));
            } else {
                ExoPlaybackException exoPlaybackException = this.O;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e4);
                    e4 = this.O;
                }
                ka.a.g("ExoPlayerImplInternal", "Playback error", e4);
                b0(true, false);
                this.x = this.x.e(e4);
            }
        } catch (ParserException e11) {
            int i12 = e11.dataType;
            if (i12 == 1) {
                i11 = e11.contentIsMalformed ? 3001 : PlaybackException.ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED;
            } else if (i12 == 4) {
                i11 = e11.contentIsMalformed ? PlaybackException.ERROR_CODE_PARSING_MANIFEST_MALFORMED : PlaybackException.ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED;
            }
            j(e11, i11);
        } catch (DrmSession.DrmSessionException e12) {
            i10 = e12.errorCode;
            iOException = e12;
            j(iOException, i10);
        } catch (BehindLiveWindowException e13) {
            i10 = 1002;
            iOException = e13;
            j(iOException, i10);
        } catch (DataSourceException e14) {
            i10 = e14.reason;
            iOException = e14;
            j(iOException, i10);
        } catch (IOException e15) {
            i10 = 2000;
            iOException = e15;
            j(iOException, i10);
        } catch (RuntimeException e16) {
            e4 = ExoPlaybackException.createForUnexpected(e16, ((e16 instanceof IllegalStateException) || (e16 instanceof IllegalArgumentException)) ? PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK : 1000);
            ka.a.g("ExoPlayerImplInternal", "Playback error", e4);
            b0(true, false);
            this.x = this.x.e(e4);
        }
        u();
        return true;
    }

    public final void i(u9.l lVar) {
        p0 p0Var = this.f6125s.f6501j;
        if (p0Var != null && p0Var.f6465a == lVar) {
            long j10 = this.L;
            if (p0Var != null) {
                ka.a.e(p0Var.f6475l == null);
                if (p0Var.d) {
                    p0Var.f6465a.e(j10 - p0Var.f6478o);
                }
            }
            t();
        }
    }

    public final void j(IOException iOException, int i10) {
        ExoPlaybackException exoPlaybackExceptionCreateForSource = ExoPlaybackException.createForSource(iOException, i10);
        p0 p0Var = this.f6125s.f6499h;
        if (p0Var != null) {
            exoPlaybackExceptionCreateForSource = exoPlaybackExceptionCreateForSource.copyWithMediaPeriodId(p0Var.f6469f.f6480a);
        }
        ka.a.g("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionCreateForSource);
        b0(false, false);
        this.x = this.x.e(exoPlaybackExceptionCreateForSource);
    }

    public final void k(boolean z10) {
        p0 p0Var = this.f6125s.f6501j;
        u9.n.b bVar = p0Var == null ? this.x.f6904b : p0Var.f6469f.f6480a;
        boolean z11 = !this.x.f6912k.equals(bVar);
        if (z11) {
            this.x = this.x.a(bVar);
        }
        x0 x0Var = this.x;
        x0Var.f6918q = p0Var == null ? x0Var.f6920s : p0Var.d();
        x0 x0Var2 = this.x;
        long j10 = x0Var2.f6918q;
        p0 p0Var2 = this.f6125s.f6501j;
        x0Var2.f6919r = p0Var2 != null ? Math.max(0L, j10 - (this.L - p0Var2.f6478o)) : 0L;
        if ((z11 || z10) && p0Var != null && p0Var.d) {
            this.f6112f.a(this.f6108a, p0Var.f6477n.f12602c);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v43 ??, still in use, count: 1, list:
          (r0v43 ?? I:??[OBJECT, ARRAY]) from 0x0034: MOVE (r7v26 ?? I:??[OBJECT, ARRAY]) = (r0v43 ?? I:??[OBJECT, ARRAY]) (LINE:53)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public final void l(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v43 ??, still in use, count: 1, list:
          (r0v43 ?? I:??[OBJECT, ARRAY]) from 0x0034: MOVE (r7v26 ?? I:??[OBJECT, ARRAY]) = (r0v43 ?? I:??[OBJECT, ARRAY]) (LINE:53)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r37v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
        */

    @Override // u9.a0.a
    public final void m(u9.a0 a0Var) {
        this.f6114h.k(9, (u9.l) a0Var).a();
    }

    public final void n(u9.l lVar) throws ExoPlaybackException {
        s0 s0Var = this.f6125s;
        p0 p0Var = s0Var.f6501j;
        if (p0Var != null && p0Var.f6465a == lVar) {
            float f10 = this.f6121o.f().f6923a;
            l1 l1Var = this.x.f6903a;
            p0Var.d = true;
            p0Var.f6476m = p0Var.f6465a.p();
            ia.o oVarG = p0Var.g(f10, l1Var);
            q0 q0Var = p0Var.f6469f;
            long jMax = q0Var.f6481b;
            long j10 = q0Var.f6483e;
            if (j10 != -9223372036854775807L && jMax >= j10) {
                jMax = Math.max(0L, j10 - 1);
            }
            long jA = p0Var.a(oVarG, jMax, false, new boolean[p0Var.f6472i.length]);
            long j11 = p0Var.f6478o;
            q0 q0Var2 = p0Var.f6469f;
            p0Var.f6478o = (q0Var2.f6481b - jA) + j11;
            p0Var.f6469f = q0Var2.b(jA);
            ia.f[] fVarArr = p0Var.f6477n.f12602c;
            m0 m0Var = this.f6112f;
            d1[] d1VarArr = this.f6108a;
            m0Var.a(d1VarArr, fVarArr);
            if (p0Var == s0Var.f6499h) {
                E(p0Var.f6469f.f6481b);
                d(new boolean[d1VarArr.length]);
                x0 x0Var = this.x;
                u9.n.b bVar = x0Var.f6904b;
                long j12 = p0Var.f6469f.f6481b;
                this.x = p(bVar, j12, x0Var.f6905c, j12, false, 5);
            }
            t();
        }
    }

    public final void o(y0 y0Var, float f10, boolean z10, boolean z11) {
        int i10;
        h0 h0Var = this;
        if (z10) {
            if (z11) {
                h0Var.f6129y.a(1);
            }
            x0 x0Var = h0Var.x;
            h0Var = this;
            h0Var.x = new x0(x0Var.f6903a, x0Var.f6904b, x0Var.f6905c, x0Var.d, x0Var.f6906e, x0Var.f6907f, x0Var.f6908g, x0Var.f6909h, x0Var.f6910i, x0Var.f6911j, x0Var.f6912k, x0Var.f6913l, x0Var.f6914m, y0Var, x0Var.f6918q, x0Var.f6919r, x0Var.f6920s, x0Var.f6916o, x0Var.f6917p);
        }
        float f11 = y0Var.f6923a;
        p0 p0Var = h0Var.f6125s.f6499h;
        while (true) {
            i10 = 0;
            if (p0Var == null) {
                break;
            }
            ia.f[] fVarArr = p0Var.f6477n.f12602c;
            int length = fVarArr.length;
            while (i10 < length) {
                ia.f fVar = fVarArr[i10];
                if (fVar != null) {
                    fVar.o(f11);
                }
                i10++;
            }
            p0Var = p0Var.f6475l;
        }
        d1[] d1VarArr = h0Var.f6108a;
        int length2 = d1VarArr.length;
        while (i10 < length2) {
            d1 d1Var = d1VarArr[i10];
            if (d1Var != null) {
                d1Var.o(f10, y0Var.f6923a);
            }
            i10++;
        }
    }

    public final x0 p(u9.n.b bVar, long j10, long j11, long j12, boolean z10, int i10) {
        u9.f0 f0Var;
        ia.o oVar;
        List<k9.a> listOf;
        this.N = (!this.N && j10 == this.x.f6920s && bVar.equals(this.x.f6904b)) ? false : true;
        D();
        x0 x0Var = this.x;
        u9.f0 f0Var2 = x0Var.f6909h;
        ia.o oVar2 = x0Var.f6910i;
        List<k9.a> list = x0Var.f6911j;
        if (this.t.f6841k) {
            p0 p0Var = this.f6125s.f6499h;
            u9.f0 f0Var3 = p0Var == null ? u9.f0.d : p0Var.f6476m;
            ia.o oVar3 = p0Var == null ? this.f6111e : p0Var.f6477n;
            ia.f[] fVarArr = oVar3.f12602c;
            ImmutableList.a aVar = new ImmutableList.a();
            boolean z11 = false;
            for (ia.f fVar : fVarArr) {
                if (fVar != null) {
                    k9.a aVar2 = fVar.h(0).f6181j;
                    if (aVar2 == null) {
                        aVar.c(new k9.a(new k9.a.b[0]));
                    } else {
                        aVar.c(aVar2);
                        z11 = true;
                    }
                }
            }
            ImmutableList immutableListF = z11 ? aVar.f() : ImmutableList.of();
            if (p0Var != null) {
                q0 q0Var = p0Var.f6469f;
                if (q0Var.f6482c != j11) {
                    p0Var.f6469f = q0Var.a(j11);
                }
            }
            listOf = immutableListF;
            f0Var = f0Var3;
            oVar = oVar3;
        } else if (bVar.equals(x0Var.f6904b)) {
            f0Var = f0Var2;
            oVar = oVar2;
            listOf = list;
        } else {
            f0Var = u9.f0.d;
            oVar = this.f6111e;
            listOf = ImmutableList.of();
        }
        if (z10) {
            d dVar = this.f6129y;
            if (!dVar.d || dVar.f6137e == 5) {
                dVar.f6134a = true;
                dVar.d = true;
                dVar.f6137e = i10;
            } else {
                ka.a.c(i10 == 5);
            }
        }
        x0 x0Var2 = this.x;
        long j13 = x0Var2.f6918q;
        p0 p0Var2 = this.f6125s.f6501j;
        return x0Var2.b(bVar, j10, j11, j12, p0Var2 == null ? 0L : Math.max(0L, j13 - (this.L - p0Var2.f6478o)), f0Var, oVar, listOf);
    }

    public final boolean q() {
        p0 p0Var = this.f6125s.f6501j;
        if (p0Var == null) {
            return false;
        }
        return (!p0Var.d ? 0L : p0Var.f6465a.a()) != Long.MIN_VALUE;
    }

    public final boolean s() {
        p0 p0Var = this.f6125s.f6499h;
        long j10 = p0Var.f6469f.f6483e;
        return p0Var.d && (j10 == -9223372036854775807L || this.x.f6920s < j10 || !Y());
    }

    public final void t() {
        boolean zD;
        boolean zQ = q();
        s0 s0Var = this.f6125s;
        if (zQ) {
            p0 p0Var = s0Var.f6501j;
            long jA = !p0Var.d ? 0L : p0Var.f6465a.a();
            p0 p0Var2 = s0Var.f6501j;
            long jMax = p0Var2 != null ? Math.max(0L, jA - (this.L - p0Var2.f6478o)) : 0L;
            if (p0Var != s0Var.f6499h) {
                long j10 = p0Var.f6469f.f6481b;
            }
            zD = this.f6112f.d(jMax, this.f6121o.f().f6923a);
        } else {
            zD = false;
        }
        this.D = zD;
        if (zD) {
            p0 p0Var3 = s0Var.f6501j;
            long j11 = this.L;
            ka.a.e(p0Var3.f6475l == null);
            p0Var3.f6465a.b(j11 - p0Var3.f6478o);
        }
        d0();
    }

    public final void u() {
        d dVar = this.f6129y;
        x0 x0Var = this.x;
        int i10 = 1;
        boolean z10 = dVar.f6134a | (dVar.f6135b != x0Var);
        dVar.f6134a = z10;
        dVar.f6135b = x0Var;
        if (z10) {
            d0 d0Var = (d0) ((s6.b) this.f6124r).f16017b;
            int i11 = d0.f5956g0;
            d0Var.getClass();
            d0Var.f5968i.d(new alldocumentreader.office.viewer.filereader.viewer.pdf.h0(i10, d0Var, dVar));
            this.f6129y = new d(this.x);
        }
    }

    public final void v() {
        l(this.t.b(), true);
    }

    public final void w(b bVar) {
        this.f6129y.a(1);
        bVar.getClass();
        v0 v0Var = this.t;
        v0Var.getClass();
        ka.a.c(v0Var.f6833b.size() >= 0);
        v0Var.f6840j = null;
        l(v0Var.b(), false);
    }

    public final void x() {
        this.f6129y.a(1);
        int i10 = 0;
        C(false, false, false, true);
        this.f6112f.onPrepared();
        X(this.x.f6903a.p() ? 4 : 2);
        ja.m mVarF = this.f6113g.f();
        v0 v0Var = this.t;
        ka.a.e(!v0Var.f6841k);
        v0Var.f6842l = mVarF;
        while (true) {
            ArrayList arrayList = v0Var.f6833b;
            if (i10 >= arrayList.size()) {
                v0Var.f6841k = true;
                this.f6114h.i(2);
                return;
            } else {
                v0.c cVar = (v0.c) arrayList.get(i10);
                v0Var.e(cVar);
                v0Var.f6839i.add(cVar);
                i10++;
            }
        }
    }

    public final synchronized boolean y() {
        if (!this.f6130z && this.f6115i.isAlive()) {
            this.f6114h.i(7);
            g0(new r(this, 1), this.f6127v);
            return this.f6130z;
        }
        return true;
    }

    public final void z() {
        C(true, false, true, false);
        this.f6112f.e();
        X(1);
        this.f6115i.quit();
        synchronized (this) {
            this.f6130z = true;
            notifyAll();
        }
    }
}
