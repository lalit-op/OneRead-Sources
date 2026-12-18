package la;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.d0;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.video.MediaCodecVideoDecoderException;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class g extends MediaCodecRenderer {

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public static final int[] f13834v1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public static boolean f13835w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static boolean f13836x1;
    public final Context M0;
    public final j N0;
    public final o.a O0;
    public final long P0;
    public final int Q0;
    public final boolean R0;
    public a S0;
    public boolean T0;
    public boolean U0;
    public Surface V0;
    public d W0;
    public boolean X0;
    public int Y0;
    public boolean Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public boolean f13837a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public boolean f13838b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public long f13839c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public long f13840d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public long f13841e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public int f13842f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public int f13843g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public int f13844h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public long f13845i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public long f13846j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public long f13847k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public int f13848l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public int f13849m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public int f13850n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public int f13851o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public float f13852p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public p f13853q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public boolean f13854r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public int f13855s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public b f13856t1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public i f13857u1;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f13859b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f13860c;

        public a(int i10, int i11, int i12) {
            this.f13858a = i10;
            this.f13859b = i11;
            this.f13860c = i12;
        }
    }

    public final class b implements com.google.android.exoplayer2.mediacodec.c.InterfaceC0061c, Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f13861a;

        public b(com.google.android.exoplayer2.mediacodec.c cVar) {
            Handler handlerK = z.k(this);
            this.f13861a = handlerK;
            cVar.g(this, handlerK);
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            int i10 = message.arg1;
            int i11 = message.arg2;
            int i12 = z.f13456a;
            long j10 = ((((long) i10) & 4294967295L) << 32) | (4294967295L & ((long) i11));
            g gVar = g.this;
            if (this == gVar.f13856t1) {
                if (j10 == Long.MAX_VALUE) {
                    gVar.F0 = true;
                } else {
                    try {
                        gVar.w0(j10);
                        gVar.F0();
                        gVar.H0.f17595e++;
                        gVar.E0();
                        gVar.g0(j10);
                    } catch (ExoPlaybackException e4) {
                        gVar.G0 = e4;
                    }
                }
            }
            return true;
        }
    }

    public g(Context context, com.google.android.exoplayer2.mediacodec.b bVar, Handler handler, d0.b bVar2) {
        super(2, bVar, 30.0f);
        this.P0 = 5000L;
        this.Q0 = 50;
        Context applicationContext = context.getApplicationContext();
        this.M0 = applicationContext;
        this.N0 = new j(applicationContext);
        this.O0 = new o.a(handler, bVar2);
        this.R0 = "NVIDIA".equals(z.f13458c);
        this.f13840d1 = -9223372036854775807L;
        this.f13849m1 = -1;
        this.f13850n1 = -1;
        this.f13852p1 = -1.0f;
        this.Y0 = 1;
        this.f13855s1 = 0;
        this.f13853q1 = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    public static int A0(j0 j0Var, com.google.android.exoplayer2.mediacodec.d dVar) {
        int i10;
        int i11;
        int iIntValue;
        int i12 = j0Var.f6188q;
        if (i12 == -1 || (i10 = j0Var.f6189r) == -1) {
            return -1;
        }
        String str = j0Var.f6183l;
        if ("video/dolby-vision".equals(str)) {
            Pair<Integer, Integer> pairD = MediaCodecUtil.d(j0Var);
            str = (pairD == null || !((iIntValue = ((Integer) pairD.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
        }
        str.getClass();
        int i13 = 4;
        switch (str) {
            case "video/3gpp":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                i11 = i12 * i10;
                i13 = 2;
                return (i11 * 3) / (i13 * 2);
            case "video/hevc":
            case "video/x-vnd.on2.vp9":
                i11 = i12 * i10;
                return (i11 * 3) / (i13 * 2);
            case "video/avc":
                String str2 = z.d;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(z.f13458c) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && dVar.f6335f)))) {
                    return -1;
                }
                i11 = (((i10 + 16) - 1) / 16) * (((i12 + 16) - 1) / 16) * 16 * 16;
                i13 = 2;
                return (i11 * 3) / (i13 * 2);
            default:
                return -1;
        }
    }

    public static ImmutableList B0(com.google.android.exoplayer2.mediacodec.e eVar, j0 j0Var, boolean z10, boolean z11) {
        String str = j0Var.f6183l;
        if (str == null) {
            return ImmutableList.of();
        }
        List<com.google.android.exoplayer2.mediacodec.d> listA = eVar.a(str, z10, z11);
        String strB = MediaCodecUtil.b(j0Var);
        if (strB == null) {
            return ImmutableList.copyOf((Collection) listA);
        }
        List<com.google.android.exoplayer2.mediacodec.d> listA2 = eVar.a(strB, z10, z11);
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        aVarBuilder.d(listA);
        aVarBuilder.d(listA2);
        return aVarBuilder.f();
    }

    public static int C0(j0 j0Var, com.google.android.exoplayer2.mediacodec.d dVar) {
        if (j0Var.f6184m == -1) {
            return A0(j0Var, dVar);
        }
        List<byte[]> list = j0Var.f6185n;
        int size = list.size();
        int length = 0;
        for (int i10 = 0; i10 < size; i10++) {
            length += list.get(i10).length;
        }
        return j0Var.f6184m + length;
    }

    public static boolean y0(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (g.class) {
            if (!f13835w1) {
                f13836x1 = z0();
                f13835w1 = true;
            }
        }
        return f13836x1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:51:0x0099  */
    /* JADX WARN: Code duplicated, block: B:614:0x0836  */
    /* JADX WARN: Code duplicated, block: B:6:0x001b  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Unknown Source)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public static boolean z0() {
        /*
            Method dump skipped, instruction units count: 3064
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: la.g.z0():boolean");
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    public final void A() {
        o.a aVar = this.O0;
        this.f13853q1 = null;
        x0();
        this.X0 = false;
        this.f13856t1 = null;
        try {
            super.A();
            w8.e eVar = this.H0;
            aVar.getClass();
            synchronized (eVar) {
            }
            Handler handler = aVar.f13898a;
            if (handler != null) {
                handler.post(new a.b(6, aVar, eVar));
            }
        } catch (Throwable th2) {
            aVar.a(this.H0);
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.f
    public final void B(boolean z10, boolean z11) {
        this.H0 = new w8.e();
        f1 f1Var = this.f6093c;
        f1Var.getClass();
        boolean z12 = f1Var.f6104a;
        ka.a.e((z12 && this.f13855s1 == 0) ? false : true);
        if (this.f13854r1 != z12) {
            this.f13854r1 = z12;
            m0();
        }
        w8.e eVar = this.H0;
        o.a aVar = this.O0;
        Handler handler = aVar.f13898a;
        if (handler != null) {
            handler.post(new com.drojian.pdfedit.relation.ui.base.a(4, aVar, eVar));
        }
        this.f13837a1 = z11;
        this.f13838b1 = false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    public final void C(long j10, boolean z10) {
        super.C(j10, z10);
        x0();
        j jVar = this.N0;
        jVar.f13874m = 0L;
        jVar.f13877p = -1L;
        jVar.f13875n = -1L;
        this.f13845i1 = -9223372036854775807L;
        this.f13839c1 = -9223372036854775807L;
        this.f13843g1 = 0;
        if (!z10) {
            this.f13840d1 = -9223372036854775807L;
        } else {
            long j11 = this.P0;
            this.f13840d1 = j11 > 0 ? SystemClock.elapsedRealtime() + j11 : -9223372036854775807L;
        }
    }

    @Override // com.google.android.exoplayer2.f
    @TargetApi(17)
    public final void D() {
        try {
            try {
                L();
                m0();
                DrmSession drmSession = this.D;
                if (drmSession != null) {
                    drmSession.c(null);
                }
                this.D = null;
                d dVar = this.W0;
                if (dVar != null) {
                    if (this.V0 == dVar) {
                        this.V0 = null;
                    }
                    dVar.release();
                    this.W0 = null;
                }
            } catch (Throwable th2) {
                DrmSession drmSession2 = this.D;
                if (drmSession2 != null) {
                    drmSession2.c(null);
                }
                this.D = null;
                throw th2;
            }
        } catch (Throwable th3) {
            d dVar2 = this.W0;
            if (dVar2 != null) {
                if (this.V0 == dVar2) {
                    this.V0 = null;
                }
                dVar2.release();
                this.W0 = null;
            }
            throw th3;
        }
    }

    public final void D0() {
        if (this.f13842f1 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            final long j10 = jElapsedRealtime - this.f13841e1;
            final int i10 = this.f13842f1;
            final o.a aVar = this.O0;
            Handler handler = aVar.f13898a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: la.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.a aVar2 = aVar;
                        aVar2.getClass();
                        int i11 = z.f13456a;
                        aVar2.f13899b.g(i10, j10);
                    }
                });
            }
            this.f13842f1 = 0;
            this.f13841e1 = jElapsedRealtime;
        }
    }

    @Override // com.google.android.exoplayer2.f
    public final void E() {
        this.f13842f1 = 0;
        this.f13841e1 = SystemClock.elapsedRealtime();
        this.f13846j1 = SystemClock.elapsedRealtime() * 1000;
        this.f13847k1 = 0L;
        this.f13848l1 = 0;
        j jVar = this.N0;
        jVar.d = true;
        jVar.f13874m = 0L;
        jVar.f13877p = -1L;
        jVar.f13875n = -1L;
        j.b bVar = jVar.f13864b;
        if (bVar != null) {
            j.e eVar = jVar.f13865c;
            eVar.getClass();
            eVar.f13884b.sendEmptyMessage(1);
            bVar.a(new s6.b(jVar, 11));
        }
        jVar.c(false);
    }

    public final void E0() {
        this.f13838b1 = true;
        if (this.Z0) {
            return;
        }
        this.Z0 = true;
        Surface surface = this.V0;
        o.a aVar = this.O0;
        Handler handler = aVar.f13898a;
        if (handler != null) {
            handler.post(new l(aVar, surface, SystemClock.elapsedRealtime()));
        }
        this.X0 = true;
    }

    @Override // com.google.android.exoplayer2.f
    public final void F() {
        this.f13840d1 = -9223372036854775807L;
        D0();
        final int i10 = this.f13848l1;
        if (i10 != 0) {
            final long j10 = this.f13847k1;
            final o.a aVar = this.O0;
            Handler handler = aVar.f13898a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: la.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.a aVar2 = aVar;
                        aVar2.getClass();
                        int i11 = z.f13456a;
                        aVar2.f13899b.c(i10, j10);
                    }
                });
            }
            this.f13847k1 = 0L;
            this.f13848l1 = 0;
        }
        j jVar = this.N0;
        jVar.d = false;
        j.b bVar = jVar.f13864b;
        if (bVar != null) {
            bVar.b();
            j.e eVar = jVar.f13865c;
            eVar.getClass();
            eVar.f13884b.sendEmptyMessage(2);
        }
        jVar.a();
    }

    public final void F0() {
        int i10 = this.f13849m1;
        if (i10 == -1 && this.f13850n1 == -1) {
            return;
        }
        p pVar = this.f13853q1;
        if (pVar != null && pVar.f13900a == i10 && pVar.f13901b == this.f13850n1 && pVar.f13902c == this.f13851o1 && pVar.d == this.f13852p1) {
            return;
        }
        p pVar2 = new p(i10, this.f13850n1, this.f13851o1, this.f13852p1);
        this.f13853q1 = pVar2;
        o.a aVar = this.O0;
        Handler handler = aVar.f13898a;
        if (handler != null) {
            handler.post(new h.o(4, aVar, pVar2));
        }
    }

    public final void G0(com.google.android.exoplayer2.mediacodec.c cVar, int i10) {
        F0();
        a.m.l("releaseOutputBuffer");
        cVar.h(i10, true);
        a.m.B();
        this.f13846j1 = SystemClock.elapsedRealtime() * 1000;
        this.H0.f17595e++;
        this.f13843g1 = 0;
        E0();
    }

    public final void H0(com.google.android.exoplayer2.mediacodec.c cVar, int i10, long j10) {
        F0();
        a.m.l("releaseOutputBuffer");
        cVar.d(i10, j10);
        a.m.B();
        this.f13846j1 = SystemClock.elapsedRealtime() * 1000;
        this.H0.f17595e++;
        this.f13843g1 = 0;
        E0();
    }

    public final boolean I0(com.google.android.exoplayer2.mediacodec.d dVar) {
        return z.f13456a >= 23 && !this.f13854r1 && !y0(dVar.f6331a) && (!dVar.f6335f || d.s(this.M0));
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final w8.g J(com.google.android.exoplayer2.mediacodec.d dVar, j0 j0Var, j0 j0Var2) {
        w8.g gVarB = dVar.b(j0Var, j0Var2);
        a aVar = this.S0;
        int i10 = aVar.f13858a;
        int i11 = j0Var2.f6188q;
        int i12 = gVarB.f17607e;
        if (i11 > i10 || j0Var2.f6189r > aVar.f13859b) {
            i12 |= 256;
        }
        if (C0(j0Var2, dVar) > this.S0.f13860c) {
            i12 |= 64;
        }
        int i13 = i12;
        return new w8.g(dVar.f6331a, j0Var, j0Var2, i13 != 0 ? 0 : gVarB.d, i13);
    }

    public final void J0(com.google.android.exoplayer2.mediacodec.c cVar, int i10) {
        a.m.l("skipVideoBuffer");
        cVar.h(i10, false);
        a.m.B();
        this.H0.f17596f++;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final MediaCodecDecoderException K(IllegalStateException illegalStateException, com.google.android.exoplayer2.mediacodec.d dVar) {
        return new MediaCodecVideoDecoderException(illegalStateException, dVar, this.V0);
    }

    public final void K0(int i10, int i11) {
        w8.e eVar = this.H0;
        eVar.f17598h += i10;
        int i12 = i10 + i11;
        eVar.f17597g += i12;
        this.f13842f1 += i12;
        int i13 = this.f13843g1 + i12;
        this.f13843g1 = i13;
        eVar.f17599i = Math.max(i13, eVar.f17599i);
        int i14 = this.Q0;
        if (i14 <= 0 || this.f13842f1 < i14) {
            return;
        }
        D0();
    }

    public final void L0(long j10) {
        w8.e eVar = this.H0;
        eVar.f17601k += j10;
        eVar.f17602l++;
        this.f13847k1 += j10;
        this.f13848l1++;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final boolean S() {
        return this.f13854r1 && z.f13456a < 23;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final float T(float f10, j0[] j0VarArr) {
        float fMax = -1.0f;
        for (j0 j0Var : j0VarArr) {
            float f11 = j0Var.f6190s;
            if (f11 != -1.0f) {
                fMax = Math.max(fMax, f11);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f10;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final ArrayList U(com.google.android.exoplayer2.mediacodec.e eVar, j0 j0Var, boolean z10) {
        ImmutableList immutableListB0 = B0(eVar, j0Var, z10, this.f13854r1);
        Pattern pattern = MediaCodecUtil.f6311a;
        ArrayList arrayList = new ArrayList(immutableListB0);
        Collections.sort(arrayList, new j9.j(new alldocumentreader.office.viewer.filereader.viewer.pdf.h(j0Var, 4)));
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @TargetApi(17)
    public final com.google.android.exoplayer2.mediacodec.c.a W(com.google.android.exoplayer2.mediacodec.d dVar, j0 j0Var, MediaCrypto mediaCrypto, float f10) {
        String str;
        int i10;
        int i11;
        la.b bVar;
        a aVar;
        Point point;
        Point point2;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        boolean z10;
        Pair<Integer, Integer> pairD;
        int iA0;
        d dVar2 = this.W0;
        if (dVar2 != null && dVar2.f13813a != dVar.f6335f) {
            if (this.V0 == dVar2) {
                this.V0 = null;
            }
            dVar2.release();
            this.W0 = null;
        }
        String str2 = dVar.f6333c;
        j0[] j0VarArr = this.f6097h;
        j0VarArr.getClass();
        int iMax = j0Var.f6188q;
        int iC0 = C0(j0Var, dVar);
        int length = j0VarArr.length;
        float f11 = j0Var.f6190s;
        int i12 = j0Var.f6188q;
        la.b bVar2 = j0Var.x;
        int i13 = j0Var.f6189r;
        if (length == 1) {
            if (iC0 != -1 && (iA0 = A0(j0Var, dVar)) != -1) {
                iC0 = Math.min((int) (iC0 * 1.5f), iA0);
            }
            aVar = new a(iMax, i13, iC0);
            str = str2;
            i10 = i13;
            i11 = i12;
            bVar = bVar2;
        } else {
            int iMax2 = i13;
            int i14 = 0;
            boolean z11 = false;
            for (int length2 = j0VarArr.length; i14 < length2; length2 = length2) {
                j0 j0Var2 = j0VarArr[i14];
                j0[] j0VarArr2 = j0VarArr;
                if (bVar2 != null && j0Var2.x == null) {
                    j0.a aVar2 = new j0.a(j0Var2);
                    aVar2.f6216w = bVar2;
                    j0Var2 = new j0(aVar2);
                }
                if (dVar.b(j0Var, j0Var2).d != 0) {
                    int i15 = j0Var2.f6189r;
                    int i16 = j0Var2.f6188q;
                    z11 |= i16 == -1 || i15 == -1;
                    int iMax3 = Math.max(iMax, i16);
                    iMax2 = Math.max(iMax2, i15);
                    iMax = iMax3;
                    iC0 = Math.max(iC0, C0(j0Var2, dVar));
                }
                i14++;
                j0VarArr = j0VarArr2;
            }
            if (z11) {
                StringBuilder sb2 = new StringBuilder(66);
                sb2.append("Resolutions unknown. Codec max resolution: ");
                sb2.append(iMax);
                sb2.append("x");
                sb2.append(iMax2);
                Log.w("MediaCodecVideoRenderer", sb2.toString());
                boolean z12 = i13 > i12;
                int i17 = z12 ? i13 : i12;
                int i18 = z12 ? i12 : i13;
                bVar = bVar2;
                i10 = i13;
                float f12 = i18 / i17;
                int[] iArr = f13834v1;
                str = str2;
                i11 = i12;
                int i19 = 0;
                while (true) {
                    if (i19 < 9) {
                        int i20 = iArr[i19];
                        int[] iArr2 = iArr;
                        int i21 = (int) (i20 * f12);
                        if (i20 > i17 && i21 > i18) {
                            int i22 = i17;
                            int i23 = i18;
                            if (z.f13456a < 21) {
                                f12 = f12;
                                try {
                                    int i24 = (((i20 + 16) - 1) / 16) * 16;
                                    int i25 = (((i21 + 16) - 1) / 16) * 16;
                                    if (i24 * i25 <= MediaCodecUtil.i()) {
                                        int i26 = z12 ? i25 : i24;
                                        if (!z12) {
                                            i24 = i25;
                                        }
                                        point = new Point(i26, i24);
                                        break;
                                    }
                                    i19++;
                                    iArr = iArr2;
                                    i17 = i22;
                                    i18 = i23;
                                    f12 = f12;
                                } catch (MediaCodecUtil.DecoderQueryException unused) {
                                    point = null;
                                    break;
                                }
                            } else {
                                int i27 = z12 ? i21 : i20;
                                if (!z12) {
                                    i20 = i21;
                                }
                                MediaCodecInfo.CodecCapabilities codecCapabilities = dVar.d;
                                if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                                    point2 = null;
                                } else {
                                    int widthAlignment = videoCapabilities.getWidthAlignment();
                                    int heightAlignment = videoCapabilities.getHeightAlignment();
                                    point2 = new Point((((i27 + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i20 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
                                }
                                if (dVar.e(point2.x, point2.y, f11)) {
                                    point = point2;
                                    break;
                                }
                                i19++;
                                iArr = iArr2;
                                i17 = i22;
                                i18 = i23;
                                f12 = f12;
                            }
                        }
                    }
                    point = null;
                    break;
                }
                if (point != null) {
                    iMax = Math.max(iMax, point.x);
                    iMax2 = Math.max(iMax2, point.y);
                    j0.a aVar3 = new j0.a(j0Var);
                    aVar3.f6210p = iMax;
                    aVar3.f6211q = iMax2;
                    iC0 = Math.max(iC0, A0(new j0(aVar3), dVar));
                    StringBuilder sb3 = new StringBuilder(57);
                    sb3.append("Codec max resolution adjusted to: ");
                    sb3.append(iMax);
                    sb3.append("x");
                    sb3.append(iMax2);
                    Log.w("MediaCodecVideoRenderer", sb3.toString());
                }
            } else {
                str = str2;
                i10 = i13;
                i11 = i12;
                bVar = bVar2;
            }
            aVar = new a(iMax, iMax2, iC0);
        }
        this.S0 = aVar;
        int i28 = this.f13854r1 ? this.f13855s1 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i11);
        mediaFormat.setInteger("height", i10);
        alldocumentreader.office.viewer.filereader.utils.o.o(mediaFormat, j0Var.f6185n);
        if (f11 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f11);
        }
        alldocumentreader.office.viewer.filereader.utils.o.j(mediaFormat, "rotation-degrees", j0Var.t);
        if (bVar != null) {
            la.b bVar3 = bVar;
            alldocumentreader.office.viewer.filereader.utils.o.j(mediaFormat, "color-transfer", bVar3.f13809c);
            alldocumentreader.office.viewer.filereader.utils.o.j(mediaFormat, "color-standard", bVar3.f13807a);
            alldocumentreader.office.viewer.filereader.utils.o.j(mediaFormat, "color-range", bVar3.f13808b);
            byte[] bArr = bVar3.d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(j0Var.f6183l) && (pairD = MediaCodecUtil.d(j0Var)) != null) {
            alldocumentreader.office.viewer.filereader.utils.o.j(mediaFormat, "profile", ((Integer) pairD.first).intValue());
        }
        mediaFormat.setInteger("max-width", aVar.f13858a);
        mediaFormat.setInteger("max-height", aVar.f13859b);
        alldocumentreader.office.viewer.filereader.utils.o.j(mediaFormat, "max-input-size", aVar.f13860c);
        if (z.f13456a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f10 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (this.R0) {
            z10 = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z10 = true;
        }
        if (i28 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z10);
            mediaFormat.setInteger("audio-session-id", i28);
        }
        if (this.V0 == null) {
            if (!I0(dVar)) {
                throw new IllegalStateException();
            }
            if (this.W0 == null) {
                this.W0 = d.t(this.M0, dVar.f6335f);
            }
            this.V0 = this.W0;
        }
        return new com.google.android.exoplayer2.mediacodec.c.a(dVar, mediaFormat, j0Var, this.V0, mediaCrypto);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @TargetApi(29)
    public final void X(DecoderInputBuffer decoderInputBuffer) {
        if (this.U0) {
            ByteBuffer byteBuffer = decoderInputBuffer.f5993f;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b10 = byteBuffer.get();
                short s10 = byteBuffer.getShort();
                short s11 = byteBuffer.getShort();
                byte b11 = byteBuffer.get();
                byte b12 = byteBuffer.get();
                byteBuffer.position(0);
                if (b10 == -75 && s10 == 60 && s11 == 1 && b11 == 4 && b12 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    com.google.android.exoplayer2.mediacodec.c cVar = this.J;
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    cVar.c(bundle);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.d1
    public final boolean a() {
        d dVar;
        if (super.a() && (this.Z0 || (((dVar = this.W0) != null && this.V0 == dVar) || this.J == null || this.f13854r1))) {
            this.f13840d1 = -9223372036854775807L;
            return true;
        }
        if (this.f13840d1 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.f13840d1) {
            return true;
        }
        this.f13840d1 = -9223372036854775807L;
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final void b0(Exception exc) {
        ka.a.g("MediaCodecVideoRenderer", "Video codec error", exc);
        o.a aVar = this.O0;
        Handler handler = aVar.f13898a;
        if (handler != null) {
            handler.post(new a.b(7, aVar, exc));
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final void c0(final String str, final long j10, final long j11) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        final o.a aVar = this.O0;
        Handler handler = aVar.f13898a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: la.n
                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = str;
                    long j12 = j10;
                    long j13 = j11;
                    o oVar = aVar.f13899b;
                    int i10 = z.f13456a;
                    oVar.h(j12, str2, j13);
                }
            });
        }
        this.T0 = y0(str);
        com.google.android.exoplayer2.mediacodec.d dVar = this.X;
        dVar.getClass();
        boolean z10 = false;
        if (z.f13456a >= 29 && "video/x-vnd.on2.vp9".equals(dVar.f6332b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = dVar.d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                if (codecProfileLevel.profile == 16384) {
                    z10 = true;
                    break;
                }
            }
        }
        this.U0 = z10;
        if (z.f13456a < 23 || !this.f13854r1) {
            return;
        }
        com.google.android.exoplayer2.mediacodec.c cVar = this.J;
        cVar.getClass();
        this.f13856t1 = new b(cVar);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final void d0(String str) {
        o.a aVar = this.O0;
        Handler handler = aVar.f13898a;
        if (handler != null) {
            handler.post(new alldocumentreader.office.viewer.filereader.main.a(7, aVar, str));
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final w8.g e0(t1.b bVar) {
        w8.g gVarE0 = super.e0(bVar);
        j0 j0Var = (j0) bVar.f16149c;
        o.a aVar = this.O0;
        Handler handler = aVar.f13898a;
        if (handler != null) {
            handler.post(new r.a(2, aVar, j0Var, gVarE0));
        }
        return gVarE0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final void f0(j0 j0Var, MediaFormat mediaFormat) {
        com.google.android.exoplayer2.mediacodec.c cVar = this.J;
        if (cVar != null) {
            cVar.i(this.Y0);
        }
        if (this.f13854r1) {
            this.f13849m1 = j0Var.f6188q;
            this.f13850n1 = j0Var.f6189r;
        } else {
            mediaFormat.getClass();
            boolean z10 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.f13849m1 = z10 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            this.f13850n1 = z10 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        float f10 = j0Var.f6191u;
        this.f13852p1 = f10;
        int i10 = z.f13456a;
        int i11 = j0Var.t;
        if (i10 < 21) {
            this.f13851o1 = i11;
        } else if (i11 == 90 || i11 == 270) {
            int i12 = this.f13849m1;
            this.f13849m1 = this.f13850n1;
            this.f13850n1 = i12;
            this.f13852p1 = 1.0f / f10;
        }
        j jVar = this.N0;
        jVar.f13867f = j0Var.f6190s;
        e eVar = jVar.f13863a;
        eVar.f13820a.c();
        eVar.f13821b.c();
        eVar.f13822c = false;
        eVar.d = -9223372036854775807L;
        eVar.f13823e = 0;
        jVar.b();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final void g0(long j10) {
        super.g0(j10);
        if (this.f13854r1) {
            return;
        }
        this.f13844h1--;
    }

    @Override // com.google.android.exoplayer2.d1, com.google.android.exoplayer2.e1
    public final String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final void h0() {
        x0();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final void i0(DecoderInputBuffer decoderInputBuffer) {
        boolean z10 = this.f13854r1;
        if (!z10) {
            this.f13844h1++;
        }
        if (z.f13456a >= 23 || !z10) {
            return;
        }
        long j10 = decoderInputBuffer.f5992e;
        w0(j10);
        F0();
        this.H0.f17595e++;
        E0();
        g0(j10);
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0218  */
    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final boolean k0(long j10, long j11, com.google.android.exoplayer2.mediacodec.c cVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, j0 j0Var) throws ExoPlaybackException {
        boolean z12;
        long j13;
        boolean z13;
        boolean z14;
        long j14;
        long j15;
        boolean z15;
        cVar.getClass();
        if (this.f13839c1 == -9223372036854775807L) {
            this.f13839c1 = j10;
        }
        if (j12 != this.f13845i1) {
            j jVar = this.N0;
            long j16 = jVar.f13875n;
            if (j16 != -1) {
                jVar.f13877p = j16;
                jVar.f13878q = jVar.f13876o;
            }
            jVar.f13874m++;
            long j17 = j12 * 1000;
            e eVar = jVar.f13863a;
            eVar.f13820a.b(j17);
            if (eVar.f13820a.a()) {
                eVar.f13822c = false;
            } else if (eVar.d != -9223372036854775807L) {
                if (eVar.f13822c) {
                    e.a aVar = eVar.f13821b;
                    long j18 = aVar.d;
                    if (j18 == 0) {
                        z15 = false;
                    } else {
                        z15 = aVar.f13829g[(int) ((j18 - 1) % 15)];
                    }
                    if (z15) {
                        eVar.f13821b.c();
                        eVar.f13821b.b(eVar.d);
                    }
                } else {
                    eVar.f13821b.c();
                    eVar.f13821b.b(eVar.d);
                }
                eVar.f13822c = true;
                eVar.f13821b.b(j17);
            }
            if (eVar.f13822c && eVar.f13821b.a()) {
                e.a aVar2 = eVar.f13820a;
                eVar.f13820a = eVar.f13821b;
                eVar.f13821b = aVar2;
                eVar.f13822c = false;
            }
            eVar.d = j17;
            eVar.f13823e = eVar.f13820a.a() ? 0 : eVar.f13823e + 1;
            jVar.b();
            this.f13845i1 = j12;
        }
        long j19 = this.J0;
        long j20 = j12 - j19;
        if (z10 && !z11) {
            J0(cVar, i10);
            return true;
        }
        double d = this.H;
        boolean z16 = this.f6095f == 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j21 = (long) ((j12 - j10) / d);
        if (z16) {
            j21 -= jElapsedRealtime - j11;
        }
        if (this.V0 == this.W0) {
            if (!(j21 < -30000)) {
                return false;
            }
            J0(cVar, i10);
            L0(j21);
            return true;
        }
        long j22 = jElapsedRealtime - this.f13846j1;
        boolean z17 = this.f13838b1 ? !this.Z0 : z16 || this.f13837a1;
        if (this.f13840d1 != -9223372036854775807L || j10 < j19) {
            z12 = false;
        } else {
            if (!z17) {
                if (z16) {
                    if (((j21 > (-30000L) ? 1 : (j21 == (-30000L) ? 0 : -1)) < 0) && j22 > 100000) {
                    }
                }
                z12 = false;
            }
            z12 = true;
        }
        if (z12) {
            long jNanoTime = System.nanoTime();
            i iVar = this.f13857u1;
            if (iVar != null) {
                iVar.g(j20, jNanoTime, j0Var, this.L);
            }
            if (z.f13456a >= 21) {
                H0(cVar, i10, jNanoTime);
            } else {
                G0(cVar, i10);
            }
            L0(j21);
            return true;
        }
        if (!z16 || j10 == this.f13839c1) {
            return false;
        }
        long jNanoTime2 = System.nanoTime();
        long j23 = (j21 * 1000) + jNanoTime2;
        j jVar2 = this.N0;
        if (jVar2.f13877p == -1 || !jVar2.f13863a.a()) {
            j13 = jNanoTime2;
        } else {
            e eVar2 = jVar2.f13863a;
            if (eVar2.a()) {
                e.a aVar3 = eVar2.f13820a;
                long j24 = aVar3.f13827e;
                j15 = j24 == 0 ? 0L : aVar3.f13828f / j24;
            } else {
                j15 = -9223372036854775807L;
            }
            j13 = jNanoTime2;
            long j25 = jVar2.f13878q + ((long) (((jVar2.f13874m - jVar2.f13877p) * j15) / jVar2.f13870i));
            if (Math.abs(j23 - j25) <= 20000000) {
                j23 = j25;
            } else {
                jVar2.f13874m = 0L;
                jVar2.f13877p = -1L;
                jVar2.f13875n = -1L;
            }
        }
        jVar2.f13875n = jVar2.f13874m;
        jVar2.f13876o = j23;
        j.e eVar3 = jVar2.f13865c;
        if (eVar3 != null && jVar2.f13872k != -9223372036854775807L) {
            long j26 = eVar3.f13883a;
            if (j26 != -9223372036854775807L) {
                long j27 = jVar2.f13872k;
                long j28 = (((j23 - j26) / j27) * j27) + j26;
                if (j23 <= j28) {
                    j14 = j28 - j27;
                } else {
                    j14 = j28;
                    j28 = j27 + j28;
                }
                if (j28 - j23 >= j23 - j14) {
                    j28 = j14;
                }
                j23 = j28 - jVar2.f13873l;
            }
        }
        long j29 = (j23 - j13) / 1000;
        boolean z18 = this.f13840d1 != -9223372036854775807L;
        if (((j29 > (-500000L) ? 1 : (j29 == (-500000L) ? 0 : -1)) < 0) && !z11) {
            u9.z zVar = this.f6096g;
            zVar.getClass();
            int iE = zVar.e(j10 - this.f6098i);
            if (iE == 0) {
                z14 = false;
            } else {
                w8.e eVar4 = this.H0;
                if (z18) {
                    eVar4.d += iE;
                    eVar4.f17596f += this.f13844h1;
                } else {
                    eVar4.f17600j++;
                    K0(iE, this.f13844h1);
                }
                if (Q()) {
                    Z();
                }
                z14 = true;
            }
            if (z14) {
                return false;
            }
        }
        if (((j29 > (-30000L) ? 1 : (j29 == (-30000L) ? 0 : -1)) < 0) && !z11) {
            if (z18) {
                J0(cVar, i10);
                z13 = true;
            } else {
                a.m.l("dropVideoBuffer");
                cVar.h(i10, false);
                a.m.B();
                z13 = true;
                K0(0, 1);
            }
            L0(j29);
            return z13;
        }
        if (z.f13456a >= 21) {
            if (j29 >= 50000) {
                return false;
            }
            i iVar2 = this.f13857u1;
            if (iVar2 != null) {
                iVar2.g(j20, j23, j0Var, this.L);
            }
            H0(cVar, i10, j23);
            L0(j29);
            return true;
        }
        if (j29 >= 30000) {
            return false;
        }
        if (j29 > 11000) {
            try {
                Thread.sleep((j29 - 10000) / 1000);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        i iVar3 = this.f13857u1;
        if (iVar3 != null) {
            iVar3.g(j20, j23, j0Var, this.L);
        }
        G0(cVar, i10);
        L0(j29);
        return true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f, com.google.android.exoplayer2.d1
    public final void o(float f10, float f11) throws ExoPlaybackException {
        super.o(f10, f11);
        j jVar = this.N0;
        jVar.f13870i = f10;
        jVar.f13874m = 0L;
        jVar.f13877p = -1L;
        jVar.f13875n = -1L;
        jVar.c(false);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final void o0() {
        super.o0();
        this.f13844h1 = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.exoplayer2.mediacodec.c] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r8v9, types: [la.d] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.a1.b
    public final void r(int i10, Object obj) throws ExoPlaybackException {
        Handler handler;
        Handler handler2;
        int iIntValue;
        j jVar = this.N0;
        if (i10 != 1) {
            if (i10 == 7) {
                this.f13857u1 = (i) obj;
                return;
            }
            if (i10 == 10) {
                int iIntValue2 = ((Integer) obj).intValue();
                if (this.f13855s1 != iIntValue2) {
                    this.f13855s1 = iIntValue2;
                    if (this.f13854r1) {
                        m0();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i10 != 4) {
                if (i10 == 5 && jVar.f13871j != (iIntValue = ((Integer) obj).intValue())) {
                    jVar.f13871j = iIntValue;
                    jVar.c(true);
                    return;
                }
                return;
            }
            int iIntValue3 = ((Integer) obj).intValue();
            this.Y0 = iIntValue3;
            com.google.android.exoplayer2.mediacodec.c cVar = this.J;
            if (cVar != null) {
                cVar.i(iIntValue3);
                return;
            }
            return;
        }
        ?? T = obj instanceof Surface ? (Surface) obj : 0;
        if (T == 0) {
            d dVar = this.W0;
            if (dVar != null) {
                T = dVar;
            } else {
                com.google.android.exoplayer2.mediacodec.d dVar2 = this.X;
                if (dVar2 != null && I0(dVar2)) {
                    T = d.t(this.M0, dVar2.f6335f);
                    this.W0 = T;
                }
            }
        }
        Surface surface = this.V0;
        o.a aVar = this.O0;
        if (surface == T) {
            if (T == 0 || T == this.W0) {
                return;
            }
            p pVar = this.f13853q1;
            if (pVar != null && (handler = aVar.f13898a) != null) {
                handler.post(new h.o(4, aVar, pVar));
            }
            if (this.X0) {
                Surface surface2 = this.V0;
                Handler handler3 = aVar.f13898a;
                if (handler3 != null) {
                    handler3.post(new l(aVar, surface2, SystemClock.elapsedRealtime()));
                    return;
                }
                return;
            }
            return;
        }
        this.V0 = T;
        jVar.getClass();
        ?? r10 = T instanceof d ? 0 : T;
        if (jVar.f13866e != r10) {
            jVar.a();
            jVar.f13866e = r10;
            jVar.c(true);
        }
        this.X0 = false;
        int i11 = this.f6095f;
        ?? r3 = this.J;
        if (r3 != 0) {
            if (z.f13456a < 23 || T == 0 || this.T0) {
                m0();
                Z();
            } else {
                r3.k(T);
            }
        }
        if (T == 0 || T == this.W0) {
            this.f13853q1 = null;
            x0();
            return;
        }
        p pVar2 = this.f13853q1;
        if (pVar2 != null && (handler2 = aVar.f13898a) != null) {
            handler2.post(new h.o(4, aVar, pVar2));
        }
        x0();
        if (i11 == 2) {
            long j10 = this.P0;
            this.f13840d1 = j10 > 0 ? SystemClock.elapsedRealtime() + j10 : -9223372036854775807L;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final boolean r0(com.google.android.exoplayer2.mediacodec.d dVar) {
        return this.V0 != null || I0(dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final int t0(com.google.android.exoplayer2.mediacodec.e eVar, j0 j0Var) {
        boolean z10;
        int i10 = 0;
        if (!ka.n.k(j0Var.f6183l)) {
            return a.j.a(0, 0, 0);
        }
        boolean z11 = j0Var.f6186o != null;
        ImmutableList immutableListB0 = B0(eVar, j0Var, z11, false);
        if (z11 && immutableListB0.isEmpty()) {
            immutableListB0 = B0(eVar, j0Var, false, false);
        }
        if (immutableListB0.isEmpty()) {
            return a.j.a(1, 0, 0);
        }
        int i11 = j0Var.E;
        if (!(i11 == 0 || i11 == 2)) {
            return a.j.a(2, 0, 0);
        }
        com.google.android.exoplayer2.mediacodec.d dVar = (com.google.android.exoplayer2.mediacodec.d) immutableListB0.get(0);
        boolean zC = dVar.c(j0Var);
        if (!zC) {
            int i12 = 1;
            while (true) {
                if (i12 >= immutableListB0.size()) {
                    z10 = true;
                    break;
                }
                com.google.android.exoplayer2.mediacodec.d dVar2 = (com.google.android.exoplayer2.mediacodec.d) immutableListB0.get(i12);
                if (dVar2.c(j0Var)) {
                    dVar = dVar2;
                    z10 = false;
                    zC = true;
                    break;
                }
                i12++;
            }
        } else {
            z10 = true;
            break;
        }
        int i13 = 4;
        int i14 = zC ? 4 : 3;
        int i15 = dVar.d(j0Var) ? 16 : 8;
        int i16 = dVar.f6336g ? 64 : 0;
        int i17 = z10 ? 128 : 0;
        if (zC) {
            ImmutableList immutableListB1 = B0(eVar, j0Var, z11, true);
            if (!immutableListB1.isEmpty()) {
                Pattern pattern = MediaCodecUtil.f6311a;
                ArrayList arrayList = new ArrayList(immutableListB1);
                Collections.sort(arrayList, new j9.j(new alldocumentreader.office.viewer.filereader.viewer.pdf.h(j0Var, i13)));
                com.google.android.exoplayer2.mediacodec.d dVar3 = (com.google.android.exoplayer2.mediacodec.d) arrayList.get(0);
                if (dVar3.c(j0Var) && dVar3.d(j0Var)) {
                    i10 = 32;
                }
            }
        }
        return i14 | i15 | i10 | i16 | i17;
    }

    public final void x0() {
        com.google.android.exoplayer2.mediacodec.c cVar;
        this.Z0 = false;
        if (z.f13456a < 23 || !this.f13854r1 || (cVar = this.J) == null) {
            return;
        }
        this.f13856t1 = new b(cVar);
    }
}
