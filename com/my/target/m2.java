package com.my.target;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.my.target.instreamads.InstreamAdPlayer;

/* JADX INFO: loaded from: classes2.dex */
public class m2 extends FrameLayout implements InstreamAdPlayer, t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f9416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InstreamAdPlayer.AdPlayerListener f9418c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t f9422h;

    public m2(Context context) {
        this(context, null);
    }

    public m2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public m2(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, new u(context));
    }

    public m2(Context context, AttributeSet attributeSet, int i10, u uVar) {
        super(context, attributeSet, i10);
        this.f9417b = true;
        this.f9416a = uVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        addView(uVar, layoutParams);
    }

    @Override // com.my.target.t.a
    public void a(float f10) {
        InstreamAdPlayer.AdPlayerListener adPlayerListener = this.f9418c;
        if (adPlayerListener != null) {
            adPlayerListener.onVolumeChanged(f10);
        }
    }

    @Override // com.my.target.t.a
    public void a(float f10, float f11) {
    }

    @Override // com.my.target.t.a
    public void a(String str) {
        InstreamAdPlayer.AdPlayerListener adPlayerListener = this.f9418c;
        if (adPlayerListener != null) {
            adPlayerListener.onAdVideoError(str);
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public void destroy() {
        t tVar = this.f9422h;
        if (tVar != null) {
            tVar.destroy();
        }
    }

    @Override // com.my.target.t.a
    public void f() {
        this.f9421g = true;
        InstreamAdPlayer.AdPlayerListener adPlayerListener = this.f9418c;
        if (adPlayerListener != null) {
            adPlayerListener.onAdVideoPaused();
        }
    }

    @Override // com.my.target.t.a
    public void g() {
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public InstreamAdPlayer.AdPlayerListener getAdPlayerListener() {
        return this.f9418c;
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public float getAdVideoDuration() {
        t tVar = this.f9422h;
        if (tVar != null) {
            return tVar.p();
        }
        return 0.0f;
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public float getAdVideoPosition() {
        t tVar = this.f9422h;
        if (tVar != null) {
            return tVar.q() / 1000.0f;
        }
        return 0.0f;
    }

    public int getPlaceholderHeight() {
        return this.f9419e;
    }

    public int getPlaceholderWidth() {
        return this.d;
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public View getView() {
        return this;
    }

    @Override // com.my.target.t.a
    public void i() {
        if (this.f9421g) {
            InstreamAdPlayer.AdPlayerListener adPlayerListener = this.f9418c;
            if (adPlayerListener != null) {
                adPlayerListener.onAdVideoResumed();
            }
            this.f9421g = false;
        }
    }

    @Override // com.my.target.t.a
    public void j() {
        InstreamAdPlayer.AdPlayerListener adPlayerListener = this.f9418c;
        if (adPlayerListener != null) {
            adPlayerListener.onAdVideoStopped();
        }
    }

    @Override // com.my.target.t.a
    public void k() {
    }

    @Override // com.my.target.t.a
    public void o() {
        InstreamAdPlayer.AdPlayerListener adPlayerListener;
        if (this.f9420f || (adPlayerListener = this.f9418c) == null) {
            return;
        }
        adPlayerListener.onAdVideoStarted();
        this.f9420f = true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0054 A[PHI: r9
  0x0054: PHI (r9v10 int) = (r9v6 int), (r9v6 int), (r9v19 int), (r9v19 int) binds: [B:43:0x0078, B:44:0x007a, B:29:0x004f, B:30:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c A[PHI: r9
  0x006c: PHI (r9v13 int) = (r9v9 int), (r9v9 int), (r9v22 int), (r9v22 int) binds: [B:36:0x0061, B:37:0x0063, B:25:0x0044, B:26:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int iRound;
        int iRound2;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode == 0) {
            mode = Integer.MIN_VALUE;
        }
        if (mode2 == 0) {
            mode2 = Integer.MIN_VALUE;
        }
        int i13 = this.f9419e;
        if (i13 == 0 || (i12 = this.d) == 0) {
            super.onMeasure(i10, i11);
            return;
        }
        float f10 = i12 / i13;
        float f11 = size2 != 0 ? size / size2 : 0.0f;
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
                if (f10 < f11) {
                    iRound2 = Math.round(size2 * f10);
                    if (size <= 0 || iRound2 <= size) {
                        size = iRound2;
                    } else {
                        size2 = Math.round(size / f10);
                    }
                } else {
                    iRound = Math.round(size / f10);
                    if (size2 <= 0 || iRound <= size2) {
                        size2 = iRound;
                    } else {
                        size = Math.round(size2 * f10);
                    }
                }
            } else if (mode == Integer.MIN_VALUE && mode2 == 1073741824) {
                iRound2 = Math.round(size2 * f10);
                if (size <= 0 || iRound2 <= size) {
                    size = iRound2;
                } else {
                    size2 = Math.round(size / f10);
                }
            } else if (mode == 1073741824 && mode2 == Integer.MIN_VALUE) {
                iRound = Math.round(size / f10);
                if (size2 <= 0 || iRound <= size2) {
                    size2 = iRound;
                } else {
                    size = Math.round(size2 * f10);
                }
            } else {
                size = 0;
                size2 = 0;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // com.my.target.t.a
    public void onVideoCompleted() {
        InstreamAdPlayer.AdPlayerListener adPlayerListener = this.f9418c;
        if (adPlayerListener != null) {
            adPlayerListener.onAdVideoCompleted();
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public void pauseAdVideo() {
        t tVar = this.f9422h;
        if (tVar != null) {
            tVar.b();
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public void playAdVideo(Uri uri, int i10, int i11) {
        this.d = i10;
        this.f9419e = i11;
        this.f9420f = false;
        if (this.f9422h == null) {
            t tVarA = n4.a(this.f9417b, getContext());
            this.f9422h = tVarA;
            tVarA.a(this);
        }
        this.f9416a.a(i10, i11);
        this.f9422h.a(uri, this.f9416a);
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public void playAdVideo(Uri uri, int i10, int i11, float f10) {
        playAdVideo(uri, i10, i11);
        t tVar = this.f9422h;
        if (tVar != null) {
            tVar.a((long) (f10 * 1000.0f));
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public void resumeAdVideo() {
        t tVar = this.f9422h;
        if (tVar != null) {
            tVar.a();
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public void setAdPlayerListener(InstreamAdPlayer.AdPlayerListener adPlayerListener) {
        this.f9418c = adPlayerListener;
    }

    public void setUseExoPlayer(boolean z10) {
        this.f9417b = z10;
    }

    public void setVideoPlayer(h1 h1Var) {
        this.f9422h = h1Var;
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public void setVolume(float f10) {
        t tVar = this.f9422h;
        if (tVar != null) {
            tVar.setVolume(f10);
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public void stopAdVideo() {
        t tVar = this.f9422h;
        if (tVar != null) {
            tVar.e();
        }
    }
}
