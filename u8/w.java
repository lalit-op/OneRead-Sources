package u8;

import android.os.Looper;
import android.util.SparseArray;
import androidx.appcompat.widget.wps.fc.ss.util.IEEEDouble;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.l1;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.y0;
import com.google.android.exoplayer2.z0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import ka.z;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import u9.f0;

/* JADX INFO: loaded from: classes.dex */
public final class w implements u8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ka.c f16506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l1.b f16507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l1.c f16508c;
    public final a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray<b.a> f16509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ka.l<b> f16510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public z0 f16511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ka.j f16512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16513i;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l1.b f16514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ImmutableList<u9.n.b> f16515b = ImmutableList.of();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ImmutableMap<u9.n.b, l1> f16516c = ImmutableMap.of();
        public u9.n.b d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public u9.n.b f16517e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public u9.n.b f16518f;

        public a(l1.b bVar) {
            this.f16514a = bVar;
        }

        public static u9.n.b b(z0 z0Var, ImmutableList<u9.n.b> immutableList, u9.n.b bVar, l1.b bVar2) {
            l1 l1VarL = z0Var.l();
            int iC = z0Var.c();
            Object objL = l1VarL.p() ? null : l1VarL.l(iC);
            int iB = (z0Var.a() || l1VarL.p()) ? -1 : l1VarL.f(iC, bVar2, false).b(z.A(z0Var.m()) - bVar2.f6249e);
            for (int i10 = 0; i10 < immutableList.size(); i10++) {
                u9.n.b bVar3 = immutableList.get(i10);
                if (c(bVar3, objL, z0Var.a(), z0Var.i(), z0Var.e(), iB)) {
                    return bVar3;
                }
            }
            if (immutableList.isEmpty() && bVar != null) {
                if (c(bVar, objL, z0Var.a(), z0Var.i(), z0Var.e(), iB)) {
                    return bVar;
                }
            }
            return null;
        }

        public static boolean c(u9.n.b bVar, Object obj, boolean z10, int i10, int i11, int i12) {
            if (!bVar.f16603a.equals(obj)) {
                return false;
            }
            int i13 = bVar.f16604b;
            return (z10 && i13 == i10 && bVar.f16605c == i11) || (!z10 && i13 == -1 && bVar.f16606e == i12);
        }

        public final void a(ImmutableMap.b<u9.n.b, l1> bVar, u9.n.b bVar2, l1 l1Var) {
            if (bVar2 == null) {
                return;
            }
            if (l1Var.b(bVar2.f16603a) == -1 && (l1Var = this.f16516c.get(bVar2)) == null) {
                return;
            }
            bVar.b(bVar2, l1Var);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0056  */
        public final void d(l1 l1Var) {
            ImmutableMap.b<u9.n.b, l1> bVarBuilder = ImmutableMap.builder();
            if (this.f16515b.isEmpty()) {
                a(bVarBuilder, this.f16517e, l1Var);
                if (!com.google.common.base.e.a(this.f16518f, this.f16517e)) {
                    a(bVarBuilder, this.f16518f, l1Var);
                }
                if (!com.google.common.base.e.a(this.d, this.f16517e) && !com.google.common.base.e.a(this.d, this.f16518f)) {
                    a(bVarBuilder, this.d, l1Var);
                }
            } else {
                for (int i10 = 0; i10 < this.f16515b.size(); i10++) {
                    a(bVarBuilder, this.f16515b.get(i10), l1Var);
                }
                if (!this.f16515b.contains(this.d)) {
                    a(bVarBuilder, this.d, l1Var);
                }
            }
            this.f16516c = bVarBuilder.a();
        }
    }

    public w(ka.c cVar) {
        cVar.getClass();
        this.f16506a = cVar;
        int i10 = z.f13456a;
        Looper looperMyLooper = Looper.myLooper();
        this.f16510f = new ka.l<>(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, cVar, new a5.b(9));
        l1.b bVar = new l1.b();
        this.f16507b = bVar;
        this.f16508c = new l1.c();
        this.d = new a(bVar);
        this.f16509e = new SparseArray<>();
    }

    @Override // u9.t
    public final void A(int i10, u9.n.b bVar, u9.h hVar, u9.k kVar) {
        b.a aVarM = M(i10, bVar);
        O(aVarM, 1001, new o8.b(5, aVarM, hVar, kVar));
    }

    @Override // u9.t
    public final void B(int i10, u9.n.b bVar, u9.k kVar) {
        b.a aVarM = M(i10, bVar);
        O(aVarM, 1005, new h8.b(aVarM, kVar, 1));
    }

    @Override // u9.t
    public final void C(int i10, u9.n.b bVar, u9.k kVar) {
        b.a aVarM = M(i10, bVar);
        O(aVarM, PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK, new h8.b(aVarM, kVar, 0));
    }

    @Override // com.google.android.exoplayer2.drm.c
    public final void D(int i10, u9.n.b bVar, Exception exc) {
        b.a aVarM = M(i10, bVar);
        O(aVarM, 1024, new c(4, aVarM, exc));
    }

    @Override // com.google.android.exoplayer2.drm.c
    public final void E(int i10, u9.n.b bVar) {
        b.a aVarM = M(i10, bVar);
        O(aVarM, IEEEDouble.EXPONENT_BIAS, new r(aVarM, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // u8.a
    public final void F(ImmutableList immutableList, u9.n.b bVar) {
        z0 z0Var = this.f16511g;
        z0Var.getClass();
        a aVar = this.d;
        aVar.getClass();
        aVar.f16515b = ImmutableList.copyOf((Collection) immutableList);
        if (!immutableList.isEmpty()) {
            aVar.f16517e = (u9.n.b) immutableList.get(0);
            bVar.getClass();
            aVar.f16518f = bVar;
        }
        if (aVar.d == null) {
            aVar.d = a.b(z0Var, aVar.f16515b, aVar.f16517e, aVar.f16514a);
        }
        aVar.d(z0Var.l());
    }

    @Override // u9.t
    public final void G(int i10, u9.n.b bVar, final u9.h hVar, final u9.k kVar, final IOException iOException, final boolean z10) {
        final b.a aVarM = M(i10, bVar);
        O(aVarM, PlaybackException.ERROR_CODE_TIMEOUT, new ka.l.a(aVarM, hVar, kVar, iOException, z10) { // from class: u8.m
            @Override // ka.l.a
            public final void invoke(Object obj) {
                ((b) obj).t();
            }
        });
    }

    @Override // u9.t
    public final void H(int i10, u9.n.b bVar, u9.h hVar, u9.k kVar) {
        b.a aVarM = M(i10, bVar);
        O(aVarM, 1002, new q8.n(aVarM, hVar, kVar));
    }

    @Override // com.google.android.exoplayer2.drm.c
    public final void I(int i10, u9.n.b bVar, int i11) {
        b.a aVarM = M(i10, bVar);
        O(aVarM, 1022, new n4.m(aVarM, i11, 1));
    }

    public final b.a J() {
        return L(this.d.d);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    @RequiresNonNull({"player"})
    public final b.a K(l1 l1Var, int i10, u9.n.b bVar) {
        long jH;
        u9.n.b bVar2 = l1Var.p() ? null : bVar;
        long jA = this.f16506a.a();
        boolean z10 = false;
        boolean z11 = l1Var.equals(this.f16511g.l()) && i10 == this.f16511g.j();
        if (bVar2 != null && bVar2.a()) {
            if (z11 && this.f16511g.i() == bVar2.f16604b && this.f16511g.e() == bVar2.f16605c) {
                z10 = true;
            }
            if (z10) {
                jH = this.f16511g.m();
            } else {
                jH = 0;
            }
        } else if (z11) {
            jH = this.f16511g.f();
        } else if (l1Var.p()) {
            jH = 0;
        } else {
            jH = z.H(l1Var.m(i10, this.f16508c).f6265m);
        }
        return new b.a(jA, l1Var, i10, bVar2, jH, this.f16511g.l(), this.f16511g.j(), this.d.d, this.f16511g.m(), this.f16511g.b());
    }

    public final b.a L(u9.n.b bVar) {
        this.f16511g.getClass();
        l1 l1Var = bVar == null ? null : this.d.f16516c.get(bVar);
        if (bVar != null && l1Var != null) {
            return K(l1Var, l1Var.g(bVar.f16603a, this.f16507b).f6248c, bVar);
        }
        int iJ = this.f16511g.j();
        l1 l1VarL = this.f16511g.l();
        if (!(iJ < l1VarL.o())) {
            l1VarL = l1.f6245a;
        }
        return K(l1VarL, iJ, null);
    }

    public final b.a M(int i10, u9.n.b bVar) {
        this.f16511g.getClass();
        if (bVar != null) {
            return this.d.f16516c.get(bVar) != null ? L(bVar) : K(l1.f6245a, i10, bVar);
        }
        l1 l1VarL = this.f16511g.l();
        if (!(i10 < l1VarL.o())) {
            l1VarL = l1.f6245a;
        }
        return K(l1VarL, i10, null);
    }

    public final b.a N() {
        return L(this.d.f16518f);
    }

    public final void O(b.a aVar, int i10, ka.l.a<b> aVar2) {
        this.f16509e.put(i10, aVar);
        this.f16510f.d(i10, aVar2);
    }

    @Override // u8.a
    public final void a(w8.e eVar) {
        b.a aVarN = N();
        O(aVarN, 1007, new u(1, aVarN, eVar));
    }

    @Override // u8.a
    public final void b(String str) {
        b.a aVarN = N();
        O(aVarN, 1019, new p8.g(2, aVarN, str));
    }

    @Override // u8.a
    public final void c(final int i10, final long j10) {
        final b.a aVarL = L(this.d.f16517e);
        O(aVarL, 1021, new ka.l.a(i10, j10, aVarL) { // from class: u8.q
            @Override // ka.l.a
            public final void invoke(Object obj) {
                ((b) obj).e0();
            }
        });
    }

    @Override // u8.a
    public final void d(w8.e eVar) {
        b.a aVarL = L(this.d.f16517e);
        O(aVarL, 1013, new u(2, aVarL, eVar));
    }

    @Override // u8.a
    public final void e(String str) {
        b.a aVarN = N();
        O(aVarN, 1012, new p8.e(2, aVarN, str));
    }

    @Override // u8.a
    public final void f(w8.e eVar) {
        b.a aVarL = L(this.d.f16517e);
        O(aVarL, 1020, new a5.g(3, aVarL, eVar));
    }

    @Override // u8.a
    public final void g(int i10, long j10) {
        b.a aVarL = L(this.d.f16517e);
        O(aVarL, 1018, new alldocumentreader.office.viewer.filereader.utils.d(i10, j10, aVarL));
    }

    @Override // u8.a
    public final void h(final long j10, final String str, final long j11) {
        final b.a aVarN = N();
        O(aVarN, 1016, new ka.l.a(aVarN, str, j11, j10) { // from class: u8.s
            @Override // ka.l.a
            public final void invoke(Object obj) {
                b bVar = (b) obj;
                bVar.y();
                bVar.N();
                bVar.X();
            }
        });
    }

    @Override // u8.a
    public final void i(final long j10, final String str, final long j11) {
        final b.a aVarN = N();
        O(aVarN, 1008, new ka.l.a(aVarN, str, j11, j10) { // from class: u8.v
            @Override // ka.l.a
            public final void invoke(Object obj) {
                b bVar = (b) obj;
                bVar.p0();
                bVar.Y();
                bVar.X();
            }
        });
    }

    @Override // u8.a
    public final void j(w8.e eVar) {
        b.a aVarN = N();
        O(aVarN, 1015, new u(0, aVarN, eVar));
    }

    @Override // u8.a
    public final void k(Exception exc) {
        b.a aVarN = N();
        O(aVarN, 1014, new p(aVarN, exc, 1));
    }

    @Override // u8.a
    public final void l(long j10) {
        b.a aVarN = N();
        O(aVarN, 1010, new a.a(aVarN, j10));
    }

    @Override // u8.a
    public final void m(Exception exc) {
        b.a aVarN = N();
        O(aVarN, 1029, new p8.e(3, aVarN, exc));
    }

    @Override // u8.a
    public final void n(Exception exc) {
        b.a aVarN = N();
        O(aVarN, 1030, new p(aVarN, exc, 0));
    }

    @Override // u8.a
    public final void o(j0 j0Var, w8.g gVar) {
        b.a aVarN = N();
        O(aVarN, 1009, new g(0, aVarN, j0Var, gVar));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onAvailableCommandsChanged(z0.a aVar) {
        b.a aVarJ = J();
        O(aVarJ, 13, new c(1, aVarJ, aVar));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onCues(List<y9.a> list) {
        b.a aVarJ = J();
        O(aVarJ, 27, new c(2, aVarJ, list));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onDeviceInfoChanged(com.google.android.exoplayer2.n nVar) {
        b.a aVarJ = J();
        O(aVarJ, 29, new p8.e(1, aVarJ, nVar));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onDeviceVolumeChanged(final int i10, final boolean z10) {
        final b.a aVarJ = J();
        O(aVarJ, 30, new ka.l.a(i10, aVarJ, z10) { // from class: u8.t
            @Override // ka.l.a
            public final void invoke(Object obj) {
                ((b) obj).I();
            }
        });
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onEvents(z0 z0Var, z0.b bVar) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onIsLoadingChanged(boolean z10) {
        b.a aVarJ = J();
        O(aVarJ, 3, new androidx.appcompat.widget.wps.fc.codec.a(aVarJ, z10));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onIsPlayingChanged(boolean z10) {
        b.a aVarJ = J();
        O(aVarJ, 7, new e(0, aVarJ, z10));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onLoadingChanged(boolean z10) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onMediaItemTransition(n0 n0Var, int i10) {
        b.a aVarJ = J();
        O(aVarJ, 1, new a.j(aVarJ, n0Var, i10));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onMediaMetadataChanged(o0 o0Var) {
        b.a aVarJ = J();
        O(aVarJ, 14, new a5.g(1, aVarJ, o0Var));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onMetadata(k9.a aVar) {
        b.a aVarJ = J();
        O(aVarJ, 28, new p8.g(1, aVarJ, aVar));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onPlayWhenReadyChanged(final boolean z10, final int i10) {
        final b.a aVarJ = J();
        O(aVarJ, 5, new ka.l.a(i10, aVarJ, z10) { // from class: u8.h
            @Override // ka.l.a
            public final void invoke(Object obj) {
                ((b) obj).a();
            }
        });
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onPlaybackParametersChanged(y0 y0Var) {
        b.a aVarJ = J();
        O(aVarJ, 12, new a5.g(4, aVarJ, y0Var));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onPlaybackStateChanged(final int i10) {
        final b.a aVarJ = J();
        O(aVarJ, 4, new ka.l.a(aVarJ, i10) { // from class: u8.o
            @Override // ka.l.a
            public final void invoke(Object obj) {
                ((b) obj).g0();
            }
        });
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onPlaybackSuppressionReasonChanged(int i10) {
        b.a aVarJ = J();
        O(aVarJ, 6, new com.google.android.exoplayer2.w(i10, 2, aVarJ));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onPlayerError(PlaybackException playbackException) {
        u9.m mVar;
        ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
        b.a aVarJ = (!(exoPlaybackException instanceof ExoPlaybackException) || (mVar = exoPlaybackException.mediaPeriodId) == null) ? J() : L(new u9.n.b(mVar));
        O(aVarJ, 10, new a5.e(3, aVarJ, playbackException));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onPlayerErrorChanged(PlaybackException playbackException) {
        u9.m mVar;
        ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
        b.a aVarJ = (!(exoPlaybackException instanceof ExoPlaybackException) || (mVar = exoPlaybackException.mediaPeriodId) == null) ? J() : L(new u9.n.b(mVar));
        O(aVarJ, 10, new a5.g(2, aVarJ, playbackException));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onPlayerStateChanged(final boolean z10, final int i10) {
        final b.a aVarJ = J();
        O(aVarJ, -1, new ka.l.a(i10, aVarJ, z10) { // from class: u8.f
            @Override // ka.l.a
            public final void invoke(Object obj) {
                ((b) obj).F();
            }
        });
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onPositionDiscontinuity(int i10) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onPositionDiscontinuity(final z0.d dVar, final z0.d dVar2, final int i10) {
        if (i10 == 1) {
            this.f16513i = false;
        }
        z0 z0Var = this.f16511g;
        z0Var.getClass();
        a aVar = this.d;
        aVar.d = a.b(z0Var, aVar.f16515b, aVar.f16517e, aVar.f16514a);
        final b.a aVarJ = J();
        O(aVarJ, 11, new ka.l.a(i10, dVar, dVar2, aVarJ) { // from class: u8.j
            @Override // ka.l.a
            public final void invoke(Object obj) {
                b bVar = (b) obj;
                bVar.V();
                bVar.h0();
            }
        });
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onRenderedFirstFrame() {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onSeekProcessed() {
        b.a aVarJ = J();
        O(aVarJ, -1, new r(aVarJ, 1));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onSkipSilenceEnabledChanged(boolean z10) {
        b.a aVarN = N();
        O(aVarN, 23, new e(1, aVarN, z10));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onSurfaceSizeChanged(int i10, int i11) {
        b.a aVarN = N();
        O(aVarN, 24, new a.i(aVarN, i10, i11));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onTimelineChanged(l1 l1Var, int i10) {
        z0 z0Var = this.f16511g;
        z0Var.getClass();
        a aVar = this.d;
        aVar.d = a.b(z0Var, aVar.f16515b, aVar.f16517e, aVar.f16514a);
        aVar.d(z0Var.l());
        b.a aVarJ = J();
        O(aVarJ, 0, new n4.m(aVarJ, i10, 0));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onTracksChanged(f0 f0Var, ia.j jVar) {
        b.a aVarJ = J();
        O(aVarJ, 2, new o8.b(4, aVarJ, f0Var, jVar));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onTracksInfoChanged(m1 m1Var) {
        b.a aVarJ = J();
        O(aVarJ, 2, new c(0, aVarJ, m1Var));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onVideoSizeChanged(la.p pVar) {
        b.a aVarN = N();
        O(aVarN, 25, new c(3, aVarN, pVar));
    }

    @Override // com.google.android.exoplayer2.z0.c
    public final void onVolumeChanged(final float f10) {
        final b.a aVarN = N();
        O(aVarN, 22, new ka.l.a(aVarN, f10) { // from class: u8.i
            @Override // ka.l.a
            public final void invoke(Object obj) {
                ((b) obj).f0();
            }
        });
    }

    @Override // u8.a
    public final void p(long j10, Object obj) {
        b.a aVarN = N();
        O(aVarN, 26, new l(aVarN, obj, j10));
    }

    @Override // u9.t
    public final void q(int i10, u9.n.b bVar, u9.h hVar, u9.k kVar) {
        b.a aVarM = M(i10, bVar);
        O(aVarM, 1000, new g(1, aVarM, hVar, kVar));
    }

    @Override // ja.d.a
    public final void r(final int i10, final long j10, final long j11) {
        a aVar = this.d;
        final b.a aVarL = L(aVar.f16515b.isEmpty() ? null : (u9.n.b) fd.b.D(aVar.f16515b));
        O(aVarL, 1006, new ka.l.a(aVarL, i10, j10, j11) { // from class: u8.n
            @Override // ka.l.a
            public final void invoke(Object obj) {
                ((b) obj).m0();
            }
        });
    }

    @Override // u8.a
    public final void release() {
        ka.j jVar = this.f16512h;
        ka.a.f(jVar);
        jVar.d(new a.c(this, 14));
    }

    @Override // u8.a
    public final void s(final int i10, final long j10, final long j11) {
        final b.a aVarN = N();
        O(aVarN, 1011, new ka.l.a(aVarN, i10, j10, j11) { // from class: u8.k
            @Override // ka.l.a
            public final void invoke(Object obj) {
                ((b) obj).B();
            }
        });
    }

    @Override // u8.a
    public final void t(j0 j0Var, w8.g gVar) {
        b.a aVarN = N();
        O(aVarN, 1017, new rd.l(aVarN, j0Var, gVar));
    }

    @Override // com.google.android.exoplayer2.drm.c
    public final /* synthetic */ void u() {
    }

    @Override // u8.a
    public final void v() {
        if (this.f16513i) {
            return;
        }
        b.a aVarJ = J();
        this.f16513i = true;
        O(aVarJ, -1, new r(aVarJ, 0));
    }

    @Override // com.google.android.exoplayer2.drm.c
    public final void w(int i10, u9.n.b bVar) {
        b.a aVarM = M(i10, bVar);
        O(aVarM, 1026, new s6.b(aVarM, 8));
    }

    @Override // com.google.android.exoplayer2.drm.c
    public final void x(int i10, u9.n.b bVar) {
        b.a aVarM = M(i10, bVar);
        O(aVarM, 1027, new d(aVarM, 0));
    }

    @Override // u8.a
    public final void y(z0 z0Var, Looper looper) {
        ka.a.e(this.f16511g == null || this.d.f16515b.isEmpty());
        z0Var.getClass();
        this.f16511g = z0Var;
        this.f16512h = this.f16506a.c(looper, null);
        ka.l<b> lVar = this.f16510f;
        this.f16510f = new ka.l<>(lVar.d, looper, lVar.f13394a, new p8.g(3, this, z0Var));
    }

    @Override // com.google.android.exoplayer2.drm.c
    public final void z(int i10, u9.n.b bVar) {
        b.a aVarM = M(i10, bVar);
        O(aVarM, 1025, new r(aVarM, 3));
    }
}
