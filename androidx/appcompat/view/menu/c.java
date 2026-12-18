package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t3.h<i4.b, MenuItem> f1765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t3.h<i4.c, SubMenu> f1766c;

    public c(Context context) {
        this.f1764a = context;
    }

    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof i4.b)) {
            return menuItem;
        }
        i4.b bVar = (i4.b) menuItem;
        if (this.f1765b == null) {
            this.f1765b = new t3.h<>();
        }
        MenuItem orDefault = this.f1765b.getOrDefault(menuItem, null);
        if (orDefault != null) {
            return orDefault;
        }
        j jVar = new j(this.f1764a, bVar);
        this.f1765b.put(bVar, jVar);
        return jVar;
    }

    public final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof i4.c)) {
            return subMenu;
        }
        i4.c cVar = (i4.c) subMenu;
        if (this.f1766c == null) {
            this.f1766c = new t3.h<>();
        }
        SubMenu orDefault = this.f1766c.getOrDefault(cVar, null);
        if (orDefault != null) {
            return orDefault;
        }
        s sVar = new s(this.f1764a, cVar);
        this.f1766c.put(cVar, sVar);
        return sVar;
    }
}
