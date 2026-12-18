package androidx.appcompat.view.menu;

import android.view.MenuItem;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.C0014d f1795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MenuItem f1796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f1797c;
    public final /* synthetic */ d.c d;

    public e(d.c cVar, d.C0014d c0014d, i iVar, g gVar) {
        this.d = cVar;
        this.f1795a = c0014d;
        this.f1796b = iVar;
        this.f1797c = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d.C0014d c0014d = this.f1795a;
        if (c0014d != null) {
            d.c cVar = this.d;
            d.this.A = true;
            c0014d.f1793b.c(false);
            d.this.A = false;
        }
        MenuItem menuItem = this.f1796b;
        if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
            this.f1797c.q(menuItem, null, 4);
        }
    }
}
