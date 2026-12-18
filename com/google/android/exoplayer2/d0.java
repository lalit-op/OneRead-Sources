package com.google.android.exoplayer2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends e implements o {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final /* synthetic */ int f5956g0 = 0;
    public final n1 A;
    public final o1 B;
    public final long C;
    public int D;
    public int E;
    public boolean F;
    public int G;
    public final h1 H;
    public u9.b0 I;
    public z0.a J;
    public o0 K;
    public AudioTrack L;
    public Object M;
    public Surface N;
    public SurfaceHolder O;
    public SphericalGLSurfaceView P;
    public boolean Q;
    public TextureView R;
    public final int S;
    public int T;
    public int U;
    public final v8.d V;
    public float W;
    public boolean X;
    public List<y9.a> Y;
    public final boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f5957a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ia.o f5958b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public n f5959b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z0.a f5960c;
    public o0 c0;
    public final ka.e d = new ka.e();

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public x0 f5961d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f5962e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f5963e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z0 f5964f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f5965f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d1[] f5966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ia.n f5967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ka.j f5968i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s6.b f5969j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h0 f5970k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ka.l<z0.c> f5971l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArraySet<o.a> f5972m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final l1.b f5973n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f5974o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f5975p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final u9.n.a f5976q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final u8.a f5977r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Looper f5978s;
    public final ja.d t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ka.t f5979u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b f5980v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final c f5981w;
    public final com.google.android.exoplayer2.b x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final com.google.android.exoplayer2.d f5982y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final j1 f5983z;

    public static final class a {
        public static u8.x a() {
            return new u8.x(new u8.x.a(LogSessionId.LOG_SESSION_ID_NONE));
        }
    }

    public final class b implements la.o, com.google.android.exoplayer2.audio.a, y9.k, k9.e, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.b, com.google.android.exoplayer2.d.b, com.google.android.exoplayer2.b.InterfaceC0057b, j1.a, o.a {
        public b() {
        }

        @Override // com.google.android.exoplayer2.audio.a
        public final void a(w8.e eVar) {
            d0 d0Var = d0.this;
            d0Var.getClass();
            d0Var.f5977r.a(eVar);
        }

        @Override // la.o
        public final void b(String str) {
            d0.this.f5977r.b(str);
        }

        @Override // la.o
        public final void c(int i10, long j10) {
            d0.this.f5977r.c(i10, j10);
        }

        @Override // com.google.android.exoplayer2.audio.a
        public final void d(w8.e eVar) {
            d0.this.f5977r.d(eVar);
        }

        @Override // com.google.android.exoplayer2.audio.a
        public final void e(String str) {
            d0.this.f5977r.e(str);
        }

        @Override // la.o
        public final void f(w8.e eVar) {
            d0.this.f5977r.f(eVar);
        }

        @Override // la.o
        public final void g(int i10, long j10) {
            d0.this.f5977r.g(i10, j10);
        }

        @Override // la.o
        public final void h(long j10, String str, long j11) {
            d0.this.f5977r.h(j10, str, j11);
        }

        @Override // com.google.android.exoplayer2.audio.a
        public final void i(long j10, String str, long j11) {
            d0.this.f5977r.i(j10, str, j11);
        }

        @Override // la.o
        public final void j(w8.e eVar) {
            d0 d0Var = d0.this;
            d0Var.getClass();
            d0Var.f5977r.j(eVar);
        }

        @Override // com.google.android.exoplayer2.audio.a
        public final void k(Exception exc) {
            d0.this.f5977r.k(exc);
        }

        @Override // com.google.android.exoplayer2.audio.a
        public final void l(long j10) {
            d0.this.f5977r.l(j10);
        }

        @Override // com.google.android.exoplayer2.audio.a
        public final void m(Exception exc) {
            d0.this.f5977r.m(exc);
        }

        @Override // la.o
        public final void n(Exception exc) {
            d0.this.f5977r.n(exc);
        }

        @Override // com.google.android.exoplayer2.audio.a
        public final void o(j0 j0Var, w8.g gVar) {
            d0 d0Var = d0.this;
            d0Var.getClass();
            d0Var.f5977r.o(j0Var, gVar);
        }

        @Override // y9.k
        public final void onCues(List<y9.a> list) {
            d0 d0Var = d0.this;
            d0Var.Y = list;
            d0Var.f5971l.d(27, new s6.b(list, 7));
        }

        @Override // k9.e
        public final void onMetadata(k9.a aVar) {
            d0 d0Var = d0.this;
            o0 o0Var = d0Var.c0;
            o0Var.getClass();
            o0.a aVar2 = new o0.a(o0Var);
            int i10 = 0;
            while (true) {
                k9.a.b[] bVarArr = aVar.f13366a;
                if (i10 >= bVarArr.length) {
                    break;
                }
                bVarArr[i10].a(aVar2);
                i10++;
            }
            d0Var.c0 = new o0(aVar2);
            o0 o0VarQ = d0Var.q();
            boolean zEquals = o0VarQ.equals(d0Var.K);
            ka.l<z0.c> lVar = d0Var.f5971l;
            int i11 = 3;
            if (!zEquals) {
                d0Var.K = o0VarQ;
                lVar.b(14, new a5.d(this, i11));
            }
            lVar.b(28, new alldocumentreader.office.viewer.filereader.viewer.pdf.h(aVar, i11));
            lVar.a();
        }

        @Override // com.google.android.exoplayer2.audio.a
        public final void onSkipSilenceEnabledChanged(final boolean z10) {
            d0 d0Var = d0.this;
            if (d0Var.X == z10) {
                return;
            }
            d0Var.X = z10;
            d0Var.f5971l.d(23, new ka.l.a() { // from class: com.google.android.exoplayer2.f0
                @Override // ka.l.a
                public final void invoke(Object obj) {
                    ((z0.c) obj).onSkipSilenceEnabledChanged(z10);
                }
            });
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            d0 d0Var = d0.this;
            d0Var.getClass();
            Surface surface = new Surface(surfaceTexture);
            d0Var.J(surface);
            d0Var.N = surface;
            d0Var.A(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            d0 d0Var = d0.this;
            d0Var.J(null);
            d0Var.A(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            d0.this.A(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // la.o
        public final void onVideoSizeChanged(la.p pVar) {
            d0 d0Var = d0.this;
            d0Var.getClass();
            d0Var.f5971l.d(25, new a5.d(pVar, 4));
        }

        @Override // la.o
        public final void p(long j10, Object obj) {
            d0 d0Var = d0.this;
            d0Var.f5977r.p(j10, obj);
            if (d0Var.M == obj) {
                d0Var.f5971l.d(26, new a5.c(3));
            }
        }

        @Override // com.google.android.exoplayer2.audio.a
        public final /* synthetic */ void q() {
        }

        @Override // la.o
        public final /* synthetic */ void r() {
        }

        @Override // com.google.android.exoplayer2.audio.a
        public final void s(int i10, long j10, long j11) {
            d0.this.f5977r.s(i10, j10, j11);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            d0.this.A(i11, i12);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            d0 d0Var = d0.this;
            if (d0Var.Q) {
                d0Var.J(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            d0 d0Var = d0.this;
            if (d0Var.Q) {
                d0Var.J(null);
            }
            d0Var.A(0, 0);
        }

        @Override // la.o
        public final void t(j0 j0Var, w8.g gVar) {
            d0 d0Var = d0.this;
            d0Var.getClass();
            d0Var.f5977r.t(j0Var, gVar);
        }

        @Override // com.google.android.exoplayer2.o.a
        public final /* synthetic */ void u() {
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.b
        public final void v() {
            d0.this.J(null);
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.b
        public final void w(Surface surface) {
            d0.this.J(surface);
        }

        @Override // com.google.android.exoplayer2.o.a
        public final void x() {
            d0.this.Q();
        }
    }

    public static final class c implements la.i, ma.a, a1.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public la.i f5985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ma.a f5986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public la.i f5987c;
        public ma.a d;

        @Override // ma.a
        public final void b(long j10, float[] fArr) {
            ma.a aVar = this.d;
            if (aVar != null) {
                aVar.b(j10, fArr);
            }
            ma.a aVar2 = this.f5986b;
            if (aVar2 != null) {
                aVar2.b(j10, fArr);
            }
        }

        @Override // ma.a
        public final void f() {
            ma.a aVar = this.d;
            if (aVar != null) {
                aVar.f();
            }
            ma.a aVar2 = this.f5986b;
            if (aVar2 != null) {
                aVar2.f();
            }
        }

        @Override // la.i
        public final void g(long j10, long j11, j0 j0Var, MediaFormat mediaFormat) {
            la.i iVar = this.f5987c;
            if (iVar != null) {
                iVar.g(j10, j11, j0Var, mediaFormat);
            }
            la.i iVar2 = this.f5985a;
            if (iVar2 != null) {
                iVar2.g(j10, j11, j0Var, mediaFormat);
            }
        }

        @Override // com.google.android.exoplayer2.a1.b
        public final void r(int i10, Object obj) {
            ma.a cameraMotionListener;
            if (i10 == 7) {
                this.f5985a = (la.i) obj;
                return;
            }
            if (i10 == 8) {
                this.f5986b = (ma.a) obj;
                return;
            }
            if (i10 != 10000) {
                return;
            }
            SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
            if (sphericalGLSurfaceView == null) {
                cameraMotionListener = null;
                this.f5987c = null;
            } else {
                this.f5987c = sphericalGLSurfaceView.getVideoFrameMetadataListener();
                cameraMotionListener = sphericalGLSurfaceView.getCameraMotionListener();
            }
            this.d = cameraMotionListener;
        }
    }

    public static final class d implements t0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f5988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public l1 f5989b;

        public d(u9.j.a aVar, Object obj) {
            this.f5988a = obj;
            this.f5989b = aVar;
        }

        @Override // com.google.android.exoplayer2.t0
        public final Object a() {
            return this.f5988a;
        }

        @Override // com.google.android.exoplayer2.t0
        public final l1 b() {
            return this.f5989b;
        }
    }

    static {
        i0.a("goog.exo.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public d0(o.b bVar) {
        try {
            String hexString = Integer.toHexString(System.identityHashCode(this));
            String str = ka.z.f13459e;
            StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + 30 + String.valueOf(str).length());
            sb2.append("Init ");
            sb2.append(hexString);
            sb2.append(" [ExoPlayerLib/2.17.1] [");
            sb2.append(str);
            sb2.append("]");
            Log.i("ExoPlayerImpl", sb2.toString());
            Context context = bVar.f6402a;
            Looper looper = bVar.f6409i;
            this.f5962e = context.getApplicationContext();
            com.google.common.base.c<ka.c, u8.a> cVar = bVar.f6408h;
            ka.t tVar = bVar.f6403b;
            this.f5977r = cVar.apply(tVar);
            this.V = bVar.f6410j;
            this.S = bVar.f6411k;
            this.X = false;
            this.C = bVar.f6416p;
            b bVar2 = new b();
            this.f5980v = bVar2;
            this.f5981w = new c();
            Handler handler = new Handler(looper);
            d1[] d1VarArrA = bVar.f6404c.get().a(handler, bVar2, bVar2, bVar2, bVar2);
            this.f5966g = d1VarArrA;
            ka.a.e(d1VarArrA.length > 0);
            this.f5967h = bVar.f6405e.get();
            this.f5976q = bVar.d.get();
            this.t = bVar.f6407g.get();
            this.f5975p = bVar.f6412l;
            this.H = bVar.f6413m;
            this.f5978s = looper;
            this.f5979u = tVar;
            this.f5964f = this;
            this.f5971l = new ka.l<>(looper, tVar, new alldocumentreader.office.viewer.filereader.viewer.pdf.h(this, 2));
            this.f5972m = new CopyOnWriteArraySet<>();
            this.f5974o = new ArrayList();
            this.I = new u9.b0.a();
            this.f5958b = new ia.o(new f1[d1VarArrA.length], new ia.f[d1VarArrA.length], m1.f6272b, null);
            this.f5973n = new l1.b();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 20, 30, 21, 22, 23, 24, 25, 26, 27, 28};
            for (int i10 = 0; i10 < 20; i10++) {
                int i11 = iArr[i10];
                ka.a.e(true);
                sparseBooleanArray.append(i11, true);
            }
            ia.n nVar = this.f5967h;
            nVar.getClass();
            if (nVar instanceof ia.d) {
                ka.a.e(!false);
                sparseBooleanArray.append(29, true);
            }
            ka.a.e(true);
            ka.h hVar = new ka.h(sparseBooleanArray);
            this.f5960c = new z0.a(hVar);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            for (int i12 = 0; i12 < hVar.b(); i12++) {
                int iA = hVar.a(i12);
                ka.a.e(true);
                sparseBooleanArray2.append(iA, true);
            }
            ka.a.e(true);
            sparseBooleanArray2.append(4, true);
            ka.a.e(true);
            sparseBooleanArray2.append(10, true);
            ka.a.e(!false);
            this.J = new z0.a(new ka.h(sparseBooleanArray2));
            this.f5968i = this.f5979u.c(this.f5978s, null);
            s6.b bVar3 = new s6.b(this, 5);
            this.f5969j = bVar3;
            this.f5961d0 = x0.h(this.f5958b);
            this.f5977r.y(this.f5964f, this.f5978s);
            int i13 = ka.z.f13456a;
            this.f5970k = new h0(this.f5966g, this.f5967h, this.f5958b, bVar.f6406f.get(), this.t, 0, this.f5977r, this.H, bVar.f6414n, bVar.f6415o, false, this.f5978s, this.f5979u, bVar3, i13 < 31 ? new u8.x() : a.a());
            this.W = 1.0f;
            o0 o0Var = o0.H;
            this.K = o0Var;
            this.c0 = o0Var;
            int iGenerateAudioSessionId = -1;
            this.f5963e0 = -1;
            if (i13 < 21) {
                AudioTrack audioTrack = this.L;
                if (audioTrack != null && audioTrack.getAudioSessionId() != 0) {
                    this.L.release();
                    this.L = null;
                }
                if (this.L == null) {
                    this.L = new AudioTrack(3, 4000, 4, 2, 2, 0, 0);
                }
                iGenerateAudioSessionId = this.L.getAudioSessionId();
            } else {
                AudioManager audioManager = (AudioManager) this.f5962e.getSystemService("audio");
                if (audioManager != null) {
                    iGenerateAudioSessionId = audioManager.generateAudioSessionId();
                }
            }
            ImmutableList.of();
            this.Z = true;
            u8.a aVar = this.f5977r;
            aVar.getClass();
            ka.l<z0.c> lVar = this.f5971l;
            if (!lVar.f13399g) {
                lVar.d.add(new ka.l.c<>(aVar));
            }
            this.t.a(new Handler(this.f5978s), this.f5977r);
            this.f5972m.add(this.f5980v);
            com.google.android.exoplayer2.b bVar4 = new com.google.android.exoplayer2.b(context, handler, this.f5980v);
            this.x = bVar4;
            bVar4.a();
            com.google.android.exoplayer2.d dVar = new com.google.android.exoplayer2.d(context, handler, this.f5980v);
            this.f5982y = dVar;
            dVar.c();
            j1 j1Var = new j1(context, handler, this.f5980v);
            this.f5983z = j1Var;
            j1Var.b(ka.z.v(this.V.f17030c));
            this.A = new n1(context);
            this.B = new o1(context);
            this.f5959b0 = r(j1Var);
            F(1, 10, Integer.valueOf(iGenerateAudioSessionId));
            F(2, 10, Integer.valueOf(iGenerateAudioSessionId));
            F(1, 3, this.V);
            F(2, 4, Integer.valueOf(this.S));
            F(2, 5, 0);
            F(1, 9, Boolean.valueOf(this.X));
            F(2, 7, this.f5981w);
            F(6, 8, this.f5981w);
        } finally {
            this.d.c();
        }
    }

    public static n r(j1 j1Var) {
        j1Var.getClass();
        return new n(0, ka.z.f13456a >= 28 ? j1Var.d.getStreamMinVolume(j1Var.f6223f) : 0, j1Var.d.getStreamMaxVolume(j1Var.f6223f));
    }

    public static long w(x0 x0Var) {
        l1.c cVar = new l1.c();
        l1.b bVar = new l1.b();
        x0Var.f6903a.g(x0Var.f6904b.f16603a, bVar);
        long j10 = x0Var.f6905c;
        return j10 == -9223372036854775807L ? x0Var.f6903a.m(bVar.f6248c, cVar).f6265m : bVar.f6249e + j10;
    }

    public static boolean x(x0 x0Var) {
        return x0Var.f6906e == 3 && x0Var.f6913l && x0Var.f6914m == 0;
    }

    public final void A(final int i10, final int i11) {
        if (i10 == this.T && i11 == this.U) {
            return;
        }
        this.T = i10;
        this.U = i11;
        this.f5971l.d(24, new ka.l.a() { // from class: com.google.android.exoplayer2.u
            @Override // ka.l.a
            public final void invoke(Object obj) {
                ((z0.c) obj).onSurfaceSizeChanged(i10, i11);
            }
        });
    }

    public final void B() {
        R();
        R();
        boolean z10 = this.f5961d0.f6913l;
        int iE = this.f5982y.e(2, z10);
        O(iE, (!z10 || iE == 1) ? 1 : 2, z10);
        x0 x0Var = this.f5961d0;
        if (x0Var.f6906e != 1) {
            return;
        }
        x0 x0VarE = x0Var.e(null);
        x0 x0VarF = x0VarE.f(x0VarE.f6903a.p() ? 4 : 2);
        this.D++;
        this.f5970k.f6114h.e(0).a();
        P(x0VarF, 1, 1, false, false, 5, -9223372036854775807L, -1);
    }

    public final void C() {
        String str;
        AudioTrack audioTrack;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str2 = ka.z.f13459e;
        HashSet<String> hashSet = i0.f6155a;
        synchronized (i0.class) {
            str = i0.f6156b;
        }
        StringBuilder sbF = a.a.f(a.j.f(str, a.j.f(str2, a.j.f(hexString, 36))), "Release ", hexString, " [ExoPlayerLib/2.17.1] [", str2);
        sbF.append("] [");
        sbF.append(str);
        sbF.append("]");
        Log.i("ExoPlayerImpl", sbF.toString());
        R();
        if (ka.z.f13456a < 21 && (audioTrack = this.L) != null) {
            audioTrack.release();
            this.L = null;
        }
        this.x.a();
        j1 j1Var = this.f5983z;
        j1.b bVar = j1Var.f6222e;
        if (bVar != null) {
            try {
                j1Var.f6219a.unregisterReceiver(bVar);
            } catch (RuntimeException e4) {
                ka.a.i("StreamVolumeManager", "Error unregistering stream volume receiver", e4);
            }
            j1Var.f6222e = null;
        }
        int i10 = 0;
        this.A.getClass();
        this.B.getClass();
        com.google.android.exoplayer2.d dVar = this.f5982y;
        dVar.f5949c = null;
        dVar.a();
        if (!this.f5970k.y()) {
            this.f5971l.d(10, new a0(i10));
        }
        this.f5971l.c();
        this.f5968i.f();
        this.t.d(this.f5977r);
        x0 x0VarF = this.f5961d0.f(1);
        this.f5961d0 = x0VarF;
        x0 x0VarA = x0VarF.a(x0VarF.f6904b);
        this.f5961d0 = x0VarA;
        x0VarA.f6918q = x0VarA.f6920s;
        this.f5961d0.f6919r = 0L;
        this.f5977r.release();
        E();
        Surface surface = this.N;
        if (surface != null) {
            surface.release();
            this.N = null;
        }
        ImmutableList.of();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d2  */
    public final x0 D(int i10) {
        Pair<Object, Long> pairZ;
        x0 x0VarY;
        int i11;
        ArrayList arrayList = this.f5974o;
        boolean z10 = false;
        ka.a.c(i10 >= 0 && i10 <= arrayList.size());
        int iJ = j();
        l1 l1VarL = l();
        int size = arrayList.size();
        this.D++;
        for (int i12 = i10 - 1; i12 >= 0; i12--) {
            arrayList.remove(i12);
        }
        this.I = this.I.b(i10);
        b1 b1Var = new b1(arrayList, this.I);
        x0 x0Var = this.f5961d0;
        long jF = f();
        int iU = -1;
        long jH = -9223372036854775807L;
        if (l1VarL.p() || b1Var.p()) {
            boolean z11 = !l1VarL.p() && b1Var.p();
            iU = z11 ? -1 : u();
            if (z11) {
            }
            pairZ = z(b1Var, iU, jF);
            x0VarY = y(x0Var, b1Var, pairZ);
            i11 = x0VarY.f6906e;
            if (i11 != 1 && i11 != 4 && i10 > 0 && i10 == size && iJ >= x0VarY.f6903a.o()) {
                z10 = true;
            }
            if (z10) {
                x0VarY = x0VarY.f(4);
            }
            this.f5970k.f6114h.b(this.I, i10).a();
            return x0VarY;
        }
        pairZ = l1VarL.i(this.f6079a, this.f5973n, j(), ka.z.A(jF));
        Object obj = pairZ.first;
        if (b1Var.b(obj) == -1) {
            Object objH = h0.H(this.f6079a, this.f5973n, 0, false, obj, l1VarL, b1Var);
            if (objH != null) {
                l1.b bVar = this.f5973n;
                b1Var.g(objH, bVar);
                iU = bVar.f6248c;
                jH = ka.z.H(b1Var.m(iU, this.f6079a).f6265m);
            }
        }
        x0VarY = y(x0Var, b1Var, pairZ);
        i11 = x0VarY.f6906e;
        if (i11 != 1) {
            z10 = true;
        }
        if (z10) {
            x0VarY = x0VarY.f(4);
        }
        this.f5970k.f6114h.b(this.I, i10).a();
        return x0VarY;
        jF = jH;
        pairZ = z(b1Var, iU, jF);
        x0VarY = y(x0Var, b1Var, pairZ);
        i11 = x0VarY.f6906e;
        if (i11 != 1) {
            z10 = true;
        }
        if (z10) {
            x0VarY = x0VarY.f(4);
        }
        this.f5970k.f6114h.b(this.I, i10).a();
        return x0VarY;
    }

    public final void E() {
        SphericalGLSurfaceView sphericalGLSurfaceView = this.P;
        b bVar = this.f5980v;
        if (sphericalGLSurfaceView != null) {
            a1 a1VarS = s(this.f5981w);
            ka.a.e(!a1VarS.f5800g);
            a1VarS.d = Constants.CP_MAC_ROMAN;
            ka.a.e(!a1VarS.f5800g);
            a1VarS.f5798e = null;
            a1VarS.c();
            this.P.f6865a.remove(bVar);
            this.P = null;
        }
        TextureView textureView = this.R;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != bVar) {
                Log.w("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.R.setSurfaceTextureListener(null);
            }
            this.R = null;
        }
        SurfaceHolder surfaceHolder = this.O;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(bVar);
            this.O = null;
        }
    }

    public final void F(int i10, int i11, Object obj) {
        for (d1 d1Var : this.f5966g) {
            if (d1Var.x() == i10) {
                a1 a1VarS = s(d1Var);
                ka.a.e(!a1VarS.f5800g);
                a1VarS.d = i11;
                ka.a.e(!a1VarS.f5800g);
                a1VarS.f5798e = obj;
                a1VarS.c();
            }
        }
    }

    public final void G(List list) {
        R();
        u();
        m();
        this.D++;
        ArrayList arrayList = this.f5974o;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i10 = size - 1; i10 >= 0; i10--) {
                arrayList.remove(i10);
            }
            this.I = this.I.b(size);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            v0.c cVar = new v0.c((u9.n) list.get(i11), this.f5975p);
            arrayList2.add(cVar);
            arrayList.add(i11 + 0, new d(cVar.f6849a.f16589o, cVar.f6850b));
        }
        this.I = this.I.e(arrayList2.size());
        b1 b1Var = new b1(arrayList, this.I);
        boolean zP = b1Var.p();
        int i12 = b1Var.f5936f;
        if (!zP && -1 >= i12) {
            throw new IllegalSeekPositionException(b1Var, -1, -9223372036854775807L);
        }
        int iA = b1Var.a(false);
        x0 x0VarY = y(this.f5961d0, b1Var, z(b1Var, iA, -9223372036854775807L));
        int i13 = x0VarY.f6906e;
        if (iA != -1 && i13 != 1) {
            i13 = (b1Var.p() || iA >= i12) ? 4 : 2;
        }
        x0 x0VarF = x0VarY.f(i13);
        long jA = ka.z.A(-9223372036854775807L);
        u9.b0 b0Var = this.I;
        h0 h0Var = this.f5970k;
        h0Var.getClass();
        h0Var.f6114h.k(17, new h0.a(arrayList2, b0Var, iA, jA)).a();
        P(x0VarF, 0, 1, false, (this.f5961d0.f6904b.f16603a.equals(x0VarF.f6904b.f16603a) || this.f5961d0.f6903a.p()) ? false : true, 4, t(x0VarF), -1);
    }

    public final void H(SurfaceHolder surfaceHolder) {
        this.Q = false;
        this.O = surfaceHolder;
        surfaceHolder.addCallback(this.f5980v);
        Surface surface = this.O.getSurface();
        if (surface == null || !surface.isValid()) {
            A(0, 0);
        } else {
            Rect surfaceFrame = this.O.getSurfaceFrame();
            A(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public final void I(boolean z10) {
        R();
        R();
        int iE = this.f5982y.e(this.f5961d0.f6906e, z10);
        int i10 = 1;
        if (z10 && iE != 1) {
            i10 = 2;
        }
        O(iE, i10, z10);
    }

    public final void J(Object obj) {
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        for (d1 d1Var : this.f5966g) {
            if (d1Var.x() == 2) {
                a1 a1VarS = s(d1Var);
                ka.a.e(!a1VarS.f5800g);
                a1VarS.d = 1;
                ka.a.e(true ^ a1VarS.f5800g);
                a1VarS.f5798e = obj;
                a1VarS.c();
                arrayList.add(a1VarS);
            }
        }
        Object obj2 = this.M;
        if (obj2 != null && obj2 != obj) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((a1) it.next()).a(this.C);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z10 = true;
            }
            Object obj3 = this.M;
            Surface surface = this.N;
            if (obj3 == surface) {
                surface.release();
                this.N = null;
            }
        }
        this.M = obj;
        if (z10) {
            N(ExoPlaybackException.createForUnexpected(new ExoTimeoutException(3), PlaybackException.ERROR_CODE_TIMEOUT));
        }
    }

    public final void K(SurfaceView surfaceView) {
        R();
        if (surfaceView instanceof la.h) {
            E();
            J(surfaceView);
        } else {
            boolean z10 = surfaceView instanceof SphericalGLSurfaceView;
            b bVar = this.f5980v;
            if (!z10) {
                SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
                R();
                if (holder == null) {
                    R();
                    E();
                    J(null);
                    A(0, 0);
                    return;
                }
                E();
                this.Q = true;
                this.O = holder;
                holder.addCallback(bVar);
                Surface surface = holder.getSurface();
                if (surface == null || !surface.isValid()) {
                    J(null);
                    A(0, 0);
                    return;
                } else {
                    J(surface);
                    Rect surfaceFrame = holder.getSurfaceFrame();
                    A(surfaceFrame.width(), surfaceFrame.height());
                    return;
                }
            }
            E();
            this.P = (SphericalGLSurfaceView) surfaceView;
            a1 a1VarS = s(this.f5981w);
            ka.a.e(!a1VarS.f5800g);
            a1VarS.d = Constants.CP_MAC_ROMAN;
            SphericalGLSurfaceView sphericalGLSurfaceView = this.P;
            ka.a.e(true ^ a1VarS.f5800g);
            a1VarS.f5798e = sphericalGLSurfaceView;
            a1VarS.c();
            this.P.f6865a.add(bVar);
            J(this.P.getVideoSurface());
        }
        H(surfaceView.getHolder());
    }

    public final void L(TextureView textureView) {
        R();
        if (textureView == null) {
            R();
            E();
            J(null);
            A(0, 0);
            return;
        }
        E();
        this.R = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            Log.w("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f5980v);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            J(null);
            A(0, 0);
        } else {
            Surface surface = new Surface(surfaceTexture);
            J(surface);
            this.N = surface;
            A(textureView.getWidth(), textureView.getHeight());
        }
    }

    public final void M(float f10) {
        R();
        final float fG = ka.z.g(f10, 0.0f, 1.0f);
        if (this.W == fG) {
            return;
        }
        this.W = fG;
        F(1, 2, Float.valueOf(this.f5982y.f5952g * fG));
        this.f5971l.d(22, new ka.l.a() { // from class: com.google.android.exoplayer2.b0
            @Override // ka.l.a
            public final void invoke(Object obj) {
                ((z0.c) obj).onVolumeChanged(fG);
            }
        });
    }

    public final void N(ExoPlaybackException exoPlaybackException) {
        x0 x0Var = this.f5961d0;
        x0 x0VarA = x0Var.a(x0Var.f6904b);
        x0VarA.f6918q = x0VarA.f6920s;
        x0VarA.f6919r = 0L;
        x0 x0VarF = x0VarA.f(1);
        if (exoPlaybackException != null) {
            x0VarF = x0VarF.e(exoPlaybackException);
        }
        x0 x0Var2 = x0VarF;
        this.D++;
        this.f5970k.f6114h.e(6).a();
        P(x0Var2, 0, 1, false, x0Var2.f6903a.p() && !this.f5961d0.f6903a.p(), 4, t(x0Var2), -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void O(int i10, int i11, boolean z10) {
        int i12 = 0;
        ?? r3 = (!z10 || i10 == -1) ? 0 : 1;
        if (r3 != 0 && i10 != 1) {
            i12 = 1;
        }
        x0 x0Var = this.f5961d0;
        if (x0Var.f6913l == r3 && x0Var.f6914m == i12) {
            return;
        }
        this.D++;
        x0 x0VarD = x0Var.d(i12, r3);
        h0 h0Var = this.f5970k;
        h0Var.getClass();
        h0Var.f6114h.h(r3, i12).a();
        P(x0VarD, 0, i11, false, false, 5, -9223372036854775807L, -1);
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0219  */
    /* JADX WARN: Code duplicated, block: B:89:0x0247  */
    /* JADX WARN: Code duplicated, block: B:92:0x025f  */
    /* JADX WARN: Code duplicated, block: B:93:0x026c  */
    public final void P(final x0 x0Var, final int i10, int i11, boolean z10, boolean z11, final int i12, long j10, int i13) {
        Pair pair;
        int i14;
        n0 n0Var;
        final int i15;
        final int i16;
        int i17;
        boolean z12;
        int i18;
        Object obj;
        n0 n0Var2;
        Object obj2;
        int iB;
        long j11;
        long j12;
        long jW;
        long jW2;
        int iJ;
        Object obj3;
        n0 n0Var3;
        Object obj4;
        int i19;
        long jH;
        long jH2;
        x0 x0Var2 = this.f5961d0;
        this.f5961d0 = x0Var;
        boolean z13 = !x0Var2.f6903a.equals(x0Var.f6903a);
        l1 l1Var = x0Var2.f6903a;
        l1 l1Var2 = x0Var.f6903a;
        if (l1Var2.p() && l1Var.p()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else if (l1Var2.p() != l1Var.p()) {
            pair = new Pair(Boolean.TRUE, 3);
        } else {
            u9.n.b bVar = x0Var2.f6904b;
            Object obj5 = bVar.f16603a;
            l1.b bVar2 = this.f5973n;
            int i20 = l1Var.g(obj5, bVar2).f6248c;
            l1.c cVar = this.f6079a;
            Object obj6 = l1Var.m(i20, cVar).f6254a;
            u9.n.b bVar3 = x0Var.f6904b;
            if (obj6.equals(l1Var2.m(l1Var2.g(bVar3.f16603a, bVar2).f6248c, cVar).f6254a)) {
                pair = (z11 && i12 == 0 && bVar.d < bVar3.d) ? new Pair(Boolean.TRUE, 0) : new Pair(Boolean.FALSE, -1);
            } else {
                if (z11 && i12 == 0) {
                    i14 = 1;
                } else if (z11 && i12 == 1) {
                    i14 = 2;
                } else {
                    if (!z13) {
                        throw new IllegalStateException();
                    }
                    i14 = 3;
                }
                pair = new Pair(Boolean.TRUE, Integer.valueOf(i14));
            }
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        int iIntValue = ((Integer) pair.second).intValue();
        o0 o0VarQ = this.K;
        if (zBooleanValue) {
            n0Var = x0Var.f6903a.p() ? null : x0Var.f6903a.m(x0Var.f6903a.g(x0Var.f6904b.f16603a, this.f5973n).f6248c, this.f6079a).f6256c;
            this.c0 = o0.H;
        } else {
            n0Var = null;
        }
        if (zBooleanValue || !x0Var2.f6911j.equals(x0Var.f6911j)) {
            o0 o0Var = this.c0;
            o0Var.getClass();
            o0.a aVar = new o0.a(o0Var);
            List<k9.a> list = x0Var.f6911j;
            for (int i21 = 0; i21 < list.size(); i21++) {
                k9.a aVar2 = list.get(i21);
                int i22 = 0;
                while (true) {
                    k9.a.b[] bVarArr = aVar2.f13366a;
                    if (i22 < bVarArr.length) {
                        bVarArr[i22].a(aVar);
                        i22++;
                    }
                }
            }
            this.c0 = new o0(aVar);
            o0VarQ = q();
        }
        boolean z14 = !o0VarQ.equals(this.K);
        this.K = o0VarQ;
        boolean z15 = x0Var2.f6913l != x0Var.f6913l;
        boolean z16 = x0Var2.f6906e != x0Var.f6906e;
        if (z16 || z15) {
            Q();
        }
        boolean z17 = x0Var2.f6908g != x0Var.f6908g;
        if (!x0Var2.f6903a.equals(x0Var.f6903a)) {
            this.f5971l.b(0, new ka.l.a() { // from class: com.google.android.exoplayer2.v
                @Override // ka.l.a
                public final void invoke(Object obj7) {
                    ((z0.c) obj7).onTimelineChanged(x0Var.f6903a, i10);
                }
            });
        }
        if (z11) {
            l1.b bVar4 = new l1.b();
            if (x0Var2.f6903a.p()) {
                i18 = i13;
                obj = null;
                n0Var2 = null;
                obj2 = null;
                iB = -1;
            } else {
                Object obj7 = x0Var2.f6904b.f16603a;
                x0Var2.f6903a.g(obj7, bVar4);
                int i23 = bVar4.f6248c;
                iB = x0Var2.f6903a.b(obj7);
                obj = x0Var2.f6903a.m(i23, this.f6079a).f6254a;
                n0Var2 = this.f6079a.f6256c;
                i18 = i23;
                obj2 = obj7;
            }
            boolean zA = x0Var2.f6904b.a();
            if (i12 == 0) {
                if (zA) {
                    u9.n.b bVar5 = x0Var2.f6904b;
                    jW = bVar4.a(bVar5.f16604b, bVar5.f16605c);
                    jW2 = w(x0Var2);
                    long jH3 = ka.z.H(jW);
                    long jH4 = ka.z.H(jW2);
                    u9.n.b bVar6 = x0Var2.f6904b;
                    final z0.d dVar = new z0.d(obj, i18, n0Var2, obj2, iB, jH3, jH4, bVar6.f16604b, bVar6.f16605c);
                    iJ = j();
                    if (this.f5961d0.f6903a.p()) {
                        obj3 = null;
                        n0Var3 = null;
                        obj4 = null;
                        i19 = -1;
                    } else {
                        x0 x0Var3 = this.f5961d0;
                        Object obj8 = x0Var3.f6904b.f16603a;
                        x0Var3.f6903a.g(obj8, this.f5973n);
                        int iB2 = this.f5961d0.f6903a.b(obj8);
                        l1 l1Var3 = this.f5961d0.f6903a;
                        l1.c cVar2 = this.f6079a;
                        Object obj9 = l1Var3.m(iJ, cVar2).f6254a;
                        i19 = iB2;
                        n0Var3 = cVar2.f6256c;
                        obj4 = obj8;
                        obj3 = obj9;
                    }
                    jH = ka.z.H(j10);
                    if (this.f5961d0.f6904b.a()) {
                        jH2 = ka.z.H(w(this.f5961d0));
                    } else {
                        jH2 = jH;
                    }
                    u9.n.b bVar7 = this.f5961d0.f6904b;
                    final z0.d dVar2 = new z0.d(obj3, iJ, n0Var3, obj4, i19, jH, jH2, bVar7.f16604b, bVar7.f16605c);
                    this.f5971l.b(11, new ka.l.a() { // from class: com.google.android.exoplayer2.z
                        @Override // ka.l.a
                        public final void invoke(Object obj10) {
                            z0.c cVar3 = (z0.c) obj10;
                            int i24 = i12;
                            cVar3.onPositionDiscontinuity(i24);
                            cVar3.onPositionDiscontinuity(dVar, dVar2, i24);
                        }
                    });
                } else {
                    if (x0Var2.f6904b.f16606e != -1) {
                        jW = w(this.f5961d0);
                    } else {
                        j11 = bVar4.f6249e;
                        j12 = bVar4.d;
                        jW = j11 + j12;
                    }
                    jW2 = jW;
                    long jH5 = ka.z.H(jW);
                    long jH6 = ka.z.H(jW2);
                    u9.n.b bVar8 = x0Var2.f6904b;
                    final z0.d dVar3 = new z0.d(obj, i18, n0Var2, obj2, iB, jH5, jH6, bVar8.f16604b, bVar8.f16605c);
                    iJ = j();
                    if (this.f5961d0.f6903a.p()) {
                        x0 x0Var4 = this.f5961d0;
                        Object obj10 = x0Var4.f6904b.f16603a;
                        x0Var4.f6903a.g(obj10, this.f5973n);
                        int iB3 = this.f5961d0.f6903a.b(obj10);
                        l1 l1Var4 = this.f5961d0.f6903a;
                        l1.c cVar3 = this.f6079a;
                        Object obj11 = l1Var4.m(iJ, cVar3).f6254a;
                        i19 = iB3;
                        n0Var3 = cVar3.f6256c;
                        obj4 = obj10;
                        obj3 = obj11;
                    } else {
                        obj3 = null;
                        n0Var3 = null;
                        obj4 = null;
                        i19 = -1;
                    }
                    jH = ka.z.H(j10);
                    if (this.f5961d0.f6904b.a()) {
                        jH2 = ka.z.H(w(this.f5961d0));
                    } else {
                        jH2 = jH;
                    }
                    u9.n.b bVar9 = this.f5961d0.f6904b;
                    final z0.d dVar4 = new z0.d(obj3, iJ, n0Var3, obj4, i19, jH, jH2, bVar9.f16604b, bVar9.f16605c);
                    this.f5971l.b(11, new ka.l.a() { // from class: com.google.android.exoplayer2.z
                        @Override // ka.l.a
                        public final void invoke(Object obj12) {
                            z0.c cVar4 = (z0.c) obj12;
                            int i24 = i12;
                            cVar4.onPositionDiscontinuity(i24);
                            cVar4.onPositionDiscontinuity(dVar3, dVar4, i24);
                        }
                    });
                }
            } else if (zA) {
                jW = x0Var2.f6920s;
                jW2 = w(x0Var2);
                long jH7 = ka.z.H(jW);
                long jH8 = ka.z.H(jW2);
                u9.n.b bVar10 = x0Var2.f6904b;
                final z0.d dVar5 = new z0.d(obj, i18, n0Var2, obj2, iB, jH7, jH8, bVar10.f16604b, bVar10.f16605c);
                iJ = j();
                if (this.f5961d0.f6903a.p()) {
                    x0 x0Var5 = this.f5961d0;
                    Object obj12 = x0Var5.f6904b.f16603a;
                    x0Var5.f6903a.g(obj12, this.f5973n);
                    int iB4 = this.f5961d0.f6903a.b(obj12);
                    l1 l1Var5 = this.f5961d0.f6903a;
                    l1.c cVar4 = this.f6079a;
                    Object obj13 = l1Var5.m(iJ, cVar4).f6254a;
                    i19 = iB4;
                    n0Var3 = cVar4.f6256c;
                    obj4 = obj12;
                    obj3 = obj13;
                } else {
                    obj3 = null;
                    n0Var3 = null;
                    obj4 = null;
                    i19 = -1;
                }
                jH = ka.z.H(j10);
                if (this.f5961d0.f6904b.a()) {
                    jH2 = ka.z.H(w(this.f5961d0));
                } else {
                    jH2 = jH;
                }
                u9.n.b bVar11 = this.f5961d0.f6904b;
                final z0.d dVar6 = new z0.d(obj3, iJ, n0Var3, obj4, i19, jH, jH2, bVar11.f16604b, bVar11.f16605c);
                this.f5971l.b(11, new ka.l.a() { // from class: com.google.android.exoplayer2.z
                    @Override // ka.l.a
                    public final void invoke(Object obj14) {
                        z0.c cVar5 = (z0.c) obj14;
                        int i24 = i12;
                        cVar5.onPositionDiscontinuity(i24);
                        cVar5.onPositionDiscontinuity(dVar5, dVar6, i24);
                    }
                });
            } else {
                j11 = bVar4.f6249e;
                j12 = x0Var2.f6920s;
                jW = j11 + j12;
                jW2 = jW;
                long jH9 = ka.z.H(jW);
                long jH10 = ka.z.H(jW2);
                u9.n.b bVar12 = x0Var2.f6904b;
                final z0.d dVar7 = new z0.d(obj, i18, n0Var2, obj2, iB, jH9, jH10, bVar12.f16604b, bVar12.f16605c);
                iJ = j();
                if (this.f5961d0.f6903a.p()) {
                    x0 x0Var6 = this.f5961d0;
                    Object obj14 = x0Var6.f6904b.f16603a;
                    x0Var6.f6903a.g(obj14, this.f5973n);
                    int iB5 = this.f5961d0.f6903a.b(obj14);
                    l1 l1Var6 = this.f5961d0.f6903a;
                    l1.c cVar5 = this.f6079a;
                    Object obj15 = l1Var6.m(iJ, cVar5).f6254a;
                    i19 = iB5;
                    n0Var3 = cVar5.f6256c;
                    obj4 = obj14;
                    obj3 = obj15;
                } else {
                    obj3 = null;
                    n0Var3 = null;
                    obj4 = null;
                    i19 = -1;
                }
                jH = ka.z.H(j10);
                if (this.f5961d0.f6904b.a()) {
                    jH2 = ka.z.H(w(this.f5961d0));
                } else {
                    jH2 = jH;
                }
                u9.n.b bVar13 = this.f5961d0.f6904b;
                final z0.d dVar8 = new z0.d(obj3, iJ, n0Var3, obj4, i19, jH, jH2, bVar13.f16604b, bVar13.f16605c);
                this.f5971l.b(11, new ka.l.a() { // from class: com.google.android.exoplayer2.z
                    @Override // ka.l.a
                    public final void invoke(Object obj16) {
                        z0.c cVar6 = (z0.c) obj16;
                        int i24 = i12;
                        cVar6.onPositionDiscontinuity(i24);
                        cVar6.onPositionDiscontinuity(dVar7, dVar8, i24);
                    }
                });
            }
        }
        if (zBooleanValue) {
            i15 = 1;
            this.f5971l.b(1, new w(iIntValue, i15, n0Var));
        } else {
            i15 = 1;
        }
        if (x0Var2.f6907f != x0Var.f6907f) {
            this.f5971l.b(10, new ka.l.a() { // from class: com.google.android.exoplayer2.x
                @Override // ka.l.a
                public final void invoke(Object obj16) {
                    int i24 = i15;
                    x0 x0Var7 = x0Var;
                    switch (i24) {
                        case 0:
                            ((z0.c) obj16).onPlaybackSuppressionReasonChanged(x0Var7.f6914m);
                            break;
                        case 1:
                            ((z0.c) obj16).onPlayerErrorChanged(x0Var7.f6907f);
                            break;
                        default:
                            ((z0.c) obj16).onPlayerStateChanged(x0Var7.f6913l, x0Var7.f6906e);
                            break;
                    }
                }
            });
            if (x0Var.f6907f != null) {
                this.f5971l.b(10, new ka.l.a() { // from class: com.google.android.exoplayer2.y
                    @Override // ka.l.a
                    public final void invoke(Object obj16) {
                        int i24 = i15;
                        x0 x0Var7 = x0Var;
                        switch (i24) {
                            case 0:
                                ((z0.c) obj16).onIsPlayingChanged(d0.x(x0Var7));
                                break;
                            default:
                                ((z0.c) obj16).onPlayerError(x0Var7.f6907f);
                                break;
                        }
                    }
                });
            }
        }
        ia.o oVar = x0Var2.f6910i;
        ia.o oVar2 = x0Var.f6910i;
        if (oVar != oVar2) {
            this.f5967h.a(oVar2.f12603e);
            this.f5971l.b(2, new a5.g(0, x0Var, new ia.j(x0Var.f6910i.f12602c)));
            this.f5971l.b(2, new q8.m(x0Var, 1));
        }
        int i24 = 4;
        if (z14) {
            this.f5971l.b(14, new alldocumentreader.office.viewer.filereader.pages.d(this.K, i24));
        }
        int i25 = 5;
        if (z17) {
            this.f5971l.b(3, new alldocumentreader.office.viewer.filereader.viewer.pdf.g0(x0Var, i25));
        }
        if (z16 || z15) {
            final int i26 = 2;
            this.f5971l.b(-1, new ka.l.a() { // from class: com.google.android.exoplayer2.x
                @Override // ka.l.a
                public final void invoke(Object obj16) {
                    int i27 = i26;
                    x0 x0Var7 = x0Var;
                    switch (i27) {
                        case 0:
                            ((z0.c) obj16).onPlaybackSuppressionReasonChanged(x0Var7.f6914m);
                            break;
                        case 1:
                            ((z0.c) obj16).onPlayerErrorChanged(x0Var7.f6907f);
                            break;
                        default:
                            ((z0.c) obj16).onPlayerStateChanged(x0Var7.f6913l, x0Var7.f6906e);
                            break;
                    }
                }
            });
        }
        if (z16) {
            this.f5971l.b(4, new alldocumentreader.office.viewer.filereader.pages.d(x0Var, 3));
        }
        if (z15) {
            i16 = 0;
            this.f5971l.b(5, new w(i11, i16, x0Var));
        } else {
            i16 = 0;
        }
        int i27 = 6;
        if (x0Var2.f6914m != x0Var.f6914m) {
            this.f5971l.b(6, new ka.l.a() { // from class: com.google.android.exoplayer2.x
                @Override // ka.l.a
                public final void invoke(Object obj16) {
                    int i28 = i16;
                    x0 x0Var7 = x0Var;
                    switch (i28) {
                        case 0:
                            ((z0.c) obj16).onPlaybackSuppressionReasonChanged(x0Var7.f6914m);
                            break;
                        case 1:
                            ((z0.c) obj16).onPlayerErrorChanged(x0Var7.f6907f);
                            break;
                        default:
                            ((z0.c) obj16).onPlayerStateChanged(x0Var7.f6913l, x0Var7.f6906e);
                            break;
                    }
                }
            });
        }
        if (x(x0Var2) != x(x0Var)) {
            this.f5971l.b(7, new ka.l.a() { // from class: com.google.android.exoplayer2.y
                @Override // ka.l.a
                public final void invoke(Object obj16) {
                    int i28 = i16;
                    x0 x0Var7 = x0Var;
                    switch (i28) {
                        case 0:
                            ((z0.c) obj16).onIsPlayingChanged(d0.x(x0Var7));
                            break;
                        default:
                            ((z0.c) obj16).onPlayerError(x0Var7.f6907f);
                            break;
                    }
                }
            });
        }
        if (!x0Var2.f6915n.equals(x0Var.f6915n)) {
            this.f5971l.b(12, new s6.b(x0Var, i27));
        }
        if (z10) {
            this.f5971l.b(-1, new a5.b(i25));
        }
        z0.a aVar3 = this.J;
        int i28 = ka.z.f13456a;
        z0 z0Var = this.f5964f;
        boolean zA2 = z0Var.a();
        boolean zG = z0Var.g();
        boolean zD = z0Var.d();
        boolean zH = z0Var.h();
        boolean zN = z0Var.n();
        boolean zK = z0Var.k();
        boolean zP = z0Var.l().p();
        z0.a.C0066a c0066a = new z0.a.C0066a();
        ka.h hVar = this.f5960c.f6929a;
        ka.h.a aVar4 = c0066a.f6930a;
        aVar4.getClass();
        for (int i29 = 0; i29 < hVar.b(); i29++) {
            aVar4.a(hVar.a(i29));
        }
        boolean z18 = !zA2;
        c0066a.a(4, z18);
        c0066a.a(5, zG && !zA2);
        c0066a.a(6, zD && !zA2);
        c0066a.a(7, !zP && (zD || !zN || zG) && !zA2);
        c0066a.a(8, zH && !zA2);
        c0066a.a(9, !zP && (zH || (zN && zK)) && !zA2);
        c0066a.a(10, z18);
        c0066a.a(11, zG && !zA2);
        if (!zG || zA2) {
            i17 = 12;
            z12 = false;
        } else {
            i17 = 12;
            z12 = true;
        }
        c0066a.a(i17, z12);
        z0.a aVar5 = new z0.a(c0066a.f6930a.b());
        this.J = aVar5;
        if (!aVar5.equals(aVar3)) {
            this.f5971l.b(13, new alldocumentreader.office.viewer.filereader.pages.d(this, i25));
        }
        this.f5971l.a();
        if (x0Var2.f6916o != x0Var.f6916o) {
            Iterator<o.a> it = this.f5972m.iterator();
            while (it.hasNext()) {
                it.next().u();
            }
        }
        if (x0Var2.f6917p != x0Var.f6917p) {
            Iterator<o.a> it2 = this.f5972m.iterator();
            while (it2.hasNext()) {
                it2.next().x();
            }
        }
    }

    public final void Q() {
        R();
        int i10 = this.f5961d0.f6906e;
        o1 o1Var = this.B;
        n1 n1Var = this.A;
        if (i10 == 1) {
            n1Var.getClass();
        } else if (i10 == 2 || i10 == 3) {
            R();
            boolean z10 = this.f5961d0.f6917p;
            R();
            boolean z11 = this.f5961d0.f6913l;
            n1Var.getClass();
            R();
            boolean z12 = this.f5961d0.f6913l;
        } else {
            if (i10 != 4) {
                throw new IllegalStateException();
            }
            n1Var.getClass();
        }
        o1Var.getClass();
    }

    public final void R() {
        ka.e eVar = this.d;
        synchronized (eVar) {
            boolean z10 = false;
            while (!eVar.f13382a) {
                try {
                    eVar.wait();
                } catch (InterruptedException unused) {
                    z10 = true;
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
        }
        if (Thread.currentThread() != this.f5978s.getThread()) {
            String strL = ka.z.l("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), this.f5978s.getThread().getName());
            if (this.Z) {
                throw new IllegalStateException(strL);
            }
            ka.a.i("ExoPlayerImpl", strL, this.f5957a0 ? null : new IllegalStateException());
            this.f5957a0 = true;
        }
    }

    @Override // com.google.android.exoplayer2.z0
    public final boolean a() {
        R();
        return this.f5961d0.f6904b.a();
    }

    @Override // com.google.android.exoplayer2.z0
    public final long b() {
        R();
        return ka.z.H(this.f5961d0.f6919r);
    }

    @Override // com.google.android.exoplayer2.z0
    public final int c() {
        R();
        if (this.f5961d0.f6903a.p()) {
            return 0;
        }
        x0 x0Var = this.f5961d0;
        return x0Var.f6903a.b(x0Var.f6904b.f16603a);
    }

    @Override // com.google.android.exoplayer2.z0
    public final int e() {
        R();
        if (a()) {
            return this.f5961d0.f6904b.f16605c;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.z0
    public final long f() {
        R();
        if (!a()) {
            return m();
        }
        x0 x0Var = this.f5961d0;
        l1 l1Var = x0Var.f6903a;
        Object obj = x0Var.f6904b.f16603a;
        l1.b bVar = this.f5973n;
        l1Var.g(obj, bVar);
        x0 x0Var2 = this.f5961d0;
        if (x0Var2.f6905c != -9223372036854775807L) {
            return ka.z.H(bVar.f6249e) + ka.z.H(this.f5961d0.f6905c);
        }
        return ka.z.H(x0Var2.f6903a.m(j(), this.f6079a).f6265m);
    }

    @Override // com.google.android.exoplayer2.z0
    public final int i() {
        R();
        if (a()) {
            return this.f5961d0.f6904b.f16604b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.z0
    public final int j() {
        R();
        int iU = u();
        if (iU == -1) {
            return 0;
        }
        return iU;
    }

    @Override // com.google.android.exoplayer2.z0
    public final l1 l() {
        R();
        return this.f5961d0.f6903a;
    }

    @Override // com.google.android.exoplayer2.z0
    public final long m() {
        R();
        return ka.z.H(t(this.f5961d0));
    }

    public final o0 q() {
        l1 l1VarL = l();
        if (l1VarL.p()) {
            return this.c0;
        }
        n0 n0Var = l1VarL.m(j(), this.f6079a).f6256c;
        o0 o0Var = this.c0;
        o0Var.getClass();
        o0.a aVar = new o0.a(o0Var);
        o0 o0Var2 = n0Var.d;
        if (o0Var2 != null) {
            CharSequence charSequence = o0Var2.f6418a;
            if (charSequence != null) {
                aVar.f6441a = charSequence;
            }
            CharSequence charSequence2 = o0Var2.f6419b;
            if (charSequence2 != null) {
                aVar.f6442b = charSequence2;
            }
            CharSequence charSequence3 = o0Var2.f6420c;
            if (charSequence3 != null) {
                aVar.f6443c = charSequence3;
            }
            CharSequence charSequence4 = o0Var2.d;
            if (charSequence4 != null) {
                aVar.d = charSequence4;
            }
            CharSequence charSequence5 = o0Var2.f6421e;
            if (charSequence5 != null) {
                aVar.f6444e = charSequence5;
            }
            CharSequence charSequence6 = o0Var2.f6422f;
            if (charSequence6 != null) {
                aVar.f6445f = charSequence6;
            }
            CharSequence charSequence7 = o0Var2.f6423g;
            if (charSequence7 != null) {
                aVar.f6446g = charSequence7;
            }
            Uri uri = o0Var2.f6424h;
            if (uri != null) {
                aVar.f6447h = uri;
            }
            c1 c1Var = o0Var2.f6425i;
            if (c1Var != null) {
                aVar.f6448i = c1Var;
            }
            c1 c1Var2 = o0Var2.f6426j;
            if (c1Var2 != null) {
                aVar.f6449j = c1Var2;
            }
            byte[] bArr = o0Var2.f6427k;
            if (bArr != null) {
                aVar.f6450k = (byte[]) bArr.clone();
                aVar.f6451l = o0Var2.f6428l;
            }
            Uri uri2 = o0Var2.f6429m;
            if (uri2 != null) {
                aVar.f6452m = uri2;
            }
            Integer num = o0Var2.f6430n;
            if (num != null) {
                aVar.f6453n = num;
            }
            Integer num2 = o0Var2.f6431o;
            if (num2 != null) {
                aVar.f6454o = num2;
            }
            Integer num3 = o0Var2.f6432p;
            if (num3 != null) {
                aVar.f6455p = num3;
            }
            Boolean bool = o0Var2.f6433q;
            if (bool != null) {
                aVar.f6456q = bool;
            }
            Integer num4 = o0Var2.f6434r;
            if (num4 != null) {
                aVar.f6457r = num4;
            }
            Integer num5 = o0Var2.f6435s;
            if (num5 != null) {
                aVar.f6457r = num5;
            }
            Integer num6 = o0Var2.t;
            if (num6 != null) {
                aVar.f6458s = num6;
            }
            Integer num7 = o0Var2.f6436u;
            if (num7 != null) {
                aVar.t = num7;
            }
            Integer num8 = o0Var2.f6437v;
            if (num8 != null) {
                aVar.f6459u = num8;
            }
            Integer num9 = o0Var2.f6438w;
            if (num9 != null) {
                aVar.f6460v = num9;
            }
            Integer num10 = o0Var2.x;
            if (num10 != null) {
                aVar.f6461w = num10;
            }
            CharSequence charSequence8 = o0Var2.f6439y;
            if (charSequence8 != null) {
                aVar.x = charSequence8;
            }
            CharSequence charSequence9 = o0Var2.f6440z;
            if (charSequence9 != null) {
                aVar.f6462y = charSequence9;
            }
            CharSequence charSequence10 = o0Var2.A;
            if (charSequence10 != null) {
                aVar.f6463z = charSequence10;
            }
            Integer num11 = o0Var2.B;
            if (num11 != null) {
                aVar.A = num11;
            }
            Integer num12 = o0Var2.C;
            if (num12 != null) {
                aVar.B = num12;
            }
            CharSequence charSequence11 = o0Var2.D;
            if (charSequence11 != null) {
                aVar.C = charSequence11;
            }
            CharSequence charSequence12 = o0Var2.E;
            if (charSequence12 != null) {
                aVar.D = charSequence12;
            }
            CharSequence charSequence13 = o0Var2.F;
            if (charSequence13 != null) {
                aVar.E = charSequence13;
            }
            Bundle bundle = o0Var2.G;
            if (bundle != null) {
                aVar.F = bundle;
            }
        }
        return new o0(aVar);
    }

    public final a1 s(a1.b bVar) {
        int iU = u();
        l1 l1Var = this.f5961d0.f6903a;
        int i10 = iU == -1 ? 0 : iU;
        ka.t tVar = this.f5979u;
        h0 h0Var = this.f5970k;
        return new a1(h0Var, bVar, l1Var, i10, tVar, h0Var.f6116j);
    }

    public final long t(x0 x0Var) {
        if (x0Var.f6903a.p()) {
            return ka.z.A(this.f5965f0);
        }
        if (x0Var.f6904b.a()) {
            return x0Var.f6920s;
        }
        l1 l1Var = x0Var.f6903a;
        u9.n.b bVar = x0Var.f6904b;
        long j10 = x0Var.f6920s;
        Object obj = bVar.f16603a;
        l1.b bVar2 = this.f5973n;
        l1Var.g(obj, bVar2);
        return j10 + bVar2.f6249e;
    }

    public final int u() {
        if (this.f5961d0.f6903a.p()) {
            return this.f5963e0;
        }
        x0 x0Var = this.f5961d0;
        return x0Var.f6903a.g(x0Var.f6904b.f16603a, this.f5973n).f6248c;
    }

    public final long v() {
        R();
        if (!a()) {
            l1 l1VarL = l();
            if (l1VarL.p()) {
                return -9223372036854775807L;
            }
            return ka.z.H(l1VarL.m(j(), this.f6079a).f6266n);
        }
        x0 x0Var = this.f5961d0;
        u9.n.b bVar = x0Var.f6904b;
        Object obj = bVar.f16603a;
        l1 l1Var = x0Var.f6903a;
        l1.b bVar2 = this.f5973n;
        l1Var.g(obj, bVar2);
        return ka.z.H(bVar2.a(bVar.f16604b, bVar.f16605c));
    }

    public final x0 y(x0 x0Var, l1 l1Var, Pair<Object, Long> pair) {
        x0 x0VarB;
        long j10;
        ka.a.c(l1Var.p() || pair != null);
        l1 l1Var2 = x0Var.f6903a;
        x0 x0VarG = x0Var.g(l1Var);
        if (l1Var.p()) {
            u9.n.b bVar = x0.t;
            long jA = ka.z.A(this.f5965f0);
            x0 x0VarA = x0VarG.b(bVar, jA, jA, jA, 0L, u9.f0.d, this.f5958b, ImmutableList.of()).a(bVar);
            x0VarA.f6918q = x0VarA.f6920s;
            return x0VarA;
        }
        Object obj = x0VarG.f6904b.f16603a;
        int i10 = ka.z.f13456a;
        boolean z10 = !obj.equals(pair.first);
        u9.n.b bVar2 = z10 ? new u9.n.b(pair.first) : x0VarG.f6904b;
        long jLongValue = ((Long) pair.second).longValue();
        long jA2 = ka.z.A(f());
        if (!l1Var2.p()) {
            jA2 -= l1Var2.g(obj, this.f5973n).f6249e;
        }
        if (z10 || jLongValue < jA2) {
            ka.a.e(!bVar2.a());
            x0 x0VarA2 = x0VarG.b(bVar2, jLongValue, jLongValue, jLongValue, 0L, z10 ? u9.f0.d : x0VarG.f6909h, z10 ? this.f5958b : x0VarG.f6910i, z10 ? ImmutableList.of() : x0VarG.f6911j).a(bVar2);
            x0VarA2.f6918q = jLongValue;
            return x0VarA2;
        }
        if (jLongValue == jA2) {
            int iB = l1Var.b(x0VarG.f6912k.f16603a);
            if (iB != -1 && l1Var.f(iB, this.f5973n, false).f6248c == l1Var.g(bVar2.f16603a, this.f5973n).f6248c) {
                return x0VarG;
            }
            l1Var.g(bVar2.f16603a, this.f5973n);
            long jA3 = bVar2.a() ? this.f5973n.a(bVar2.f16604b, bVar2.f16605c) : this.f5973n.d;
            x0VarB = x0VarG.b(bVar2, x0VarG.f6920s, x0VarG.f6920s, x0VarG.d, jA3 - x0VarG.f6920s, x0VarG.f6909h, x0VarG.f6910i, x0VarG.f6911j).a(bVar2);
            j10 = jA3;
        } else {
            ka.a.e(!bVar2.a());
            long jMax = Math.max(0L, x0VarG.f6919r - (jLongValue - jA2));
            long j11 = x0VarG.f6918q;
            if (x0VarG.f6912k.equals(x0VarG.f6904b)) {
                j11 = jLongValue + jMax;
            }
            x0VarB = x0VarG.b(bVar2, jLongValue, jLongValue, jLongValue, jMax, x0VarG.f6909h, x0VarG.f6910i, x0VarG.f6911j);
            j10 = j11;
        }
        x0VarB.f6918q = j10;
        return x0VarB;
    }

    public final Pair<Object, Long> z(l1 l1Var, int i10, long j10) {
        if (l1Var.p()) {
            this.f5963e0 = i10;
            if (j10 == -9223372036854775807L) {
                j10 = 0;
            }
            this.f5965f0 = j10;
            return null;
        }
        if (i10 == -1 || i10 >= l1Var.o()) {
            i10 = l1Var.a(false);
            j10 = ka.z.H(l1Var.m(i10, this.f6079a).f6265m);
        }
        return l1Var.i(this.f6079a, this.f5973n, i10, ka.z.A(j10));
    }
}
