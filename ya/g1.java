package ya;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class g1 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f19156a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zEquals = "android.intent.action.USER_PRESENT".equals(intent.getAction());
        h1 h1Var = this.f19156a;
        if (zEquals) {
            h1Var.f19163c = true;
        } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            h1Var.f19163c = false;
        }
    }
}
