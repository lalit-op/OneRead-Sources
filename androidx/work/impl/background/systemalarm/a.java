package androidx.work.impl.background.systemalarm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.NetworkType;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p5.h;
import q5.j;
import y5.g;
import y5.i;
import y5.p;
import y5.r;

/* JADX INFO: loaded from: classes.dex */
public final class a implements q5.a {
    public static final String d = h.e("CommandHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f4428b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4429c = new Object();

    public a(Context context) {
        this.f4427a = context;
    }

    public static Intent a(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent b(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    @Override // q5.a
    public final void c(String str, boolean z10) {
        synchronized (this.f4429c) {
            q5.a aVar = (q5.a) this.f4428b.remove(str);
            if (aVar != null) {
                aVar.c(str, z10);
            }
        }
    }

    public final boolean d() {
        boolean z10;
        synchronized (this.f4429c) {
            z10 = !this.f4428b.isEmpty();
        }
        return z10;
    }

    public final void e(int i10, Intent intent, d dVar) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            h.c().a(d, String.format("Handling constraints changed %s", intent), new Throwable[0]);
            b bVar = new b(this.f4427a, i10, dVar);
            ArrayList<p> arrayListE = ((r) dVar.f4446e.f15430c.q()).e();
            String str = ConstraintProxy.f4419a;
            Iterator it = arrayListE.iterator();
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            while (it.hasNext()) {
                p5.b bVar2 = ((p) it.next()).f18902j;
                z10 |= bVar2.d;
                z11 |= bVar2.f15192b;
                z12 |= bVar2.f15194e;
                z13 |= bVar2.f15191a != NetworkType.NOT_REQUIRED;
                if (z10 && z11 && z12 && z13) {
                    break;
                }
            }
            String str2 = ConstraintProxyUpdateReceiver.f4420a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            Context context = bVar.f4430a;
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z10).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z11).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z12).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z13);
            context.sendBroadcast(intent2);
            u5.d dVar2 = bVar.f4432c;
            dVar2.c(arrayListE);
            ArrayList arrayList = new ArrayList(arrayListE.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (p pVar : arrayListE) {
                String str3 = pVar.f18894a;
                if (jCurrentTimeMillis >= pVar.a() && (!pVar.b() || dVar2.a(str3))) {
                    arrayList.add(pVar);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str4 = ((p) it2.next()).f18894a;
                Intent intentA = a(context, str4);
                h.c().a(b.d, String.format("Creating a delay_met command for workSpec with id (%s)", str4), new Throwable[0]);
                dVar.f(new d.b(bVar.f4431b, intentA, dVar));
            }
            dVar2.d();
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            h.c().a(d, String.format("Handling reschedule %s, %s", intent, Integer.valueOf(i10)), new Throwable[0]);
            dVar.f4446e.f();
            return;
        }
        Bundle extras = intent.getExtras();
        if (!((extras == null || extras.isEmpty() || extras.get(new String[]{"KEY_WORKSPEC_ID"}[0]) == null) ? false : true)) {
            h.c().b(d, String.format("Invalid request for %s, requires %s.", action, "KEY_WORKSPEC_ID"), new Throwable[0]);
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
            String str5 = d;
            h.c().a(str5, String.format("Handling schedule work for %s", string), new Throwable[0]);
            WorkDatabase workDatabase = dVar.f4446e.f15430c;
            workDatabase.c();
            try {
                p pVarI = ((r) workDatabase.q()).i(string);
                if (pVarI == null) {
                    h.c().f(str5, "Skipping scheduling " + string + " because it's no longer in the DB", new Throwable[0]);
                } else if (pVarI.f18895b.isFinished()) {
                    h.c().f(str5, "Skipping scheduling " + string + "because it is finished.", new Throwable[0]);
                } else {
                    long jA = pVarI.a();
                    boolean zB = pVarI.b();
                    Context context2 = this.f4427a;
                    j jVar = dVar.f4446e;
                    if (zB) {
                        h.c().a(str5, String.format("Opportunistically setting an alarm for %s at %s", string, Long.valueOf(jA)), new Throwable[0]);
                        s5.a.b(context2, jVar, string, jA);
                        Intent intent3 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                        intent3.setAction("ACTION_CONSTRAINTS_CHANGED");
                        dVar.f(new d.b(i10, intent3, dVar));
                    } else {
                        h.c().a(str5, String.format("Setting up Alarms for %s at %s", string, Long.valueOf(jA)), new Throwable[0]);
                        s5.a.b(context2, jVar, string, jA);
                    }
                    workDatabase.j();
                }
                return;
            } finally {
                workDatabase.g();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            Bundle extras2 = intent.getExtras();
            synchronized (this.f4429c) {
                String string2 = extras2.getString("KEY_WORKSPEC_ID");
                h hVarC = h.c();
                String str6 = d;
                hVarC.a(str6, String.format("Handing delay met for %s", string2), new Throwable[0]);
                if (this.f4428b.containsKey(string2)) {
                    h.c().a(str6, String.format("WorkSpec %s is already being handled for ACTION_DELAY_MET", string2), new Throwable[0]);
                } else {
                    c cVar = new c(this.f4427a, i10, string2, dVar);
                    this.f4428b.put(string2, cVar);
                    cVar.d();
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                h.c().f(d, String.format("Ignoring intent %s", intent), new Throwable[0]);
                return;
            }
            Bundle extras3 = intent.getExtras();
            String string3 = extras3.getString("KEY_WORKSPEC_ID");
            boolean z14 = extras3.getBoolean("KEY_NEEDS_RESCHEDULE");
            h.c().a(d, String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(i10)), new Throwable[0]);
            c(string3, z14);
            return;
        }
        String string4 = intent.getExtras().getString("KEY_WORKSPEC_ID");
        h.c().a(d, String.format("Handing stopWork work for %s", string4), new Throwable[0]);
        dVar.f4446e.h(string4);
        String str7 = s5.a.f16008a;
        i iVar = (i) dVar.f4446e.f15430c.n();
        g gVarA = iVar.a(string4);
        if (gVarA != null) {
            s5.a.a(gVarA.f18881b, string4, this.f4427a);
            h.c().a(s5.a.f16008a, String.format("Removing SystemIdInfo for workSpecId (%s)", string4), new Throwable[0]);
            iVar.b(string4);
        }
        dVar.c(string4, false);
    }
}
