package w0;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.o;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w0.a f17353b;

    public static class a implements w0.a.InterfaceC0213a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ActionMode.Callback f17354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f17355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<e> f17356c = new ArrayList<>();
        public final t3.h<Menu, Menu> d = new t3.h<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f17355b = context;
            this.f17354a = callback;
        }

        @Override // w0.a.InterfaceC0213a
        public final boolean a(w0.a aVar, MenuItem menuItem) {
            return this.f17354a.onActionItemClicked(e(aVar), new j(this.f17355b, (i4.b) menuItem));
        }

        @Override // w0.a.InterfaceC0213a
        public final void b(w0.a aVar) {
            this.f17354a.onDestroyActionMode(e(aVar));
        }

        @Override // w0.a.InterfaceC0213a
        public final boolean c(w0.a aVar, androidx.appcompat.view.menu.g gVar) {
            e eVarE = e(aVar);
            t3.h<Menu, Menu> hVar = this.d;
            Menu orDefault = hVar.getOrDefault(gVar, null);
            if (orDefault == null) {
                orDefault = new o(this.f17355b, gVar);
                hVar.put(gVar, orDefault);
            }
            return this.f17354a.onCreateActionMode(eVarE, orDefault);
        }

        @Override // w0.a.InterfaceC0213a
        public final boolean d(w0.a aVar, androidx.appcompat.view.menu.g gVar) {
            e eVarE = e(aVar);
            t3.h<Menu, Menu> hVar = this.d;
            Menu orDefault = hVar.getOrDefault(gVar, null);
            if (orDefault == null) {
                orDefault = new o(this.f17355b, gVar);
                hVar.put(gVar, orDefault);
            }
            return this.f17354a.onPrepareActionMode(eVarE, orDefault);
        }

        public final e e(w0.a aVar) {
            ArrayList<e> arrayList = this.f17356c;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                e eVar = arrayList.get(i10);
                if (eVar != null && eVar.f17353b == aVar) {
                    return eVar;
                }
            }
            e eVar2 = new e(this.f17355b, aVar);
            arrayList.add(eVar2);
            return eVar2;
        }
    }

    public e(Context context, w0.a aVar) {
        this.f17352a = context;
        this.f17353b = aVar;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f17353b.c();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f17353b.d();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new o(this.f17352a, this.f17353b.e());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f17353b.f();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f17353b.g();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f17353b.f17341a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f17353b.h();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f17353b.f17342b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f17353b.i();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f17353b.j();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f17353b.k(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i10) {
        this.f17353b.l(i10);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f17353b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f17353b.f17341a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i10) {
        this.f17353b.n(i10);
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f17353b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z10) {
        this.f17353b.p(z10);
    }
}
