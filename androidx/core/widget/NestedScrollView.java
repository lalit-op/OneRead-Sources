package androidx.core.widget;

import a.j;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n4.e;
import n4.f;
import n4.h;
import n4.i;
import n4.n;
import n4.s;
import p4.d;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements h, e {
    public static final a A = new a();
    public static final int[] B = {R.attr.fillViewport};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f3572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public OverScroller f3573c;
    public final EdgeEffect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EdgeEffect f3574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f3578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3579j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public VelocityTracker f3580k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3581l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3582m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3583n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3584o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3585p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3586q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int[] f3587r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f3588s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3589u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public c f3590v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final i f3591w;
    public final f x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f3592y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public b f3593z;

    public static class a extends n4.a {
        @Override // n4.a
        public final void c(View view, AccessibilityEvent accessibilityEvent) {
            super.c(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            accessibilityEvent.setMaxScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setMaxScrollY(nestedScrollView.getScrollRange());
        }

        @Override // n4.a
        public final void d(View view, o4.b bVar) {
            int scrollRange;
            View.AccessibilityDelegate accessibilityDelegate = this.f14715a;
            AccessibilityNodeInfo accessibilityNodeInfo = bVar.f14968a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            bVar.g(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            accessibilityNodeInfo.setScrollable(true);
            if (nestedScrollView.getScrollY() > 0) {
                bVar.b(o4.b.a.f14975i);
                bVar.b(o4.b.a.f14979m);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                bVar.b(o4.b.a.f14974h);
                bVar.b(o4.b.a.f14980n);
            }
        }

        @Override // n4.a
        public final boolean g(View view, int i10, Bundle bundle) {
            if (super.g(view, i10, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            if (i10 != 4096) {
                if (i10 == 8192 || i10 == 16908344) {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.t(0 - nestedScrollView.getScrollX(), iMax - nestedScrollView.getScrollY(), true);
                    return true;
                }
                if (i10 != 16908346) {
                    return false;
                }
            }
            int iMin = Math.min(nestedScrollView.getScrollY() + ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.t(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), true);
            return true;
        }
    }

    public interface b {
        void a(NestedScrollView nestedScrollView);
    }

    public static class c extends View.BaseSavedState {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3594a;

        public class a implements Parcelable.Creator<c> {
            @Override // android.os.Parcelable.Creator
            public final c createFromParcel(Parcel parcel) {
                return new c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final c[] newArray(int i10) {
                return new c[i10];
            }
        }

        public c(Parcel parcel) {
            super(parcel);
            this.f3594a = parcel.readInt();
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("HorizontalScrollView.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" scrollPosition=");
            return j.j(sb2, this.f3594a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f3594a);
        }
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, alldocumentreader.office.viewer.filereader.R.attr.nestedScrollViewStyle);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3572b = new Rect();
        this.f3576g = true;
        this.f3577h = false;
        this.f3578i = null;
        this.f3579j = false;
        this.f3582m = true;
        this.f3586q = -1;
        this.f3587r = new int[2];
        this.f3588s = new int[2];
        this.d = j4.a.a() ? d.a.a(context, attributeSet) : new EdgeEffect(context);
        this.f3574e = j4.a.a() ? d.a.a(context, attributeSet) : new EdgeEffect(context);
        this.f3573c = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f3583n = viewConfiguration.getScaledTouchSlop();
        this.f3584o = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3585p = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, B, i10, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f3591w = new i(0);
        this.x = new f(this);
        setNestedScrollingEnabled(true);
        n.m(this, A);
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f3592y == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f3592y = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f3592y;
    }

    public static boolean h(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && h((View) parent, view2);
    }

    public final boolean a(int i10) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i10);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !i(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i10 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i10 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i10 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            c(maxScrollAmount);
        } else {
            Rect rect = this.f3572b;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            c(b(rect));
            viewFindNextFocus.requestFocus(i10);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && (!i(viewFindFocus, 0, getHeight()))) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i10);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i10, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, layoutParams);
    }

    public final int b(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i10 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i11 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i10 - verticalFadingEdgeLength : i10;
        int i12 = rect.bottom;
        if (i12 > i11 && rect.top > scrollY) {
            return Math.min((rect.height() > height ? rect.top - scrollY : rect.bottom - i11) + 0, (childAt.getBottom() + layoutParams.bottomMargin) - i10);
        }
        if (rect.top >= scrollY || i12 >= i11) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i11 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    public final void c(int i10) {
        if (i10 != 0) {
            if (this.f3582m) {
                t(0, i10, false);
            } else {
                scrollBy(0, i10);
            }
        }
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078 A[PHI: r0
  0x0078: PHI (r0v12 android.widget.EdgeEffect) = (r0v11 android.widget.EdgeEffect), (r0v13 android.widget.EdgeEffect) binds: [B:20:0x0076, B:17:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public final void computeScroll() {
        EdgeEffect edgeEffect;
        if (this.f3573c.isFinished()) {
            return;
        }
        this.f3573c.computeScrollOffset();
        int currY = this.f3573c.getCurrY();
        int i10 = currY - this.f3589u;
        this.f3589u = currY;
        int[] iArr = this.f3588s;
        boolean z10 = false;
        iArr[1] = 0;
        this.x.d(0, i10, iArr, null, 1);
        int i11 = i10 - iArr[1];
        int scrollRange = getScrollRange();
        if (i11 != 0) {
            int scrollY = getScrollY();
            r(i11, getScrollX(), scrollY, scrollRange);
            int scrollY2 = getScrollY() - scrollY;
            int i12 = i11 - scrollY2;
            iArr[1] = 0;
            this.x.f(0, scrollY2, 0, i12, this.f3587r, 1, iArr);
            i11 = i12 - iArr[1];
        }
        if (i11 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                z10 = true;
            }
            if (z10) {
                if (i11 < 0) {
                    edgeEffect = this.d;
                    if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.f3573c.getCurrVelocity());
                    }
                } else {
                    edgeEffect = this.f3574e;
                    if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.f3573c.getCurrVelocity());
                    }
                }
            }
            this.f3573c.abortAnimation();
            w(1);
        }
        if (this.f3573c.isFinished()) {
            w(1);
        } else {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.k(this);
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    public final void d() {
        this.f3579j = false;
        VelocityTracker velocityTracker = this.f3580k;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3580k = null;
        }
        w(0);
        this.d.onRelease();
        this.f3574e.onRelease();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || e(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.x.a(f10, f11, z10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return this.x.b(f10, f11);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.x.d(i10, i11, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.x.f(i10, i11, i12, i13, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.d;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft() + 0;
            } else {
                paddingLeft = 0;
            }
            if (getClipToPadding()) {
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                n.c.k(this);
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.f3574e;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (getClipToPadding()) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = 0 + getPaddingLeft();
        }
        if (getClipToPadding()) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
            n.c.k(this);
        }
        canvas.restoreToCount(iSave2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0033  */
    public final boolean e(KeyEvent keyEvent) {
        boolean z10;
        Rect rect = this.f3572b;
        rect.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (!z10) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, ShapeTypes.DOUBLE_WAVE);
            return (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(ShapeTypes.DOUBLE_WAVE)) ? false : true;
        }
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 19) {
            return !keyEvent.isAltPressed() ? a(33) : g(33);
        }
        if (keyCode == 20) {
            return !keyEvent.isAltPressed() ? a(ShapeTypes.DOUBLE_WAVE) : g(ShapeTypes.DOUBLE_WAVE);
        }
        if (keyCode != 62) {
            return false;
        }
        int i10 = keyEvent.isShiftPressed() ? 33 : ShapeTypes.DOUBLE_WAVE;
        boolean z11 = i10 == 130;
        int height = getHeight();
        if (z11) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt2 = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt2.getBottom() + ((FrameLayout.LayoutParams) childAt2.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i11 = rect.top;
        int i12 = height + i11;
        rect.bottom = i12;
        s(i10, i11, i12);
        return false;
    }

    public final void f(int i10) {
        if (getChildCount() > 0) {
            this.f3573c.fling(getScrollX(), getScrollY(), 0, i10, 0, 0, Integer.MIN_VALUE, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, 0, 0);
            u(2, 1);
            this.f3589u = getScrollY();
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.k(this);
        }
    }

    public final boolean g(int i10) {
        int childCount;
        boolean z10 = i10 == 130;
        int height = getHeight();
        Rect rect = this.f3572b;
        rect.top = 0;
        rect.bottom = height;
        if (z10 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            rect.bottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.top = rect.bottom - height;
        }
        return s(i10, rect.top, rect.bottom);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        i iVar = this.f3591w;
        return iVar.f14730c | iVar.f14729b;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.x.h(0);
    }

    public final boolean i(View view, int i10, int i11) {
        Rect rect = this.f3572b;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i10 >= getScrollY() && rect.top - i10 <= getScrollY() + i11;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.x.d;
    }

    @Override // n4.g
    public final void j(int i10, View view) {
        i iVar = this.f3591w;
        if (i10 == 1) {
            iVar.f14730c = 0;
        } else {
            iVar.f14729b = 0;
        }
        w(i10);
    }

    @Override // n4.h
    public final void k(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        p(i13, i14, iArr);
    }

    @Override // n4.g
    public final void l(View view, int i10, int i11, int i12, int i13, int i14) {
        p(i13, i14, null);
    }

    @Override // n4.g
    public final boolean m(View view, View view2, int i10, int i11) {
        return (i10 & 2) != 0;
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i10, int i11) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // n4.g
    public final void n(View view, View view2, int i10, int i11) {
        i iVar = this.f3591w;
        if (i11 == 1) {
            iVar.f14730c = i10;
        } else {
            iVar.f14729b = i10;
        }
        u(2, i11);
    }

    @Override // n4.g
    public final void o(View view, int i10, int i11, int[] iArr, int i12) {
        this.x.d(i10, i11, iArr, null, i12);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3577h = false;
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.f3579j) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                int verticalScrollFactorCompat = (int) (axisValue * getVerticalScrollFactorCompat());
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i10 = scrollY - verticalScrollFactorCompat;
                if (i10 < 0) {
                    scrollRange = 0;
                } else if (i10 <= scrollRange) {
                    scrollRange = i10;
                }
                if (scrollRange != scrollY) {
                    super.scrollTo(getScrollX(), scrollRange);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e5  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        int action = motionEvent.getAction();
        boolean z11 = true;
        if (action == 2 && this.f3579j) {
            return true;
        }
        int i10 = action & FunctionEval.FunctionID.EXTERNAL_FUNC;
        if (i10 == 0) {
            int y7 = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y7 < childAt.getTop() - scrollY || y7 >= childAt.getBottom() - scrollY || x < childAt.getLeft() || x >= childAt.getRight()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            if (z10) {
                this.f3575f = y7;
                this.f3586q = motionEvent.getPointerId(0);
                VelocityTracker velocityTracker2 = this.f3580k;
                if (velocityTracker2 == null) {
                    this.f3580k = VelocityTracker.obtain();
                } else {
                    velocityTracker2.clear();
                }
                this.f3580k.addMovement(motionEvent);
                this.f3573c.computeScrollOffset();
                if (!v(motionEvent) && this.f3573c.isFinished()) {
                    z11 = false;
                }
                this.f3579j = z11;
                u(2, 0);
            } else {
                if (!v(motionEvent) && this.f3573c.isFinished()) {
                    z11 = false;
                }
                this.f3579j = z11;
                VelocityTracker velocityTracker3 = this.f3580k;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f3580k = null;
                }
            }
        } else if (i10 == 1) {
            this.f3579j = false;
            this.f3586q = -1;
            velocityTracker = this.f3580k;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f3580k = null;
            }
            if (this.f3573c.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                n.c.k(this);
            }
            w(0);
        } else if (i10 == 2) {
            int i11 = this.f3586q;
            if (i11 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i11);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i11 + " in onInterceptTouchEvent");
                } else {
                    int y10 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y10 - this.f3575f) > this.f3583n && (2 & getNestedScrollAxes()) == 0) {
                        this.f3579j = true;
                        this.f3575f = y10;
                        if (this.f3580k == null) {
                            this.f3580k = VelocityTracker.obtain();
                        }
                        this.f3580k.addMovement(motionEvent);
                        this.t = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i10 == 3) {
            this.f3579j = false;
            this.f3586q = -1;
            velocityTracker = this.f3580k;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f3580k = null;
            }
            if (this.f3573c.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap<View, s> weakHashMap2 = n.f14736a;
                n.c.k(this);
            }
            w(0);
        } else if (i10 == 6) {
            q(motionEvent);
        }
        return this.f3579j;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredHeight;
        super.onLayout(z10, i10, i11, i12, i13);
        int i14 = 0;
        this.f3576g = false;
        View view = this.f3578i;
        if (view != null && h(view, this)) {
            View view2 = this.f3578i;
            Rect rect = this.f3572b;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iB = b(rect);
            if (iB != 0) {
                scrollBy(0, iB);
            }
        }
        this.f3578i = null;
        if (!this.f3577h) {
            if (this.f3590v != null) {
                scrollTo(getScrollX(), this.f3590v.f3594a);
                this.f3590v = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i14 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i14 != scrollY) {
                scrollTo(getScrollX(), i14);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f3577h = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f3581l && View.MeasureSpec.getMode(i11) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (z10) {
            return false;
        }
        dispatchNestedFling(0.0f, f11, true);
        f((int) f11);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        o(view, i10, i11, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        p(i13, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        n(view, view2, i10, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i10, int i11, boolean z10, boolean z11) {
        super.scrollTo(i10, i11);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (i10 == 2) {
            i10 = ShapeTypes.DOUBLE_WAVE;
        } else if (i10 == 1) {
            i10 = 33;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        View viewFindNextFocus = rect == null ? focusFinder.findNextFocus(this, null, i10) : focusFinder.findNextFocusFromRect(this, rect, i10);
        if (viewFindNextFocus == null || (true ^ i(viewFindNextFocus, 0, getHeight()))) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i10, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.getSuperState());
        this.f3590v = cVar;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f3594a = getScrollY();
        return cVar;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        b bVar = this.f3593z;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !i(viewFindFocus, 0, i13)) {
            return;
        }
        Rect rect = this.f3572b;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        c(b(rect));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        return m(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        j(0, view);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0243  */
    /* JADX WARN: Code duplicated, block: B:108:0x024b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0203  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        boolean z10;
        int i10;
        int i11;
        float f10;
        float fB;
        EdgeEffect edgeEffect;
        boolean z11;
        if (this.f3580k == null) {
            this.f3580k = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.t = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f11 = 0.0f;
        motionEventObtain.offsetLocation(0.0f, this.t);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect2 = this.f3574e;
            EdgeEffect edgeEffect3 = this.d;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f3580k;
                velocityTracker.computeCurrentVelocity(1000, this.f3585p);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f3586q);
                if (Math.abs(yVelocity) >= this.f3584o) {
                    if (d.a(edgeEffect3) != 0.0f) {
                        i10 = yVelocity;
                        edgeEffect2 = edgeEffect3;
                    } else {
                        if (d.a(edgeEffect2) != 0.0f) {
                            i10 = -yVelocity;
                        } else {
                            z10 = false;
                        }
                        if (!z10) {
                            i11 = -yVelocity;
                            f10 = i11;
                            if (!dispatchNestedPreFling(0.0f, f10)) {
                                dispatchNestedFling(0.0f, f10, true);
                                f(i11);
                            }
                        }
                    }
                    edgeEffect2.onAbsorb(i10);
                    z10 = true;
                    if (!z10) {
                        i11 = -yVelocity;
                        f10 = i11;
                        if (!dispatchNestedPreFling(0.0f, f10)) {
                            dispatchNestedFling(0.0f, f10, true);
                            f(i11);
                        }
                    }
                } else if (this.f3573c.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap<View, s> weakHashMap = n.f14736a;
                    n.c.k(this);
                }
                this.f3586q = -1;
                d();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f3586q);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f3586q + " in onTouchEvent");
                } else {
                    int y7 = (int) motionEvent.getY(iFindPointerIndex);
                    int i12 = this.f3575f - y7;
                    float x = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i12 / getHeight();
                    if (d.a(edgeEffect3) != 0.0f) {
                        fB = -d.b(edgeEffect3, -height, x);
                        if (d.a(edgeEffect3) == 0.0f) {
                            edgeEffect = edgeEffect3;
                            edgeEffect.onRelease();
                        }
                        f11 = fB;
                    } else if (d.a(edgeEffect2) != 0.0f) {
                        fB = d.b(edgeEffect2, height, 1.0f - x);
                        if (d.a(edgeEffect2) == 0.0f) {
                            edgeEffect = edgeEffect2;
                            edgeEffect.onRelease();
                        }
                        f11 = fB;
                    }
                    int iRound = Math.round(f11 * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    int i13 = i12 - iRound;
                    if (!this.f3579j && Math.abs(i13) > this.f3583n) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f3579j = true;
                        int i14 = this.f3583n;
                        i13 = i13 > 0 ? i13 - i14 : i13 + i14;
                    }
                    if (this.f3579j) {
                        boolean zD = this.x.d(0, i13, this.f3588s, this.f3587r, 0);
                        int[] iArr = this.f3588s;
                        int[] iArr2 = this.f3587r;
                        if (zD) {
                            i13 -= iArr[1];
                            this.t += iArr2[1];
                        }
                        this.f3575f = y7 - iArr2[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        int overScrollMode = getOverScrollMode();
                        boolean z12 = overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0);
                        boolean z13 = r(i13, 0, getScrollY(), scrollRange) && !this.x.h(0);
                        int scrollY2 = getScrollY() - scrollY;
                        iArr[1] = 0;
                        this.x.f(0, scrollY2, 0, i13 - scrollY2, this.f3587r, 0, iArr);
                        int i15 = this.f3575f;
                        int i16 = iArr2[1];
                        this.f3575f = i15 - i16;
                        this.t += i16;
                        if (z12) {
                            int i17 = i13 - iArr[1];
                            int i18 = scrollY + i17;
                            if (i18 < 0) {
                                d.b(edgeEffect3, (-i17) / getHeight(), motionEvent.getX(iFindPointerIndex) / getWidth());
                                if (!edgeEffect2.isFinished()) {
                                    edgeEffect2.onRelease();
                                }
                            } else if (i18 > scrollRange) {
                                d.b(edgeEffect2, i17 / getHeight(), 1.0f - (motionEvent.getX(iFindPointerIndex) / getWidth()));
                                if (!edgeEffect3.isFinished()) {
                                    edgeEffect3.onRelease();
                                }
                            }
                            if (edgeEffect3.isFinished() && edgeEffect2.isFinished()) {
                                z11 = z13;
                            } else {
                                WeakHashMap<View, s> weakHashMap2 = n.f14736a;
                                n.c.k(this);
                                z11 = false;
                            }
                        } else {
                            z11 = z13;
                        }
                        if (z11) {
                            this.f3580k.clear();
                        }
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f3579j && getChildCount() > 0 && this.f3573c.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap<View, s> weakHashMap3 = n.f14736a;
                    n.c.k(this);
                }
                this.f3586q = -1;
                d();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f3575f = (int) motionEvent.getY(actionIndex);
                this.f3586q = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                q(motionEvent);
                this.f3575f = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f3586q));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f3579j && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f3573c.isFinished()) {
                this.f3573c.abortAnimation();
                w(1);
            }
            this.f3575f = (int) motionEvent.getY();
            this.f3586q = motionEvent.getPointerId(0);
            u(2, 0);
        }
        VelocityTracker velocityTracker2 = this.f3580k;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public final void p(int i10, int i11, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i10);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.x.e(scrollY2, i10 - scrollY2, i11, iArr);
    }

    public final void q(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3586q) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f3575f = (int) motionEvent.getY(i10);
            this.f3586q = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.f3580k;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean r(int i10, int i11, int i12, int i13) {
        boolean z10;
        boolean z11;
        getOverScrollMode();
        computeHorizontalScrollRange();
        computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        computeVerticalScrollExtent();
        int i14 = i11 + 0;
        int i15 = i12 + i10;
        int i16 = i13 + 0;
        if (i14 <= 0 && i14 >= 0) {
            z10 = false;
        } else {
            z10 = true;
            i14 = 0;
        }
        if (i15 <= i16) {
            if (i15 < 0) {
                i15 = 0;
            } else {
                z11 = false;
            }
            if (z11 && !this.x.h(1)) {
                this.f3573c.springBack(i14, i15, 0, 0, 0, getScrollRange());
            }
            onOverScrolled(i14, i15, z10, z11);
            return z10 || z11;
        }
        i15 = i16;
        z11 = true;
        if (z11) {
            this.f3573c.springBack(i14, i15, 0, 0, 0, getScrollRange());
        }
        onOverScrolled(i14, i15, z10, z11);
        if (z10) {
            return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f3576g) {
            this.f3578i = view2;
        } else {
            Rect rect = this.f3572b;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iB = b(rect);
            if (iB != 0) {
                scrollBy(0, iB);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iB = b(rect);
        boolean z11 = iB != 0;
        if (z11) {
            if (z10) {
                scrollBy(0, iB);
            } else {
                t(0, iB, false);
            }
        }
        return z11;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        VelocityTracker velocityTracker;
        if (z10 && (velocityTracker = this.f3580k) != null) {
            velocityTracker.recycle();
            this.f3580k = null;
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f3576g = true;
        super.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean s(int i10, int i11, int i12) {
        boolean z10;
        int height = getHeight();
        int scrollY = getScrollY();
        int i13 = height + scrollY;
        boolean z11 = i10 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z12 = false;
        for (int i14 = 0; i14 < size; i14++) {
            View view2 = focusables.get(i14);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i11 < bottom && top < i12) {
                boolean z13 = i11 < top && bottom < i12;
                if (view == null) {
                    view = view2;
                    z12 = z13;
                } else {
                    boolean z14 = (z11 && top < view.getTop()) || (!z11 && bottom > view.getBottom());
                    if (z12) {
                        if (z13 && z14) {
                            view = view2;
                        }
                    } else if (z13) {
                        view = view2;
                        z12 = true;
                    } else if (z14) {
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i11 < scrollY || i12 > i13) {
            c(z11 ? i11 - scrollY : i12 - i13);
            z10 = true;
        } else {
            z10 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i10);
        }
        return z10;
    }

    @Override // android.view.View
    public final void scrollTo(int i10, int i11) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i10 < 0) {
                i10 = 0;
            } else if (width + i10 > width2) {
                i10 = width2 - width;
            }
            if (height >= height2 || i11 < 0) {
                i11 = 0;
            } else if (height + i11 > height2) {
                i11 = height2 - height;
            }
            if (i10 == getScrollX() && i11 == getScrollY()) {
                return;
            }
            super.scrollTo(i10, i11);
        }
    }

    public void setFillViewport(boolean z10) {
        if (z10 != this.f3581l) {
            this.f3581l = z10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        f fVar = this.x;
        if (fVar.d) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.h.z(fVar.f14726c);
        }
        fVar.d = z10;
    }

    public void setOnScrollChangeListener(b bVar) {
        this.f3593z = bVar;
    }

    public void setSmoothScrollingEnabled(boolean z10) {
        this.f3582m = z10;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i10) {
        return u(i10, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        w(0);
    }

    public final void t(int i10, int i11, boolean z10) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f3571a > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f3573c.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i11 + scrollY, Math.max(0, height - height2))) - scrollY, 250);
            if (z10) {
                u(2, 1);
            } else {
                w(1);
            }
            this.f3589u = getScrollY();
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.k(this);
        } else {
            if (!this.f3573c.isFinished()) {
                this.f3573c.abortAnimation();
                w(1);
            }
            scrollBy(i10, i11);
        }
        this.f3571a = AnimationUtils.currentAnimationTimeMillis();
    }

    public final boolean u(int i10, int i11) {
        return this.x.i(i10, i11);
    }

    public final boolean v(MotionEvent motionEvent) {
        boolean z10;
        EdgeEffect edgeEffect = this.d;
        if (d.a(edgeEffect) != 0.0f) {
            d.b(edgeEffect, 0.0f, motionEvent.getY() / getHeight());
            z10 = true;
        } else {
            z10 = false;
        }
        EdgeEffect edgeEffect2 = this.f3574e;
        if (d.a(edgeEffect2) == 0.0f) {
            return z10;
        }
        d.b(edgeEffect2, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
        return true;
    }

    public final void w(int i10) {
        this.x.j(i10);
    }
}
