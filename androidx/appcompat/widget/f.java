package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CompoundButton f2275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f2276b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f2277c = null;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2278e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2279f;

    public f(CompoundButton compoundButton) {
        this.f2275a = compoundButton;
    }

    public final void a() {
        CompoundButton compoundButton = this.f2275a;
        Drawable drawableA = p4.c.a(compoundButton);
        if (drawableA != null) {
            if (this.d || this.f2278e) {
                Drawable drawableMutate = h4.a.g(drawableA).mutate();
                if (this.d) {
                    drawableMutate.setTintList(this.f2276b);
                }
                if (this.f2278e) {
                    drawableMutate.setTintMode(this.f2277c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public final void b(AttributeSet attributeSet, int i10) {
        int i11;
        int i12;
        CompoundButton compoundButton = this.f2275a;
        Context context = compoundButton.getContext();
        int[] iArr = a0.b.f100m;
        a1 a1VarM = a1.m(context, attributeSet, iArr, i10);
        n4.n.l(compoundButton, compoundButton.getContext(), iArr, attributeSet, a1VarM.f2224b, i10);
        boolean z10 = true;
        try {
            if (!a1VarM.l(1) || (i12 = a1VarM.i(1, 0)) == 0) {
                z10 = false;
            } else {
                try {
                    compoundButton.setButtonDrawable(s0.a.c(compoundButton.getContext(), i12));
                } catch (Resources.NotFoundException unused) {
                    z10 = false;
                }
            }
            if (!z10 && a1VarM.l(0) && (i11 = a1VarM.i(0, 0)) != 0) {
                compoundButton.setButtonDrawable(s0.a.c(compoundButton.getContext(), i11));
            }
            if (a1VarM.l(2)) {
                compoundButton.setButtonTintList(a1VarM.b(2));
            }
            if (a1VarM.l(3)) {
                compoundButton.setButtonTintMode(g0.d(a1VarM.h(3, -1), null));
            }
        } finally {
            a1VarM.n();
        }
    }
}
