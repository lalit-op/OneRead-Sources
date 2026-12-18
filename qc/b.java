package qc;

import android.content.Context;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends androidx.appcompat.view.menu.g {
    public b(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.view.menu.g, android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        androidx.appcompat.view.menu.i iVarA = a(i10, i11, i12, charSequence);
        d dVar = new d(this.f1806a, this, iVarA);
        iVarA.f1843o = dVar;
        dVar.setHeaderTitle(iVarA.f1833e);
        return dVar;
    }
}
