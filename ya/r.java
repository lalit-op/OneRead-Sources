package ya;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f19208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f19209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f19210c;
    public final /* synthetic */ boolean d;

    public r(Context context, String str, boolean z10, boolean z11) {
        this.f19208a = context;
        this.f19209b = str;
        this.f19210c = z10;
        this.d = z11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h1 h1Var = va.q.B.f17160c;
        AlertDialog.Builder builderF = h1.f(this.f19208a);
        builderF.setMessage(this.f19209b);
        builderF.setTitle(this.f19210c ? "Error" : "Info");
        if (this.d) {
            builderF.setNeutralButton("Dismiss", (DialogInterface.OnClickListener) null);
        } else {
            builderF.setPositiveButton("Learn More", new q(this));
            builderF.setNegativeButton("Dismiss", (DialogInterface.OnClickListener) null);
        }
        builderF.create().show();
    }
}
