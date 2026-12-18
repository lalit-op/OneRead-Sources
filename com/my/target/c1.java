package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;

/* JADX INFO: loaded from: classes2.dex */
public class c1 implements t, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, TextureView.SurfaceTextureListener, MediaPlayer.OnInfoListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w7 f8840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f8841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MediaPlayer f8842c;
    public t.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f8843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f8845g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8846h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f8847i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u f8848j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Uri f8849k;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f8850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c1 f8851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public t.a f8852c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f8853e;

        public a(int i10) {
            this.f8850a = i10;
        }

        public void a(c1 c1Var) {
            this.f8851b = c1Var;
        }

        public void a(t.a aVar) {
            this.f8852c = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c1 c1Var = this.f8851b;
            if (c1Var == null) {
                return;
            }
            float fQ = c1Var.q() / 1000.0f;
            float fP = this.f8851b.p();
            if (this.f8853e == fQ) {
                this.d++;
            } else {
                t.a aVar = this.f8852c;
                if (aVar != null) {
                    aVar.a(fQ, fP);
                }
                this.f8853e = fQ;
                if (this.d > 0) {
                    this.d = 0;
                }
            }
            if (this.d > this.f8850a) {
                t.a aVar2 = this.f8852c;
                if (aVar2 != null) {
                    aVar2.k();
                }
                this.d = 0;
            }
        }
    }

    public c1() {
        this(new MediaPlayer(), new a(50));
    }

    public c1(MediaPlayer mediaPlayer, a aVar) {
        this.f8840a = w7.a(200);
        this.f8844f = 0;
        this.f8845g = 1.0f;
        this.f8847i = 0L;
        this.f8842c = mediaPlayer;
        this.f8841b = aVar;
        aVar.a(this);
    }

    public static t c() {
        return new c1();
    }

    @Override // com.my.target.t
    public void a() {
        if (this.f8844f == 2) {
            this.f8840a.a(this.f8841b);
            try {
                this.f8842c.start();
            } catch (Throwable unused) {
                c9.a("DefaultVideoPlayer: Media player's start method called in wrong state");
            }
            int i10 = this.f8846h;
            if (i10 > 0) {
                try {
                    this.f8842c.seekTo(i10);
                } catch (Throwable unused2) {
                    c9.a("DefaultVideoPlayer: Media player's seek to method called in wrong state");
                }
                this.f8846h = 0;
            }
            this.f8844f = 1;
            t.a aVar = this.d;
            if (aVar != null) {
                aVar.i();
            }
        }
    }

    @Override // com.my.target.t
    public void a(long j10) {
        this.f8847i = j10;
        if (g()) {
            try {
                this.f8842c.seekTo((int) j10);
                this.f8847i = 0L;
            } catch (Throwable th2) {
                a.j.n(th2, new StringBuilder("DefaultVideoPlayer: media player's seek to method called in wrong state, "));
            }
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
        this.f8841b.a(aVar);
    }

    @Override // com.my.target.t
    @SuppressLint({"Recycle"})
    public void a(u uVar) {
        d();
        if (!(uVar instanceof u)) {
            this.f8848j = null;
            a((Surface) null);
            return;
        }
        this.f8848j = uVar;
        TextureView textureView = uVar.getTextureView();
        if (textureView.getSurfaceTextureListener() != null) {
            Log.w("DefaultVideoPlayer", "Replacing existing SurfaceTextureListener");
        }
        textureView.setSurfaceTextureListener(this);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        a(surfaceTexture != null ? new Surface(surfaceTexture) : null);
    }

    @Override // com.my.target.t
    public void b() {
        if (this.f8844f == 1) {
            this.f8840a.b(this.f8841b);
            try {
                this.f8846h = this.f8842c.getCurrentPosition();
                this.f8842c.pause();
            } catch (Throwable th2) {
                a.j.n(th2, new StringBuilder("DefaultVideoPlayer: Media player's pause or get current position method called in wrong state, "));
            }
            this.f8844f = 2;
            t.a aVar = this.d;
            if (aVar != null) {
                aVar.f();
            }
        }
    }

    public final void d() {
        u uVar = this.f8848j;
        TextureView textureView = uVar != null ? uVar.getTextureView() : null;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this) {
                Log.w("DefaultVideoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                textureView.setSurfaceTextureListener(null);
            }
        }
    }

    @Override // com.my.target.t
    public void destroy() {
        this.d = null;
        this.f8844f = 5;
        this.f8840a.b(this.f8841b);
        d();
        if (g()) {
            try {
                this.f8842c.stop();
            } catch (Throwable th2) {
                a.j.n(th2, new StringBuilder("DefaultVideoPlayer: Media player's stop method called in wrong state, "));
            }
        }
        try {
            this.f8842c.release();
        } catch (Throwable th3) {
            a.j.n(th3, new StringBuilder("DefaultVideoPlayer: Media player's release method called in wrong state, "));
        }
        this.f8848j = null;
    }

    @Override // com.my.target.t
    public void e() {
        this.f8840a.b(this.f8841b);
        try {
            this.f8842c.stop();
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("DefaultVideoPlayer: Media player's stop method called in wrong state, "));
        }
        t.a aVar = this.d;
        if (aVar != null) {
            aVar.j();
        }
        this.f8844f = 3;
    }

    @Override // com.my.target.t
    public boolean f() {
        return this.f8844f == 1;
    }

    public final boolean g() {
        int i10 = this.f8844f;
        return i10 >= 1 && i10 <= 4;
    }

    @Override // com.my.target.t
    public void h() {
        if (this.f8845g == 1.0f) {
            setVolume(0.0f);
        } else {
            setVolume(1.0f);
        }
    }

    @Override // com.my.target.t
    public boolean i() {
        return this.f8844f == 2;
    }

    @Override // com.my.target.t
    public boolean j() {
        int i10 = this.f8844f;
        return i10 >= 1 && i10 < 3;
    }

    @Override // com.my.target.t
    public void k() {
        try {
            this.f8842c.start();
            this.f8844f = 1;
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("DefaultVideoPlayer: Media player's start method called in wrong state, "));
        }
        a(0L);
    }

    @Override // com.my.target.t
    public boolean l() {
        return this.f8845g == 0.0f;
    }

    @Override // com.my.target.t
    public void m() {
        setVolume(1.0f);
    }

    @Override // com.my.target.t
    public Uri n() {
        return this.f8849k;
    }

    @Override // com.my.target.t
    public void o() {
        setVolume(0.2f);
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        t.a aVar;
        float fP = p();
        this.f8844f = 4;
        if (fP > 0.0f && (aVar = this.d) != null) {
            aVar.a(fP, fP);
        }
        t.a aVar2 = this.d;
        if (aVar2 != null) {
            aVar2.onVideoCompleted();
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
        String str;
        this.f8840a.b(this.f8841b);
        d();
        a((Surface) null);
        String str2 = i10 == 100 ? "Server died" : "Unknown error";
        if (i11 == -1004) {
            str = "IO error";
        } else if (i11 == -1007) {
            str = "Malformed error";
        } else if (i11 == -1010) {
            str = "Unsupported error";
        } else if (i11 == -110) {
            str = "Timed out error";
        } else {
            str = i11 == Integer.MIN_VALUE ? "Low-level system error" : "Unknown";
        }
        String str3 = str2 + " (reason: " + str + ")";
        c9.a("DefaultVideoPlayer: Video error - " + str3);
        t.a aVar = this.d;
        if (aVar != null) {
            aVar.a(str3);
        }
        if (this.f8844f > 0) {
            try {
                this.f8842c.reset();
            } catch (Throwable th2) {
                a.j.n(th2, new StringBuilder("DefaultVideoPlayer: Media player's reset method called in wrong state, "));
            }
        }
        this.f8844f = 0;
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i10, int i11) {
        if (i10 != 3) {
            return false;
        }
        t.a aVar = this.d;
        if (aVar == null) {
            return true;
        }
        aVar.o();
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        try {
            float f10 = this.f8845g;
            mediaPlayer.setVolume(f10, f10);
            this.f8844f = 1;
            mediaPlayer.start();
            long j10 = this.f8847i;
            if (j10 > 0) {
                a(j10);
            }
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("DefaultVideoPlayer: Media player's start method called in wrong state, "));
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        a(new Surface(surfaceTexture));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        a((Surface) null);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // com.my.target.t
    public float p() {
        if (!g()) {
            return 0.0f;
        }
        try {
            return this.f8842c.getDuration() / 1000.0f;
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("DefaultVideoPlayer: Media player's get duration method called in wrong state, "));
            return 0.0f;
        }
    }

    @Override // com.my.target.t
    public long q() {
        if (!g() || this.f8844f == 3) {
            return 0L;
        }
        try {
            return this.f8842c.getCurrentPosition();
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("DefaultVideoPlayer: media player's get current position method called in wrong state, "));
            return 0L;
        }
    }

    @Override // com.my.target.t
    public void r() {
        setVolume(0.0f);
    }

    @Override // com.my.target.t
    public void setVolume(float f10) {
        this.f8845g = f10;
        if (g()) {
            try {
                this.f8842c.setVolume(f10, f10);
            } catch (Throwable th2) {
                a.j.n(th2, new StringBuilder("DefaultVideoPlayer: Media player's set volume method called in wrong state, "));
            }
        }
        t.a aVar = this.d;
        if (aVar != null) {
            aVar.a(f10);
        }
    }

    @Override // com.my.target.t
    @SuppressLint({"Recycle"})
    public void a(Uri uri, Context context) {
        this.f8849k = uri;
        c9.a("DefaultVideoPlayer: Play video in Android MediaPlayer - " + uri);
        if (this.f8844f != 0) {
            try {
                this.f8842c.reset();
            } catch (Throwable unused) {
                c9.a("DefaultVideoPlayer: Media player's reset method called in wrong state");
            }
            this.f8844f = 0;
        }
        this.f8842c.setOnCompletionListener(this);
        this.f8842c.setOnErrorListener(this);
        this.f8842c.setOnPreparedListener(this);
        this.f8842c.setOnInfoListener(this);
        try {
            this.f8842c.setDataSource(context, uri);
            t.a aVar = this.d;
            if (aVar != null) {
                aVar.g();
            }
            try {
                this.f8842c.prepareAsync();
            } catch (Throwable th2) {
                a.j.n(th2, new StringBuilder("DefaultVideoPlayer: Media player's prepare async method called in wrong state, "));
            }
            this.f8840a.a(this.f8841b);
        } catch (Throwable th3) {
            if (this.d != null) {
                this.d.a("DefaultVideoPlayer data source error: " + th3.getMessage());
            }
            a.j.n(th3, new StringBuilder("DefaultVideoPlayer: Unable to parse video source, "));
            this.f8844f = 5;
            th3.printStackTrace();
        }
    }

    public final void a(Surface surface) {
        try {
            this.f8842c.setSurface(surface);
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("DefaultVideoPlayer: Media player's set surface method called in wrong state, "));
        }
        Surface surface2 = this.f8843e;
        if (surface2 != null && surface2 != surface) {
            surface2.release();
        }
        this.f8843e = surface;
    }
}
