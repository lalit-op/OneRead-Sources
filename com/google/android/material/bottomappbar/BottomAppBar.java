package com.google.android.material.bottomappbar;

import a.m;
import alldocumentreader.office.viewer.filereader.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import bc.i;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import n4.x;
import qc.j;
import qc.k;
import vc.g;

/* JADX INFO: loaded from: classes2.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.b {
    public static final /* synthetic */ int q0 = 0;
    public final int P;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final g f7465a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public AnimatorSet f7466b0;
    public Animator c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f7467d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f7468e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f7469f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final boolean f7470g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final boolean f7471h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final boolean f7472i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f7473j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Behavior f7474k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f7475l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f7476m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f7477n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final a f7478o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final b f7479p0;

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Rect f7480e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public WeakReference<BottomAppBar> f7481f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f7482g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final a f7483h;

        public class a implements View.OnLayoutChangeListener {
            public a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                Behavior behavior = Behavior.this;
                BottomAppBar bottomAppBar = behavior.f7481f.get();
                if (bottomAppBar == null || !(view instanceof FloatingActionButton)) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                int measuredWidth = floatingActionButton.getMeasuredWidth();
                int measuredHeight = floatingActionButton.getMeasuredHeight();
                Rect rect = behavior.f7480e;
                rect.set(0, 0, measuredWidth, measuredHeight);
                floatingActionButton.k(rect);
                int iHeight = rect.height();
                bottomAppBar.C(iHeight);
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
                if (behavior.f7482g == 0) {
                    ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fab_bottom_margin) - ((floatingActionButton.getMeasuredHeight() - iHeight) / 2));
                    ((ViewGroup.MarginLayoutParams) fVar).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) fVar).rightMargin = bottomAppBar.getRightInset();
                    boolean zE = k.e(floatingActionButton);
                    int i18 = bottomAppBar.P;
                    if (zE) {
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin += i18;
                    } else {
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin += i18;
                    }
                }
            }
        }

        public Behavior() {
            this.f7483h = new a();
            this.f7480e = new Rect();
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7483h = new a();
            this.f7480e = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i10) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            this.f7481f = new WeakReference<>(bottomAppBar);
            int i11 = BottomAppBar.q0;
            View viewW = bottomAppBar.w();
            if (viewW != null) {
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                if (!n.f.c(viewW)) {
                    CoordinatorLayout.f fVar = (CoordinatorLayout.f) viewW.getLayoutParams();
                    fVar.d = 49;
                    this.f7482g = ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
                    if (viewW instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) viewW;
                        floatingActionButton.addOnLayoutChangeListener(this.f7483h);
                        floatingActionButton.d(bottomAppBar.f7478o0);
                        floatingActionButton.e(new fc.d(bottomAppBar));
                        floatingActionButton.f(bottomAppBar.f7479p0);
                    }
                    bottomAppBar.B();
                }
            }
            coordinatorLayout.v(i10, bottomAppBar);
            super.h(coordinatorLayout, bottomAppBar, i10);
            return false;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            return bottomAppBar.getHideOnScroll() && super.p(coordinatorLayout, bottomAppBar, view2, view3, i10, i11);
        }
    }

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.z(bottomAppBar.f7467d0, bottomAppBar.f7473j0);
        }
    }

    public class b implements i<FloatingActionButton> {
        public b() {
        }
    }

    public class c implements k.b {
        public c() {
        }

        @Override // qc.k.b
        public final x a(View view, x xVar, k.c cVar) {
            boolean z10;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            if (bottomAppBar.f7470g0) {
                bottomAppBar.f7475l0 = xVar.a();
            }
            boolean z11 = false;
            if (bottomAppBar.f7471h0) {
                z10 = bottomAppBar.f7477n0 != xVar.b();
                bottomAppBar.f7477n0 = xVar.b();
            } else {
                z10 = false;
            }
            if (bottomAppBar.f7472i0) {
                boolean z12 = bottomAppBar.f7476m0 != xVar.c();
                bottomAppBar.f7476m0 = xVar.c();
                z11 = z12;
            }
            if (z10 || z11) {
                Animator animator = bottomAppBar.c0;
                if (animator != null) {
                    animator.cancel();
                }
                AnimatorSet animatorSet = bottomAppBar.f7466b0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                bottomAppBar.B();
                bottomAppBar.A();
            }
            return xVar;
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i10 = BottomAppBar.q0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.getClass();
            bottomAppBar.c0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            int i10 = BottomAppBar.q0;
            BottomAppBar.this.getClass();
        }
    }

    public static class e extends q4.a {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7489c;
        public boolean d;

        public static class a implements Parcelable.ClassLoaderCreator<e> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new e(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new e[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new e(parcel, classLoader);
            }
        }

        public e(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f7489c = parcel.readInt();
            this.d = parcel.readInt() != 0;
        }

        public e(Toolbar.g gVar) {
            super(gVar);
        }

        @Override // q4.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f15396a, i10);
            parcel.writeInt(this.f7489c);
            parcel.writeInt(this.d ? 1 : 0);
        }
    }

    public BottomAppBar(Context context) {
        this(context, null, 0);
    }

    public BottomAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomAppBarStyle);
    }

    public BottomAppBar(Context context, AttributeSet attributeSet, int i10) {
        super(zc.a.a(context, attributeSet, i10, R.style.Widget_MaterialComponents_BottomAppBar), attributeSet, i10);
        g gVar = new g();
        this.f7465a0 = gVar;
        this.f7473j0 = true;
        this.f7478o0 = new a();
        this.f7479p0 = new b();
        Context context2 = getContext();
        TypedArray typedArrayD = qc.i.d(context2, attributeSet, a0.a.f50f, i10, R.style.Widget_MaterialComponents_BottomAppBar, new int[0]);
        ColorStateList colorStateListA = sc.c.a(context2, typedArrayD, 0);
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(1, 0);
        float dimensionPixelOffset = typedArrayD.getDimensionPixelOffset(4, 0);
        float dimensionPixelOffset2 = typedArrayD.getDimensionPixelOffset(5, 0);
        float dimensionPixelOffset3 = typedArrayD.getDimensionPixelOffset(6, 0);
        this.f7467d0 = typedArrayD.getInt(2, 0);
        this.f7468e0 = typedArrayD.getInt(3, 0);
        this.f7469f0 = typedArrayD.getBoolean(7, false);
        this.f7470g0 = typedArrayD.getBoolean(8, false);
        this.f7471h0 = typedArrayD.getBoolean(9, false);
        this.f7472i0 = typedArrayD.getBoolean(10, false);
        typedArrayD.recycle();
        this.P = getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fabOffsetEndMode);
        fc.e eVar = new fc.e(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        vc.k.a aVar = new vc.k.a();
        aVar.f17249i = eVar;
        gVar.setShapeAppearanceModel(new vc.k(aVar));
        gVar.p();
        gVar.n(Paint.Style.FILL);
        gVar.i(context2);
        setElevation(dimensionPixelSize);
        gVar.setTintList(colorStateListA);
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.c.q(this, gVar);
        c cVar = new c();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, a0.a.t, i10, R.style.Widget_MaterialComponents_BottomAppBar);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        k.a(this, new j(z10, z11, z12, cVar));
    }

    private ActionMenuView getActionMenuView() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f7475l0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return y(this.f7467d0);
    }

    private float getFabTranslationY() {
        return -getTopEdgeTreatment().d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f7477n0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f7476m0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public fc.e getTopEdgeTreatment() {
        return (fc.e) this.f7465a0.f17187a.f17208a.f17238i;
    }

    public final void A() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            actionMenuView.setAlpha(1.0f);
            FloatingActionButton floatingActionButtonV = v();
            actionMenuView.setTranslationX(!(floatingActionButtonV != null && floatingActionButtonV.j()) ? x(actionMenuView, 0, false) : x(actionMenuView, this.f7467d0, this.f7473j0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    public final void B() {
        float f10;
        getTopEdgeTreatment().f11324e = getFabTranslationX();
        View viewW = w();
        g gVar = this.f7465a0;
        if (this.f7473j0) {
            FloatingActionButton floatingActionButtonV = v();
            if (floatingActionButtonV != null && floatingActionButtonV.j()) {
                f10 = 1.0f;
            } else {
                f10 = 0.0f;
            }
        } else {
            f10 = 0.0f;
        }
        gVar.m(f10);
        if (viewW != null) {
            viewW.setTranslationY(getFabTranslationY());
            viewW.setTranslationX(getFabTranslationX());
        }
    }

    public final void C(int i10) {
        float f10 = i10;
        if (f10 != getTopEdgeTreatment().f11323c) {
            getTopEdgeTreatment().f11323c = f10;
            this.f7465a0.invalidateSelf();
        }
    }

    public ColorStateList getBackgroundTint() {
        return this.f7465a0.f17187a.f17212f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public Behavior getBehavior() {
        if (this.f7474k0 == null) {
            this.f7474k0 = new Behavior();
        }
        return this.f7474k0;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().d;
    }

    public int getFabAlignmentMode() {
        return this.f7467d0;
    }

    public int getFabAnimationMode() {
        return this.f7468e0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().f11322b;
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().f11321a;
    }

    public boolean getHideOnScroll() {
        return this.f7469f0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m.y0(this, this.f7465a0);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            Animator animator = this.c0;
            if (animator != null) {
                animator.cancel();
            }
            AnimatorSet animatorSet = this.f7466b0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            B();
        }
        A();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        e eVar = (e) parcelable;
        super.onRestoreInstanceState(eVar.f15396a);
        this.f7467d0 = eVar.f7489c;
        this.f7473j0 = eVar.d;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        e eVar = new e((Toolbar.g) super.onSaveInstanceState());
        eVar.f7489c = this.f7467d0;
        eVar.d = this.f7473j0;
        return eVar;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        this.f7465a0.setTintList(colorStateList);
    }

    public void setCradleVerticalOffset(float f10) {
        if (f10 != getCradleVerticalOffset()) {
            fc.e topEdgeTreatment = getTopEdgeTreatment();
            if (f10 < 0.0f) {
                topEdgeTreatment.getClass();
                throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
            }
            topEdgeTreatment.d = f10;
            this.f7465a0.invalidateSelf();
            B();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        g gVar = this.f7465a0;
        gVar.k(f10);
        int iG = gVar.f17187a.f17223q - gVar.g();
        Behavior behavior = getBehavior();
        behavior.f7453c = iG;
        if (behavior.f7452b == 1) {
            setTranslationY(behavior.f7451a + iG);
        }
    }

    public void setFabAlignmentMode(int i10) {
        if (this.f7467d0 != i10) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            if (n.f.c(this)) {
                AnimatorSet animatorSet = this.f7466b0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                if (this.f7468e0 == 1) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v(), "translationX", y(i10));
                    objectAnimatorOfFloat.setDuration(300L);
                    arrayList.add(objectAnimatorOfFloat);
                } else {
                    FloatingActionButton floatingActionButtonV = v();
                    if (floatingActionButtonV != null && !floatingActionButtonV.i()) {
                        floatingActionButtonV.h(new fc.b(this, i10), true);
                    }
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(arrayList);
                this.f7466b0 = animatorSet2;
                animatorSet2.addListener(new fc.a(this));
                this.f7466b0.start();
            }
        }
        z(i10, this.f7473j0);
        this.f7467d0 = i10;
    }

    public void setFabAnimationMode(int i10) {
        this.f7468e0 = i10;
    }

    public void setFabCradleMargin(float f10) {
        if (f10 != getFabCradleMargin()) {
            getTopEdgeTreatment().f11322b = f10;
            this.f7465a0.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f10) {
        if (f10 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().f11321a = f10;
            this.f7465a0.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z10) {
        this.f7469f0 = z10;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public final FloatingActionButton v() {
        View viewW = w();
        if (viewW instanceof FloatingActionButton) {
            return (FloatingActionButton) viewW;
        }
        return null;
    }

    public final View w() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) getParent();
        ArrayList<View> orDefault = coordinatorLayout.f3513b.f4710b.getOrDefault(this, null);
        ArrayList<View> arrayList = coordinatorLayout.d;
        arrayList.clear();
        if (orDefault != null) {
            arrayList.addAll(orDefault);
        }
        for (View view : arrayList) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    public final int x(ActionMenuView actionMenuView, int i10, boolean z10) {
        if (i10 != 1 || !z10) {
            return 0;
        }
        boolean zE = k.e(this);
        int measuredWidth = zE ? getMeasuredWidth() : 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if ((childAt.getLayoutParams() instanceof Toolbar.e) && (((Toolbar.e) childAt.getLayoutParams()).f4538a & 8388615) == 8388611) {
                measuredWidth = zE ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        return measuredWidth - ((zE ? actionMenuView.getRight() : actionMenuView.getLeft()) + (zE ? this.f7476m0 : -this.f7477n0));
    }

    public final float y(int i10) {
        boolean zE = k.e(this);
        if (i10 == 1) {
            return ((getMeasuredWidth() / 2) - (this.P + (zE ? this.f7477n0 : this.f7476m0))) * (zE ? -1 : 1);
        }
        return 0.0f;
    }

    public final void z(int i10, boolean z10) {
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        if (n.f.c(this)) {
            Animator animator = this.c0;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            FloatingActionButton floatingActionButtonV = v();
            if (!(floatingActionButtonV != null && floatingActionButtonV.j())) {
                i10 = 0;
                z10 = false;
            }
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
                if (Math.abs(actionMenuView.getTranslationX() - x(actionMenuView, i10, z10)) > 1.0f) {
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                    objectAnimatorOfFloat2.addListener(new fc.c(this, actionMenuView, i10, z10));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(150L);
                    animatorSet.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
                    arrayList.add(animatorSet);
                } else if (actionMenuView.getAlpha() < 1.0f) {
                    arrayList.add(objectAnimatorOfFloat);
                }
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(arrayList);
            this.c0 = animatorSet2;
            animatorSet2.addListener(new d());
            this.c0.start();
        }
    }
}
