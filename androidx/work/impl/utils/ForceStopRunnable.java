package androidx.work.impl.utils;

import a5.s;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.room.RoomDatabase;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import d5.e;
import j4.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p5.h;
import q5.j;
import t5.b;
import y5.d;
import y5.f;
import y5.i;
import y5.n;
import y5.o;
import y5.p;
import y5.q;
import y5.r;

/* JADX INFO: loaded from: classes.dex */
public final class ForceStopRunnable implements Runnable {
    public static final String d = h.e("ForceStopRunnable");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f4474e = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f4476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4477c = 0;

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f4478a = h.e("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            if (((h.a) h.c()).f15209b <= 2) {
                Log.v(f4478a, "Rescheduling alarm that keeps track of force-stops.");
            }
            ForceStopRunnable.c(context);
        }
    }

    public ForceStopRunnable(Context context, j jVar) {
        this.f4475a = context.getApplicationContext();
        this.f4476b = jVar;
    }

    @SuppressLint({"ClassVerificationFailure"})
    public static void c(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i10 = a.a() ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i10);
        long jCurrentTimeMillis = System.currentTimeMillis() + f4474e;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008d  */
    public final void a() {
        boolean z10;
        boolean z11;
        String string;
        int i10 = Build.VERSION.SDK_INT;
        Context context = this.f4475a;
        int i11 = 1;
        j jVar = this.f4476b;
        if (i10 >= 23) {
            String str = b.f16258e;
            JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
            ArrayList<JobInfo> arrayListF = b.f(context, jobScheduler);
            i iVar = (i) jVar.f15430c.n();
            iVar.getClass();
            s sVarB = s.b(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
            RoomDatabase roomDatabase = iVar.f18882a;
            roomDatabase.b();
            Cursor cursorI = roomDatabase.i(sVarB);
            try {
                ArrayList arrayList = new ArrayList(cursorI.getCount());
                while (cursorI.moveToNext()) {
                    arrayList.add(cursorI.getString(0));
                }
                cursorI.close();
                sVarB.m();
                HashSet hashSet = new HashSet(arrayListF != null ? arrayListF.size() : 0);
                if (arrayListF != null && !arrayListF.isEmpty()) {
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
                        if (TextUtils.isEmpty(string)) {
                            b.c(jobScheduler, jobInfo.getId());
                        } else {
                            hashSet.add(string);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!hashSet.contains((String) it.next())) {
                            h.c().a(b.f16258e, "Reconciling jobs", new Throwable[0]);
                            z10 = true;
                            break;
                        }
                    } else {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    WorkDatabase workDatabase = jVar.f15430c;
                    workDatabase.c();
                    try {
                        q qVarQ = workDatabase.q();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            ((r) qVarQ).k(-1L, (String) it2.next());
                        }
                        workDatabase.j();
                        workDatabase.g();
                    } catch (Throwable th2) {
                        workDatabase.g();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                cursorI.close();
                sVarB.m();
                throw th3;
            }
        } else {
            z10 = false;
        }
        WorkDatabase workDatabase2 = jVar.f15430c;
        q qVarQ2 = workDatabase2.q();
        n nVarP = workDatabase2.p();
        workDatabase2.c();
        try {
            r rVar = (r) qVarQ2;
            ArrayList<p> arrayListD = rVar.d();
            boolean z12 = !arrayListD.isEmpty();
            if (z12) {
                for (p pVar : arrayListD) {
                    WorkInfo$State workInfo$State = WorkInfo$State.ENQUEUED;
                    String[] strArr = new String[i11];
                    strArr[0] = pVar.f18894a;
                    rVar.n(workInfo$State, strArr);
                    rVar.k(-1L, pVar.f18894a);
                    i11 = 1;
                }
            }
            o oVar = (o) nVarP;
            RoomDatabase roomDatabase2 = oVar.f18891a;
            roomDatabase2.b();
            o.c cVar = oVar.d;
            e eVarA = cVar.a();
            roomDatabase2.c();
            try {
                eVarA.k();
                roomDatabase2.j();
                roomDatabase2.g();
                cVar.c(eVarA);
                workDatabase2.j();
                workDatabase2.g();
                boolean z13 = z12 || z10;
                Long lA = ((f) jVar.f15433g.f19720a.m()).a("reschedule_needed");
                boolean z14 = lA != null && lA.longValue() == 1;
                String str2 = d;
                if (z14) {
                    h.c().a(str2, "Rescheduling Workers.", new Throwable[0]);
                    jVar.f();
                    z5.h hVar = jVar.f15433g;
                    hVar.getClass();
                    ((f) hVar.f19720a.m()).b(new d("reschedule_needed", 0L));
                    return;
                }
                try {
                    int i12 = a.a() ? 570425344 : 536870912;
                    Intent intent = new Intent();
                    intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
                    intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i12);
                    if (Build.VERSION.SDK_INT >= 30) {
                        if (broadcast != null) {
                            broadcast.cancel();
                        }
                        List historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                        if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                            int i13 = 0;
                            while (true) {
                                if (i13 < historicalProcessExitReasons.size()) {
                                    if (((ApplicationExitInfo) historicalProcessExitReasons.get(i13)).getReason() == 10) {
                                        z11 = true;
                                    } else {
                                        i13++;
                                    }
                                }
                            }
                        }
                        z11 = false;
                    } else if (broadcast == null) {
                        c(context);
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                } catch (IllegalArgumentException | SecurityException e4) {
                    h.c().f(str2, "Ignoring exception", e4);
                }
                if (z11) {
                    h.c().a(str2, "Application was force-stopped, rescheduling.", new Throwable[0]);
                    jVar.f();
                } else if (z13) {
                    h.c().a(str2, "Found unfinished work, scheduling it.", new Throwable[0]);
                    q5.e.a(jVar.f15429b, jVar.f15430c, jVar.f15431e);
                }
            } catch (Throwable th4) {
                roomDatabase2.g();
                cVar.c(eVarA);
                throw th4;
            }
        } catch (Throwable th5) {
            workDatabase2.g();
            throw th5;
        }
    }

    public final boolean b() {
        androidx.work.a aVar = this.f4476b.f15429b;
        aVar.getClass();
        boolean zIsEmpty = TextUtils.isEmpty(null);
        String str = d;
        if (zIsEmpty) {
            h.c().a(str, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        boolean zA = z5.i.a(this.f4475a, aVar);
        h.c().a(str, String.format("Is default app process = %s", Boolean.valueOf(zA)), new Throwable[0]);
        return zA;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = d;
        j jVar = this.f4476b;
        try {
            if (!b()) {
                jVar.e();
                return;
            }
            while (true) {
                q5.i.a(this.f4475a);
                h.c().a(str, "Performing cleanup operations.", new Throwable[0]);
                try {
                    a();
                    jVar.e();
                    return;
                } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e4) {
                    int i10 = this.f4477c + 1;
                    this.f4477c = i10;
                    if (i10 >= 3) {
                        h.c().b(str, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e4);
                        IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e4);
                        jVar.f15429b.getClass();
                        throw illegalStateException;
                    }
                    h.c().a(str, String.format("Retrying after %s", Long.valueOf(((long) i10) * 300)), e4);
                    try {
                        Thread.sleep(((long) this.f4477c) * 300);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        } catch (Throwable th2) {
            jVar.e();
            throw th2;
        }
    }
}
