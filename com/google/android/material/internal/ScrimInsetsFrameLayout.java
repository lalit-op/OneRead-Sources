package com.google.android.material.internal;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import g4.b;
import java.util.WeakHashMap;
import n4.j;
import n4.n;
import n4.s;
import n4.x;
import qc.i;

/* JADX INFO: loaded from: classes2.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f7858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f7859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f7860c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7861e;

    public class a implements j {
        public a() {
        }

        @Override // n4.j
        public final x a(View view, x xVar) {
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            if (scrimInsetsFrameLayout.f7859b == null) {
                scrimInsetsFrameLayout.f7859b = new Rect();
            }
            scrimInsetsFrameLayout.f7859b.set(xVar.b(), xVar.d(), xVar.c(), xVar.a());
            scrimInsetsFrameLayout.a(xVar);
            x.k kVar = xVar.f14753a;
            boolean z10 = true;
            if ((!kVar.h().equals(b.f11446e)) && scrimInsetsFrameLayout.f7858a != null) {
                z10 = false;
            }
            scrimInsetsFrameLayout.setWillNotDraw(z10);
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.k(scrimInsetsFrameLayout);
            return kVar.c();
        }
    }

    public ScrimInsetsFrameLayout(Context context) {
        this(context, null);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f7860c = new Rect();
        this.d = true;
        this.f7861e = true;
        TypedArray typedArrayD = i.d(context, attributeSet, a0.a.G, i10, R.style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        this.f7858a = typedArrayD.getDrawable(0);
        typedArrayD.recycle();
        setWillNotDraw(true);
        a aVar = new a();
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.h.u(this, aVar);
    }

    public void a(x xVar) {
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f7859b == null || this.f7858a == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        boolean z10 = this.d;
        Rect rect = this.f7860c;
        if (z10) {
            rect.set(0, 0, width, this.f7859b.top);
            this.f7858a.setBounds(rect);
            this.f7858a.draw(canvas);
        }
        if (this.f7861e) {
            rect.set(0, height - this.f7859b.bottom, width, height);
            this.f7858a.setBounds(rect);
            this.f7858a.draw(canvas);
        }
        Rect rect2 = this.f7859b;
        rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
        this.f7858a.setBounds(rect);
        this.f7858a.draw(canvas);
        Rect rect3 = this.f7859b;
        rect.set(width - rect3.right, rect3.top, width, height - rect3.bottom);
        this.f7858a.setBounds(rect);
        this.f7858a.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f7858a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f7858a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z10) {
        this.f7861e = z10;
    }

    public void setDrawTopInsetForeground(boolean z10) {
        this.d = z10;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f7858a = drawable;
    }
}
