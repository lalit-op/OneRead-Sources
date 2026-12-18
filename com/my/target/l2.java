package com.my.target;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.my.target.common.models.VideoData;
import com.my.target.instreamads.InstreamAdPlayer;

/* JADX INFO: loaded from: classes2.dex */
public final class l2 implements InstreamAdPlayer.AdPlayerListener {
    public o9 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u6 f9390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InstreamAdPlayer f9391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f9392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k4<VideoData> f9393h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9398m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f9399n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9394i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9395j = 10;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9396k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9397l = 1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w7 f9387a = w7.a(200);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y6 f9388b = y6.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f9389c = new defpackage.b(this, 20);

    public interface a {
        void a(float f10, float f11, k4 k4Var);

        void a(k4 k4Var);

        void a(String str, k4 k4Var);

        void b(k4 k4Var);

        void c(k4 k4Var);

        void d(k4 k4Var);

        void e(k4 k4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        InstreamAdPlayer instreamAdPlayer;
        u6 u6Var = this.f9390e;
        if (u6Var == null || (instreamAdPlayer = this.f9391f) == null) {
            return;
        }
        u6Var.a(instreamAdPlayer.getView(), new u6.c[0]);
        this.f9390e.c();
    }

    public static l2 i() {
        return new l2();
    }

    public void a() {
        float adVideoDuration;
        float adVideoPosition;
        float f10;
        InstreamAdPlayer instreamAdPlayer;
        k4<VideoData> k4Var = this.f9393h;
        if (k4Var == null) {
            this.f9387a.b(this.f9389c);
            return;
        }
        float duration = k4Var.getDuration();
        boolean z10 = this.f9394i == 2;
        if (!z10 || (instreamAdPlayer = this.f9391f) == null) {
            adVideoDuration = 0.0f;
            adVideoPosition = 0.0f;
            f10 = 0.0f;
        } else {
            adVideoDuration = instreamAdPlayer.getAdVideoDuration();
            adVideoPosition = this.f9391f.getAdVideoPosition();
            f10 = duration - adVideoPosition;
        }
        if (!z10 || this.f9399n == adVideoPosition || adVideoDuration <= 0.0f) {
            this.f9398m++;
        } else {
            a(f10, adVideoPosition, duration);
        }
        if (this.f9398m >= (this.f9395j * 1000) / 200) {
            g();
        }
    }

    public void a(float f10) {
        if (a(4)) {
            this.f9388b.a(f10, f10);
            this.f9399n = f10;
            this.f9387a.b(this.f9389c);
            o9 o9Var = this.d;
            if (o9Var != null) {
                o9Var.a(f10, f10);
            }
            k4<VideoData> k4VarB = b();
            if (k4VarB == null) {
                return;
            }
            a aVar = this.f9392g;
            if (aVar != null) {
                aVar.a(0.0f, f10, k4VarB);
            }
            a aVar2 = this.f9392g;
            if (aVar2 != null) {
                aVar2.c(k4VarB);
            }
        }
    }

    public void a(float f10, float f11, float f12) {
        k4<VideoData> k4Var;
        this.f9398m = 0;
        this.f9399n = f11;
        if (f11 >= f12) {
            a(f12);
            return;
        }
        this.f9388b.a(f11, f12);
        o9 o9Var = this.d;
        if (o9Var != null) {
            o9Var.a(f11, f12);
        }
        a aVar = this.f9392g;
        if (aVar == null || (k4Var = this.f9393h) == null) {
            return;
        }
        aVar.a(f10, f12, k4Var);
    }

    public void a(InstreamAdPlayer instreamAdPlayer) {
        InstreamAdPlayer instreamAdPlayer2 = this.f9391f;
        if (instreamAdPlayer2 != null) {
            instreamAdPlayer2.setAdPlayerListener(null);
        }
        this.f9391f = instreamAdPlayer;
        if (instreamAdPlayer == null) {
            o9 o9Var = this.d;
            if (o9Var != null) {
                o9Var.a((View) null);
            }
            this.f9388b.a((Context) null);
            return;
        }
        View view = instreamAdPlayer.getView();
        o9 o9Var2 = this.d;
        if (o9Var2 != null) {
            o9Var2.a(view);
        }
        instreamAdPlayer.setAdPlayerListener(this);
        this.f9388b.a(view.getContext());
        u6 u6Var = this.f9390e;
        if (u6Var != null) {
            u6Var.a(instreamAdPlayer.getView());
        }
    }

    public void a(k4<VideoData> k4Var) {
        a(k4Var, false);
    }

