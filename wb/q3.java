package wb;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
public final class q3 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d7 f18271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18273c;

    public q3(d7 d7Var) {
        this.f18271a = d7Var;
    }

    public final void a() {
        d7 d7Var = this.f18271a;
        d7Var.c();
        d7Var.zzaB().b();
        d7Var.zzaB().b();
        if (this.f18272b) {
            d7Var.zzaA().f18043n.a("Unregistering connectivity change receiver");
            this.f18272b = false;
            this.f18273c = false;
            try {
                d7Var.f17936l.f18124a.unregisterReceiver(this);
            } catch (IllegalArgumentException e4) {
                d7Var.zzaA().f18035f.b(e4, "Failed to unregister the network broadcast receiver");
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        d7 d7Var = this.f18271a;
        d7Var.c();
        String action = intent.getAction();
        d7Var.zzaA().f18043n.b(action, "NetworkBroadcastReceiver received action");
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            d7Var.zzaA().f18038i.b(action, "NetworkBroadcastReceiver received unknown action");
            return;
        }
        o3 o3Var = d7Var.f17927b;
        d7.D(o3Var);
        boolean zG = o3Var.g();
        if (this.f18273c != zG) {
            this.f18273c = zG;
            d7Var.zzaB().k(new p3(0, this, zG));
        }
    }
}
