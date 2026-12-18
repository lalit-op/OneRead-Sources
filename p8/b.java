package p8;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import android.util.Log;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import j8.r;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes.dex */
public final class b implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q8.d f15254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SchedulerConfig f15255c;

    public b(Context context, q8.d dVar, SchedulerConfig schedulerConfig) {
        this.f15253a = context;
        this.f15254b = dVar;
        this.f15255c = schedulerConfig;
    }

    @Override // p8.l
    public final void a(r rVar, int i10) {
        b(rVar, i10, false);
    }

    @Override // p8.l
    public final void b(r rVar, int i10, boolean z10) {
        boolean z11;
        Context context = this.f15253a;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(rVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(t8.a.a(rVar.d())).array());
        if (rVar.c() != null) {
            adler32.update(rVar.c());
        }
        int value = (int) adler32.getValue();
        if (!z10) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (it.hasNext()) {
                    JobInfo next = it.next();
                    int i11 = next.getExtras().getInt("attemptNumber");
                    if (next.getId() == value) {
                        if (i11 >= i10) {
                            z11 = true;
                            break;
                        }
                    }
                }
                z11 = false;
                break;
            }
            if (z11) {
                n8.a.a(rVar, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                return;
            }
        }
        long jO = this.f15254b.O(rVar);
        JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
        Priority priorityD = rVar.d();
        SchedulerConfig schedulerConfig = this.f15255c;
        builder.setMinimumLatency(schedulerConfig.b(priorityD, jO, i10));
        Set<SchedulerConfig.Flag> setB = schedulerConfig.c().get(priorityD).b();
        if (setB.contains(SchedulerConfig.Flag.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (setB.contains(SchedulerConfig.Flag.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (setB.contains(SchedulerConfig.Flag.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i10);
        persistableBundle.putString("backendName", rVar.b());
        persistableBundle.putInt("priority", t8.a.a(rVar.d()));
        if (rVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(rVar.c(), 0));
        }
        builder.setExtras(persistableBundle);
        Object[] objArr = {rVar, Integer.valueOf(value), Long.valueOf(schedulerConfig.b(rVar.d(), jO, i10)), Long.valueOf(jO), Integer.valueOf(i10)};
        String strC = n8.a.c("JobInfoScheduler");
        if (Log.isLoggable(strC, 3)) {
            Log.d(strC, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
        }
        jobScheduler.schedule(builder.build());
    }
}