    public void a(k4<VideoData> k4Var, boolean z10) {
        InstreamAdPlayer instreamAdPlayer;
        if (a(1)) {
            this.f9399n = 0.0f;
            this.f9393h = k4Var;
            this.f9388b.a(k4Var);
            this.d = o9.a(k4Var.getStatHolder());
            u6 u6Var = this.f9390e;
            if (u6Var != null) {
                u6Var.a();
            }
            InstreamAdPlayer instreamAdPlayer2 = this.f9391f;
            if (instreamAdPlayer2 != null) {
                View view = instreamAdPlayer2.getView();
                this.d.a(view);
                if (!z10) {
                    this.f9390e = u6.a(k4Var, 3, this.f9393h, view.getContext());
                }
            }
            this.f9388b.a(this.f9390e);
            this.f9388b.a(new alldocumentreader.office.viewer.filereader.viewer.pdf.g0(this, 12));
            VideoData videoData = (VideoData) k4Var.getMediaData();
            if (videoData == null || (instreamAdPlayer = this.f9391f) == null) {
                return;
            }
            instreamAdPlayer.setVolume(this.f9396k);
            this.f9391f.playAdVideo(Uri.parse(videoData.getUrl()), videoData.getWidth(), videoData.getHeight());
        }
    }

    public void a(a aVar) {
        this.f9392g = aVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0024  */
    public boolean a(int i10) {
        StringBuilder sb2;
        int i11 = this.f9394i;
        boolean z10 = false;
        if (i10 != i11) {
            switch (i10) {
                case 1:
                case 6:
                    z10 = true;
                    break;
                case 2:
                    if (i11 == 1 || i11 == 3) {
                        z10 = true;
                    }
                    break;
                case 3:
                    if (i11 == 1 || i11 == 2) {
                        z10 = true;
                    }
                    break;
                case 4:
                    if (i11 == 1 || i11 == 2 || i11 == 5) {
                        z10 = true;
                    }
                    break;
                case 5:
                    if (i11 == 1 || i11 == 2 || i11 == 3) {
                        z10 = true;
                    }
                    break;
            }
        }
        if (z10) {
            sb2 = new StringBuilder("InstreamAdVideoController: state has been changed from ");
            sb2.append(this.f9394i);
            sb2.append(" to ");
            sb2.append(i10);
            c9.a(sb2.toString());
            this.f9394i = i10;
        } else {
            sb2 = new StringBuilder("InstreamAdVideoController: wrong state transition from ");
            sb2.append(this.f9394i);
            sb2.append(" to ");
            sb2.append(i10);
            c9.a(sb2.toString());
        }
        return z10;
    }

    public k4<VideoData> b() {
        k4<VideoData> k4Var = this.f9393h;
        this.f9393h = null;
        o9 o9Var = this.d;
        if (o9Var != null) {
            o9Var.a();
            this.d = null;
        }
        u6 u6Var = this.f9390e;
        if (u6Var != null) {
            u6Var.a();
        }
        return k4Var;
    }

    public void b(float f10) {
        InstreamAdPlayer instreamAdPlayer = this.f9391f;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.setVolume(f10);
        }
        this.f9396k = f10;
    }

    public void b(int i10) {
        this.f9395j = i10;
    }

    public void b(InstreamAdPlayer instreamAdPlayer) {
        VideoData videoData;
        InstreamAdPlayer instreamAdPlayer2 = this.f9391f;
        if (instreamAdPlayer2 != null) {
            instreamAdPlayer2.setAdPlayerListener(null);
            this.f9391f.stopAdVideo();
        }
        this.f9391f = instreamAdPlayer;
        o9 o9Var = this.d;
        if (instreamAdPlayer != null) {
            if (o9Var != null) {
                o9Var.a(instreamAdPlayer.getView());
            }
            instreamAdPlayer.setAdPlayerListener(this);
            this.f9388b.a(instreamAdPlayer.getView().getContext());
            u6 u6Var = this.f9390e;
            if (u6Var != null) {
                u6Var.a(instreamAdPlayer.getView());
            }
        } else {
            if (o9Var != null) {
                o9Var.a((View) null);
            }
            this.f9388b.a((Context) null);
        }
        k4<VideoData> k4Var = this.f9393h;
        if (k4Var == null || (videoData = (VideoData) k4Var.getMediaData()) == null || instreamAdPlayer == null) {
            return;
        }
        Uri uri = Uri.parse(videoData.getUrl());
        instreamAdPlayer.setVolume(this.f9396k);
        instreamAdPlayer.playAdVideo(uri, videoData.getWidth(), videoData.getHeight(), this.f9399n);
    }

