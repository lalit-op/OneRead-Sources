package q5;

import alldocumentreader.office.viewer.filereader.R;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.room.RoomDatabase;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.utils.ForceStopRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import y5.r;

/* JADX INFO: loaded from: classes.dex */
public final class j extends p5.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static j f15425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static j f15426k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Object f15427l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f15428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.work.a f15429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WorkDatabase f15430c;
    public a6.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<d> f15431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f15432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public z5.h f15433g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f15434h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BroadcastReceiver.PendingResult f15435i;

    static {
        p5.h.e("WorkManagerImpl");
        f15425j = null;
        f15426k = null;
        f15427l = new Object();
    }

    public j(Context context, androidx.work.a aVar, a6.b bVar) {
        RoomDatabase.a aVarA;
        d bVar2;
        boolean z10 = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        Context applicationContext = context.getApplicationContext();
        z5.j jVar = bVar.f163a;
        int i10 = WorkDatabase.f4402l;
        d dVar = null;
        if (z10) {
            aVarA = new RoomDatabase.a(applicationContext, null, WorkDatabase.class);
            aVarA.f4185h = true;
        } else {
            String str = i.f15423a;
            aVarA = androidx.room.b.a(applicationContext, "androidx.work.workdb", WorkDatabase.class);
            aVarA.f4184g = new g(applicationContext);
        }
        aVarA.f4182e = jVar;
        h hVar = new h();
        if (aVarA.d == null) {
            aVarA.d = new ArrayList<>();
        }
        aVarA.d.add(hVar);
        aVarA.a(androidx.work.impl.a.f4411a);
        aVarA.a(new androidx.work.impl.a.h(2, 3, applicationContext));
        aVarA.a(androidx.work.impl.a.f4412b);
        aVarA.a(androidx.work.impl.a.f4413c);
        aVarA.a(new androidx.work.impl.a.h(5, 6, applicationContext));
        aVarA.a(androidx.work.impl.a.d);
        aVarA.a(androidx.work.impl.a.f4414e);
        aVarA.a(androidx.work.impl.a.f4415f);
        aVarA.a(new androidx.work.impl.a.i(applicationContext));
        aVarA.a(new androidx.work.impl.a.h(10, 11, applicationContext));
        aVarA.a(androidx.work.impl.a.f4416g);
        aVarA.f4187j = false;
        aVarA.f4188k = true;
        WorkDatabase workDatabase = (WorkDatabase) aVarA.b();
        Context applicationContext2 = context.getApplicationContext();
        p5.h.a aVar2 = new p5.h.a(aVar.f4394f);
        synchronized (p5.h.class) {
            p5.h.f15208a = aVar2;
        }
        d[] dVarArr = new d[2];
        int i11 = Build.VERSION.SDK_INT;
        String str2 = e.f15412a;
        if (i11 >= 23) {
            bVar2 = new t5.b(applicationContext2, this);
            z5.g.a(applicationContext2, SystemJobService.class, true);
            p5.h.c().a(str2, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
        } else {
            try {
                d dVar2 = (d) Class.forName("androidx.work.impl.background.gcm.GcmScheduler").getConstructor(Context.class).newInstance(applicationContext2);
                p5.h.c().a(str2, String.format("Created %s", "androidx.work.impl.background.gcm.GcmScheduler"), new Throwable[0]);
                dVar = dVar2;
            } catch (Throwable th2) {
                p5.h.c().a(str2, "Unable to create GCM Scheduler", th2);
            }
            if (dVar == null) {
                bVar2 = new s5.b(applicationContext2);
                z5.g.a(applicationContext2, SystemAlarmService.class, true);
                p5.h.c().a(str2, "Created SystemAlarmScheduler", new Throwable[0]);
            } else {
                bVar2 = dVar;
            }
        }
        dVarArr[0] = bVar2;
        dVarArr[1] = new r5.c(applicationContext2, aVar, bVar, this);
        List<d> listAsList = Arrays.asList(dVarArr);
        c cVar = new c(context, aVar, bVar, workDatabase, listAsList);
        Context applicationContext3 = context.getApplicationContext();
        this.f15428a = applicationContext3;
        this.f15429b = aVar;
        this.d = bVar;
        this.f15430c = workDatabase;
        this.f15431e = listAsList;
        this.f15432f = cVar;
        this.f15433g = new z5.h(workDatabase);
        this.f15434h = false;
        if (Build.VERSION.SDK_INT >= 24 && applicationContext3.isDeviceProtectedStorage()) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        ((a6.b) this.d).a(new ForceStopRunnable(applicationContext3, this));
    }

    @Deprecated
    public static j b() {
        synchronized (f15427l) {
            j jVar = f15425j;
            if (jVar != null) {
                return jVar;
            }
            return f15426k;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static j c(Context context) {
        j jVarB;
        synchronized (f15427l) {
            jVarB = b();
            if (jVarB == null) {
                Context applicationContext = context.getApplicationContext();
                if (!(applicationContext instanceof androidx.work.a.b)) {
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
                d(applicationContext, ((androidx.work.a.b) applicationContext).a());
                jVarB = c(applicationContext);
            }
        }
        return jVarB;
    }

    public static void d(Context context, androidx.work.a aVar) {
        synchronized (f15427l) {
            j jVar = f15425j;
            if (jVar != null && f15426k != null) {
                throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
            }
            if (jVar == null) {
                Context applicationContext = context.getApplicationContext();
                if (f15426k == null) {
                    f15426k = new j(applicationContext, aVar, new a6.b(aVar.f4391b));
                }
                f15425j = f15426k;
            }
        }
    }

    public final b a(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        f fVar = new f(this, list);
        if (fVar.f15420h) {
            p5.h.c().f(f.f15413j, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", fVar.f15417e)), new Throwable[0]);
        } else {
            z5.e eVar = new z5.e(fVar);
            ((a6.b) this.d).a(eVar);
            fVar.f15421i = eVar.f19717b;
        }
        return fVar.f15421i;
    }

    public final void e() {
        synchronized (f15427l) {
            this.f15434h = true;
            BroadcastReceiver.PendingResult pendingResult = this.f15435i;
            if (pendingResult != null) {
                pendingResult.finish();
                this.f15435i = null;
            }
        }
    }

    public final void f() {
        ArrayList arrayListF;
        if (Build.VERSION.SDK_INT >= 23) {
            Context context = this.f15428a;
            String str = t5.b.f16258e;
            JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
            if (jobScheduler != null && (arrayListF = t5.b.f(context, jobScheduler)) != null && !arrayListF.isEmpty()) {
                Iterator it = arrayListF.iterator();
                while (it.hasNext()) {
                    t5.b.c(jobScheduler, ((JobInfo) it.next()).getId());
                }
            }
        }
        r rVar = (r) this.f15430c.q();
        RoomDatabase roomDatabase = rVar.f18913a;
        roomDatabase.b();
        r.h hVar = rVar.f18920i;
        d5.e eVarA = hVar.a();
        roomDatabase.c();
        try {
            eVarA.k();
            roomDatabase.j();
            roomDatabase.g();
            hVar.c(eVarA);
            e.a(this.f15429b, this.f15430c, this.f15431e);
        } catch (Throwable th2) {
            roomDatabase.g();
            hVar.c(eVarA);
            throw th2;
        }
    }

    public final void g(String str, WorkerParameters.a aVar) {
        ((a6.b) this.d).a(new z5.k(this, str, aVar));
    }

    public final void h(String str) {
        ((a6.b) this.d).a(new z5.l(this, str, false));
    }
}
