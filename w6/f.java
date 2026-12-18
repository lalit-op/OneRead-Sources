package w6;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class f implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ bh.a f17530a;

    public f(q6.b bVar) {
        this.f17530a = bVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        bh.a aVar = this.f17530a;
        if (aVar != null) {
            aVar.d();
        }
    }
}
