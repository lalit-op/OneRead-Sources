package com.google.android.material.floatingactionbutton;

import a.m;
import alldocumentreader.office.viewer.filereader.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.appcompat.widget.h;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import bc.i;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.VisibilityAwareImageButton;
import fc.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import pc.f;
import qc.k;
import vc.g;
import vc.o;

/* JADX INFO: loaded from: classes2.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements oc.a, o, CoordinatorLayout.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f7773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f7774c;
    public ColorStateList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f7775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f7776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7778h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7779i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f7780j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7781k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f7782l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f7783m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final h f7784n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final oc.b f7785o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public f f7786p;

    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f7787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f7788b;

        public BaseBehavior() {
            this.f7788b = true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.a.f72q);
            this.f7788b = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean a(View view, Rect rect) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            int left = floatingActionButton.getLeft();
            Rect rect2 = floatingActionButton.f7782l;
            rect.set(left + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void c(CoordinatorLayout.f fVar) {
            if (fVar.f3538h == 0) {
                fVar.f3538h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                t(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).f3532a instanceof BottomSheetBehavior : false) {
                    u(view2, floatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i10) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ArrayList arrayListI = coordinatorLayout.i(floatingActionButton);
            int size = arrayListI.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                View view2 = (View) arrayListI.get(i12);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).f3532a instanceof BottomSheetBehavior : false) && u(view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (t(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.v(i10, floatingActionButton);
            Rect rect = floatingActionButton.f7782l;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return true;
            }
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) floatingActionButton.getLayoutParams();
            int i13 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) fVar).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) fVar).leftMargin ? -rect.left : 0;
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) {
                i11 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) fVar).topMargin) {
                i11 = -rect.top;
            }
            if (i11 != 0) {
                n.i(i11, floatingActionButton);
            }
            if (i13 == 0) {
                return true;
            }
            n.h(i13, floatingActionButton);
            return true;
        }

        public final boolean s(View view, FloatingActionButton floatingActionButton) {
            return this.f7788b && ((CoordinatorLayout.f) floatingActionButton.getLayoutParams()).f3536f == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        public final boolean t(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!s(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f7787a == null) {
                this.f7787a = new Rect();
            }
            Rect rect = this.f7787a;
            qc.a.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.h(null, false);
                return true;
            }
            floatingActionButton.n(null, false);
            return true;
        }

        public final boolean u(View view, FloatingActionButton floatingActionButton) {
            if (!s(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.h(null, false);
                return true;
            }
            floatingActionButton.n(null, false);
            return true;
        }
    }

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static abstract class a {
        public void a(FloatingActionButton floatingActionButton) {
        }

        public void b() {
        }
    }

    public class b implements uc.b {
        public b() {
        }

        public final void a(Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }
    }

    public class c<T extends FloatingActionButton> implements d.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i<T> f7790a;

        public c(BottomAppBar.b bVar) {
            this.f7790a = bVar;
        }

        @Override // com.google.android.material.floatingactionbutton.d.e
        public final void a() {
            BottomAppBar.b bVar = (BottomAppBar.b) this.f7790a;
            bVar.getClass();
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            float translationX = floatingActionButton.getTranslationX();
            BottomAppBar bottomAppBar = BottomAppBar.this;
            float f10 = bottomAppBar.getTopEdgeTreatment().f11324e;
            g gVar = bottomAppBar.f7465a0;
            if (f10 != translationX) {
                bottomAppBar.getTopEdgeTreatment().f11324e = translationX;
                gVar.invalidateSelf();
            }
            float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (bottomAppBar.getTopEdgeTreatment().d != fMax) {
                e topEdgeTreatment = bottomAppBar.getTopEdgeTreatment();
                if (fMax < 0.0f) {
                    topEdgeTreatment.getClass();
                    throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
                }
                topEdgeTreatment.d = fMax;
                gVar.invalidateSelf();
            }
            gVar.m(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.d.e
        public final void b() {
            BottomAppBar.b bVar = (BottomAppBar.b) this.f7790a;
            bVar.getClass();
            g gVar = BottomAppBar.this.f7465a0;
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            gVar.m(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }

        public final boolean equals(Object obj) {
            return (obj instanceof c) && ((c) obj).f7790a.equals(this.f7790a);
        }

        public final int hashCode() {
            return this.f7790a.hashCode();
        }
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.floatingActionButtonStyle);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i10) {
        super(zc.a.a(context, attributeSet, i10, R.style.Widget_Design_FloatingActionButton), attributeSet, i10);
        this.f7782l = new Rect();
        this.f7783m = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayD = qc.i.d(context2, attributeSet, a0.a.f70p, i10, R.style.Widget_Design_FloatingActionButton, new int[0]);
        this.f7773b = sc.c.a(context2, typedArrayD, 1);
        this.f7774c = k.f(typedArrayD.getInt(2, -1), null);
        this.f7776f = sc.c.a(context2, typedArrayD, 12);
        this.f7777g = typedArrayD.getInt(7, -1);
        this.f7778h = typedArrayD.getDimensionPixelSize(6, 0);
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(3, 0);
        float dimension = typedArrayD.getDimension(4, 0.0f);
        float dimension2 = typedArrayD.getDimension(9, 0.0f);
        float dimension3 = typedArrayD.getDimension(11, 0.0f);
        this.f7781k = typedArrayD.getBoolean(16, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        int dimensionPixelSize3 = typedArrayD.getDimensionPixelSize(10, 0);
        this.f7780j = dimensionPixelSize3;
        bc.g gVarA = bc.g.a(context2, typedArrayD, 15);
        bc.g gVarA2 = bc.g.a(context2, typedArrayD, 8);
        vc.k kVar = new vc.k(vc.k.c(context2, attributeSet, i10, R.style.Widget_Design_FloatingActionButton, vc.k.f17230m));
        boolean z10 = typedArrayD.getBoolean(5, false);
        setEnabled(typedArrayD.getBoolean(0, true));
        typedArrayD.recycle();
        h hVar = new h(this);
        this.f7784n = hVar;
        hVar.b(attributeSet, i10);
        this.f7785o = new oc.b(this);
        getImpl().m(kVar);
        getImpl().f(this.f7773b, this.f7774c, this.f7776f, dimensionPixelSize);
        getImpl().f7809k = dimensionPixelSize2;
        d impl = getImpl();
        if (impl.f7806h != dimension) {
            impl.f7806h = dimension;
            impl.j(dimension, impl.f7807i, impl.f7808j);
        }
        d impl2 = getImpl();
        if (impl2.f7807i != dimension2) {
            impl2.f7807i = dimension2;
            impl2.j(impl2.f7806h, dimension2, impl2.f7808j);
        }
        d impl3 = getImpl();
        if (impl3.f7808j != dimension3) {
            impl3.f7808j = dimension3;
            impl3.j(impl3.f7806h, impl3.f7807i, dimension3);
        }
        d impl4 = getImpl();
        if (impl4.f7817s != dimensionPixelSize3) {
            impl4.f7817s = dimensionPixelSize3;
            float f10 = impl4.f7816r;
            impl4.f7816r = f10;
            Matrix matrix = impl4.C;
            impl4.a(f10, matrix);
            impl4.x.setImageMatrix(matrix);
        }
        getImpl().f7813o = gVarA;
        getImpl().f7814p = gVarA2;
        getImpl().f7804f = z10;
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    private d getImpl() {
        if (this.f7786p == null) {
            this.f7786p = new f(this, new b());
        }
        return this.f7786p;
    }

    public static int m(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(i10, size);
        }
        if (mode == 0) {
            return i10;
        }
        if (mode == 1073741824) {
            return size;
        }
        throw new IllegalArgumentException();
    }

    @Override // oc.a
    public final boolean a() {
        return this.f7785o.f15083b;
    }

    public final void d(BottomAppBar.a aVar) {
        d impl = getImpl();
        if (impl.f7819v == null) {
            impl.f7819v = new ArrayList<>();
        }
        impl.f7819v.add(aVar);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().i(getDrawableState());
    }

    public final void e(fc.d dVar) {
        d impl = getImpl();
        if (impl.f7818u == null) {
            impl.f7818u = new ArrayList<>();
        }
        impl.f7818u.add(dVar);
    }

    public final void f(BottomAppBar.b bVar) {
        d impl = getImpl();
        c cVar = new c(bVar);
        if (impl.f7820w == null) {
            impl.f7820w = new ArrayList<>();
        }
        impl.f7820w.add(cVar);
    }

    public final int g(int i10) {
        int i11 = this.f7778h;
        if (i11 != 0) {
            return i11;
        }
        Resources resources = getResources();
        if (i10 != -1) {
            return resources.getDimensionPixelSize(i10 != 1 ? R.dimen.design_fab_size_normal : R.dimen.design_fab_size_mini);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? g(1) : g(0);
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f7773b;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f7774c;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().d();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f7807i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().f7808j;
    }

    public Drawable getContentBackground() {
        return getImpl().f7803e;
    }

    public int getCustomSize() {
        return this.f7778h;
    }

    public int getExpandedComponentIdHint() {
        return this.f7785o.f15084c;
    }

    public bc.g getHideMotionSpec() {
        return getImpl().f7814p;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f7776f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f7776f;
    }

    public vc.k getShapeAppearanceModel() {
        vc.k kVar = getImpl().f7800a;
        kVar.getClass();
        return kVar;
    }

    public bc.g getShowMotionSpec() {
        return getImpl().f7813o;
    }

    public int getSize() {
        return this.f7777g;
    }

    public int getSizeDimension() {
        return g(this.f7777g);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f7775e;
    }

    public boolean getUseCompatPadding() {
        return this.f7781k;
    }

    public final void h(fc.b bVar, boolean z10) {
        d impl = getImpl();
        com.google.android.material.floatingactionbutton.a aVar = bVar == null ? null : new com.google.android.material.floatingactionbutton.a(this, bVar);
        boolean z11 = false;
        if (impl.x.getVisibility() != 0 ? impl.t != 2 : impl.t == 1) {
            return;
        }
        Animator animator = impl.f7812n;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        FloatingActionButton floatingActionButton = impl.x;
        if (n.f.c(floatingActionButton) && !floatingActionButton.isInEditMode()) {
            z11 = true;
        }
        if (!z11) {
            floatingActionButton.b(z10 ? 8 : 4, z10);
            if (aVar != null) {
                aVar.f7792a.a(aVar.f7793b);
                return;
            }
            return;
        }
        bc.g gVar = impl.f7814p;
        if (gVar == null) {
            if (impl.f7811m == null) {
                impl.f7811m = bc.g.b(floatingActionButton.getContext(), R.animator.design_fab_hide_motion_spec);
            }
            gVar = impl.f7811m;
            gVar.getClass();
        }
        AnimatorSet animatorSetB = impl.b(gVar, 0.0f, 0.0f, 0.0f);
        animatorSetB.addListener(new com.google.android.material.floatingactionbutton.b(impl, z10, aVar));
        ArrayList<Animator.AnimatorListener> arrayList = impl.f7819v;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetB.addListener(it.next());
            }
        }
        animatorSetB.start();
    }

    public final boolean i() {
        d impl = getImpl();
        int visibility = impl.x.getVisibility();
        int i10 = impl.t;
        if (visibility == 0) {
            if (i10 == 1) {
                return true;
            }
        } else if (i10 != 2) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        d impl = getImpl();
        int visibility = impl.x.getVisibility();
        int i10 = impl.t;
        if (visibility != 0) {
            if (i10 == 2) {
                return true;
            }
        } else if (i10 != 1) {
            return true;
        }
        return false;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().g();
    }

    public final void k(Rect rect) {
        int i10 = rect.left;
        Rect rect2 = this.f7782l;
        rect.left = i10 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    public final void l() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.d;
        if (colorStateList == null) {
            h4.a.a(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f7775e;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(androidx.appcompat.widget.g.c(colorForState, mode));
    }

    public final void n(fc.b.a aVar, boolean z10) {
        d impl = getImpl();
        com.google.android.material.floatingactionbutton.a aVar2 = aVar == null ? null : new com.google.android.material.floatingactionbutton.a(this, aVar);
        if (impl.x.getVisibility() == 0 ? impl.t != 1 : impl.t == 2) {
            return;
        }
        Animator animator = impl.f7812n;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        FloatingActionButton floatingActionButton = impl.x;
        boolean z11 = n.f.c(floatingActionButton) && !floatingActionButton.isInEditMode();
        Matrix matrix = impl.C;
        if (!z11) {
            floatingActionButton.b(0, z10);
            floatingActionButton.setAlpha(1.0f);
            floatingActionButton.setScaleY(1.0f);
            floatingActionButton.setScaleX(1.0f);
            impl.f7816r = 1.0f;
            impl.a(1.0f, matrix);
            floatingActionButton.setImageMatrix(matrix);
            if (aVar2 != null) {
                aVar2.f7792a.b();
                return;
            }
            return;
        }
        if (floatingActionButton.getVisibility() != 0) {
            floatingActionButton.setAlpha(0.0f);
            floatingActionButton.setScaleY(0.0f);
            floatingActionButton.setScaleX(0.0f);
            impl.f7816r = 0.0f;
            impl.a(0.0f, matrix);
            floatingActionButton.setImageMatrix(matrix);
        }
        bc.g gVar = impl.f7813o;
        if (gVar == null) {
            if (impl.f7810l == null) {
                impl.f7810l = bc.g.b(floatingActionButton.getContext(), R.animator.design_fab_show_motion_spec);
            }
            gVar = impl.f7810l;
            gVar.getClass();
        }
        AnimatorSet animatorSetB = impl.b(gVar, 1.0f, 1.0f, 1.0f);
        animatorSetB.addListener(new com.google.android.material.floatingactionbutton.c(impl, z10, aVar2));
        ArrayList<Animator.AnimatorListener> arrayList = impl.f7818u;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetB.addListener(it.next());
            }
        }
        animatorSetB.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d impl = getImpl();
        g gVar = impl.f7801b;
        FloatingActionButton floatingActionButton = impl.x;
        if (gVar != null) {
            m.y0(floatingActionButton, gVar);
        }
        if (!(impl instanceof f)) {
            ViewTreeObserver viewTreeObserver = floatingActionButton.getViewTreeObserver();
            if (impl.D == null) {
                impl.D = new pc.e(impl);
            }
            viewTreeObserver.addOnPreDrawListener(impl.D);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d impl = getImpl();
        ViewTreeObserver viewTreeObserver = impl.x.getViewTreeObserver();
        pc.e eVar = impl.D;
        if (eVar != null) {
            viewTreeObserver.removeOnPreDrawListener(eVar);
            impl.D = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int sizeDimension = getSizeDimension();
        this.f7779i = (sizeDimension - this.f7780j) / 2;
        getImpl().p();
        int iMin = Math.min(m(sizeDimension, i10), m(sizeDimension, i11));
        Rect rect = this.f7782l;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof xc.a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        xc.a aVar = (xc.a) parcelable;
        super.onRestoreInstanceState(aVar.f15396a);
        Bundle orDefault = aVar.f18772c.getOrDefault("expandableWidgetHelper", null);
        orDefault.getClass();
        Bundle bundle = orDefault;
        oc.b bVar = this.f7785o;
        bVar.getClass();
        bVar.f15083b = bundle.getBoolean("expanded", false);
        bVar.f15084c = bundle.getInt("expandedComponentIdHint", 0);
        if (bVar.f15083b) {
            View view = bVar.f15082a;
            ViewParent parent = view.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).g(view);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        xc.a aVar = new xc.a(parcelableOnSaveInstanceState);
        t3.h<String, Bundle> hVar = aVar.f18772c;
        oc.b bVar = this.f7785o;
        bVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", bVar.f15083b);
        bundle.putInt("expandedComponentIdHint", bVar.f15084c);
        hVar.put("expandableWidgetHelper", bundle);
        return aVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (motionEvent.getAction() == 0) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            boolean zC = n.f.c(this);
            Rect rect = this.f7783m;
            if (zC) {
                rect.set(0, 0, getWidth(), getHeight());
                k(rect);
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f7773b != colorStateList) {
            this.f7773b = colorStateList;
            d impl = getImpl();
            g gVar = impl.f7801b;
            if (gVar != null) {
                gVar.setTintList(colorStateList);
            }
            pc.b bVar = impl.d;
            if (bVar != null) {
                if (colorStateList != null) {
                    bVar.f15351m = colorStateList.getColorForState(bVar.getState(), bVar.f15351m);
                }
                bVar.f15354p = colorStateList;
                bVar.f15352n = true;
                bVar.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f7774c != mode) {
            this.f7774c = mode;
            g gVar = getImpl().f7801b;
            if (gVar != null) {
                gVar.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f10) {
        d impl = getImpl();
        if (impl.f7806h != f10) {
            impl.f7806h = f10;
            impl.j(f10, impl.f7807i, impl.f7808j);
        }
    }

    public void setCompatElevationResource(int i10) {
        setCompatElevation(getResources().getDimension(i10));
    }

    public void setCompatHoveredFocusedTranslationZ(float f10) {
        d impl = getImpl();
        if (impl.f7807i != f10) {
            impl.f7807i = f10;
            impl.j(impl.f7806h, f10, impl.f7808j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i10) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i10));
    }

    public void setCompatPressedTranslationZ(float f10) {
        d impl = getImpl();
        if (impl.f7808j != f10) {
            impl.f7808j = f10;
            impl.j(impl.f7806h, impl.f7807i, f10);
        }
    }

    public void setCompatPressedTranslationZResource(int i10) {
        setCompatPressedTranslationZ(getResources().getDimension(i10));
    }

    public void setCustomSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i10 != this.f7778h) {
            this.f7778h = i10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        g gVar = getImpl().f7801b;
        if (gVar != null) {
            gVar.k(f10);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        if (z10 != getImpl().f7804f) {
            getImpl().f7804f = z10;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i10) {
        this.f7785o.f15084c = i10;
    }

    public void setHideMotionSpec(bc.g gVar) {
        getImpl().f7814p = gVar;
    }

    public void setHideMotionSpecResource(int i10) {
        setHideMotionSpec(bc.g.b(getContext(), i10));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            d impl = getImpl();
            float f10 = impl.f7816r;
            impl.f7816r = f10;
            Matrix matrix = impl.C;
            impl.a(f10, matrix);
            impl.x.setImageMatrix(matrix);
            if (this.d != null) {
                l();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        this.f7784n.c(i10);
        l();
    }

    public void setRippleColor(int i10) {
        setRippleColor(ColorStateList.valueOf(i10));
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f7776f != colorStateList) {
            this.f7776f = colorStateList;
            getImpl().l(this.f7776f);
        }
    }

    @Override // android.view.View
    public void setScaleX(float f10) {
        super.setScaleX(f10);
        ArrayList<d.e> arrayList = getImpl().f7820w;
        if (arrayList != null) {
            Iterator<d.e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    @Override // android.view.View
    public void setScaleY(float f10) {
        super.setScaleY(f10);
        ArrayList<d.e> arrayList = getImpl().f7820w;
        if (arrayList != null) {
            Iterator<d.e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    public void setShadowPaddingEnabled(boolean z10) {
        d impl = getImpl();
        impl.f7805g = z10;
        impl.p();
    }

    @Override // vc.o
    public void setShapeAppearanceModel(vc.k kVar) {
        getImpl().m(kVar);
    }

    public void setShowMotionSpec(bc.g gVar) {
        getImpl().f7813o = gVar;
    }

    public void setShowMotionSpecResource(int i10) {
        setShowMotionSpec(bc.g.b(getContext(), i10));
    }

    public void setSize(int i10) {
        this.f7778h = 0;
        if (i10 != this.f7777g) {
            this.f7777g = i10;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.d != colorStateList) {
            this.d = colorStateList;
            l();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f7775e != mode) {
            this.f7775e = mode;
            l();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f10) {
        super.setTranslationX(f10);
        getImpl().k();
    }

    @Override // android.view.View
    public void setTranslationY(float f10) {
        super.setTranslationY(f10);
        getImpl().k();
    }

    @Override // android.view.View
    public void setTranslationZ(float f10) {
        super.setTranslationZ(f10);
        getImpl().k();
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f7781k != z10) {
            this.f7781k = z10;
            getImpl().h();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
    }
}
