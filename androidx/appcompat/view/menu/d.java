package androidx.appcompat.view.menu;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.appcompat.widget.h0;
import androidx.appcompat.widget.l0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d extends k implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public boolean A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f1767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1768c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f1771g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f1779o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f1780p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1781q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1782r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1783s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1784u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1786w;
    public m.a x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ViewTreeObserver f1787y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public PopupWindow.OnDismissListener f1788z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f1772h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f1773i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f1774j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f1775k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f1776l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1777m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1778n = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1785v = false;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            d dVar = d.this;
            if (dVar.a()) {
                ArrayList arrayList = dVar.f1773i;
                if (arrayList.size() <= 0 || ((C0014d) arrayList.get(0)).f1792a.x) {
                    return;
                }
                View view = dVar.f1780p;
                if (view == null || !view.isShown()) {
                    dVar.dismiss();
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C0014d) it.next()).f1792a.show();
                }
            }
        }
    }

    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            d dVar = d.this;
            ViewTreeObserver viewTreeObserver = dVar.f1787y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    dVar.f1787y = view.getViewTreeObserver();
                }
                dVar.f1787y.removeGlobalOnLayoutListener(dVar.f1774j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public class c implements l0 {
        public c() {
        }

        @Override // androidx.appcompat.widget.l0
        public final void c(g gVar, i iVar) {
            d dVar = d.this;
            dVar.f1771g.removeCallbacksAndMessages(null);
            ArrayList arrayList = dVar.f1773i;
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (gVar == ((C0014d) arrayList.get(i10)).f1793b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            dVar.f1771g.postAtTime(new e(this, i11 < arrayList.size() ? (C0014d) arrayList.get(i11) : null, iVar, gVar), gVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.l0
        public final void f(g gVar, MenuItem menuItem) {
            d.this.f1771g.removeCallbacksAndMessages(gVar);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.d$d, reason: collision with other inner class name */
    public static class C0014d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MenuPopupWindow f1792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f1793b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1794c;

        public C0014d(MenuPopupWindow menuPopupWindow, g gVar, int i10) {
            this.f1792a = menuPopupWindow;
            this.f1793b = gVar;
            this.f1794c = i10;
        }
    }

    public d(Context context, View view, int i10, int i11, boolean z10) {
        this.f1767b = context;
        this.f1779o = view;
        this.d = i10;
        this.f1769e = i11;
        this.f1770f = z10;
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        this.f1781q = n4.n.d.d(view) != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f1768c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f1771g = new Handler();
    }

    @Override // androidx.appcompat.view.menu.p
    public final boolean a() {
        ArrayList arrayList = this.f1773i;
        return arrayList.size() > 0 && ((C0014d) arrayList.get(0)).f1792a.a();
    }

    @Override // androidx.appcompat.view.menu.m
    public final void b(g gVar, boolean z10) {
        int i10;
        ArrayList arrayList = this.f1773i;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            } else if (gVar == ((C0014d) arrayList.get(i11)).f1793b) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 < 0) {
            return;
        }
        int i12 = i11 + 1;
        if (i12 < arrayList.size()) {
            ((C0014d) arrayList.get(i12)).f1793b.c(false);
        }
        C0014d c0014d = (C0014d) arrayList.remove(i11);
        c0014d.f1793b.r(this);
        boolean z11 = this.A;
        MenuPopupWindow menuPopupWindow = c0014d.f1792a;
        if (z11) {
            if (Build.VERSION.SDK_INT >= 23) {
                menuPopupWindow.f2070y.setExitTransition(null);
            } else {
                menuPopupWindow.getClass();
            }
            menuPopupWindow.f2070y.setAnimationStyle(0);
        }
        menuPopupWindow.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            i10 = ((C0014d) arrayList.get(size2 - 1)).f1794c;
        } else {
            View view = this.f1779o;
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            i10 = n4.n.d.d(view) == 1 ? 0 : 1;
        }
        this.f1781q = i10;
        if (size2 != 0) {
            if (z10) {
                ((C0014d) arrayList.get(0)).f1793b.c(false);
                return;
            }
            return;
        }
        dismiss();
        m.a aVar = this.x;
        if (aVar != null) {
            aVar.b(gVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f1787y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f1787y.removeGlobalOnLayoutListener(this.f1774j);
            }
            this.f1787y = null;
        }
        this.f1780p.removeOnAttachStateChangeListener(this.f1775k);
        this.f1788z.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.m
    public final void c(boolean z10) {
        Iterator it = this.f1773i.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((C0014d) it.next()).f1792a.f2051c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((MenuAdapter) adapter).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.p
    public final void dismiss() {
        ArrayList arrayList = this.f1773i;
        int size = arrayList.size();
        if (size <= 0) {
            return;
        }
        C0014d[] c0014dArr = (C0014d[]) arrayList.toArray(new C0014d[size]);
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            C0014d c0014d = c0014dArr[size];
            if (c0014d.f1792a.a()) {
                c0014d.f1792a.dismiss();
            }
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public final void e(m.a aVar) {
        this.x = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public final void h(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.p
    public final h0 i() {
        ArrayList arrayList = this.f1773i;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((C0014d) arrayList.get(arrayList.size() - 1)).f1792a.f2051c;
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean j(r rVar) {
        for (C0014d c0014d : this.f1773i) {
            if (rVar == c0014d.f1793b) {
                c0014d.f1792a.f2051c.requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        m(rVar);
        m.a aVar = this.x;
        if (aVar != null) {
            aVar.c(rVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public final Parcelable k() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.k
    public final void m(g gVar) {
        gVar.b(this, this.f1767b);
        if (a()) {
            w(gVar);
        } else {
            this.f1772h.add(gVar);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public final void o(View view) {
        if (this.f1779o != view) {
            this.f1779o = view;
            int i10 = this.f1777m;
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            this.f1778n = Gravity.getAbsoluteGravity(i10, n4.n.d.d(view));
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C0014d c0014d;
        ArrayList arrayList = this.f1773i;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                c0014d = null;
                break;
            }
            c0014d = (C0014d) arrayList.get(i10);
            if (!c0014d.f1792a.a()) {
                break;
            } else {
                i10++;
            }
        }
        if (c0014d != null) {
            c0014d.f1793b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.k
    public final void p(boolean z10) {
        this.f1785v = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public final void q(int i10) {
        if (this.f1777m != i10) {
            this.f1777m = i10;
            View view = this.f1779o;
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            this.f1778n = Gravity.getAbsoluteGravity(i10, n4.n.d.d(view));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public final void r(int i10) {
        this.f1782r = true;
        this.t = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public final void s(PopupWindow.OnDismissListener onDismissListener) {
        this.f1788z = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.p
    public final void show() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.f1772h;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            w((g) it.next());
        }
        arrayList.clear();
        View view = this.f1779o;
        this.f1780p = view;
        if (view != null) {
            boolean z10 = this.f1787y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f1787y = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f1774j);
            }
            this.f1780p.addOnAttachStateChangeListener(this.f1775k);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public final void t(boolean z10) {
        this.f1786w = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public final void u(int i10) {
        this.f1783s = true;
        this.f1784u = i10;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0098  */
    public final void w(g gVar) {
        View childAt;
        C0014d c0014d;
        char c4;
        int i10;
        int i11;
        int width;
        MenuItem item;
        MenuAdapter menuAdapter;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.f1767b;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        MenuAdapter menuAdapter2 = new MenuAdapter(gVar, layoutInflaterFrom, this.f1770f, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.f1785v) {
            menuAdapter2.setForceShowIcon(true);
        } else if (a()) {
            menuAdapter2.setForceShowIcon(k.v(gVar));
        }
        int iN = k.n(menuAdapter2, context, this.f1768c);
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(context, this.d, this.f1769e);
        menuPopupWindow.C = this.f1776l;
        menuPopupWindow.f2063p = this;
        androidx.appcompat.widget.i iVar = menuPopupWindow.f2070y;
        iVar.setOnDismissListener(this);
        menuPopupWindow.f2062o = this.f1779o;
        menuPopupWindow.f2059l = this.f1778n;
        menuPopupWindow.x = true;
        iVar.setFocusable(true);
        iVar.setInputMethodMode(2);
        menuPopupWindow.n(menuAdapter2);
        menuPopupWindow.p(iN);
        menuPopupWindow.f2059l = this.f1778n;
        ArrayList arrayList = this.f1773i;
        if (arrayList.size() > 0) {
            c0014d = (C0014d) arrayList.get(arrayList.size() - 1);
            g gVar2 = c0014d.f1793b;
            int size = gVar2.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    item = null;
                    break;
                }
                item = gVar2.getItem(i12);
                if (item.hasSubMenu() && gVar == item.getSubMenu()) {
                    break;
                } else {
                    i12++;
                }
            }
            if (item == null) {
                childAt = null;
            } else {
                h0 h0Var = c0014d.f1792a.f2051c;
                ListAdapter adapter = h0Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    menuAdapter = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
                } else {
                    menuAdapter = (MenuAdapter) adapter;
                    headersCount = 0;
                }
                int count = menuAdapter.getCount();
                int i13 = 0;
                while (true) {
                    if (i13 >= count) {
                        i13 = -1;
                        break;
                    } else if (item == menuAdapter.getItem(i13)) {
                        break;
                    } else {
                        i13++;
                    }
                }
                if (i13 != -1 && (firstVisiblePosition = (i13 + headersCount) - h0Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < h0Var.getChildCount()) {
                    childAt = h0Var.getChildAt(firstVisiblePosition);
                } else {
                    childAt = null;
                }
            }
        } else {
            childAt = null;
            c0014d = null;
        }
        if (childAt != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = MenuPopupWindow.D;
                if (method != null) {
                    try {
                        method.invoke(iVar, Boolean.FALSE);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                iVar.setTouchModal(false);
            }
            int i14 = Build.VERSION.SDK_INT;
            if (i14 >= 23) {
                iVar.setEnterTransition(null);
            }
            h0 h0Var2 = ((C0014d) arrayList.get(arrayList.size() - 1)).f1792a.f2051c;
            int[] iArr = new int[2];
            h0Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.f1780p.getWindowVisibleDisplayFrame(rect);
            int i15 = (this.f1781q != 1 ? iArr[0] - iN >= 0 : (h0Var2.getWidth() + iArr[0]) + iN > rect.right) ? 0 : 1;
            boolean z10 = i15 == 1;
            this.f1781q = i15;
            if (i14 >= 26) {
                menuPopupWindow.f2062o = childAt;
                i11 = 0;
                i10 = 0;
            } else {
                int[] iArr2 = new int[2];
                this.f1779o.getLocationOnScreen(iArr2);
                int[] iArr3 = new int[2];
                childAt.getLocationOnScreen(iArr3);
                if ((this.f1778n & 7) == 5) {
                    c4 = 0;
                    iArr2[0] = this.f1779o.getWidth() + iArr2[0];
                    iArr3[0] = childAt.getWidth() + iArr3[0];
                } else {
                    c4 = 0;
                }
                i10 = iArr3[c4] - iArr2[c4];
                i11 = iArr3[1] - iArr2[1];
            }
            if ((this.f1778n & 5) != 5) {
                width = z10 ? i10 + childAt.getWidth() : i10 - iN;
            } else if (z10) {
                width = i10 + iN;
            } else {
                iN = childAt.getWidth();
            }
            menuPopupWindow.f2053f = width;
            menuPopupWindow.f2058k = true;
            menuPopupWindow.f2057j = true;
            menuPopupWindow.j(i11);
        } else {
            if (this.f1782r) {
                menuPopupWindow.f2053f = this.t;
            }
            if (this.f1783s) {
                menuPopupWindow.j(this.f1784u);
            }
            Rect rect2 = this.f1862a;
            menuPopupWindow.f2069w = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new C0014d(menuPopupWindow, gVar, this.f1781q));
        menuPopupWindow.show();
        h0 h0Var3 = menuPopupWindow.f2051c;
        h0Var3.setOnKeyListener(this);
        if (c0014d == null && this.f1786w && gVar.f1817m != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) h0Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(gVar.f1817m);
            h0Var3.addHeaderView(frameLayout, null, false);
            menuPopupWindow.show();
        }
    }
}
