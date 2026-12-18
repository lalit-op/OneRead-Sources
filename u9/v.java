package u9;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.h1;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException;
import com.google.android.exoplayer2.upstream.Loader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes.dex */
public final class v implements l, y8.j, Loader.a<a>, Loader.e, y.c {
    public static final Map<String, String> M;
    public static final j0 N;
    public boolean A;
    public boolean C;
    public boolean D;
    public int E;
    public long G;
    public boolean I;
    public int J;
    public boolean K;
    public boolean L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f16630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ja.h f16631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.d f16632c;
    public final com.google.android.exoplayer2.upstream.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t.a f16633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.c.a f16634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f16635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ja.b f16636h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f16637i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f16638j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final u f16640l;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public l.a f16645q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public o9.b f16646r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f16648u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f16649v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f16650w;
    public e x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public y8.u f16651y;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Loader f16639k = new Loader("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ka.e f16641m = new ka.e();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final h.j f16642n = new h.j(this, 11);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final defpackage.a f16643o = new defpackage.a(this, 14);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Handler f16644p = ka.z.k(null);
    public d[] t = new d[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public y[] f16647s = new y[0];
    public long H = -9223372036854775807L;
    public long F = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f16652z = -9223372036854775807L;
    public int B = 1;

    public final class a implements Loader.d, g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f16653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ja.w f16654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final u f16655c;
        public final y8.j d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ka.e f16656e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f16658g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f16660i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public ja.j f16661j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public y f16663l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f16664m;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final y8.t f16657f = new y8.t();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f16659h = true;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f16662k = -1;

        public a(Uri uri, ja.h hVar, u uVar, y8.j jVar, ka.e eVar) {
            this.f16653a = uri;
            this.f16654b = new ja.w(hVar);
            this.f16655c = uVar;
            this.d = jVar;
            this.f16656e = eVar;
            h.f16578a.getAndIncrement();
            this.f16661j = b(0L);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.d
        public final void a() {
            this.f16658g = true;
        }

        public final ja.j b(long j10) {
            Collections.emptyMap();
            Uri uri = this.f16653a;
            String str = v.this.f16637i;
            Map<String, String> map = v.M;
            if (uri != null) {
                return new ja.j(uri, 0L, 1, null, map, j10, -1L, str, 6, null);
            }
            throw new IllegalStateException("The uri must be set.");
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.d
        public final void load() {
            ja.h gVar;
            int i10;
            int iB = 0;
            while (iB == 0 && !this.f16658g) {
                try {
                    long j10 = this.f16657f.f19022a;
                    ja.j jVarB = b(j10);
                    this.f16661j = jVarB;
                    long jM = this.f16654b.m(jVarB);
                    this.f16662k = jM;
                    if (jM != -1) {
                        this.f16662k = jM + j10;
                    }
                    v.this.f16646r = o9.b.l(this.f16654b.h());
                    ja.w wVar = this.f16654b;
                    o9.b bVar = v.this.f16646r;
                    if (bVar == null || (i10 = bVar.f15022f) == -1) {
                        gVar = wVar;
                    } else {
                        gVar = new g(wVar, i10, this);
                        v vVar = v.this;
                        vVar.getClass();
                        y yVarC = vVar.C(new d(0, true));
                        this.f16663l = yVarC;
                        yVarC.d(v.N);
                    }
                    long jB = j10;
                    ((f6.g) this.f16655c).e(gVar, this.f16653a, this.f16654b.h(), j10, this.f16662k, this.d);
                    if (v.this.f16646r != null) {
                        Object obj = ((f6.g) this.f16655c).f11070b;
                        if (((y8.h) obj) instanceof e9.d) {
                            ((e9.d) ((y8.h) obj)).f10750r = true;
                        }
                    }
                    if (this.f16659h) {
                        u uVar = this.f16655c;
                        long j11 = this.f16660i;
                        y8.h hVar = (y8.h) ((f6.g) uVar).f11070b;
                        hVar.getClass();
                        hVar.f(jB, j11);
                        this.f16659h = false;
                    }
                    while (true) {
                        long j12 = jB;
                        while (true) {
                            if (iB != 0 || this.f16658g) {
                                break;
                            }
                            try {
                                ka.e eVar = this.f16656e;
                                synchronized (eVar) {
                                    while (!eVar.f13382a) {
                                        try {
                                            eVar.wait();
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                                u uVar2 = this.f16655c;
                                y8.t tVar = this.f16657f;
                                f6.g gVar2 = (f6.g) uVar2;
                                y8.h hVar2 = (y8.h) gVar2.f11070b;
                                hVar2.getClass();
                                y8.i iVar = (y8.i) gVar2.f11071c;
                                iVar.getClass();
                                iB = hVar2.b(iVar, tVar);
                                jB = ((f6.g) this.f16655c).b();
                                if (jB > v.this.f16638j + j12) {
                                    this.f16656e.b();
                                    v vVar2 = v.this;
                                    vVar2.f16644p.post(vVar2.f16643o);
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                    }
                    if (iB == 1) {
                        iB = 0;
                    } else if (((f6.g) this.f16655c).b() != -1) {
                        this.f16657f.f19022a = ((f6.g) this.f16655c).b();
                    }
                    a.m.t(this.f16654b);
                } catch (Throwable th3) {
                    if (iB != 1 && ((f6.g) this.f16655c).b() != -1) {
                        this.f16657f.f19022a = ((f6.g) this.f16655c).b();
                    }
                    a.m.t(this.f16654b);
                    throw th3;
                }
            }
        }
    }

    public interface b {
    }

    public final class c implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16666a;

        public c(int i10) {
            this.f16666a = i10;
        }

        @Override // u9.z
        public final boolean a() {
            v vVar = v.this;
            return !vVar.E() && vVar.f16647s[this.f16666a].s(vVar.K);
        }

        @Override // u9.z
        public final int b(t1.b bVar, DecoderInputBuffer decoderInputBuffer, int i10) {
            v vVar = v.this;
            if (vVar.E()) {
                return -3;
            }
            int i11 = this.f16666a;
            vVar.A(i11);
            int iW = vVar.f16647s[i11].w(bVar, decoderInputBuffer, i10, vVar.K);
            if (iW == -3) {
                vVar.B(i11);
            }
            return iW;
        }

        @Override // u9.z
        public final void d() throws IOException {
            v vVar = v.this;
            y yVar = vVar.f16647s[this.f16666a];
            DrmSession drmSession = yVar.f16700h;
            if (drmSession != null && drmSession.getState() == 1) {
                DrmSession.DrmSessionException drmSessionExceptionA = yVar.f16700h.a();
                drmSessionExceptionA.getClass();
                throw drmSessionExceptionA;
            }
            int iB = ((com.google.android.exoplayer2.upstream.a) vVar.d).b(vVar.B);
            Loader loader = vVar.f16639k;
            IOException iOException = loader.f6784c;
            if (iOException != null) {
                throw iOException;
            }
            Loader.c<? extends Loader.d> cVar = loader.f6783b;
            if (cVar != null) {
                if (iB == Integer.MIN_VALUE) {
                    iB = cVar.f6787a;
                }
                IOException iOException2 = cVar.f6790e;
                if (iOException2 != null && cVar.f6791f > iB) {
                    throw iOException2;
                }
            }
        }

        @Override // u9.z
        public final int e(long j10) {
            v vVar = v.this;
            boolean z10 = false;
            if (vVar.E()) {
                return 0;
            }
            int i10 = this.f16666a;
            vVar.A(i10);
            y yVar = vVar.f16647s[i10];
            int iQ = yVar.q(j10, vVar.K);
            synchronized (yVar) {
                if (iQ >= 0) {
                    try {
                        if (yVar.f16711s + iQ <= yVar.f16708p) {
                            z10 = true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                ka.a.c(z10);
                yVar.f16711s += iQ;
            }
            if (iQ == 0) {
                vVar.B(i10);
            }
            return iQ;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f16669b;

        public d(int i10, boolean z10) {
            this.f16668a = i10;
            this.f16669b = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f16668a == dVar.f16668a && this.f16669b == dVar.f16669b;
        }

        public final int hashCode() {
            return (this.f16668a * 31) + (this.f16669b ? 1 : 0);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f0 f16670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f16671b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean[] f16672c;
        public final boolean[] d;

        public e(f0 f0Var, boolean[] zArr) {
            this.f16670a = f0Var;
            this.f16671b = zArr;
            int i10 = f0Var.f16571a;
            this.f16672c = new boolean[i10];
            this.d = new boolean[i10];
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        M = Collections.unmodifiableMap(map);
        j0.a aVar = new j0.a();
        aVar.f6196a = "icy";
        aVar.f6205k = "application/x-icy";
        N = aVar.a();
    }

    public v(Uri uri, ja.h hVar, f6.g gVar, com.google.android.exoplayer2.drm.d dVar, com.google.android.exoplayer2.drm.c.a aVar, com.google.android.exoplayer2.upstream.b bVar, t.a aVar2, b bVar2, ja.b bVar3, String str, int i10) {
        this.f16630a = uri;
        this.f16631b = hVar;
        this.f16632c = dVar;
        this.f16634f = aVar;
        this.d = bVar;
        this.f16633e = aVar2;
        this.f16635g = bVar2;
        this.f16636h = bVar3;
        this.f16637i = str;
        this.f16638j = i10;
        this.f16640l = gVar;
    }

    public final void A(int i10) {
        v();
        e eVar = this.x;
        boolean[] zArr = eVar.d;
        if (zArr[i10]) {
            return;
        }
        j0 j0Var = eVar.f16670a.a(i10).f16569c[0];
        int iH = ka.n.h(j0Var.f6183l);
        long j10 = this.G;
        t.a aVar = this.f16633e;
        aVar.b(new k(1, iH, j0Var, 0, null, aVar.a(j10), -9223372036854775807L));
        zArr[i10] = true;
    }

    public final void B(int i10) {
        v();
        boolean[] zArr = this.x.f16671b;
        if (this.I && zArr[i10] && !this.f16647s[i10].s(false)) {
            this.H = 0L;
            this.I = false;
            this.D = true;
            this.G = 0L;
            this.J = 0;
            for (y yVar : this.f16647s) {
                yVar.x(false);
            }
            l.a aVar = this.f16645q;
            aVar.getClass();
            aVar.m(this);
        }
    }

    public final y C(d dVar) {
        int length = this.f16647s.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (dVar.equals(this.t[i10])) {
                return this.f16647s[i10];
            }
        }
        com.google.android.exoplayer2.drm.d dVar2 = this.f16632c;
        dVar2.getClass();
        com.google.android.exoplayer2.drm.c.a aVar = this.f16634f;
        aVar.getClass();
        y yVar = new y(this.f16636h, dVar2, aVar);
        yVar.f16698f = this;
        int i11 = length + 1;
        d[] dVarArr = (d[]) Arrays.copyOf(this.t, i11);
        dVarArr[length] = dVar;
        int i12 = ka.z.f13456a;
        this.t = dVarArr;
        y[] yVarArr = (y[]) Arrays.copyOf(this.f16647s, i11);
        yVarArr[length] = yVar;
        this.f16647s = yVarArr;
        return yVar;
    }

    public final void D() {
        a aVar = new a(this.f16630a, this.f16631b, this.f16640l, this, this.f16641m);
        if (this.f16649v) {
            ka.a.e(y());
            long j10 = this.f16652z;
            if (j10 != -9223372036854775807L && this.H > j10) {
                this.K = true;
                this.H = -9223372036854775807L;
                return;
            }
            y8.u uVar = this.f16651y;
            uVar.getClass();
            long j11 = uVar.h(this.H).f19023a.f19029b;
            long j12 = this.H;
            aVar.f16657f.f19022a = j11;
            aVar.f16660i = j12;
            aVar.f16659h = true;
            aVar.f16664m = false;
            for (y yVar : this.f16647s) {
                yVar.t = this.H;
            }
            this.H = -9223372036854775807L;
        }
        this.J = w();
        this.f16639k.d(aVar, this, ((com.google.android.exoplayer2.upstream.a) this.d).b(this.B));
        this.f16633e.j(new h(aVar.f16661j), 1, -1, null, 0, null, aVar.f16660i, this.f16652z);
    }

    public final boolean E() {
        return this.D || y();
    }

    @Override // u9.l, u9.a0
    public final long a() {
        if (this.E == 0) {
            return Long.MIN_VALUE;
        }
        return d();
    }

    @Override // u9.l, u9.a0
    public final boolean b(long j10) {
        if (!this.K) {
            Loader loader = this.f16639k;
            if (!(loader.f6784c != null) && !this.I && (!this.f16649v || this.E != 0)) {
                boolean zC = this.f16641m.c();
                if (loader.b()) {
                    return zC;
                }
                D();
                return true;
            }
        }
        return false;
    }

    @Override // u9.l, u9.a0
    public final boolean c() {
        boolean z10;
        if (this.f16639k.b()) {
            ka.e eVar = this.f16641m;
            synchronized (eVar) {
                z10 = eVar.f13382a;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    @Override // u9.l, u9.a0
    public final long d() {
        long jX;
        boolean z10;
        v();
        boolean[] zArr = this.x.f16671b;
        if (this.K) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.H;
        }
        if (this.f16650w) {
            int length = this.f16647s.length;
            jX = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                if (zArr[i10]) {
                    y yVar = this.f16647s[i10];
                    synchronized (yVar) {
                        z10 = yVar.f16714w;
                    }
                    if (!z10) {
                        jX = Math.min(jX, this.f16647s[i10].m());
                    }
                }
            }
        } else {
            jX = Long.MAX_VALUE;
        }
        if (jX == Long.MAX_VALUE) {
            jX = x();
        }
        return jX == Long.MIN_VALUE ? this.G : jX;
    }

    @Override // u9.l, u9.a0
    public final void e(long j10) {
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void f() {
        for (y yVar : this.f16647s) {
            yVar.x(true);
            DrmSession drmSession = yVar.f16700h;
            if (drmSession != null) {
                drmSession.c(yVar.f16697e);
                yVar.f16700h = null;
                yVar.f16699g = null;
            }
        }
        f6.g gVar = (f6.g) this.f16640l;
        y8.h hVar = (y8.h) gVar.f11070b;
        if (hVar != null) {
            hVar.release();
            gVar.f11070b = null;
        }
        gVar.f11071c = null;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.a
    public final void g(Loader.d dVar, long j10, long j11, boolean z10) {
        a aVar = (a) dVar;
        Uri uri = aVar.f16654b.f13130c;
        h hVar = new h();
        this.d.getClass();
        this.f16633e.c(hVar, 1, -1, null, 0, null, aVar.f16660i, this.f16652z);
        if (z10) {
            return;
        }
        if (this.F == -1) {
            this.F = aVar.f16662k;
        }
        for (y yVar : this.f16647s) {
            yVar.x(false);
        }
        if (this.E > 0) {
            l.a aVar2 = this.f16645q;
            aVar2.getClass();
            aVar2.m(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.a
    public final void h(Loader.d dVar, long j10, long j11) {
        y8.u uVar;
        a aVar = (a) dVar;
        if (this.f16652z == -9223372036854775807L && (uVar = this.f16651y) != null) {
            boolean zC = uVar.c();
            long jX = x();
            long j12 = jX == Long.MIN_VALUE ? 0L : jX + 10000;
            this.f16652z = j12;
            ((w) this.f16635g).u(j12, zC, this.A);
        }
        Uri uri = aVar.f16654b.f13130c;
        h hVar = new h();
        this.d.getClass();
        this.f16633e.e(hVar, 1, -1, null, 0, null, aVar.f16660i, this.f16652z);
        if (this.F == -1) {
            this.F = aVar.f16662k;
        }
        this.K = true;
        l.a aVar2 = this.f16645q;
        aVar2.getClass();
        aVar2.m(this);
    }

    @Override // u9.l
    public final void i() throws IOException {
        int iB = ((com.google.android.exoplayer2.upstream.a) this.d).b(this.B);
        Loader loader = this.f16639k;
        IOException iOException = loader.f6784c;
        if (iOException != null) {
            throw iOException;
        }
        Loader.c<? extends Loader.d> cVar = loader.f6783b;
        if (cVar != null) {
            if (iB == Integer.MIN_VALUE) {
                iB = cVar.f6787a;
            }
            IOException iOException2 = cVar.f6790e;
            if (iOException2 != null && cVar.f6791f > iB) {
                throw iOException2;
            }
        }
        if (this.K && !this.f16649v) {
            throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    @Override // u9.l
    public final long j(long j10) {
        boolean z10;
        v();
        boolean[] zArr = this.x.f16671b;
        if (!this.f16651y.c()) {
            j10 = 0;
        }
        this.D = false;
        this.G = j10;
        if (y()) {
            this.H = j10;
            return j10;
        }
        if (this.B != 7) {
            int length = this.f16647s.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    z10 = true;
                    break;
                }
                if (!this.f16647s[i10].A(j10, false) && (zArr[i10] || !this.f16650w)) {
                    z10 = false;
                    break;
                }
                i10++;
            }
            if (z10) {
                return j10;
            }
        }
        this.I = false;
        this.H = j10;
        this.K = false;
        Loader loader = this.f16639k;
        if (loader.b()) {
            for (y yVar : this.f16647s) {
                yVar.i();
            }
            loader.a();
        } else {
            loader.f6784c = null;
            for (y yVar2 : this.f16647s) {
                yVar2.x(false);
            }
        }
        return j10;
    }

    @Override // u9.l
    public final long k(long j10, h1 h1Var) {
        v();
        if (!this.f16651y.c()) {
            return 0L;
        }
        y8.u.a aVarH = this.f16651y.h(j10);
        return h1Var.a(j10, aVarH.f19023a.f19028a, aVarH.f19024b.f19028a);
    }

    @Override // u9.l
    public final void l(l.a aVar, long j10) {
        this.f16645q = aVar;
        this.f16641m.c();
        D();
    }

    @Override // y8.j
    public final void m() {
        this.f16648u = true;
        this.f16644p.post(this.f16642n);
    }

    @Override // u9.l
    public final long n(ia.f[] fVarArr, boolean[] zArr, z[] zVarArr, boolean[] zArr2, long j10) {
        boolean[] zArr3;
        ia.f fVar;
        v();
        e eVar = this.x;
        f0 f0Var = eVar.f16670a;
        int i10 = this.E;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int length = fVarArr.length;
            zArr3 = eVar.f16672c;
            if (i12 >= length) {
                break;
            }
            z zVar = zVarArr[i12];
            if (zVar != null && (fVarArr[i12] == null || !zArr[i12])) {
                int i13 = ((c) zVar).f16666a;
                ka.a.e(zArr3[i13]);
                this.E--;
                zArr3[i13] = false;
                zVarArr[i12] = null;
            }
            i12++;
        }
        boolean z10 = !this.C ? j10 == 0 : i10 != 0;
        for (int i14 = 0; i14 < fVarArr.length; i14++) {
            if (zVarArr[i14] == null && (fVar = fVarArr[i14]) != null) {
                ka.a.e(fVar.length() == 1);
                ka.a.e(fVar.j(0) == 0);
                int iIndexOf = f0Var.f16572b.indexOf(fVar.c());
                if (iIndexOf < 0) {
                    iIndexOf = -1;
                }
                ka.a.e(!zArr3[iIndexOf]);
                this.E++;
                zArr3[iIndexOf] = true;
                zVarArr[i14] = new c(iIndexOf);
                zArr2[i14] = true;
                if (!z10) {
                    y yVar = this.f16647s[iIndexOf];
                    z10 = (yVar.A(j10, true) || yVar.f16709q + yVar.f16711s == 0) ? false : true;
                }
            }
        }
        if (this.E == 0) {
            this.I = false;
            this.D = false;
            Loader loader = this.f16639k;
            if (loader.b()) {
                y[] yVarArr = this.f16647s;
                int length2 = yVarArr.length;
                while (i11 < length2) {
                    yVarArr[i11].i();
                    i11++;
                }
                loader.a();
            } else {
                for (y yVar2 : this.f16647s) {
                    yVar2.x(false);
                }
            }
        } else if (z10) {
            j10 = j(j10);
            while (i11 < zVarArr.length) {
                if (zVarArr[i11] != null) {
                    zArr2[i11] = true;
                }
                i11++;
            }
        }
        this.C = true;
        return j10;
    }

    @Override // u9.l
    public final long o() {
        if (!this.D) {
            return -9223372036854775807L;
        }
        if (!this.K && w() <= this.J) {
            return -9223372036854775807L;
        }
        this.D = false;
        return this.G;
    }

    @Override // u9.l
    public final f0 p() {
        v();
        return this.x.f16670a;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c3  */
    @Override // com.google.android.exoplayer2.upstream.Loader.a
    public final Loader.b q(Loader.d dVar, long j10, long j11, IOException iOException, int i10) {
        boolean z10;
        Loader.b bVar;
        Loader.b bVar2;
        y8.u uVar;
        a aVar = (a) dVar;
        if (this.F == -1) {
            this.F = aVar.f16662k;
        }
        Uri uri = aVar.f16654b.f13130c;
        h hVar = new h();
        ka.z.H(aVar.f16660i);
        ka.z.H(this.f16652z);
        com.google.android.exoplayer2.upstream.b bVar3 = this.d;
        ((com.google.android.exoplayer2.upstream.a) bVar3).getClass();
        long jMin = ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader.UnexpectedLoaderException) || DataSourceException.isCausedByPositionOutOfRange(iOException)) ? -9223372036854775807L : Math.min((i10 - 1) * 1000, 5000);
        if (jMin == -9223372036854775807L) {
            bVar2 = Loader.f6781f;
        } else {
            int iW = w();
            int i11 = iW > this.J ? 1 : 0;
            if (this.F == -1 && ((uVar = this.f16651y) == null || uVar.i() == -9223372036854775807L)) {
                if (!this.f16649v || E()) {
                    this.D = this.f16649v;
                    this.G = 0L;
                    this.J = 0;
                    for (y yVar : this.f16647s) {
                        yVar.x(false);
                    }
                    aVar.f16657f.f19022a = 0L;
                    aVar.f16660i = 0L;
                    aVar.f16659h = true;
                    aVar.f16664m = false;
                } else {
                    this.I = true;
                    z10 = false;
                }
                if (z10) {
                    bVar = new Loader.b(i11, jMin);
                } else {
                    bVar = Loader.f6780e;
                }
                bVar2 = bVar;
            } else {
                this.J = iW;
            }
            z10 = true;
            if (z10) {
                bVar = new Loader.b(i11, jMin);
            } else {
                bVar = Loader.f6780e;
            }
            bVar2 = bVar;
        }
        int i12 = bVar2.f6785a;
        boolean z11 = !(i12 == 0 || i12 == 1);
        this.f16633e.g(hVar, 1, -1, null, 0, null, aVar.f16660i, this.f16652z, iOException, z11);
        if (z11) {
            bVar3.getClass();
        }
        return bVar2;
    }

    @Override // y8.j
    public final y8.w r(int i10, int i11) {
        return C(new d(i10, false));
    }

    @Override // u9.y.c
    public final void s() {
        this.f16644p.post(this.f16642n);
    }

    @Override // u9.l
    public final void t(long j10, boolean z10) {
        v();
        if (y()) {
            return;
        }
        boolean[] zArr = this.x.f16672c;
        int length = this.f16647s.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f16647s[i10].h(j10, z10, zArr[i10]);
        }
    }

    @Override // y8.j
    public final void u(y8.u uVar) {
        this.f16644p.post(new androidx.appcompat.app.d.a(4, this, uVar));
    }

    @EnsuresNonNull({"trackState", "seekMap"})
    public final void v() {
        ka.a.e(this.f16649v);
        this.x.getClass();
        this.f16651y.getClass();
    }

    public final int w() {
        int i10 = 0;
        for (y yVar : this.f16647s) {
            i10 += yVar.f16709q + yVar.f16708p;
        }
        return i10;
    }

    public final long x() {
        long jMax = Long.MIN_VALUE;
        for (y yVar : this.f16647s) {
            jMax = Math.max(jMax, yVar.m());
        }
        return jMax;
    }

    public final boolean y() {
        return this.H != -9223372036854775807L;
    }

    public final void z() {
        k9.a aVar;
        int i10;
        if (this.L || this.f16649v || !this.f16648u || this.f16651y == null) {
            return;
        }
        for (y yVar : this.f16647s) {
            if (yVar.r() == null) {
                return;
            }
        }
        ka.e eVar = this.f16641m;
        synchronized (eVar) {
            eVar.f13382a = false;
        }
        int length = this.f16647s.length;
        e0[] e0VarArr = new e0[length];
        boolean[] zArr = new boolean[length];
        for (int i11 = 0; i11 < length; i11++) {
            j0 j0VarR = this.f16647s[i11].r();
            j0VarR.getClass();
            String str = j0VarR.f6183l;
            boolean zI = ka.n.i(str);
            boolean z10 = zI || ka.n.k(str);
            zArr[i11] = z10;
            this.f16650w = z10 | this.f16650w;
            o9.b bVar = this.f16646r;
            if (bVar != null) {
                if (zI || this.t[i11].f16669b) {
                    k9.a aVar2 = j0VarR.f6181j;
                    if (aVar2 == null) {
                        aVar = new k9.a(bVar);
                    } else {
                        int i12 = ka.z.f13456a;
                        k9.a.b[] bVarArr = aVar2.f13366a;
                        Object[] objArrCopyOf = Arrays.copyOf(bVarArr, bVarArr.length + 1);
                        System.arraycopy(new k9.a.b[]{bVar}, 0, objArrCopyOf, bVarArr.length, 1);
                        aVar = new k9.a((k9.a.b[]) objArrCopyOf);
                    }
                    j0.a aVar3 = new j0.a(j0VarR);
                    aVar3.f6203i = aVar;
                    j0VarR = new j0(aVar3);
                }
                if (zI && j0VarR.f6177f == -1 && j0VarR.f6178g == -1 && (i10 = bVar.f15018a) != -1) {
                    j0.a aVar4 = new j0.a(j0VarR);
                    aVar4.f6200f = i10;
                    j0VarR = new j0(aVar4);
                }
            }
            int iB = this.f16632c.b(j0VarR);
            j0.a aVarA = j0VarR.a();
            aVarA.D = iB;
            e0VarArr[i11] = new e0(Integer.toString(i11), aVarA.a());
        }
        this.x = new e(new f0(e0VarArr), zArr);
        this.f16649v = true;
        l.a aVar5 = this.f16645q;
        aVar5.getClass();
        aVar5.g(this);
    }
}
