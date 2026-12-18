package com.my.target;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import com.my.target.common.menu.Menu;
import com.my.target.common.menu.MenuAction;
import com.my.target.common.menu.MenuFactory;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Menu.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<c.a> f9050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MenuFactory f9051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<MenuAction, c.a> f9052c;
    public Menu d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d.a f9053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference<Context> f9054f;

    public f(List<c.a> list, MenuFactory menuFactory) {
        this.f9050a = list;
        this.f9051b = menuFactory;
    }

    public static f a(List<c.a> list, MenuFactory menuFactory) {
        return new f(list, menuFactory);
    }

    public final void a() {
        Menu menu = this.d;
        if (menu == null) {
            return;
        }
        menu.dismiss();
        this.d = null;
        this.f9052c = null;
    }

    public void a(Context context) {
        if (this.f9050a.size() == 0) {
            return;
        }
        Menu menuCreateMenu = this.f9051b.createMenu();
        this.d = menuCreateMenu;
        this.f9054f = new WeakReference<>(context);
        if (this.f9052c == null) {
            this.f9052c = new HashMap();
        }
        for (c.a aVar : this.f9050a) {
            MenuAction menuAction = new MenuAction(aVar.f8835a, 0);
            menuCreateMenu.addAction(menuAction);
            this.f9052c.put(menuAction, aVar);
        }
        menuCreateMenu.addAction(new MenuAction("", 1));
        menuCreateMenu.setListener(this);
        menuCreateMenu.present(context);
    }

    public void a(d.a aVar) {
        this.f9053e = aVar;
    }

    public boolean b() {
        return this.d != null;
    }

    @Override // com.my.target.common.menu.Menu.Listener
    public void onActionClick(MenuAction menuAction) {
        d.a aVar;
        String str;
        if (menuAction.style == 1) {
            a();
            return;
        }
        WeakReference<Context> weakReference = this.f9054f;
        if (weakReference == null) {
            c9.a("AdChoicesOptionsController: there is no context, can't process action click");
            return;
        }
        Context context = weakReference.get();
        if (context == null) {
            c9.a("AdChoicesOptionsController: there is no context, can't process action click");
            return;
        }
        Map<MenuAction, c.a> map = this.f9052c;
        if (map == null) {
            str = "AdChoicesOptionsController: there are no associatedOptions, can't process action click";
        } else {
            c.a aVar2 = map.get(menuAction);
            if (aVar2 != null) {
                String str2 = aVar2.f8837c;
                if (!TextUtils.isEmpty(str2)) {
                    y8.c(str2, context);
                }
                if (aVar2.f8836b.equals("copy")) {
                    String str3 = aVar2.f8838e;
                    if (str3 != null) {
                        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("copied id", str3));
                    }
                    a();
                    return;
                }
                String str4 = aVar2.d;
                if (!TextUtils.isEmpty(str4)) {
                    y2.a(str4, context);
                }
                if (aVar2.f8839f && (aVar = this.f9053e) != null) {
                    aVar.a(context);
                }
                a();
                return;
            }
            str = "AdChoicesOptionsController: can't obtain option by menu action.";
        }
        c9.a(str);
    }
}
