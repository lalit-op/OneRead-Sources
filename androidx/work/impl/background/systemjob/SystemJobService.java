package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.WorkerParameters;
import java.util.Arrays;
import java.util.HashMap;
import p5.h;
import q5.a;
import q5.j;

/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f4457c = h.e("SystemJobService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f4458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f4459b = new HashMap();

    @Override // q5.a
    public final void c(String str, boolean z10) {
        JobParameters jobParameters;
        h.c().a(f4457c, String.format("%s executed on JobScheduler", str), new Throwable[0]);
        synchronized (this.f4459b) {
            jobParameters = (JobParameters) this.f4459b.remove(str);
        }
        if (jobParameters != null) {
            jobFinished(jobParameters, z10);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            j jVarC = j.c(getApplicationContext());
            this.f4458a = jVarC;
            jVarC.f15432f.a(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            h.c().f(f4457c, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        j jVar = this.f4458a;
        if (jVar != null) {
            jVar.f15432f.f(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string;
        if (this.f4458a == null) {
            h.c().a(f4457c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        WorkerParameters.a aVar = null;
        try {
            PersistableBundle extras = jobParameters.getExtras();
            string = (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) ? null : extras.getString("EXTRA_WORK_SPEC_ID");
        } catch (NullPointerException unused) {
        }
        if (TextUtils.isEmpty(string)) {
            h.c().b(f4457c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.f4459b) {
            if (this.f4459b.containsKey(string)) {
                h.c().a(f4457c, String.format("Job is already being executed by SystemJobService: %s", string), new Throwable[0]);
                return false;
            }
            h.c().a(f4457c, String.format("onStartJob for %s", string), new Throwable[0]);
            this.f4459b.put(string, jobParameters);
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 24) {
                aVar = new WorkerParameters.a();
                if (jobParameters.getTriggeredContentUris() != null) {
                    aVar.f4388b = Arrays.asList(jobParameters.getTriggeredContentUris());
                }
                if (jobParameters.getTriggeredContentAuthorities() != null) {
                    aVar.f4387a = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                }
                if (i10 >= 28) {
                    aVar.f4389c = jobParameters.getNetwork();
                }
            }
            this.f4458a.g(string, aVar);
            return true;
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        String string;
        if (this.f4458a == null) {
            h.c().a(f4457c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        try {
            PersistableBundle extras = jobParameters.getExtras();
            string = (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) ? null : extras.getString("EXTRA_WORK_SPEC_ID");
        } catch (NullPointerException unused) {
        }
        if (TextUtils.isEmpty(string)) {
            h.c().b(f4457c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        h.c().a(f4457c, String.format("onStopJob for %s", string), new Throwable[0]);
        synchronized (this.f4459b) {
            this.f4459b.remove(string);
        }
        this.f4458a.h(string);
        return !this.f4458a.f15432f.d(string);
    }
}
