package androidx.appcompat.app;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final class a implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlertController f1649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AlertController.b f1650b;

    public a(AlertController.b bVar, AlertController alertController) {
        this.f1650b = bVar;
        this.f1649a = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        AlertController.b bVar = this.f1650b;
        DialogInterface.OnClickListener onClickListener = bVar.f1645n;
        AlertController alertController = this.f1649a;
        onClickListener.onClick(alertController.f1608b, i10);
        if (bVar.f1646o) {
            return;
        }
        alertController.f1608b.dismiss();
    }
}
