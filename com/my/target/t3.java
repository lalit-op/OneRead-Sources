package com.my.target;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Looper;
import com.my.target.common.models.VideoData;

/* JADX INFO: loaded from: classes2.dex */
public class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k4<VideoData> f9868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f9869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d4 f9870c;
    public final o9 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y6 f9871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a4.c f9872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a4.b f9873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9876j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f9877k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f9878l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9879m = true;

    public class a implements k7.a {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i10) {
            t3.this.a(i10);
        }

        public void a() {
            if (t3.this.f9875i) {
                t3.this.i();
                t3.this.f9871e.b(true);
                t3.this.f9875i = false;
            } else {
                t3.this.c();
                t3.this.f9871e.b(false);
                t3.this.f9875i = true;
            }
        }

        @Override // com.my.target.t.a
        public void a(float f10) {
            t3.this.f9870c.b(f10 <= 0.0f);
        }

        @Override // com.my.target.t.a
        public void a(float f10, float f11) {
            t3.this.f9870c.setTimeChanged(f10);
            t3.this.f9878l = false;
            if (!t3.this.f9877k) {
                t3.this.f9877k = true;
            }
            if (t3.this.f9876j && t3.this.f9868a.isAutoPlay() && t3.this.f9868a.getAllowCloseDelay() <= f10) {
                t3.this.f9870c.d();
            }
            if (f10 > t3.this.f9874h) {
                a(t3.this.f9874h, t3.this.f9874h);
                return;
            }
            t3.this.a(f10, f11);
            if (f10 == t3.this.f9874h) {
                onVideoCompleted();
            }
        }

        @Override // com.my.target.t.a
        public void a(String str) {
            c9.a("InterstitialMediaPresenter$MyMediaViewListener: Video playing error: " + str);
            t3.this.f9871e.f();
            if (!t3.this.f9879m) {
                t3.this.a();
                t3.this.f9873g.c();
            } else {
                c9.a("InterstitialMediaPresenter$MyMediaViewListener: Try to play video stream from URL");
                t3.this.f9879m = false;
                t3.this.f();
            }
        }

        @Override // com.my.target.k7.a
        public void b() {
            t3.this.f();
        }

        @Override // com.my.target.k7.a
        public void c() {
            t3 t3Var = t3.this;
            t3Var.a(t3Var.f9870c.getView().getContext());
            t3.this.f9871e.e();
            t3.this.f9870c.b();
        }

        @Override // com.my.target.t.a
        public void f() {
        }

        @Override // com.my.target.t.a
        public void g() {
        }

        @Override // com.my.target.t.a
        public void i() {
        }

        @Override // com.my.target.t.a
        public void j() {
        }

        @Override // com.my.target.t.a
        public void k() {
            t3.this.f9871e.g();
            t3.this.a();
            c9.a("InterstitialMediaPresenter$MyMediaViewListener: Video playing timeout");
            t3.this.f9873g.c();
        }

        @Override // com.my.target.k7.a
        public void l() {
            if (!t3.this.f9875i) {
                t3 t3Var = t3.this;
                t3Var.b(t3Var.f9870c.getView().getContext());
            }
            t3.this.f();
        }

        @Override // com.my.target.k7.a
        public void n() {
            t3.this.f9871e.h();
            t3.this.f9870c.a();
            if (t3.this.f9875i) {
                t3.this.c();
            } else {
                t3.this.i();
            }
        }

        @Override // com.my.target.t.a
        public void o() {
            if (t3.this.f9876j && t3.this.f9868a.getAllowCloseDelay() == 0.0f) {
                t3.this.f9870c.d();
            }
            t3.this.f9870c.c();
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
                t3.this.a(i10);
            } else {
                z.c(new alldocumentreader.office.viewer.filereader.viewer.wps.e(i10, i11, this));
            }
        }

        @Override // com.my.target.t.a
        public void onVideoCompleted() {
            if (t3.this.f9878l) {
                return;
            }
            t3.this.f9878l = true;
            c9.a("InterstitialMediaPresenter$MyMediaViewListener: Video playing complete");
            t3.this.h();
            t3.this.f9872f.a(t3.this.f9870c.getView().getContext());
            t3.this.f9870c.d();
            t3.this.f9870c.e();
            t3.this.f9871e.c();
        }
    }

    public t3(i7 i7Var, k4<VideoData> k4Var, d4 d4Var, a4.c cVar, a4.b bVar) {
        this.f9868a = k4Var;
        this.f9872f = cVar;
        this.f9873g = bVar;
        a aVar = new a();
        this.f9869b = aVar;
        this.f9870c = d4Var;
        d4Var.setMediaListener(aVar);
        o9 o9VarA = o9.a(k4Var.getStatHolder());
        this.d = o9VarA;
        o9VarA.a(d4Var.getPromoMediaView());
        this.f9871e = i7Var.a(k4Var);
    }

    public static t3 a(i7 i7Var, k4<VideoData> k4Var, d4 d4Var, a4.c cVar, a4.b bVar) {
        return new t3(i7Var, k4Var, d4Var, cVar, bVar);
    }

    public void a() {
        a(this.f9870c.getView().getContext());
        this.f9870c.destroy();
    }

    public final void a(float f10, float f11) {
        this.d.a(f10, f11);
        this.f9871e.a(f10, f11);
    }

    public final void a(int i10) {
        if (i10 == -3) {
            c9.a("InterstitialMediaPresenter: Audiofocus loss can duck, set volume to 0.3");
            if (this.f9875i) {
                return;
            }
            b();
            return;
        }
        if (i10 == -2 || i10 == -1) {
            e();
            c9.a("InterstitialMediaPresenter: Audiofocus loss, pausing");
        } else if (i10 == 1 || i10 == 2 || i10 == 4) {
            c9.a("InterstitialMediaPresenter: Audiofocus gain, unmuting");
            if (this.f9875i) {
                return;
            }
            i();
        }
    }

    public final void a(Context context) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        if (audioManager != null) {
            audioManager.abandonAudioFocus(this.f9869b);
        }
    }

    public void a(j3 j3Var) {
        this.f9870c.d();
        this.f9870c.a(j3Var);
    }

    public void a(k4<VideoData> k4Var, Context context) {
        VideoData videoData = (VideoData) k4Var.getMediaData();
        if (videoData != null && videoData.getData() == null) {
            this.f9879m = false;
        }
        boolean zIsAllowClose = k4Var.isAllowClose();
        this.f9876j = zIsAllowClose;
        if (zIsAllowClose && k4Var.getAllowCloseDelay() == 0.0f && k4Var.isAutoPlay()) {
            c9.a("InterstitialMediaPresenter: Banner is allowed to close");
            this.f9870c.d();
        }
        this.f9874h = k4Var.getDuration();
        boolean zIsAutoMute = k4Var.isAutoMute();
        this.f9875i = zIsAutoMute;
        if (zIsAutoMute) {
            this.f9870c.a(0);
            return;
        }
        if (k4Var.isAutoPlay()) {
            b(context);
        }
        this.f9870c.a(2);
    }

    public final void b() {
        this.f9870c.a(1);
    }

    public final void b(Context context) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        if (audioManager != null) {
            audioManager.requestAudioFocus(this.f9869b, 3, 2);
        }
    }

    public final void c() {
        a(this.f9870c.getView().getContext());
        this.f9870c.a(0);
    }

    public void d() {
        this.f9870c.a(true);
        a(this.f9870c.getView().getContext());
        if (this.f9877k) {
            this.f9871e.d();
        }
    }

    public void e() {
        this.f9870c.b();
        a(this.f9870c.getView().getContext());
        if (!this.f9870c.f() || this.f9870c.i()) {
            return;
        }
        this.f9871e.e();
    }

    public final void f() {
        this.f9870c.c(this.f9879m);
    }

    public void g() {
        a(this.f9870c.getView().getContext());
    }

    public final void h() {
        this.f9870c.d();
        a(this.f9870c.getView().getContext());
        this.f9870c.a(this.f9868a.isAllowReplay());
    }

    public final void i() {
        if (this.f9870c.f()) {
            b(this.f9870c.getView().getContext());
        }
        this.f9870c.a(2);
    }
}
