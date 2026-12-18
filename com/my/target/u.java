package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextureView f9905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SurfaceView f9906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9907c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f9908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9909f;

    public interface a {
        void p();
    }

    public u(Context context) {
        super(context);
        this.f9905a = new TextureView(context);
        a();
    }

    public final void a() {
        View view;
        d9.b(this.f9905a, "ad_video");
        if (getChildAt(0) != null) {
            removeViewAt(0);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        if (this.f9909f == 0) {
            view = this.f9905a;
        } else {
            if (this.f9906b == null) {
                this.f9906b = new SurfaceView(getContext());
            }
            view = this.f9906b;
        }
        addView(view, layoutParams);
    }

    public void a(int i10, int i11) {
        this.f9907c = i10;
        this.d = i11;
        requestLayout();
        invalidate();
    }

    public Bitmap getScreenShot() {
        if (this.f9909f == 1) {
            return null;
        }
        try {
            return this.f9905a.getBitmap(getWidth(), getHeight());
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    public TextureView getTextureView() {
        return this.f9905a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        a aVar;
        super.onAttachedToWindow();
        if (d9.a(this) || (aVar = this.f9908e) == null) {
            return;
        }
        aVar.p();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int i13 = this.f9907c;
        if (i13 <= 0 || (i12 = this.d) <= 0) {
            super.onMeasure(i10, i11);
            return;
        }
        float f10 = i13 / i12;
        if (mode == 0 && mode2 == 0) {
            size = i13;
            size2 = i12;
        } else {
            if (mode == 0) {
                size = (int) (size2 * f10);
            } else if (mode2 == 0) {
                size2 = (int) (size / f10);
            } else if (k1.a(f10, 1.0f) != -1) {
                i13 = size;
                i12 = size2;
                size2 = (int) (size / f10);
            } else {
                i13 = size;
                i12 = size2;
                size = (int) (size2 * f10);
            }
            i13 = size;
            i12 = size2;
        }
        this.f9905a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        SurfaceView surfaceView = this.f9906b;
        if (surfaceView != null) {
            surfaceView.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(i13, i12);
    }

    public void setAdVideoViewListener(a aVar) {
        this.f9908e = aVar;
    }

    public void setExoPlayer(com.google.android.exoplayer2.o oVar) {
        if (oVar == null) {
            return;
        }
        int i10 = this.f9909f;
        if (i10 == 0) {
            com.google.android.exoplayer2.d0 d0Var = (com.google.android.exoplayer2.d0) oVar;
            d0Var.K(null);
            d0Var.L(this.f9905a);
        } else {
            if (i10 != 1) {
                return;
            }
            com.google.android.exoplayer2.d0 d0Var2 = (com.google.android.exoplayer2.d0) oVar;
            d0Var2.L(null);
            d0Var2.K(this.f9906b);
        }
    }

    public void setViewMode(int i10) {
        if (this.f9909f == i10) {
            return;
        }
        this.f9909f = i10;
        a();
    }
}
