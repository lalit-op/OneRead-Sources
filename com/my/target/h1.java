package com.my.target;

import android.content.Context;
import android.net.Uri;
import com.google.android.exoplayer2.PlaybackException;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes2.dex */
public final class h1 implements com.google.android.exoplayer2.z0.c, t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w7 f9186a = w7.a(200);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.exoplayer2.o f9187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f9188c;
    public t.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u9.n f9189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f9190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9192h;

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.android.exoplayer2.o f9194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public t.a f9195c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f9196e;

        public a(int i10, com.google.android.exoplayer2.o oVar) {
            this.f9193a = i10;
            this.f9194b = oVar;
        }

        public void a(t.a aVar) {
            this.f9195c = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                float fM = ((com.google.android.exoplayer2.d0) this.f9194b).m() / 1000.0f;
                float fV = ((com.google.android.exoplayer2.d0) this.f9194b).v() / 1000.0f;
                if (this.f9196e == fM) {
                    this.d++;
                } else {
                    t.a aVar = this.f9195c;
                    if (aVar != null) {
                        aVar.a(fM, fV);
                    }
                    this.f9196e = fM;
                    if (this.d > 0) {
                        this.d = 0;
                    }
                }
                if (this.d > this.f9193a) {
                    t.a aVar2 = this.f9195c;
                    if (aVar2 != null) {
                        aVar2.k();
                    }
                    this.d = 0;
                }
            } catch (Throwable th2) {
                String str = "ExoVideoPlayer: Error - " + th2.getMessage();
                c9.a(str);
                t.a aVar3 = this.f9195c;
                if (aVar3 != null) {
                    aVar3.a(str);
                }
            }
        }
    }

    public h1(Context context) {
        com.google.android.exoplayer2.o.b bVar = new com.google.android.exoplayer2.o.b(context);
        ka.a.e(!bVar.f6417q);
        bVar.f6417q = true;
        com.google.android.exoplayer2.d0 d0Var = new com.google.android.exoplayer2.d0(bVar);
        this.f9187b = d0Var;
        ka.l<com.google.android.exoplayer2.z0.c> lVar = d0Var.f5971l;
        if (!lVar.f13399g) {
            lVar.d.add(new ka.l.c<>(this));
        }
        this.f9188c = new a(50, d0Var);
    }

    public static h1 a(Context context) {
        return new h1(context);
    }

    @Override // com.my.target.t
    public void a() {
        try {
            if (this.f9191g) {
                ((com.google.android.exoplayer2.d0) this.f9187b).I(true);
            } else {
                u9.n nVar = this.f9189e;
                if (nVar != null) {
                    com.google.android.exoplayer2.d0 d0Var = (com.google.android.exoplayer2.d0) this.f9187b;
                    d0Var.R();
                    d0Var.G(Collections.singletonList(nVar));
                    ((com.google.android.exoplayer2.d0) this.f9187b).B();
                }
            }
        } catch (Throwable th2) {
            a(th2);
        }
    }

    @Override // com.my.target.t
    public void a(Uri uri, u uVar) {
        a(uVar);
        a(uri, uVar.getContext());
    }

    @Override // com.my.target.t
    public void a(t.a aVar) {
        this.d = aVar;
        this.f9188c.a(aVar);
    }

    @Override // com.my.target.t
    public void a(u uVar) {
        try {
            if (uVar != null) {
                uVar.setExoPlayer(this.f9187b);
            } else {
                ((com.google.android.exoplayer2.d0) this.f9187b).L(null);
            }
        } catch (Throwable th2) {
            a(th2);
        }
    }

    public final void a(Throwable th2) {
        String str = "ExoVideoPlayer: Error - " + th2.getMessage();
        c9.a(str);
        t.a aVar = this.d;
        if (aVar != null) {
            aVar.a(str);
        }
    }

    @Override // com.my.target.t
    public void b() {
        if (!this.f9191g || this.f9192h) {
            return;
        }
        try {
            ((com.google.android.exoplayer2.d0) this.f9187b).I(false);
        } catch (Throwable th2) {
            a(th2);
        }
    }

    @Override // com.my.target.t
    public void destroy() {
        this.f9190f = null;
        this.f9191g = false;
        this.f9192h = false;
        this.d = null;
        this.f9186a.b(this.f9188c);
        try {
            ((com.google.android.exoplayer2.d0) this.f9187b).L(null);
            com.google.android.exoplayer2.d0 d0Var = (com.google.android.exoplayer2.d0) this.f9187b;
            d0Var.R();
            d0Var.R();
            d0Var.R();
            d0Var.f5982y.e(1, d0Var.f5961d0.f6913l);
            d0Var.N(null);
            ImmutableList.of();
            ((com.google.android.exoplayer2.d0) this.f9187b).C();
            com.google.android.exoplayer2.d0 d0Var2 = (com.google.android.exoplayer2.d0) this.f9187b;
            d0Var2.getClass();
            ka.l<com.google.android.exoplayer2.z0.c> lVar = d0Var2.f5971l;
            CopyOnWriteArraySet<ka.l.c<com.google.android.exoplayer2.z0.c>> copyOnWriteArraySet = lVar.d;
            for (ka.l.c<com.google.android.exoplayer2.z0.c> cVar : copyOnWriteArraySet) {
                if (cVar.f13400a.equals(this)) {
                    ka.l.b<com.google.android.exoplayer2.z0.c> bVar = lVar.f13396c;
                    cVar.d = true;
                    if (cVar.f13402c) {
                        bVar.a(cVar.f13400a, cVar.f13401b.b());
                    }
                    copyOnWriteArraySet.remove(cVar);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.my.target.t
    public void e() {
        try {
            com.google.android.exoplayer2.d0 d0Var = (com.google.android.exoplayer2.d0) this.f9187b;
            d0Var.R();
            d0Var.R();
            d0Var.R();
            d0Var.f5982y.e(1, d0Var.f5961d0.f6913l);
            d0Var.N(null);
            ImmutableList.of();
            ((com.google.android.exoplayer2.e) this.f9187b).o();
        } catch (Throwable th2) {
            a(th2);
        }
    }

    @Override // com.my.target.t
    public boolean f() {
        return this.f9191g && !this.f9192h;
    }

    @Override // com.my.target.t
    public void h() {
        try {
            com.google.android.exoplayer2.d0 d0Var = (com.google.android.exoplayer2.d0) this.f9187b;
            d0Var.R();
            setVolume(((double) d0Var.W) == 1.0d ? 0.0f : 1.0f);
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("ExoVideoPlayer: error - "));
        }
    }

    @Override // com.my.target.t
    public boolean i() {
        return this.f9191g && this.f9192h;
    }

    @Override // com.my.target.t
    public boolean j() {
        return this.f9191g;
    }

    @Override // com.my.target.t
    public void k() {
        try {
            ((com.google.android.exoplayer2.e) this.f9187b).p(0L);
            ((com.google.android.exoplayer2.d0) this.f9187b).I(true);
        } catch (Throwable th2) {
            a(th2);
        }
    }

    @Override // com.my.target.t
    public boolean l() {
        try {
            com.google.android.exoplayer2.d0 d0Var = (com.google.android.exoplayer2.d0) this.f9187b;
            d0Var.R();
            return d0Var.W == 0.0f;
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("ExoVideoPlayer: Error - "));
            return false;
        }
    }

    @Override // com.my.target.t
    public void m() {
        try {
            ((com.google.android.exoplayer2.d0) this.f9187b).M(1.0f);
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("ExoVideoPlayer: Error - "));
        }
        t.a aVar = this.d;
        if (aVar != null) {
            aVar.a(1.0f);
        }
    }

    @Override // com.my.target.t
    public Uri n() {
        return this.f9190f;
    }

    @Override // com.my.target.t
    public void o() {
        try {
            ((com.google.android.exoplayer2.d0) this.f9187b).M(0.2f);
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("ExoVideoPlayer: Error - "));
        }
    }

    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(v8.d dVar) {
    }

    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i10) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(com.google.android.exoplayer2.z0.a aVar) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onCues(List list) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onDeviceInfoChanged(com.google.android.exoplayer2.n nVar) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z10) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onEvents(com.google.android.exoplayer2.z0 z0Var, com.google.android.exoplayer2.z0.b bVar) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z10) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z10) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z10) {
    }

    public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j10) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onMediaItemTransition(com.google.android.exoplayer2.n0 n0Var, int i10) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onMediaMetadataChanged(com.google.android.exoplayer2.o0 o0Var) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onMetadata(k9.a aVar) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z10, int i10) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(com.google.android.exoplayer2.y0 y0Var) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i10) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public void onPlayerError(PlaybackException playbackException) {
        this.f9192h = false;
        this.f9191g = false;
        if (this.d != null) {
            StringBuilder sb2 = new StringBuilder("ExoVideoPlayer: Error - ");
            sb2.append(playbackException != null ? playbackException.getMessage() : "unknown video error");
            this.d.a(sb2.toString());
        }
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public void onPlayerStateChanged(boolean z10, int i10) {
        if (i10 != 1) {
            if (i10 == 2) {
                c9.a("ExoVideoPlayer: Player state is changed to BUFFERING");
                if (!z10 || this.f9191g) {
                    return;
                }
            } else if (i10 == 3) {
                c9.a("ExoVideoPlayer: Player state is changed to READY");
                if (z10) {
                    t.a aVar = this.d;
                    if (aVar != null) {
                        aVar.o();
                    }
                    if (!this.f9191g) {
                        this.f9191g = true;
                    } else if (this.f9192h) {
                        this.f9192h = false;
                        t.a aVar2 = this.d;
                        if (aVar2 != null) {
                            aVar2.i();
                        }
                    }
                } else if (!this.f9192h) {
                    this.f9192h = true;
                    t.a aVar3 = this.d;
                    if (aVar3 != null) {
                        aVar3.f();
                    }
                }
            } else {
                if (i10 != 4) {
                    return;
                }
                c9.a("ExoVideoPlayer: Player state is changed to ENDED");
                this.f9192h = false;
                this.f9191g = false;
                float fP = p();
                t.a aVar4 = this.d;
                if (aVar4 != null) {
                    aVar4.a(fP, fP);
                }
                t.a aVar5 = this.d;
                if (aVar5 != null) {
                    aVar5.onVideoCompleted();
                }
            }
            this.f9186a.a(this.f9188c);
            return;
        }
        c9.a("ExoVideoPlayer: Player state is changed to IDLE");
        if (this.f9191g) {
            this.f9191g = false;
            t.a aVar6 = this.d;
            if (aVar6 != null) {
                aVar6.j();
            }
        }
        this.f9186a.b(this.f9188c);
    }

    public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(com.google.android.exoplayer2.o0 o0Var) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    @Deprecated
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i10) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(com.google.android.exoplayer2.z0.d dVar, com.google.android.exoplayer2.z0.d dVar2, int i10) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
    }

    public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i10) {
    }

    public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j10) {
    }

    public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j10) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    @Deprecated
    public /* bridge */ /* synthetic */ void onSeekProcessed() {
    }

    public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z10) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z10) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i10, int i11) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onTimelineChanged(com.google.android.exoplayer2.l1 l1Var, int i10) {
    }

    public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(ia.l lVar) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    @Deprecated
    public /* bridge */ /* synthetic */ void onTracksChanged(u9.f0 f0Var, ia.j jVar) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onTracksInfoChanged(com.google.android.exoplayer2.m1 m1Var) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onVideoSizeChanged(la.p pVar) {
    }

    @Override // com.google.android.exoplayer2.z0.c
    public /* bridge */ /* synthetic */ void onVolumeChanged(float f10) {
    }

    @Override // com.my.target.t
    public float p() {
        try {
            return ((com.google.android.exoplayer2.d0) this.f9187b).v() / 1000.0f;
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("ExoVideoPlayer: Error - "));
            return 0.0f;
        }
    }

    @Override // com.my.target.t
    public long q() {
        try {
            return ((com.google.android.exoplayer2.d0) this.f9187b).m();
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("ExoVideoPlayer: Error - "));
            return 0L;
        }
    }

    @Override // com.my.target.t
    public void r() {
        try {
            ((com.google.android.exoplayer2.d0) this.f9187b).M(0.0f);
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("ExoVideoPlayer: Error - "));
        }
        t.a aVar = this.d;
        if (aVar != null) {
            aVar.a(0.0f);
        }
    }

    @Override // com.my.target.t
    public void setVolume(float f10) {
        try {
            ((com.google.android.exoplayer2.d0) this.f9187b).M(f10);
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("ExoVideoPlayer: Error - "));
        }
        t.a aVar = this.d;
        if (aVar != null) {
            aVar.a(f10);
        }
    }

    @Override // com.my.target.t
    public void a(long j10) {
        try {
            ((com.google.android.exoplayer2.e) this.f9187b).p(j10);
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("ExoVideoPlayer: Error - "));
        }
    }

    @Override // com.my.target.t
    public void a(Uri uri, Context context) {
        c9.a("ExoPlayer: prepare to play video in ExoPlayer");
        this.f9190f = uri;
        this.f9192h = false;
        t.a aVar = this.d;
        if (aVar != null) {
            aVar.g();
        }
        try {
            this.f9186a.a(this.f9188c);
            ((com.google.android.exoplayer2.d0) this.f9187b).I(true);
            if (!this.f9191g) {
                u9.n nVarA = k5.a(uri, context);
                this.f9189e = nVarA;
                com.google.android.exoplayer2.d0 d0Var = (com.google.android.exoplayer2.d0) this.f9187b;
                d0Var.R();
                List listSingletonList = Collections.singletonList(nVarA);
                d0Var.R();
                d0Var.G(listSingletonList);
                ((com.google.android.exoplayer2.d0) this.f9187b).B();
            }
            c9.a("ExoVideoPlayer: Play video in ExoPlayer");
        } catch (Throwable th2) {
            String str = "ExoVideoPlayer: Error - " + th2.getMessage();
            c9.a(str);
            t.a aVar2 = this.d;
            if (aVar2 != null) {
                aVar2.a(str);
            }
        }
    }
}
