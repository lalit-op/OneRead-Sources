package t5;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.room.RoomDatabase;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p5.h;
import q5.d;
import q5.j;
import y5.g;
import y5.i;
import y5.p;
import y5.r;
import z5.f;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f16258e = h.e("SystemJobScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JobScheduler f16260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f16261c;
    public final a d;

    public b(Context context, j jVar) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        a aVar = new a(context);
        this.f16259a = context;
        this.f16261c = jVar;
        this.f16260b = jobScheduler;
        this.d = aVar;
    }

    public static void c(JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable th2) {
            h.c().b(f16258e, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i10)), th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    public static ArrayList e(Context context, JobScheduler jobScheduler, String str) {
        String string;
        ArrayList<JobInfo> arrayListF = f(context, jobScheduler);
        if (arrayListF == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : arrayListF) {
            PersistableBundle extras = jobInfo.getExtras();
            if (extras != null) {
                try {
                    if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                        string = extras.getString("EXTRA_WORK_SPEC_ID");
                    } else {
                        string = null;
                    }
                } catch (NullPointerException unused) {
                }
            } else {
                string = null;
            }
            if (str.equals(string)) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    public static ArrayList f(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th2) {
            h.c().b(f16258e, "getAllPendingJobs() is not reliable on this device.", th2);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    @Override // q5.d
    public final void a(p... pVarArr) throws Throwable {
        int i10;
        ArrayList arrayListE;
        int iA;
        p[] pVarArr2 = pVarArr;
        j jVar = this.f16261c;
        WorkDatabase workDatabase = jVar.f15430c;
        f fVar = new f(workDatabase);
        int length = pVarArr2.length;
        int i11 = 0;
        int i12 = 0;
        while (i12 < length) {
            p pVar = pVarArr2[i12];
            workDatabase.c();
            try {
                p pVarI = ((r) workDatabase.q()).i(pVar.f18894a);
                String str = f16258e;
                if (pVarI == null) {
                    h.c().f(str, "Skipping scheduling " + pVar.f18894a + " because it's no longer in the DB", new Throwable[i11]);
                } else if (pVarI.f18895b != WorkInfo$State.ENQUEUED) {
                    h.c().f(str, "Skipping scheduling " + pVar.f18894a + " because it is no longer enqueued", new Throwable[i11]);
                } else {
                    g gVarA = ((i) workDatabase.n()).a(pVar.f18894a);
                    if (gVarA == null) {
                        jVar.f15429b.getClass();
                        int i13 = jVar.f15429b.f4395g;
                        synchronized (f.class) {
                            try {
                                WorkDatabase workDatabase2 = fVar.f19718a;
                                workDatabase2.c();
                                try {
                                    Long lA = ((y5.f) workDatabase2.m()).a("next_job_scheduler_id");
                                    int iIntValue = lA != null ? lA.intValue() : 0;
                                    try {
                                        ((y5.f) workDatabase2.m()).b(new y5.d("next_job_scheduler_id", iIntValue == Integer.MAX_VALUE ? 0 : iIntValue + 1));
                                        workDatabase2.j();
                                        try {
                                            workDatabase2.g();
                                            if (iIntValue < 0 || iIntValue > i13) {
                                                ((y5.f) fVar.f19718a.m()).b(new y5.d("next_job_scheduler_id", 1));
                                                i10 = 0;
                                            } else {
                                                i10 = iIntValue;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        workDatabase2.g();
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        }
                        throw th;
                    }
                    i10 = gVarA.f18881b;
                    if (gVarA == null) {
                        try {
                            g gVar = new g(pVar.f18894a, i10);
                            i iVar = (i) jVar.f15430c.n();
                            RoomDatabase roomDatabase = iVar.f18882a;
                            roomDatabase.b();
                            roomDatabase.c();
                            try {
                                iVar.f18883b.f(gVar);
                                roomDatabase.j();
                                roomDatabase.g();
                            } catch (Throwable th6) {
                                roomDatabase.g();
                                throw th6;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            workDatabase.g();
                            throw th;
                        }
                    }
                    g(pVar, i10);
                    if (Build.VERSION.SDK_INT != 23 || (arrayListE = e(this.f16259a, this.f16260b, pVar.f18894a)) == null) {
                        i11 = 0;
                    } else {
                        int iIndexOf = arrayListE.indexOf(Integer.valueOf(i10));
                        if (iIndexOf >= 0) {
                            arrayListE.remove(iIndexOf);
                        }
                        if (arrayListE.isEmpty()) {
                            i11 = 0;
                            jVar.f15429b.getClass();
                            iA = fVar.a(jVar.f15429b.f4395g);
                        } else {
                            i11 = 0;
                            iA = ((Integer) arrayListE.get(0)).intValue();
                        }
                        g(pVar, iA);
                    }
                }
                workDatabase.j();
                workDatabase.g();
                i12++;
                pVarArr2 = pVarArr;
            } catch (Throwable th8) {
                th = th8;
            }
        }
    }

    @Override // q5.d
    public final boolean b() {
        return true;
    }

    @Override // q5.d
    public final void d(String str) {
        Context context = this.f16259a;
        JobScheduler jobScheduler = this.f16260b;
        ArrayList arrayListE = e(context, jobScheduler, str);
        if (arrayListE == null || arrayListE.isEmpty()) {
            return;
        }
        Iterator it = arrayListE.iterator();
        while (it.hasNext()) {
            c(jobScheduler, ((Integer) it.next()).intValue());
        }
        ((i) this.f16261c.f15430c.n()).b(str);
    }

    public final void g(p pVar, int i10) {
        JobScheduler jobScheduler = this.f16260b;
        JobInfo jobInfoA = this.d.a(pVar, i10);
        h hVarC = h.c();
        Object[] objArr = {pVar.f18894a, Integer.valueOf(i10)};
        String str = f16258e;
        hVarC.a(str, String.format("Scheduling work ID %s Job ID %s", objArr), new Throwable[0]);
        try {
            if (jobScheduler.schedule(jobInfoA) == 0) {
                h.c().f(str, String.format("Unable to schedule work ID %s", pVar.f18894a), new Throwable[0]);
                if (pVar.f18909q && pVar.f18910r == OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    pVar.f18909q = false;
                    h.c().a(str, String.format("Scheduling a non-expedited job (work ID %s)", pVar.f18894a), new Throwable[0]);
                    g(pVar, i10);
                }
            }
        } catch (IllegalStateException e4) {
            ArrayList arrayListF = f(this.f16259a, jobScheduler);
            int size = arrayListF != null ? arrayListF.size() : 0;
            Locale locale = Locale.getDefault();
            Object[] objArr2 = new Object[3];
            objArr2[0] = Integer.valueOf(size);
            j jVar = this.f16261c;
            objArr2[1] = Integer.valueOf(((r) jVar.f15430c.q()).e().size());
            androidx.work.a aVar = jVar.f15429b;
            int i11 = Build.VERSION.SDK_INT;
            int i12 = aVar.f4396h;
            if (i11 == 23) {
                i12 /= 2;
            }
            objArr2[2] = Integer.valueOf(i12);
            String str2 = String.format(locale, "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", objArr2);
            h.c().b(str, str2, new Throwable[0]);
            throw new IllegalStateException(str2, e4);
        } catch (Throwable th2) {
            h.c().b(str, String.format("Unable to schedule %s", pVar), th2);
        }
    }
}