    public void c() {
        this.f9387a.close();
        InstreamAdPlayer instreamAdPlayer = this.f9391f;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.destroy();
            this.f9391f = null;
        }
        b();
    }

    public Context d() {
        InstreamAdPlayer instreamAdPlayer = this.f9391f;
        if (instreamAdPlayer == null) {
            return null;
        }
        return instreamAdPlayer.getView().getContext();
    }

    public InstreamAdPlayer e() {
        return this.f9391f;
    }

    public float f() {
        return this.f9396k;
    }

    public void g() {
        k4<VideoData> k4Var;
        c9.a("InstreamAdVideoController: Video freeze more then " + this.f9395j + " seconds, stopping");
        InstreamAdPlayer instreamAdPlayer = this.f9391f;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.stopAdVideo();
        }
        this.f9387a.b(this.f9389c);
        this.f9388b.g();
        a aVar = this.f9392g;
        if (aVar != null && (k4Var = this.f9393h) != null) {
            aVar.a("Timeout", k4Var);
        }
        b();
    }

    public void j() {
        InstreamAdPlayer instreamAdPlayer = this.f9391f;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.pauseAdVideo();
        }
    }

    public void k() {
        InstreamAdPlayer instreamAdPlayer = this.f9391f;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.resumeAdVideo();
        }
    }

    public void l() {
        InstreamAdPlayer instreamAdPlayer = this.f9391f;
        if (instreamAdPlayer != null) {
            instreamAdPlayer.stopAdVideo();
        }
        onAdVideoStopped();
    }

    public void m() {
        u6 u6Var = this.f9390e;
        if (u6Var != null) {
            u6Var.a(2);
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
    public void onAdVideoCompleted() {
        if (a(4)) {
            a();
            this.f9387a.b(this.f9389c);
            k4<VideoData> k4VarB = b();
            if (k4VarB != null) {
                float duration = k4VarB.getDuration();
                this.f9388b.a(duration, duration);
                a aVar = this.f9392g;
                if (aVar != null) {
                    aVar.c(k4VarB);
                }
            }
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
    public void onAdVideoError(String str) {
        a aVar;
        if (a(6)) {
            InstreamAdPlayer instreamAdPlayer = this.f9391f;
            if (instreamAdPlayer != null) {
                instreamAdPlayer.stopAdVideo();
            }
            this.f9388b.f();
            this.f9387a.b(this.f9389c);
            k4<VideoData> k4VarB = b();
            if (k4VarB == null || (aVar = this.f9392g) == null) {
                return;
            }
            aVar.a(str, k4VarB);
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
    public void onAdVideoPaused() {
        a aVar;
        if (a(3)) {
            this.f9388b.e();
            this.f9387a.b(this.f9389c);
            k4<VideoData> k4Var = this.f9393h;
            if (k4Var == null || (aVar = this.f9392g) == null) {
                return;
            }
            aVar.a(k4Var);
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
    public void onAdVideoResumed() {
        a aVar;
        if (a(2)) {
            this.f9388b.h();
            this.f9387a.a(this.f9389c);
            k4<VideoData> k4Var = this.f9393h;
            if (k4Var == null || (aVar = this.f9392g) == null) {
                return;
            }
            aVar.e(k4Var);
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
    public void onAdVideoStarted() {
        if (a(2)) {
            this.f9387a.a(this.f9389c);
            k4<VideoData> k4Var = this.f9393h;
            if (k4Var == null) {
                return;
            }
            a aVar = this.f9392g;
            if (aVar != null) {
                aVar.b(k4Var);
            }
            InstreamAdPlayer instreamAdPlayer = this.f9391f;
            if (instreamAdPlayer == null) {
                return;
            }
            float adVideoDuration = instreamAdPlayer.getAdVideoDuration();
            this.f9388b.a(0.0f, adVideoDuration);
            a aVar2 = this.f9392g;
            if (aVar2 != null) {
                aVar2.a(adVideoDuration, adVideoDuration, this.f9393h);
            }
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
    public void onAdVideoStopped() {
        a aVar;
        if (a(5)) {
            this.f9388b.i();
            this.f9387a.b(this.f9389c);
            k4<VideoData> k4VarB = b();
            if (k4VarB == null || (aVar = this.f9392g) == null) {
                return;
            }
            aVar.d(k4VarB);
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer.AdPlayerListener
    public void onVolumeChanged(float f10) {
        this.f9388b.b(this.f9397l, f10);
        this.f9397l = f10;
    }
}
