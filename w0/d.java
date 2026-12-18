package w0;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a implements androidx.appcompat.view.menu.g.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f17347c;
    public final ActionBarContextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a.InterfaceC0213a f17348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference<View> f17349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.appcompat.view.menu.g f17351h;

    public d(Context context, ActionBarContextView actionBarContextView, a.InterfaceC0213a interfaceC0213a) {
        this.f17347c = context;
        this.d = actionBarContextView;
        this.f17348e = interfaceC0213a;
        androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(actionBarContextView.getContext());
        gVar.f1816l = 1;
        this.f17351h = gVar;
        gVar.f1809e = this;
    }

    @Override // androidx.appcompat.view.menu.g.a
    public final boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        return this.f17348e.a(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.g.a
    public final void b(androidx.appcompat.view.menu.g gVar) {
        i();
        androidx.appcompat.widget.c cVar = this.d.d;
        if (cVar != null) {
            cVar.o();
        }
    }

    @Override // w0.a
    public final void c() {
        if (this.f17350g) {
            return;
        }
        this.f17350g = true;
        this.d.sendAccessibilityEvent(32);
        this.f17348e.b(this);
    }

    @Override // w0.a
    public final View d() {
        WeakReference<View> weakReference = this.f17349f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // w0.a
    public final androidx.appcompat.view.menu.g e() {
        return this.f17351h;
    }

    @Override // w0.a
    public final MenuInflater f() {
        return new f(this.d.getContext());
    }

    @Override // w0.a
    public final CharSequence g() {
        return this.d.getSubtitle();
    }

    @Override // w0.a
    public final CharSequence h() {
        return this.d.getTitle();
    }

    @Override // w0.a
    public final void i() {
        this.f17348e.d(this, this.f17351h);
    }

    @Override // w0.a
    public final boolean j() {
        return this.d.f1915r;
    }

    @Override // w0.a
    public final void k(View view) {
        this.d.setCustomView(view);
        this.f17349f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // w0.a
    public final void l(int i10) {
        m(this.f17347c.getString(i10));
    }

    @Override // w0.a
    public final void m(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // w0.a
    public final void n(int i10) {
        o(this.f17347c.getString(i10));
    }

    @Override // w0.a
    public final void o(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // w0.a
    public final void p(boolean z10) {
        this.f17342b = z10;
        this.d.setTitleOptional(z10);
    }
}
