package com.google.android.material.appbar;

import alldocumentreader.office.viewer.filereader.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import cc.f;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import n4.j;
import n4.n;
import n4.s;
import n4.x;
import qc.i;

/* JADX INFO: loaded from: classes2.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Toolbar f7419c;
    public View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f7420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7422g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7424i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f7425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.material.internal.a f7426k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7427l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7428m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f7429n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f7430o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7431p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f7432q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ValueAnimator f7433r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f7434s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f7435u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f7436v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public x f7437w;

    public class a implements j {
        public a() {
        }

        @Override // n4.j
        public final x a(View view, x xVar) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.getClass();
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            x xVar2 = n.c.b(collapsingToolbarLayout) ? xVar : null;
            if (!Objects.equals(collapsingToolbarLayout.f7437w, xVar2)) {
                collapsingToolbarLayout.f7437w = xVar2;
                collapsingToolbarLayout.requestLayout();
            }
            return xVar.f14753a.c();
        }
    }

    public static class b extends FrameLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f7439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f7440b;

        public b() {
            super(-1, -1);
            this.f7439a = 0;
            this.f7440b = 0.5f;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7439a = 0;
            this.f7440b = 0.5f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.a.f64m);
            this.f7439a = typedArrayObtainStyledAttributes.getInt(0, 0);
            this.f7440b = typedArrayObtainStyledAttributes.getFloat(1, 0.5f);
            typedArrayObtainStyledAttributes.recycle();
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7439a = 0;
            this.f7440b = 0.5f;
        }
    }

    public class c implements AppBarLayout.b {
        public c() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.b
        public final void a(int i10) {
            int iN;
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f7436v = i10;
            x xVar = collapsingToolbarLayout.f7437w;
            int iD = xVar != null ? xVar.d() : 0;
            int childCount = collapsingToolbarLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = collapsingToolbarLayout.getChildAt(i11);
                b bVar = (b) childAt.getLayoutParams();
                f fVarC = CollapsingToolbarLayout.c(childAt);
                int i12 = bVar.f7439a;
                if (i12 != 1) {
                    if (i12 == 2) {
                        iN = Math.round((-i10) * bVar.f7440b);
                    }
                } else {
                    iN = a0.a.n(-i10, 0, ((collapsingToolbarLayout.getHeight() - CollapsingToolbarLayout.c(childAt).f5095b) - childAt.getHeight()) - ((FrameLayout.LayoutParams) ((b) childAt.getLayoutParams())).bottomMargin);
                }
                fVarC.b(iN);
            }
            collapsingToolbarLayout.e();
            if (collapsingToolbarLayout.f7430o != null && iD > 0) {
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                n.c.k(collapsingToolbarLayout);
            }
            int height = collapsingToolbarLayout.getHeight();
            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
            collapsingToolbarLayout.f7426k.m(Math.abs(i10) / ((height - n.c.d(collapsingToolbarLayout)) - iD));
        }
    }

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i10) {
        int i11;
        super(zc.a.a(context, attributeSet, i10, R.style.Widget_Design_CollapsingToolbar), attributeSet, i10);
        this.f7417a = true;
        this.f7425j = new Rect();
        this.t = -1;
        Context context2 = getContext();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.f7426k = aVar;
        aVar.I = bc.a.f4762e;
        aVar.i();
        TypedArray typedArrayD = i.d(context2, attributeSet, a0.a.f62l, i10, R.style.Widget_Design_CollapsingToolbar, new int[0]);
        int i12 = typedArrayD.getInt(3, 8388691);
        if (aVar.f7880g != i12) {
            aVar.f7880g = i12;
            aVar.i();
        }
        int i13 = typedArrayD.getInt(0, 8388627);
        if (aVar.f7881h != i13) {
            aVar.f7881h = i13;
            aVar.i();
        }
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(4, 0);
        this.f7424i = dimensionPixelSize;
        this.f7423h = dimensionPixelSize;
        this.f7422g = dimensionPixelSize;
        this.f7421f = dimensionPixelSize;
        if (typedArrayD.hasValue(7)) {
            this.f7421f = typedArrayD.getDimensionPixelSize(7, 0);
        }
        if (typedArrayD.hasValue(6)) {
            this.f7423h = typedArrayD.getDimensionPixelSize(6, 0);
        }
        if (typedArrayD.hasValue(8)) {
            this.f7422g = typedArrayD.getDimensionPixelSize(8, 0);
        }
        if (typedArrayD.hasValue(5)) {
            this.f7424i = typedArrayD.getDimensionPixelSize(5, 0);
        }
        this.f7427l = typedArrayD.getBoolean(15, true);
        setTitle(typedArrayD.getText(14));
        aVar.l(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        aVar.j(R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayD.hasValue(9)) {
            aVar.l(typedArrayD.getResourceId(9, 0));
        }
        if (typedArrayD.hasValue(1)) {
            aVar.j(typedArrayD.getResourceId(1, 0));
        }
        this.t = typedArrayD.getDimensionPixelSize(12, -1);
        if (typedArrayD.hasValue(10) && (i11 = typedArrayD.getInt(10, 1)) != aVar.W) {
            aVar.W = i11;
            Bitmap bitmap = aVar.A;
            if (bitmap != null) {
                bitmap.recycle();
                aVar.A = null;
            }
            aVar.i();
        }
        this.f7434s = typedArrayD.getInt(11, 600);
        setContentScrim(typedArrayD.getDrawable(2));
        setStatusBarScrim(typedArrayD.getDrawable(13));
        this.f7418b = typedArrayD.getResourceId(16, -1);
        typedArrayD.recycle();
        setWillNotDraw(false);
        a aVar2 = new a();
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.h.u(this, aVar2);
    }

    public static int b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public static f c(View view) {
        f fVar = (f) view.getTag(R.id.view_offset_helper);
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(view);
        view.setTag(R.id.view_offset_helper, fVar2);
        return fVar2;
    }

    public final void a() {
        if (this.f7417a) {
            Toolbar toolbar = null;
            this.f7419c = null;
            this.d = null;
            int i10 = this.f7418b;
            if (i10 != -1) {
                Toolbar toolbar2 = (Toolbar) findViewById(i10);
                this.f7419c = toolbar2;
                if (toolbar2 != null) {
                    ViewParent parent = toolbar2.getParent();
                    View view = toolbar2;
                    while (parent != this && parent != null) {
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                        parent = parent.getParent();
                        view = view;
                    }
                    this.d = view;
                }
            }
            if (this.f7419c == null) {
                int childCount = getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = getChildAt(i11);
                    if (childAt instanceof Toolbar) {
                        toolbar = (Toolbar) childAt;
                        break;
                    }
                }
                this.f7419c = toolbar;
            }
            d();
            this.f7417a = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    public final void d() {
        View view;
        if (!this.f7427l && (view = this.f7420e) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f7420e);
            }
        }
        if (!this.f7427l || this.f7419c == null) {
            return;
        }
        if (this.f7420e == null) {
            this.f7420e = new View(getContext());
        }
        if (this.f7420e.getParent() == null) {
            this.f7419c.addView(this.f7420e, -1, -1);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        a();
        if (this.f7419c == null && (drawable = this.f7429n) != null && this.f7431p > 0) {
            drawable.mutate().setAlpha(this.f7431p);
            this.f7429n.draw(canvas);
        }
        if (this.f7427l && this.f7428m) {
            this.f7426k.e(canvas);
        }
        if (this.f7430o == null || this.f7431p <= 0) {
            return;
        }
        x xVar = this.f7437w;
        int iD = xVar != null ? xVar.d() : 0;
        if (iD > 0) {
            this.f7430o.setBounds(0, -this.f7436v, getWidth(), iD - this.f7436v);
            this.f7430o.mutate().setAlpha(this.f7431p);
            this.f7430o.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x001d  */
    /* JADX WARN: Code duplicated, block: B:18:0x002d  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0018, code lost:
    
        r3 = true;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean drawChild(android.graphics.Canvas r5, android.view.View r6, long r7) {
        /*
            r4 = this;
            android.graphics.drawable.Drawable r0 = r4.f7429n
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L2d
            int r3 = r4.f7431p
            if (r3 <= 0) goto L2d
            android.view.View r3 = r4.d
            if (r3 == 0) goto L14
            if (r3 != r4) goto L11
            goto L14
        L11:
            if (r6 != r3) goto L1a
            goto L18
        L14:
            androidx.appcompat.widget.Toolbar r3 = r4.f7419c
            if (r6 != r3) goto L1a
        L18:
            r3 = 1
            goto L1b
        L1a:
            r3 = 0
        L1b:
            if (r3 == 0) goto L2d
            android.graphics.drawable.Drawable r0 = r0.mutate()
            int r3 = r4.f7431p
            r0.setAlpha(r3)
            android.graphics.drawable.Drawable r0 = r4.f7429n
            r0.draw(r5)
            r0 = 1
            goto L2e
        L2d:
            r0 = 0
        L2e:
            boolean r5 = super.drawChild(r5, r6, r7)
            if (r5 != 0) goto L38
            if (r0 == 0) goto L37
            goto L38
        L37:
            r1 = 0
        L38:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.CollapsingToolbarLayout.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f7430o;
        boolean zO = false;
        if (drawable != null && drawable.isStateful()) {
            zO = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f7429n;
        if (drawable2 != null && drawable2.isStateful()) {
            zO |= drawable2.setState(drawableState);
        }
        com.google.android.material.internal.a aVar = this.f7426k;
        if (aVar != null) {
            zO |= aVar.o(drawableState);
        }
        if (zO) {
            invalidate();
        }
    }

    public final void e() {
        if (this.f7429n == null && this.f7430o == null) {
            return;
        }
        setScrimsShown(getHeight() + this.f7436v < getScrimVisibleHeightTrigger());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new b();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    public int getCollapsedTitleGravity() {
        return this.f7426k.f7881h;
    }

    public Typeface getCollapsedTitleTypeface() {
        Typeface typeface = this.f7426k.f7892s;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public Drawable getContentScrim() {
        return this.f7429n;
    }

    public int getExpandedTitleGravity() {
        return this.f7426k.f7880g;
    }

    public int getExpandedTitleMarginBottom() {
        return this.f7424i;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f7423h;
    }

    public int getExpandedTitleMarginStart() {
        return this.f7421f;
    }

    public int getExpandedTitleMarginTop() {
        return this.f7422g;
    }

    public Typeface getExpandedTitleTypeface() {
        Typeface typeface = this.f7426k.t;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getMaxLines() {
        return this.f7426k.W;
    }

    public int getScrimAlpha() {
        return this.f7431p;
    }

    public long getScrimAnimationDuration() {
        return this.f7434s;
    }

    public int getScrimVisibleHeightTrigger() {
        int i10 = this.t;
        if (i10 >= 0) {
            return i10;
        }
        x xVar = this.f7437w;
        int iD = xVar != null ? xVar.d() : 0;
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        int iD2 = n.c.d(this);
        return iD2 > 0 ? Math.min((iD2 * 2) + iD, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.f7430o;
    }

    public CharSequence getTitle() {
        if (this.f7427l) {
            return this.f7426k.x;
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object parent = getParent();
        if (parent instanceof AppBarLayout) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            setFitsSystemWindows(n.c.b((View) parent));
            if (this.f7435u == null) {
                this.f7435u = new c();
            }
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            c cVar = this.f7435u;
            if (appBarLayout.f7396h == null) {
                appBarLayout.f7396h = new ArrayList();
            }
            if (cVar != null && !appBarLayout.f7396h.contains(cVar)) {
                appBarLayout.f7396h.add(cVar);
            }
            n.g.c(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        ViewParent parent = getParent();
        c cVar = this.f7435u;
        if (cVar != null && (parent instanceof AppBarLayout) && (arrayList = ((AppBarLayout) parent).f7396h) != null) {
            arrayList.remove(cVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View view;
        super.onLayout(z10, i10, i11, i12, i13);
        x xVar = this.f7437w;
        if (xVar != null) {
            int iD = xVar.d();
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = getChildAt(i14);
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                if (!n.c.b(childAt) && childAt.getTop() < iD) {
                    n.i(iD, childAt);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i15 = 0; i15 < childCount2; i15++) {
            f fVarC = c(getChildAt(i15));
            View view2 = fVarC.f5094a;
            fVarC.f5095b = view2.getTop();
            fVarC.f5096c = view2.getLeft();
        }
        boolean z11 = this.f7427l;
        com.google.android.material.internal.a aVar = this.f7426k;
        if (z11 && (view = this.f7420e) != null) {
            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
            boolean z12 = n.f.b(view) && this.f7420e.getVisibility() == 0;
            this.f7428m = z12;
            if (z12) {
                boolean z13 = n.d.d(this) == 1;
                View view3 = this.d;
                if (view3 == null) {
                    view3 = this.f7419c;
                }
                int height = ((getHeight() - c(view3).f5095b) - view3.getHeight()) - ((FrameLayout.LayoutParams) ((b) view3.getLayoutParams())).bottomMargin;
                View view4 = this.f7420e;
                Rect rect = this.f7425j;
                qc.a.a(this, view4, rect);
                int i16 = rect.left;
                Toolbar toolbar = this.f7419c;
                int titleMarginEnd = i16 + (z13 ? toolbar.getTitleMarginEnd() : toolbar.getTitleMarginStart());
                int titleMarginTop = this.f7419c.getTitleMarginTop() + rect.top + height;
                int i17 = rect.right;
                Toolbar toolbar2 = this.f7419c;
                int titleMarginStart = i17 - (z13 ? toolbar2.getTitleMarginStart() : toolbar2.getTitleMarginEnd());
                int titleMarginBottom = (rect.bottom + height) - this.f7419c.getTitleMarginBottom();
                Rect rect2 = aVar.f7878e;
                if (!(rect2.left == titleMarginEnd && rect2.top == titleMarginTop && rect2.right == titleMarginStart && rect2.bottom == titleMarginBottom)) {
                    rect2.set(titleMarginEnd, titleMarginTop, titleMarginStart, titleMarginBottom);
                    aVar.E = true;
                    aVar.h();
                }
                int i18 = z13 ? this.f7423h : this.f7421f;
                int i19 = rect.top + this.f7422g;
                int i20 = (i12 - i10) - (z13 ? this.f7421f : this.f7423h);
                int i21 = (i13 - i11) - this.f7424i;
                Rect rect3 = aVar.d;
                if (!(rect3.left == i18 && rect3.top == i19 && rect3.right == i20 && rect3.bottom == i21)) {
                    rect3.set(i18, i19, i20, i21);
                    aVar.E = true;
                    aVar.h();
                }
                aVar.i();
            }
        }
        if (this.f7419c != null) {
            if (this.f7427l && TextUtils.isEmpty(aVar.x)) {
                setTitle(this.f7419c.getTitle());
            }
            View view5 = this.d;
            if (view5 == null || view5 == this) {
                view5 = this.f7419c;
            }
            setMinimumHeight(b(view5));
        }
        e();
        int childCount3 = getChildCount();
        for (int i22 = 0; i22 < childCount3; i22++) {
            c(getChildAt(i22)).a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        a();
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        x xVar = this.f7437w;
        int iD = xVar != null ? xVar.d() : 0;
        if (mode != 0 || iD <= 0) {
            return;
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iD, 1073741824));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        Drawable drawable = this.f7429n;
        if (drawable != null) {
            drawable.setBounds(0, 0, i10, i11);
        }
    }

    public void setCollapsedTitleGravity(int i10) {
        com.google.android.material.internal.a aVar = this.f7426k;
        if (aVar.f7881h != i10) {
            aVar.f7881h = i10;
            aVar.i();
        }
    }

    public void setCollapsedTitleTextAppearance(int i10) {
        this.f7426k.j(i10);
    }

    public void setCollapsedTitleTextColor(int i10) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.f7426k.k(colorStateList);
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        com.google.android.material.internal.a aVar = this.f7426k;
        sc.a aVar2 = aVar.f7895w;
        boolean z10 = true;
        if (aVar2 != null) {
            aVar2.f16049c = true;
        }
        if (aVar.f7892s != typeface) {
            aVar.f7892s = typeface;
        } else {
            z10 = false;
        }
        if (z10) {
            aVar.i();
        }
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.f7429n;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f7429n = drawableMutate;
            if (drawableMutate != null) {
                drawableMutate.setBounds(0, 0, getWidth(), getHeight());
                this.f7429n.setCallback(this);
                this.f7429n.setAlpha(this.f7431p);
            }
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.k(this);
        }
    }

    public void setContentScrimColor(int i10) {
        setContentScrim(new ColorDrawable(i10));
    }

    public void setContentScrimResource(int i10) {
        Context context = getContext();
        Object obj = androidx.core.content.a.f3557a;
        setContentScrim(androidx.core.content.a.c.b(context, i10));
    }

    public void setExpandedTitleColor(int i10) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setExpandedTitleGravity(int i10) {
        com.google.android.material.internal.a aVar = this.f7426k;
        if (aVar.f7880g != i10) {
            aVar.f7880g = i10;
            aVar.i();
        }
    }

    public void setExpandedTitleMarginBottom(int i10) {
        this.f7424i = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i10) {
        this.f7423h = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i10) {
        this.f7421f = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i10) {
        this.f7422g = i10;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i10) {
        this.f7426k.l(i10);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        com.google.android.material.internal.a aVar = this.f7426k;
        if (aVar.f7884k != colorStateList) {
            aVar.f7884k = colorStateList;
            aVar.i();
        }
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        com.google.android.material.internal.a aVar = this.f7426k;
        sc.a aVar2 = aVar.f7894v;
        boolean z10 = true;
        if (aVar2 != null) {
            aVar2.f16049c = true;
        }
        if (aVar.t != typeface) {
            aVar.t = typeface;
        } else {
            z10 = false;
        }
        if (z10) {
            aVar.i();
        }
    }

    public void setMaxLines(int i10) {
        com.google.android.material.internal.a aVar = this.f7426k;
        if (i10 != aVar.W) {
            aVar.W = i10;
            Bitmap bitmap = aVar.A;
            if (bitmap != null) {
                bitmap.recycle();
                aVar.A = null;
            }
            aVar.i();
        }
    }

    public void setScrimAlpha(int i10) {
        Toolbar toolbar;
        if (i10 != this.f7431p) {
            if (this.f7429n != null && (toolbar = this.f7419c) != null) {
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                n.c.k(toolbar);
            }
            this.f7431p = i10;
            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
            n.c.k(this);
        }
    }

    public void setScrimAnimationDuration(long j10) {
        this.f7434s = j10;
    }

    public void setScrimVisibleHeightTrigger(int i10) {
        if (this.t != i10) {
            this.t = i10;
            e();
        }
    }

    public void setScrimsShown(boolean z10) {
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        boolean z11 = n.f.c(this) && !isInEditMode();
        if (this.f7432q != z10) {
            int i10 = FunctionEval.FunctionID.EXTERNAL_FUNC;
            if (z11) {
                if (!z10) {
                    i10 = 0;
                }
                a();
                ValueAnimator valueAnimator = this.f7433r;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.f7433r = valueAnimator2;
                    valueAnimator2.setDuration(this.f7434s);
                    this.f7433r.setInterpolator(i10 > this.f7431p ? bc.a.f4761c : bc.a.d);
                    this.f7433r.addUpdateListener(new cc.b(this));
                } else if (valueAnimator.isRunning()) {
                    this.f7433r.cancel();
                }
                this.f7433r.setIntValues(this.f7431p, i10);
                this.f7433r.start();
            } else {
                setScrimAlpha(z10 ? FunctionEval.FunctionID.EXTERNAL_FUNC : 0);
            }
            this.f7432q = z10;
        }
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.f7430o;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f7430o = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f7430o.setState(getDrawableState());
                }
                Drawable drawable3 = this.f7430o;
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                h4.a.c(drawable3, n.d.d(this));
                this.f7430o.setVisible(getVisibility() == 0, false);
                this.f7430o.setCallback(this);
                this.f7430o.setAlpha(this.f7431p);
            }
            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
            n.c.k(this);
        }
    }

    public void setStatusBarScrimColor(int i10) {
        setStatusBarScrim(new ColorDrawable(i10));
    }

    public void setStatusBarScrimResource(int i10) {
        Context context = getContext();
        Object obj = androidx.core.content.a.f3557a;
        setStatusBarScrim(androidx.core.content.a.c.b(context, i10));
    }

    public void setTitle(CharSequence charSequence) {
        com.google.android.material.internal.a aVar = this.f7426k;
        if (charSequence == null || !TextUtils.equals(aVar.x, charSequence)) {
            aVar.x = charSequence;
            aVar.f7896y = null;
            Bitmap bitmap = aVar.A;
            if (bitmap != null) {
                bitmap.recycle();
                aVar.A = null;
            }
            aVar.i();
        }
        setContentDescription(getTitle());
    }

    public void setTitleEnabled(boolean z10) {
        if (z10 != this.f7427l) {
            this.f7427l = z10;
            setContentDescription(getTitle());
            d();
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f7430o;
        if (drawable != null && drawable.isVisible() != z10) {
            this.f7430o.setVisible(z10, false);
        }
        Drawable drawable2 = this.f7429n;
        if (drawable2 == null || drawable2.isVisible() == z10) {
            return;
        }
        this.f7429n.setVisible(z10, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f7429n || drawable == this.f7430o;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new b();
    }
}
