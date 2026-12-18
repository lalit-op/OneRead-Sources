package s;

import alldocumentreader.office.viewer.filereader.viewer.dialog.LoadingDialog;
import android.content.DialogInterface;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public final class g implements DialogInterface.OnKeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LoadingDialog f15919a;

    public g(LoadingDialog loadingDialog) {
        this.f15919a = loadingDialog;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return false;
        }
        LoadingDialog.a aVar = this.f15919a.f1226o0;
        if (aVar == null) {
            return true;
        }
        aVar.b();
        return true;
    }
}
