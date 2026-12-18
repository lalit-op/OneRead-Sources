package com.google.android.material.appbar;

import a.m;
import alldocumentreader.office.viewer.filereader.R;
import android.animation.AnimatorInflater;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import cc.d;
import cc.f;
import cc.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import n4.e;
import n4.j;
import n4.n;
import n4.s;
import n4.x;
import qc.i;

/* JADX INFO: loaded from: classes2.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7392c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public x f7395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f7396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7397i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f7398j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7399k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7400l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public WeakReference<View> f7401m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ValueAnimator f7402n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int[] f7403o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f7404p;

    public static class BaseBehavior<T extends AppBarLayout> extends cc.c<T> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f7405j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f7406k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public ValueAnimator f7407l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f7408m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f7409n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f7410o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public WeakReference<View> f7411p;

        public static class a extends q4.a {
            public static final Parcelable.Creator<a> CREATOR = new C0074a();

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f7412c;
            public float d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f7413e;

            /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a$a, reason: collision with other inner class name */
            public static class C0074a implements Parcelable.ClassLoaderCreator<a> {
                @Override // android.os.Parcelable.Creator
                public final Object createFromParcel(Parcel parcel) {
                    return new a(parcel, null);
                }

                @Override // android.os.Parcelable.Creator
                public final Object[] newArray(int i10) {
                    return new a[i10];
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                public final a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new a(parcel, classLoader);
                }
            }

            public a(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f7412c = parcel.readInt();
                this.d = parcel.readFloat();
                this.f7413e = parcel.readByte() != 0;
            }

            public a(AbsSavedState absSavedState) {
                super(absSavedState);
            }

            @Override // q4.a, android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i10) {
                parcel.writeParcelable(this.f15396a, i10);
                parcel.writeInt(this.f7412c);
                parcel.writeFloat(this.d);
                parcel.writeByte(this.f7413e ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
            this.f7408m = -1;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7408m = -1;
        }

        public static View C(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if ((childAt instanceof e) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x005e  */
        public static void G(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, int i11, boolean z10) {
            View childAt;
            boolean zE;
            int iAbs = Math.abs(i10);
            int childCount = appBarLayout.getChildCount();
            boolean z11 = false;
            int i12 = 0;
            while (true) {
                if (i12 >= childCount) {
                    childAt = null;
                    break;
                }
                childAt = appBarLayout.getChildAt(i12);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    break;
                } else {
                    i12++;
                }
            }
            if (childAt != null) {
                int i13 = ((c) childAt.getLayoutParams()).f7415a;
                if ((i13 & 1) != 0) {
                    WeakHashMap<View, s> weakHashMap = n.f14736a;
                    int iD = n.c.d(childAt);
                    if (i11 <= 0 || (i13 & 12) == 0 ? (i13 & 2) == 0 || (-i10) < (childAt.getBottom() - iD) - appBarLayout.getTopInset() : (-i10) < (childAt.getBottom() - iD) - appBarLayout.getTopInset()) {
                        zE = false;
                    } else {
                        zE = true;
                    }
                } else {
                    zE = false;
                }
                if (appBarLayout.f7399k) {
                    zE = appBarLayout.e(C(coordinatorLayout));
                }
                boolean zD = appBarLayout.d(zE);
                if (!z10) {
                    if (!zD) {
                        return;
                    }
                    ArrayList<View> orDefault = coordinatorLayout.f3513b.f4710b.getOrDefault(appBarLayout, null);
                    ArrayList arrayList = coordinatorLayout.d;
                    arrayList.clear();
                    if (orDefault != null) {
                        arrayList.addAll(orDefault);
                    }
                    int size = arrayList.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        CoordinatorLayout.c cVar = ((CoordinatorLayout.f) ((View) arrayList.get(i14)).getLayoutParams()).f3532a;
                        if (cVar instanceof ScrollingViewBehavior) {
                            if (((ScrollingViewBehavior) cVar).f5091f == 0) {
                                break;
                            }
                            z11 = true;
                            break;
                        }
                    }
                    if (!z11) {
                        return;
                    }
                }
                appBarLayout.jumpDrawablesToCurrentState();
            }
        }

        public final void B(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10) {
            int iAbs = Math.abs(x() - i10);
            float fAbs = Math.abs(0.0f);
            float f10 = iAbs;
            int iRound = fAbs > 0.0f ? Math.round((f10 / fAbs) * 1000.0f) * 3 : (int) (((f10 / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            int iX = x();
            if (iX == i10) {
                ValueAnimator valueAnimator = this.f7407l;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f7407l.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f7407l;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f7407l = valueAnimator3;
                valueAnimator3.setInterpolator(bc.a.f4762e);
                this.f7407l.addUpdateListener(new com.google.android.material.appbar.a(this, coordinatorLayout, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.f7407l.setDuration(Math.min(iRound, 600));
            this.f7407l.setIntValues(iX, i10);
            this.f7407l.start();
        }

        public final void D(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int[] iArr) {
            int i11;
            int downNestedPreScrollRange;
            if (i10 != 0) {
                if (i10 < 0) {
                    int i12 = -appBarLayout.getTotalScrollRange();
                    i11 = i12;
                    downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange() + i12;
                } else {
                    i11 = -appBarLayout.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                if (i11 != downNestedPreScrollRange) {
                    iArr[1] = z(coordinatorLayout, appBarLayout, x() - i10, i11, downNestedPreScrollRange);
                }
            }
            if (appBarLayout.f7399k) {
                appBarLayout.d(appBarLayout.e(view));
            }
        }

        public final void E(CoordinatorLayout coordinatorLayout, T t) {
            int iX = x();
            int childCount = t.getChildCount();
            int i10 = 0;
            while (true) {
                if (i10 >= childCount) {
                    i10 = -1;
                    break;
                }
                View childAt = t.getChildAt(i10);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                c cVar = (c) childAt.getLayoutParams();
                if ((cVar.f7415a & 32) == 32) {
                    top -= ((LinearLayout.LayoutParams) cVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) cVar).bottomMargin;
                }
                int i11 = -iX;
                if (top <= i11 && bottom >= i11) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 >= 0) {
                View childAt2 = t.getChildAt(i10);
                c cVar2 = (c) childAt2.getLayoutParams();
                int i12 = cVar2.f7415a;
                if ((i12 & 17) == 17) {
                    int i13 = -childAt2.getTop();
                    int iD = -childAt2.getBottom();
                    if (i10 == t.getChildCount() - 1) {
                        iD += t.getTopInset();
                    }
                    if ((i12 & 2) == 2) {
                        WeakHashMap<View, s> weakHashMap = n.f14736a;
                        iD += n.c.d(childAt2);
                    } else {
                        if ((i12 & 5) == 5) {
                            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
                            int iD2 = n.c.d(childAt2) + iD;
                            if (iX < iD2) {
                                i13 = iD2;
                            } else {
                                iD = iD2;
                            }
                        }
                    }
                    if ((i12 & 32) == 32) {
                        i13 += ((LinearLayout.LayoutParams) cVar2).topMargin;
                        iD -= ((LinearLayout.LayoutParams) cVar2).bottomMargin;
                    }
                    if (iX < (iD + i13) / 2) {
                        i13 = iD;
                    }
                    B(coordinatorLayout, t, a0.a.n(i13, -t.getTotalScrollRange(), 0));
                }
            }
        }

        public final void F(CoordinatorLayout coordinatorLayout, T t) {
            o4.b.a aVar = o4.b.a.f14974h;
            n.j(aVar.a(), coordinatorLayout);
            n.g(0, coordinatorLayout);
            o4.b.a aVar2 = o4.b.a.f14975i;
            n.j(aVar2.a(), coordinatorLayout);
            n.g(0, coordinatorLayout);
            View viewC = C(coordinatorLayout);
            if (viewC == null || t.getTotalScrollRange() == 0 || !(((CoordinatorLayout.f) viewC.getLayoutParams()).f3532a instanceof ScrollingViewBehavior)) {
                return;
            }
            if (x() != (-t.getTotalScrollRange()) && viewC.canScrollVertically(1)) {
                n.k(coordinatorLayout, aVar, new com.google.android.material.appbar.c(t, false));
            }
            if (x() != 0) {
                if (!viewC.canScrollVertically(-1)) {
                    n.k(coordinatorLayout, aVar2, new com.google.android.material.appbar.c(t, true));
                    return;
                }
                int i10 = -t.getDownNestedPreScrollRange();
                if (i10 != 0) {
                    n.k(coordinatorLayout, aVar2, new com.google.android.material.appbar.b(this, coordinatorLayout, t, viewC, i10));
                }
            }
        }

        @Override // cc.e, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i10) {
            int iRound;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.h(coordinatorLayout, appBarLayout, i10);
            int pendingAction = appBarLayout.getPendingAction();
            int i11 = this.f7408m;
            if (i11 >= 0 && (pendingAction & 8) == 0) {
                View childAt = appBarLayout.getChildAt(i11);
                int i12 = -childAt.getBottom();
                if (this.f7409n) {
                    iRound = appBarLayout.getTopInset() + n.c.d(childAt) + i12;
                } else {
                    iRound = Math.round(childAt.getHeight() * this.f7410o) + i12;
                }
                A(coordinatorLayout, appBarLayout, iRound);
            } else if (pendingAction != 0) {
                boolean z10 = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i13 = -appBarLayout.getUpNestedPreScrollRange();
                    if (z10) {
                        B(coordinatorLayout, appBarLayout, i13);
                    } else {
                        A(coordinatorLayout, appBarLayout, i13);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z10) {
                        B(coordinatorLayout, appBarLayout, 0);
                    } else {
                        A(coordinatorLayout, appBarLayout, 0);
                    }
                }
            }
            appBarLayout.f7394f = 0;
            this.f7408m = -1;
            int iN = a0.a.n(s(), -appBarLayout.getTotalScrollRange(), 0);
            f fVar = this.f5092a;
            if (fVar != null) {
                fVar.b(iN);
            } else {
                this.f5093b = iN;
            }
            G(coordinatorLayout, appBarLayout, s(), 0, true);
            appBarLayout.b(s());
            F(coordinatorLayout, appBarLayout);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean i(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.w(appBarLayout, i10, i11, View.MeasureSpec.makeMeasureSpec(0, 0));
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final /* bridge */ /* synthetic */ void k(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr, int i12) {
            D(coordinatorLayout, (AppBarLayout) view, view2, i11, iArr);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void l(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int[] iArr) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i12 < 0) {
                iArr[1] = z(coordinatorLayout, appBarLayout, x() - i12, -appBarLayout.getDownNestedScrollRange(), 0);
            }
            if (i12 == 0) {
                F(coordinatorLayout, appBarLayout);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void n(View view, Parcelable parcelable) {
            if (!(parcelable instanceof a)) {
                this.f7408m = -1;
                return;
            }
            a aVar = (a) parcelable;
            this.f7408m = aVar.f7412c;
            this.f7410o = aVar.d;
            this.f7409n = aVar.f7413e;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final Parcelable o(View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            int iS = s();
            int childCount = appBarLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = appBarLayout.getChildAt(i10);
                int bottom = childAt.getBottom() + iS;
                if (childAt.getTop() + iS <= 0 && bottom >= 0) {
                    a aVar = new a(absSavedState);
                    aVar.f7412c = i10;
                    WeakHashMap<View, s> weakHashMap = n.f14736a;
                    aVar.f7413e = bottom == appBarLayout.getTopInset() + n.c.d(childAt);
                    aVar.d = bottom / childAt.getHeight();
                    return aVar;
                }
            }
            return absSavedState;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x002b  */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
            ValueAnimator valueAnimator;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int i12 = i10 & 2;
            boolean z10 = false;
            if (i12 != 0) {
                if (appBarLayout.f7399k) {
                    z10 = true;
                } else {
                    if ((appBarLayout.getTotalScrollRange() != 0) && coordinatorLayout.getHeight() - view2.getHeight() <= appBarLayout.getHeight()) {
                        z10 = true;
                    }
                }
            }
            if (z10 && (valueAnimator = this.f7407l) != null) {
                valueAnimator.cancel();
            }
            this.f7411p = null;
            this.f7406k = i11;
            return z10;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i10) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.f7406k == 0 || i10 == 1) {
                E(coordinatorLayout, appBarLayout);
                if (appBarLayout.f7399k) {
                    appBarLayout.d(appBarLayout.e(view2));
                }
            }
            this.f7411p = new WeakReference<>(view2);
        }

        @Override // cc.c
        public final boolean u(View view) {
            View view2;
            WeakReference<View> weakReference = this.f7411p;
            return weakReference == null || !((view2 = weakReference.get()) == null || !view2.isShown() || view2.canScrollVertically(-1));
        }

        @Override // cc.c
        public final int v(View view) {
            return -((AppBarLayout) view).getDownNestedScrollRange();
        }

        @Override // cc.c
        public final int w(View view) {
            return ((AppBarLayout) view).getTotalScrollRange();
        }

        @Override // cc.c
        public final int x() {
            return s() + this.f7405j;
        }

        @Override // cc.c
        public final void y(View view, CoordinatorLayout coordinatorLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            E(coordinatorLayout, appBarLayout);
            if (appBarLayout.f7399k) {
                appBarLayout.d(appBarLayout.e(C(coordinatorLayout)));
            }
        }

        @Override // cc.c
        public final int z(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
            int top;
            boolean zB;
            int topInset;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int iX = x();
            int i13 = 0;
            if (i11 == 0 || iX < i11 || iX > i12) {
                this.f7405j = 0;
            } else {
                int iN = a0.a.n(i10, i11, i12);
                if (iX != iN) {
                    if (!appBarLayout.f7393e) {
                        top = iN;
                        break;
                    }
                    int iAbs = Math.abs(iN);
                    int childCount = appBarLayout.getChildCount();
                    int i14 = 0;
                    while (true) {
                        if (i14 < childCount) {
                            View childAt = appBarLayout.getChildAt(i14);
                            c cVar = (c) childAt.getLayoutParams();
                            Interpolator interpolator = cVar.f7416b;
                            if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                                if (interpolator != null) {
                                    int i15 = cVar.f7415a;
                                    if ((i15 & 1) != 0) {
                                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) cVar).topMargin + ((LinearLayout.LayoutParams) cVar).bottomMargin + 0;
                                        if ((i15 & 2) != 0) {
                                            WeakHashMap<View, s> weakHashMap = n.f14736a;
                                            topInset -= n.c.d(childAt);
                                        }
                                    } else {
                                        topInset = 0;
                                    }
                                    WeakHashMap<View, s> weakHashMap2 = n.f14736a;
                                    if (n.c.b(childAt)) {
                                        topInset -= appBarLayout.getTopInset();
                                    }
                                    if (topInset > 0) {
                                        float f10 = topInset;
                                        top = (childAt.getTop() + Math.round(interpolator.getInterpolation((iAbs - childAt.getTop()) / f10) * f10)) * Integer.signum(iN);
                                        break;
                                    }
                                }
                            } else {
                                i14++;
                            }
                        }
                        top = iN;
                        break;
                    }
                    f fVar = this.f5092a;
                    if (fVar != null) {
                        zB = fVar.b(top);
                    } else {
                        this.f5093b = top;
                        zB = false;
                    }
                    int i16 = iX - iN;
                    this.f7405j = iN - top;
                    if (!zB && appBarLayout.f7393e) {
                        coordinatorLayout.g(appBarLayout);
                    }
                    appBarLayout.b(s());
                    G(coordinatorLayout, appBarLayout, iN, iN < iX ? -1 : 1, false);
                    i13 = i16;
                }
            }
            F(coordinatorLayout, appBarLayout);
            return i13;
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends d {
        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.a.H);
            this.f5091f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean b(View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            int iN;
            CoordinatorLayout.c cVar = ((CoordinatorLayout.f) view2.getLayoutParams()).f3532a;
            if (cVar instanceof BaseBehavior) {
                int bottom = (view2.getBottom() - view.getTop()) + ((BaseBehavior) cVar).f7405j + this.f5090e;
                if (this.f5091f == 0) {
                    iN = 0;
                } else {
                    float fV = v(view2);
                    int i10 = this.f5091f;
                    iN = a0.a.n((int) (fV * i10), 0, i10);
                }
                n.i(bottom - iN, view);
            }
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.f7399k) {
                    appBarLayout.d(appBarLayout.e(view));
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void e(CoordinatorLayout coordinatorLayout, View view) {
            if (view instanceof AppBarLayout) {
                n.j(o4.b.a.f14974h.a(), coordinatorLayout);
                n.g(0, coordinatorLayout);
                n.j(o4.b.a.f14975i.a(), coordinatorLayout);
                n.g(0, coordinatorLayout);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean m(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z10) {
            AppBarLayout appBarLayout;
            ArrayList arrayListI = coordinatorLayout.i(view);
            int size = arrayListI.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    appBarLayout = null;
                    break;
                }
                View view2 = (View) arrayListI.get(i10);
                if (view2 instanceof AppBarLayout) {
                    appBarLayout = (AppBarLayout) view2;
                    break;
                }
                i10++;
            }
            if (appBarLayout != null) {
                rect.offset(view.getLeft(), view.getTop());
                int width = coordinatorLayout.getWidth();
                int height = coordinatorLayout.getHeight();
                Rect rect2 = this.f5089c;
                rect2.set(0, 0, width, height);
                if (!rect2.contains(rect)) {
                    appBarLayout.c(false, !z10, true);
                    return true;
                }
            }
            return false;
        }

        @Override // cc.d
        public final AppBarLayout u(ArrayList arrayList) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = (View) arrayList.get(i10);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // cc.d
        public final float v(View view) {
            int i10;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                CoordinatorLayout.c cVar = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).f3532a;
                int iX = cVar instanceof BaseBehavior ? ((BaseBehavior) cVar).x() : 0;
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iX > downNestedPreScrollRange) && (i10 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iX / i10) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // cc.d
        public final int w(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : view.getMeasuredHeight();
        }
    }

    public class a implements j {
        public a() {
        }

        @Override // n4.j
        public final x a(View view, x xVar) {
            AppBarLayout appBarLayout = AppBarLayout.this;
            appBarLayout.getClass();
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            x xVar2 = n.c.b(appBarLayout) ? xVar : null;
            if (!Objects.equals(appBarLayout.f7395g, xVar2)) {
                appBarLayout.f7395g = xVar2;
                appBarLayout.setWillNotDraw(!(appBarLayout.f7404p != null && appBarLayout.getTopInset() > 0));
                appBarLayout.requestLayout();
            }
            return xVar;
        }
    }

    public interface b<T extends AppBarLayout> {
        void a(int i10);
    }

    public static class c extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f7415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Interpolator f7416b;

        public c() {
            super(-1, -2);
            this.f7415a = 1;
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7415a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.a.d);
            this.f7415a = typedArrayObtainStyledAttributes.getInt(0, 0);
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                this.f7416b = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7415a = 1;
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f7415a = 1;
        }

        public c(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7415a = 1;
        }
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.appBarLayoutStyle);
    }

    public AppBarLayout(Context context, AttributeSet attributeSet, int i10) {
        super(zc.a.a(context, attributeSet, i10, R.style.Widget_Design_AppBarLayout), attributeSet, i10);
        this.f7391b = -1;
        this.f7392c = -1;
        this.d = -1;
        this.f7394f = 0;
        Context context2 = getContext();
        setOrientation(1);
        int i11 = Build.VERSION.SDK_INT;
        setOutlineProvider(ViewOutlineProvider.BOUNDS);
        Context context3 = getContext();
        TypedArray typedArrayD = i.d(context3, attributeSet, g.f5097a, i10, R.style.Widget_Design_AppBarLayout, new int[0]);
        try {
            if (typedArrayD.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, typedArrayD.getResourceId(0, 0)));
            }
            typedArrayD.recycle();
            TypedArray typedArrayD2 = i.d(context2, attributeSet, a0.a.f46c, i10, R.style.Widget_Design_AppBarLayout, new int[0]);
            Drawable drawable = typedArrayD2.getDrawable(0);
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.q(this, drawable);
            if (getBackground() instanceof ColorDrawable) {
                ColorDrawable colorDrawable = (ColorDrawable) getBackground();
                vc.g gVar = new vc.g();
                gVar.l(ColorStateList.valueOf(colorDrawable.getColor()));
                gVar.i(context2);
                n.c.q(this, gVar);
            }
            if (typedArrayD2.hasValue(4)) {
                c(typedArrayD2.getBoolean(4, false), false, false);
            }
            if (typedArrayD2.hasValue(3)) {
                g.a(this, typedArrayD2.getDimensionPixelSize(3, 0));
            }
            if (i11 >= 26) {
                if (typedArrayD2.hasValue(2)) {
                    setKeyboardNavigationCluster(typedArrayD2.getBoolean(2, false));
                }
                if (typedArrayD2.hasValue(1)) {
                    setTouchscreenBlocksFocus(typedArrayD2.getBoolean(1, false));
                }
            }
            this.f7399k = typedArrayD2.getBoolean(5, false);
            this.f7400l = typedArrayD2.getResourceId(6, -1);
            setStatusBarForeground(typedArrayD2.getDrawable(7));
            typedArrayD2.recycle();
            n.h.u(this, new a());
        } catch (Throwable th2) {
            typedArrayD.recycle();
            throw th2;
        }
    }

    public static c a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new c((LinearLayout.LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    public final void b(int i10) {
        this.f7390a = i10;
        if (!willNotDraw()) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.k(this);
        }
        ArrayList arrayList = this.f7396h;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = (b) this.f7396h.get(i11);
                if (bVar != null) {
                    bVar.a(i10);
                }
            }
        }
    }

    public final void c(boolean z10, boolean z11, boolean z12) {
        this.f7394f = (z10 ? 1 : 2) | (z11 ? 4 : 0) | (z12 ? 8 : 0);
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    public final boolean d(boolean z10) {
        if (this.f7398j == z10) {
            return false;
        }
        this.f7398j = z10;
        refreshDrawableState();
        if (this.f7399k && (getBackground() instanceof vc.g)) {
            vc.g gVar = (vc.g) getBackground();
            float dimension = getResources().getDimension(R.dimen.design_appbar_elevation);
            float f10 = z10 ? 0.0f : dimension;
            if (!z10) {
                dimension = 0.0f;
            }
            ValueAnimator valueAnimator = this.f7402n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, dimension);
            this.f7402n = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.f7402n.setInterpolator(bc.a.f4759a);
            this.f7402n.addUpdateListener(new cc.a(gVar));
            this.f7402n.start();
        }
        return true;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f7404p != null && getTopInset() > 0) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.f7390a);
            this.f7404p.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f7404p;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final boolean e(View view) {
        int i10;
        if (this.f7401m == null && (i10 = this.f7400l) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i10) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f7400l);
            }
            if (viewFindViewById != null) {
                this.f7401m = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.f7401m;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    public final boolean f() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        if (childAt.getVisibility() == 8) {
            return false;
        }
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        return !n.c.b(childAt);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new c();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return a(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return a(layoutParams);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<AppBarLayout> getBehavior() {
        return new Behavior();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    public int getDownNestedPreScrollRange() {
        int iMin;
        int iD;
        int i10 = this.f7392c;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            c cVar = (c) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i12 = cVar.f7415a;
            if ((i12 & 5) != 5) {
                if (i11 > 0) {
                    break;
                }
            } else {
                int i13 = ((LinearLayout.LayoutParams) cVar).topMargin + ((LinearLayout.LayoutParams) cVar).bottomMargin;
                if ((i12 & 8) != 0) {
                    WeakHashMap<View, s> weakHashMap = n.f14736a;
                    iD = n.c.d(childAt);
                } else {
                    if ((i12 & 2) != 0) {
                        WeakHashMap<View, s> weakHashMap2 = n.f14736a;
                        iD = measuredHeight - n.c.d(childAt);
                    } else {
                        iMin = i13 + measuredHeight;
                    }
                    if (childCount == 0) {
                        WeakHashMap<View, s> weakHashMap3 = n.f14736a;
                        if (n.c.b(childAt)) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                    }
                    i11 += iMin;
                }
                iMin = iD + i13;
                if (childCount == 0) {
                    WeakHashMap<View, s> weakHashMap4 = n.f14736a;
                    if (n.c.b(childAt)) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                }
                i11 += iMin;
            }
        }
        int iMax = Math.max(0, i11);
        this.f7392c = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i10 = this.d;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int iD = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            c cVar = (c) childAt.getLayoutParams();
            int measuredHeight = ((LinearLayout.LayoutParams) cVar).topMargin + ((LinearLayout.LayoutParams) cVar).bottomMargin + childAt.getMeasuredHeight();
            int i12 = cVar.f7415a;
            if ((i12 & 1) == 0) {
                break;
            }
            iD += measuredHeight;
            if ((i12 & 2) != 0) {
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                iD -= n.c.d(childAt);
                break;
            }
        }
        int iMax = Math.max(0, iD);
        this.d = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f7400l;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        int iD = n.c.d(this);
        if (iD == 0) {
            int childCount = getChildCount();
            iD = childCount >= 1 ? n.c.d(getChildAt(childCount - 1)) : 0;
            if (iD == 0) {
                return getHeight() / 3;
            }
        }
        return (iD * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f7394f;
    }

    public Drawable getStatusBarForeground() {
        return this.f7404p;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        x xVar = this.f7395g;
        if (xVar != null) {
            return xVar.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i10 = this.f7391b;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int iD = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            c cVar = (c) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i12 = cVar.f7415a;
            if ((i12 & 1) == 0) {
                break;
            }
            int topInset = measuredHeight + ((LinearLayout.LayoutParams) cVar).topMargin + ((LinearLayout.LayoutParams) cVar).bottomMargin + iD;
            if (i11 == 0) {
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                if (n.c.b(childAt)) {
                    topInset -= getTopInset();
                }
            }
            iD = topInset;
            if ((i12 & 2) != 0) {
                WeakHashMap<View, s> weakHashMap2 = n.f14736a;
                iD -= n.c.d(childAt);
                break;
            }
        }
        int iMax = Math.max(0, iD);
        this.f7391b = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m.x0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        if (this.f7403o == null) {
            this.f7403o = new int[4];
        }
        int[] iArr = this.f7403o;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + iArr.length);
        boolean z10 = this.f7397i;
        iArr[0] = z10 ? R.attr.state_liftable : -2130903866;
        iArr[1] = (z10 && this.f7398j) ? R.attr.state_lifted : -2130903867;
        iArr[2] = z10 ? R.attr.state_collapsible : -2130903864;
        iArr[3] = (z10 && this.f7398j) ? R.attr.state_collapsed : -2130903863;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference<View> weakReference = this.f7401m;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f7401m = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        super.onLayout(z10, i10, i11, i12, i13);
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        boolean z12 = true;
        if (n.c.b(this) && f()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                n.i(topInset, getChildAt(childCount));
            }
        }
        this.f7391b = -1;
        this.f7392c = -1;
        this.d = -1;
        this.f7393e = false;
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            if (((c) getChildAt(i14).getLayoutParams()).f7416b != null) {
                this.f7393e = true;
                break;
            }
        }
        Drawable drawable = this.f7404p;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (!this.f7399k) {
            int childCount3 = getChildCount();
            int i15 = 0;
            while (true) {
                if (i15 >= childCount3) {
                    z11 = false;
                    break;
                }
                int i16 = ((c) getChildAt(i15).getLayoutParams()).f7415a;
                if ((i16 & 1) == 1 && (i16 & 10) != 0) {
                    z11 = true;
                    break;
                }
                i15++;
            }
            if (!z11) {
                z12 = false;
            }
        }
        if (this.f7397i != z12) {
            this.f7397i = z12;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != 1073741824) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            if (n.c.b(this) && f()) {
                int measuredHeight = getMeasuredHeight();
                if (mode == Integer.MIN_VALUE) {
                    measuredHeight = a0.a.n(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i11));
                } else if (mode == 0) {
                    measuredHeight += getTopInset();
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        this.f7391b = -1;
        this.f7392c = -1;
        this.d = -1;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        m.q0(this, f10);
    }

    public void setExpanded(boolean z10) {
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        c(z10, n.f.c(this), true);
    }

    public void setLiftOnScroll(boolean z10) {
        this.f7399k = z10;
    }

    public void setLiftOnScrollTargetViewId(int i10) {
        this.f7400l = i10;
        WeakReference<View> weakReference = this.f7401m;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f7401m = null;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (i10 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i10);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f7404p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f7404p = drawableMutate;
            boolean z10 = false;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f7404p.setState(getDrawableState());
                }
                Drawable drawable3 = this.f7404p;
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                h4.a.c(drawable3, n.d.d(this));
                this.f7404p.setVisible(getVisibility() == 0, false);
                this.f7404p.setCallback(this);
            }
            if (this.f7404p != null && getTopInset() > 0) {
                z10 = true;
            }
            setWillNotDraw(!z10);
            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
            n.c.k(this);
        }
    }

    public void setStatusBarForegroundColor(int i10) {
        setStatusBarForeground(new ColorDrawable(i10));
    }

    public void setStatusBarForegroundResource(int i10) {
        setStatusBarForeground(s0.a.c(getContext(), i10));
    }

    @Deprecated
    public void setTargetElevation(float f10) {
        g.a(this, f10);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f7404p;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f7404p;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new c();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }
}
