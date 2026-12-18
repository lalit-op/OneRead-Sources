package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f2309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y0 f2310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y0 f2311c;

    public h(ImageView imageView) {
        this.f2309a = imageView;
    }

    public final void a() {
        ImageView imageView = this.f2309a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            g0.b(drawable);
        }
        if (drawable != null) {
            int i10 = Build.VERSION.SDK_INT;
            boolean z10 = true;
            if (i10 <= 21 && i10 == 21) {
                if (this.f2311c == null) {
                    this.f2311c = new y0();
                }
                y0 y0Var = this.f2311c;
                y0Var.f2930a = null;
                y0Var.d = false;
                y0Var.f2931b = null;
                y0Var.f2932c = false;
                ColorStateList imageTintList = imageView.getImageTintList();
                if (imageTintList != null) {
                    y0Var.d = true;
                    y0Var.f2930a = imageTintList;
                }
                PorterDuff.Mode imageTintMode = imageView.getImageTintMode();
                if (imageTintMode != null) {
                    y0Var.f2932c = true;
                    y0Var.f2931b = imageTintMode;
                }
                if (y0Var.d || y0Var.f2932c) {
                    g.e(drawable, y0Var, imageView.getDrawableState());
                } else {
                    z10 = false;
                }
                if (z10) {
                    return;
                }
            }
            y0 y0Var2 = this.f2310b;
            if (y0Var2 != null) {
                g.e(drawable, y0Var2, imageView.getDrawableState());
            }
        }
    }

    public final void b(AttributeSet attributeSet, int i10) {
        Drawable drawable;
        Drawable drawable2;
        int i11;
        ImageView imageView = this.f2309a;
        Context context = imageView.getContext();
        int[] iArr = a0.b.f94g;
        a1 a1VarM = a1.m(context, attributeSet, iArr, i10);
        n4.n.l(imageView, imageView.getContext(), iArr, attributeSet, a1VarM.f2224b, i10);
        try {
            Drawable drawable3 = imageView.getDrawable();
            if (drawable3 == null && (i11 = a1VarM.i(1, -1)) != -1 && (drawable3 = s0.a.c(imageView.getContext(), i11)) != null) {
                imageView.setImageDrawable(drawable3);
            }
            if (drawable3 != null) {
                g0.b(drawable3);
            }
            if (a1VarM.l(2)) {
                ColorStateList colorStateListB = a1VarM.b(2);
                int i12 = Build.VERSION.SDK_INT;
                imageView.setImageTintList(colorStateListB);
                if (i12 == 21 && (drawable2 = imageView.getDrawable()) != null && imageView.getImageTintList() != null) {
                    if (drawable2.isStateful()) {
                        drawable2.setState(imageView.getDrawableState());
                    }
                    imageView.setImageDrawable(drawable2);
                }
            }
            if (a1VarM.l(3)) {
                PorterDuff.Mode modeD = g0.d(a1VarM.h(3, -1), null);
                int i13 = Build.VERSION.SDK_INT;
                imageView.setImageTintMode(modeD);
                if (i13 == 21 && (drawable = imageView.getDrawable()) != null && imageView.getImageTintList() != null) {
                    if (drawable.isStateful()) {
                        drawable.setState(imageView.getDrawableState());
                    }
                    imageView.setImageDrawable(drawable);
                }
            }
        } finally {
            a1VarM.n();
        }
    }

    public final void c(int i10) {
        Drawable drawableC;
        ImageView imageView = this.f2309a;
        if (i10 != 0) {
            drawableC = s0.a.c(imageView.getContext(), i10);
            if (drawableC != null) {
                g0.b(drawableC);
            }
        } else {
            drawableC = null;
        }
        imageView.setImageDrawable(drawableC);
        a();
    }
}
