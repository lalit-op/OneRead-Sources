package com.my.target;

import android.content.Context;
import com.my.target.common.menu.Menu;
import com.my.target.common.menu.MenuAction;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Menu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<MenuAction> f9012a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference<Menu.Listener> f9013b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference<g> f9014c;

    @Override // com.my.target.common.menu.Menu
    public void addAction(MenuAction menuAction) {
        this.f9012a.add(menuAction);
    }

    @Override // com.my.target.common.menu.Menu
    public void dismiss() {
        String str;
        WeakReference<g> weakReference = this.f9014c;
        if (weakReference == null) {
            str = "AdChoicesOptionMenu: can't dismiss not existing view";
        } else {
            g gVar = weakReference.get();
            if (gVar != null) {
                gVar.a();
                return;
            }
            str = "AdChoicesOptionMenu: can't dismiss not existing or garbage-collected view";
        }
        c9.a(str);
    }

    @Override // com.my.target.common.menu.Menu
    public void present(Context context) {
        if (this.f9012a.isEmpty()) {
            c9.a("AdChoicesOptionMenu: there are no actions, can't present.");
        } else {
            if (this.f9013b == null) {
                c9.a("AdChoicesOptionMenu: there is no listener, can't present");
                return;
            }
            g gVar = new g(context, this.f9012a, this.f9013b);
            this.f9014c = new WeakReference<>(gVar);
            gVar.b();
        }
    }

    @Override // com.my.target.common.menu.Menu
    public void setListener(Menu.Listener listener) {
        this.f9013b = new WeakReference<>(listener);
    }
}
