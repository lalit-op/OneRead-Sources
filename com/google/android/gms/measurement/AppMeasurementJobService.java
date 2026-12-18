package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import com.google.android.gms.ads.nonagon.signalgeneration.o;
import wb.a6;
import wb.d7;
import wb.i3;
import wb.l4;
import wb.o6;
import wb.p6;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(24)
public final class AppMeasurementJobService extends JobService implements o6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p6 f7384a;

    @Override // wb.o6
    public final void a(Intent intent) {
    }

    @Override // wb.o6
    @TargetApi(24)
    public final void b(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    public final p6 c() {
        if (this.f7384a == null) {
            this.f7384a = new p6(this);
        }
        return this.f7384a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        i3 i3Var = l4.o(c().f18260a, null, null).f18131i;
        l4.g(i3Var);
        i3Var.f18043n.a("Local AppMeasurementService is starting up");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        i3 i3Var = l4.o(c().f18260a, null, null).f18131i;
        l4.g(i3Var);
        i3Var.f18043n.a("Local AppMeasurementService is shutting down");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        c().a(intent);
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        p6 p6VarC = c();
        i3 i3Var = l4.o(p6VarC.f18260a, null, null).f18131i;
        l4.g(i3Var);
        String string = jobParameters.getExtras().getString("action");
        i3Var.f18043n.b(string, "Local AppMeasurementJobService called. action");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        a6 a6Var = new a6(p6VarC, i3Var, jobParameters);
        d7 d7VarJ = d7.J(p6VarC.f18260a);
        d7VarJ.zzaB().k(new o(d7VarJ, a6Var));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        c().b(intent);
        return true;
    }

    @Override // wb.o6
    public final boolean zzc(int i10) {
        throw new UnsupportedOperationException();
    }
}
