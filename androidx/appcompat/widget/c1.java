package androidx.appcompat.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.widget.Toolbar.d;

/* JADX INFO: loaded from: classes.dex */
public final class c1 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Toolbar f2252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ScrollingTabContainerView f2254c;
    public View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f2255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f2256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f2257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2258h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f2259i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f2260j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f2261k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Window.Callback f2262l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2263m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c f2264n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2265o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f2266p;

    public class a extends n4.u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2267a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f2268b;

        public a(int i10) {
            this.f2268b = i10;
        }

        @Override // n4.t
        public final void a() {
            if (this.f2267a) {
                return;
            }
            c1.this.f2252a.setVisibility(this.f2268b);
        }

        @Override // n4.u, n4.t
        public final void b(View view) {
            this.f2267a = true;
        }

        @Override // n4.u, n4.t
        public final void c() {
            c1.this.f2252a.setVisibility(0);
        }
    }

    public c1(Toolbar toolbar, boolean z10) {
        Drawable drawable;
        this.f2265o = 0;
        this.f2252a = toolbar;
        this.f2259i = toolbar.getTitle();
        this.f2260j = toolbar.getSubtitle();
        this.f2258h = this.f2259i != null;
        this.f2257g = toolbar.getNavigationIcon();
        a1 a1VarM = a1.m(toolbar.getContext(), null, a0.b.f87a, R.attr.actionBarStyle);
        int i10 = 15;
        this.f2266p = a1VarM.e(15);
        if (z10) {
            CharSequence charSequenceK = a1VarM.k(27);
            if (!TextUtils.isEmpty(charSequenceK)) {
                this.f2258h = true;
                this.f2259i = charSequenceK;
                if ((this.f2253b & 8) != 0) {
                    toolbar.setTitle(charSequenceK);
                }
            }
            CharSequence charSequenceK2 = a1VarM.k(25);
            if (!TextUtils.isEmpty(charSequenceK2)) {
                this.f2260j = charSequenceK2;
                if ((this.f2253b & 8) != 0) {
                    toolbar.setSubtitle(charSequenceK2);
                }
            }
            Drawable drawableE = a1VarM.e(20);
            if (drawableE != null) {
                this.f2256f = drawableE;
                u();
            }
            Drawable drawableE2 = a1VarM.e(17);
            if (drawableE2 != null) {
                setIcon(drawableE2);
            }
            if (this.f2257g == null && (drawable = this.f2266p) != null) {
                this.f2257g = drawable;
                toolbar.setNavigationIcon((this.f2253b & 4) == 0 ? null : drawable);
            }
            k(a1VarM.h(10, 0));
            int i11 = a1VarM.i(9, 0);
            if (i11 != 0) {
                View viewInflate = LayoutInflater.from(toolbar.getContext()).inflate(i11, (ViewGroup) toolbar, false);
                View view = this.d;
                if (view != null && (this.f2253b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.d = viewInflate;
                if (viewInflate != null && (this.f2253b & 16) != 0) {
                    toolbar.addView(viewInflate);
                }
                k(this.f2253b | 16);
            }
            int layoutDimension = a1VarM.f2224b.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int iC = a1VarM.c(7, -1);
            int iC2 = a1VarM.c(3, -1);
            if (iC >= 0 || iC2 >= 0) {
                int iMax = Math.max(iC, 0);
                int iMax2 = Math.max(iC2, 0);
                if (toolbar.t == null) {
                    toolbar.t = new o0();
                }
                toolbar.t.a(iMax, iMax2);
            }
            int i12 = a1VarM.i(28, 0);
            if (i12 != 0) {
                Context context = toolbar.getContext();
                toolbar.f2189l = i12;
                AppCompatTextView appCompatTextView = toolbar.f2180b;
                if (appCompatTextView != null) {
                    appCompatTextView.setTextAppearance(context, i12);
                }
            }
            int i13 = a1VarM.i(26, 0);
            if (i13 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.f2190m = i13;
                AppCompatTextView appCompatTextView2 = toolbar.f2181c;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTextAppearance(context2, i13);
                }
            }
            int i14 = a1VarM.i(22, 0);
            if (i14 != 0) {
                toolbar.setPopupTheme(i14);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f2266p = toolbar.getNavigationIcon();
            } else {
                i10 = 11;
            }
            this.f2253b = i10;
        }
        a1VarM.n();
        if (R.string.abc_action_bar_up_description != this.f2265o) {
            this.f2265o = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i15 = this.f2265o;
                String string = i15 != 0 ? getContext().getString(i15) : null;
                this.f2261k = string;
                if ((this.f2253b & 4) != 0) {
                    if (TextUtils.isEmpty(string)) {
                        toolbar.setNavigationContentDescription(this.f2265o);
                    } else {
                        toolbar.setNavigationContentDescription(this.f2261k);
                    }
                }
            }
        }
        this.f2261k = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new b1(this));
    }

    @Override // androidx.appcompat.widget.d0
    public final boolean a() {
        ActionMenuView actionMenuView = this.f2252a.f2179a;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.t;
        return cVar != null && cVar.m();
    }

    @Override // androidx.appcompat.widget.d0
    public final void b() {
        this.f2263m = true;
    }

    @Override // androidx.appcompat.widget.d0
    public final boolean c() {
        ActionMenuView actionMenuView;
        Toolbar toolbar = this.f2252a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f2179a) != null && actionMenuView.f1947s;
    }

    @Override // androidx.appcompat.widget.d0
    public final void collapseActionView() {
        Toolbar.d dVar = this.f2252a.K;
        androidx.appcompat.view.menu.i iVar = dVar == null ? null : dVar.f2206b;
        if (iVar != null) {
            iVar.collapseActionView();
        }
    }

    @Override // androidx.appcompat.widget.d0
    public final void d(androidx.appcompat.view.menu.g gVar, b0.j.c cVar) {
        c cVar2 = this.f2264n;
        Toolbar toolbar = this.f2252a;
        if (cVar2 == null) {
            c cVar3 = new c(toolbar.getContext());
            this.f2264n = cVar3;
            cVar3.f1763i = R.id.action_menu_presenter;
        }
        c cVar4 = this.f2264n;
        cVar4.f1759e = cVar;
        if (gVar == null && toolbar.f2179a == null) {
            return;
        }
        toolbar.e();
        androidx.appcompat.view.menu.g gVar2 = toolbar.f2179a.f1944p;
        if (gVar2 == gVar) {
            return;
        }
        if (gVar2 != null) {
            gVar2.r(toolbar.J);
            gVar2.r(toolbar.K);
        }
        if (toolbar.K == null) {
            toolbar.K = toolbar.new d();
        }
        cVar4.f2237r = true;
        if (gVar != null) {
            gVar.b(cVar4, toolbar.f2187j);
            gVar.b(toolbar.K, toolbar.f2187j);
        } else {
            cVar4.g(toolbar.f2187j, null);
            toolbar.K.g(toolbar.f2187j, null);
            cVar4.c(true);
            toolbar.K.c(true);
        }
        toolbar.f2179a.setPopupTheme(toolbar.f2188k);
        toolbar.f2179a.setPresenter(cVar4);
        toolbar.J = cVar4;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001e  */
    @Override // androidx.appcompat.widget.d0
    public final boolean e() {
        boolean z10;
        ActionMenuView actionMenuView = this.f2252a.f2179a;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.t;
        if (cVar == null) {
            z10 = false;
        } else {
            if (cVar.f2240v != null || cVar.m()) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // androidx.appcompat.widget.d0
    public final boolean f() {
        ActionMenuView actionMenuView = this.f2252a.f2179a;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.t;
        return cVar != null && cVar.i();
    }

    @Override // androidx.appcompat.widget.d0
    public final boolean g() {
        ActionMenuView actionMenuView = this.f2252a.f2179a;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.t;
        return cVar != null && cVar.o();
    }

    @Override // androidx.appcompat.widget.d0
    public final Context getContext() {
        return this.f2252a.getContext();
    }

    @Override // androidx.appcompat.widget.d0
    public final CharSequence getTitle() {
        return this.f2252a.getTitle();
    }

    @Override // androidx.appcompat.widget.d0
    public final void h() {
        c cVar;
        ActionMenuView actionMenuView = this.f2252a.f2179a;
        if (actionMenuView == null || (cVar = actionMenuView.t) == null) {
            return;
        }
        cVar.i();
        c.a aVar = cVar.f2239u;
        if (aVar == null || !aVar.b()) {
            return;
        }
        aVar.f1871j.dismiss();
    }

    @Override // androidx.appcompat.widget.d0
    public final void i() {
    }

    @Override // androidx.appcompat.widget.d0
    public final boolean j() {
        Toolbar.d dVar = this.f2252a.K;
        return (dVar == null || dVar.f2206b == null) ? false : true;
    }

    @Override // androidx.appcompat.widget.d0
    public final void k(int i10) {
        View view;
        Drawable drawable;
        int i11 = this.f2253b ^ i10;
        this.f2253b = i10;
        if (i11 != 0) {
            int i12 = i11 & 4;
            CharSequence charSequence = null;
            Toolbar toolbar = this.f2252a;
            if (i12 != 0) {
                if ((i10 & 4) != 0 && (i10 & 4) != 0) {
                    if (TextUtils.isEmpty(this.f2261k)) {
                        toolbar.setNavigationContentDescription(this.f2265o);
                    } else {
                        toolbar.setNavigationContentDescription(this.f2261k);
                    }
                }
                if ((this.f2253b & 4) != 0) {
                    drawable = this.f2257g;
                    if (drawable == null) {
                        drawable = this.f2266p;
                    }
                } else {
                    drawable = null;
                }
                toolbar.setNavigationIcon(drawable);
            }
            if ((i11 & 3) != 0) {
                u();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    toolbar.setTitle(this.f2259i);
                    charSequence = this.f2260j;
                } else {
                    toolbar.setTitle((CharSequence) null);
                }
                toolbar.setSubtitle(charSequence);
            }
            if ((i11 & 16) == 0 || (view = this.d) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.d0
    public final void l() {
        ScrollingTabContainerView scrollingTabContainerView = this.f2254c;
        if (scrollingTabContainerView != null) {
            ViewParent parent = scrollingTabContainerView.getParent();
            Toolbar toolbar = this.f2252a;
            if (parent == toolbar) {
                toolbar.removeView(this.f2254c);
            }
        }
        this.f2254c = null;
    }

    @Override // androidx.appcompat.widget.d0
    public final void m(int i10) {
        this.f2256f = i10 != 0 ? s0.a.c(getContext(), i10) : null;
        u();
    }

    @Override // androidx.appcompat.widget.d0
    public final void n() {
    }

    @Override // androidx.appcompat.widget.d0
    public final n4.s o(int i10, long j10) {
        n4.s sVarA = n4.n.a(this.f2252a);
        sVarA.a(i10 == 0 ? 1.0f : 0.0f);
        sVarA.c(j10);
        sVarA.d(new a(i10));
        return sVarA;
    }

    @Override // androidx.appcompat.widget.d0
    public final Toolbar p() {
        return this.f2252a;
    }

    @Override // androidx.appcompat.widget.d0
    public final int q() {
        return this.f2253b;
    }

    @Override // androidx.appcompat.widget.d0
    public final void r() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.d0
    public final void s() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.d0
    public final void setIcon(int i10) {
        setIcon(i10 != 0 ? s0.a.c(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.d0
    public final void setIcon(Drawable drawable) {
        this.f2255e = drawable;
        u();
    }

    @Override // androidx.appcompat.widget.d0
    public final void setVisibility(int i10) {
        this.f2252a.setVisibility(i10);
    }

    @Override // androidx.appcompat.widget.d0
    public final void setWindowCallback(Window.Callback callback) {
        this.f2262l = callback;
    }

    @Override // androidx.appcompat.widget.d0
    public final void setWindowTitle(CharSequence charSequence) {
        if (this.f2258h) {
            return;
        }
        this.f2259i = charSequence;
        if ((this.f2253b & 8) != 0) {
            this.f2252a.setTitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.d0
    public final void t(boolean z10) {
        this.f2252a.setCollapsible(z10);
    }

    public final void u() {
        Drawable drawable;
        int i10 = this.f2253b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f2256f) == null) {
            drawable = this.f2255e;
        }
        this.f2252a.setLogo(drawable);
    }
}
