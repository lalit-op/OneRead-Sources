package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import n4.x;

/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final int[] f4271g0 = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final a f4272h0 = new a();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final b f4273i0 = new b();
    public int A;
    public float B;
    public float C;
    public float D;
    public float E;
    public int F;
    public VelocityTracker G;
    public int H;
    public int I;
    public int J;
    public int K;
    public EdgeEffect L;
    public EdgeEffect M;
    public boolean N;
    public boolean O;
    public int P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4274a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ArrayList f4275a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<f> f4276b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public j f4277b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f4278c;
    public j c0;
    public final Rect d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public ArrayList f4279d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m5.a f4280e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final c f4281e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4282f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f4283f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Parcelable f4285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Scroller f4286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4287j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public k f4288k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4289l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f4290m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4291n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4292o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f4293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f4294q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4295r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4296s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4297u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4298v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4299w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4300y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4301z;

    public static class a implements Comparator<f> {
        @Override // java.util.Comparator
        public final int compare(f fVar, f fVar2) {
            return fVar.f4305a - fVar2.f4305a;
        }
    }

    public static class b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewPager viewPager = ViewPager.this;
            viewPager.setScrollState(0);
            viewPager.q();
        }
    }

    public class d implements n4.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f4303a = new Rect();

        public d() {
        }

        @Override // n4.j
        public final x a(View view, x xVar) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            WindowInsets windowInsetsG = xVar.g();
            if (windowInsetsG != null) {
                WindowInsets windowInsetsB = n.g.b(view, windowInsetsG);
                if (!windowInsetsB.equals(windowInsetsG)) {
                    xVar = x.h(windowInsetsB, view);
                }
            }
            if (xVar.f14753a.j()) {
                return xVar;
            }
            int iB = xVar.b();
            Rect rect = this.f4303a;
            rect.left = iB;
            rect.top = xVar.d();
            rect.right = xVar.c();
            rect.bottom = xVar.a();
            ViewPager viewPager = ViewPager.this;
            int childCount = viewPager.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                x xVarB = n.b(viewPager.getChildAt(i10), xVar);
                rect.left = Math.min(xVarB.b(), rect.left);
                rect.top = Math.min(xVarB.d(), rect.top);
                rect.right = Math.min(xVarB.c(), rect.right);
                rect.bottom = Math.min(xVarB.a(), rect.bottom);
            }
            return xVar.f(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface e {
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f4306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f4307c;
        public float d;
    }

    public static class g extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f4310c;
        public boolean d;

        public g() {
            super(-1, -1);
            this.f4310c = 0.0f;
        }

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4310c = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f4271g0);
            this.f4309b = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public class h extends n4.a {
        public h() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x001a  */
        @Override // n4.a
        public final void c(View view, AccessibilityEvent accessibilityEvent) {
            boolean z10;
            m5.a aVar;
            super.c(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            ViewPager viewPager = ViewPager.this;
            m5.a aVar2 = viewPager.f4280e;
            if (aVar2 != null) {
                z10 = aVar2.a() > 1;
            }
            accessibilityEvent.setScrollable(z10);
            if (accessibilityEvent.getEventType() != 4096 || (aVar = viewPager.f4280e) == null) {
                return;
            }
            accessibilityEvent.setItemCount(aVar.a());
            accessibilityEvent.setFromIndex(viewPager.f4282f);
            accessibilityEvent.setToIndex(viewPager.f4282f);
        }

        @Override // n4.a
        public final void d(View view, o4.b bVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f14715a;
            AccessibilityNodeInfo accessibilityNodeInfo = bVar.f14968a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            bVar.g(ViewPager.class.getName());
            ViewPager viewPager = ViewPager.this;
            m5.a aVar = viewPager.f4280e;
            accessibilityNodeInfo.setScrollable(aVar != null && aVar.a() > 1);
            if (viewPager.canScrollHorizontally(1)) {
                bVar.a(4096);
            }
            if (viewPager.canScrollHorizontally(-1)) {
                bVar.a(8192);
            }
        }

        @Override // n4.a
        public final boolean g(View view, int i10, Bundle bundle) {
            int i11;
            if (super.g(view, i10, bundle)) {
                return true;
            }
            ViewPager viewPager = ViewPager.this;
            if (i10 != 4096) {
                if (i10 != 8192 || !viewPager.canScrollHorizontally(-1)) {
                    return false;
                }
                i11 = viewPager.f4282f - 1;
            } else {
                if (!viewPager.canScrollHorizontally(1)) {
                    return false;
                }
                i11 = viewPager.f4282f + 1;
            }
            viewPager.setCurrentItem(i11);
            return true;
        }
    }

    public interface i {
        void b(ViewPager viewPager, m5.a aVar, m5.a aVar2);
    }

    public interface j {
        void a(int i10);

        void c(int i10);

        void d(int i10, float f10);
    }

    public class k extends DataSetObserver {
        public k() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            ViewPager.this.e();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            ViewPager.this.e();
        }
    }

    public static class l extends q4.a {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4312c;
        public Parcelable d;

        public static class a implements Parcelable.ClassLoaderCreator<l> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new l(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new l[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final l createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new l(parcel, classLoader);
            }
        }

        public l(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? l.class.getClassLoader() : classLoader;
            this.f4312c = parcel.readInt();
            this.d = parcel.readParcelable(classLoader);
        }

        public l(Parcelable parcelable) {
            super(parcelable);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FragmentPager.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" position=");
            return a.j.j(sb2, this.f4312c, "}");
        }

        @Override // q4.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f15396a, i10);
            parcel.writeInt(this.f4312c);
            parcel.writeParcelable(this.d, i10);
        }
    }

    public ViewPager(Context context) {
        super(context);
        this.f4276b = new ArrayList<>();
        this.f4278c = new f();
        this.d = new Rect();
        this.f4284g = -1;
        this.f4285h = null;
        this.f4293p = -3.4028235E38f;
        this.f4294q = Float.MAX_VALUE;
        this.f4298v = 1;
        this.F = -1;
        this.N = true;
        this.f4281e0 = new c();
        this.f4283f0 = 0;
        k();
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4276b = new ArrayList<>();
        this.f4278c = new f();
        this.d = new Rect();
        this.f4284g = -1;
        this.f4285h = null;
        this.f4293p = -3.4028235E38f;
        this.f4294q = Float.MAX_VALUE;
        this.f4298v = 1;
        this.F = -1;
        this.N = true;
        this.f4281e0 = new c();
        this.f4283f0 = 0;
        k();
    }

    public static boolean c(int i10, int i11, int i12, View view, boolean z10) {
        int i13;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i14 = i11 + scrollX;
                if (i14 >= childAt.getLeft() && i14 < childAt.getRight() && (i13 = i12 + scrollY) >= childAt.getTop() && i13 < childAt.getBottom() && c(i10, i14 - childAt.getLeft(), i13 - childAt.getTop(), childAt, true)) {
                    return true;
                }
            }
        }
        return z10 && view.canScrollHorizontally(-i10);
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z10) {
        if (this.t != z10) {
            this.t = z10;
        }
    }

    public final void a(int i10) {
        new f().f4305a = i10;
        this.f4280e.getClass();
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        f fVarH;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() == 0 && (fVarH = h(childAt)) != null && fVarH.f4305a == this.f4282f) {
                    childAt.addFocusables(arrayList, i10, i11);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i11 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList<View> arrayList) {
        f fVarH;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (fVarH = h(childAt)) != null && fVarH.f4305a == this.f4282f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        g gVar = (g) layoutParams;
        boolean z10 = gVar.f4308a | (view.getClass().getAnnotation(e.class) != null);
        gVar.f4308a = z10;
        if (!this.f4296s) {
            super.addView(view, i10, layoutParams);
        } else {
            if (z10) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            gVar.d = true;
            addViewInLayout(view, i10, layoutParams);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00bd A[PHI: r0
  0x00bd: PHI (r0v5 int) = (r0v3 int), (r0v10 int) binds: [B:46:0x00bb, B:29:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c4  */
    public final boolean b(int i10) {
        int i11;
        boolean zN;
        boolean z10;
        View viewFindFocus = findFocus();
        boolean z11 = true;
        boolean zN2 = false;
        if (viewFindFocus == this) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    z10 = false;
                    break;
                }
                if (parent == this) {
                    z10 = true;
                    break;
                }
                parent = parent.getParent();
            }
            if (!z10) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(viewFindFocus.getClass().getSimpleName());
                for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    sb2.append(" => ");
                    sb2.append(parent2.getClass().getSimpleName());
                }
                Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb2.toString());
                viewFindFocus = null;
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i10);
        if (viewFindNextFocus != null && viewFindNextFocus != viewFindFocus) {
            Rect rect = this.d;
            if (i10 == 17) {
                int i12 = g(viewFindNextFocus, rect).left;
                int i13 = g(viewFindFocus, rect).left;
                if (viewFindFocus != null && i12 >= i13) {
                    i11 = this.f4282f;
                    if (i11 > 0) {
                        this.f4297u = false;
                        v(i11 - 1, 0, true, false);
                    } else {
                        z11 = false;
                    }
                    zN2 = z11;
                }
            } else if (i10 == 66) {
                int i14 = g(viewFindNextFocus, rect).left;
                int i15 = g(viewFindFocus, rect).left;
                if (viewFindFocus != null && i14 <= i15) {
                    zN = n();
                }
                zN2 = zN;
            }
            zN = viewFindNextFocus.requestFocus();
            zN2 = zN;
        } else if (i10 == 17 || i10 == 1) {
            i11 = this.f4282f;
            if (i11 > 0) {
                this.f4297u = false;
                v(i11 - 1, 0, true, false);
            } else {
                z11 = false;
            }
            zN2 = z11;
        } else if (i10 == 66 || i10 == 2) {
            zN2 = n();
        }
        if (zN2) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i10));
        }
        return zN2;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i10) {
        if (this.f4280e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i10 < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.f4293p));
        }
        return i10 > 0 && scrollX < ((int) (((float) clientWidth) * this.f4294q));
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof g) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.f4287j = true;
        if (this.f4286i.isFinished() || !this.f4286i.computeScrollOffset()) {
            d(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f4286i.getCurrX();
        int currY = this.f4286i.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!o(currX)) {
                this.f4286i.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.c.k(this);
    }

    public final void d(boolean z10) {
        boolean z11 = this.f4283f0 == 2;
        if (z11) {
            setScrollingCacheEnabled(false);
            if (!this.f4286i.isFinished()) {
                this.f4286i.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f4286i.getCurrX();
                int currY = this.f4286i.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        o(currX);
                    }
                }
            }
        }
        this.f4297u = false;
        int i10 = 0;
        while (true) {
            ArrayList<f> arrayList = this.f4276b;
            if (i10 >= arrayList.size()) {
                break;
            }
            f fVar = arrayList.get(i10);
            if (fVar.f4306b) {
                fVar.f4306b = false;
                z11 = true;
            }
            i10++;
        }
        if (z11) {
            c cVar = this.f4281e0;
            if (!z10) {
                cVar.run();
            } else {
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                n.c.m(this, cVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zB;
        int i10;
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        if (keyEvent.getAction() != 0) {
            zB = false;
        } else {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode != 61) {
                        zB = false;
                    } else if (keyEvent.hasNoModifiers()) {
                        zB = b(2);
                    } else if (keyEvent.hasModifiers(1)) {
                        zB = b(1);
                    } else {
                        zB = false;
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    zB = n();
                } else {
                    i10 = 66;
                    zB = b(i10);
                }
            } else if (keyEvent.hasModifiers(2)) {
                int i11 = this.f4282f;
                if (i11 > 0) {
                    this.f4297u = false;
                    v(i11 - 1, 0, true, false);
                    zB = true;
                } else {
                    zB = false;
                }
            } else {
                i10 = 17;
                zB = b(i10);
            }
        }
        return zB;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        f fVarH;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (fVarH = h(childAt)) != null && fVarH.f4305a == this.f4282f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        m5.a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f4280e) != null && aVar.a() > 1)) {
            if (!this.L.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.f4293p * width);
                this.L.setSize(height, width);
                zDraw = false | this.L.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.M.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f4294q + 1.0f)) * width2);
                this.M.setSize(height2, width2);
                zDraw |= this.M.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.L.finish();
            this.M.finish();
        }
        if (zDraw) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f4290m;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public final void e() {
        int iA = this.f4280e.a();
        this.f4274a = iA;
        ArrayList<f> arrayList = this.f4276b;
        boolean z10 = arrayList.size() < (this.f4298v * 2) + 1 && arrayList.size() < iA;
        int i10 = this.f4282f;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            f fVar = arrayList.get(i11);
            m5.a aVar = this.f4280e;
            fVar.getClass();
            aVar.getClass();
        }
        Collections.sort(arrayList, f4272h0);
        if (z10) {
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                g gVar = (g) getChildAt(i12).getLayoutParams();
                if (!gVar.f4308a) {
                    gVar.f4310c = 0.0f;
                }
            }
            v(i10, 0, false, true);
            requestLayout();
        }
    }

    public final void f(int i10) {
        j jVar = this.f4277b0;
        if (jVar != null) {
            jVar.c(i10);
        }
        ArrayList arrayList = this.f4275a0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                j jVar2 = (j) this.f4275a0.get(i11);
                if (jVar2 != null) {
                    jVar2.c(i10);
                }
            }
        }
        j jVar3 = this.c0;
        if (jVar3 != null) {
            jVar3.c(i10);
        }
    }

    public final Rect g(View view, Rect rect) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        while (true) {
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup) || parent == this) {
                break;
            }
            view = (ViewGroup) parent;
            rect.left = view.getLeft() + rect.left;
            rect.right = view.getRight() + rect.right;
            rect.top = view.getTop() + rect.top;
            rect.bottom = view.getBottom() + rect.bottom;
        }
        return rect;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public m5.a getAdapter() {
        return this.f4280e;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        throw null;
    }

    public int getCurrentItem() {
        return this.f4282f;
    }

    public int getOffscreenPageLimit() {
        return this.f4298v;
    }

    public int getPageMargin() {
        return this.f4289l;
    }

    public final f h(View view) {
        int i10 = 0;
        while (true) {
            ArrayList<f> arrayList = this.f4276b;
            if (i10 >= arrayList.size()) {
                return null;
            }
            f fVar = arrayList.get(i10);
            m5.a aVar = this.f4280e;
            fVar.getClass();
            if (aVar.b()) {
                return fVar;
            }
            i10++;
        }
    }

    public final f i() {
        f fVar;
        int i10;
        int clientWidth = getClientWidth();
        float f10 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f11 = clientWidth > 0 ? this.f4289l / clientWidth : 0.0f;
        f fVar2 = null;
        float f12 = 0.0f;
        int i11 = -1;
        int i12 = 0;
        boolean z10 = true;
        while (true) {
            ArrayList<f> arrayList = this.f4276b;
            if (i12 >= arrayList.size()) {
                return fVar2;
            }
            f fVar3 = arrayList.get(i12);
            if (z10 || fVar3.f4305a == (i10 = i11 + 1)) {
                fVar = fVar3;
            } else {
                float f13 = f10 + f12 + f11;
                f fVar4 = this.f4278c;
                fVar4.d = f13;
                fVar4.f4305a = i10;
                this.f4280e.getClass();
                fVar4.f4307c = 1.0f;
                i12--;
                fVar = fVar4;
            }
            f10 = fVar.d;
            float f14 = fVar.f4307c + f10 + f11;
            if (!z10 && scrollX < f10) {
                return fVar2;
            }
            if (scrollX < f14 || i12 == arrayList.size() - 1) {
                return fVar;
            }
            int i13 = fVar.f4305a;
            float f15 = fVar.f4307c;
            i12++;
            z10 = false;
            f fVar5 = fVar;
            i11 = i13;
            f12 = f15;
            fVar2 = fVar5;
        }
    }

    public final f j(int i10) {
        int i11 = 0;
        while (true) {
            ArrayList<f> arrayList = this.f4276b;
            if (i11 >= arrayList.size()) {
                return null;
            }
            f fVar = arrayList.get(i11);
            if (fVar.f4305a == i10) {
                return fVar;
            }
            i11++;
        }
    }

    public final void k() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f4286i = new Scroller(context, f4273i0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.A = viewConfiguration.getScaledPagingTouchSlop();
        this.H = (int) (400.0f * f10);
        this.I = viewConfiguration.getScaledMaximumFlingVelocity();
        this.L = new EdgeEffect(context);
        this.M = new EdgeEffect(context);
        this.J = (int) (25.0f * f10);
        this.K = (int) (2.0f * f10);
        this.f4300y = (int) (f10 * 16.0f);
        n.m(this, new h());
        if (n.c.c(this) == 0) {
            n.c.s(this, 1);
        }
        n.h.u(this, new d());
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    public final void l(int i10, float f10, int i11) {
        int iMax;
        int width;
        int left;
        if (this.P > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f4308a) {
                    int i13 = gVar.f4309b & 7;
                    if (i13 != 1) {
                        if (i13 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i13 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i14 = iMax;
                    width = paddingLeft;
                    paddingLeft = i14;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        j jVar = this.f4277b0;
        if (jVar != null) {
            jVar.d(i10, f10);
        }
        ArrayList arrayList = this.f4275a0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i15 = 0; i15 < size; i15++) {
                j jVar2 = (j) this.f4275a0.get(i15);
                if (jVar2 != null) {
                    jVar2.d(i10, f10);
                }
            }
        }
        j jVar3 = this.c0;
        if (jVar3 != null) {
            jVar3.d(i10, f10);
        }
        this.O = true;
    }

    public final void m(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.F) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.B = motionEvent.getX(i10);
            this.F = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.G;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean n() {
        m5.a aVar = this.f4280e;
        if (aVar == null || this.f4282f >= aVar.a() - 1) {
            return false;
        }
        int i10 = this.f4282f + 1;
        this.f4297u = false;
        v(i10, 0, true, false);
        return true;
    }

    public final boolean o(int i10) {
        if (this.f4276b.size() == 0) {
            if (this.N) {
                return false;
            }
            this.O = false;
            l(0, 0.0f, 0);
            if (this.O) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        f fVarI = i();
        int clientWidth = getClientWidth();
        int i11 = this.f4289l;
        int i12 = clientWidth + i11;
        float f10 = clientWidth;
        int i13 = fVarI.f4305a;
        float f11 = ((i10 / f10) - fVarI.d) / (fVarI.f4307c + (i11 / f10));
        this.O = false;
        l(i13, f11, (int) (i12 * f11));
        if (this.O) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f4281e0);
        Scroller scroller = this.f4286i;
        if (scroller != null && !scroller.isFinished()) {
            this.f4286i.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i10;
        float f10;
        super.onDraw(canvas);
        if (this.f4289l <= 0 || this.f4290m == null) {
            return;
        }
        ArrayList<f> arrayList = this.f4276b;
        if (arrayList.size() <= 0 || this.f4280e == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f11 = width;
        float f12 = this.f4289l / f11;
        int i11 = 0;
        f fVar = arrayList.get(0);
        float f13 = fVar.d;
        int size = arrayList.size();
        int i12 = fVar.f4305a;
        int i13 = arrayList.get(size - 1).f4305a;
        while (i12 < i13) {
            while (true) {
                i10 = fVar.f4305a;
                if (i12 <= i10 || i11 >= size) {
                    break;
                }
                i11++;
                fVar = arrayList.get(i11);
            }
            if (i12 == i10) {
                float f14 = fVar.d;
                float f15 = fVar.f4307c;
                f10 = (f14 + f15) * f11;
                f13 = f14 + f15 + f12;
            } else {
                this.f4280e.getClass();
                f10 = (f13 + 1.0f) * f11;
                f13 = 1.0f + f12 + f13;
            }
            if (this.f4289l + f10 > scrollX) {
                this.f4290m.setBounds(Math.round(f10), this.f4291n, Math.round(this.f4289l + f10), this.f4292o);
                this.f4290m.draw(canvas);
            }
            if (f10 > scrollX + width) {
                return;
            }
            i12++;
            arrayList = arrayList;
            f12 = f12;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & FunctionEval.FunctionID.EXTERNAL_FUNC;
        if (action == 3 || action == 1) {
            t();
            return false;
        }
        if (action != 0) {
            if (this.f4299w) {
                return true;
            }
            if (this.x) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.D = x;
            this.B = x;
            float y7 = motionEvent.getY();
            this.E = y7;
            this.C = y7;
            this.F = motionEvent.getPointerId(0);
            this.x = false;
            this.f4287j = true;
            this.f4286i.computeScrollOffset();
            if (this.f4283f0 != 2 || Math.abs(this.f4286i.getFinalX() - this.f4286i.getCurrX()) <= this.K) {
                d(false);
                this.f4299w = false;
            } else {
                this.f4286i.abortAnimation();
                this.f4297u = false;
                q();
                this.f4299w = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                setScrollState(1);
            }
        } else if (action == 2) {
            int i10 = this.F;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                float x6 = motionEvent.getX(iFindPointerIndex);
                float f10 = x6 - this.B;
                float fAbs = Math.abs(f10);
                float y10 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y10 - this.E);
                if (f10 != 0.0f) {
                    float f11 = this.B;
                    if (!((f11 < ((float) this.f4301z) && f10 > 0.0f) || (f11 > ((float) (getWidth() - this.f4301z)) && f10 < 0.0f)) && c((int) f10, (int) x6, (int) y10, this, false)) {
                        this.B = x6;
                        this.C = y10;
                        this.x = true;
                        return false;
                    }
                }
                float f12 = this.A;
                if (fAbs > f12 && fAbs * 0.5f > fAbs2) {
                    this.f4299w = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                    float f13 = this.D;
                    float f14 = this.A;
                    this.B = f10 > 0.0f ? f13 + f14 : f13 - f14;
                    this.C = y10;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > f12) {
                    this.x = true;
                }
                if (this.f4299w && p(x6)) {
                    WeakHashMap<View, s> weakHashMap = n.f14736a;
                    n.c.k(this);
                }
            }
        } else if (action == 6) {
            m(motionEvent);
        }
        if (this.G == null) {
            this.G = VelocityTracker.obtain();
        }
        this.G.addMovement(motionEvent);
        return this.f4299w;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        f fVarH;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f4308a) {
                    int i18 = gVar.f4309b;
                    int i19 = i18 & 7;
                    int i20 = i18 & ShapeTypes.BORDER_CALLOUT_2;
                    if (i19 != 1) {
                        if (i19 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i19 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i14 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i20 != 16) {
                            if (i20 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i20 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i15 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i21 = paddingLeft + scrollX;
                            childAt.layout(i21, paddingTop, childAt.getMeasuredWidth() + i21, childAt.getMeasuredHeight() + paddingTop);
                            i16++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i15 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i22 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i22;
                        int i23 = paddingLeft + scrollX;
                        childAt.layout(i23, paddingTop, childAt.getMeasuredWidth() + i23, childAt.getMeasuredHeight() + paddingTop);
                        i16++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i14 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i24 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i24;
                    if (i20 != 16) {
                        if (i20 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i20 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i15 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i25 = paddingLeft + scrollX;
                        childAt.layout(i25, paddingTop, childAt.getMeasuredWidth() + i25, childAt.getMeasuredHeight() + paddingTop);
                        i16++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i15 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i26 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i26;
                    int i27 = paddingLeft + scrollX;
                    childAt.layout(i27, paddingTop, childAt.getMeasuredWidth() + i27, childAt.getMeasuredHeight() + paddingTop);
                    i16++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i28 = (i14 - paddingLeft) - paddingRight;
        for (int i29 = 0; i29 < childCount; i29++) {
            View childAt2 = getChildAt(i29);
            if (childAt2.getVisibility() != 8) {
                g gVar2 = (g) childAt2.getLayoutParams();
                if (!gVar2.f4308a && (fVarH = h(childAt2)) != null) {
                    float f10 = i28;
                    int i30 = ((int) (fVarH.d * f10)) + paddingLeft;
                    if (gVar2.d) {
                        gVar2.d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f10 * gVar2.f4310c), 1073741824), View.MeasureSpec.makeMeasureSpec((i15 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i30, paddingTop, childAt2.getMeasuredWidth() + i30, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f4291n = paddingTop;
        this.f4292o = i15 - paddingBottom;
        this.P = i16;
        if (this.N) {
            z11 = false;
            u(this.f4282f, 0, false, false);
        } else {
            z11 = false;
        }
        this.N = z11;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:36:0x0089  */
    /* JADX WARN: Code duplicated, block: B:39:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af A[SYNTHETIC] */
    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        g gVar;
        g gVar2;
        int i12;
        int i13;
        int i14;
        setMeasuredDimension(View.getDefaultSize(0, i10), View.getDefaultSize(0, i11));
        int measuredWidth = getMeasuredWidth();
        this.f4301z = Math.min(measuredWidth / 10, this.f4300y);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i15 = 0;
        while (true) {
            boolean z10 = true;
            int i16 = 1073741824;
            if (i15 >= childCount) {
                break;
            }
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8 && (gVar2 = (g) childAt.getLayoutParams()) != null && gVar2.f4308a) {
                int i17 = gVar2.f4309b;
                int i18 = i17 & 7;
                int i19 = i17 & ShapeTypes.BORDER_CALLOUT_2;
                boolean z11 = i19 == 48 || i19 == 80;
                if (i18 != 3 && i18 != 5) {
                    z10 = false;
                }
                int i20 = Integer.MIN_VALUE;
                if (z11) {
                    i20 = 1073741824;
                } else {
                    i12 = z10 ? 1073741824 : Integer.MIN_VALUE;
                    i13 = ((ViewGroup.LayoutParams) gVar2).width;
                    if (i13 != -2) {
                        if (i13 == -1) {
                            i13 = paddingLeft;
                        }
                        i20 = 1073741824;
                    } else {
                        i13 = paddingLeft;
                    }
                    i14 = ((ViewGroup.LayoutParams) gVar2).height;
                    if (i14 != -2) {
                        i14 = measuredHeight;
                        i16 = i12;
                    } else if (i14 == -1) {
                        i14 = measuredHeight;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i13, i20), View.MeasureSpec.makeMeasureSpec(i14, i16));
                    if (z11) {
                        measuredHeight -= childAt.getMeasuredHeight();
                    } else if (z10) {
                        paddingLeft -= childAt.getMeasuredWidth();
                    }
                }
                i13 = ((ViewGroup.LayoutParams) gVar2).width;
                if (i13 != -2) {
                    if (i13 == -1) {
                        i13 = paddingLeft;
                    }
                    i20 = 1073741824;
                } else {
                    i13 = paddingLeft;
                }
                i14 = ((ViewGroup.LayoutParams) gVar2).height;
                if (i14 != -2) {
                    i14 = measuredHeight;
                    i16 = i12;
                } else if (i14 == -1) {
                    i14 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i13, i20), View.MeasureSpec.makeMeasureSpec(i14, i16));
                if (z11) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z10) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i15++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f4295r = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f4296s = true;
        q();
        this.f4296s = false;
        int childCount2 = getChildCount();
        for (int i21 = 0; i21 < childCount2; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8 && ((gVar = (g) childAt2.getLayoutParams()) == null || !gVar.f4308a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * gVar.f4310c), 1073741824), this.f4295r);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i10, Rect rect) {
        int i11;
        int i12;
        int i13;
        f fVarH;
        int childCount = getChildCount();
        if ((i10 & 2) != 0) {
            i12 = childCount;
            i11 = 0;
            i13 = 1;
        } else {
            i11 = childCount - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (fVarH = h(childAt)) != null && fVarH.f4305a == this.f4282f && childAt.requestFocus(i10, rect)) {
                return true;
            }
            i11 += i13;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof l)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        l lVar = (l) parcelable;
        super.onRestoreInstanceState(lVar.f15396a);
        if (this.f4280e != null) {
            v(lVar.f4312c, 0, false, true);
        } else {
            this.f4284g = lVar.f4312c;
            this.f4285h = lVar.d;
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        l lVar = new l(super.onSaveInstanceState());
        lVar.f4312c = this.f4282f;
        m5.a aVar = this.f4280e;
        if (aVar != null) {
            aVar.getClass();
            lVar.d = null;
        }
        return lVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            int i14 = this.f4289l;
            s(i10, i12, i14, i14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0198  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        m5.a aVar;
        int pointerId;
        boolean zT = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f4280e) == null || aVar.a() == 0) {
            return false;
        }
        if (this.G == null) {
            this.G = VelocityTracker.obtain();
        }
        this.G.addMovement(motionEvent);
        int action = motionEvent.getAction() & FunctionEval.FunctionID.EXTERNAL_FUNC;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!this.f4299w) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.F);
                        if (iFindPointerIndex == -1) {
                            zT = t();
                        } else {
                            float x = motionEvent.getX(iFindPointerIndex);
                            float fAbs = Math.abs(x - this.B);
                            float y7 = motionEvent.getY(iFindPointerIndex);
                            float fAbs2 = Math.abs(y7 - this.C);
                            if (fAbs > this.A && fAbs > fAbs2) {
                                this.f4299w = true;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                                float f10 = this.D;
                                this.B = x - f10 > 0.0f ? f10 + this.A : f10 - this.A;
                                this.C = y7;
                                setScrollState(1);
                                setScrollingCacheEnabled(true);
                                ViewParent parent2 = getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                    if (this.f4299w) {
                        zT = false | p(motionEvent.getX(motionEvent.findPointerIndex(this.F)));
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.B = motionEvent.getX(actionIndex);
                        pointerId = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        m(motionEvent);
                        this.B = motionEvent.getX(motionEvent.findPointerIndex(this.F));
                    }
                } else if (this.f4299w) {
                    u(this.f4282f, 0, true, false);
                    zT = t();
                }
            } else if (this.f4299w) {
                VelocityTracker velocityTracker = this.G;
                velocityTracker.computeCurrentVelocity(1000, this.I);
                int xVelocity = (int) velocityTracker.getXVelocity(this.F);
                this.f4297u = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                f fVarI = i();
                float f11 = clientWidth;
                float f12 = this.f4289l / f11;
                int iMax = fVarI.f4305a;
                float f13 = ((scrollX / f11) - fVarI.d) / (fVarI.f4307c + f12);
                if (Math.abs((int) (motionEvent.getX(motionEvent.findPointerIndex(this.F)) - this.D)) <= this.J || Math.abs(xVelocity) <= this.H) {
                    iMax += (int) (f13 + (iMax >= this.f4282f ? 0.4f : 0.6f));
                } else if (xVelocity <= 0) {
                    iMax++;
                }
                ArrayList<f> arrayList = this.f4276b;
                if (arrayList.size() > 0) {
                    iMax = Math.max(arrayList.get(0).f4305a, Math.min(iMax, arrayList.get(arrayList.size() - 1).f4305a));
                }
                v(iMax, xVelocity, true, true);
                zT = t();
            }
            if (zT) {
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                n.c.k(this);
            }
            return true;
        }
        this.f4286i.abortAnimation();
        this.f4297u = false;
        q();
        float x6 = motionEvent.getX();
        this.D = x6;
        this.B = x6;
        float y10 = motionEvent.getY();
        this.E = y10;
        this.C = y10;
        pointerId = motionEvent.getPointerId(0);
        this.F = pointerId;
        if (zT) {
            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
            n.c.k(this);
        }
        return true;
    }

    public final boolean p(float f10) {
        boolean z10;
        boolean z11;
        float f11 = this.B - f10;
        this.B = f10;
        float scrollX = getScrollX() + f11;
        float clientWidth = getClientWidth();
        float f12 = this.f4293p * clientWidth;
        float f13 = this.f4294q * clientWidth;
        ArrayList<f> arrayList = this.f4276b;
        boolean z12 = false;
        f fVar = arrayList.get(0);
        f fVar2 = arrayList.get(arrayList.size() - 1);
        if (fVar.f4305a != 0) {
            f12 = fVar.d * clientWidth;
            z10 = false;
        } else {
            z10 = true;
        }
        if (fVar2.f4305a != this.f4280e.a() - 1) {
            f13 = fVar2.d * clientWidth;
            z11 = false;
        } else {
            z11 = true;
        }
        if (scrollX < f12) {
            if (z10) {
                this.L.onPull(Math.abs(f12 - scrollX) / clientWidth);
                z12 = true;
            }
            scrollX = f12;
        } else if (scrollX > f13) {
            if (z11) {
                this.M.onPull(Math.abs(scrollX - f13) / clientWidth);
                z12 = true;
            }
            scrollX = f13;
        }
        int i10 = (int) scrollX;
        this.B = (scrollX - i10) + this.B;
        scrollTo(i10, getScrollY());
        o(i10);
        return z12;
    }

    public final void q() {
        r(this.f4282f);
    }

    public final void r(int i10) {
        f fVarJ;
        String hexString;
        ArrayList<f> arrayList;
        f fVar;
        f fVarH;
        int i11;
        int i12;
        f fVar2;
        f fVar3;
        int i13;
        int i14 = this.f4282f;
        f fVarH2 = null;
        if (i14 != i10) {
            fVarJ = j(i14);
            this.f4282f = i10;
        } else {
            fVarJ = null;
        }
        if (this.f4280e == null || this.f4297u || getWindowToken() == null) {
            return;
        }
        this.f4280e.getClass();
        int i15 = this.f4298v;
        int iMax = Math.max(0, this.f4282f - i15);
        int iA = this.f4280e.a();
        int iMin = Math.min(iA - 1, this.f4282f + i15);
        if (iA != this.f4274a) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.f4274a + ", found: " + iA + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.f4280e.getClass());
        }
        int i16 = 0;
        while (true) {
            arrayList = this.f4276b;
            if (i16 < arrayList.size()) {
                fVar = arrayList.get(i16);
                int i17 = fVar.f4305a;
                int i18 = this.f4282f;
                if (i17 >= i18) {
                    if (i17 != i18) {
                        break;
                    } else {
                        break;
                    }
                }
                i16++;
            }
            fVar = null;
            break;
        }
        if (fVar == null && iA > 0) {
            a(this.f4282f);
            throw null;
        }
        if (fVar != null) {
            int i19 = i16 - 1;
            fVarH2 = i19 >= 0 ? arrayList.get(i19) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - fVar.f4307c) + (getPaddingLeft() / clientWidth);
            int i20 = this.f4282f - 1;
            float f10 = 0.0f;
            int i21 = i19;
            while (i20 >= 0) {
                if (f10 < paddingLeft || i20 >= iMax) {
                    i13 = iMax;
                    if (fVarH2 == null || i20 != fVarH2.f4305a) {
                        a(i20);
                        throw null;
                    }
                    f10 += fVarH2.f4307c;
                    i21--;
                    fVarH2 = i21 >= 0 ? arrayList.get(i21) : null;
                } else {
                    if (fVarH2 == null) {
                        break;
                    }
                    i13 = iMax;
                    if (i20 == fVarH2.f4305a && !fVarH2.f4306b) {
                        arrayList.remove(i21);
                        this.f4280e.getClass();
                        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
                    }
                }
                i20--;
                iMax = i13;
            }
            float f11 = fVar.f4307c;
            int i22 = i16 + 1;
            if (f11 < 2.0f) {
                f fVar4 = i22 < arrayList.size() ? arrayList.get(i22) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : 2.0f + (getPaddingRight() / clientWidth);
                int i23 = i22;
                for (int i24 = this.f4282f + 1; i24 < iA; i24++) {
                    if (f11 < paddingRight || i24 <= iMin) {
                        if (fVar4 == null || i24 != fVar4.f4305a) {
                            a(i24);
                            throw null;
                        }
                        f11 += fVar4.f4307c;
                        i23++;
                        fVar4 = i23 < arrayList.size() ? arrayList.get(i23) : null;
                    } else {
                        if (fVar4 == null) {
                            break;
                        }
                        if (i24 == fVar4.f4305a && !fVar4.f4306b) {
                            arrayList.remove(i23);
                            this.f4280e.getClass();
                            throw new UnsupportedOperationException("Required method destroyItem was not overridden");
                        }
                    }
                }
            }
            fVarH2 = null;
            int iA2 = this.f4280e.a();
            int clientWidth2 = getClientWidth();
            float f12 = clientWidth2 > 0 ? this.f4289l / clientWidth2 : 0.0f;
            if (fVarJ != null) {
                int i25 = fVarJ.f4305a;
                int i26 = fVar.f4305a;
                if (i25 < i26) {
                    float f13 = fVarJ.d + fVarJ.f4307c + f12;
                    int i27 = i25 + 1;
                    int i28 = 0;
                    while (i27 <= fVar.f4305a && i28 < arrayList.size()) {
                        while (true) {
                            fVar3 = arrayList.get(i28);
                            if (i27 <= fVar3.f4305a || i28 >= arrayList.size() - 1) {
                                break;
                            } else {
                                i28++;
                            }
                        }
                        while (i27 < fVar3.f4305a) {
                            this.f4280e.getClass();
                            f13 += 1.0f + f12;
                            i27++;
                        }
                        fVar3.d = f13;
                        f13 += fVar3.f4307c + f12;
                        i27++;
                    }
                } else if (i25 > i26) {
                    int size = arrayList.size() - 1;
                    float f14 = fVarJ.d;
                    while (true) {
                        i25--;
                        if (i25 < fVar.f4305a || size < 0) {
                            break;
                        }
                        while (true) {
                            fVar2 = arrayList.get(size);
                            if (i25 >= fVar2.f4305a || size <= 0) {
                                break;
                            } else {
                                size--;
                            }
                        }
                        while (i25 > fVar2.f4305a) {
                            this.f4280e.getClass();
                            f14 -= 1.0f + f12;
                            i25--;
                        }
                        f14 -= fVar2.f4307c + f12;
                        fVar2.d = f14;
                    }
                }
            }
            int size2 = arrayList.size();
            float f15 = fVar.d;
            int i29 = fVar.f4305a;
            int i30 = i29 - 1;
            this.f4293p = i29 == 0 ? f15 : -3.4028235E38f;
            int i31 = iA2 - 1;
            this.f4294q = i29 == i31 ? (fVar.f4307c + f15) - 1.0f : Float.MAX_VALUE;
            while (i19 >= 0) {
                f fVar5 = arrayList.get(i19);
                while (true) {
                    i12 = fVar5.f4305a;
                    if (i30 <= i12) {
                        break;
                    }
                    i30--;
                    this.f4280e.getClass();
                    f15 -= 1.0f + f12;
                }
                f15 -= fVar5.f4307c + f12;
                fVar5.d = f15;
                if (i12 == 0) {
                    this.f4293p = f15;
                }
                i19--;
                i30--;
            }
            float f16 = fVar.d + fVar.f4307c + f12;
            int i32 = fVar.f4305a;
            while (true) {
                i32++;
                if (i22 >= size2) {
                    break;
                }
                f fVar6 = arrayList.get(i22);
                while (true) {
                    i11 = fVar6.f4305a;
                    if (i32 >= i11) {
                        break;
                    }
                    i32++;
                    this.f4280e.getClass();
                    f16 += 1.0f + f12;
                }
                if (i11 == i31) {
                    this.f4294q = (fVar6.f4307c + f16) - 1.0f;
                }
                fVar6.d = f16;
                f16 += fVar6.f4307c + f12;
                i22++;
            }
            this.f4280e.getClass();
        }
        this.f4280e.getClass();
        int childCount = getChildCount();
        for (int i33 = 0; i33 < childCount; i33++) {
            View childAt = getChildAt(i33);
            g gVar = (g) childAt.getLayoutParams();
            gVar.getClass();
            if (!gVar.f4308a && gVar.f4310c == 0.0f && (fVarH = h(childAt)) != null) {
                gVar.f4310c = fVarH.f4307c;
                int i34 = fVarH.f4305a;
                gVar.getClass();
            }
        }
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            if (viewFindFocus != null) {
                while (true) {
                    Object parent = viewFindFocus.getParent();
                    if (parent == this) {
                        fVarH2 = h(viewFindFocus);
                        break;
                    } else if (parent == null || !(parent instanceof View)) {
                        break;
                    } else {
                        viewFindFocus = (View) parent;
                    }
                }
            }
            if (fVarH2 == null || fVarH2.f4305a != this.f4282f) {
                for (int i35 = 0; i35 < getChildCount(); i35++) {
                    View childAt2 = getChildAt(i35);
                    f fVarH3 = h(childAt2);
                    if (fVarH3 != null && fVarH3.f4305a == this.f4282f && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.f4296s) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public final void s(int i10, int i11, int i12, int i13) {
        int iMin;
        if (i11 <= 0 || this.f4276b.isEmpty()) {
            f fVarJ = j(this.f4282f);
            iMin = (int) ((fVarJ != null ? Math.min(fVarJ.d, this.f4294q) : 0.0f) * ((i10 - getPaddingLeft()) - getPaddingRight()));
            if (iMin == getScrollX()) {
                return;
            } else {
                d(false);
            }
        } else if (!this.f4286i.isFinished()) {
            this.f4286i.setFinalX(getCurrentItem() * getClientWidth());
            return;
        } else {
            iMin = (int) ((getScrollX() / (((i11 - getPaddingLeft()) - getPaddingRight()) + i13)) * (((i10 - getPaddingLeft()) - getPaddingRight()) + i12));
        }
        scrollTo(iMin, getScrollY());
    }

    public void setAdapter(m5.a aVar) {
        m5.a aVar2 = this.f4280e;
        if (aVar2 != null) {
            synchronized (aVar2) {
            }
            this.f4280e.getClass();
            ArrayList<f> arrayList = this.f4276b;
            if (arrayList.size() > 0) {
                f fVar = arrayList.get(0);
                m5.a aVar3 = this.f4280e;
                int i10 = fVar.f4305a;
                aVar3.getClass();
                throw new UnsupportedOperationException("Required method destroyItem was not overridden");
            }
            this.f4280e.getClass();
            arrayList.clear();
            int i11 = 0;
            while (i11 < getChildCount()) {
                if (!((g) getChildAt(i11).getLayoutParams()).f4308a) {
                    removeViewAt(i11);
                    i11--;
                }
                i11++;
            }
            this.f4282f = 0;
            scrollTo(0, 0);
        }
        m5.a aVar4 = this.f4280e;
        this.f4280e = aVar;
        this.f4274a = 0;
        if (aVar != null) {
            if (this.f4288k == null) {
                this.f4288k = new k();
            }
            this.f4280e.c();
            this.f4297u = false;
            boolean z10 = this.N;
            this.N = true;
            this.f4274a = this.f4280e.a();
            if (this.f4284g >= 0) {
                this.f4280e.getClass();
                v(this.f4284g, 0, false, true);
                this.f4284g = -1;
                this.f4285h = null;
            } else if (z10) {
                requestLayout();
            } else {
                q();
            }
        }
        ArrayList arrayList2 = this.f4279d0;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        int size = this.f4279d0.size();
        for (int i12 = 0; i12 < size; i12++) {
            ((i) this.f4279d0.get(i12)).b(this, aVar4, aVar);
        }
    }

    public void setCurrentItem(int i10) {
        this.f4297u = false;
        v(i10, 0, !this.N, false);
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i10 + " too small; defaulting to 1");
            i10 = 1;
        }
        if (i10 != this.f4298v) {
            this.f4298v = i10;
            q();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(j jVar) {
        this.f4277b0 = jVar;
    }

    public void setPageMargin(int i10) {
        int i11 = this.f4289l;
        this.f4289l = i10;
        int width = getWidth();
        s(width, width, i10, i11);
        requestLayout();
    }

    public void setPageMarginDrawable(int i10) {
        Context context = getContext();
        Object obj = androidx.core.content.a.f3557a;
        setPageMarginDrawable(androidx.core.content.a.c.b(context, i10));
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f4290m = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i10) {
        if (this.f4283f0 == i10) {
            return;
        }
        this.f4283f0 = i10;
        j jVar = this.f4277b0;
        if (jVar != null) {
            jVar.a(i10);
        }
        ArrayList arrayList = this.f4275a0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                j jVar2 = (j) this.f4275a0.get(i11);
                if (jVar2 != null) {
                    jVar2.a(i10);
                }
            }
        }
        j jVar3 = this.c0;
        if (jVar3 != null) {
            jVar3.a(i10);
        }
    }

    public final boolean t() {
        this.F = -1;
        this.f4299w = false;
        this.x = false;
        VelocityTracker velocityTracker = this.G;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.G = null;
        }
        this.L.onRelease();
        this.M.onRelease();
        return this.L.isFinished() || this.M.isFinished();
    }

    public final void u(int i10, int i11, boolean z10, boolean z11) {
        int iMax;
        int scrollX;
        int iAbs;
        f fVarJ = j(i10);
        if (fVarJ != null) {
            iMax = (int) (Math.max(this.f4293p, Math.min(fVarJ.d, this.f4294q)) * getClientWidth());
        } else {
            iMax = 0;
        }
        if (!z10) {
            if (z11) {
                f(i10);
            }
            d(false);
            scrollTo(iMax, 0);
            o(iMax);
            return;
        }
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
        } else {
            Scroller scroller = this.f4286i;
            if ((scroller == null || scroller.isFinished()) ? false : true) {
                scrollX = this.f4287j ? this.f4286i.getCurrX() : this.f4286i.getStartX();
                this.f4286i.abortAnimation();
                setScrollingCacheEnabled(false);
            } else {
                scrollX = getScrollX();
            }
            int i12 = scrollX;
            int scrollY = getScrollY();
            int i13 = iMax - i12;
            int i14 = 0 - scrollY;
            if (i13 == 0 && i14 == 0) {
                d(false);
                q();
                setScrollState(0);
            } else {
                setScrollingCacheEnabled(true);
                setScrollState(2);
                int clientWidth = getClientWidth();
                int i15 = clientWidth / 2;
                float f10 = clientWidth;
                float f11 = i15;
                float fSin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i13) * 1.0f) / f10) - 0.5f) * 0.47123894f)) * f11) + f11;
                int iAbs2 = Math.abs(i11);
                if (iAbs2 > 0) {
                    iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
                } else {
                    this.f4280e.getClass();
                    iAbs = (int) (((Math.abs(i13) / ((f10 * 1.0f) + this.f4289l)) + 1.0f) * 100.0f);
                }
                int iMin = Math.min(iAbs, 600);
                this.f4287j = false;
                this.f4286i.startScroll(i12, scrollY, i13, i14, iMin);
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                n.c.k(this);
            }
        }
        if (z11) {
            f(i10);
        }
    }

    public final void v(int i10, int i11, boolean z10, boolean z11) {
        m5.a aVar = this.f4280e;
        if (aVar == null || aVar.a() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        ArrayList<f> arrayList = this.f4276b;
        if (!z11 && this.f4282f == i10 && arrayList.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i10 < 0) {
            i10 = 0;
        } else if (i10 >= this.f4280e.a()) {
            i10 = this.f4280e.a() - 1;
        }
        int i12 = this.f4298v;
        int i13 = this.f4282f;
        if (i10 > i13 + i12 || i10 < i13 - i12) {
            for (int i14 = 0; i14 < arrayList.size(); i14++) {
                arrayList.get(i14).f4306b = true;
            }
        }
        boolean z12 = this.f4282f != i10;
        if (!this.N) {
            r(i10);
            u(i10, i11, z10, z12);
        } else {
            this.f4282f = i10;
            if (z12) {
                f(i10);
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f4290m;
    }
}
