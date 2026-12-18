package w6;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class d implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ bh.a f17526a;

    public d(q6.b bVar) {
        this.f17526a = bVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        bh.a aVar = this.f17526a;
        if (aVar != null) {
            aVar.b();
            fd.b.t("M3AeUgR0P18+ZXc=", "loKy52aY");
            fd.b.t("N2gidw==", "sEDWsNBj");
            fd.b.t("AGEeYxZs", "e8cpsNqm");
            aVar.c();
        }
        dialogInterface.dismiss();
    }
}
