package androidx.appcompat.view.menu;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.view.LayoutInflater;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f1757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f1758c;
    public final LayoutInflater d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m.a f1759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1760f = R.layout.abc_action_menu_layout;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1761g = R.layout.abc_action_menu_item_layout;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n f1762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1763i;

    public b(Context context) {
        this.f1756a = context;
        this.d = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.m
    public final void e(m.a aVar) {
        this.f1759e = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean f(i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public final int getId() {
        return this.f1763i;
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean l(i iVar) {
        return false;
    }
}
