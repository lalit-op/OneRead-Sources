package androidx.appcompat.widget;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class b1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.view.menu.a f2227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f2228b;

    public b1(c1 c1Var) {
        this.f2228b = c1Var;
        this.f2227a = new androidx.appcompat.view.menu.a(c1Var.f2252a.getContext(), c1Var.f2259i);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        c1 c1Var = this.f2228b;
        Window.Callback callback = c1Var.f2262l;
        if (callback == null || !c1Var.f2263m) {
            return;
        }
        callback.onMenuItemSelected(0, this.f2227a);
    }
}
