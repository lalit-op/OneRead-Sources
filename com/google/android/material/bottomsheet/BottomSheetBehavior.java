package com.google.android.material.bottomsheet;

import alldocumentreader.office.viewer.filereader.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import vc.g;
import vc.k;

/* JADX INFO: loaded from: classes2.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {
    public boolean A;
    public int B;
    public boolean C;
    public int D;
    public int E;
    public int F;
    public WeakReference<V> G;
    public WeakReference<View> H;
    public final ArrayList<d> I;
    public VelocityTracker J;
    public int K;
    public int L;
    public boolean M;
    public HashMap N;
    public final b O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7539c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f7544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7545j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public k f7547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7548m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public BottomSheetBehavior<V>.f f7549n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ValueAnimator f7550o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7551p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7552q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7553r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f7554s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f7555u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f7556v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f7557w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f7558y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public r4.c f7559z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f7560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f7561b;

        public a(View view, int i10) {
            this.f7560a = view;
            this.f7561b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.f7560a;
            BottomSheetBehavior.this.F(this.f7561b, view);
        }
    }

    public class b extends r4.c.AbstractC0185c {
        public b() {
        }

        @Override // r4.c.AbstractC0185c
        public final int a(View view, int i10) {
            return view.getLeft();
        }

        @Override // r4.c.AbstractC0185c
        public final int b(View view, int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return a0.a.n(i10, bottomSheetBehavior.z(), bottomSheetBehavior.f7556v ? bottomSheetBehavior.F : bottomSheetBehavior.t);
        }

        @Override // r4.c.AbstractC0185c
        public final int d() {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.f7556v ? bottomSheetBehavior.F : bottomSheetBehavior.t;
        }

        @Override // r4.c.AbstractC0185c
        public final void h(int i10) {
            if (i10 == 1) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.x) {
                    bottomSheetBehavior.E(1);
                }
            }
        }

        @Override // r4.c.AbstractC0185c
        public final void i(View view, int i10, int i11) {
            BottomSheetBehavior.this.w(i11);
        }

        /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:51:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:55:0x00d7  */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
        
            if (r7 > r8) goto L57;
         */
        @Override // r4.c.AbstractC0185c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void j(android.view.View r6, float r7, float r8) {
            /*
                Method dump skipped, instruction units count: 225
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.b.j(android.view.View, float, float):void");
        }

        @Override // r4.c.AbstractC0185c
        public final boolean k(int i10, View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.f7558y;
            if (i11 == 1 || bottomSheetBehavior.M) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.K == i10) {
                WeakReference<View> weakReference = bottomSheetBehavior.H;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference<V> weakReference2 = bottomSheetBehavior.G;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    public class c implements o4.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f7564a;

        public c(int i10) {
            this.f7564a = i10;
        }

        @Override // o4.d
        public final boolean a(View view) {
            BottomSheetBehavior.this.D(this.f7564a);
            return true;
        }
    }

    public static abstract class d {
        public abstract void a(View view);

        public abstract void b(int i10, View view);
    }

    public static class e extends q4.a {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f7566c;
        public final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f7567e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f7568f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f7569g;

        public static class a implements Parcelable.ClassLoaderCreator<e> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new e(parcel, (ClassLoader) null);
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
            this.f7566c = parcel.readInt();
            this.d = parcel.readInt();
            this.f7567e = parcel.readInt() == 1;
            this.f7568f = parcel.readInt() == 1;
            this.f7569g = parcel.readInt() == 1;
        }

        public e(AbsSavedState absSavedState, BottomSheetBehavior bottomSheetBehavior) {
            super(absSavedState);
            this.f7566c = bottomSheetBehavior.f7558y;
            this.d = bottomSheetBehavior.d;
            this.f7567e = bottomSheetBehavior.f7538b;
            this.f7568f = bottomSheetBehavior.f7556v;
            this.f7569g = bottomSheetBehavior.f7557w;
        }

        @Override // q4.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f15396a, i10);
            parcel.writeInt(this.f7566c);
            parcel.writeInt(this.d);
            parcel.writeInt(this.f7567e ? 1 : 0);
            parcel.writeInt(this.f7568f ? 1 : 0);
            parcel.writeInt(this.f7569g ? 1 : 0);
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f7570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f7571b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7572c;

        public f(View view, int i10) {
            this.f7570a = view;
            this.f7572c = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            r4.c cVar = bottomSheetBehavior.f7559z;
            if (cVar == null || !cVar.g()) {
                bottomSheetBehavior.E(this.f7572c);
            } else {
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                n.c.m(this.f7570a, this);
            }
            this.f7571b = false;
        }
    }

    public BottomSheetBehavior() {
        this.f7537a = 0;
        this.f7538b = true;
        this.f7549n = null;
        this.f7554s = 0.5f;
        this.f7555u = -1.0f;
        this.x = true;
        this.f7558y = 4;
        this.I = new ArrayList<>();
        this.O = new b();
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i10;
        super(context, attributeSet);
        this.f7537a = 0;
        this.f7538b = true;
        this.f7549n = null;
        this.f7554s = 0.5f;
        this.f7555u = -1.0f;
        this.x = true;
        this.f7558y = 4;
        this.I = new ArrayList<>();
        this.O = new b();
        this.f7542g = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.a.f54h);
        this.f7543h = typedArrayObtainStyledAttributes.hasValue(11);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(1);
        if (zHasValue) {
            v(context, attributeSet, zHasValue, sc.c.a(context, typedArrayObtainStyledAttributes, 1));
        } else {
            v(context, attributeSet, zHasValue, null);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f7550o = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f7550o.addUpdateListener(new hc.a(this));
        this.f7555u = typedArrayObtainStyledAttributes.getDimension(0, -1.0f);
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(7);
        if (typedValuePeekValue == null || (i10 = typedValuePeekValue.data) != -1) {
            C(typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1));
        } else {
            C(i10);
        }
        B(typedArrayObtainStyledAttributes.getBoolean(6, false));
        this.f7546k = typedArrayObtainStyledAttributes.getBoolean(10, false);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(4, true);
        if (this.f7538b != z10) {
            this.f7538b = z10;
            if (this.G != null) {
                t();
            }
            E((this.f7538b && this.f7558y == 6) ? 3 : this.f7558y);
            J();
        }
        this.f7557w = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.x = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.f7537a = typedArrayObtainStyledAttributes.getInt(8, 0);
        float f10 = typedArrayObtainStyledAttributes.getFloat(5, 0.5f);
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f7554s = f10;
        if (this.G != null) {
            this.f7553r = (int) ((1.0f - f10) * this.F);
        }
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(3);
        A((typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0) : typedValuePeekValue2.data);
        typedArrayObtainStyledAttributes.recycle();
        this.f7539c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public static View x(View view) {
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        if (n.h.p(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View viewX = x(viewGroup.getChildAt(i10));
            if (viewX != null) {
                return viewX;
            }
        }
        return null;
    }

    public static BottomSheetBehavior y(FrameLayout frameLayout) {
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.f)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.c cVar = ((CoordinatorLayout.f) layoutParams).f3532a;
        if (cVar instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) cVar;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    public final void A(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f7551p = i10;
    }

    public final void B(boolean z10) {
        if (this.f7556v != z10) {
            this.f7556v = z10;
            if (!z10 && this.f7558y == 5) {
                D(4);
            }
            J();
        }
    }

    public final void C(int i10) {
        boolean z10 = false;
        if (i10 == -1) {
            if (!this.f7540e) {
                this.f7540e = true;
                z10 = true;
            }
        } else if (this.f7540e || this.d != i10) {
            this.f7540e = false;
            this.d = Math.max(0, i10);
            z10 = true;
        }
        if (z10) {
            M();
        }
    }

    public final void D(int i10) {
        if (i10 == this.f7558y) {
            return;
        }
        if (this.G != null) {
            G(i10);
            return;
        }
        if (i10 == 4 || i10 == 3 || i10 == 6 || (this.f7556v && i10 == 5)) {
            this.f7558y = i10;
        }
    }

    public final void E(int i10) {
        V v10;
        if (this.f7558y == i10) {
            return;
        }
        this.f7558y = i10;
        WeakReference<V> weakReference = this.G;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        int i11 = 0;
        if (i10 == 3) {
            L(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            L(false);
        }
        K(i10);
        while (true) {
            ArrayList<d> arrayList = this.I;
            if (i11 >= arrayList.size()) {
                J();
                return;
            } else {
                arrayList.get(i11).b(i10, v10);
                i11++;
            }
        }
    }

    public final void F(int i10, View view) {
        int iZ;
        int i11;
        if (i10 == 4) {
            iZ = this.t;
        } else if (i10 == 6) {
            iZ = this.f7553r;
            if (this.f7538b && iZ <= (i11 = this.f7552q)) {
                i10 = 3;
                iZ = i11;
            }
        } else if (i10 == 3) {
            iZ = z();
        } else {
            if (!this.f7556v || i10 != 5) {
                throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.b("Illegal state argument: ", i10));
            }
            iZ = this.F;
        }
        I(view, i10, iZ, false);
    }

    public final void G(int i10) {
        V v10 = this.G.get();
        if (v10 == null) {
            return;
        }
        ViewParent parent = v10.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            if (n.f.b(v10)) {
                v10.post(new a(v10, i10));
                return;
            }
        }
        F(i10, v10);
    }

    public final boolean H(View view, float f10) {
        if (this.f7557w) {
            return true;
        }
        if (view.getTop() < this.t) {
            return false;
        }
        return Math.abs(((f10 * 0.1f) + ((float) view.getTop())) - ((float) this.t)) / ((float) u()) > 0.5f;
    }

    public final void I(View view, int i10, int i11, boolean z10) {
        r4.c cVar = this.f7559z;
        if (!(cVar != null && (!z10 ? !cVar.s(view, view.getLeft(), i11) : !cVar.q(view.getLeft(), i11)))) {
            E(i10);
            return;
        }
        E(2);
        K(i10);
        if (this.f7549n == null) {
            this.f7549n = new f(view, i10);
        }
        BottomSheetBehavior<V>.f fVar = this.f7549n;
        boolean z11 = fVar.f7571b;
        fVar.f7572c = i10;
        if (z11) {
            return;
        }
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.c.m(view, fVar);
        this.f7549n.f7571b = true;
    }

    public final void J() {
        V v10;
        int i10;
        o4.b.a aVar;
        WeakReference<V> weakReference = this.G;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        n.j(524288, v10);
        n.g(0, v10);
        n.j(262144, v10);
        n.g(0, v10);
        n.j(1048576, v10);
        n.g(0, v10);
        if (this.f7556v && this.f7558y != 5) {
            s(v10, o4.b.a.f14978l, 5);
        }
        int i11 = this.f7558y;
        if (i11 == 3) {
            i10 = this.f7538b ? 4 : 6;
            aVar = o4.b.a.f14977k;
        } else {
            if (i11 != 4) {
                if (i11 != 6) {
                    return;
                }
                s(v10, o4.b.a.f14977k, 4);
                s(v10, o4.b.a.f14976j, 3);
                return;
            }
            i10 = this.f7538b ? 3 : 6;
            aVar = o4.b.a.f14976j;
        }
        s(v10, aVar, i10);
    }

    public final void K(int i10) {
        ValueAnimator valueAnimator;
        if (i10 == 2) {
            return;
        }
        boolean z10 = i10 == 3;
        if (this.f7548m != z10) {
            this.f7548m = z10;
            if (this.f7544i == null || (valueAnimator = this.f7550o) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.f7550o.reverse();
                return;
            }
            float f10 = z10 ? 0.0f : 1.0f;
            this.f7550o.setFloatValues(1.0f - f10, f10);
            this.f7550o.start();
        }
    }

    public final void L(boolean z10) {
        WeakReference<V> weakReference = this.G;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.N != null) {
                    return;
                } else {
                    this.N = new HashMap(childCount);
                }
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.G.get() && z10) {
                    this.N.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z10) {
                return;
            }
            this.N = null;
        }
    }

    public final void M() {
        V v10;
        if (this.G != null) {
            t();
            if (this.f7558y != 4 || (v10 = this.G.get()) == null) {
                return;
            }
            v10.requestLayout();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void c(CoordinatorLayout.f fVar) {
        this.G = null;
        this.f7559z = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void f() {
        this.G = null;
        this.f7559z = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean g(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        r4.c cVar;
        if (!v10.isShown() || !this.x) {
            this.A = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.K = -1;
            VelocityTracker velocityTracker = this.J;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.J = null;
            }
        }
        if (this.J == null) {
            this.J = VelocityTracker.obtain();
        }
        this.J.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.L = (int) motionEvent.getY();
            if (this.f7558y != 2) {
                WeakReference<View> weakReference = this.H;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.t(view, x, this.L)) {
                    this.K = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.M = true;
                }
            }
            this.A = this.K == -1 && !coordinatorLayout.t(v10, x, this.L);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.M = false;
            this.K = -1;
            if (this.A) {
                this.A = false;
                return false;
            }
        }
        if (!this.A && (cVar = this.f7559z) != null && cVar.r(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.H;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.A || this.f7558y == 1 || coordinatorLayout.t(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f7559z == null || Math.abs(((float) this.L) - motionEvent.getY()) <= ((float) this.f7559z.f15717b)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean h(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        int iZ;
        g gVar;
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        if (n.c.b(coordinatorLayout) && !n.c.b(v10)) {
            v10.setFitsSystemWindows(true);
        }
        if (this.G == null) {
            this.f7541f = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            if (Build.VERSION.SDK_INT >= 29 && !this.f7546k && !this.f7540e) {
                qc.k.a(v10, new hc.b(this));
            }
            this.G = new WeakReference<>(v10);
            if (this.f7543h && (gVar = this.f7544i) != null) {
                n.c.q(v10, gVar);
            }
            g gVar2 = this.f7544i;
            if (gVar2 != null) {
                float fI = this.f7555u;
                if (fI == -1.0f) {
                    fI = n.h.i(v10);
                }
                gVar2.k(fI);
                boolean z10 = this.f7558y == 3;
                this.f7548m = z10;
                this.f7544i.m(z10 ? 0.0f : 1.0f);
            }
            J();
            if (n.c.c(v10) == 0) {
                n.c.s(v10, 1);
            }
        }
        if (this.f7559z == null) {
            this.f7559z = new r4.c(coordinatorLayout.getContext(), coordinatorLayout, this.O);
        }
        int top = v10.getTop();
        coordinatorLayout.v(i10, v10);
        this.E = coordinatorLayout.getWidth();
        this.F = coordinatorLayout.getHeight();
        int height = v10.getHeight();
        this.D = height;
        this.f7552q = Math.max(0, this.F - height);
        this.f7553r = (int) ((1.0f - this.f7554s) * this.F);
        t();
        int i11 = this.f7558y;
        if (i11 == 3) {
            iZ = z();
        } else if (i11 == 6) {
            iZ = this.f7553r;
        } else {
            if (!this.f7556v || i11 != 5) {
                if (i11 == 4) {
                    iZ = this.t;
                } else if (i11 == 1 || i11 == 2) {
                    n.i(top - v10.getTop(), v10);
                }
                this.H = new WeakReference<>(x(v10));
                return true;
            }
            iZ = this.F;
        }
        n.i(iZ, v10);
        this.H = new WeakReference<>(x(v10));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean j(View view) {
        WeakReference<View> weakReference = this.H;
        return (weakReference == null || view != weakReference.get() || this.f7558y == 3) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void k(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int[] iArr, int i12) {
        int i13;
        if (i12 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.H;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v10.getTop();
        int i14 = top - i11;
        if (i11 > 0) {
            if (i14 < z()) {
                int iZ = top - z();
                iArr[1] = iZ;
                n.i(-iZ, v10);
                i13 = 3;
                E(i13);
            } else {
                if (!this.x) {
                    return;
                }
                iArr[1] = i11;
                n.i(-i11, v10);
                E(1);
            }
        } else if (i11 < 0 && !view.canScrollVertically(-1)) {
            int i15 = this.t;
            if (i14 > i15 && !this.f7556v) {
                int i16 = top - i15;
                iArr[1] = i16;
                n.i(-i16, v10);
                i13 = 4;
                E(i13);
            } else {
                if (!this.x) {
                    return;
                }
                iArr[1] = i11;
                n.i(-i11, v10);
                E(1);
            }
        }
        w(v10.getTop());
        this.B = i11;
        this.C = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void l(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void n(View view, Parcelable parcelable) {
        e eVar = (e) parcelable;
        int i10 = this.f7537a;
        if (i10 != 0) {
            if (i10 == -1 || (i10 & 1) == 1) {
                this.d = eVar.d;
            }
            if (i10 == -1 || (i10 & 2) == 2) {
                this.f7538b = eVar.f7567e;
            }
            if (i10 == -1 || (i10 & 4) == 4) {
                this.f7556v = eVar.f7568f;
            }
            if (i10 == -1 || (i10 & 8) == 8) {
                this.f7557w = eVar.f7569g;
            }
        }
        int i11 = eVar.f7566c;
        if (i11 == 1 || i11 == 2) {
            this.f7558y = 4;
        } else {
            this.f7558y = i11;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final Parcelable o(View view) {
        return new e(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean p(CoordinatorLayout coordinatorLayout, V v10, View view, View view2, int i10, int i11) {
        this.B = 0;
        this.C = false;
        return (i10 & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:48:0x009b  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b0  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void q(CoordinatorLayout coordinatorLayout, V v10, View view, int i10) {
        int top;
        int i11;
        int i12;
        int top2;
        int i13;
        float yVelocity;
        int i14 = 3;
        if (v10.getTop() == z()) {
            E(3);
            return;
        }
        WeakReference<View> weakReference = this.H;
        if (weakReference != null && view == weakReference.get() && this.C) {
            if (this.B > 0) {
                if (this.f7538b) {
                    i12 = this.f7552q;
                } else {
                    int top3 = v10.getTop();
                    i11 = this.f7553r;
                    if (top3 > i11) {
                        i14 = 6;
                        i12 = i11;
                    } else {
                        i12 = this.f7551p;
                    }
                }
            } else if (this.f7556v) {
                VelocityTracker velocityTracker = this.J;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.f7539c);
                    yVelocity = this.J.getYVelocity(this.K);
                }
                if (H(v10, yVelocity)) {
                    i12 = this.F;
                    i14 = 5;
                } else if (this.B == 0) {
                    top2 = v10.getTop();
                    if (this.f7538b) {
                        i13 = this.f7553r;
                        if (top2 < i13) {
                            if (top2 < Math.abs(top2 - this.t)) {
                                i12 = this.f7551p;
                            }
                        } else if (Math.abs(top2 - i13) < Math.abs(top2 - this.t)) {
                        }
                        i11 = this.f7553r;
                        i14 = 6;
                        i12 = i11;
                    } else if (Math.abs(top2 - this.f7552q) < Math.abs(top2 - this.t)) {
                        i12 = this.f7552q;
                    }
                    i12 = this.t;
                    i14 = 4;
                } else {
                    if (!this.f7538b) {
                        top = v10.getTop();
                        if (Math.abs(top - this.f7553r) < Math.abs(top - this.t)) {
                            i11 = this.f7553r;
                            i14 = 6;
                            i12 = i11;
                        }
                    }
                    i12 = this.t;
                    i14 = 4;
                }
            } else if (this.B == 0) {
                top2 = v10.getTop();
                if (this.f7538b) {
                    i13 = this.f7553r;
                    if (top2 < i13) {
                        if (top2 < Math.abs(top2 - this.t)) {
                            i12 = this.f7551p;
                        }
                    } else if (Math.abs(top2 - i13) < Math.abs(top2 - this.t)) {
                    }
                    i11 = this.f7553r;
                    i14 = 6;
                    i12 = i11;
                } else if (Math.abs(top2 - this.f7552q) < Math.abs(top2 - this.t)) {
                    i12 = this.f7552q;
                }
                i12 = this.t;
                i14 = 4;
            } else {
                if (!this.f7538b) {
                    top = v10.getTop();
                    if (Math.abs(top - this.f7553r) < Math.abs(top - this.t)) {
                        i11 = this.f7553r;
                        i14 = 6;
                        i12 = i11;
                    }
                }
                i12 = this.t;
                i14 = 4;
            }
            I(v10, i14, i12, false);
            this.C = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean r(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        if (!v10.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f7558y == 1 && actionMasked == 0) {
            return true;
        }
        r4.c cVar = this.f7559z;
        if (cVar != null) {
            cVar.k(motionEvent);
        }
        if (actionMasked == 0) {
            this.K = -1;
            VelocityTracker velocityTracker = this.J;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.J = null;
            }
        }
        if (this.J == null) {
            this.J = VelocityTracker.obtain();
        }
        this.J.addMovement(motionEvent);
        if (this.f7559z != null && actionMasked == 2 && !this.A) {
            float fAbs = Math.abs(this.L - motionEvent.getY());
            r4.c cVar2 = this.f7559z;
            if (fAbs > cVar2.f15717b) {
                cVar2.b(motionEvent.getPointerId(motionEvent.getActionIndex()), v10);
            }
        }
        return !this.A;
    }

    public final void s(V v10, o4.b.a aVar, int i10) {
        n.k(v10, aVar, new c(i10));
    }

    public final void t() {
        int iU = u();
        if (this.f7538b) {
            this.t = Math.max(this.F - iU, this.f7552q);
        } else {
            this.t = this.F - iU;
        }
    }

    public final int u() {
        int i10;
        if (this.f7540e) {
            return Math.min(Math.max(this.f7541f, this.F - ((this.E * 9) / 16)), this.D);
        }
        return (this.f7546k || (i10 = this.f7545j) <= 0) ? this.d : Math.max(this.d, i10 + this.f7542g);
    }

    public final void v(Context context, AttributeSet attributeSet, boolean z10, ColorStateList colorStateList) {
        if (this.f7543h) {
            this.f7547l = k.b(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
            g gVar = new g(this.f7547l);
            this.f7544i = gVar;
            gVar.i(context);
            if (z10 && colorStateList != null) {
                this.f7544i.l(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
            this.f7544i.setTint(typedValue.data);
        }
    }

    public final void w(int i10) {
        V v10 = this.G.get();
        if (v10 != null) {
            ArrayList<d> arrayList = this.I;
            if (arrayList.isEmpty()) {
                return;
            }
            if (i10 <= this.t) {
                z();
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                arrayList.get(i11).a(v10);
            }
        }
    }

    public final int z() {
        return this.f7538b ? this.f7552q : this.f7551p;
    }
}
