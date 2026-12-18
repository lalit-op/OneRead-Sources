package mb;

import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.internal.base.zaq;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f14504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.appcompat.widget.r f14505b;

    public f0(androidx.appcompat.widget.r rVar) {
        this.f14505b = rVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            androidx.appcompat.widget.r rVar = this.f14505b;
            x0 x0Var = ((w0) rVar.f2474b).f14553b;
            x0Var.f14557c.set(null);
            zaq zaqVar = ((s) x0Var).f14543g.f14496n;
            zaqVar.sendMessage(zaqVar.obtainMessage(3));
            Dialog dialog = (Dialog) rVar.f2473a;
            if (dialog.isShowing()) {
                dialog.dismiss();
            }
            synchronized (this) {
                Context context2 = this.f14504a;
                if (context2 != null) {
                    context2.unregisterReceiver(this);
                }
                this.f14504a = null;
            }
        }
    }
}
