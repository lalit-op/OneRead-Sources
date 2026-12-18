package androidx.drawerlayout.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n4.n;
import n4.s;

/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    public static final int[] B = {R.attr.colorPrimaryDark};
    public static final int[] C = {R.attr.layout_gravity};
    public Matrix A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f3598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3600c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f3601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r4.c f3602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r4.c f3603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g f3604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f3605i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3606j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3607k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3608l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3609m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3610n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3611o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3612p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3613q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public d f3614r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f3615s;
    public float t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f3616u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f3617v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object f3618w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList<View> f3619y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Rect f3620z;

    public class a implements View.OnApplyWindowInsetsListener {
        @Override // android.view.View.OnApplyWindowInsetsListener
        public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            DrawerLayout drawerLayout = (DrawerLayout) view;
            boolean z10 = windowInsets.getSystemWindowInsetTop() > 0;
            drawerLayout.f3618w = windowInsets;
            drawerLayout.x = z10;
            drawerLayout.setWillNotDraw(!z10 && drawerLayout.getBackground() == null);
            drawerLayout.requestLayout();
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    public class b extends n4.a {
        public b() {
            new Rect();
        }

        @Override // n4.a
        public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.a(view, accessibilityEvent);
            }
            accessibilityEvent.getText();
            DrawerLayout drawerLayout = DrawerLayout.this;
            View viewF = drawerLayout.f();
            if (viewF == null) {
                return true;
            }
            int iH = drawerLayout.h(viewF);
            drawerLayout.getClass();
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            Gravity.getAbsoluteGravity(iH, n.d.d(drawerLayout));
            return true;
        }

        @Override // n4.a
        public final void c(View view, AccessibilityEvent accessibilityEvent) {
            super.c(view, accessibilityEvent);
            accessibilityEvent.setClassName(DrawerLayout.class.getName());
        }

        @Override // n4.a
        public final void d(View view, o4.b bVar) {
            int[] iArr = DrawerLayout.B;
            View.AccessibilityDelegate accessibilityDelegate = this.f14715a;
            AccessibilityNodeInfo accessibilityNodeInfo = bVar.f14968a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            bVar.g(DrawerLayout.class.getName());
            accessibilityNodeInfo.setFocusable(false);
            accessibilityNodeInfo.setFocused(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) o4.b.a.f14971e.f14982a);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) o4.b.a.f14972f.f14982a);
        }

        @Override // n4.a
        public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            int[] iArr = DrawerLayout.B;
            return super.f(viewGroup, view, accessibilityEvent);
        }
    }

    public static final class c extends n4.a {
        @Override // n4.a
        public final void d(View view, o4.b bVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f14715a;
            AccessibilityNodeInfo accessibilityNodeInfo = bVar.f14968a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            int[] iArr = DrawerLayout.B;
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            if ((n.c.c(view) == 4 || n.c.c(view) == 2) ? false : true) {
                return;
            }
            bVar.f14969b = -1;
            accessibilityNodeInfo.setParent(null);
        }
    }

    public interface d {
        void a();

        void b();

        void c();

        void d();
    }

    public static class e extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3622b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f3623c;
        public int d;

        public e() {
            super(-1, -1);
            this.f3621a = 0;
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3621a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.C);
            this.f3621a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3621a = 0;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3621a = 0;
        }

        public e(e eVar) {
            super((ViewGroup.MarginLayoutParams) eVar);
            this.f3621a = 0;
            this.f3621a = eVar.f3621a;
        }
    }

    public static class f extends q4.a {
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3624c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3625e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3626f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f3627g;

        public static class a implements Parcelable.ClassLoaderCreator<f> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new f(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new f[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final f createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new f(parcel, classLoader);
            }
        }

        public f(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3624c = 0;
            this.f3624c = parcel.readInt();
            this.d = parcel.readInt();
            this.f3625e = parcel.readInt();
            this.f3626f = parcel.readInt();
            this.f3627g = parcel.readInt();
        }

        public f(Parcelable parcelable) {
            super(parcelable);
            this.f3624c = 0;
        }

        @Override // q4.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f15396a, i10);
            parcel.writeInt(this.f3624c);
            parcel.writeInt(this.d);
            parcel.writeInt(this.f3625e);
            parcel.writeInt(this.f3626f);
            parcel.writeInt(this.f3627g);
        }
    }

    public class g extends r4.c.AbstractC0185c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public r4.c f3629b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f3630c = new a();

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                View viewD;
                int width;
                g gVar = g.this;
                int i10 = gVar.f3629b.f15729o;
                int i11 = gVar.f3628a;
                boolean z10 = i11 == 3;
                DrawerLayout drawerLayout = DrawerLayout.this;
                if (z10) {
                    viewD = drawerLayout.d(3);
                    width = (viewD != null ? -viewD.getWidth() : 0) + i10;
                } else {
                    viewD = drawerLayout.d(5);
                    width = drawerLayout.getWidth() - i10;
                }
                if (viewD != null) {
                    if (((!z10 || viewD.getLeft() >= width) && (z10 || viewD.getLeft() <= width)) || drawerLayout.g(viewD) != 0) {
                        return;
                    }
                    e eVar = (e) viewD.getLayoutParams();
                    gVar.f3629b.s(viewD, width, viewD.getTop());
                    eVar.f3623c = true;
                    drawerLayout.invalidate();
                    View viewD2 = drawerLayout.d(i11 == 3 ? 5 : 3);
                    if (viewD2 != null) {
                        drawerLayout.b(viewD2);
                    }
                    if (drawerLayout.f3613q) {
                        return;
                    }
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    int childCount = drawerLayout.getChildCount();
                    for (int i12 = 0; i12 < childCount; i12++) {
                        drawerLayout.getChildAt(i12).dispatchTouchEvent(motionEventObtain);
                    }
                    motionEventObtain.recycle();
                    drawerLayout.f3613q = true;
                }
            }
        }

        public g(int i10) {
            this.f3628a = i10;
        }

        @Override // r4.c.AbstractC0185c
        public final int a(View view, int i10) {
            int width;
            int width2;
            DrawerLayout drawerLayout = DrawerLayout.this;
            if (drawerLayout.a(3, view)) {
                width2 = -view.getWidth();
                width = 0;
            } else {
                width = drawerLayout.getWidth();
                width2 = width - view.getWidth();
            }
            return Math.max(width2, Math.min(i10, width));
        }

        @Override // r4.c.AbstractC0185c
        public final int b(View view, int i10) {
            return view.getTop();
        }

        @Override // r4.c.AbstractC0185c
        public final int c(View view) {
            DrawerLayout.this.getClass();
            if (DrawerLayout.j(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // r4.c.AbstractC0185c
        public final void e(int i10, int i11) {
            int i12 = (i10 & 1) == 1 ? 3 : 5;
            DrawerLayout drawerLayout = DrawerLayout.this;
            View viewD = drawerLayout.d(i12);
            if (viewD == null || drawerLayout.g(viewD) != 0) {
                return;
            }
            this.f3629b.b(i11, viewD);
        }

        @Override // r4.c.AbstractC0185c
        public final void f() {
            DrawerLayout.this.postDelayed(this.f3630c, 160L);
        }

        @Override // r4.c.AbstractC0185c
        public final void g(int i10, View view) {
            ((e) view.getLayoutParams()).f3623c = false;
            int i11 = this.f3628a == 3 ? 5 : 3;
            DrawerLayout drawerLayout = DrawerLayout.this;
            View viewD = drawerLayout.d(i11);
            if (viewD != null) {
                drawerLayout.b(viewD);
            }
        }

        @Override // r4.c.AbstractC0185c
        public final void h(int i10) {
            int i11;
            View rootView;
            View view = this.f3629b.f15733s;
            DrawerLayout drawerLayout = DrawerLayout.this;
            int i12 = drawerLayout.f3602f.f15716a;
            int i13 = drawerLayout.f3603g.f15716a;
            if (i12 == 1 || i13 == 1) {
                i11 = 1;
            } else {
                i11 = 2;
                if (i12 != 2 && i13 != 2) {
                    i11 = 0;
                }
            }
            if (view != null && i10 == 0) {
                float f10 = ((e) view.getLayoutParams()).f3622b;
                if (f10 == 0.0f) {
                    e eVar = (e) view.getLayoutParams();
                    if ((eVar.d & 1) == 1) {
                        eVar.d = 0;
                        ArrayList arrayList = drawerLayout.f3615s;
                        if (arrayList != null) {
                            for (int size = arrayList.size() - 1; size >= 0; size--) {
                                ((d) drawerLayout.f3615s.get(size)).d();
                            }
                        }
                        drawerLayout.n(view, false);
                        if (drawerLayout.hasWindowFocus() && (rootView = drawerLayout.getRootView()) != null) {
                            rootView.sendAccessibilityEvent(32);
                        }
                    }
                } else if (f10 == 1.0f) {
                    e eVar2 = (e) view.getLayoutParams();
                    if ((eVar2.d & 1) == 0) {
                        eVar2.d = 1;
                        ArrayList arrayList2 = drawerLayout.f3615s;
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                ((d) drawerLayout.f3615s.get(size2)).a();
                            }
                        }
                        drawerLayout.n(view, true);
                        if (drawerLayout.hasWindowFocus()) {
                            drawerLayout.sendAccessibilityEvent(32);
                        }
                    }
                }
            }
            if (i11 != drawerLayout.f3606j) {
                drawerLayout.f3606j = i11;
                ArrayList arrayList3 = drawerLayout.f3615s;
                if (arrayList3 != null) {
                    for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
                        ((d) drawerLayout.f3615s.get(size3)).b();
                    }
                }
            }
        }

        @Override // r4.c.AbstractC0185c
        public final void i(View view, int i10, int i11) {
            int width = view.getWidth();
            DrawerLayout drawerLayout = DrawerLayout.this;
            float width2 = (drawerLayout.a(3, view) ? i10 + width : drawerLayout.getWidth() - i10) / width;
            drawerLayout.m(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            drawerLayout.invalidate();
        }

        @Override // r4.c.AbstractC0185c
        public final void j(View view, float f10, float f11) {
            int i10;
            DrawerLayout drawerLayout = DrawerLayout.this;
            drawerLayout.getClass();
            float f12 = ((e) view.getLayoutParams()).f3622b;
            int width = view.getWidth();
            if (drawerLayout.a(3, view)) {
                i10 = (f10 > 0.0f || (f10 == 0.0f && f12 > 0.5f)) ? 0 : -width;
            } else {
                int width2 = drawerLayout.getWidth();
                if (f10 < 0.0f || (f10 == 0.0f && f12 > 0.5f)) {
                    width2 -= width;
                }
                i10 = width2;
            }
            this.f3629b.q(i10, view.getTop());
            drawerLayout.invalidate();
        }

        @Override // r4.c.AbstractC0185c
        public final boolean k(int i10, View view) {
            DrawerLayout drawerLayout = DrawerLayout.this;
            drawerLayout.getClass();
            return DrawerLayout.j(view) && drawerLayout.a(this.f3628a, view) && drawerLayout.g(view) == 0;
        }
    }

    public DrawerLayout(Context context) {
        this(context, null);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        new c();
        this.f3600c = -1728053248;
        this.f3601e = new Paint();
        this.f3608l = true;
        this.f3609m = 3;
        this.f3610n = 3;
        this.f3611o = 3;
        this.f3612p = 3;
        setDescendantFocusability(262144);
        float f10 = getResources().getDisplayMetrics().density;
        this.f3599b = (int) ((64.0f * f10) + 0.5f);
        float f11 = 400.0f * f10;
        g gVar = new g(3);
        this.f3604h = gVar;
        g gVar2 = new g(5);
        this.f3605i = gVar2;
        r4.c cVar = new r4.c(getContext(), this, gVar);
        cVar.f15717b = (int) (cVar.f15717b * 1.0f);
        this.f3602f = cVar;
        cVar.f15730p = 1;
        cVar.f15728n = f11;
        gVar.f3629b = cVar;
        r4.c cVar2 = new r4.c(getContext(), this, gVar2);
        cVar2.f15717b = (int) (cVar2.f15717b * 1.0f);
        this.f3603g = cVar2;
        cVar2.f15730p = 2;
        cVar2.f15728n = f11;
        gVar2.f3629b = cVar2;
        setFocusableInTouchMode(true);
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.c.s(this, 1);
        n.m(this, new b());
        setMotionEventSplittingEnabled(false);
        if (n.c.b(this)) {
            setOnApplyWindowInsetsListener(new a());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(B);
            try {
                this.f3617v = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        this.f3598a = f10 * 10.0f;
        this.f3619y = new ArrayList<>();
    }

    public static boolean i(View view) {
        return ((e) view.getLayoutParams()).f3621a == 0;
    }

    public static boolean j(View view) {
        int i10 = ((e) view.getLayoutParams()).f3621a;
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, n.d.d(view));
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public final boolean a(int i10, View view) {
        return (h(view) & i10) == i10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        int i12 = 0;
        boolean z10 = false;
        while (true) {
            ArrayList<View> arrayList2 = this.f3619y;
            if (i12 >= childCount) {
                if (!z10) {
                    int size = arrayList2.size();
                    for (int i13 = 0; i13 < size; i13++) {
                        View view = arrayList2.get(i13);
                        if (view.getVisibility() == 0) {
                            view.addFocusables(arrayList, i10, i11);
                        }
                    }
                }
                arrayList2.clear();
                return;
            }
            View childAt = getChildAt(i12);
            if (!j(childAt)) {
                arrayList2.add(childAt);
            } else {
                if (!j(childAt)) {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                }
                if ((((e) childAt.getLayoutParams()).d & 1) == 1) {
                    childAt.addFocusables(arrayList, i10, i11);
                    z10 = true;
                }
            }
            i12++;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        int i11;
        super.addView(view, i10, layoutParams);
        if (e() != null || j(view)) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            i11 = 4;
        } else {
            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
            i11 = 1;
        }
        n.c.s(view, i11);
    }

    public final void b(View view) {
        int width;
        int top;
        r4.c cVar;
        if (!j(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        e eVar = (e) view.getLayoutParams();
        if (this.f3608l) {
            eVar.f3622b = 0.0f;
            eVar.d = 0;
        } else {
            eVar.d |= 4;
            if (a(3, view)) {
                width = -view.getWidth();
                top = view.getTop();
                cVar = this.f3602f;
            } else {
                width = getWidth();
                top = view.getTop();
                cVar = this.f3603g;
            }
            cVar.s(view, width, top);
        }
        invalidate();
    }

    public final void c(boolean z10) {
        int width;
        int top;
        r4.c cVar;
        int childCount = getChildCount();
        boolean zS = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            e eVar = (e) childAt.getLayoutParams();
            if (j(childAt) && (!z10 || eVar.f3623c)) {
                int width2 = childAt.getWidth();
                if (a(3, childAt)) {
                    width = -width2;
                    top = childAt.getTop();
                    cVar = this.f3602f;
                } else {
                    width = getWidth();
                    top = childAt.getTop();
                    cVar = this.f3603g;
                }
                zS |= cVar.s(childAt, width, top);
                eVar.f3623c = false;
            }
        }
        g gVar = this.f3604h;
        DrawerLayout.this.removeCallbacks(gVar.f3630c);
        g gVar2 = this.f3605i;
        DrawerLayout.this.removeCallbacks(gVar2.f3630c);
        if (zS) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof e) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            fMax = Math.max(fMax, ((e) getChildAt(i10).getLayoutParams()).f3622b);
        }
        this.d = fMax;
        boolean zG = this.f3602f.g();
        boolean zG2 = this.f3603g.g();
        if (zG || zG2) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.k(this);
        }
    }

    public final View d(int i10) {
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, n.d.d(this)) & 7;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((h(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean zDispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.d <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y7 = motionEvent.getY();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            View childAt = getChildAt(i10);
            if (this.f3620z == null) {
                this.f3620z = new Rect();
            }
            childAt.getHitRect(this.f3620z);
            if (this.f3620z.contains((int) x, (int) y7) && !i(childAt)) {
                if (childAt.getMatrix().isIdentity()) {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                } else {
                    float scrollX2 = getScrollX() - childAt.getLeft();
                    float scrollY2 = getScrollY() - childAt.getTop();
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(scrollX2, scrollY2);
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.A == null) {
                            this.A = new Matrix();
                        }
                        matrix.invert(this.A);
                        motionEventObtain.transform(this.A);
                    }
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zDispatchGenericMotionEvent) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        int height = getHeight();
        boolean zI = i(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i10 = 0;
        if (zI) {
            int childCount = getChildCount();
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt != view && childAt.getVisibility() == 0) {
                    Drawable background = childAt.getBackground();
                    if ((background != null && background.getOpacity() == -1) && j(childAt) && childAt.getHeight() >= height) {
                        if (a(3, childAt)) {
                            int right = childAt.getRight();
                            if (right > i11) {
                                i11 = right;
                            }
                        } else {
                            int left = childAt.getLeft();
                            if (left < width) {
                                width = left;
                            }
                        }
                    }
                }
            }
            canvas.clipRect(i11, 0, width, getHeight());
            i10 = i11;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        canvas.restoreToCount(iSave);
        float f10 = this.d;
        if (f10 > 0.0f && zI) {
            int i13 = this.f3600c;
            Paint paint = this.f3601e;
            paint.setColor((((int) ((((-16777216) & i13) >>> 24) * f10)) << 24) | (i13 & 16777215));
            canvas.drawRect(i10, 0.0f, width, getHeight(), paint);
        }
        return zDrawChild;
    }

    public final View e() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((((e) childAt.getLayoutParams()).d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public final View f() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (j(childAt)) {
                if (!j(childAt)) {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                }
                if (((e) childAt.getLayoutParams()).f3622b > 0.0f) {
                    return childAt;
                }
            }
        }
        return null;
    }

    public final int g(View view) {
        if (!j(view)) {
            throw new IllegalArgumentException("View " + view + " is not a drawer");
        }
        int i10 = ((e) view.getLayoutParams()).f3621a;
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        int iD = n.d.d(this);
        if (i10 == 3) {
            int i11 = this.f3609m;
            if (i11 != 3) {
                return i11;
            }
            int i12 = iD == 0 ? this.f3611o : this.f3612p;
            if (i12 != 3) {
                return i12;
            }
        } else if (i10 == 5) {
            int i13 = this.f3610n;
            if (i13 != 3) {
                return i13;
            }
            int i14 = iD == 0 ? this.f3612p : this.f3611o;
            if (i14 != 3) {
                return i14;
            }
        } else if (i10 == 8388611) {
            int i15 = this.f3611o;
            if (i15 != 3) {
                return i15;
            }
            int i16 = iD == 0 ? this.f3609m : this.f3610n;
            if (i16 != 3) {
                return i16;
            }
        } else if (i10 == 8388613) {
            int i17 = this.f3612p;
            if (i17 != 3) {
                return i17;
            }
            int i18 = iD == 0 ? this.f3610n : this.f3609m;
            if (i18 != 3) {
                return i18;
            }
        }
        return 0;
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
        if (layoutParams instanceof e) {
            return new e((e) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    public float getDrawerElevation() {
        return this.f3598a;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f3617v;
    }

    public final int h(View view) {
        int i10 = ((e) view.getLayoutParams()).f3621a;
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        return Gravity.getAbsoluteGravity(i10, n.d.d(this));
    }

    public final void k(View view) {
        if (!j(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        e eVar = (e) view.getLayoutParams();
        if (this.f3608l) {
            eVar.f3622b = 1.0f;
            eVar.d = 1;
            n(view, true);
        } else {
            eVar.d |= 2;
            if (a(3, view)) {
                this.f3602f.s(view, 0, view.getTop());
            } else {
                this.f3603g.s(view, getWidth() - view.getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void l(int i10, int i11) {
        View viewD;
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i11, n.d.d(this));
        if (i11 == 3) {
            this.f3609m = i10;
        } else if (i11 == 5) {
            this.f3610n = i10;
        } else if (i11 == 8388611) {
            this.f3611o = i10;
        } else if (i11 == 8388613) {
            this.f3612p = i10;
        }
        if (i10 != 0) {
            (absoluteGravity == 3 ? this.f3602f : this.f3603g).a();
        }
        if (i10 != 1) {
            if (i10 == 2 && (viewD = d(absoluteGravity)) != null) {
                k(viewD);
                return;
            }
            return;
        }
        View viewD2 = d(absoluteGravity);
        if (viewD2 != null) {
            b(viewD2);
        }
    }

    public final void m(View view, float f10) {
        e eVar = (e) view.getLayoutParams();
        if (f10 == eVar.f3622b) {
            return;
        }
        eVar.f3622b = f10;
        ArrayList arrayList = this.f3615s;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((d) this.f3615s.get(size)).c();
            }
        }
    }

    public final void n(View view, boolean z10) {
        int i10;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((z10 || j(childAt)) && !(z10 && childAt == view)) {
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                i10 = 4;
            } else {
                WeakHashMap<View, s> weakHashMap2 = n.f14736a;
                i10 = 1;
            }
            n.c.s(childAt, i10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3608l = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3608l = true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.x || this.f3617v == null) {
            return;
        }
        Object obj = this.f3618w;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f3617v.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f3617v.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewH;
        boolean z11;
        boolean z12;
        boolean z13;
        int actionMasked = motionEvent.getActionMasked();
        r4.c cVar = this.f3602f;
        boolean zR = cVar.r(motionEvent) | this.f3603g.r(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                c(true);
                this.f3613q = false;
            } else if (actionMasked == 2) {
                int length = cVar.d.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        z12 = false;
                        break;
                    }
                    if ((cVar.f15725k & (1 << i10)) != 0) {
                        float f10 = cVar.f15720f[i10] - cVar.d[i10];
                        float f11 = cVar.f15721g[i10] - cVar.f15719e[i10];
                        float f12 = (f11 * f11) + (f10 * f10);
                        int i11 = cVar.f15717b;
                        if (f12 > i11 * i11) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        z12 = true;
                        break;
                    }
                    i10++;
                }
                if (z12) {
                    g gVar = this.f3604h;
                    DrawerLayout.this.removeCallbacks(gVar.f3630c);
                    g gVar2 = this.f3605i;
                    DrawerLayout.this.removeCallbacks(gVar2.f3630c);
                }
            } else if (actionMasked == 3) {
                c(true);
                this.f3613q = false;
            }
            z10 = false;
        } else {
            float x = motionEvent.getX();
            float y7 = motionEvent.getY();
            this.t = x;
            this.f3616u = y7;
            z10 = this.d > 0.0f && (viewH = cVar.h((int) x, (int) y7)) != null && i(viewH);
            this.f3613q = false;
        }
        if (zR || z10) {
            return true;
        }
        int childCount = getChildCount();
        int i12 = 0;
        while (true) {
            if (i12 >= childCount) {
                z11 = false;
                break;
            }
            if (((e) getChildAt(i12).getLayoutParams()).f3623c) {
                z11 = true;
                break;
            }
            i12++;
        }
        return z11 || this.f3613q;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            if (f() != null) {
                keyEvent.startTracking();
                return true;
            }
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return super.onKeyUp(i10, keyEvent);
        }
        View viewF = f();
        if (viewF != null && g(viewF) == 0) {
            c(false);
        }
        return viewF != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        float f10;
        int i14;
        int measuredHeight;
        int i15;
        int i16;
        this.f3607k = true;
        int i17 = i12 - i10;
        int childCount = getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (i(childAt)) {
                    int i19 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
                    childAt.layout(i19, ((ViewGroup.MarginLayoutParams) eVar).topMargin, childAt.getMeasuredWidth() + i19, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    if (a(3, childAt)) {
                        float f11 = measuredWidth;
                        i14 = (-measuredWidth) + ((int) (eVar.f3622b * f11));
                        f10 = (measuredWidth + i14) / f11;
                    } else {
                        float f12 = measuredWidth;
                        int i20 = i17 - ((int) (eVar.f3622b * f12));
                        f10 = (i17 - i20) / f12;
                        i14 = i20;
                    }
                    boolean z11 = f10 != eVar.f3622b;
                    int i21 = eVar.f3621a & ShapeTypes.BORDER_CALLOUT_2;
                    if (i21 != 16) {
                        if (i21 != 80) {
                            measuredHeight = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                            i15 = measuredWidth + i14;
                            i16 = measuredHeight2 + measuredHeight;
                        } else {
                            int i22 = i13 - i11;
                            measuredHeight = (i22 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - childAt.getMeasuredHeight();
                            i15 = measuredWidth + i14;
                            i16 = i22 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                        }
                        childAt.layout(i14, measuredHeight, i15, i16);
                    } else {
                        int i23 = i13 - i11;
                        int i24 = (i23 - measuredHeight2) / 2;
                        int i25 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                        if (i24 < i25) {
                            i24 = i25;
                        } else {
                            int i26 = i24 + measuredHeight2;
                            int i27 = i23 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                            if (i26 > i27) {
                                i24 = i27 - measuredHeight2;
                            }
                        }
                        childAt.layout(i14, i24, measuredWidth + i14, measuredHeight2 + i24);
                    }
                    if (z11) {
                        m(childAt, f10);
                    }
                    int i28 = eVar.f3622b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i28) {
                        childAt.setVisibility(i28);
                    }
                }
            }
        }
        this.f3607k = false;
        this.f3608l = false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode != Integer.MIN_VALUE && mode == 0) {
                size = 300;
            }
            if (mode2 != Integer.MIN_VALUE && mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        if (this.f3618w != null) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            if (n.c.b(this)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        WeakHashMap<View, s> weakHashMap2 = n.f14736a;
        int iD = n.d.d(this);
        int childCount = getChildCount();
        boolean z11 = false;
        boolean z12 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (z10) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(eVar.f3621a, iD);
                    boolean zB = n.c.b(childAt);
                    WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.f3618w;
                    if (zB) {
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) eVar).leftMargin = windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) eVar).topMargin = windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) eVar).rightMargin = windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom();
                    }
                }
                if (i(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) eVar).leftMargin) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) eVar).topMargin) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin, 1073741824));
                } else {
                    if (!j(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i12 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    float fI = n.h.i(childAt);
                    float f10 = this.f3598a;
                    if (fI != f10) {
                        n.h.s(childAt, f10);
                    }
                    int iH = h(childAt) & 7;
                    boolean z13 = iH == 3;
                    if ((z13 && z11) || (!z13 && z12)) {
                        throw new IllegalStateException(alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder("Child drawer has absolute gravity "), (iH & 3) != 3 ? (iH & 5) == 5 ? "RIGHT" : Integer.toHexString(iH) : "LEFT", " but this DrawerLayout already has a drawer view along that edge"));
                    }
                    if (z13) {
                        z11 = true;
                    } else {
                        z12 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i10, this.f3599b + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin, ((ViewGroup.MarginLayoutParams) eVar).width), ViewGroup.getChildMeasureSpec(i11, ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin, ((ViewGroup.MarginLayoutParams) eVar).height));
                }
            }
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        View viewD;
        if (!(parcelable instanceof f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        f fVar = (f) parcelable;
        super.onRestoreInstanceState(fVar.f15396a);
        int i10 = fVar.f3624c;
        if (i10 != 0 && (viewD = d(i10)) != null) {
            k(viewD);
        }
        int i11 = fVar.d;
        if (i11 != 3) {
            l(i11, 3);
        }
        int i12 = fVar.f3625e;
        if (i12 != 3) {
            l(i12, 5);
        }
        int i13 = fVar.f3626f;
        if (i13 != 3) {
            l(i13, 8388611);
        }
        int i14 = fVar.f3627g;
        if (i14 != 3) {
            l(i14, 8388613);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        f fVar = new f(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            e eVar = (e) getChildAt(i10).getLayoutParams();
            int i11 = eVar.d;
            boolean z10 = i11 == 1;
            boolean z11 = i11 == 2;
            if (z10 || z11) {
                fVar.f3624c = eVar.f3621a;
                break;
            }
        }
        fVar.d = this.f3609m;
        fVar.f3625e = this.f3610n;
        fVar.f3626f = this.f3611o;
        fVar.f3627g = this.f3612p;
        return fVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewE;
        r4.c cVar = this.f3602f;
        cVar.k(motionEvent);
        this.f3603g.k(motionEvent);
        int action = motionEvent.getAction() & FunctionEval.FunctionID.EXTERNAL_FUNC;
        if (action != 0) {
            if (action == 1) {
                float x = motionEvent.getX();
                float y7 = motionEvent.getY();
                View viewH = cVar.h((int) x, (int) y7);
                if (viewH != null && i(viewH)) {
                    float f10 = x - this.t;
                    float f11 = y7 - this.f3616u;
                    int i10 = cVar.f15717b;
                    z10 = (f11 * f11) + (f10 * f10) >= ((float) (i10 * i10)) || (viewE = e()) == null || g(viewE) == 2;
                }
                c(z10);
            } else if (action == 3) {
                c(true);
            }
            return true;
        }
        float x6 = motionEvent.getX();
        float y10 = motionEvent.getY();
        this.t = x6;
        this.f3616u = y10;
        this.f3613q = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (z10) {
            c(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3607k) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawerElevation(float f10) {
        this.f3598a = f10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (j(childAt)) {
                float f11 = this.f3598a;
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                n.h.s(childAt, f11);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(d dVar) {
        ArrayList arrayList;
        d dVar2 = this.f3614r;
        if (dVar2 != null && (arrayList = this.f3615s) != null) {
            arrayList.remove(dVar2);
        }
        if (dVar != null) {
            if (this.f3615s == null) {
                this.f3615s = new ArrayList();
            }
            this.f3615s.add(dVar);
        }
        this.f3614r = dVar;
    }

    public void setDrawerLockMode(int i10) {
        l(i10, 3);
        l(i10, 5);
    }

    public void setScrimColor(int i10) {
        this.f3600c = i10;
        invalidate();
    }

    public void setStatusBarBackground(int i10) {
        Drawable drawableB;
        if (i10 != 0) {
            Context context = getContext();
            Object obj = androidx.core.content.a.f3557a;
            drawableB = androidx.core.content.a.c.b(context, i10);
        } else {
            drawableB = null;
        }
        this.f3617v = drawableB;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f3617v = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i10) {
        this.f3617v = new ColorDrawable(i10);
        invalidate();
    }
}
