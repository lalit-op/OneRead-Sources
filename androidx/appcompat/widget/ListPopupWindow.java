package androidx.appcompat.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ListPopupWindow implements androidx.appcompat.view.menu.p {
    public static final Method A;
    public static final Method B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Method f2048z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListAdapter f2050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h0 f2051c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2056i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2057j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2058k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2059l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f2060m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b f2061n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f2062o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AdapterView.OnItemClickListener f2063p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final e f2064q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final d f2065r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c f2066s;
    public final a t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Handler f2067u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Rect f2068v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Rect f2069w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final i f2070y;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            h0 h0Var = ListPopupWindow.this.f2051c;
            if (h0Var != null) {
                h0Var.setListSelectionHidden(true);
                h0Var.requestLayout();
            }
        }
    }

    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            if (listPopupWindow.a()) {
                listPopupWindow.show();
            }
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            ListPopupWindow.this.dismiss();
        }
    }

    public class c implements AbsListView.OnScrollListener {
        public c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 == 1) {
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                if ((listPopupWindow.f2070y.getInputMethodMode() == 2) || listPopupWindow.f2070y.getContentView() == null) {
                    return;
                }
                Handler handler = listPopupWindow.f2067u;
                e eVar = listPopupWindow.f2064q;
                handler.removeCallbacks(eVar);
                eVar.run();
            }
        }
    }

    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            i iVar;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y7 = (int) motionEvent.getY();
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            if (action == 0 && (iVar = listPopupWindow.f2070y) != null && iVar.isShowing() && x >= 0) {
                i iVar2 = listPopupWindow.f2070y;
                if (x < iVar2.getWidth() && y7 >= 0 && y7 < iVar2.getHeight()) {
                    listPopupWindow.f2067u.postDelayed(listPopupWindow.f2064q, 250L);
                    return false;
                }
            }
            if (action != 1) {
                return false;
            }
            listPopupWindow.f2067u.removeCallbacks(listPopupWindow.f2064q);
            return false;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            h0 h0Var = listPopupWindow.f2051c;
            if (h0Var != null) {
                WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
                if (!n4.n.f.b(h0Var) || listPopupWindow.f2051c.getCount() <= listPopupWindow.f2051c.getChildCount() || listPopupWindow.f2051c.getChildCount() > listPopupWindow.f2060m) {
                    return;
                }
                listPopupWindow.f2070y.setInputMethodMode(2);
                listPopupWindow.show();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f2048z = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                B = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                A = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public ListPopupWindow(Context context) {
        this(context, null, R.attr.listPopupWindowStyle);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listPopupWindowStyle);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.d = -2;
        this.f2052e = -2;
        this.f2055h = 1002;
        this.f2059l = 0;
        this.f2060m = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        this.f2064q = new e();
        this.f2065r = new d();
        this.f2066s = new c();
        this.t = new a();
        this.f2068v = new Rect();
        this.f2049a = context;
        this.f2067u = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.b.f103p, i10, i11);
        this.f2053f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f2054g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f2056i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        i iVar = new i(context, attributeSet, i10, i11);
        this.f2070y = iVar;
        iVar.setInputMethodMode(1);
    }

    @Override // androidx.appcompat.view.menu.p
    public final boolean a() {
        return this.f2070y.isShowing();
    }

    public final int b() {
        return this.f2053f;
    }

    public final void d(int i10) {
        this.f2053f = i10;
    }

    @Override // androidx.appcompat.view.menu.p
    public final void dismiss() {
        i iVar = this.f2070y;
        iVar.dismiss();
        iVar.setContentView(null);
        this.f2051c = null;
        this.f2067u.removeCallbacks(this.f2064q);
    }

    public final Drawable getBackground() {
        return this.f2070y.getBackground();
    }

    public final void h(Drawable drawable) {
        this.f2070y.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.view.menu.p
    public final h0 i() {
        return this.f2051c;
    }

    public final void j(int i10) {
        this.f2054g = i10;
        this.f2056i = true;
    }

    public final int m() {
        if (this.f2056i) {
            return this.f2054g;
        }
        return 0;
    }

    public void n(ListAdapter listAdapter) {
        b bVar = this.f2061n;
        if (bVar == null) {
            this.f2061n = new b();
        } else {
            ListAdapter listAdapter2 = this.f2050b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(bVar);
            }
        }
        this.f2050b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f2061n);
        }
        h0 h0Var = this.f2051c;
        if (h0Var != null) {
            h0Var.setAdapter(this.f2050b);
        }
    }

    public h0 o(Context context, boolean z10) {
        return new h0(context, z10);
    }

    public final void p(int i10) {
        Drawable background = this.f2070y.getBackground();
        if (background == null) {
            this.f2052e = i10;
            return;
        }
        Rect rect = this.f2068v;
        background.getPadding(rect);
        this.f2052e = rect.left + rect.right + i10;
    }

    @Override // androidx.appcompat.view.menu.p
    public final void show() {
        int i10;
        int maxAvailableHeight;
        int iMakeMeasureSpec;
        int paddingBottom;
        h0 h0Var;
        h0 h0Var2 = this.f2051c;
        i iVar = this.f2070y;
        Context context = this.f2049a;
        if (h0Var2 == null) {
            h0 h0VarO = o(context, !this.x);
            this.f2051c = h0VarO;
            h0VarO.setAdapter(this.f2050b);
            this.f2051c.setOnItemClickListener(this.f2063p);
            this.f2051c.setFocusable(true);
            this.f2051c.setFocusableInTouchMode(true);
            this.f2051c.setOnItemSelectedListener(new k0(this));
            this.f2051c.setOnScrollListener(this.f2066s);
            iVar.setContentView(this.f2051c);
        }
        Drawable background = iVar.getBackground();
        Rect rect = this.f2068v;
        if (background != null) {
            background.getPadding(rect);
            int i11 = rect.top;
            i10 = rect.bottom + i11;
            if (!this.f2056i) {
                this.f2054g = -i11;
            }
        } else {
            rect.setEmpty();
            i10 = 0;
        }
        boolean z10 = iVar.getInputMethodMode() == 2;
        View view = this.f2062o;
        int i12 = this.f2054g;
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = A;
            if (method != null) {
                try {
                    maxAvailableHeight = ((Integer) method.invoke(iVar, view, Integer.valueOf(i12), Boolean.valueOf(z10))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                    maxAvailableHeight = iVar.getMaxAvailableHeight(view, i12);
                }
            } else {
                maxAvailableHeight = iVar.getMaxAvailableHeight(view, i12);
            }
        } else {
            maxAvailableHeight = iVar.getMaxAvailableHeight(view, i12, z10);
        }
        int i13 = this.d;
        if (i13 == -1) {
            paddingBottom = maxAvailableHeight + i10;
        } else {
            int i14 = this.f2052e;
            if (i14 != -2) {
                iMakeMeasureSpec = i14 != -1 ? View.MeasureSpec.makeMeasureSpec(i14, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA = this.f2051c.a(iMakeMeasureSpec, maxAvailableHeight + 0);
            paddingBottom = iA + (iA > 0 ? this.f2051c.getPaddingBottom() + this.f2051c.getPaddingTop() + i10 + 0 : 0);
        }
        boolean z11 = iVar.getInputMethodMode() == 2;
        p4.f.b(iVar, this.f2055h);
        if (iVar.isShowing()) {
            View view2 = this.f2062o;
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            if (n4.n.f.b(view2)) {
                int width = this.f2052e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f2062o.getWidth();
                }
                if (i13 == -1) {
                    i13 = z11 ? paddingBottom : -1;
                    int i15 = this.f2052e;
                    if (z11) {
                        iVar.setWidth(i15 == -1 ? -1 : 0);
                        iVar.setHeight(0);
                    } else {
                        iVar.setWidth(i15 == -1 ? -1 : 0);
                        iVar.setHeight(-1);
                    }
                } else if (i13 == -2) {
                    i13 = paddingBottom;
                }
                iVar.setOutsideTouchable(true);
                View view3 = this.f2062o;
                int i16 = this.f2053f;
                int i17 = this.f2054g;
                if (width < 0) {
                    width = -1;
                }
                iVar.update(view3, i16, i17, width, i13 < 0 ? -1 : i13);
                return;
            }
            return;
        }
        int width2 = this.f2052e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f2062o.getWidth();
        }
        if (i13 == -1) {
            i13 = -1;
        } else if (i13 == -2) {
            i13 = paddingBottom;
        }
        iVar.setWidth(width2);
        iVar.setHeight(i13);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f2048z;
            if (method2 != null) {
                try {
                    method2.invoke(iVar, Boolean.TRUE);
                } catch (Exception unused2) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            iVar.setIsClippedToScreen(true);
        }
        iVar.setOutsideTouchable(true);
        iVar.setTouchInterceptor(this.f2065r);
        if (this.f2058k) {
            p4.f.a(iVar, this.f2057j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method3 = B;
            if (method3 != null) {
                try {
                    method3.invoke(iVar, this.f2069w);
                } catch (Exception e4) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e4);
                }
            }
        } else {
            iVar.setEpicenterBounds(this.f2069w);
        }
        p4.f.a.a(iVar, this.f2062o, this.f2053f, this.f2054g, this.f2059l);
        this.f2051c.setSelection(-1);
        if ((!this.x || this.f2051c.isInTouchMode()) && (h0Var = this.f2051c) != null) {
            h0Var.setListSelectionHidden(true);
            h0Var.requestLayout();
        }
        if (this.x) {
            return;
        }
        this.f2067u.post(this.t);
    }
}
