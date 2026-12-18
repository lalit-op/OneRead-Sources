package androidx.appcompat.widget.wps.system;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public final class m implements DialogInterface.OnKeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f2835a;

    public m(p pVar) {
        this.f2835a = pVar;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return false;
        }
        dialogInterface.dismiss();
        p pVar = this.f2835a;
        pVar.f2845b = true;
        k kVar = pVar.f2850h;
        if (kVar != null) {
            kVar.abortReader();
            pVar.f2850h.dispose();
        }
        pVar.q().onBackPressed();
        return true;
    }
}
