package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f2270a;
    public y0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y0 f2273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y0 f2274f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2272c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f2271b = g.a();

    public e(View view) {
        this.f2270a = view;
    }

    public final void a() {
        View view = this.f2270a;
        Drawable background = view.getBackground();
        if (background != null) {
            int i10 = Build.VERSION.SDK_INT;
            boolean z10 = true;
            if (i10 <= 21 ? i10 == 21 : this.d != null) {
                if (this.f2274f == null) {
                    this.f2274f = new y0();
                }
                y0 y0Var = this.f2274f;
                y0Var.f2930a = null;
                y0Var.d = false;
                y0Var.f2931b = null;
                y0Var.f2932c = false;
                WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
                ColorStateList colorStateListG = n4.n.h.g(view);
                if (colorStateListG != null) {
                    y0Var.d = true;
                    y0Var.f2930a = colorStateListG;
                }
                PorterDuff.Mode modeH = n4.n.h.h(view);
                if (modeH != null) {
                    y0Var.f2932c = true;
                    y0Var.f2931b = modeH;
                }
                if (y0Var.d || y0Var.f2932c) {
                    g.e(background, y0Var, view.getDrawableState());
                } else {
                    z10 = false;
                }
                if (z10) {
                    return;
                }
            }
            y0 y0Var2 = this.f2273e;
            if (y0Var2 != null) {
                g.e(background, y0Var2, view.getDrawableState());
                return;
            }
            y0 y0Var3 = this.d;
            if (y0Var3 != null) {
                g.e(background, y0Var3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        y0 y0Var = this.f2273e;
        if (y0Var != null) {
            return y0Var.f2930a;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        y0 y0Var = this.f2273e;
        if (y0Var != null) {
            return y0Var.f2931b;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i10) {
        ColorStateList colorStateListI;
        View view = this.f2270a;
        Context context = view.getContext();
        int[] iArr = a0.b.B;
        a1 a1VarM = a1.m(context, attributeSet, iArr, i10);
        View view2 = this.f2270a;
        n4.n.l(view2, view2.getContext(), iArr, attributeSet, a1VarM.f2224b, i10);
        try {
            if (a1VarM.l(0)) {
                this.f2272c = a1VarM.i(0, -1);
                g gVar = this.f2271b;
                Context context2 = view.getContext();
                int i11 = this.f2272c;
                synchronized (gVar) {
                    colorStateListI = gVar.f2294a.i(context2, i11);
                }
                if (colorStateListI != null) {
                    g(colorStateListI);
                }
            }
            if (a1VarM.l(1)) {
                ColorStateList colorStateListB = a1VarM.b(1);
                int i12 = Build.VERSION.SDK_INT;
                n4.n.h.q(view, colorStateListB);
                if (i12 == 21) {
                    Drawable background = view.getBackground();
                    boolean z10 = (n4.n.h.g(view) == null && n4.n.h.h(view) == null) ? false : true;
                    if (background != null && z10) {
                        if (background.isStateful()) {
                            background.setState(view.getDrawableState());
                        }
                        n4.n.c.q(view, background);
                    }
                }
            }
            if (a1VarM.l(2)) {
                PorterDuff.Mode modeD = g0.d(a1VarM.h(2, -1), null);
                int i13 = Build.VERSION.SDK_INT;
                n4.n.h.r(view, modeD);
                if (i13 == 21) {
                    Drawable background2 = view.getBackground();
                    boolean z11 = (n4.n.h.g(view) == null && n4.n.h.h(view) == null) ? false : true;
                    if (background2 != null && z11) {
                        if (background2.isStateful()) {
                            background2.setState(view.getDrawableState());
                        }
                        n4.n.c.q(view, background2);
                    }
                }
            }
            a1VarM.n();
        } catch (Throwable th2) {
            a1VarM.n();
            throw th2;
        }
    }

    public final void e() {
        this.f2272c = -1;
        g(null);
        a();
    }

    public final void f(int i10) {
        ColorStateList colorStateListI;
        this.f2272c = i10;
        g gVar = this.f2271b;
        if (gVar != null) {
            Context context = this.f2270a.getContext();
            synchronized (gVar) {
                colorStateListI = gVar.f2294a.i(context, i10);
            }
        } else {
            colorStateListI = null;
        }
        g(colorStateListI);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.d == null) {
                this.d = new y0();
            }
            y0 y0Var = this.d;
            y0Var.f2930a = colorStateList;
            y0Var.d = true;
        } else {
            this.d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (this.f2273e == null) {
            this.f2273e = new y0();
        }
        y0 y0Var = this.f2273e;
        y0Var.f2930a = colorStateList;
        y0Var.d = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.f2273e == null) {
            this.f2273e = new y0();
        }
        y0 y0Var = this.f2273e;
        y0Var.f2931b = mode;
        y0Var.f2932c = true;
        a();
    }
}
