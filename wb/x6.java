package wb;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.google.android.gms.internal.measurement.zzbs;

/* JADX INFO: loaded from: classes2.dex */
public final class x6 extends z6 {
    public final AlarmManager d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w6 f18462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f18463f;

    public x6(d7 d7Var) {
        super(d7Var);
        this.d = (AlarmManager) this.f18367a.f18124a.getSystemService("alarm");
    }

    @Override // wb.z6
    public final void f() {
        JobScheduler jobScheduler;
        AlarmManager alarmManager = this.d;
        if (alarmManager != null) {
            alarmManager.cancel(i());
        }
        if (Build.VERSION.SDK_INT < 24 || (jobScheduler = (JobScheduler) this.f18367a.f18124a.getSystemService("jobscheduler")) == null) {
            return;
        }
        jobScheduler.cancel(h());
    }

    public final void g() {
        JobScheduler jobScheduler;
        c();
        l4 l4Var = this.f18367a;
        i3 i3Var = l4Var.f18131i;
        l4.g(i3Var);
        i3Var.f18043n.a("Unscheduling upload");
        AlarmManager alarmManager = this.d;
        if (alarmManager != null) {
            alarmManager.cancel(i());
        }
        j().a();
        if (Build.VERSION.SDK_INT < 24 || (jobScheduler = (JobScheduler) l4Var.f18124a.getSystemService("jobscheduler")) == null) {
            return;
        }
        jobScheduler.cancel(h());
    }

    public final int h() {
        if (this.f18463f == null) {
            this.f18463f = Integer.valueOf("measurement".concat(String.valueOf(this.f18367a.f18124a.getPackageName())).hashCode());
        }
        return this.f18463f.intValue();
    }

    public final PendingIntent i() {
        Context context = this.f18367a.f18124a;
        return PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), zzbs.zza);
    }

    public final l j() {
        if (this.f18462e == null) {
            this.f18462e = new w6(this, this.f18495b.f17936l);
        }
        return this.f18462e;
    }
}
