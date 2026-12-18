package androidx.work.impl.workers;

import a5.s;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.text.TextUtils;
import androidx.room.RoomDatabase;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import c5.b;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import p5.h;
import q5.j;
import y5.g;
import y5.i;
import y5.k;
import y5.l;
import y5.p;
import y5.q;
import y5.r;
import y5.t;
import y5.u;
import y5.v;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsWorker extends Worker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f4510g = h.e("DiagnosticsWrkr");

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static String a(k kVar, t tVar, y5.h hVar, ArrayList arrayList) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", Build.VERSION.SDK_INT >= 23 ? "Job Id" : "Alarm Id"));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            g gVarA = ((i) hVar).a(pVar.f18894a);
            Integer numValueOf = gVarA != null ? Integer.valueOf(gVarA.f18881b) : null;
            String str = pVar.f18894a;
            l lVar = (l) kVar;
            lVar.getClass();
            s sVarB = s.b(1, "SELECT name FROM workname WHERE work_spec_id=?");
            if (str == null) {
                sVarB.E(1);
            } else {
                sVarB.j(1, str);
            }
            RoomDatabase roomDatabase = lVar.f18887a;
            roomDatabase.b();
            Cursor cursorI = roomDatabase.i(sVarB);
            try {
                ArrayList arrayList2 = new ArrayList(cursorI.getCount());
                while (cursorI.moveToNext()) {
                    arrayList2.add(cursorI.getString(0));
                }
                cursorI.close();
                sVarB.m();
                sb2.append(String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", pVar.f18894a, pVar.f18896c, numValueOf, pVar.f18895b.name(), TextUtils.join(",", arrayList2), TextUtils.join(",", ((u) tVar).a(pVar.f18894a))));
            } catch (Throwable th2) {
                cursorI.close();
                sVarB.m();
                throw th2;
            }
        }
        return sb2.toString();
    }

    @Override // androidx.work.Worker
    public final ListenableWorker.a doWork() throws Throwable {
        s sVar;
        ArrayList arrayList;
        y5.h hVar;
        k kVar;
        t tVar;
        int i10;
        WorkDatabase workDatabase = j.c(getApplicationContext()).f15430c;
        q qVarQ = workDatabase.q();
        k kVarO = workDatabase.o();
        t tVarR = workDatabase.r();
        y5.h hVarN = workDatabase.n();
        long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L);
        r rVar = (r) qVarQ;
        rVar.getClass();
        s sVarB = s.b(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC");
        sVarB.s(1, jCurrentTimeMillis);
        RoomDatabase roomDatabase = rVar.f18913a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            int iA = b.a(cursorI, "required_network_type");
            int iA2 = b.a(cursorI, "requires_charging");
            int iA3 = b.a(cursorI, "requires_device_idle");
            int iA4 = b.a(cursorI, "requires_battery_not_low");
            int iA5 = b.a(cursorI, "requires_storage_not_low");
            int iA6 = b.a(cursorI, "trigger_content_update_delay");
            int iA7 = b.a(cursorI, "trigger_max_content_delay");
            int iA8 = b.a(cursorI, "content_uri_triggers");
            int iA9 = b.a(cursorI, FacebookMediationAdapter.KEY_ID);
            int iA10 = b.a(cursorI, "state");
            int iA11 = b.a(cursorI, "worker_class_name");
            int iA12 = b.a(cursorI, "input_merger_class_name");
            int iA13 = b.a(cursorI, "input");
            int iA14 = b.a(cursorI, "output");
            sVar = sVarB;
            try {
                int iA15 = b.a(cursorI, "initial_delay");
                int iA16 = b.a(cursorI, "interval_duration");
                int iA17 = b.a(cursorI, "flex_duration");
                int iA18 = b.a(cursorI, "run_attempt_count");
                int iA19 = b.a(cursorI, "backoff_policy");
                int iA20 = b.a(cursorI, "backoff_delay_duration");
                int iA21 = b.a(cursorI, "period_start_time");
                int iA22 = b.a(cursorI, "minimum_retention_duration");
                int iA23 = b.a(cursorI, "schedule_requested_at");
                int iA24 = b.a(cursorI, "run_in_foreground");
                int iA25 = b.a(cursorI, "out_of_quota_policy");
                int i11 = iA14;
                ArrayList arrayList2 = new ArrayList(cursorI.getCount());
                while (true) {
                    arrayList = arrayList2;
                    if (!cursorI.moveToNext()) {
                        break;
                    }
                    String string = cursorI.getString(iA9);
                    String string2 = cursorI.getString(iA11);
                    int i12 = iA11;
                    p5.b bVar = new p5.b();
                    int i13 = iA;
                    bVar.f15191a = v.c(cursorI.getInt(iA));
                    bVar.f15192b = cursorI.getInt(iA2) != 0;
                    bVar.f15193c = cursorI.getInt(iA3) != 0;
                    bVar.d = cursorI.getInt(iA4) != 0;
                    bVar.f15194e = cursorI.getInt(iA5) != 0;
                    int i14 = iA2;
                    int i15 = iA3;
                    bVar.f15195f = cursorI.getLong(iA6);
                    bVar.f15196g = cursorI.getLong(iA7);
                    bVar.f15197h = v.a(cursorI.getBlob(iA8));
                    p pVar = new p(string, string2);
                    pVar.f18895b = v.e(cursorI.getInt(iA10));
                    pVar.d = cursorI.getString(iA12);
                    pVar.f18897e = androidx.work.b.a(cursorI.getBlob(iA13));
                    int i16 = i11;
                    pVar.f18898f = androidx.work.b.a(cursorI.getBlob(i16));
                    i11 = i16;
                    int i17 = iA12;
                    int i18 = iA15;
                    pVar.f18899g = cursorI.getLong(i18);
                    int i19 = iA13;
                    int i20 = iA16;
                    pVar.f18900h = cursorI.getLong(i20);
                    int i21 = iA10;
                    int i22 = iA17;
                    pVar.f18901i = cursorI.getLong(i22);
                    int i23 = iA18;
                    pVar.f18903k = cursorI.getInt(i23);
                    int i24 = iA19;
                    pVar.f18904l = v.b(cursorI.getInt(i24));
                    iA17 = i22;
                    int i25 = iA20;
                    pVar.f18905m = cursorI.getLong(i25);
                    int i26 = iA21;
                    pVar.f18906n = cursorI.getLong(i26);
                    iA21 = i26;
                    int i27 = iA22;
                    pVar.f18907o = cursorI.getLong(i27);
                    int i28 = iA23;
                    pVar.f18908p = cursorI.getLong(i28);
                    int i29 = iA24;
                    pVar.f18909q = cursorI.getInt(i29) != 0;
                    int i30 = iA25;
                    pVar.f18910r = v.d(cursorI.getInt(i30));
                    pVar.f18902j = bVar;
                    arrayList.add(pVar);
                    iA25 = i30;
                    iA13 = i19;
                    iA2 = i14;
                    iA16 = i20;
                    iA18 = i23;
                    iA23 = i28;
                    iA24 = i29;
                    iA22 = i27;
                    iA15 = i18;
                    iA12 = i17;
                    iA3 = i15;
                    iA = i13;
                    arrayList2 = arrayList;
                    iA11 = i12;
                    iA20 = i25;
                    iA10 = i21;
                    iA19 = i24;
                }
                cursorI.close();
                sVar.m();
                ArrayList arrayListD = rVar.d();
                ArrayList arrayListB = rVar.b();
                boolean zIsEmpty = arrayList.isEmpty();
                String str = f4510g;
                if (zIsEmpty) {
                    hVar = hVarN;
                    kVar = kVarO;
                    tVar = tVarR;
                    i10 = 0;
                } else {
                    i10 = 0;
                    h.c().d(str, "Recently completed work:\n\n", new Throwable[0]);
                    hVar = hVarN;
                    kVar = kVarO;
                    tVar = tVarR;
                    h.c().d(str, a(kVar, tVar, hVar, arrayList), new Throwable[0]);
                }
                if (!arrayListD.isEmpty()) {
                    h.c().d(str, "Running work:\n\n", new Throwable[i10]);
                    h.c().d(str, a(kVar, tVar, hVar, arrayListD), new Throwable[i10]);
                }
                if (!arrayListB.isEmpty()) {
                    h.c().d(str, "Enqueued work:\n\n", new Throwable[i10]);
                    h.c().d(str, a(kVar, tVar, hVar, arrayListB), new Throwable[i10]);
                }
                return new ListenableWorker.a.c();
            } catch (Throwable th2) {
                th = th2;
                cursorI.close();
                sVar.m();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            sVar = sVarB;
        }
    }
}
