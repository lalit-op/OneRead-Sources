package com.google.android.material.floatingactionbutton;

import alldocumentreader.office.viewer.filereader.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import qc.i;
import vc.k;

/* JADX INFO: loaded from: classes2.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.b {
    public static final c x = new c();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final d f7755y = new d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7756q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final e f7757r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final e f7758s;
    public final g t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final f f7759u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ExtendedFloatingActionButtonBehavior f7760v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f7761w;

    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f7762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f7763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f7764c;

        public ExtendedFloatingActionButtonBehavior() {
            this.f7763b = false;
            this.f7764c = true;
        }

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.a.f68o);
            this.f7763b = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.f7764c = typedArrayObtainStyledAttributes.getBoolean(1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final /* bridge */ /* synthetic */ boolean a(View view, Rect rect) {
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void c(CoordinatorLayout.f fVar) {
            if (fVar.f3538h == 0) {
                fVar.f3538h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                s(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).f3532a instanceof BottomSheetBehavior : false) {
                    t(view2, extendedFloatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i10) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            ArrayList arrayListI = coordinatorLayout.i(extendedFloatingActionButton);
            int size = arrayListI.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view2 = (View) arrayListI.get(i11);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).f3532a instanceof BottomSheetBehavior : false) && t(view2, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (s(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.v(i10, extendedFloatingActionButton);
            return true;
        }

        public final boolean s(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) extendedFloatingActionButton.getLayoutParams();
            boolean z10 = this.f7763b;
            boolean z11 = this.f7764c;
            if (!((z10 || z11) && fVar.f3536f == appBarLayout.getId())) {
                return false;
            }
            if (this.f7762a == null) {
                this.f7762a = new Rect();
            }
            Rect rect = this.f7762a;
            qc.a.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                ExtendedFloatingActionButton.d(extendedFloatingActionButton, z11 ? extendedFloatingActionButton.f7757r : extendedFloatingActionButton.f7759u);
            } else {
                ExtendedFloatingActionButton.d(extendedFloatingActionButton, z11 ? extendedFloatingActionButton.f7758s : extendedFloatingActionButton.t);
            }
            return true;
        }

        public final boolean t(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) extendedFloatingActionButton.getLayoutParams();
            boolean z10 = this.f7763b;
            boolean z11 = this.f7764c;
            if (!((z10 || z11) && fVar.f3536f == view.getId())) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                ExtendedFloatingActionButton.d(extendedFloatingActionButton, z11 ? extendedFloatingActionButton.f7757r : extendedFloatingActionButton.f7759u);
            } else {
                ExtendedFloatingActionButton.d(extendedFloatingActionButton, z11 ? extendedFloatingActionButton.f7758s : extendedFloatingActionButton.t);
            }
            return true;
        }
    }

    public class a implements h {
        public a() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.h
        public final int getHeight() {
            return ExtendedFloatingActionButton.this.getMeasuredHeight();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.h
        public final ViewGroup.LayoutParams getLayoutParams() {
            return new ViewGroup.LayoutParams(-2, -2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.h
        public final int getWidth() {
            return ExtendedFloatingActionButton.this.getMeasuredWidth();
        }
    }

    public class b implements h {
        public b() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.h
        public final int getHeight() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.h
        public final ViewGroup.LayoutParams getLayoutParams() {
            return new ViewGroup.LayoutParams(getWidth(), getHeight());
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.h
        public final int getWidth() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }
    }

    public static class c extends Property<View, Float> {
        public c() {
            super(Float.class, "width");
        }

        @Override // android.util.Property
        public final Float get(View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }

        @Override // android.util.Property
        public final void set(View view, Float f10) {
            View view2 = view;
            view2.getLayoutParams().width = f10.intValue();
            view2.requestLayout();
        }
    }

    public static class d extends Property<View, Float> {
        public d() {
            super(Float.class, "height");
        }

        @Override // android.util.Property
        public final Float get(View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }

        @Override // android.util.Property
        public final void set(View view, Float f10) {
            View view2 = view;
            view2.getLayoutParams().height = f10.intValue();
            view2.requestLayout();
        }
    }

    public class e extends pc.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final h f7767g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f7768h;

        public e(k2.c cVar, h hVar, boolean z10) {
            super(ExtendedFloatingActionButton.this, cVar);
            this.f7767g = hVar;
            this.f7768h = z10;
        }

        @Override // pc.g
        public final void a() {
            this.d.f13208a = null;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            h hVar = this.f7767g;
            layoutParams.width = hVar.getLayoutParams().width;
            layoutParams.height = hVar.getLayoutParams().height;
        }

        @Override // pc.g
        public final int c() {
            return R.animator.mtrl_extended_fab_change_size_motion_spec;
        }

        @Override // pc.g
        public final void d() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.f7761w = this.f7768h;
            ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            h hVar = this.f7767g;
            layoutParams.width = hVar.getLayoutParams().width;
            layoutParams.height = hVar.getLayoutParams().height;
            extendedFloatingActionButton.requestLayout();
        }

        @Override // pc.g
        public final void e() {
        }

        @Override // pc.g
        public final boolean f() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            return this.f7768h == extendedFloatingActionButton.f7761w || extendedFloatingActionButton.getIcon() == null || TextUtils.isEmpty(extendedFloatingActionButton.getText());
        }

        @Override // pc.a, pc.g
        public final AnimatorSet g() {
            bc.g gVar = this.f15339f;
            if (gVar == null) {
                if (this.f15338e == null) {
                    this.f15338e = bc.g.b(this.f15335a, R.animator.mtrl_extended_fab_change_size_motion_spec);
                }
                gVar = this.f15338e;
                gVar.getClass();
            }
            boolean zG = gVar.g("width");
            t3.h<String, PropertyValuesHolder[]> hVar = gVar.f4771b;
            h hVar2 = this.f7767g;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            if (zG) {
                PropertyValuesHolder[] propertyValuesHolderArrE = gVar.e("width");
                propertyValuesHolderArrE[0].setFloatValues(extendedFloatingActionButton.getWidth(), hVar2.getWidth());
                hVar.put("width", propertyValuesHolderArrE);
            }
            if (gVar.g("height")) {
                PropertyValuesHolder[] propertyValuesHolderArrE2 = gVar.e("height");
                propertyValuesHolderArrE2[0].setFloatValues(extendedFloatingActionButton.getHeight(), hVar2.getHeight());
                hVar.put("height", propertyValuesHolderArrE2);
            }
            return h(gVar);
        }

        @Override // pc.g
        public final void onAnimationStart(Animator animator) {
            k2.c cVar = this.d;
            Animator animator2 = (Animator) cVar.f13208a;
            if (animator2 != null) {
                animator2.cancel();
            }
            cVar.f13208a = animator;
            boolean z10 = this.f7768h;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.f7761w = z10;
            extendedFloatingActionButton.setHorizontallyScrolling(true);
        }
    }

    public class f extends pc.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f7770g;

        public f(k2.c cVar) {
            super(ExtendedFloatingActionButton.this, cVar);
        }

        @Override // pc.g
        public final void a() {
            this.d.f13208a = null;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.f7756q = 0;
            if (this.f7770g) {
                return;
            }
            extendedFloatingActionButton.setVisibility(8);
        }

        @Override // pc.a, pc.g
        public final void b() {
            super.b();
            this.f7770g = true;
        }

        @Override // pc.g
        public final int c() {
            return R.animator.mtrl_extended_fab_hide_motion_spec;
        }

        @Override // pc.g
        public final void d() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // pc.g
        public final void e() {
        }

        @Override // pc.g
        public final boolean f() {
            c cVar = ExtendedFloatingActionButton.x;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            int visibility = extendedFloatingActionButton.getVisibility();
            int i10 = extendedFloatingActionButton.f7756q;
            if (visibility == 0) {
                if (i10 == 1) {
                    return true;
                }
            } else if (i10 != 2) {
                return true;
            }
            return false;
        }

        @Override // pc.g
        public final void onAnimationStart(Animator animator) {
            k2.c cVar = this.d;
            Animator animator2 = (Animator) cVar.f13208a;
            if (animator2 != null) {
                animator2.cancel();
            }
            cVar.f13208a = animator;
            this.f7770g = false;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.f7756q = 1;
        }
    }

    public class g extends pc.a {
        public g(k2.c cVar) {
            super(ExtendedFloatingActionButton.this, cVar);
        }

        @Override // pc.g
        public final void a() {
            this.d.f13208a = null;
            ExtendedFloatingActionButton.this.f7756q = 0;
        }

        @Override // pc.g
        public final int c() {
            return R.animator.mtrl_extended_fab_show_motion_spec;
        }

        @Override // pc.g
        public final void d() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.setAlpha(1.0f);
            extendedFloatingActionButton.setScaleY(1.0f);
            extendedFloatingActionButton.setScaleX(1.0f);
        }

        @Override // pc.g
        public final void e() {
        }

        @Override // pc.g
        public final boolean f() {
            c cVar = ExtendedFloatingActionButton.x;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            int visibility = extendedFloatingActionButton.getVisibility();
            int i10 = extendedFloatingActionButton.f7756q;
            if (visibility != 0) {
                if (i10 == 2) {
                    return true;
                }
            } else if (i10 != 1) {
                return true;
            }
            return false;
        }

        @Override // pc.g
        public final void onAnimationStart(Animator animator) {
            k2.c cVar = this.d;
            Animator animator2 = (Animator) cVar.f13208a;
            if (animator2 != null) {
                animator2.cancel();
            }
            cVar.f13208a = animator;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.f7756q = 2;
        }
    }

    public interface h {
        int getHeight();

        ViewGroup.LayoutParams getLayoutParams();

        int getWidth();
    }

    public ExtendedFloatingActionButton(Context context) {
        this(context, null);
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.extendedFloatingActionButtonStyle);
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet, int i10) {
        super(zc.a.a(context, attributeSet, i10, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon), attributeSet, i10);
        this.f7756q = 0;
        k2.c cVar = new k2.c();
        g gVar = new g(cVar);
        this.t = gVar;
        f fVar = new f(cVar);
        this.f7759u = fVar;
        this.f7761w = true;
        Context context2 = getContext();
        this.f7760v = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayD = i.d(context2, attributeSet, a0.a.f66n, i10, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon, new int[0]);
        bc.g gVarA = bc.g.a(context2, typedArrayD, 3);
        bc.g gVarA2 = bc.g.a(context2, typedArrayD, 2);
        bc.g gVarA3 = bc.g.a(context2, typedArrayD, 1);
        bc.g gVarA4 = bc.g.a(context2, typedArrayD, 4);
        k2.c cVar2 = new k2.c();
        e eVar = new e(cVar2, new a(), true);
        this.f7758s = eVar;
        e eVar2 = new e(cVar2, new b(), false);
        this.f7757r = eVar2;
        gVar.f15339f = gVarA;
        fVar.f15339f = gVarA2;
        eVar.f15339f = gVarA3;
        eVar2.f15339f = gVarA4;
        typedArrayD.recycle();
        setShapeAppearanceModel(new k(k.c(context2, attributeSet, i10, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon, k.f17230m)));
    }

    public static void d(ExtendedFloatingActionButton extendedFloatingActionButton, pc.a aVar) {
        if (aVar.f()) {
            return;
        }
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        if (!(n.f.c(extendedFloatingActionButton) && !extendedFloatingActionButton.isInEditMode())) {
            aVar.d();
            aVar.e();
            return;
        }
        extendedFloatingActionButton.measure(0, 0);
        AnimatorSet animatorSetG = aVar.g();
        animatorSetG.addListener(new pc.c(aVar));
        Iterator<Animator.AnimatorListener> it = aVar.f15337c.iterator();
        while (it.hasNext()) {
            animatorSetG.addListener(it.next());
        }
        animatorSetG.start();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<ExtendedFloatingActionButton> getBehavior() {
        return this.f7760v;
    }

    public int getCollapsedSize() {
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        return getIconSize() + (Math.min(n.d.f(this), n.d.e(this)) * 2);
    }

    public bc.g getExtendMotionSpec() {
        return this.f7758s.f15339f;
    }

    public bc.g getHideMotionSpec() {
        return this.f7759u.f15339f;
    }

    public bc.g getShowMotionSpec() {
        return this.t.f15339f;
    }

    public bc.g getShrinkMotionSpec() {
        return this.f7757r.f15339f;
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f7761w && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f7761w = false;
            this.f7757r.d();
        }
    }

    public void setExtendMotionSpec(bc.g gVar) {
        this.f7758s.f15339f = gVar;
    }

    public void setExtendMotionSpecResource(int i10) {
        setExtendMotionSpec(bc.g.b(getContext(), i10));
    }

    public void setExtended(boolean z10) {
        if (this.f7761w == z10) {
            return;
        }
        e eVar = z10 ? this.f7758s : this.f7757r;
        if (eVar.f()) {
            return;
        }
        eVar.d();
    }

    public void setHideMotionSpec(bc.g gVar) {
        this.f7759u.f15339f = gVar;
    }

    public void setHideMotionSpecResource(int i10) {
        setHideMotionSpec(bc.g.b(getContext(), i10));
    }

    public void setShowMotionSpec(bc.g gVar) {
        this.t.f15339f = gVar;
    }

    public void setShowMotionSpecResource(int i10) {
        setShowMotionSpec(bc.g.b(getContext(), i10));
    }

    public void setShrinkMotionSpec(bc.g gVar) {
        this.f7757r.f15339f = gVar;
    }

    public void setShrinkMotionSpecResource(int i10) {
        setShrinkMotionSpec(bc.g.b(getContext(), i10));
    }
}
