package androidx.appcompat.view.menu;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.appcompat.widget.h0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class q extends k implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f1875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f1876c;
    public final MenuAdapter d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1879g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1880h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MenuPopupWindow f1881i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PopupWindow.OnDismissListener f1884l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f1885m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f1886n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public m.a f1887o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ViewTreeObserver f1888p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1889q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1890r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1891s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1892u;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f1882j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f1883k = new b();
    public int t = 0;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            q qVar = q.this;
            if (!qVar.a() || qVar.f1881i.x) {
                return;
            }
            View view = qVar.f1886n;
            if (view == null || !view.isShown()) {
                qVar.dismiss();
            } else {
                qVar.f1881i.show();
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
            q qVar = q.this;
            ViewTreeObserver viewTreeObserver = qVar.f1888p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    qVar.f1888p = view.getViewTreeObserver();
                }
                qVar.f1888p.removeGlobalOnLayoutListener(qVar.f1882j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public q(int i10, int i11, Context context, View view, g gVar, boolean z10) {
        this.f1875b = context;
        this.f1876c = gVar;
        this.f1877e = z10;
        this.d = new MenuAdapter(gVar, LayoutInflater.from(context), z10, R.layout.abc_popup_menu_item_layout);
        this.f1879g = i10;
        this.f1880h = i11;
        Resources resources = context.getResources();
        this.f1878f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f1885m = view;
        this.f1881i = new MenuPopupWindow(context, i10, i11);
        gVar.b(this, context);
    }

    @Override // androidx.appcompat.view.menu.p
    public final boolean a() {
        return !this.f1889q && this.f1881i.a();
    }

    @Override // androidx.appcompat.view.menu.m
    public final void b(g gVar, boolean z10) {
        if (gVar != this.f1876c) {
            return;
        }
        dismiss();
        m.a aVar = this.f1887o;
        if (aVar != null) {
            aVar.b(gVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public final void c(boolean z10) {
        this.f1890r = false;
        MenuAdapter menuAdapter = this.d;
        if (menuAdapter != null) {
            menuAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.p
    public final void dismiss() {
        if (a()) {
            this.f1881i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public final void e(m.a aVar) {
        this.f1887o = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public final void h(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.p
    public final h0 i() {
        return this.f1881i.f2051c;
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean j(r rVar) {
        boolean z10;
        if (rVar.hasVisibleItems()) {
            l lVar = new l(this.f1879g, this.f1880h, this.f1875b, this.f1886n, rVar, this.f1877e);
            m.a aVar = this.f1887o;
            lVar.f1870i = aVar;
            k kVar = lVar.f1871j;
            if (kVar != null) {
                kVar.e(aVar);
            }
            boolean zV = k.v(rVar);
            lVar.f1869h = zV;
            k kVar2 = lVar.f1871j;
            if (kVar2 != null) {
                kVar2.p(zV);
            }
            lVar.f1872k = this.f1884l;
            this.f1884l = null;
            this.f1876c.c(false);
            MenuPopupWindow menuPopupWindow = this.f1881i;
            int width = menuPopupWindow.f2053f;
            int iM = menuPopupWindow.m();
            int i10 = this.t;
            View view = this.f1885m;
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            if ((Gravity.getAbsoluteGravity(i10, n4.n.d.d(view)) & 7) == 5) {
                width += this.f1885m.getWidth();
            }
            if (lVar.b()) {
                z10 = true;
            } else if (lVar.f1867f == null) {
                z10 = false;
            } else {
                lVar.d(width, iM, true, true);
                z10 = true;
            }
            if (z10) {
                m.a aVar2 = this.f1887o;
                if (aVar2 != null) {
                    aVar2.c(rVar);
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public final Parcelable k() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.k
    public final void m(g gVar) {
    }

    @Override // androidx.appcompat.view.menu.k
    public final void o(View view) {
        this.f1885m = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f1889q = true;
        this.f1876c.c(true);
        ViewTreeObserver viewTreeObserver = this.f1888p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f1888p = this.f1886n.getViewTreeObserver();
            }
            this.f1888p.removeGlobalOnLayoutListener(this.f1882j);
            this.f1888p = null;
        }
        this.f1886n.removeOnAttachStateChangeListener(this.f1883k);
        PopupWindow.OnDismissListener onDismissListener = this.f1884l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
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
        this.d.setForceShowIcon(z10);
    }

    @Override // androidx.appcompat.view.menu.k
    public final void q(int i10) {
        this.t = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public final void r(int i10) {
        this.f1881i.f2053f = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public final void s(PopupWindow.OnDismissListener onDismissListener) {
        this.f1884l = onDismissListener;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.p
    public final void show() {
        View view;
        boolean z10 = true;
        if (!a()) {
            if (this.f1889q || (view = this.f1885m) == null) {
                z10 = false;
            } else {
                this.f1886n = view;
                MenuPopupWindow menuPopupWindow = this.f1881i;
                menuPopupWindow.f2070y.setOnDismissListener(this);
                menuPopupWindow.f2063p = this;
                menuPopupWindow.x = true;
                androidx.appcompat.widget.i iVar = menuPopupWindow.f2070y;
                iVar.setFocusable(true);
                View view2 = this.f1886n;
                boolean z11 = this.f1888p == null;
                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                this.f1888p = viewTreeObserver;
                if (z11) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.f1882j);
                }
                view2.addOnAttachStateChangeListener(this.f1883k);
                menuPopupWindow.f2062o = view2;
                menuPopupWindow.f2059l = this.t;
                boolean z12 = this.f1890r;
                Context context = this.f1875b;
                MenuAdapter menuAdapter = this.d;
                if (!z12) {
                    this.f1891s = k.n(menuAdapter, context, this.f1878f);
                    this.f1890r = true;
                }
                menuPopupWindow.p(this.f1891s);
                iVar.setInputMethodMode(2);
                Rect rect = this.f1862a;
                menuPopupWindow.f2069w = rect != null ? new Rect(rect) : null;
                menuPopupWindow.show();
                h0 h0Var = menuPopupWindow.f2051c;
                h0Var.setOnKeyListener(this);
                if (this.f1892u) {
                    g gVar = this.f1876c;
                    if (gVar.f1817m != null) {
                        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) h0Var, false);
                        TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                        if (textView != null) {
                            textView.setText(gVar.f1817m);
                        }
                        frameLayout.setEnabled(false);
                        h0Var.addHeaderView(frameLayout, null, false);
                    }
                }
                menuPopupWindow.n(menuAdapter);
                menuPopupWindow.show();
            }
        }
        if (!z10) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public final void t(boolean z10) {
        this.f1892u = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public final void u(int i10) {
        this.f1881i.j(i10);
    }
}
