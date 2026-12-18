package alldocumentreader.office.viewer.filereader.pages.dialog;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public final class d implements DialogInterface.OnKeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f650a;

    public d(c cVar) {
        this.f650a = cVar;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return false;
        }
        c cVar = this.f650a;
        cVar.u0();
        c.a aVar = cVar.f648l0;
        if (aVar == null) {
            return true;
        }
        aVar.b();
        return true;
    }
}
