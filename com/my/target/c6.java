package com.my.target;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import com.my.target.nativeads.views.MediaAdView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class c6 implements t.a, k.a, i9.e, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o6 f8873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k4<VideoData> f8874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final VideoData f8875c;
    public final AudioManager.OnAudioFocusChangeListener d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n5 f8876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o9 f8877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y6 f8878g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference<MediaAdView> f8879h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WeakReference<k> f8880i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public WeakReference<i9> f8881j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public t f8882k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8883l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f8884m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8885n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8886o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f8887p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8888q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Uri f8889r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View.OnClickListener f8890s;
    public WeakReference<Context> t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b f8891u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f8892v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f8893w;
    public boolean x;

    public final class a implements AudioManager.OnAudioFocusChangeListener {
        public a() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i10) {
            if (i10 == -3) {
                c6.this.s();
                return;
            }
            if (i10 == -2 || i10 == -1) {
                c6.this.w();
                c9.a("NativeAdVideoController$AfChangeListener: Audiofocus loss, pausing");
            } else if ((i10 == 1 || i10 == 2 || i10 == 4) && c6.this.f8885n) {
                c9.a("NativeAdVideoController$AfChangeListener: Audiofocus gain, unmuting");
                c6.this.d(false);
            }
        }
    }

    public interface b {
        void a();

        void c();

        void d();

        void e();
    }

    public c6(n5 n5Var, k4<VideoData> k4Var, VideoData videoData, o6 o6Var) {
        this.f8874b = k4Var;
        this.f8876e = n5Var;
        this.f8873a = o6Var;
        this.f8875c = videoData;
        this.f8884m = k4Var.isAutoPlay();
        this.f8887p = k4Var.isAutoMute();
        this.f8877f = o9.a(k4Var.getStatHolder());
        this.f8878g = o6Var.a(k4Var);
        String data = videoData.getData();
        this.f8889r = Uri.parse(data == null ? videoData.getUrl() : data);
    }

    @Override // com.my.target.i9.e
    public void a() {
        WeakReference<k> weakReference = this.f8880i;
        k kVar = weakReference == null ? null : weakReference.get();
        if (kVar == null || !kVar.isShowing()) {
            return;
        }
        kVar.dismiss();
    }

    @Override // com.my.target.t.a
    public void a(float f10) {
        i9 i9Var;
        WeakReference<i9> weakReference = this.f8881j;
        if (weakReference == null || (i9Var = weakReference.get()) == null) {
            return;
        }
        i9Var.a(f10 <= 0.0f);
    }

    @Override // com.my.target.t.a
    public void a(float f10, float f11) {
        i9 i9Var;
        o();
        this.f8877f.a(f10, f11);
        this.f8878g.a(f10, f11);
        if (!this.f8886o) {
            b bVar = this.f8891u;
            if (bVar != null) {
                bVar.e();
            }
            this.f8886o = true;
        }
        float duration = this.f8874b.getDuration();
        WeakReference<i9> weakReference = this.f8881j;
        if (weakReference != null && (i9Var = weakReference.get()) != null) {
            i9Var.a(f10, duration);
        }
        int iA = k1.a(f10, duration);
        if (iA == 1) {
            a(duration, duration);
            return;
        }
        if (this.f8882k == null) {
            return;
        }
        if (k1.a(f10, 0.0f) == 1) {
            this.f8892v = this.f8882k.q();
        }
        if (iA == -1) {
            return;
        }
        if (this.x) {
            this.f8882k.k();
            return;
        }
        j();
        this.f8888q = 3;
        this.f8882k.e();
        this.f8884m = false;
        b bVar2 = this.f8891u;
        if (bVar2 != null) {
            bVar2.d();
        }
        this.f8878g.c();
    }

    public final void a(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager != null) {
            audioManager.abandonAudioFocus(this.d);
        }
    }

    public void a(View.OnClickListener onClickListener) {
        this.f8890s = onClickListener;
    }

    @Override // com.my.target.i9.e
    public void a(View view) {
        if (this.f8888q == 1) {
            t tVar = this.f8882k;
            if (tVar != null) {
                tVar.b();
            }
            f();
        }
        View.OnClickListener onClickListener = this.f8890s;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void a(b bVar) {
        this.f8891u = bVar;
    }

    @Override // com.my.target.k.a
    public void a(k kVar, FrameLayout frameLayout) {
        a(kVar, frameLayout, new i9(frameLayout.getContext()));
    }

    public void a(k kVar, FrameLayout frameLayout, i9 i9Var) {
        this.f8888q = 4;
        this.f8880i = new WeakReference<>(kVar);
        i9Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        frameLayout.addView(i9Var);
        this.f8881j = new WeakReference<>(i9Var);
        i9Var.a(this.f8876e, this.f8875c);
        i9Var.setVideoDialogViewListener(this);
        i9Var.a(this.f8887p);
        this.f8878g.a(true);
        a(i9Var.getAdVideoView(), this.f8887p);
    }

    public void a(MediaAdView mediaAdView, Context context) {
        u uVar;
        WeakReference<Context> weakReference;
        c9.a("NativeAdVideoController: Register video ad with view " + mediaAdView);
        if (this.f8885n) {
            return;
        }
        WeakReference<MediaAdView> weakReference2 = this.f8879h;
        if (weakReference2 != null && weakReference2.get() == mediaAdView && (weakReference = this.t) != null && weakReference.get() == context && (mediaAdView.getChildAt(1) instanceof u)) {
            uVar = (u) mediaAdView.getChildAt(1);
        } else {
            y();
            this.f8878g.a(context);
            this.f8879h = new WeakReference<>(mediaAdView);
            this.t = new WeakReference<>(context);
            u uVar2 = new u(mediaAdView.getContext().getApplicationContext());
            mediaAdView.addView(uVar2, 1);
            uVar = uVar2;
        }
        uVar.setAdVideoViewListener(this);
        this.f8877f.a(uVar);
        if (this.f8884m) {
            g();
        } else {
            j();
        }
    }

    public final void a(u uVar, boolean z10) {
        if (this.f8882k == null) {
            t tVarA = this.f8873a.a();
            this.f8882k = tVarA;
            tVarA.a(this);
        }
        d(z10);
        this.f8882k.a(uVar);
        uVar.a(this.f8875c.getWidth(), this.f8875c.getHeight());
        if (this.f8882k.f()) {
            o();
            return;
        }
        this.f8882k.a(this.f8889r, uVar.getContext());
        long j10 = this.f8892v;
        if (j10 > 0) {
            this.f8882k.a(j10);
        }
    }

    @Override // com.my.target.t.a
    public void a(String str) {
        this.f8878g.f();
        VideoData videoData = (VideoData) this.f8874b.getMediaData();
        if (videoData == null || !this.f8889r.toString().equals(videoData.getData())) {
            b bVar = this.f8891u;
            if (bVar != null) {
                bVar.c();
                return;
            }
            return;
        }
        c9.a("NativeAdVideoController: Try to play video stream from URL");
        this.f8889r = Uri.parse(videoData.getUrl());
        WeakReference<Context> weakReference = this.t;
        Context context = weakReference != null ? weakReference.get() : null;
        t tVar = this.f8882k;
        if (tVar == null || context == null) {
            return;
        }
        tVar.a(this.f8889r, context);
    }

    public void a(boolean z10) {
        this.x = z10;
    }

    public final void b(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager != null) {
            audioManager.requestAudioFocus(this.d, 3, 2);
        }
    }

    public void b(View view) {
        WeakReference<Context> weakReference = this.t;
        Context context = weakReference != null ? weakReference.get() : null;
        if (context == null) {
            context = view.getContext();
        }
        b(context);
        if (this.f8893w) {
            return;
        }
        if (this.f8888q == 1) {
            this.f8888q = 4;
        }
        try {
            k.a(this, context).show();
            this.f8885n = true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            c9.b("Unable to start video dialog! Check myTarget MediaAdView, maybe it was created with non-Activity context");
            q();
        }
    }

    @Override // com.my.target.k.a
    public void b(boolean z10) {
        t tVar = this.f8882k;
        if (tVar == null || z10) {
            return;
        }
        this.f8892v = tVar.q();
        r();
        f();
    }

    public void c(boolean z10) {
        this.f8893w = z10;
    }

    @Override // com.my.target.i9.e
    public void d() {
        t tVar = this.f8882k;
        if (tVar == null) {
            this.f8887p = !this.f8887p;
            return;
        }
        if (tVar.l()) {
            this.f8882k.m();
            this.f8878g.b(true);
            this.f8887p = false;
        } else {
            this.f8882k.r();
            this.f8878g.b(false);
            this.f8887p = true;
        }
    }

    public void d(boolean z10) {
        t tVar = this.f8882k;
        if (tVar == null) {
            return;
        }
        if (z10) {
            tVar.r();
        } else {
            tVar.m();
        }
    }

    @Override // com.my.target.i9.e
    public void e() {
        i9 i9Var;
        x();
        WeakReference<i9> weakReference = this.f8881j;
        if (weakReference != null && (i9Var = weakReference.get()) != null) {
            i9Var.g();
        }
        b bVar = this.f8891u;
        if (bVar != null) {
            bVar.e();
        }
    }

    @Override // com.my.target.t.a
    public void f() {
        Context context;
        MediaAdView mediaAdViewT = t();
        if (mediaAdViewT != null) {
            context = mediaAdViewT.getContext();
            if (!this.f8893w) {
                mediaAdViewT.getPlayButtonView().setVisibility(0);
            }
            mediaAdViewT.getProgressBarView().setVisibility(8);
        } else {
            context = null;
        }
        w();
        if (mediaAdViewT != null) {
            a(context);
        }
        b bVar = this.f8891u;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // com.my.target.t.a
    public void g() {
        WeakReference<i9> weakReference;
        i9 i9Var;
        this.f8888q = 4;
        MediaAdView mediaAdViewT = t();
        if (mediaAdViewT != null) {
            if (!this.f8893w) {
                mediaAdViewT.getProgressBarView().setVisibility(0);
            }
            mediaAdViewT.getPlayButtonView().setVisibility(8);
        }
        if (!this.f8885n || (weakReference = this.f8881j) == null || (i9Var = weakReference.get()) == null) {
            return;
        }
        i9Var.d();
    }

    @Override // com.my.target.i9.e
    public void h() {
        if (this.f8888q != 1) {
            return;
        }
        w();
        this.f8888q = 2;
        WeakReference<k> weakReference = this.f8880i;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f8878g.e();
    }

    @Override // com.my.target.t.a
    public void i() {
    }

    @Override // com.my.target.t.a
    public void j() {
        Context context;
        WeakReference<i9> weakReference;
        i9 i9Var;
        this.f8886o = false;
        this.f8892v = 0L;
        MediaAdView mediaAdViewT = t();
        if (mediaAdViewT != null) {
            ImageView imageView = mediaAdViewT.getImageView();
            ImageData image = this.f8874b.getImage();
            if (image != null) {
                imageView.setImageBitmap(image.getBitmap());
            }
            imageView.setVisibility(0);
            if (!this.f8893w) {
                mediaAdViewT.getPlayButtonView().setVisibility(0);
            }
            mediaAdViewT.getProgressBarView().setVisibility(8);
            context = mediaAdViewT.getContext();
        } else {
            context = null;
        }
        if (this.f8885n && (weakReference = this.f8881j) != null && (i9Var = weakReference.get()) != null) {
            i9Var.h();
            context = i9Var.getContext();
        }
        if (context != null) {
            a(context);
        }
    }

    @Override // com.my.target.t.a
    public void k() {
        this.f8878g.g();
        b bVar = this.f8891u;
        if (bVar != null) {
            bVar.c();
        }
    }

    @Override // com.my.target.i9.e
    public void m() {
        WeakReference<k> weakReference = this.f8880i;
        if (weakReference != null && weakReference.get() != null) {
            x();
            this.f8878g.h();
        }
        b bVar = this.f8891u;
        if (bVar != null) {
            bVar.e();
        }
    }

    @Override // com.my.target.t.a
    public void o() {
        WeakReference<i9> weakReference;
        i9 i9Var;
        if (this.f8888q == 1) {
            return;
        }
        this.f8888q = 1;
        MediaAdView mediaAdViewT = t();
        if (mediaAdViewT != null) {
            mediaAdViewT.getProgressBarView().setVisibility(8);
            mediaAdViewT.getPlayButtonView().setVisibility(8);
        }
        if (!this.f8885n || (weakReference = this.f8881j) == null || (i9Var = weakReference.get()) == null) {
            return;
        }
        if (this.f8882k != null) {
            u adVideoView = i9Var.getAdVideoView();
            adVideoView.a(this.f8875c.getWidth(), this.f8875c.getHeight());
            this.f8882k.a(adVideoView);
        }
        i9Var.f();
    }

    @Override // com.my.target.t.a
    public void onVideoCompleted() {
        MediaAdView mediaAdViewT = t();
        if (mediaAdViewT != null) {
            mediaAdViewT.getProgressBarView().setVisibility(8);
            if (!this.f8893w) {
                mediaAdViewT.getPlayButtonView().setVisibility(0);
            }
        }
        this.f8892v = 0L;
    }

    @Override // com.my.target.u.a
    public void p() {
        c9.a("NativeAdVideoController: Native Ad Views without hardware acceleration is not currently supported");
        b bVar = this.f8891u;
        if (bVar != null) {
            bVar.c();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058 A[PHI: r3
  0x0058: PHI (r3v2 android.view.View) = (r3v1 android.view.View), (r3v4 android.view.View) binds: [B:21:0x0056, B:14:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.my.target.k.a
    public void q() {
        View childAt;
        c9.a("NativeAdVideoController: Dismiss dialog");
        this.f8880i = null;
        this.f8885n = false;
        d(true);
        MediaAdView mediaAdViewT = t();
        if (mediaAdViewT == null) {
            return;
        }
        a(mediaAdViewT.getContext());
        int i10 = this.f8888q;
        if (i10 == 1) {
            this.f8888q = 4;
            o();
            if (this.f8874b.isAutoPlay()) {
                this.f8884m = true;
            }
            childAt = mediaAdViewT.getChildAt(1);
            if (childAt instanceof u) {
                a((u) childAt, true);
            }
        } else if (i10 == 2 || i10 == 3) {
            this.f8884m = false;
            j();
        } else if (i10 != 4) {
            this.f8884m = false;
        } else {
            this.f8884m = true;
            g();
            childAt = mediaAdViewT.getChildAt(1);
            if (childAt instanceof u) {
                a((u) childAt, true);
            }
        }
        this.f8878g.a(false);
        this.f8881j = null;
    }

    public final void r() {
        t tVar = this.f8882k;
        if (tVar == null) {
            return;
        }
        tVar.a((t.a) null);
        this.f8882k.destroy();
        this.f8882k = null;
    }

    public void s() {
        t tVar = this.f8882k;
        if (tVar == null || this.f8887p) {
            return;
        }
        tVar.o();
    }

    public final MediaAdView t() {
        WeakReference<MediaAdView> weakReference = this.f8879h;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public void u() {
        t tVar;
        if (!this.f8883l || this.f8885n) {
            return;
        }
        this.f8883l = false;
        if (this.f8888q == 1 && (tVar = this.f8882k) != null) {
            tVar.b();
            this.f8888q = 2;
        }
        t tVar2 = this.f8882k;
        if (tVar2 != null) {
            tVar2.a((t.a) null);
            this.f8882k.a((u) null);
        }
    }

    public void v() {
        MediaAdView mediaAdViewT = t();
        if (mediaAdViewT == null) {
            c9.a("NativeAdVideoController: Trying to play video in unregistered view");
            r();
            return;
        }
        if (mediaAdViewT.getWindowVisibility() != 0) {
            if (this.f8888q != 1) {
                r();
                return;
            }
            t tVar = this.f8882k;
            if (tVar != null) {
                this.f8892v = tVar.q();
            }
            r();
            this.f8888q = 4;
            this.f8883l = false;
            g();
            return;
        }
        if (this.f8883l) {
            return;
        }
        WeakReference<Context> weakReference = this.t;
        Context context = weakReference != null ? weakReference.get() : null;
        if (context != null) {
            a(mediaAdViewT, context);
        }
        this.f8883l = true;
        u uVar = mediaAdViewT.getChildAt(1) instanceof u ? (u) mediaAdViewT.getChildAt(1) : null;
        if (uVar == null) {
            r();
            return;
        }
        t tVar2 = this.f8882k;
        if (tVar2 != null && !this.f8889r.equals(tVar2.n())) {
            r();
        }
        if (!this.f8884m) {
            if (!this.f8893w) {
                mediaAdViewT.getPlayButtonView().setVisibility(0);
            }
            mediaAdViewT.getProgressBarView().setVisibility(8);
        }
        if (!this.f8884m || this.f8885n) {
            return;
        }
        t tVar3 = this.f8882k;
        if (tVar3 == null || !tVar3.i()) {
            a(uVar, true);
        } else {
            this.f8882k.a(uVar);
            uVar.a(this.f8875c.getWidth(), this.f8875c.getHeight());
            this.f8882k.a(this);
            this.f8882k.a();
        }
        d(true);
    }

    public void w() {
        WeakReference<i9> weakReference;
        if (!this.f8885n || (weakReference = this.f8881j) == null) {
            return;
        }
        this.f8888q = 2;
        i9 i9Var = weakReference.get();
        if (i9Var == null) {
            return;
        }
        t tVar = this.f8882k;
        if (tVar != null) {
            tVar.b();
        }
        i9Var.e();
    }

    public final void x() {
        WeakReference<i9> weakReference;
        u adVideoView;
        WeakReference<i9> weakReference2;
        t tVar = this.f8882k;
        if (tVar != null && tVar.i()) {
            MediaAdView mediaAdViewT = t();
            if (mediaAdViewT == null) {
                c9.a("NativeAdVideoController: Trying to play video in unregistered view");
                r();
                return;
            }
            if (!this.f8885n || (weakReference2 = this.f8881j) == null) {
                adVideoView = mediaAdViewT.getChildAt(1) instanceof u ? (u) mediaAdViewT.getChildAt(1) : null;
            } else {
                adVideoView = weakReference2.get().getAdVideoView();
            }
            if (adVideoView == null) {
                r();
                return;
            } else {
                adVideoView.a(this.f8875c.getWidth(), this.f8875c.getHeight());
                this.f8882k.a(adVideoView);
                this.f8882k.a();
            }
        } else if (this.f8885n && (weakReference = this.f8881j) != null) {
            a(weakReference.get().getAdVideoView(), this.f8887p);
        }
        g();
    }

    public void y() {
        MediaAdView mediaAdView;
        u();
        this.f8877f.a((View) null);
        this.f8878g.a((Context) null);
        r();
        WeakReference<MediaAdView> weakReference = this.f8879h;
        if (weakReference == null || (mediaAdView = weakReference.get()) == null || !(mediaAdView.getChildAt(1) instanceof u)) {
            return;
        }
        mediaAdView.removeViewAt(1);
    }
}
