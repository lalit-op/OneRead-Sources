package ya;

import android.content.DialogInterface;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class q implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f19206a;

    public q(r rVar) {
        this.f19206a = rVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        h1 h1Var = va.q.B.f17160c;
        h1.o(this.f19206a.f19208a, Uri.parse("https://support.google.com/dfp_premium/answer/7160685#push"));
    }
}
