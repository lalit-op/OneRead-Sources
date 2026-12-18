package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* JADX INFO: loaded from: classes.dex */
public final class k extends j {
    public final SeekBar d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f2446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f2447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f2448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2450i;

    public k(SeekBar seekBar) {
        super(seekBar);
        this.f2447f = null;
        this.f2448g = null;
        this.f2449h = false;
        this.f2450i = false;
        this.d = seekBar;
    }

    @Override // androidx.appcompat.widget.j
    public final void a(AttributeSet attributeSet, int i10) {
        super.a(attributeSet, i10);
        SeekBar seekBar = this.d;
        Context context = seekBar.getContext();
        int[] iArr = a0.b.f95h;
        a1 a1VarM = a1.m(context, attributeSet, iArr, i10);
        n4.n.l(seekBar, seekBar.getContext(), iArr, attributeSet, a1VarM.f2224b, i10);
        Drawable drawableF = a1VarM.f(0);
        if (drawableF != null) {
            seekBar.setThumb(drawableF);
        }
        Drawable drawableE = a1VarM.e(1);
        Drawable drawable = this.f2446e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f2446e = drawableE;
        if (drawableE != null) {
            drawableE.setCallback(seekBar);
            h4.a.c(drawableE, n4.n.d.d(seekBar));
            if (drawableE.isStateful()) {
                drawableE.setState(seekBar.getDrawableState());
            }
            c();
        }
        seekBar.invalidate();
        if (a1VarM.l(3)) {
            this.f2448g = g0.d(a1VarM.h(3, -1), this.f2448g);
            this.f2450i = true;
        }
        if (a1VarM.l(2)) {
            this.f2447f = a1VarM.b(2);
            this.f2449h = true;
        }
        a1VarM.n();
        c();
    }

    public final void c() {
        Drawable drawable = this.f2446e;
        if (drawable != null) {
            if (this.f2449h || this.f2450i) {
                Drawable drawableG = h4.a.g(drawable.mutate());
                this.f2446e = drawableG;
                if (this.f2449h) {
                    drawableG.setTintList(this.f2447f);
                }
                if (this.f2450i) {
                    this.f2446e.setTintMode(this.f2448g);
                }
                if (this.f2446e.isStateful()) {
                    this.f2446e.setState(this.d.getDrawableState());
                }
            }
        }
    }

    public final void d(Canvas canvas) {
        if (this.f2446e != null) {
            SeekBar seekBar = this.d;
            int max = seekBar.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f2446e.getIntrinsicWidth();
                int intrinsicHeight = this.f2446e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f2446e.setBounds(-i10, -i11, i10, i11);
                float width = ((seekBar.getWidth() - seekBar.getPaddingLeft()) - seekBar.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(seekBar.getPaddingLeft(), seekBar.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f2446e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
