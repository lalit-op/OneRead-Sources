package b0;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.c1;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class s extends b0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c1 f4632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f4634c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<b0.a.b> f4636f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f4637g = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            s sVar = s.this;
            Menu menuS = sVar.s();
            androidx.appcompat.view.menu.g gVar = menuS instanceof androidx.appcompat.view.menu.g ? (androidx.appcompat.view.menu.g) menuS : null;
            if (gVar != null) {
                gVar.y();
            }
            try {
                menuS.clear();
                e eVar = sVar.f4634c;
                if (!eVar.onCreatePanelMenu(0, menuS) || !eVar.onPreparePanel(0, null, menuS)) {
                    menuS.clear();
                }
            } finally {
                if (gVar != null) {
                    gVar.x();
                }
            }
        }
    }

    public class b implements Toolbar.f {
        public b() {
        }
    }

    public final class c implements androidx.appcompat.view.menu.m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4640a;

        public c() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public final void b(androidx.appcompat.view.menu.g gVar, boolean z10) {
            if (this.f4640a) {
                return;
            }
            this.f4640a = true;
            s sVar = s.this;
            sVar.f4632a.h();
            e eVar = sVar.f4634c;
            if (eVar != null) {
                eVar.onPanelClosed(108, gVar);
            }
            this.f4640a = false;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public final boolean c(androidx.appcompat.view.menu.g gVar) {
            e eVar = s.this.f4634c;
            if (eVar == null) {
                return false;
            }
            eVar.onMenuOpened(108, gVar);
            return true;
        }
    }

    public final class d implements androidx.appcompat.view.menu.g.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public final boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public final void b(androidx.appcompat.view.menu.g gVar) {
            s sVar = s.this;
            if (sVar.f4634c != null) {
                boolean zA = sVar.f4632a.a();
                e eVar = sVar.f4634c;
                if (zA) {
                    eVar.onPanelClosed(108, gVar);
                } else if (eVar.onPreparePanel(0, null, gVar)) {
                    eVar.onMenuOpened(108, gVar);
                }
            }
        }
    }

    public class e extends w0.h {
        public e(j.e eVar) {
            super(eVar);
        }

        @Override // w0.h, android.view.Window.Callback
        public final View onCreatePanelView(int i10) {
            return i10 == 0 ? new View(s.this.f4632a.getContext()) : super.onCreatePanelView(i10);
        }

        @Override // w0.h, android.view.Window.Callback
        public final boolean onPreparePanel(int i10, View view, Menu menu) {
            boolean zOnPreparePanel = super.onPreparePanel(i10, view, menu);
            if (zOnPreparePanel) {
                s sVar = s.this;
                if (!sVar.f4633b) {
                    sVar.f4632a.f2263m = true;
                    sVar.f4633b = true;
                }
            }
            return zOnPreparePanel;
        }
    }

    public s(Toolbar toolbar, CharSequence charSequence, j.e eVar) {
        b bVar = new b();
        c1 c1Var = new c1(toolbar, false);
        this.f4632a = c1Var;
        e eVar2 = new e(eVar);
        this.f4634c = eVar2;
        c1Var.f2262l = eVar2;
        toolbar.setOnMenuItemClickListener(bVar);
        c1Var.setWindowTitle(charSequence);
    }

    @Override // b0.a
    public final boolean a() {
        return this.f4632a.f();
    }

    @Override // b0.a
    public final boolean b() {
        c1 c1Var = this.f4632a;
        if (!c1Var.j()) {
            return false;
        }
        c1Var.collapseActionView();
        return true;
    }

    @Override // b0.a
    public final void c(boolean z10) {
        if (z10 == this.f4635e) {
            return;
        }
        this.f4635e = z10;
        ArrayList<b0.a.b> arrayList = this.f4636f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).a();
        }
    }

    @Override // b0.a
    public final int d() {
        return this.f4632a.f2253b;
    }

    @Override // b0.a
    public final Context e() {
        return this.f4632a.getContext();
    }

    @Override // b0.a
    public final boolean f() {
        c1 c1Var = this.f4632a;
        Toolbar toolbar = c1Var.f2252a;
        a aVar = this.f4637g;
        toolbar.removeCallbacks(aVar);
        Toolbar toolbar2 = c1Var.f2252a;
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        n4.n.c.m(toolbar2, aVar);
        return true;
    }

    @Override // b0.a
    public final void g() {
    }

    @Override // b0.a
    public final void h() {
        this.f4632a.f2252a.removeCallbacks(this.f4637g);
    }

    @Override // b0.a
    public final boolean i(int i10, KeyEvent keyEvent) {
        Menu menuS = s();
        if (menuS == null) {
            return false;
        }
        menuS.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuS.performShortcut(i10, keyEvent, 0);
    }

    @Override // b0.a
    public final boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            k();
        }
        return true;
    }

    @Override // b0.a
    public final boolean k() {
        return this.f4632a.g();
    }

    @Override // b0.a
    public final void l(ColorDrawable colorDrawable) {
        c1 c1Var = this.f4632a;
        c1Var.getClass();
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        n4.n.c.q(c1Var.f2252a, colorDrawable);
    }

    @Override // b0.a
    public final void m(boolean z10) {
    }

    @Override // b0.a
    public final void n(boolean z10) {
        c1 c1Var = this.f4632a;
        c1Var.k((c1Var.f2253b & (-5)) | 4);
    }

    @Override // b0.a
    public final void o(boolean z10) {
    }

    @Override // b0.a
    public final void p(CharSequence charSequence) {
        this.f4632a.setWindowTitle(charSequence);
    }

    @Override // b0.a
    public final void q() {
        this.f4632a.setVisibility(0);
    }

    public final Menu s() {
        boolean z10 = this.d;
        c1 c1Var = this.f4632a;
        if (!z10) {
            c cVar = new c();
            d dVar = new d();
            Toolbar toolbar = c1Var.f2252a;
            toolbar.L = cVar;
            toolbar.M = dVar;
            ActionMenuView actionMenuView = toolbar.f2179a;
            if (actionMenuView != null) {
                actionMenuView.f1948u = cVar;
                actionMenuView.f1949v = dVar;
            }
            this.d = true;
        }
        return c1Var.f2252a.getMenu();
    }
}
