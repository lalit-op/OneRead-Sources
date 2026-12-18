package androidx.appcompat.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements c0, n4.g, n4.h {
    public static final int[] B = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public final n4.i A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ContentFrameLayout f1920c;
    public ActionBarContainer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d0 f1921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f1922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1924h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1925i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1926j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1927k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1928l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1929m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f1930n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f1931o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f1932p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public n4.x f1933q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public n4.x f1934r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public n4.x f1935s;
    public n4.x t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public d f1936u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public OverScroller f1937v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ViewPropertyAnimator f1938w;
    public final a x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final b f1939y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final c f1940z;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f1938w = null;
            actionBarOverlayLayout.f1927k = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f1938w = null;
            actionBarOverlayLayout.f1927k = false;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.q();
            actionBarOverlayLayout.f1938w = actionBarOverlayLayout.d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.x);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.q();
            actionBarOverlayLayout.f1938w = actionBarOverlayLayout.d.animate().translationY(-actionBarOverlayLayout.d.getHeight()).setListener(actionBarOverlayLayout.x);
        }
    }

    public interface d {
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e() {
            super(-1, -1);
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1919b = 0;
        this.f1930n = new Rect();
        this.f1931o = new Rect();
        this.f1932p = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        n4.x xVar = n4.x.f14752b;
        this.f1933q = xVar;
        this.f1934r = xVar;
        this.f1935s = xVar;
        this.t = xVar;
        this.x = new a();
        this.f1939y = new b();
        this.f1940z = new c();
        r(context);
        this.A = new n4.i(0);
    }

    public static boolean p(FrameLayout frameLayout, Rect rect, boolean z10) {
        boolean z11;
        e eVar = (e) frameLayout.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
        int i11 = rect.left;
        if (i10 != i11) {
            ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i11;
            z11 = true;
        } else {
            z11 = false;
        }
        int i12 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        int i13 = rect.top;
        if (i12 != i13) {
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = i13;
            z11 = true;
        }
        int i14 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
        int i15 = rect.right;
        if (i14 != i15) {
            ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i15;
            z11 = true;
        }
        if (z10) {
            int i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i17;
                return true;
            }
        }
        return z11;
    }

    @Override // androidx.appcompat.widget.c0
    public final boolean a() {
        s();
        return this.f1921e.a();
    }

    @Override // androidx.appcompat.widget.c0
    public final void b() {
        s();
        this.f1921e.b();
    }

    @Override // androidx.appcompat.widget.c0
    public final boolean c() {
        s();
        return this.f1921e.c();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.c0
    public final void d(androidx.appcompat.view.menu.g gVar, b0.j.c cVar) {
        s();
        this.f1921e.d(gVar, cVar);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f1922f == null || this.f1923g) {
            return;
        }
        if (this.d.getVisibility() == 0) {
            translationY = (int) (this.d.getTranslationY() + this.d.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.f1922f.setBounds(0, translationY, getWidth(), this.f1922f.getIntrinsicHeight() + translationY);
        this.f1922f.draw(canvas);
    }

    @Override // androidx.appcompat.widget.c0
    public final boolean e() {
        s();
        return this.f1921e.e();
    }

    @Override // androidx.appcompat.widget.c0
    public final boolean f() {
        s();
        return this.f1921e.f();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.c0
    public final boolean g() {
        s();
        return this.f1921e.g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        n4.i iVar = this.A;
        return iVar.f14730c | iVar.f14729b;
    }

    public CharSequence getTitle() {
        s();
        return this.f1921e.getTitle();
    }

    @Override // androidx.appcompat.widget.c0
    public final void h(int i10) {
        s();
        if (i10 == 2) {
            this.f1921e.r();
        } else if (i10 == 5) {
            this.f1921e.s();
        } else {
            if (i10 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.c0
    public final void i() {
        s();
        this.f1921e.h();
    }

    @Override // n4.g
    public final void j(int i10, View view) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // n4.h
    public final void k(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        l(view, i10, i11, i12, i13, i14);
    }

    @Override // n4.g
    public final void l(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // n4.g
    public final boolean m(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    @Override // n4.g
    public final void n(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // n4.g
    public final void o(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        s();
        n4.x xVarH = n4.x.h(windowInsets, null);
        boolean zP = p(this.d, new Rect(xVarH.b(), xVarH.d(), xVarH.c(), xVarH.a()), false);
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        Rect rect = this.f1930n;
        n4.n.h.b(this, xVarH, rect);
        int i10 = rect.left;
        int i11 = rect.top;
        int i12 = rect.right;
        int i13 = rect.bottom;
        n4.x.k kVar = xVarH.f14753a;
        n4.x xVarI = kVar.i(i10, i11, i12, i13);
        this.f1933q = xVarI;
        boolean z10 = true;
        if (!this.f1934r.equals(xVarI)) {
            this.f1934r = this.f1933q;
            zP = true;
        }
        Rect rect2 = this.f1931o;
        if (rect2.equals(rect)) {
            z10 = zP;
        } else {
            rect2.set(rect);
        }
        if (z10) {
            requestLayout();
        }
        return kVar.a().f14753a.c().f14753a.b().g();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        r(getContext());
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        n4.n.g.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int measuredHeight;
        n4.x.e cVar;
        n4.x xVarB;
        s();
        measureChildWithMargins(this.d, i10, 0, i11, 0);
        e eVar = (e) this.d.getLayoutParams();
        int iMax = Math.max(0, this.d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.d.getMeasuredState());
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        boolean z10 = (n4.n.c.g(this) & 256) != 0;
        if (z10) {
            measuredHeight = this.f1918a;
            if (this.f1925i && this.d.getTabContainer() != null) {
                measuredHeight += this.f1918a;
            }
        } else {
            measuredHeight = this.d.getVisibility() != 8 ? this.d.getMeasuredHeight() : 0;
        }
        Rect rect = this.f1930n;
        Rect rect2 = this.f1932p;
        rect2.set(rect);
        n4.x xVar = this.f1933q;
        this.f1935s = xVar;
        if (this.f1924h || z10) {
            g4.b bVarA = g4.b.a(xVar.b(), this.f1935s.d() + measuredHeight, this.f1935s.c(), this.f1935s.a() + 0);
            n4.x xVar2 = this.f1935s;
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 30) {
                cVar = new n4.x.d(xVar2);
            } else {
                cVar = i12 >= 29 ? new n4.x.c(xVar2) : new n4.x.b(xVar2);
            }
            cVar.d(bVarA);
            xVarB = cVar.b();
        } else {
            rect2.top += measuredHeight;
            rect2.bottom += 0;
            xVarB = xVar.f14753a.i(0, measuredHeight, 0, 0);
        }
        this.f1935s = xVarB;
        p(this.f1920c, rect2, true);
        if (!this.t.equals(this.f1935s)) {
            n4.x xVar3 = this.f1935s;
            this.t = xVar3;
            n4.n.b(this.f1920c, xVar3);
        }
        measureChildWithMargins(this.f1920c, i10, 0, i11, 0);
        e eVar2 = (e) this.f1920c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f1920c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f1920c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1920c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i10, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f1926j || !z10) {
            return false;
        }
        this.f1937v.fling(0, 0, 0, (int) f11, 0, 0, Integer.MIN_VALUE, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER);
        if (this.f1937v.getFinalY() > this.d.getHeight()) {
            q();
            this.f1940z.run();
        } else {
            q();
            this.f1939y.run();
        }
        this.f1927k = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f1928l + i11;
        this.f1928l = i14;
        setActionBarHideOffset(i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        b0.v vVar;
        w0.g gVar;
        this.A.f14729b = i10;
        this.f1928l = getActionBarHideOffset();
        q();
        d dVar = this.f1936u;
        if (dVar == null || (gVar = (vVar = (b0.v) dVar).t) == null) {
            return;
        }
        gVar.a();
        vVar.t = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.d.getVisibility() != 0) {
            return false;
        }
        return this.f1926j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f1926j || this.f1927k) {
            return;
        }
        if (this.f1928l <= this.d.getHeight()) {
            q();
            postDelayed(this.f1939y, 600L);
        } else {
            q();
            postDelayed(this.f1940z, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        s();
        int i11 = this.f1929m ^ i10;
        this.f1929m = i10;
        boolean z10 = (i10 & 4) == 0;
        boolean z11 = (i10 & 256) != 0;
        d dVar = this.f1936u;
        if (dVar != null) {
            ((b0.v) dVar).f4667p = !z11;
            if (z10 || !z11) {
                b0.v vVar = (b0.v) dVar;
                if (vVar.f4668q) {
                    vVar.f4668q = false;
                    vVar.v(true);
                }
            } else {
                b0.v vVar2 = (b0.v) dVar;
                if (!vVar2.f4668q) {
                    vVar2.f4668q = true;
                    vVar2.v(true);
                }
            }
        }
        if ((i11 & 256) == 0 || this.f1936u == null) {
            return;
        }
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        n4.n.g.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f1919b = i10;
        d dVar = this.f1936u;
        if (dVar != null) {
            ((b0.v) dVar).f4666o = i10;
        }
    }

    public final void q() {
        removeCallbacks(this.f1939y);
        removeCallbacks(this.f1940z);
        ViewPropertyAnimator viewPropertyAnimator = this.f1938w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void r(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(B);
        this.f1918a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f1922f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f1923g = context.getApplicationInfo().targetSdkVersion < 19;
        this.f1937v = new OverScroller(context);
    }

    public final void s() {
        d0 wrapper;
        if (this.f1920c == null) {
            this.f1920c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof d0) {
                wrapper = (d0) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f1921e = wrapper;
        }
    }

    public void setActionBarHideOffset(int i10) {
        q();
        this.d.setTranslationY(-Math.max(0, Math.min(i10, this.d.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f1936u = dVar;
        if (getWindowToken() != null) {
            ((b0.v) this.f1936u).f4666o = this.f1919b;
            int i10 = this.f1929m;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
                n4.n.g.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f1925i = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f1926j) {
            this.f1926j = z10;
            if (z10) {
                return;
            }
            q();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i10) {
        s();
        this.f1921e.setIcon(i10);
    }

    public void setIcon(Drawable drawable) {
        s();
        this.f1921e.setIcon(drawable);
    }

    public void setLogo(int i10) {
        s();
        this.f1921e.m(i10);
    }

    public void setOverlayMode(boolean z10) {
        this.f1924h = z10;
        this.f1923g = z10 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // androidx.appcompat.widget.c0
    public void setWindowCallback(Window.Callback callback) {
        s();
        this.f1921e.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.c0
    public void setWindowTitle(CharSequence charSequence) {
        s();
        this.f1921e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
