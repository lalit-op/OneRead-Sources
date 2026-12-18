package com.my.target;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import com.my.target.common.models.VideoData;

/* JADX INFO: loaded from: classes2.dex */
public class z3 implements u3, AudioManager.OnAudioFocusChangeListener, t.a, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f10061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k4<VideoData> f10062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f10063c;
    public final o9 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y6 f10064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f10065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public u f10066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10067h;

    public interface a {
        void a(float f10, float f11);

        void c();

        void f();

        void g();

        void i();

        void k();

        void l();

        void onVideoCompleted();

        void onVolumeChanged(float f10);
    }

    public z3(k4<VideoData> k4Var, u uVar, a aVar, j7 j7Var, t tVar) {
        this.f10061a = aVar;
        this.f10066g = uVar;
        this.f10063c = tVar;
        uVar.setAdVideoViewListener(this);
        this.f10062b = k4Var;
        o9 o9VarA = o9.a(k4Var.getStatHolder());
        this.d = o9VarA;
        this.f10064e = j7Var.a(k4Var);
        o9VarA.a(uVar);
        this.f10065f = k4Var.getDuration();
        tVar.a(this);
        tVar.setVolume(k4Var.isAutoMute() ? 0.0f : 1.0f);
    }

    public static z3 a(k4<VideoData> k4Var, u uVar, a aVar, j7 j7Var, t tVar) {
        return new z3(k4Var, uVar, aVar, j7Var, tVar);
    }

    @Override // com.my.target.u3
    public void a() {
        this.f10064e.d();
        destroy();
    }

    @Override // com.my.target.t.a
    public void a(float f10) {
        this.f10061a.onVolumeChanged(f10);
    }

    @Override // com.my.target.t.a
    public void a(float f10, float f11) {
        float f12 = this.f10065f;
        if (f10 > f12) {
            a(f11, f12);
            return;
        }
        if (f10 != 0.0f) {
            this.f10061a.a(f10, f11);
            this.f10064e.a(f10, f11);
            this.d.a(f10, f11);
        }
        if (f10 == f11) {
            if (this.f10063c.f()) {
                onVideoCompleted();
            }
            this.f10063c.e();
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void b(int i10) {
        if (i10 == -2 || i10 == -1) {
            d();
            c9.a("InterstitialPromoMediaPresenterS2: Audiofocus loss, pausing");
        }
    }

    public final void a(Context context) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        if (audioManager != null) {
            audioManager.abandonAudioFocus(this);
        }
    }

    public final void a(VideoData videoData) {
        String data = videoData.getData();
        this.f10066g.a(videoData.getWidth(), videoData.getHeight());
        if (data != null) {
            this.f10067h = true;
            this.f10063c.a(Uri.parse(data), this.f10066g.getContext());
        } else {
            this.f10067h = false;
            this.f10063c.a(Uri.parse(videoData.getUrl()), this.f10066g.getContext());
        }
    }

    @Override // com.my.target.t.a
    public void a(String str) {
        c9.a("InterstitialPromoMediaPresenterS2: Video playing error - " + str);
        this.f10064e.f();
        if (this.f10067h) {
            c9.a("InterstitialPromoMediaPresenterS2: Try to play video stream from URL");
            this.f10067h = false;
            VideoData videoData = (VideoData) this.f10062b.getMediaData();
            if (videoData != null) {
                this.f10063c.a(Uri.parse(videoData.getUrl()), this.f10066g.getContext());
                return;
            }
        }
        this.f10061a.c();
        this.f10063c.e();
        this.f10063c.destroy();
    }

    public final void b(Context context) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        if (audioManager != null) {
            audioManager.requestAudioFocus(this, 3, 2);
        }
    }

    @Override // com.my.target.u3
    public void d() {
        a(this.f10066g.getContext());
        this.f10063c.b();
    }

    @Override // com.my.target.u3
    public void destroy() {
        d();
        this.f10063c.destroy();
        this.d.a();
    }

    @Override // com.my.target.u3
    public void e() {
        if (!this.f10062b.isAutoPlay()) {
            this.f10061a.l();
        } else {
            this.f10061a.g();
            q();
        }
    }

    @Override // com.my.target.t.a
    public void f() {
        this.f10061a.f();
    }

    @Override // com.my.target.t.a
    public void g() {
        this.f10061a.g();
    }

    @Override // com.my.target.u3
    public void h() {
        this.f10063c.h();
        this.f10064e.b(!this.f10063c.l());
    }

    @Override // com.my.target.t.a
    public void i() {
        this.f10061a.i();
    }

    @Override // com.my.target.t.a
    public void j() {
    }

    @Override // com.my.target.t.a
    public void k() {
        c9.a("InterstitialPromoMediaPresenterS2: Video playing timeout");
        this.f10064e.g();
        this.f10061a.c();
        this.f10063c.e();
        this.f10063c.destroy();
    }

    @Override // com.my.target.u3
    public void m() {
        if (this.f10063c.f()) {
            d();
            this.f10064e.e();
        } else if (this.f10063c.q() <= 0) {
            q();
        } else {
            r();
            this.f10064e.h();
        }
    }

    @Override // com.my.target.t.a
    public void o() {
        this.f10061a.k();
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i10) {
        boolean zIsCurrentThread;
        int i11 = 1;
        if (Build.VERSION.SDK_INT >= 23) {
            zIsCurrentThread = Looper.getMainLooper().isCurrentThread();
        } else {
            zIsCurrentThread = Thread.currentThread() == Looper.getMainLooper().getThread();
        }
        if (zIsCurrentThread) {
            b(i10);
        } else {
            z.c(new com.google.android.exoplayer2.c(this, i10, i11));
        }
    }

    @Override // com.my.target.t.a
    public void onVideoCompleted() {
        this.f10061a.onVideoCompleted();
        this.f10063c.e();
    }

    @Override // com.my.target.u.a
    public void p() {
        if (!(this.f10063c instanceof h1)) {
            a("Playback within no hardware accelerated view is available only with ExoPlayer");
            return;
        }
        this.f10066g.setViewMode(1);
        this.f10063c.a(this.f10066g);
        VideoData videoData = (VideoData) this.f10062b.getMediaData();
        if (!this.f10063c.f() || videoData == null) {
            return;
        }
        if (videoData.getData() != null) {
            this.f10067h = true;
        }
        a(videoData);
    }

    public void q() {
        VideoData videoData = (VideoData) this.f10062b.getMediaData();
        this.f10064e.c();
        if (videoData != null) {
            if (!this.f10063c.l()) {
                b(this.f10066g.getContext());
            }
            this.f10063c.a(this);
            this.f10063c.a(this.f10066g);
            a(videoData);
        }
    }

    public void r() {
        this.f10063c.a();
        if (this.f10063c.l()) {
            a(this.f10066g.getContext());
        } else if (this.f10063c.f()) {
            b(this.f10066g.getContext());
        }
    }
}
