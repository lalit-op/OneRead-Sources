package mb;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.widget.ProgressBar;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.internal.base.zaq;

/* JADX INFO: loaded from: classes.dex */
public final class w0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v0 f14552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0 f14553b;

    public w0(s sVar, v0 v0Var) {
        this.f14553b = sVar;
        this.f14552a = v0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f14553b.f14556b) {
            lb.b bVar = this.f14552a.f14550b;
            if ((bVar.f13907b == 0 || bVar.f13908c == null) ? false : true) {
                x0 x0Var = this.f14553b;
                f fVar = x0Var.f7243a;
                Activity activityA = x0Var.a();
                PendingIntent pendingIntent = bVar.f13908c;
                com.google.android.gms.common.internal.l.h(pendingIntent);
                int i10 = this.f14552a.f14549a;
                int i11 = GoogleApiActivity.f7219b;
                Intent intent = new Intent(activityA, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i10);
                intent.putExtra("notify_manager", false);
                fVar.startActivityForResult(intent, 1);
                return;
            }
            x0 x0Var2 = this.f14553b;
            if (x0Var2.f14558e.b(bVar.f13907b, null, x0Var2.a()) != null) {
                x0 x0Var3 = this.f14553b;
                lb.e eVar = x0Var3.f14558e;
                Activity activityA2 = x0Var3.a();
                x0 x0Var4 = this.f14553b;
                eVar.i(activityA2, x0Var4.f7243a, bVar.f13907b, x0Var4);
                return;
            }
            if (bVar.f13907b != 18) {
                this.f14553b.i(bVar, this.f14552a.f14549a);
                return;
            }
            x0 x0Var5 = this.f14553b;
            lb.e eVar2 = x0Var5.f14558e;
            Activity activityA3 = x0Var5.a();
            x0 x0Var6 = this.f14553b;
            eVar2.getClass();
            ProgressBar progressBar = new ProgressBar(activityA3, null, R.attr.progressBarStyleLarge);
            progressBar.setIndeterminate(true);
            progressBar.setVisibility(0);
            AlertDialog.Builder builder = new AlertDialog.Builder(activityA3);
            builder.setView(progressBar);
            builder.setMessage(com.google.android.gms.common.internal.s.b(activityA3, 18));
            builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
            AlertDialog alertDialogCreate = builder.create();
            lb.e.g(activityA3, alertDialogCreate, "GooglePlayServicesUpdatingDialog", x0Var6);
            x0 x0Var7 = this.f14553b;
            lb.e eVar3 = x0Var7.f14558e;
            Context applicationContext = x0Var7.a().getApplicationContext();
            androidx.appcompat.widget.r rVar = new androidx.appcompat.widget.r(this, alertDialogCreate);
            eVar3.getClass();
            IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
            intentFilter.addDataScheme("package");
            f0 f0Var = new f0(rVar);
            applicationContext.registerReceiver(f0Var, intentFilter);
            f0Var.f14504a = applicationContext;
            if (lb.h.b(applicationContext)) {
                return;
            }
            x0 x0Var8 = ((w0) rVar.f2474b).f14553b;
            x0Var8.f14557c.set(null);
            zaq zaqVar = ((s) x0Var8).f14543g.f14496n;
            zaqVar.sendMessage(zaqVar.obtainMessage(3));
            AlertDialog alertDialog = alertDialogCreate;
            if (alertDialog.isShowing()) {
                alertDialog.dismiss();
            }
            synchronized (f0Var) {
                Context context = f0Var.f14504a;
                if (context != null) {
                    context.unregisterReceiver(f0Var);
                }
                f0Var.f14504a = null;
            }
        }
    }
}
