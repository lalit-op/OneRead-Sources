package androidx.appcompat.widget.wps.system.beans.pagelist;

import a.i;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.util.Size;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.Scroller;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import androidx.appcompat.widget.wps.java.awt.Dimension;
import androidx.appcompat.widget.wps.system.beans.CalloutView.CalloutView;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class APageListView extends AdapterView<Adapter> implements a1.a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f2790w = x1.a.f18668c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CalloutView f2791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2793c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public z2.c f2799j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Adapter f2800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public z2.a f2801l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public SparseArray<APageListItem> f2802m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinkedList<APageListItem> f2803n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f2804o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a3.a f2805p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2806q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f2807r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2808s;
    public final float t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2809u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2810v;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            APageListView aPageListView = APageListView.this;
            z2.c cVar = aPageListView.f2799j;
            if (cVar == null || !cVar.e()) {
                return;
            }
            aPageListView.f2794e = true;
            aPageListView.requestLayout();
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2812a;

        public b(int i10) {
            this.f2812a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            APageListView aPageListView = APageListView.this;
            if (this.f2812a == aPageListView.f2798i) {
                aPageListView.f2796g = true;
                aPageListView.requestLayout();
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            APageListView aPageListView = APageListView.this;
            aPageListView.f2796g = true;
            aPageListView.requestLayout();
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f2815a;

        public d(boolean z10) {
            this.f2815a = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            APageListView aPageListView;
            APageListItem currentPageView;
            if (!this.f2815a || (currentPageView = (aPageListView = APageListView.this).getCurrentPageView()) == null) {
                return;
            }
            aPageListView.o(currentPageView);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            APageListView aPageListView = APageListView.this;
            APageListItem aPageListItem = aPageListView.f2802m.get(aPageListView.f2798i);
            if (aPageListItem != null) {
                aPageListView.f2801l.c(aPageListItem);
            }
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ APageListItem f2818a;

        public f(APageListItem aPageListItem) {
            this.f2818a = aPageListItem;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f2818a.a();
        }
    }

    public APageListView(Context context) {
        super(context);
        this.f2792b = true;
        this.d = true;
        this.f2797h = 1.0f;
        this.f2802m = new SparseArray<>(6);
        this.f2803n = new LinkedList<>();
        this.f2804o = 0L;
        this.f2806q = 0;
        this.f2807r = -1.0f;
        this.f2810v = true;
    }

    public APageListView(Context context, z2.c cVar) {
        super(context);
        this.f2792b = true;
        this.d = true;
        this.f2797h = 1.0f;
        this.f2802m = new SparseArray<>(6);
        this.f2803n = new LinkedList<>();
        this.f2804o = 0L;
        this.f2806q = 0;
        this.f2807r = -1.0f;
        this.f2810v = true;
        this.f2799j = cVar;
        this.f2801l = new z2.a(this);
        this.f2800k = new APageListAdapter(this);
        setLongClickable(true);
        postDelayed(new a(), 100L);
        Rect rectK = this.f2799j.k(0);
        int iWidth = rectK.width();
        double dHeight = ((double) rectK.height()) * 0.1d;
        float f10 = ((float) (((x1.a.f18669e * 0.1d) - dHeight) / dHeight)) + 1.0f;
        double d10 = ((double) iWidth) * 0.1d;
        float fMin = Math.min(f10, ((float) (((x1.a.d * 0.1d) - d10) / d10)) + 1.0f);
        this.f2797h = fMin;
        this.t = fMin;
        int i10 = getResources().getConfiguration().orientation;
        if (i10 == 2) {
            this.d = false;
        } else if (i10 == 1) {
            this.d = true;
        }
    }

    public static Point e(Rect rect) {
        return new Point(Math.min(Math.max(0, rect.left), rect.right), Math.min(Math.max(0, rect.top), rect.bottom));
    }

    public final APageListItem a(int i10) {
        APageListItem aPageListItem = this.f2802m.get(i10);
        if (aPageListItem == null) {
            aPageListItem = (APageListItem) this.f2800k.getView(i10, this.f2803n.size() == 0 ? null : this.f2803n.removeFirst(), this);
            ViewGroup.LayoutParams layoutParams = aPageListItem.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-2, -2);
            }
            addViewInLayout(aPageListItem, 0, layoutParams, true);
            this.f2802m.append(i10, aPageListItem);
            aPageListItem.measure(((int) (aPageListItem.getPageWidth() * this.f2797h)) | 1073741824, 1073741824 | ((int) (aPageListItem.getPageHeight() * this.f2797h)));
        }
        return aPageListItem;
    }

    public final void b() {
        this.f2799j = null;
        z2.a aVar = this.f2801l;
        if (aVar != null) {
            aVar.getClass();
            this.f2801l = null;
        }
        Adapter adapter = this.f2800k;
        if (adapter instanceof APageListAdapter) {
            ((APageListAdapter) adapter).dispose();
            this.f2800k = null;
        }
        SparseArray<APageListItem> sparseArray = this.f2802m;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f2802m.valueAt(i10).b();
            }
            this.f2802m.clear();
            this.f2802m = null;
        }
        LinkedList<APageListItem> linkedList = this.f2803n;
        if (linkedList != null) {
            Iterator<APageListItem> it = linkedList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f2803n.clear();
            this.f2803n = null;
        }
    }

    public final void c(APageListItem aPageListItem, Bitmap bitmap) {
        if (aPageListItem.getPageIndex() == this.f2798i) {
            z2.a aVar = this.f2801l;
            if (aVar.f19657f || !aVar.f19667p.isFinished()) {
                return;
            }
            this.f2799j.g(aPageListItem, bitmap);
        }
    }

    public final int d(int i10) {
        if (i10 <= 0) {
            return 0;
        }
        APageListItem currentPageView = getCurrentPageView();
        int i11 = f2790w;
        return currentPageView != null ? (currentPageView.getMeasuredHeight() + i11) * i10 : (i11 + ((int) x1.a.f18669e)) * i10;
    }

    public final float f(int i10) {
        float fMin;
        float f10;
        int iHeight;
        int i11 = this.f2798i;
        if (i11 >= 0 && i11 < this.f2799j.getPageCount()) {
            Rect rectK = this.f2799j.k(this.f2798i);
            int width = getWidth();
            int height = getHeight();
            ViewParent parent = getParent();
            while (width == 0 && parent != null && (parent instanceof View)) {
                View view = (View) parent;
                int width2 = view.getWidth();
                int height2 = view.getHeight();
                parent = parent.getParent();
                height = height2;
                width = width2;
            }
            if (width != 0 && height != 0) {
                float f11 = x1.a.f18675k / Constants.CP_MAC_ROMAN;
                if (i10 == 0) {
                    fMin = Math.min(width / rectK.width(), height / rectK.height());
                } else {
                    if (i10 == 1) {
                        f10 = width;
                        iHeight = rectK.width();
                    } else if (i10 == 2) {
                        f10 = height;
                        iHeight = rectK.height();
                    } else {
                        fMin = 1.0f;
                    }
                    fMin = f10 / iHeight;
                }
                return (fMin >= 1.0f && fMin > f11) ? f11 : fMin;
            }
        }
        return 1.0f;
    }

    public final Point g(View view) {
        int iMax = Math.max((getWidth() - view.getMeasuredWidth()) / 2, 0);
        int iD = d(getPageCount());
        return new Point(iMax, iD < getHeight() ? (getHeight() - iD) / 2 : f2790w);
    }

    @Override // android.widget.AdapterView
    public Adapter getAdapter() {
        return this.f2800k;
    }

    public Size getCacheItemSize() {
        Size itemPageSize = getItemPageSize();
        return new Size(getWidth(), (int) (getWidth() / ((itemPageSize.getWidth() * 1.0f) / itemPageSize.getHeight())));
    }

    public int getCachePageCount() {
        return ((double) ((((float) getHeight()) * 1.0f) / ((float) getCacheItemSize().getHeight()))) > 2.3d ? 5 : 3;
    }

    public int getCurrentIndex() {
        return this.f2798i;
    }

    public Point getCurrentOffset() {
        APageListItem currentPageView = getCurrentPageView();
        return currentPageView != null ? e(i(currentPageView)) : new Point();
    }

    public int getCurrentPageNumber() {
        return this.f2798i + 1;
    }

    public APageListItem getCurrentPageView() {
        SparseArray<APageListItem> sparseArray = this.f2802m;
        if (sparseArray != null) {
            return sparseArray.get(this.f2798i);
        }
        return null;
    }

    public int getDisplayedPageIndex() {
        return this.f2798i;
    }

    public int getFitSizeState() {
        APageListItem currentPageView = getCurrentPageView();
        if (currentPageView != null) {
            int iAbs = Math.abs(currentPageView.getWidth() - getWidth());
            int iAbs2 = Math.abs(currentPageView.getHeight() - getHeight());
            if (iAbs < 2 && iAbs2 < 2) {
                return 3;
            }
            if (iAbs < 2 && iAbs2 >= 2) {
                return 2;
            }
            if (iAbs >= 2 && iAbs2 < 2) {
                return 1;
            }
        }
        return 0;
    }

    public float getFitZoom() {
        return f(0);
    }

    public int getGap() {
        return f2790w;
    }

    public int getItemHeight() {
        APageListItem currentPageView = getCurrentPageView();
        return currentPageView != null ? currentPageView.getHeight() : (int) x1.a.f18669e;
    }

    public Size getItemPageSize() {
        Object model = getModel();
        if (!(model instanceof c2.d)) {
            return new Size(getWidth(), getHeight());
        }
        Dimension dimension = ((c2.d) model).f4841c;
        return new Size(dimension.width, dimension.height);
    }

    public long getLastZoomTimestamp() {
        return this.f2804o;
    }

    public Object getModel() {
        return this.f2799j.getModel();
    }

    public int getPageCount() {
        z2.c cVar = this.f2799j;
        if (cVar == null) {
            return 1;
        }
        return cVar.getPageCount();
    }

    public z2.c getPageListViewListener() {
        return this.f2799j;
    }

    @Override // android.widget.AdapterView
    public View getSelectedView() {
        return null;
    }

    public a1.a getView() {
        return this;
    }

    public float getZoom() {
        return this.f2797h;
    }

    public final Rect h(int i10, int i11, int i12, int i13) {
        int width = getWidth() - i12;
        int i14 = -i10;
        int height = getHeight() - i13;
        int i15 = -i11;
        if (width > i14) {
            width = (width + i14) / 2;
            i14 = width;
        }
        if (height > i15) {
            height = (height + i15) / 2;
            i15 = height;
        }
        return new Rect(width, height, i14, i15);
    }

    public final Rect i(View view) {
        return h(view.getLeft() + this.f2801l.f19661j, view.getTop() + this.f2801l.f19662k, view.getMeasuredWidth() + view.getLeft() + this.f2801l.f19661j, view.getMeasuredHeight() + view.getTop() + this.f2801l.f19662k);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final boolean j() {
        z2.c cVar = this.f2799j;
        boolean z10 = false;
        if (cVar == null || cVar.getPageListViewMovingPosition() != 0) {
            APageListItem currentPageView = getCurrentPageView();
            if (currentPageView == null) {
                return this.f2810v;
            }
            int count = this.f2800k.getCount();
            int measuredHeight = currentPageView.getMeasuredHeight();
            int i10 = f2790w;
            float f10 = ((measuredHeight + i10) * count) + i10;
            if (f10 < getHeight() || (this.f2800k.getCount() == 1 && f10 > getHeight())) {
                z10 = true;
            }
        } else if (this.f2800k.getCount() <= 1) {
            z10 = true;
        }
        this.f2810v = z10;
        return z10;
    }

    public final boolean k(int i10, int i11) {
        float f10 = this.f2797h;
        int i12 = (int) (i10 * f10);
        int i13 = (int) (i11 * f10);
        APageListItem currentPageView = getCurrentPageView();
        if (currentPageView == null) {
            return false;
        }
        int iMax = Math.max(currentPageView.getLeft(), 0) - currentPageView.getLeft();
        int iMax2 = Math.max(currentPageView.getTop(), 0) - currentPageView.getTop();
        return iMax < getWidth() + iMax && iMax2 < getHeight() + iMax2 && i12 >= iMax && i12 < getWidth() + iMax && i13 >= iMax2 && i13 < getHeight() + iMax2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0228  */
    /* JADX WARN: Code duplicated, block: B:86:0x025f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0291  */
    /* JADX WARN: Code duplicated, block: B:91:0x0295  */
    /* JADX WARN: Code duplicated, block: B:92:0x029b  */
    /* JADX WARN: Code duplicated, block: B:95:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:96:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:98:0x02a8  */
    public final void l() {
        float measuredWidth;
        float count;
        int left;
        int top;
        Point pointE;
        int i10;
        int i11;
        int i12;
        int i13;
        float f10;
        float f11;
        a3.a aVar;
        int i14;
        APageListItem aPageListItem = this.f2802m.get(this.f2798i);
        int i15 = f2790w;
        if (aPageListItem != null) {
            measuredWidth = ((this.f2798i * 1.0f) * (aPageListItem.getMeasuredWidth() + i15)) - aPageListItem.getLeft();
            count = ((this.f2800k.getCount() * (aPageListItem.getMeasuredWidth() + i15)) + i15) - getWidth();
        } else {
            measuredWidth = 0.0f;
            count = 0.0f;
        }
        if (aPageListItem == null || this.f2796g) {
            this.f2796g = false;
            z2.a aVar2 = this.f2801l;
            aVar2.f19661j = 0;
            aVar2.f19662k = 0;
            int size = this.f2802m.size();
            int[] iArr = new int[size];
            for (int i16 = 0; i16 < size; i16++) {
                iArr[i16] = this.f2802m.keyAt(i16);
            }
            boolean z10 = false;
            for (int i17 = 0; i17 < size; i17++) {
                int i18 = iArr[i17];
                int i19 = this.f2798i;
                if (i18 < i19 - 1 || i18 > i19 + 1) {
                    APageListItem aPageListItem2 = this.f2802m.get(i18);
                    aPageListItem2.d();
                    this.f2803n.add(aPageListItem2);
                    removeViewInLayout(aPageListItem2);
                    this.f2802m.remove(iArr[i17]);
                    z10 = iArr[i17] == this.f2798i;
                }
            }
            if (((int) (this.f2797h * 100.0f)) != 100 || !z10) {
                post(this.f2801l);
            }
        } else {
            measuredWidth = ((this.f2798i * 1.0f) * (aPageListItem.getMeasuredWidth() + i15)) - aPageListItem.getLeft();
            count = ((this.f2800k.getCount() * (aPageListItem.getMeasuredWidth() + i15)) + i15) - getWidth();
            if (Math.abs(aPageListItem.getLeft()) < aPageListItem.getWidth()) {
                Point pointG = g(aPageListItem);
                int i20 = i15 / 2;
                if (aPageListItem.getMeasuredWidth() + aPageListItem.getLeft() + pointG.x + i20 + this.f2801l.f19661j < getWidth() / 2 && this.f2798i + 1 < this.f2800k.getCount() && !this.f2801l.f19654b) {
                    post(new z2.b(aPageListItem));
                    post(this.f2801l);
                    i14 = this.f2798i + 1;
                } else if (((aPageListItem.getLeft() - pointG.x) - i20) + this.f2801l.f19661j >= getWidth() / 2 && this.f2798i > 0 && !this.f2801l.f19654b) {
                    post(new z2.b(aPageListItem));
                    post(this.f2801l);
                    i14 = this.f2798i - 1;
                }
                this.f2798i = i14;
            }
            int size2 = this.f2802m.size();
            int[] iArr2 = new int[size2];
            for (int i21 = 0; i21 < size2; i21++) {
                iArr2[i21] = this.f2802m.keyAt(i21);
            }
            for (int i22 = 0; i22 < size2; i22++) {
                int i23 = iArr2[i22];
                int i24 = this.f2798i;
                if (i23 < i24 - 1 || i23 > i24 + 1) {
                    APageListItem aPageListItem3 = this.f2802m.get(i23);
                    aPageListItem3.d();
                    this.f2803n.add(aPageListItem3);
                    removeViewInLayout(aPageListItem3);
                    this.f2802m.remove(iArr2[i22]);
                }
            }
        }
        boolean z11 = aPageListItem == null;
        APageListItem aPageListItemA = a(this.f2798i);
        Point pointG2 = g(aPageListItemA);
        if (z11) {
            left = pointG2.x;
            top = pointG2.y;
        } else {
            left = aPageListItemA.getLeft() + this.f2801l.f19661j;
            top = aPageListItemA.getTop() + this.f2801l.f19662k;
        }
        z2.a aVar3 = this.f2801l;
        aVar3.f19661j = 0;
        aVar3.f19662k = 0;
        int measuredWidth2 = aPageListItemA.getMeasuredWidth() + left;
        int measuredHeight = aPageListItemA.getMeasuredHeight() + top;
        z2.a aVar4 = this.f2801l;
        if (aVar4.f19657f || !aVar4.f19667p.isFinished()) {
            if (aPageListItemA.getMeasuredHeight() <= getHeight()) {
                Point pointE2 = e(h(left, top, measuredWidth2, measuredHeight));
                if (this.f2793c) {
                    this.f2801l.f19654b = false;
                }
                if (!this.f2801l.f19654b) {
                    int i25 = pointE2.x;
                    measuredWidth2 += i25;
                    left += i25;
                }
                i10 = pointE2.y;
            } else {
                pointE = e(h(left, top, measuredWidth2, measuredHeight));
                if (!this.f2801l.f19654b) {
                }
                i10 = pointE.y;
            }
            i11 = top + i10;
            i12 = measuredHeight + i10;
            aPageListItemA.layout(left, i11, measuredWidth2, i12);
            i13 = this.f2798i;
            if (i13 > 0) {
                APageListItem aPageListItemA2 = a(i13 - 1);
                int i26 = g(aPageListItemA2).x + i15 + pointG2.x;
                int i27 = i12 + i11;
                aPageListItemA2.layout((left - aPageListItemA2.getMeasuredWidth()) - i26, (i27 - aPageListItemA2.getMeasuredHeight()) / 2, left - i26, (aPageListItemA2.getMeasuredHeight() + i27) / 2);
            }
            if (this.f2798i + 1 < this.f2800k.getCount()) {
                APageListItem aPageListItemA3 = a(this.f2798i + 1);
                int i28 = pointG2.x + i15 + g(aPageListItemA3).x;
                int i29 = i12 + i11;
                aPageListItemA3.layout(measuredWidth2 + i28, (i29 - aPageListItemA3.getMeasuredHeight()) / 2, aPageListItemA3.getMeasuredWidth() + measuredWidth2 + i28, (aPageListItemA3.getMeasuredHeight() + i29) / 2);
            }
            if (aPageListItemA.getMeasuredWidth() > 0) {
                if (count > 0.0f) {
                    f10 = 1.0f;
                    f11 = (measuredWidth * 1.0f) / count;
                } else {
                    f10 = 1.0f;
                    f11 = 0.0f;
                }
                if (f11 < 0.0f) {
                    f11 = 0.0f;
                } else if (f11 > f10) {
                    f11 = 1.0f;
                }
                aVar = this.f2805p;
                if (aVar != null) {
                    aVar.b(this.f2798i + 1, f11, measuredWidth);
                }
            }
        }
        pointE = e(h(left, top, measuredWidth2, measuredHeight));
        int i30 = pointE.x;
        measuredWidth2 += i30;
        left += i30;
        i10 = pointE.y;
        i11 = top + i10;
        i12 = measuredHeight + i10;
        aPageListItemA.layout(left, i11, measuredWidth2, i12);
        i13 = this.f2798i;
        if (i13 > 0) {
            APageListItem aPageListItemA4 = a(i13 - 1);
            int i210 = g(aPageListItemA4).x + i15 + pointG2.x;
            int i211 = i12 + i11;
            aPageListItemA4.layout((left - aPageListItemA4.getMeasuredWidth()) - i210, (i211 - aPageListItemA4.getMeasuredHeight()) / 2, left - i210, (aPageListItemA4.getMeasuredHeight() + i211) / 2);
        }
        if (this.f2798i + 1 < this.f2800k.getCount()) {
            APageListItem aPageListItemA5 = a(this.f2798i + 1);
            int i212 = pointG2.x + i15 + g(aPageListItemA5).x;
            int i213 = i12 + i11;
            aPageListItemA5.layout(measuredWidth2 + i212, (i213 - aPageListItemA5.getMeasuredHeight()) / 2, aPageListItemA5.getMeasuredWidth() + measuredWidth2 + i212, (aPageListItemA5.getMeasuredHeight() + i213) / 2);
        }
        if (aPageListItemA.getMeasuredWidth() > 0) {
            if (count > 0.0f) {
                f10 = 1.0f;
                f11 = (measuredWidth * 1.0f) / count;
            } else {
                f10 = 1.0f;
                f11 = 0.0f;
            }
            if (f11 < 0.0f) {
                f11 = 0.0f;
            } else if (f11 > f10) {
                f11 = 1.0f;
            }
            aVar = this.f2805p;
            if (aVar != null) {
                aVar.b(this.f2798i + 1, f11, measuredWidth);
            }
        }
    }

    public final void m(boolean z10) {
        int left;
        int top;
        Point pointE;
        int i10;
        float f10 = this.f2807r;
        boolean z11 = f10 > 0.0f && ((double) Math.abs(f10 - this.f2797h)) > 0.01d;
        this.f2807r = this.f2797h;
        APageListItem aPageListItem = this.f2802m.get(this.f2798i);
        int i11 = f2790w;
        if (aPageListItem == null || this.f2796g) {
            int size = this.f2802m.size();
            int cachePageCount = getCachePageCount();
            int[] iArr = new int[size];
            for (int i12 = 0; i12 < size; i12++) {
                iArr[i12] = this.f2802m.keyAt(i12);
            }
            for (int i13 = 0; i13 < size; i13++) {
                int i14 = iArr[i13];
                int i15 = this.f2798i;
                int i16 = cachePageCount / 2;
                if (i14 < i15 - i16 || i14 > i15 + i16) {
                    APageListItem aPageListItem2 = this.f2802m.get(i14);
                    aPageListItem2.d();
                    this.f2803n.add(aPageListItem2);
                    removeViewInLayout(aPageListItem2);
                    this.f2802m.remove(iArr[i13]);
                }
            }
        } else {
            float count = (this.f2798i * 1.0f) / this.f2800k.getCount();
            float count2 = ((this.f2798i + 1) * 1.0f) / this.f2800k.getCount();
            float measuredHeight = (((this.f2798i * 1.0f) * (aPageListItem.getMeasuredHeight() + i11)) - aPageListItem.getTop()) / (((this.f2800k.getCount() * (aPageListItem.getMeasuredHeight() + i11)) + i11) - getHeight());
            if (!z11 && !z10) {
                if (measuredHeight > count2 && this.f2798i + 1 < this.f2800k.getCount() && !this.f2801l.f19654b) {
                    post(new z2.b(aPageListItem));
                    post(this.f2801l);
                    i10 = this.f2798i + 1;
                } else if (measuredHeight < count && this.f2798i > 0 && !this.f2801l.f19654b) {
                    post(new z2.b(aPageListItem));
                    post(this.f2801l);
                    i10 = this.f2798i - 1;
                }
                this.f2798i = i10;
            }
            int i17 = this.f2798i;
            int top2 = i17 - 1;
            int count3 = i17 + 1;
            if (aPageListItem.getTop() > 0) {
                top2 = (this.f2798i - ((aPageListItem.getTop() / (aPageListItem.getMeasuredHeight() + i11)) + 1)) - 1;
            }
            if (top2 < 0) {
                top2 = 0;
            }
            if (aPageListItem.getBottom() < getHeight()) {
                count3 = this.f2798i + ((getHeight() - aPageListItem.getBottom()) / (aPageListItem.getMeasuredHeight() + i11)) + 1 + 1;
            }
            if (count3 >= this.f2800k.getCount()) {
                count3 = this.f2800k.getCount() - 1;
            }
            int size2 = this.f2802m.size();
            int[] iArr2 = new int[size2];
            for (int i18 = 0; i18 < size2; i18++) {
                iArr2[i18] = this.f2802m.keyAt(i18);
            }
            for (int i19 = 0; i19 < size2; i19++) {
                int i20 = iArr2[i19];
                if (i20 < top2 || i20 > count3) {
                    APageListItem aPageListItem3 = this.f2802m.get(i20);
                    aPageListItem3.d();
                    this.f2803n.add(aPageListItem3);
                    removeViewInLayout(aPageListItem3);
                    this.f2802m.remove(iArr2[i19]);
                }
            }
        }
        boolean z12 = aPageListItem == null;
        APageListItem aPageListItemA = a(this.f2798i);
        Point pointG = g(aPageListItemA);
        if (z12) {
            left = pointG.x;
            top = pointG.y;
            this.f2808s = top;
            this.f2806q = getHeight();
            if (j() && this.d) {
                this.f2809u = top;
            }
        } else {
            left = this.f2801l.f19661j + aPageListItemA.getLeft();
            top = aPageListItemA.getTop() + this.f2801l.f19662k;
        }
        if (this.f2806q != getHeight() && j()) {
            this.f2806q = getHeight();
            top = ((getHeight() - (((aPageListItemA.getMeasuredHeight() + i11) * this.f2800k.getCount()) + i11)) / 2) + ((aPageListItemA.getMeasuredHeight() + i11) * this.f2798i);
        }
        if (this.f2796g) {
            this.f2796g = false;
            if (this.f2798i == 0 || aPageListItemA.getMeasuredHeight() >= getHeight()) {
                top = i11;
            } else if (this.f2798i == getPageCount() - 1) {
                top = (getHeight() - aPageListItemA.getMeasuredHeight()) - i11;
            } else {
                float f11 = i11;
                int iB = (int) i.b((getHeight() - aPageListItemA.getMeasuredHeight()) - i11, f11, (this.f2798i * 1.0f) / (Math.max(getPageCount(), this.f2799j.getSavedPageCount()) - 1), f11);
                top = ((float) iB) < f11 ? (int) f11 : iB;
            }
        }
        z2.a aVar = this.f2801l;
        aVar.f19661j = 0;
        aVar.f19662k = 0;
        int measuredWidth = aPageListItemA.getMeasuredWidth() + left;
        int measuredHeight2 = aPageListItemA.getMeasuredHeight() + top;
        z2.a aVar2 = this.f2801l;
        if (!aVar2.f19657f && aVar2.f19667p.isFinished()) {
            pointE = e(h(left, top, measuredWidth, measuredHeight2));
            if (!this.f2801l.f19654b) {
                int i21 = pointE.x;
                measuredWidth += i21;
                left += i21;
            }
        } else if (aPageListItemA.getMeasuredWidth() <= getWidth()) {
            pointE = e(h(left, top, measuredWidth, measuredHeight2));
            int i22 = pointE.x;
            measuredWidth += i22;
            left += i22;
        }
        int top3 = aPageListItemA.getTop();
        int bottom = aPageListItemA.getBottom();
        if (z12) {
            top3 = top;
            bottom = measuredHeight2;
        }
        int i23 = this.f2798i;
        int measuredHeight3 = i23 - 1;
        int count4 = i23 + 1;
        if (top3 > 0) {
            measuredHeight3 = (this.f2798i - ((top3 / (aPageListItemA.getMeasuredHeight() + i11)) + 1)) - 1;
        }
        if (measuredHeight3 < 0) {
            measuredHeight3 = 0;
        }
        if (bottom < getHeight()) {
            count4 = this.f2798i + ((getHeight() - bottom) / (aPageListItemA.getMeasuredHeight() + i11)) + 1 + 1;
        }
        if (count4 >= this.f2800k.getCount()) {
            count4 = this.f2800k.getCount() - 1;
        }
        if (j() && this.f2793c && this.d) {
            top = this.f2809u;
        }
        while (measuredHeight3 <= count4) {
            APageListItem aPageListItemA2 = a(measuredHeight3);
            if (this.f2800k.getCount() > 1) {
                int measuredHeight4 = ((aPageListItemA2.getMeasuredHeight() + i11) * (measuredHeight3 - this.f2798i)) + top;
                if (j() && measuredHeight4 < 0) {
                    this.f2798i = 0;
                    if (this.f2801l.f19653a) {
                        layout(0, this.f2808s, getMeasuredWidth(), getMeasuredHeight());
                        return;
                    }
                    return;
                }
            }
            aPageListItemA2.layout(left, ((aPageListItemA2.getMeasuredHeight() + i11) * (measuredHeight3 - this.f2798i)) + top, measuredWidth, ((aPageListItemA2.getMeasuredHeight() + i11) * (measuredHeight3 - this.f2798i)) + measuredHeight2);
            measuredHeight3++;
        }
        if (aPageListItemA.getMeasuredHeight() > 0) {
            float measuredHeight5 = ((this.f2798i * 1.0f) * (aPageListItemA.getMeasuredHeight() + i11)) - aPageListItemA.getTop();
            float count5 = ((this.f2800k.getCount() * (aPageListItemA.getMeasuredHeight() + i11)) + i11) - getHeight();
            float f12 = count5 > 0.0f ? measuredHeight5 / count5 : 0.0f;
            float f13 = f12 >= 0.0f ? f12 > 1.0f ? 1.0f : f12 : 0.0f;
            a3.a aVar3 = this.f2805p;
            if (aVar3 != null) {
                aVar3.b(this.f2798i + 1, f13, measuredHeight5);
            }
        }
    }

    public final void n() {
        if (this.f2798i + 1 >= this.f2800k.getCount()) {
            return;
        }
        APageListItem aPageListItem = this.f2802m.get(this.f2798i + 1);
        if (aPageListItem != null) {
            this.f2798i++;
            this.f2801l.c(aPageListItem);
        } else {
            postDelayed(new c(), 1L);
            this.f2799j.j();
        }
        CalloutView calloutView = this.f2791a;
        if (calloutView != null) {
            calloutView.setIndex(getCurrentPageNumber());
        }
    }

    public final void o(APageListItem aPageListItem) {
        if (aPageListItem == null) {
            return;
        }
        post(new f(aPageListItem));
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f2793c = true;
        int i10 = configuration.orientation;
        if (i10 == 2) {
            this.d = false;
        } else if (i10 == 1) {
            this.d = true;
        }
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f2794e) {
            if (this.f2799j.getPageListViewMovingPosition() == 0) {
                l();
            } else {
                m(false);
            }
            invalidate();
            if (this.f2793c) {
                this.f2793c = false;
                APageListItem currentPageView = getCurrentPageView();
                if (currentPageView != null) {
                    o(currentPageView);
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt instanceof APageListItem) {
                APageListItem aPageListItem = (APageListItem) childAt;
                aPageListItem.measure(((int) (aPageListItem.getPageWidth() * this.f2797h)) | 1073741824, 1073741824 | ((int) (aPageListItem.getPageHeight() * this.f2797h)));
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016a  */
    /* JADX WARN: Code duplicated, block: B:105:0x017f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0191  */
    /* JADX WARN: Code duplicated, block: B:113:0x019e  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:129:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:135:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:137:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:140:0x0214  */
    /* JADX WARN: Code duplicated, block: B:143:0x025c  */
    /* JADX WARN: Code duplicated, block: B:145:0x0282  */
    /* JADX WARN: Code duplicated, block: B:173:0x0342  */
    /* JADX WARN: Code duplicated, block: B:207:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:82:0x0100  */
    /* JADX WARN: Code duplicated, block: B:84:0x010c  */
    /* JADX WARN: Code duplicated, block: B:85:0x010f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0112  */
    /* JADX WARN: Code duplicated, block: B:88:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x011b  */
    /* JADX WARN: Code duplicated, block: B:95:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x013d  */
    /* JADX WARN: Instruction removed from duplicated block: B:140:0x0214, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:143:0x025c, please report this as an issue */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i10;
        int i11;
        int i12;
        int height;
        int i13;
        int i14;
        GestureDetector gestureDetector;
        boolean z10;
        boolean z11;
        int actionIndex;
        int i15;
        int i16;
        float x;
        float y7;
        float f10;
        float f11;
        int i17;
        float fAbs;
        float fAbs2;
        float f12;
        float fHypot;
        boolean zB;
        int i18;
        boolean zB2;
        int i19;
        z2.a aVar;
        APageListView aPageListView;
        float zoom;
        float fMin;
        float f13;
        APageListItem currentPageView;
        z2.a aVar2;
        z2.a aVar3;
        boolean z12;
        APageListItem currentPageView2 = getCurrentPageView();
        byte b10 = 0;
        if (currentPageView2 != null && currentPageView2.getControl() != null && currentPageView2.getControl().c() != null && currentPageView2.getControl().c().b() != null && currentPageView2.getControl().c().b().f18838b != 0) {
            return false;
        }
        z2.a aVar4 = this.f2801l;
        if (aVar4 != null) {
            aVar4.f19663l = motionEvent.getPointerCount();
            if (motionEvent.getActionMasked() == 0) {
                aVar4.f19654b = false;
                aVar4.f19657f = true;
            }
            z2.e eVar = aVar4.f19665n;
            if (eVar != null) {
                motionEvent.getEventTime();
                int actionMasked = motionEvent.getActionMasked();
                if (eVar.d) {
                    eVar.f19684o.onTouchEvent(motionEvent);
                }
                int pointerCount = motionEvent.getPointerCount();
                boolean z13 = (motionEvent.getButtonState() & 32) != 0;
                boolean z14 = eVar.f19683n == 2 && !z13;
                boolean z15 = actionMasked == 1 || actionMasked == 3 || z14;
                z2.e.a aVar5 = eVar.f19671a;
                if (actionMasked == 0 || z15) {
                    if (eVar.f19678i) {
                        z2.a aVar6 = (z2.a) aVar5;
                        if (aVar6.f19663l > 1) {
                            aVar6.f19664m.getPageListViewListener().f();
                            aVar6.f19658g = false;
                        }
                    } else {
                        if (eVar.b() && z15) {
                        }
                        if (!z15) {
                            if (!eVar.f19678i && eVar.f19674e && !eVar.b() && !z15 && z13) {
                                eVar.f19681l = motionEvent.getX();
                                eVar.f19682m = motionEvent.getY();
                                eVar.f19683n = 2;
                                eVar.f19677h = 0.0f;
                            }
                            if (actionMasked != 0 || actionMasked == 6 || actionMasked == 5 || z14) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (actionMasked == 6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                actionIndex = motionEvent.getActionIndex();
                            } else {
                                actionIndex = -1;
                            }
                            if (z11) {
                                i15 = pointerCount - 1;
                            } else {
                                i15 = pointerCount;
                            }
                            if (eVar.b()) {
                                f11 = eVar.f19681l;
                                f10 = eVar.f19682m;
                                if (motionEvent.getY() < f10) {
                                    eVar.f19685p = true;
                                } else {
                                    eVar.f19685p = false;
                                }
                            } else {
                                x = 0.0f;
                                y7 = 0.0f;
                                for (i16 = 0; i16 < pointerCount; i16++) {
                                    if (actionIndex != i16) {
                                        x = motionEvent.getX(i16) + x;
                                        y7 = motionEvent.getY(i16) + y7;
                                    }
                                }
                                float f14 = i15;
                                float f15 = x / f14;
                                f10 = y7 / f14;
                                f11 = f15;
                            }
                            fAbs = 0.0f;
                            fAbs2 = 0.0f;
                            for (i17 = 0; i17 < pointerCount; i17++) {
                                if (actionIndex != i17) {
                                    fAbs = Math.abs(motionEvent.getX(i17) - f11) + fAbs;
                                    fAbs2 = Math.abs(motionEvent.getY(i17) - f10) + fAbs2;
                                }
                            }
                            float f16 = i15;
                            f12 = (fAbs / f16) * 2.0f;
                            fHypot = 2.0f * (fAbs2 / f16);
                            if (!eVar.b()) {
                                fHypot = (float) Math.hypot(f12, fHypot);
                            }
                            boolean z16 = eVar.f19678i;
                            eVar.f19672b = f11;
                            eVar.f19673c = f10;
                            zB = eVar.b();
                            i18 = eVar.f19680k;
                            if (!zB && eVar.f19678i && (fHypot < i18 || z10)) {
                                aVar3 = (z2.a) aVar5;
                                if (aVar3.f19663l > 1) {
                                    aVar3.f19664m.getPageListViewListener().f();
                                    z12 = false;
                                    aVar3.f19658g = false;
                                } else {
                                    z12 = false;
                                }
                                eVar.f19678i = z12;
                                eVar.f19677h = fHypot;
                            }
                            if (z10) {
                                eVar.f19675f = fHypot;
                                eVar.f19676g = fHypot;
                                eVar.f19677h = fHypot;
                            }
                            zB2 = eVar.b();
                            i19 = eVar.f19679j;
                            if (zB2) {
                                i18 = i19;
                            }
                            if (!eVar.f19678i && fHypot >= i18 && (z16 || Math.abs(fHypot - eVar.f19677h) > i19)) {
                                eVar.f19675f = fHypot;
                                eVar.f19676g = fHypot;
                                aVar2 = (z2.a) aVar5;
                                if (aVar2.f19663l > 1) {
                                    aVar2.f19664m.getPageListViewListener().f();
                                    aVar2.f19658g = true;
                                    aVar2.f19662k = 0;
                                    aVar2.f19661j = 0;
                                    aVar2.f19656e = false;
                                }
                                eVar.f19678i = true;
                            }
                            if (actionMasked == 2) {
                                eVar.f19675f = fHypot;
                                if (eVar.f19678i) {
                                    aVar = (z2.a) aVar5;
                                    if (aVar.f19663l > 1) {
                                        aPageListView = aVar.f19664m;
                                        aPageListView.getPageListViewListener().f();
                                        aVar.f19657f = true;
                                        zoom = aPageListView.getZoom();
                                        if (aPageListView.getWidth() <= aPageListView.getHeight()) {
                                            Log.e("zoom---onScale--1", (eVar.a() * aPageListView.getZoom()) + "--" + aPageListView.getFitZoom());
                                        }
                                        fMin = Math.min(Math.max(eVar.a() * aPageListView.getZoom(), 0.5f), 10.0f);
                                        if (((int) (fMin * 1.0E7f)) != ((int) (1.0E7f * zoom))) {
                                            aVar.f19655c = true;
                                            f13 = fMin / zoom;
                                            aPageListView.s(fMin, Integer.MIN_VALUE, Integer.MIN_VALUE, false);
                                            Log.e("zoom---onScale--2", fMin + "");
                                            currentPageView = aPageListView.getCurrentPageView();
                                            if (currentPageView != null) {
                                                int left = ((int) eVar.f19672b) - (currentPageView.getLeft() + aVar.f19661j);
                                                int i20 = (int) eVar.f19673c;
                                                int top = currentPageView.getTop();
                                                int i21 = aVar.f19662k;
                                                float f17 = left;
                                                aVar.f19661j = (int) ((f17 - (f17 * f13)) + aVar.f19661j);
                                                float f18 = i20 - (top + i21);
                                                aVar.f19662k = (int) ((f18 - (f13 * f18)) + i21);
                                                aPageListView.requestLayout();
                                            }
                                        }
                                        aVar.b(fMin);
                                    }
                                }
                                eVar.f19676g = eVar.f19675f;
                            }
                        }
                    }
                    eVar.f19678i = false;
                    eVar.f19677h = 0.0f;
                    eVar.f19683n = 0;
                    if (!z15) {
                        if (!eVar.f19678i) {
                            eVar.f19681l = motionEvent.getX();
                            eVar.f19682m = motionEvent.getY();
                            eVar.f19683n = 2;
                            eVar.f19677h = 0.0f;
                        }
                        if (actionMasked != 0) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (actionMasked == 6) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            actionIndex = motionEvent.getActionIndex();
                        } else {
                            actionIndex = -1;
                        }
                        if (z11) {
                            i15 = pointerCount - 1;
                        } else {
                            i15 = pointerCount;
                        }
                        if (eVar.b()) {
                            f11 = eVar.f19681l;
                            f10 = eVar.f19682m;
                            if (motionEvent.getY() < f10) {
                                eVar.f19685p = true;
                            } else {
                                eVar.f19685p = false;
                            }
                        } else {
                            x = 0.0f;
                            y7 = 0.0f;
                            while (i16 < pointerCount) {
                                if (actionIndex != i16) {
                                    x = motionEvent.getX(i16) + x;
                                    y7 = motionEvent.getY(i16) + y7;
                                }
                            }
                            float f19 = i15;
                            float f110 = x / f19;
                            f10 = y7 / f19;
                            f11 = f110;
                        }
                        fAbs = 0.0f;
                        fAbs2 = 0.0f;
                        while (i17 < pointerCount) {
                            if (actionIndex != i17) {
                                fAbs = Math.abs(motionEvent.getX(i17) - f11) + fAbs;
                                fAbs2 = Math.abs(motionEvent.getY(i17) - f10) + fAbs2;
                            }
                        }
                        float f111 = i15;
                        f12 = (fAbs / f111) * 2.0f;
                        fHypot = 2.0f * (fAbs2 / f111);
                        if (!eVar.b()) {
                            fHypot = (float) Math.hypot(f12, fHypot);
                        }
                        boolean z17 = eVar.f19678i;
                        eVar.f19672b = f11;
                        eVar.f19673c = f10;
                        zB = eVar.b();
                        i18 = eVar.f19680k;
                        if (!zB) {
                            aVar3 = (z2.a) aVar5;
                            if (aVar3.f19663l > 1) {
                                aVar3.f19664m.getPageListViewListener().f();
                                z12 = false;
                                aVar3.f19658g = false;
                            } else {
                                z12 = false;
                            }
                            eVar.f19678i = z12;
                            eVar.f19677h = fHypot;
                        }
                        if (z10) {
                            eVar.f19675f = fHypot;
                            eVar.f19676g = fHypot;
                            eVar.f19677h = fHypot;
                        }
                        zB2 = eVar.b();
                        i19 = eVar.f19679j;
                        if (zB2) {
                            i18 = i19;
                        }
                        if (!eVar.f19678i) {
                            eVar.f19675f = fHypot;
                            eVar.f19676g = fHypot;
                            aVar2 = (z2.a) aVar5;
                            if (aVar2.f19663l > 1) {
                                aVar2.f19664m.getPageListViewListener().f();
                                aVar2.f19658g = true;
                                aVar2.f19662k = 0;
                                aVar2.f19661j = 0;
                                aVar2.f19656e = false;
                            }
                            eVar.f19678i = true;
                        }
                        if (actionMasked == 2) {
                            eVar.f19675f = fHypot;
                            if (eVar.f19678i) {
                                aVar = (z2.a) aVar5;
                                if (aVar.f19663l > 1) {
                                    aPageListView = aVar.f19664m;
                                    aPageListView.getPageListViewListener().f();
                                    aVar.f19657f = true;
                                    zoom = aPageListView.getZoom();
                                    if (aPageListView.getWidth() <= aPageListView.getHeight()) {
                                        Log.e("zoom---onScale--1", (eVar.a() * aPageListView.getZoom()) + "--" + aPageListView.getFitZoom());
                                    }
                                    fMin = Math.min(Math.max(eVar.a() * aPageListView.getZoom(), 0.5f), 10.0f);
                                    if (((int) (fMin * 1.0E7f)) != ((int) (1.0E7f * zoom))) {
                                        aVar.f19655c = true;
                                        f13 = fMin / zoom;
                                        aPageListView.s(fMin, Integer.MIN_VALUE, Integer.MIN_VALUE, false);
                                        Log.e("zoom---onScale--2", fMin + "");
                                        currentPageView = aPageListView.getCurrentPageView();
                                        if (currentPageView != null) {
                                            int left2 = ((int) eVar.f19672b) - (currentPageView.getLeft() + aVar.f19661j);
                                            int i22 = (int) eVar.f19673c;
                                            int top2 = currentPageView.getTop();
                                            int i23 = aVar.f19662k;
                                            float f112 = left2;
                                            aVar.f19661j = (int) ((f112 - (f112 * f13)) + aVar.f19661j);
                                            float f113 = i22 - (top2 + i23);
                                            aVar.f19662k = (int) ((f113 - (f13 * f113)) + i23);
                                            aPageListView.requestLayout();
                                        }
                                    }
                                    aVar.b(fMin);
                                }
                            }
                            eVar.f19676g = eVar.f19675f;
                        }
                    }
                } else {
                    if (!eVar.f19678i) {
                        eVar.f19681l = motionEvent.getX();
                        eVar.f19682m = motionEvent.getY();
                        eVar.f19683n = 2;
                        eVar.f19677h = 0.0f;
                    }
                    if (actionMasked != 0) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (actionMasked == 6) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        actionIndex = motionEvent.getActionIndex();
                    } else {
                        actionIndex = -1;
                    }
                    if (z11) {
                        i15 = pointerCount - 1;
                    } else {
                        i15 = pointerCount;
                    }
                    if (eVar.b()) {
                        f11 = eVar.f19681l;
                        f10 = eVar.f19682m;
                        if (motionEvent.getY() < f10) {
                            eVar.f19685p = true;
                        } else {
                            eVar.f19685p = false;
                        }
                    } else {
                        x = 0.0f;
                        y7 = 0.0f;
                        while (i16 < pointerCount) {
                            if (actionIndex != i16) {
                                x = motionEvent.getX(i16) + x;
                                y7 = motionEvent.getY(i16) + y7;
                            }
                        }
                        float f114 = i15;
                        float f115 = x / f114;
                        f10 = y7 / f114;
                        f11 = f115;
                    }
                    fAbs = 0.0f;
                    fAbs2 = 0.0f;
                    while (i17 < pointerCount) {
                        if (actionIndex != i17) {
                            fAbs = Math.abs(motionEvent.getX(i17) - f11) + fAbs;
                            fAbs2 = Math.abs(motionEvent.getY(i17) - f10) + fAbs2;
                        }
                    }
                    float f116 = i15;
                    f12 = (fAbs / f116) * 2.0f;
                    fHypot = 2.0f * (fAbs2 / f116);
                    if (!eVar.b()) {
                        fHypot = (float) Math.hypot(f12, fHypot);
                    }
                    boolean z18 = eVar.f19678i;
                    eVar.f19672b = f11;
                    eVar.f19673c = f10;
                    zB = eVar.b();
                    i18 = eVar.f19680k;
                    if (!zB) {
                        aVar3 = (z2.a) aVar5;
                        if (aVar3.f19663l > 1) {
                            aVar3.f19664m.getPageListViewListener().f();
                            z12 = false;
                            aVar3.f19658g = false;
                        } else {
                            z12 = false;
                        }
                        eVar.f19678i = z12;
                        eVar.f19677h = fHypot;
                    }
                    if (z10) {
                        eVar.f19675f = fHypot;
                        eVar.f19676g = fHypot;
                        eVar.f19677h = fHypot;
                    }
                    zB2 = eVar.b();
                    i19 = eVar.f19679j;
                    if (zB2) {
                        i18 = i19;
                    }
                    if (!eVar.f19678i) {
                        eVar.f19675f = fHypot;
                        eVar.f19676g = fHypot;
                        aVar2 = (z2.a) aVar5;
                        if (aVar2.f19663l > 1) {
                            aVar2.f19664m.getPageListViewListener().f();
                            aVar2.f19658g = true;
                            aVar2.f19662k = 0;
                            aVar2.f19661j = 0;
                            aVar2.f19656e = false;
                        }
                        eVar.f19678i = true;
                    }
                    if (actionMasked == 2) {
                        eVar.f19675f = fHypot;
                        if (eVar.f19678i) {
                            aVar = (z2.a) aVar5;
                            if (aVar.f19663l > 1) {
                                aPageListView = aVar.f19664m;
                                aPageListView.getPageListViewListener().f();
                                aVar.f19657f = true;
                                zoom = aPageListView.getZoom();
                                if (aPageListView.getWidth() <= aPageListView.getHeight()) {
                                    Log.e("zoom---onScale--1", (eVar.a() * aPageListView.getZoom()) + "--" + aPageListView.getFitZoom());
                                }
                                fMin = Math.min(Math.max(eVar.a() * aPageListView.getZoom(), 0.5f), 10.0f);
                                if (((int) (fMin * 1.0E7f)) != ((int) (1.0E7f * zoom))) {
                                    aVar.f19655c = true;
                                    f13 = fMin / zoom;
                                    aPageListView.s(fMin, Integer.MIN_VALUE, Integer.MIN_VALUE, false);
                                    Log.e("zoom---onScale--2", fMin + "");
                                    currentPageView = aPageListView.getCurrentPageView();
                                    if (currentPageView != null) {
                                        int left3 = ((int) eVar.f19672b) - (currentPageView.getLeft() + aVar.f19661j);
                                        int i24 = (int) eVar.f19673c;
                                        int top3 = currentPageView.getTop();
                                        int i25 = aVar.f19662k;
                                        float f117 = left3;
                                        aVar.f19661j = (int) ((f117 - (f117 * f13)) + aVar.f19661j);
                                        float f118 = i24 - (top3 + i25);
                                        aVar.f19662k = (int) ((f118 - (f13 * f118)) + i25);
                                        aPageListView.requestLayout();
                                    }
                                }
                                aVar.b(fMin);
                            }
                        }
                        eVar.f19676g = eVar.f19675f;
                    }
                }
            }
            if (!aVar4.f19658g && (gestureDetector = aVar4.f19666o) != null) {
                gestureDetector.onTouchEvent(motionEvent);
            }
            if (motionEvent.getActionMasked() == 1) {
                aVar4.f19656e = true;
                aVar4.f19657f = false;
                APageListView aPageListView2 = aVar4.f19664m;
                APageListItem currentPageView3 = aPageListView2.getCurrentPageView();
                if (currentPageView3 != null) {
                    Scroller scroller = aVar4.f19667p;
                    if (scroller.isFinished() && !aVar4.d) {
                        if (aPageListView2.getPageListViewListener().getPageListViewMovingPosition() == 0) {
                            aVar4.c(currentPageView3);
                        } else {
                            APageListItem currentPageView4 = aPageListView2.getCurrentPageView();
                            int currentIndex = aPageListView2.getCurrentIndex();
                            int pageCount = aPageListView2.getPageCount();
                            int iD = aPageListView2.d(pageCount);
                            if (currentPageView4.getWidth() > aPageListView2.getWidth()) {
                                int x6 = (int) currentPageView4.getX();
                                int x10 = (int) ((currentPageView4.getX() + currentPageView4.getWidth()) - aPageListView2.getWidth());
                                if (currentPageView4.getX() > 0.0f) {
                                    i14 = -x6;
                                } else if (currentPageView4.getX() + currentPageView4.getWidth() < aPageListView2.getWidth()) {
                                    i14 = -x10;
                                } else {
                                    i10 = 0;
                                }
                                i10 = i14;
                            } else {
                                i10 = 0;
                            }
                            if (aPageListView2.getHeight() > iD) {
                                int y10 = (int) currentPageView4.getY();
                                if (currentIndex != 0) {
                                    y10 -= aPageListView2.getGap() + currentPageView4.getMeasuredHeight();
                                }
                                height = ((aPageListView2.getHeight() - iD) / 2) + (-y10);
                            } else {
                                if (currentIndex == 0 && currentPageView4.getY() > aPageListView2.getGap()) {
                                    i13 = -(((int) currentPageView4.getY()) - aPageListView2.getGap());
                                    i12 = i13;
                                    i11 = 0;
                                } else if (currentIndex != pageCount - 1 || currentPageView4.getY() + currentPageView4.getHeight() >= aPageListView2.getHeight() - aPageListView2.getGap()) {
                                    i11 = 0;
                                    i12 = 0;
                                } else {
                                    height = ((aPageListView2.getHeight() - aPageListView2.getGap()) - ((int) currentPageView4.getY())) - currentPageView4.getHeight();
                                }
                                aVar4.f19660i = i11;
                                aVar4.f19659h = i11;
                                scroller.startScroll(0, 0, i10, i12, 400);
                                aPageListView2.post(aVar4);
                            }
                            i13 = height;
                            i12 = i13;
                            i11 = 0;
                            aVar4.f19660i = i11;
                            aVar4.f19659h = i11;
                            scroller.startScroll(0, 0, i10, i12, 400);
                            aPageListView2.post(aVar4);
                        }
                    }
                    if (scroller.isFinished() && aVar4.f19655c) {
                        aPageListView2.getPageListViewListener().setDrawPictrue(true);
                        aPageListView2.o(currentPageView3);
                    }
                }
                b10 = 0;
                aVar4.d = false;
                aVar4.f19655c = false;
                aVar4.f19668q.cancel();
            } else {
                b10 = 0;
            }
        }
        z2.c cVar = this.f2799j;
        if (cVar != null) {
            cVar.a(motionEvent, b10);
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p() {
        int i10 = this.f2798i;
        if (i10 == 0) {
            return;
        }
        APageListItem aPageListItem = this.f2802m.get(i10 - 1);
        if (aPageListItem != null) {
            this.f2798i--;
            this.f2801l.c(aPageListItem);
        }
        CalloutView calloutView = this.f2791a;
        if (calloutView != null) {
            calloutView.setIndex(getCurrentPageNumber());
        }
    }

    public final void q(int i10, int i11) {
        APageListItem currentPageView;
        int i12;
        APageListItem aPageListItem;
        APageListItem aPageListItem2;
        if ((i10 < 0 && i11 < 0) || (currentPageView = getCurrentPageView()) == null || k(i10, i11)) {
            return;
        }
        float f10 = this.f2797h;
        int measuredWidth = (int) (i10 * f10);
        int measuredHeight = (int) (i11 * f10);
        int i13 = 0;
        if (measuredWidth > 0) {
            if (getWidth() + measuredWidth > currentPageView.getMeasuredWidth()) {
                measuredWidth = currentPageView.getMeasuredWidth() - getWidth();
            }
            i12 = -measuredWidth;
        } else {
            i12 = 0;
        }
        if (measuredHeight > 0) {
            if (getHeight() + measuredHeight > currentPageView.getMeasuredHeight()) {
                measuredHeight = currentPageView.getMeasuredHeight() - getHeight();
            }
            i13 = -measuredHeight;
        }
        Point pointG = g(currentPageView);
        int measuredWidth2 = currentPageView.getMeasuredWidth() + i12;
        int measuredHeight2 = currentPageView.getMeasuredHeight() + i13;
        if (currentPageView.getMeasuredHeight() <= getHeight()) {
            int i14 = e(h(i12, i13, measuredWidth2, measuredHeight2)).y;
            i13 += i14;
            measuredHeight2 += i14;
        }
        currentPageView.layout(i12, i13, measuredWidth2, measuredHeight2);
        int i15 = this.f2798i;
        int i16 = f2790w;
        if (i15 > 0 && (aPageListItem2 = this.f2802m.get(i15 - 1)) != null) {
            int i17 = g(aPageListItem2).x + i16 + pointG.x;
            int i18 = measuredHeight2 + i13;
            aPageListItem2.layout((i12 - aPageListItem2.getMeasuredWidth()) - i17, (i18 - aPageListItem2.getMeasuredHeight()) / 2, i12 - i17, (aPageListItem2.getMeasuredHeight() + i18) / 2);
        }
        if (this.f2798i + 1 < this.f2800k.getCount() && (aPageListItem = this.f2802m.get(this.f2798i + 1)) != null) {
            int i19 = pointG.x + i16 + g(aPageListItem).x;
            int i20 = measuredHeight2 + i13;
            aPageListItem.layout(measuredWidth2 + i19, (i20 - aPageListItem.getMeasuredHeight()) / 2, aPageListItem.getMeasuredWidth() + measuredWidth2 + i19, (aPageListItem.getMeasuredHeight() + i20) / 2);
        }
        o(currentPageView);
        requestLayout();
    }

    public final void r(float f10) {
        s(f10, Integer.MIN_VALUE, Integer.MIN_VALUE, true);
        this.f2801l.b(f10);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f2792b) {
            super.requestLayout();
        }
    }

    public final void s(float f10, int i10, int i11, boolean z10) {
        int left;
        int top;
        this.f2804o = System.currentTimeMillis();
        if (((int) (f10 * 1.0E7f)) == ((int) (this.f2797h * 1.0E7f))) {
            return;
        }
        this.f2795f = true;
        if (i10 == Integer.MIN_VALUE && i11 == Integer.MIN_VALUE) {
            i10 = getWidth() / 2;
            i11 = getHeight() / 2;
        }
        float f11 = this.f2797h;
        this.f2797h = f10;
        this.f2799j.d();
        post(new d(z10));
        if (z10) {
            APageListItem currentPageView = getCurrentPageView();
            if (currentPageView != null) {
                left = currentPageView.getLeft();
                top = currentPageView.getTop();
            } else {
                left = 0;
                top = 0;
            }
            float f12 = this.f2797h / f11;
            z2.a aVar = this.f2801l;
            int i12 = i10 - (left + aVar.f19661j);
            int i13 = i11 - (top + aVar.f19662k);
            float f13 = i12;
            float f14 = i13;
            aVar.f19661j = (int) (f13 - (f13 * f12));
            aVar.f19662k = (int) (f14 - (f12 * f14));
            requestLayout();
            post(new e());
        }
    }

    @Override // android.widget.AdapterView
    public void setAdapter(Adapter adapter) {
        this.f2800k = adapter;
    }

    public void setCalloutView(CalloutView calloutView) {
        this.f2791a = calloutView;
    }

    public void setCurrentIndex(int i10) {
        this.f2798i = i10;
    }

    public void setDoRequstLayout(boolean z10) {
        this.f2792b = z10;
    }

    public void setFitSize(int i10) {
        s(f(i10), Integer.MIN_VALUE, Integer.MIN_VALUE, true);
        postInvalidate();
    }

    public void setInitZoom(boolean z10) {
        this.f2795f = z10;
    }

    public void setScrollHandleListener(a3.a aVar) {
        this.f2805p = aVar;
    }

    @Override // android.widget.AdapterView
    public void setSelection(int i10) {
    }

    public final void t(int i10) {
        if (i10 < 0 || i10 >= this.f2800k.getCount()) {
            return;
        }
        this.f2798i = i10;
        postDelayed(new b(i10), 1L);
        this.f2799j.j();
    }
}
