package b0;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.d0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class v extends b0.a implements ActionBarOverlayLayout.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f4653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f4654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionBarOverlayLayout f4655c;
    public ActionBarContainer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d0 f4656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActionBarContextView f4657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f4658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4659h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f4660i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f4661j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public w0.a.InterfaceC0213a f4662k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4663l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<b0.a.b> f4664m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4665n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4666o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4667p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4668q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4669r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4670s;
    public w0.g t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4671u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4672v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final a f4673w;
    public final b x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final c f4674y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final AccelerateInterpolator f4652z = new AccelerateInterpolator();
    public static final DecelerateInterpolator A = new DecelerateInterpolator();

    public class a extends n4.u {
        public a() {
        }

        @Override // n4.t
        public final void a() {
            View view;
            v vVar = v.this;
            if (vVar.f4667p && (view = vVar.f4658g) != null) {
                view.setTranslationY(0.0f);
                vVar.d.setTranslationY(0.0f);
            }
            vVar.d.setVisibility(8);
            vVar.d.setTransitioning(false);
            vVar.t = null;
            w0.a.InterfaceC0213a interfaceC0213a = vVar.f4662k;
            if (interfaceC0213a != null) {
                interfaceC0213a.b(vVar.f4661j);
                vVar.f4661j = null;
                vVar.f4662k = null;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = vVar.f4655c;
            if (actionBarOverlayLayout != null) {
                WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
                n4.n.g.c(actionBarOverlayLayout);
            }
        }
    }

    public class b extends n4.u {
        public b() {
        }

        @Override // n4.t
        public final void a() {
            v vVar = v.this;
            vVar.t = null;
            vVar.d.requestLayout();
        }
    }

    public class c implements n4.v {
        public c() {
        }
    }

    public class d extends w0.a implements androidx.appcompat.view.menu.g.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Context f4678c;
        public final androidx.appcompat.view.menu.g d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public w0.a.InterfaceC0213a f4679e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public WeakReference<View> f4680f;

        public d(Context context, j.d dVar) {
            this.f4678c = context;
            this.f4679e = dVar;
            androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
            gVar.f1816l = 1;
            this.d = gVar;
            gVar.f1809e = this;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public final boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            w0.a.InterfaceC0213a interfaceC0213a = this.f4679e;
            if (interfaceC0213a != null) {
                return interfaceC0213a.a(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public final void b(androidx.appcompat.view.menu.g gVar) {
            if (this.f4679e == null) {
                return;
            }
            i();
            androidx.appcompat.widget.c cVar = v.this.f4657f.d;
            if (cVar != null) {
                cVar.o();
            }
        }

        @Override // w0.a
        public final void c() {
            v vVar = v.this;
            if (vVar.f4660i != this) {
                return;
            }
            if (!vVar.f4668q) {
                this.f4679e.b(this);
            } else {
                vVar.f4661j = this;
                vVar.f4662k = this.f4679e;
            }
            this.f4679e = null;
            vVar.s(false);
            ActionBarContextView actionBarContextView = vVar.f4657f;
            if (actionBarContextView.f1908k == null) {
                actionBarContextView.removeAllViews();
                actionBarContextView.f1909l = null;
                actionBarContextView.f2215c = null;
            }
            vVar.f4656e.p().sendAccessibilityEvent(32);
            vVar.f4655c.setHideOnContentScrollEnabled(vVar.f4672v);
            vVar.f4660i = null;
        }

        @Override // w0.a
        public final View d() {
            WeakReference<View> weakReference = this.f4680f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // w0.a
        public final androidx.appcompat.view.menu.g e() {
            return this.d;
        }

        @Override // w0.a
        public final MenuInflater f() {
            return new w0.f(this.f4678c);
        }

        @Override // w0.a
        public final CharSequence g() {
            return v.this.f4657f.getSubtitle();
        }

        @Override // w0.a
        public final CharSequence h() {
            return v.this.f4657f.getTitle();
        }

        @Override // w0.a
        public final void i() {
            if (v.this.f4660i != this) {
                return;
            }
            androidx.appcompat.view.menu.g gVar = this.d;
            gVar.y();
            try {
                this.f4679e.d(this, gVar);
            } finally {
                gVar.x();
            }
        }

        @Override // w0.a
        public final boolean j() {
            return v.this.f4657f.f1915r;
        }

        @Override // w0.a
        public final void k(View view) {
            v.this.f4657f.setCustomView(view);
            this.f4680f = new WeakReference<>(view);
        }

        @Override // w0.a
        public final void l(int i10) {
            m(v.this.f4653a.getResources().getString(i10));
        }

        @Override // w0.a
        public final void m(CharSequence charSequence) {
            v.this.f4657f.setSubtitle(charSequence);
        }

        @Override // w0.a
        public final void n(int i10) {
            o(v.this.f4653a.getResources().getString(i10));
        }

        @Override // w0.a
        public final void o(CharSequence charSequence) {
            v.this.f4657f.setTitle(charSequence);
        }

        @Override // w0.a
        public final void p(boolean z10) {
            this.f17342b = z10;
            v.this.f4657f.setTitleOptional(z10);
        }
    }

    public v(Dialog dialog) {
        new ArrayList();
        this.f4664m = new ArrayList<>();
        this.f4666o = 0;
        this.f4667p = true;
        this.f4670s = true;
        this.f4673w = new a();
        this.x = new b();
        this.f4674y = new c();
        t(dialog.getWindow().getDecorView());
    }

    public v(boolean z10, Activity activity) {
        new ArrayList();
        this.f4664m = new ArrayList<>();
        this.f4666o = 0;
        this.f4667p = true;
        this.f4670s = true;
        this.f4673w = new a();
        this.x = new b();
        this.f4674y = new c();
        View decorView = activity.getWindow().getDecorView();
        t(decorView);
        if (z10) {
            return;
        }
        this.f4658g = decorView.findViewById(R.id.content);
    }

    @Override // b0.a
    public final boolean b() {
        d0 d0Var = this.f4656e;
        if (d0Var == null || !d0Var.j()) {
            return false;
        }
        this.f4656e.collapseActionView();
        return true;
    }

    @Override // b0.a
    public final void c(boolean z10) {
        if (z10 == this.f4663l) {
            return;
        }
        this.f4663l = z10;
        ArrayList<b0.a.b> arrayList = this.f4664m;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).a();
        }
    }

    @Override // b0.a
    public final int d() {
        return this.f4656e.q();
    }

    @Override // b0.a
    public final Context e() {
        if (this.f4654b == null) {
            TypedValue typedValue = new TypedValue();
            this.f4653a.getTheme().resolveAttribute(alldocumentreader.office.viewer.filereader.R.attr.actionBarWidgetTheme, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f4654b = new ContextThemeWrapper(this.f4653a, i10);
            } else {
                this.f4654b = this.f4653a;
            }
        }
        return this.f4654b;
    }

    @Override // b0.a
    public final void g() {
        u(this.f4653a.getResources().getBoolean(alldocumentreader.office.viewer.filereader.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // b0.a
    public final boolean i(int i10, KeyEvent keyEvent) {
        androidx.appcompat.view.menu.g gVar;
        d dVar = this.f4660i;
        if (dVar == null || (gVar = dVar.d) == null) {
            return false;
        }
        gVar.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return gVar.performShortcut(i10, keyEvent, 0);
    }

    @Override // b0.a
    public final void l(ColorDrawable colorDrawable) {
        this.d.setPrimaryBackground(colorDrawable);
    }

    @Override // b0.a
    public final void m(boolean z10) {
        if (this.f4659h) {
            return;
        }
        n(z10);
    }

    @Override // b0.a
    public final void n(boolean z10) {
        int i10 = z10 ? 4 : 0;
        int iQ = this.f4656e.q();
        this.f4659h = true;
        this.f4656e.k((i10 & 4) | ((-5) & iQ));
    }

    @Override // b0.a
    public final void o(boolean z10) {
        w0.g gVar;
        this.f4671u = z10;
        if (z10 || (gVar = this.t) == null) {
            return;
        }
        gVar.a();
    }

    @Override // b0.a
    public final void p(CharSequence charSequence) {
        this.f4656e.setWindowTitle(charSequence);
    }

    @Override // b0.a
    public final void q() {
    }

    @Override // b0.a
    public final w0.a r(j.d dVar) {
        d dVar2 = this.f4660i;
        if (dVar2 != null) {
            dVar2.c();
        }
        this.f4655c.setHideOnContentScrollEnabled(false);
        ActionBarContextView actionBarContextView = this.f4657f;
        actionBarContextView.removeAllViews();
        actionBarContextView.f1909l = null;
        actionBarContextView.f2215c = null;
        d dVar3 = new d(this.f4657f.getContext(), dVar);
        androidx.appcompat.view.menu.g gVar = dVar3.d;
        gVar.y();
        try {
            boolean zC = dVar3.f4679e.c(dVar3, gVar);
            gVar.x();
            if (!zC) {
                return null;
            }
            this.f4660i = dVar3;
            dVar3.i();
            this.f4657f.f(dVar3);
            s(true);
            this.f4657f.sendAccessibilityEvent(32);
            return dVar3;
        } catch (Throwable th2) {
            gVar.x();
            throw th2;
        }
    }

    public final void s(boolean z10) {
        n4.s sVarO;
        n4.s sVarE;
        if (z10) {
            if (!this.f4669r) {
                this.f4669r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f4655c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                v(false);
            }
        } else if (this.f4669r) {
            this.f4669r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f4655c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            v(false);
        }
        ActionBarContainer actionBarContainer = this.d;
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        if (!n4.n.f.c(actionBarContainer)) {
            if (z10) {
                this.f4656e.setVisibility(4);
                this.f4657f.setVisibility(0);
                return;
            } else {
                this.f4656e.setVisibility(0);
                this.f4657f.setVisibility(8);
                return;
            }
        }
        if (z10) {
            sVarE = this.f4656e.o(4, 100L);
            sVarO = this.f4657f.e(0, 200L);
        } else {
            sVarO = this.f4656e.o(0, 200L);
            sVarE = this.f4657f.e(8, 100L);
        }
        w0.g gVar = new w0.g();
        ArrayList<n4.s> arrayList = gVar.f17388a;
        arrayList.add(sVarE);
        View view = sVarE.f14751a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = sVarO.f14751a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(sVarO);
        gVar.b();
    }

    public final void t(View view) {
        d0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(alldocumentreader.office.viewer.filereader.R.id.decor_content_parent);
        this.f4655c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(alldocumentreader.office.viewer.filereader.R.id.action_bar);
        if (callbackFindViewById instanceof d0) {
            wrapper = (d0) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f4656e = wrapper;
        this.f4657f = (ActionBarContextView) view.findViewById(alldocumentreader.office.viewer.filereader.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(alldocumentreader.office.viewer.filereader.R.id.action_bar_container);
        this.d = actionBarContainer;
        d0 d0Var = this.f4656e;
        if (d0Var == null || this.f4657f == null || actionBarContainer == null) {
            throw new IllegalStateException(v.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        this.f4653a = d0Var.getContext();
        if ((this.f4656e.q() & 4) != 0) {
            this.f4659h = true;
        }
        Context context = this.f4653a;
        if (context.getApplicationInfo().targetSdkVersion < 14) {
        }
        this.f4656e.i();
        u(context.getResources().getBoolean(alldocumentreader.office.viewer.filereader.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f4653a.obtainStyledAttributes(null, a0.b.f87a, alldocumentreader.office.viewer.filereader.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f4655c;
            if (!actionBarOverlayLayout2.f1924h) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f4672v = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            n4.n.h.s(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void u(boolean z10) {
        this.f4665n = z10;
        if (z10) {
            this.d.setTabContainer(null);
            this.f4656e.l();
        } else {
            this.f4656e.l();
            this.d.setTabContainer(null);
        }
        this.f4656e.n();
        d0 d0Var = this.f4656e;
        boolean z11 = this.f4665n;
        d0Var.t(false);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f4655c;
        boolean z12 = this.f4665n;
        actionBarOverlayLayout.setHasNonEmbeddedTabs(false);
    }

    public final void v(boolean z10) {
        boolean z11 = this.f4669r || !this.f4668q;
        View view = this.f4658g;
        c cVar = this.f4674y;
        if (!z11) {
            if (this.f4670s) {
                this.f4670s = false;
                w0.g gVar = this.t;
                if (gVar != null) {
                    gVar.a();
                }
                int i10 = this.f4666o;
                a aVar = this.f4673w;
                if (i10 != 0 || (!this.f4671u && !z10)) {
                    aVar.a();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                w0.g gVar2 = new w0.g();
                float f10 = -this.d.getHeight();
                if (z10) {
                    int[] iArr = {0, 0};
                    this.d.getLocationInWindow(iArr);
                    f10 -= iArr[1];
                }
                n4.s sVarA = n4.n.a(this.d);
                sVarA.e(f10);
                View view2 = sVarA.f14751a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(cVar != null ? new n4.r(cVar, view2) : null);
                }
                boolean z12 = gVar2.f17391e;
                ArrayList<n4.s> arrayList = gVar2.f17388a;
                if (!z12) {
                    arrayList.add(sVarA);
                }
                if (this.f4667p && view != null) {
                    n4.s sVarA2 = n4.n.a(view);
                    sVarA2.e(f10);
                    if (!gVar2.f17391e) {
                        arrayList.add(sVarA2);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = f4652z;
                boolean z13 = gVar2.f17391e;
                if (!z13) {
                    gVar2.f17390c = accelerateInterpolator;
                }
                if (!z13) {
                    gVar2.f17389b = 250L;
                }
                if (!z13) {
                    gVar2.d = aVar;
                }
                this.t = gVar2;
                gVar2.b();
                return;
            }
            return;
        }
        if (this.f4670s) {
            return;
        }
        this.f4670s = true;
        w0.g gVar3 = this.t;
        if (gVar3 != null) {
            gVar3.a();
        }
        this.d.setVisibility(0);
        int i11 = this.f4666o;
        b bVar = this.x;
        if (i11 == 0 && (this.f4671u || z10)) {
            this.d.setTranslationY(0.0f);
            float f11 = -this.d.getHeight();
            if (z10) {
                int[] iArr2 = {0, 0};
                this.d.getLocationInWindow(iArr2);
                f11 -= iArr2[1];
            }
            this.d.setTranslationY(f11);
            w0.g gVar4 = new w0.g();
            n4.s sVarA3 = n4.n.a(this.d);
            sVarA3.e(0.0f);
            View view3 = sVarA3.f14751a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(cVar != null ? new n4.r(cVar, view3) : null);
            }
            boolean z14 = gVar4.f17391e;
            ArrayList<n4.s> arrayList2 = gVar4.f17388a;
            if (!z14) {
                arrayList2.add(sVarA3);
            }
            if (this.f4667p && view != null) {
                view.setTranslationY(f11);
                n4.s sVarA4 = n4.n.a(view);
                sVarA4.e(0.0f);
                if (!gVar4.f17391e) {
                    arrayList2.add(sVarA4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = A;
            boolean z15 = gVar4.f17391e;
            if (!z15) {
                gVar4.f17390c = decelerateInterpolator;
            }
            if (!z15) {
                gVar4.f17389b = 250L;
            }
            if (!z15) {
                gVar4.d = bVar;
            }
            this.t = gVar4;
            gVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.f4667p && view != null) {
                view.setTranslationY(0.0f);
            }
            bVar.a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f4655c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            n4.n.g.c(actionBarOverlayLayout);
        }
    }
}
