package androidx.viewpager2.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.u;
import java.util.WeakHashMap;
import n4.n;
import n4.s;

/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f4313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f4314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.viewpager2.widget.a f4315c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f4317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f4318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Parcelable f4320i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k f4321j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f4322k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.viewpager2.widget.c f4323l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.viewpager2.widget.a f4324m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public t2.c f4325n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.viewpager2.widget.b f4326o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public RecyclerView.l f4327p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4328q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4329r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4330s;
    public h t;

    public class a extends e {
        public a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e, androidx.recyclerview.widget.RecyclerView.i
        public final void a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f4316e = true;
            viewPager2.f4323l.f4358l = true;
        }
    }

    public class b extends g {
        public b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void a(int i10) {
            if (i10 == 0) {
                ViewPager2.this.e();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void c(int i10) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.d != i10) {
                viewPager2.d = i10;
                viewPager2.t.b();
            }
        }
    }

    public class c extends g {
        public c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void c(int i10) {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.clearFocus();
            if (viewPager2.hasFocus()) {
                viewPager2.f4321j.requestFocus(2);
            }
        }
    }

    public abstract class d {
    }

    public static abstract class e extends RecyclerView.i {
        @Override // androidx.recyclerview.widget.RecyclerView.i
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void b() {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void c(int i10, int i11, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void d(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void e(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void f(int i10, int i11) {
            a();
        }
    }

    public class f extends LinearLayoutManager {
        public f(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public final void calculateExtraLayoutSpace(RecyclerView.a0 a0Var, int[] iArr) {
            ViewPager2 viewPager2 = ViewPager2.this;
            int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.calculateExtraLayoutSpace(a0Var, iArr);
                return;
            }
            int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public final void onInitializeAccessibilityNodeInfo(RecyclerView.v vVar, RecyclerView.a0 a0Var, o4.b bVar) {
            super.onInitializeAccessibilityNodeInfo(vVar, a0Var, bVar);
            ViewPager2.this.t.getClass();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public final boolean performAccessibilityAction(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10, Bundle bundle) {
            ViewPager2.this.t.getClass();
            return super.performAccessibilityAction(vVar, a0Var, i10, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public final boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            return false;
        }
    }

    public static abstract class g {
        public void a(int i10) {
        }

        public void b(int i10, float f10, int i11) {
        }

        public void c(int i10) {
        }
    }

    public class h extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f4335a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f4336b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.viewpager2.widget.d f4337c;

        public class a implements o4.d {
            public a() {
            }

            @Override // o4.d
            public final boolean a(View view) {
                int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
                ViewPager2 viewPager2 = ViewPager2.this;
                if (viewPager2.f4329r) {
                    viewPager2.d(currentItem, true);
                }
                return true;
            }
        }

        public class b implements o4.d {
            public b() {
            }

            @Override // o4.d
            public final boolean a(View view) {
                int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
                ViewPager2 viewPager2 = ViewPager2.this;
                if (viewPager2.f4329r) {
                    viewPager2.d(currentItem, true);
                }
                return true;
            }
        }

        public h() {
        }

        public final void a(RecyclerView recyclerView) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            n.c.s(recyclerView, 2);
            this.f4337c = new androidx.viewpager2.widget.d(this);
            ViewPager2 viewPager2 = ViewPager2.this;
            if (n.c.c(viewPager2) == 0) {
                n.c.s(viewPager2, 1);
            }
        }

        public final void b() {
            int itemCount;
            int i10 = R.id.accessibilityActionPageLeft;
            ViewPager2 viewPager2 = ViewPager2.this;
            n.j(R.id.accessibilityActionPageLeft, viewPager2);
            n.g(0, viewPager2);
            n.j(R.id.accessibilityActionPageRight, viewPager2);
            n.g(0, viewPager2);
            n.j(R.id.accessibilityActionPageUp, viewPager2);
            n.g(0, viewPager2);
            n.j(R.id.accessibilityActionPageDown, viewPager2);
            n.g(0, viewPager2);
            if (viewPager2.getAdapter() == null || (itemCount = viewPager2.getAdapter().getItemCount()) == 0 || !viewPager2.f4329r) {
                return;
            }
            int orientation = viewPager2.getOrientation();
            b bVar = this.f4336b;
            a aVar = this.f4335a;
            if (orientation != 0) {
                if (viewPager2.d < itemCount - 1) {
                    n.k(viewPager2, new o4.b.a(null, R.id.accessibilityActionPageDown, null, null), aVar);
                }
                if (viewPager2.d > 0) {
                    n.k(viewPager2, new o4.b.a(null, R.id.accessibilityActionPageUp, null, null), bVar);
                    return;
                }
                return;
            }
            boolean z10 = viewPager2.f4318g.getLayoutDirection() == 1;
            int i11 = z10 ? R.id.accessibilityActionPageLeft : R.id.accessibilityActionPageRight;
            if (z10) {
                i10 = R.id.accessibilityActionPageRight;
            }
            if (viewPager2.d < itemCount - 1) {
                n.k(viewPager2, new o4.b.a(null, i11, null, null), aVar);
            }
            if (viewPager2.d > 0) {
                n.k(viewPager2, new o4.b.a(null, i10, null, null), bVar);
            }
        }
    }

    public interface i {
    }

    public class j extends u {
        public j() {
        }

        @Override // androidx.recyclerview.widget.u, androidx.recyclerview.widget.y
        public final View findSnapView(RecyclerView.o oVar) {
            if (((androidx.viewpager2.widget.c) ViewPager2.this.f4325n.f16160b).f4359m) {
                return null;
            }
            return super.findSnapView(oVar);
        }
    }

    public class k extends RecyclerView {
        public k(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public final CharSequence getAccessibilityClassName() {
            ViewPager2.this.t.getClass();
            return super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            ViewPager2 viewPager2 = ViewPager2.this;
            accessibilityEvent.setFromIndex(viewPager2.d);
            accessibilityEvent.setToIndex(viewPager2.d);
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.f4329r && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.f4329r && super.onTouchEvent(motionEvent);
        }
    }

    public static class l extends View.BaseSavedState {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Parcelable f4344c;

        public static class a implements Parcelable.ClassLoaderCreator<l> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return Build.VERSION.SDK_INT >= 24 ? new l(parcel, null) : new l(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new l[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final l createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new l(parcel, classLoader) : new l(parcel);
            }
        }

        public l(Parcel parcel) {
            super(parcel);
            this.f4342a = parcel.readInt();
            this.f4343b = parcel.readInt();
            this.f4344c = parcel.readParcelable(null);
        }

        public l(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f4342a);
            parcel.writeInt(this.f4343b);
            parcel.writeParcelable(this.f4344c, i10);
        }

        public l(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4342a = parcel.readInt();
            this.f4343b = parcel.readInt();
            this.f4344c = parcel.readParcelable(classLoader);
        }
    }

    public static class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final RecyclerView f4346b;

        public m(k kVar, int i10) {
            this.f4345a = i10;
            this.f4346b = kVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f4346b.smoothScrollToPosition(this.f4345a);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        this.f4313a = new Rect();
        this.f4314b = new Rect();
        this.f4315c = new androidx.viewpager2.widget.a();
        this.f4316e = false;
        this.f4317f = new a();
        this.f4319h = -1;
        this.f4327p = null;
        this.f4328q = false;
        this.f4329r = true;
        this.f4330s = -1;
        a(context, null);
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4313a = new Rect();
        this.f4314b = new Rect();
        this.f4315c = new androidx.viewpager2.widget.a();
        this.f4316e = false;
        this.f4317f = new a();
        this.f4319h = -1;
        this.f4327p = null;
        this.f4328q = false;
        this.f4329r = true;
        this.f4330s = -1;
        a(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f4313a = new Rect();
        this.f4314b = new Rect();
        this.f4315c = new androidx.viewpager2.widget.a();
        this.f4316e = false;
        this.f4317f = new a();
        this.f4319h = -1;
        this.f4327p = null;
        this.f4328q = false;
        this.f4329r = true;
        this.f4330s = -1;
        a(context, attributeSet);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        this.t = new h();
        k kVar = new k(context);
        this.f4321j = kVar;
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        kVar.setId(n.d.a());
        this.f4321j.setDescendantFocusability(131072);
        f fVar = new f(context);
        this.f4318g = fVar;
        this.f4321j.setLayoutManager(fVar);
        this.f4321j.setScrollingTouchSlop(1);
        int[] iArr = a0.a.f82x0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.f4321j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.f4321j.addOnChildAttachStateChangeListener(new o5.c());
            androidx.viewpager2.widget.c cVar = new androidx.viewpager2.widget.c(this);
            this.f4323l = cVar;
            this.f4325n = new t2.c(this, cVar, this.f4321j);
            j jVar = new j();
            this.f4322k = jVar;
            jVar.attachToRecyclerView(this.f4321j);
            this.f4321j.addOnScrollListener(this.f4323l);
            androidx.viewpager2.widget.a aVar = new androidx.viewpager2.widget.a();
            this.f4324m = aVar;
            this.f4323l.f4348a = aVar;
            b bVar = new b();
            c cVar2 = new c();
            this.f4324m.f4347a.add(bVar);
            this.f4324m.f4347a.add(cVar2);
            this.t.a(this.f4321j);
            this.f4324m.f4347a.add(this.f4315c);
            androidx.viewpager2.widget.b bVar2 = new androidx.viewpager2.widget.b(this.f4318g);
            this.f4326o = bVar2;
            this.f4324m.f4347a.add(bVar2);
            k kVar2 = this.f4321j;
            attachViewToParent(kVar2, 0, kVar2.getLayoutParams());
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        RecyclerView.g adapter;
        if (this.f4319h == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        if (this.f4320i != null) {
            if (adapter instanceof androidx.viewpager2.adapter.a) {
                ((androidx.viewpager2.adapter.a) adapter).b();
            }
            this.f4320i = null;
        }
        int iMax = Math.max(0, Math.min(this.f4319h, adapter.getItemCount() - 1));
        this.d = iMax;
        this.f4319h = -1;
        this.f4321j.scrollToPosition(iMax);
        this.t.b();
    }

    public final void c(int i10, boolean z10) {
        if (((androidx.viewpager2.widget.c) this.f4325n.f16160b).f4359m) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        d(i10, z10);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i10) {
        return this.f4321j.canScrollHorizontally(i10);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i10) {
        return this.f4321j.canScrollVertically(i10);
    }

    public final void d(int i10, boolean z10) {
        RecyclerView.g adapter = getAdapter();
        if (adapter == null) {
            if (this.f4319h != -1) {
                this.f4319h = Math.max(i10, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i10, 0), adapter.getItemCount() - 1);
        int i11 = this.d;
        if (iMin == i11) {
            if (this.f4323l.f4352f == 0) {
                return;
            }
        }
        if (iMin == i11 && z10) {
            return;
        }
        double d10 = i11;
        this.d = iMin;
        this.t.b();
        androidx.viewpager2.widget.c cVar = this.f4323l;
        if (!(cVar.f4352f == 0)) {
            cVar.d();
            androidx.viewpager2.widget.c.a aVar = cVar.f4353g;
            d10 = ((double) aVar.f4360a) + ((double) aVar.f4361b);
        }
        androidx.viewpager2.widget.c cVar2 = this.f4323l;
        cVar2.getClass();
        cVar2.f4351e = z10 ? 2 : 3;
        cVar2.f4359m = false;
        boolean z11 = cVar2.f4355i != iMin;
        cVar2.f4355i = iMin;
        cVar2.b(2);
        if (z11) {
            cVar2.a(iMin);
        }
        if (!z10) {
            this.f4321j.scrollToPosition(iMin);
            return;
        }
        double d11 = iMin;
        if (Math.abs(d11 - d10) <= 3.0d) {
            this.f4321j.smoothScrollToPosition(iMin);
            return;
        }
        this.f4321j.scrollToPosition(d11 > d10 ? iMin - 3 : iMin + 3);
        k kVar = this.f4321j;
        kVar.post(new m(kVar, iMin));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof l) {
            int i10 = ((l) parcelable).f4342a;
            sparseArray.put(this.f4321j.getId(), sparseArray.get(i10));
            sparseArray.remove(i10);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        b();
    }

    public final void e() {
        j jVar = this.f4322k;
        if (jVar == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewFindSnapView = jVar.findSnapView(this.f4318g);
        if (viewFindSnapView == null) {
            return;
        }
        int position = this.f4318g.getPosition(viewFindSnapView);
        if (position != this.d && getScrollState() == 0) {
            this.f4324m.c(position);
        }
        this.f4316e = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.t.getClass();
        this.t.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public RecyclerView.g getAdapter() {
        return this.f4321j.getAdapter();
    }

    public int getCurrentItem() {
        return this.d;
    }

    public int getItemDecorationCount() {
        return this.f4321j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f4330s;
    }

    public int getOrientation() {
        return this.f4318g.getOrientation();
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        k kVar = this.f4321j;
        if (getOrientation() == 0) {
            height = kVar.getWidth() - kVar.getPaddingLeft();
            paddingBottom = kVar.getPaddingRight();
        } else {
            height = kVar.getHeight() - kVar.getPaddingTop();
            paddingBottom = kVar.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f4323l.f4352f;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int itemCount;
        int i10;
        RecyclerView.g adapter;
        int itemCount2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = ViewPager2.this;
        if (viewPager2.getAdapter() != null) {
            int orientation = viewPager2.getOrientation();
            itemCount = viewPager2.getAdapter().getItemCount();
            if (orientation != 1) {
                i10 = itemCount;
                itemCount = 0;
            }
            accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) o4.b.C0173b.a(itemCount, i10, 0, false).f14985a);
            adapter = viewPager2.getAdapter();
            if (adapter == null && (itemCount2 = adapter.getItemCount()) != 0 && viewPager2.f4329r) {
                if (viewPager2.d > 0) {
                    accessibilityNodeInfo.addAction(8192);
                }
                if (viewPager2.d < itemCount2 - 1) {
                    accessibilityNodeInfo.addAction(4096);
                }
                accessibilityNodeInfo.setScrollable(true);
            }
            return;
        }
        itemCount = 0;
        i10 = 0;
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) o4.b.C0173b.a(itemCount, i10, 0, false).f14985a);
        adapter = viewPager2.getAdapter();
        if (adapter == null) {
            return;
        }
        if (viewPager2.d > 0) {
            accessibilityNodeInfo.addAction(8192);
        }
        if (viewPager2.d < itemCount2 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = this.f4321j.getMeasuredWidth();
        int measuredHeight = this.f4321j.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f4313a;
        rect.left = paddingLeft;
        rect.right = (i12 - i10) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i13 - i11) - getPaddingBottom();
        Rect rect2 = this.f4314b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.f4321j.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.f4316e) {
            e();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        measureChild(this.f4321j, i10, i11);
        int measuredWidth = this.f4321j.getMeasuredWidth();
        int measuredHeight = this.f4321j.getMeasuredHeight();
        int measuredState = this.f4321j.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i10, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i11, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof l)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        l lVar = (l) parcelable;
        super.onRestoreInstanceState(lVar.getSuperState());
        this.f4319h = lVar.f4343b;
        this.f4320i = lVar.f4344c;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        l lVar = new l(super.onSaveInstanceState());
        lVar.f4342a = this.f4321j.getId();
        int i10 = this.f4319h;
        if (i10 == -1) {
            i10 = this.d;
        }
        lVar.f4343b = i10;
        Parcelable parcelableA = this.f4320i;
        if (parcelableA != null) {
            lVar.f4344c = parcelableA;
        } else {
            Object adapter = this.f4321j.getAdapter();
            if (adapter instanceof androidx.viewpager2.adapter.a) {
                parcelableA = ((androidx.viewpager2.adapter.a) adapter).a();
                lVar.f4344c = parcelableA;
            }
        }
        return lVar;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i10, Bundle bundle) {
        this.t.getClass();
        if (!(i10 == 8192 || i10 == 4096)) {
            return super.performAccessibilityAction(i10, bundle);
        }
        h hVar = this.t;
        hVar.getClass();
        if (!(i10 == 8192 || i10 == 4096)) {
            throw new IllegalStateException();
        }
        ViewPager2 viewPager2 = ViewPager2.this;
        int currentItem = i10 == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        if (viewPager2.f4329r) {
            viewPager2.d(currentItem, true);
        }
        return true;
    }

    public void setAdapter(RecyclerView.g gVar) {
        RecyclerView.g adapter = this.f4321j.getAdapter();
        h hVar = this.t;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(hVar.f4337c);
        } else {
            hVar.getClass();
        }
        a aVar = this.f4317f;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(aVar);
        }
        this.f4321j.setAdapter(gVar);
        this.d = 0;
        b();
        h hVar2 = this.t;
        hVar2.b();
        if (gVar != null) {
            gVar.registerAdapterDataObserver(hVar2.f4337c);
        }
        if (gVar != null) {
            gVar.registerAdapterDataObserver(aVar);
        }
    }

    public void setCurrentItem(int i10) {
        c(i10, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        super.setLayoutDirection(i10);
        this.t.b();
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1 && i10 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f4330s = i10;
        this.f4321j.requestLayout();
    }

    public void setOrientation(int i10) {
        this.f4318g.setOrientation(i10);
        this.t.b();
    }

    public void setPageTransformer(i iVar) {
        boolean z10 = this.f4328q;
        if (iVar != null) {
            if (!z10) {
                this.f4327p = this.f4321j.getItemAnimator();
                this.f4328q = true;
            }
            this.f4321j.setItemAnimator(null);
        } else if (z10) {
            this.f4321j.setItemAnimator(this.f4327p);
            this.f4327p = null;
            this.f4328q = false;
        }
        this.f4326o.getClass();
        if (iVar == null) {
            return;
        }
        this.f4326o.getClass();
        this.f4326o.getClass();
    }

    public void setUserInputEnabled(boolean z10) {
        this.f4329r = z10;
        this.t.b();
    }
}
