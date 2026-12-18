package androidx.coordinatorlayout.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import n4.j;
import n4.n;
import n4.s;
import n4.x;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements n4.g, n4.h {
    public static final String t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Class<?>[] f3509u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final ThreadLocal<Map<String, Constructor<c>>> f3510v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final i f3511w;
    public static final m4.f x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b4.a<View> f3513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f3514c;
    public final ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f3515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f3516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3518h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f3519i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f3520j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f3521k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public g f3522l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3523m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public x f3524n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3525o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f3526p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f3527q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public a f3528r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final n4.i f3529s;

    public class a implements j {
        public a() {
        }

        @Override // n4.j
        public final x a(View view, x xVar) {
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            if (!Objects.equals(coordinatorLayout.f3524n, xVar)) {
                coordinatorLayout.f3524n = xVar;
                boolean z10 = xVar.d() > 0;
                coordinatorLayout.f3525o = z10;
                coordinatorLayout.setWillNotDraw(!z10 && coordinatorLayout.getBackground() == null);
                x.k kVar = xVar.f14753a;
                if (!kVar.j()) {
                    int childCount = coordinatorLayout.getChildCount();
                    for (int i10 = 0; i10 < childCount; i10++) {
                        View childAt = coordinatorLayout.getChildAt(i10);
                        WeakHashMap<View, s> weakHashMap = n.f14736a;
                        if (n.c.b(childAt) && ((f) childAt.getLayoutParams()).f3532a != null && kVar.j()) {
                            break;
                        }
                    }
                }
                coordinatorLayout.requestLayout();
            }
            return xVar;
        }
    }

    public interface b {
        c getBehavior();
    }

    public static abstract class c<V extends View> {
        public c() {
        }

        public c(Context context, AttributeSet attributeSet) {
        }

        public boolean a(View view, Rect rect) {
            return false;
        }

        public boolean b(View view, View view2) {
            return false;
        }

        public void c(f fVar) {
        }

        public boolean d(CoordinatorLayout coordinatorLayout, V v10, View view) {
            return false;
        }

        public void e(CoordinatorLayout coordinatorLayout, View view) {
        }

        public void f() {
        }

        public boolean g(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
            return false;
        }

        public boolean h(CoordinatorLayout coordinatorLayout, V v10, int i10) {
            return false;
        }

        public boolean i(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
            return false;
        }

        public boolean j(View view) {
            return false;
        }

        public void k(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int[] iArr, int i12) {
        }

        public void l(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int[] iArr) {
            iArr[0] = iArr[0] + i11;
            iArr[1] = iArr[1] + i12;
        }

        public boolean m(CoordinatorLayout coordinatorLayout, V v10, Rect rect, boolean z10) {
            return false;
        }

        public void n(View view, Parcelable parcelable) {
        }

        public Parcelable o(View view) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        public boolean p(CoordinatorLayout coordinatorLayout, V v10, View view, View view2, int i10, int i11) {
            return false;
        }

        public void q(CoordinatorLayout coordinatorLayout, V v10, View view, int i10) {
        }

        public boolean r(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
            return false;
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface d {
        Class<? extends c> value();
    }

    public class e implements ViewGroup.OnHierarchyChangeListener {
        public e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f3527q;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            coordinatorLayout.u(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = coordinatorLayout.f3527q;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public static class f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f3532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f3533b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3534c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3535e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f3536f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f3537g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f3538h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f3539i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f3540j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public View f3541k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public View f3542l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f3543m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f3544n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f3545o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f3546p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final Rect f3547q;

        public f() {
            super(-2, -2);
            this.f3533b = false;
            this.f3534c = 0;
            this.d = 0;
            this.f3535e = -1;
            this.f3536f = -1;
            this.f3537g = 0;
            this.f3538h = 0;
            this.f3547q = new Rect();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(Context context, AttributeSet attributeSet) {
            c cVarNewInstance;
            super(context, attributeSet);
            this.f3533b = false;
            this.f3534c = 0;
            this.d = 0;
            this.f3535e = -1;
            this.f3536f = -1;
            this.f3537g = 0;
            this.f3538h = 0;
            this.f3547q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rb.a.f15834i);
            this.f3534c = typedArrayObtainStyledAttributes.getInteger(0, 0);
            this.f3536f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            this.d = typedArrayObtainStyledAttributes.getInteger(2, 0);
            this.f3535e = typedArrayObtainStyledAttributes.getInteger(6, -1);
            this.f3537g = typedArrayObtainStyledAttributes.getInt(5, 0);
            this.f3538h = typedArrayObtainStyledAttributes.getInt(4, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
            this.f3533b = zHasValue;
            if (zHasValue) {
                String string = typedArrayObtainStyledAttributes.getString(3);
                String str = CoordinatorLayout.t;
                if (TextUtils.isEmpty(string)) {
                    cVarNewInstance = null;
                } else {
                    if (string.startsWith(".")) {
                        string = context.getPackageName() + string;
                    } else if (string.indexOf(46) < 0) {
                        String str2 = CoordinatorLayout.t;
                        if (!TextUtils.isEmpty(str2)) {
                            string = str2 + '.' + string;
                        }
                    }
                    try {
                        ThreadLocal<Map<String, Constructor<c>>> threadLocal = CoordinatorLayout.f3510v;
                        Map<String, Constructor<c>> map = threadLocal.get();
                        if (map == null) {
                            map = new HashMap<>();
                            threadLocal.set(map);
                        }
                        Constructor<c> constructor = map.get(string);
                        if (constructor == null) {
                            constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f3509u);
                            constructor.setAccessible(true);
                            map.put(string, constructor);
                        }
                        cVarNewInstance = constructor.newInstance(context, attributeSet);
                    } catch (Exception e4) {
                        throw new RuntimeException(a.a.d("Could not inflate Behavior subclass ", string), e4);
                    }
                }
                this.f3532a = cVarNewInstance;
            }
            typedArrayObtainStyledAttributes.recycle();
            c cVar = this.f3532a;
            if (cVar != null) {
                cVar.c(this);
            }
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3533b = false;
            this.f3534c = 0;
            this.d = 0;
            this.f3535e = -1;
            this.f3536f = -1;
            this.f3537g = 0;
            this.f3538h = 0;
            this.f3547q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3533b = false;
            this.f3534c = 0;
            this.d = 0;
            this.f3535e = -1;
            this.f3536f = -1;
            this.f3537g = 0;
            this.f3538h = 0;
            this.f3547q = new Rect();
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f3533b = false;
            this.f3534c = 0;
            this.d = 0;
            this.f3535e = -1;
            this.f3536f = -1;
            this.f3537g = 0;
            this.f3538h = 0;
            this.f3547q = new Rect();
        }

        public final boolean a(int i10) {
            if (i10 == 0) {
                return this.f3544n;
            }
            if (i10 != 1) {
                return false;
            }
            return this.f3545o;
        }
    }

    public class g implements ViewTreeObserver.OnPreDrawListener {
        public g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            CoordinatorLayout.this.u(0);
            return true;
        }
    }

    public static class h extends q4.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public SparseArray<Parcelable> f3549c;

        public static class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new h[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i10 = parcel.readInt();
            int[] iArr = new int[i10];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f3549c = new SparseArray<>(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                this.f3549c.append(iArr[i11], parcelableArray[i11]);
            }
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // q4.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f15396a, i10);
            SparseArray<Parcelable> sparseArray = this.f3549c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i11 = 0; i11 < size; i11++) {
                iArr[i11] = this.f3549c.keyAt(i11);
                parcelableArr[i11] = this.f3549c.valueAt(i11);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i10);
        }
    }

    public static class i implements Comparator<View> {
        @Override // java.util.Comparator
        public final int compare(View view, View view2) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            float fM = n.h.m(view);
            float fM2 = n.h.m(view2);
            if (fM > fM2) {
                return -1;
            }
            return fM < fM2 ? 1 : 0;
        }
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        t = r0 != null ? r0.getName() : null;
        f3511w = new i();
        f3509u = new Class[]{Context.class, AttributeSet.class};
        f3510v = new ThreadLocal<>();
        x = new m4.f(12);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.coordinatorLayoutStyle);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3512a = new ArrayList();
        this.f3513b = new b4.a<>();
        this.f3514c = new ArrayList();
        this.d = new ArrayList();
        this.f3515e = new int[2];
        this.f3516f = new int[2];
        this.f3529s = new n4.i(0);
        int[] iArr = rb.a.f15833h;
        TypedArray typedArrayObtainStyledAttributes = i10 == 0 ? context.obtainStyledAttributes(attributeSet, iArr, 0, 2131886802) : context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            if (i10 == 0) {
                saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 2131886802);
            } else {
                saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
            }
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.f3519i = intArray;
            float f10 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i11 = 0; i11 < length; i11++) {
                int[] iArr2 = this.f3519i;
                iArr2[i11] = (int) (iArr2[i11] * f10);
            }
        }
        this.f3526p = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
        C();
        super.setOnHierarchyChangeListener(new e());
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        if (n.c.c(this) == 0) {
            n.c.s(this, 1);
        }
    }

    public static void A(int i10, View view) {
        f fVar = (f) view.getLayoutParams();
        int i11 = fVar.f3539i;
        if (i11 != i10) {
            n.h(i10 - i11, view);
            fVar.f3539i = i10;
        }
    }

    public static void B(int i10, View view) {
        f fVar = (f) view.getLayoutParams();
        int i11 = fVar.f3540j;
        if (i11 != i10) {
            n.i(i10 - i11, view);
            fVar.f3540j = i10;
        }
    }

    public static Rect e() {
        Rect rect = (Rect) x.b();
        return rect == null ? new Rect() : rect;
    }

    public static void q(int i10, Rect rect, Rect rect2, f fVar, int i11, int i12) {
        int iWidth;
        int iHeight;
        int i13 = fVar.f3534c;
        if (i13 == 0) {
            i13 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i13, i10);
        int i14 = fVar.d;
        if ((i14 & 7) == 0) {
            i14 |= 8388611;
        }
        if ((i14 & ShapeTypes.BORDER_CALLOUT_2) == 0) {
            i14 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i14, i10);
        int i15 = absoluteGravity & 7;
        int i16 = absoluteGravity & ShapeTypes.BORDER_CALLOUT_2;
        int i17 = absoluteGravity2 & 7;
        int i18 = absoluteGravity2 & ShapeTypes.BORDER_CALLOUT_2;
        if (i17 != 1) {
            iWidth = i17 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i18 != 16) {
            iHeight = i18 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i15 == 1) {
            iWidth -= i11 / 2;
        } else if (i15 != 5) {
            iWidth -= i11;
        }
        if (i16 == 16) {
            iHeight -= i12 / 2;
        } else if (i16 != 80) {
            iHeight -= i12;
        }
        rect2.set(iWidth, iHeight, i11 + iWidth, i12 + iHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f s(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f3533b) {
            if (view instanceof b) {
                c behavior = ((b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                c cVar = fVar.f3532a;
                if (cVar != behavior) {
                    if (cVar != null) {
                        cVar.f();
                    }
                    fVar.f3532a = behavior;
                    fVar.f3533b = true;
                    if (behavior != null) {
                        behavior.c(fVar);
                    }
                }
            } else {
                d dVar = null;
                for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                    dVar = (d) superclass.getAnnotation(d.class);
                    if (dVar != null) {
                        break;
                    }
                }
                if (dVar != null) {
                    try {
                        c cVarNewInstance = dVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        c cVar2 = fVar.f3532a;
                        if (cVar2 != cVarNewInstance) {
                            if (cVar2 != null) {
                                cVar2.f();
                            }
                            fVar.f3532a = cVarNewInstance;
                            fVar.f3533b = true;
                            if (cVarNewInstance != null) {
                                cVarNewInstance.c(fVar);
                            }
                        }
                    } catch (Exception e4) {
                        Log.e("CoordinatorLayout", "Default behavior class " + dVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e4);
                    }
                }
            }
            fVar.f3533b = true;
        }
        return fVar;
    }

    public final void C() {
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        if (!n.c.b(this)) {
            n.h.u(this, null);
            return;
        }
        if (this.f3528r == null) {
            this.f3528r = new a();
        }
        n.h.u(this, this.f3528r);
        setSystemUiVisibility(1280);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        c cVar = ((f) view.getLayoutParams()).f3532a;
        if (cVar != null) {
            cVar.getClass();
        }
        return super.drawChild(canvas, view, j10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f3526p;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | drawable.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    public final void f(f fVar, Rect rect, int i10, int i11) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i10) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i11) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(iMax, iMax2, i10 + iMax, i11 + iMax2);
    }

    public final void g(View view) {
        ArrayList<View> orDefault = this.f3513b.f4710b.getOrDefault(view, null);
        if (orDefault == null || orDefault.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < orDefault.size(); i10++) {
            View view2 = orDefault.get(i10);
            c cVar = ((f) view2.getLayoutParams()).f3532a;
            if (cVar != null) {
                cVar.d(this, view2, view);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        y();
        return Collections.unmodifiableList(this.f3512a);
    }

    public final x getLastWindowInsets() {
        return this.f3524n;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        n4.i iVar = this.f3529s;
        return iVar.f14730c | iVar.f14729b;
    }

    public Drawable getStatusBarBackground() {
        return this.f3526p;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final void h(View view, boolean z10, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z10) {
            p(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public final ArrayList i(View view) {
        t3.h<View, ArrayList<View>> hVar = this.f3513b.f4710b;
        int i10 = hVar.f16212c;
        ArrayList arrayList = null;
        for (int i11 = 0; i11 < i10; i11++) {
            ArrayList<View> arrayListL = hVar.l(i11);
            if (arrayListL != null && arrayListL.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(hVar.h(i11));
            }
        }
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        return arrayList2;
    }

    @Override // n4.g
    public final void j(int i10, View view) {
        n4.i iVar = this.f3529s;
        if (i10 == 1) {
            iVar.f14730c = 0;
        } else {
            iVar.f14729b = 0;
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.a(i10)) {
                c cVar = fVar.f3532a;
                if (cVar != null) {
                    cVar.q(this, childAt, view, i10);
                }
                if (i10 == 0) {
                    fVar.f3544n = false;
                } else if (i10 == 1) {
                    fVar.f3545o = false;
                }
                fVar.f3546p = false;
            }
        }
        this.f3521k = null;
    }

    @Override // n4.h
    public final void k(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        c cVar;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i14) && (cVar = fVar.f3532a) != null) {
                    int[] iArr2 = this.f3515e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.l(this, childAt, i11, i12, i13, iArr2);
                    iMax = i12 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i13 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z10) {
            u(1);
        }
    }

    @Override // n4.g
    public final void l(View view, int i10, int i11, int i12, int i13, int i14) {
        k(view, i10, i11, i12, i13, 0, this.f3516f);
    }

    @Override // n4.g
    public final boolean m(View view, View view2, int i10, int i11) {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c cVar = fVar.f3532a;
                if (cVar != null) {
                    boolean zP = cVar.p(this, childAt, view, view2, i10, i11);
                    z10 |= zP;
                    if (i11 == 0) {
                        fVar.f3544n = zP;
                    } else if (i11 == 1) {
                        fVar.f3545o = zP;
                    }
                } else if (i11 == 0) {
                    fVar.f3544n = false;
                } else if (i11 == 1) {
                    fVar.f3545o = false;
                }
            }
        }
        return z10;
    }

    @Override // n4.g
    public final void n(View view, View view2, int i10, int i11) {
        n4.i iVar = this.f3529s;
        if (i11 == 1) {
            iVar.f14730c = i10;
        } else {
            iVar.f14729b = i10;
        }
        this.f3521k = view2;
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            ((f) getChildAt(i12).getLayoutParams()).getClass();
        }
    }

    @Override // n4.g
    public final void o(View view, int i10, int i11, int[] iArr, int i12) {
        c cVar;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i12) && (cVar = fVar.f3532a) != null) {
                    int[] iArr2 = this.f3515e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.k(this, childAt, view, i10, i11, iArr2, i12);
                    int[] iArr3 = this.f3515e;
                    iMax = i10 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    iMax2 = i11 > 0 ? Math.max(iMax2, iArr3[1]) : Math.min(iMax2, iArr3[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z10) {
            u(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(false);
        if (this.f3523m) {
            if (this.f3522l == null) {
                this.f3522l = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f3522l);
        }
        if (this.f3524n == null) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            if (n.c.b(this)) {
                n.g.c(this);
            }
        }
        this.f3518h = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        if (this.f3523m && this.f3522l != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f3522l);
        }
        View view = this.f3521k;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f3518h = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f3525o || this.f3526p == null) {
            return;
        }
        x xVar = this.f3524n;
        int iD = xVar != null ? xVar.d() : 0;
        if (iD > 0) {
            this.f3526p.setBounds(0, 0, getWidth(), iD);
            this.f3526p.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z(true);
        }
        boolean zX = x(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            z(true);
        }
        return zX;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        c cVar;
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        int iD = n.d.d(this);
        ArrayList arrayList = this.f3512a;
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            View view = (View) arrayList.get(i14);
            if (view.getVisibility() != 8 && ((cVar = ((f) view.getLayoutParams()).f3532a) == null || !cVar.h(this, view, iD))) {
                v(iD, view);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0165  */
    /* JADX WARN: Code duplicated, block: B:78:0x016d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0194  */
    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        int i12;
        int i13;
        int iMax;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        c cVar;
        int i14;
        ArrayList arrayList;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z11;
        y();
        int childCount = getChildCount();
        int i22 = 0;
        while (true) {
            if (i22 >= childCount) {
                z10 = false;
                break;
            }
            View childAt = getChildAt(i22);
            t3.h<View, ArrayList<View>> hVar = this.f3513b.f4710b;
            int i23 = hVar.f16212c;
            int i24 = 0;
            while (true) {
                if (i24 < i23) {
                    ArrayList<View> arrayListL = hVar.l(i24);
                    if (arrayListL != null && arrayListL.contains(childAt)) {
                        z11 = true;
                        break;
                    }
                    i24++;
                } else {
                    z11 = false;
                    break;
                }
            }
            if (z11) {
                z10 = true;
                break;
            }
            i22++;
        }
        if (z10 != this.f3523m) {
            if (z10) {
                if (this.f3518h) {
                    if (this.f3522l == null) {
                        this.f3522l = new g();
                    }
                    getViewTreeObserver().addOnPreDrawListener(this.f3522l);
                }
                this.f3523m = true;
            } else {
                if (this.f3518h && this.f3522l != null) {
                    getViewTreeObserver().removeOnPreDrawListener(this.f3522l);
                }
                this.f3523m = false;
            }
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        int iD = n.d.d(this);
        boolean z12 = iD == 1;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        int i25 = paddingLeft + paddingRight;
        int i26 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z13 = this.f3524n != null && n.c.b(this);
        ArrayList arrayList2 = this.f3512a;
        int size3 = arrayList2.size();
        int i27 = suggestedMinimumWidth;
        int i28 = suggestedMinimumHeight;
        int iCombineMeasuredStates = 0;
        int i29 = 0;
        while (i29 < size3) {
            View view = (View) arrayList2.get(i29);
            int i30 = iCombineMeasuredStates;
            if (view.getVisibility() == 8) {
                i14 = size3;
                arrayList = arrayList2;
                i17 = paddingLeft;
                i20 = paddingRight;
                i15 = iD;
                iCombineMeasuredStates = i30;
                i19 = i29;
            } else {
                f fVar = (f) view.getLayoutParams();
                int i31 = fVar.f3535e;
                if (i31 < 0 || mode == 0) {
                    i12 = i29;
                    i13 = i28;
                } else {
                    int iR = r(i31);
                    i12 = i29;
                    int i32 = fVar.f3534c;
                    if (i32 == 0) {
                        i32 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i32, iD) & 7;
                    i13 = i28;
                    if ((absoluteGravity == 3 && !z12) || (absoluteGravity == 5 && z12)) {
                        iMax = Math.max(0, (size - paddingRight) - iR);
                    } else if ((absoluteGravity == 5 && !z12) || (absoluteGravity == 3 && z12)) {
                        iMax = Math.max(0, iR - paddingLeft);
                    }
                    if (z13 || n.c.b(view)) {
                        iMakeMeasureSpec = i10;
                        iMakeMeasureSpec2 = i11;
                    } else {
                        int iC = this.f3524n.c() + this.f3524n.b();
                        int iA = this.f3524n.a() + this.f3524n.d();
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iC, mode);
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iA, mode2);
                    }
                    cVar = fVar.f3532a;
                    if (cVar != null) {
                        i19 = i12;
                        i17 = paddingLeft;
                        i18 = i30;
                        int i33 = i13;
                        i20 = paddingRight;
                        i21 = i33;
                        i15 = iD;
                        i16 = i27;
                        i14 = size3;
                        arrayList = arrayList2;
                        if (!cVar.i(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2)) {
                        }
                        int iMax2 = Math.max(i16, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                        int iMax3 = Math.max(i21, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                        i27 = iMax2;
                        iCombineMeasuredStates = View.combineMeasuredStates(i18, view.getMeasuredState());
                        i28 = iMax3;
                    } else {
                        i14 = size3;
                        arrayList = arrayList2;
                        i15 = iD;
                        i16 = i27;
                        int i34 = i12;
                        i17 = paddingLeft;
                        i18 = i30;
                        i19 = i34;
                        int i35 = i13;
                        i20 = paddingRight;
                        i21 = i35;
                    }
                    measureChildWithMargins(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                    int iMax4 = Math.max(i16, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax5 = Math.max(i21, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    i27 = iMax4;
                    iCombineMeasuredStates = View.combineMeasuredStates(i18, view.getMeasuredState());
                    i28 = iMax5;
                }
                iMax = 0;
                if (z13) {
                    iMakeMeasureSpec = i10;
                    iMakeMeasureSpec2 = i11;
                } else {
                    iMakeMeasureSpec = i10;
                    iMakeMeasureSpec2 = i11;
                }
                cVar = fVar.f3532a;
                if (cVar != null) {
                    i19 = i12;
                    i17 = paddingLeft;
                    i18 = i30;
                    int i36 = i13;
                    i20 = paddingRight;
                    i21 = i36;
                    i15 = iD;
                    i16 = i27;
                    i14 = size3;
                    arrayList = arrayList2;
                    if (!cVar.i(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2)) {
                    }
                    int iMax6 = Math.max(i16, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax7 = Math.max(i21, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    i27 = iMax6;
                    iCombineMeasuredStates = View.combineMeasuredStates(i18, view.getMeasuredState());
                    i28 = iMax7;
                } else {
                    i14 = size3;
                    arrayList = arrayList2;
                    i15 = iD;
                    i16 = i27;
                    int i37 = i12;
                    i17 = paddingLeft;
                    i18 = i30;
                    i19 = i37;
                    int i38 = i13;
                    i20 = paddingRight;
                    i21 = i38;
                }
                measureChildWithMargins(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                int iMax8 = Math.max(i16, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                int iMax9 = Math.max(i21, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                i27 = iMax8;
                iCombineMeasuredStates = View.combineMeasuredStates(i18, view.getMeasuredState());
                i28 = iMax9;
            }
            i29 = i19 + 1;
            paddingLeft = i17;
            paddingRight = i20;
            iD = i15;
            size3 = i14;
            arrayList2 = arrayList;
        }
        int i39 = iCombineMeasuredStates;
        setMeasuredDimension(View.resolveSizeAndState(i27, i10, (-16777216) & i39), View.resolveSizeAndState(i28, i11, i39 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0)) {
                    c cVar = fVar.f3532a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        c cVar;
        int childCount = getChildCount();
        boolean zJ = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0) && (cVar = fVar.f3532a) != null) {
                    zJ |= cVar.j(view);
                }
            }
        }
        return zJ;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        o(view, i10, i11, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        l(view, i10, i11, i12, i13, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        n(view, view2, i10, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f15396a);
        SparseArray<Parcelable> sparseArray = hVar.f3549c;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            c cVar = s(childAt).f3532a;
            if (id2 != -1 && cVar != null && (parcelable2 = sparseArray.get(id2)) != null) {
                cVar.n(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableO;
        h hVar = new h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            c cVar = ((f) childAt.getLayoutParams()).f3532a;
            if (id2 != -1 && cVar != null && (parcelableO = cVar.o(childAt)) != null) {
                sparseArray.append(id2, parcelableO);
            }
        }
        hVar.f3549c = sparseArray;
        return hVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        return m(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        j(0, view);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029 A[PHI: r3
  0x0029: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:9:0x0020, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zX;
        boolean zR;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f3520j == null) {
            zX = x(motionEvent, 1);
            if (!zX) {
                zR = false;
            }
            motionEventObtain = null;
            if (this.f3520j == null) {
                zR |= super.onTouchEvent(motionEvent);
            } else if (zX) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                z(false);
            }
            return zR;
        }
        zX = false;
        c cVar = ((f) this.f3520j.getLayoutParams()).f3532a;
        if (cVar != null) {
            zR = cVar.r(this, this.f3520j, motionEvent);
        } else {
            zR = false;
        }
        motionEventObtain = null;
        if (this.f3520j == null) {
            zR |= super.onTouchEvent(motionEvent);
        } else if (zX) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked != 1) {
            z(false);
        } else {
            z(false);
        }
        return zR;
    }

    public final void p(View view, Rect rect) {
        ThreadLocal<Matrix> threadLocal = b4.b.f4712a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal<Matrix> threadLocal2 = b4.b.f4712a;
        Matrix matrix = threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        b4.b.a(this, view, matrix);
        ThreadLocal<RectF> threadLocal3 = b4.b.f4713b;
        RectF rectF = threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final int r(int i10) {
        StringBuilder sb2;
        int[] iArr = this.f3519i;
        if (iArr == null) {
            sb2 = new StringBuilder("No keylines defined for ");
            sb2.append(this);
            sb2.append(" - attempted index lookup ");
            sb2.append(i10);
        } else {
            if (i10 >= 0 && i10 < iArr.length) {
                return iArr[i10];
            }
            sb2 = new StringBuilder("Keyline index ");
            sb2.append(i10);
            sb2.append(" out of range for ");
            sb2.append(this);
        }
        Log.e("CoordinatorLayout", sb2.toString());
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        c cVar = ((f) view.getLayoutParams()).f3532a;
        if (cVar == null || !cVar.m(this, view, rect, z10)) {
            return super.requestChildRectangleOnScreen(view, rect, z10);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (!z10 || this.f3517g) {
            return;
        }
        z(false);
        this.f3517g = true;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z10) {
        super.setFitsSystemWindows(z10);
        C();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f3527q = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f3526p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f3526p = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f3526p.setState(getDrawableState());
                }
                Drawable drawable3 = this.f3526p;
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                h4.a.c(drawable3, n.d.d(this));
                this.f3526p.setVisible(getVisibility() == 0, false);
                this.f3526p.setCallback(this);
            }
            WeakHashMap<View, s> weakHashMap2 = n.f14736a;
            n.c.k(this);
        }
    }

    public void setStatusBarBackgroundColor(int i10) {
        setStatusBarBackground(new ColorDrawable(i10));
    }

    public void setStatusBarBackgroundResource(int i10) {
        Drawable drawableB;
        if (i10 != 0) {
            Context context = getContext();
            Object obj = androidx.core.content.a.f3557a;
            drawableB = androidx.core.content.a.c.b(context, i10);
        } else {
            drawableB = null;
        }
        setStatusBarBackground(drawableB);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f3526p;
        if (drawable == null || drawable.isVisible() == z10) {
            return;
        }
        this.f3526p.setVisible(z10, false);
    }

    public final boolean t(View view, int i10, int i11) {
        m4.f fVar = x;
        Rect rectE = e();
        p(view, rectE);
        try {
            return rectE.contains(i10, i11);
        } finally {
            rectE.setEmpty();
            fVar.a(rectE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00e7  */
    public final void u(int i10) {
        int i11;
        Rect rect;
        int i12;
        ArrayList arrayList;
        boolean zD;
        boolean z10;
        boolean z11;
        boolean z12;
        int width;
        int i13;
        int i14;
        int i15;
        int height;
        int i16;
        int i17;
        int i18;
        View view;
        m4.f fVar;
        c cVar;
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        int iD = n.d.d(this);
        ArrayList arrayList2 = this.f3512a;
        int size = arrayList2.size();
        Rect rectE = e();
        Rect rectE2 = e();
        Rect rectE3 = e();
        int i19 = i10;
        int i20 = 0;
        while (true) {
            m4.f fVar2 = x;
            if (i20 >= size) {
                Rect rect2 = rectE3;
                rectE.setEmpty();
                fVar2.a(rectE);
                rectE2.setEmpty();
                fVar2.a(rectE2);
                rect2.setEmpty();
                fVar2.a(rect2);
                return;
            }
            View view2 = (View) arrayList2.get(i20);
            f fVar3 = (f) view2.getLayoutParams();
            if (i19 == 0 && view2.getVisibility() == 8) {
                arrayList = arrayList2;
                i12 = size;
                rect = rectE3;
                i11 = i20;
            } else {
                int i21 = 0;
                while (i21 < i20) {
                    if (fVar3.f3542l == ((View) arrayList2.get(i21))) {
                        f fVar4 = (f) view2.getLayoutParams();
                        if (fVar4.f3541k != null) {
                            Rect rectE4 = e();
                            Rect rectE5 = e();
                            Rect rectE6 = e();
                            p(fVar4.f3541k, rectE4);
                            h(view2, false, rectE5);
                            int measuredWidth = view2.getMeasuredWidth();
                            int measuredHeight = view2.getMeasuredHeight();
                            view = view2;
                            fVar = fVar2;
                            q(iD, rectE4, rectE6, fVar4, measuredWidth, measuredHeight);
                            boolean z13 = (rectE6.left == rectE5.left && rectE6.top == rectE5.top) ? false : true;
                            f(
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00b0: INVOKE 
                                  (r25v0 'this' androidx.coordinatorlayout.widget.CoordinatorLayout A[IMMUTABLE_TYPE, THIS])
                                  (r16v0 androidx.coordinatorlayout.widget.CoordinatorLayout$f)
                                  (r9v15 'rectE6' android.graphics.Rect)
                                  (r5v27 'measuredWidth' int)
                                  (r10v13 'measuredHeight' int)
                                 VIRTUAL call: androidx.coordinatorlayout.widget.CoordinatorLayout.f(androidx.coordinatorlayout.widget.CoordinatorLayout$f, android.graphics.Rect, int, int):void A[MD:(androidx.coordinatorlayout.widget.CoordinatorLayout$f, android.graphics.Rect, int, int):void (m)] (LINE:177) in method: androidx.coordinatorlayout.widget.CoordinatorLayout.u(int):void, file: classes.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:175)
                                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                                	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r16v0 androidx.coordinatorlayout.widget.CoordinatorLayout$f
                                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                */
                            /*
                                Method dump skipped, instruction units count: 771
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.u(int):void");
                        }

                        public final void v(int i10, View view) {
                            f fVar = (f) view.getLayoutParams();
                            View view2 = fVar.f3541k;
                            int i11 = 0;
                            if (view2 == null && fVar.f3536f != -1) {
                                throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
                            }
                            m4.f fVar2 = x;
                            if (view2 != null) {
                                Rect rectE = e();
                                Rect rectE2 = e();
                                try {
                                    p(view2, rectE);
                                    f fVar3 = (f) view.getLayoutParams();
                                    int measuredWidth = view.getMeasuredWidth();
                                    int measuredHeight = view.getMeasuredHeight();
                                    q(i10, rectE, rectE2, fVar3, measuredWidth, measuredHeight);
                                    f(fVar3, rectE2, measuredWidth, measuredHeight);
                                    view.layout(rectE2.left, rectE2.top, rectE2.right, rectE2.bottom);
                                    return;
                                } finally {
                                    rectE.setEmpty();
                                    fVar2.a(rectE);
                                    rectE2.setEmpty();
                                    fVar2.a(rectE2);
                                }
                            }
                            int i12 = fVar.f3535e;
                            if (i12 < 0) {
                                f fVar4 = (f) view.getLayoutParams();
                                Rect rectE3 = e();
                                rectE3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar4).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar4).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar4).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar4).bottomMargin);
                                if (this.f3524n != null) {
                                    WeakHashMap<View, s> weakHashMap = n.f14736a;
                                    if (n.c.b(this) && !n.c.b(view)) {
                                        rectE3.left = this.f3524n.b() + rectE3.left;
                                        rectE3.top = this.f3524n.d() + rectE3.top;
                                        rectE3.right -= this.f3524n.c();
                                        rectE3.bottom -= this.f3524n.a();
                                    }
                                }
                                Rect rectE4 = e();
                                int i13 = fVar4.f3534c;
                                if ((i13 & 7) == 0) {
                                    i13 |= 8388611;
                                }
                                if ((i13 & ShapeTypes.BORDER_CALLOUT_2) == 0) {
                                    i13 |= 48;
                                }
                                Gravity.apply(i13, view.getMeasuredWidth(), view.getMeasuredHeight(), rectE3, rectE4, i10);
                                view.layout(rectE4.left, rectE4.top, rectE4.right, rectE4.bottom);
                                rectE3.setEmpty();
                                fVar2.a(rectE3);
                                rectE4.setEmpty();
                                fVar2.a(rectE4);
                                return;
                            }
                            f fVar5 = (f) view.getLayoutParams();
                            int i14 = fVar5.f3534c;
                            if (i14 == 0) {
                                i14 = 8388661;
                            }
                            int absoluteGravity = Gravity.getAbsoluteGravity(i14, i10);
                            int i15 = absoluteGravity & 7;
                            int i16 = absoluteGravity & ShapeTypes.BORDER_CALLOUT_2;
                            int width = getWidth();
                            int height = getHeight();
                            int measuredWidth2 = view.getMeasuredWidth();
                            int measuredHeight2 = view.getMeasuredHeight();
                            if (i10 == 1) {
                                i12 = width - i12;
                            }
                            int iR = r(i12) - measuredWidth2;
                            if (i15 == 1) {
                                iR += measuredWidth2 / 2;
                            } else if (i15 == 5) {
                                iR += measuredWidth2;
                            }
                            if (i16 == 16) {
                                i11 = 0 + (measuredHeight2 / 2);
                            } else if (i16 == 80) {
                                i11 = measuredHeight2 + 0;
                            }
                            int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar5).leftMargin, Math.min(iR, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) fVar5).rightMargin));
                            int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar5).topMargin, Math.min(i11, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) fVar5).bottomMargin));
                            view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
                        }

                        @Override // android.view.View
                        public final boolean verifyDrawable(Drawable drawable) {
                            return super.verifyDrawable(drawable) || drawable == this.f3526p;
                        }

                        public final void w(View view, int i10, int i11, int i12) {
                            measureChildWithMargins(view, i10, i11, i12, 0);
                        }

                        public final boolean x(MotionEvent motionEvent, int i10) {
                            boolean z10;
                            int actionMasked = motionEvent.getActionMasked();
                            ArrayList arrayList = this.f3514c;
                            arrayList.clear();
                            boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
                            int childCount = getChildCount();
                            for (int i11 = childCount - 1; i11 >= 0; i11--) {
                                arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i11) : i11));
                            }
                            i iVar = f3511w;
                            if (iVar != null) {
                                Collections.sort(arrayList, iVar);
                            }
                            int size = arrayList.size();
                            MotionEvent motionEventObtain = null;
                            boolean zG = false;
                            boolean z11 = false;
                            for (int i12 = 0; i12 < size; i12++) {
                                View view = (View) arrayList.get(i12);
                                f fVar = (f) view.getLayoutParams();
                                c cVar = fVar.f3532a;
                                if (!(zG || z11) || actionMasked == 0) {
                                    if (!zG && cVar != null) {
                                        if (i10 == 0) {
                                            zG = cVar.g(this, view, motionEvent);
                                        } else if (i10 == 1) {
                                            zG = cVar.r(this, view, motionEvent);
                                        }
                                        if (zG) {
                                            this.f3520j = view;
                                        }
                                    }
                                    if (fVar.f3532a == null) {
                                        fVar.f3543m = false;
                                    }
                                    boolean z12 = fVar.f3543m;
                                    if (z12) {
                                        z10 = true;
                                    } else {
                                        z10 = z12 | false;
                                        fVar.f3543m = z10;
                                    }
                                    z11 = z10 && !z12;
                                    if (z10 && !z11) {
                                        break;
                                    }
                                } else if (cVar != null) {
                                    if (motionEventObtain == null) {
                                        long jUptimeMillis = SystemClock.uptimeMillis();
                                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                                    }
                                    if (i10 == 0) {
                                        cVar.g(this, view, motionEventObtain);
                                    } else if (i10 == 1) {
                                        cVar.r(this, view, motionEventObtain);
                                    }
                                }
                            }
                            arrayList.clear();
                            return zG;
                        }

                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
                            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r8v4 android.view.View
                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                            	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                            	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
                            */
                        public final void y() {
                            /*
                                Method dump skipped, instruction units count: 403
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.y():void");
                        }

                        public final void z(boolean z10) {
                            int childCount = getChildCount();
                            for (int i10 = 0; i10 < childCount; i10++) {
                                View childAt = getChildAt(i10);
                                c cVar = ((f) childAt.getLayoutParams()).f3532a;
                                if (cVar != null) {
                                    long jUptimeMillis = SystemClock.uptimeMillis();
                                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                                    if (z10) {
                                        cVar.g(this, childAt, motionEventObtain);
                                    } else {
                                        cVar.r(this, childAt, motionEventObtain);
                                    }
                                    motionEventObtain.recycle();
                                }
                            }
                            for (int i11 = 0; i11 < childCount; i11++) {
                                ((f) getChildAt(i11).getLayoutParams()).f3543m = false;
                            }
                            this.f3520j = null;
                            this.f3517g = false;
                        }

                        @Override // android.view.ViewGroup
                        public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
                            if (layoutParams instanceof f) {
                                return new f((f) layoutParams);
                            }
                            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
                        }
                    }
