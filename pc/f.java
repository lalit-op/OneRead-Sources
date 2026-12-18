package pc;

import alldocumentreader.office.viewer.filereader.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import vc.k;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends com.google.android.material.floatingactionbutton.d {

    public static class a extends vc.g {
        public a(k kVar) {
            super(kVar);
        }

        @Override // vc.g, android.graphics.drawable.Drawable
        public final boolean isStateful() {
            return true;
        }
    }

    public f(FloatingActionButton floatingActionButton, FloatingActionButton.b bVar) {
        super(floatingActionButton, bVar);
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final float d() {
        return this.x.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void e(Rect rect) {
        if (FloatingActionButton.this.f7781k) {
            super.e(rect);
            return;
        }
        boolean z10 = this.f7804f;
        FloatingActionButton floatingActionButton = this.x;
        int sizeDimension = !z10 || floatingActionButton.getSizeDimension() >= this.f7809k ? 0 : (this.f7809k - floatingActionButton.getSizeDimension()) / 2;
        rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void f(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        Drawable layerDrawable;
        vc.g gVarR = r();
        this.f7801b = gVarR;
        gVarR.setTintList(colorStateList);
        if (mode != null) {
            this.f7801b.setTintMode(mode);
        }
        vc.g gVar = this.f7801b;
        FloatingActionButton floatingActionButton = this.x;
        gVar.i(floatingActionButton.getContext());
        if (i10 > 0) {
            Context context = floatingActionButton.getContext();
            k kVar = this.f7800a;
            kVar.getClass();
            b bVar = new b(kVar);
            int iB = androidx.core.content.a.b(context, R.color.design_fab_stroke_top_outer_color);
            int iB2 = androidx.core.content.a.b(context, R.color.design_fab_stroke_top_inner_color);
            int iB3 = androidx.core.content.a.b(context, R.color.design_fab_stroke_end_inner_color);
            int iB4 = androidx.core.content.a.b(context, R.color.design_fab_stroke_end_outer_color);
            bVar.f15347i = iB;
            bVar.f15348j = iB2;
            bVar.f15349k = iB3;
            bVar.f15350l = iB4;
            float f10 = i10;
            if (bVar.f15346h != f10) {
                bVar.f15346h = f10;
                bVar.f15341b.setStrokeWidth(f10 * 1.3333f);
                bVar.f15352n = true;
                bVar.invalidateSelf();
            }
            if (colorStateList != null) {
                bVar.f15351m = colorStateList.getColorForState(bVar.getState(), bVar.f15351m);
            }
            bVar.f15354p = colorStateList;
            bVar.f15352n = true;
            bVar.invalidateSelf();
            this.d = bVar;
            b bVar2 = this.d;
            bVar2.getClass();
            vc.g gVar2 = this.f7801b;
            gVar2.getClass();
            layerDrawable = new LayerDrawable(new Drawable[]{bVar2, gVar2});
        } else {
            this.d = null;
            layerDrawable = this.f7801b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(tc.a.c(colorStateList2), layerDrawable, null);
        this.f7802c = rippleDrawable;
        this.f7803e = rippleDrawable;
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void g() {
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void h() {
        p();
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void i(int[] iArr) {
        float f10;
        if (Build.VERSION.SDK_INT == 21) {
            FloatingActionButton floatingActionButton = this.x;
            if (floatingActionButton.isEnabled()) {
                floatingActionButton.setElevation(this.f7806h);
                if (floatingActionButton.isPressed()) {
                    f10 = this.f7808j;
                } else if (floatingActionButton.isFocused() || floatingActionButton.isHovered()) {
                    f10 = this.f7807i;
                }
                floatingActionButton.setTranslationZ(f10);
                return;
            }
            floatingActionButton.setElevation(0.0f);
            floatingActionButton.setTranslationZ(0.0f);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.material.floatingactionbutton.d
    public final void j(float f10, float f11, float f12) {
        int i10 = Build.VERSION.SDK_INT;
        FloatingActionButton floatingActionButton = this.x;
        if (i10 == 21) {
            floatingActionButton.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.F, q(f10, f12));
            stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.G, q(f10, f11));
            stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.H, q(f10, f11));
            stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.I, q(f10, f11));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f10).setDuration(0L));
            if (i10 >= 22 && i10 <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(com.google.android.material.floatingactionbutton.d.E);
            stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.J, animatorSet);
            stateListAnimator.addState(com.google.android.material.floatingactionbutton.d.K, q(0.0f, 0.0f));
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (n()) {
            p();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void l(ColorStateList colorStateList) {
        Drawable drawable = this.f7802c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(tc.a.c(colorStateList));
        } else {
            super.l(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final boolean n() {
        if (FloatingActionButton.this.f7781k) {
            return true;
        }
        return !(!this.f7804f || this.x.getSizeDimension() >= this.f7809k);
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public final void o() {
    }

    public final AnimatorSet q(float f10, float f11) {
        AnimatorSet animatorSet = new AnimatorSet();
        FloatingActionButton floatingActionButton = this.x;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f10).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f11).setDuration(100L));
        animatorSet.setInterpolator(com.google.android.material.floatingactionbutton.d.E);
        return animatorSet;
    }

    public final vc.g r() {
        k kVar = this.f7800a;
        kVar.getClass();
        return new a(kVar);
    }
}
