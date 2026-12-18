package com.google.android.material.snackbar;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import qc.k;
import sc.c;
import wc.b;

/* JADX INFO: loaded from: classes2.dex */
public class BaseTransientBottomBar$SnackbarBaseLayout extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f7948f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7951c;
    public ColorStateList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f7952e;

    public static class a implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    public BaseTransientBottomBar$SnackbarBaseLayout(Context context, AttributeSet attributeSet) {
        Drawable drawableG;
        super(zc.a.a(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, a0.a.L);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.h.s(this, dimensionPixelSize);
        }
        this.f7949a = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f7950b = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(c.a(context2, typedArrayObtainStyledAttributes, 4));
        setBackgroundTintMode(k.f(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f7951c = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(f7948f);
        setFocusable(true);
        if (getBackground() == null) {
            float dimension = getResources().getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(rb.a.O(rb.a.A(R.attr.colorSurface, this), getBackgroundOverlayColorAlpha(), rb.a.A(R.attr.colorOnSurface, this)));
            if (this.d != null) {
                drawableG = h4.a.g(gradientDrawable);
                drawableG.setTintList(this.d);
            } else {
                drawableG = h4.a.g(gradientDrawable);
            }
            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
            n.c.q(this, drawableG);
        }
    }

    public float getActionTextColorAlpha() {
        return this.f7951c;
    }

    public int getAnimationMode() {
        return this.f7949a;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f7950b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.g.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
    }

    public void setAnimationMode(int i10) {
        this.f7949a = i10;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.d != null) {
            drawable = h4.a.g(drawable.mutate());
            drawable.setTintList(this.d);
            drawable.setTintMode(this.f7952e);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.d = colorStateList;
        if (getBackground() != null) {
            Drawable drawableG = h4.a.g(getBackground().mutate());
            drawableG.setTintList(colorStateList);
            drawableG.setTintMode(this.f7952e);
            if (drawableG != getBackground()) {
                super.setBackgroundDrawable(drawableG);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f7952e = mode;
        if (getBackground() != null) {
            Drawable drawableG = h4.a.g(getBackground().mutate());
            drawableG.setTintMode(mode);
            if (drawableG != getBackground()) {
                super.setBackgroundDrawable(drawableG);
            }
        }
    }

    public void setOnAttachStateChangeListener(b bVar) {
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f7948f);
        super.setOnClickListener(onClickListener);
    }

    public void setOnLayoutChangeListener(wc.c cVar) {
    }
}
