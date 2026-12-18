package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import j8.j;
import j8.r;
import j8.v;
import p8.c;
import p8.i;

/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f5781a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i10 = jobParameters.getExtras().getInt("priority");
        int i11 = jobParameters.getExtras().getInt("attemptNumber");
        v.b(getApplicationContext());
        j.a aVarA = r.a();
        aVarA.b(string);
        aVarA.c(t8.a.b(i10));
        if (string2 != null) {
            aVarA.f12958b = Base64.decode(string2, 0);
        }
        i iVar = v.a().d;
        j jVarA = aVarA.a();
        com.drojian.pdfedit.relation.ui.base.a aVar = new com.drojian.pdfedit.relation.ui.base.a(1, this, jobParameters);
        iVar.getClass();
        iVar.f15277e.execute(new c(iVar, jVarA, i11, aVar));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
