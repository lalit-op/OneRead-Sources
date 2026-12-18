package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import p5.h;
import q5.j;
import z5.m;
import z5.s;

/* JADX INFO: loaded from: classes.dex */
public final class d implements q5.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f4442k = h.e("SystemAlarmDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a6.a f4444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f4445c;
    public final q5.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f4446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.work.impl.background.systemalarm.a f4447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f4448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f4449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Intent f4450i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f4451j;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d dVar;
            RunnableC0034d runnableC0034d;
            synchronized (d.this.f4449h) {
                d dVar2 = d.this;
                dVar2.f4450i = (Intent) dVar2.f4449h.get(0);
            }
            Intent intent = d.this.f4450i;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = d.this.f4450i.getIntExtra("KEY_START_ID", 0);
                h hVarC = h.c();
                String str = d.f4442k;
                hVarC.a(str, String.format("Processing command %s, %s", d.this.f4450i, Integer.valueOf(intExtra)), new Throwable[0]);
                PowerManager.WakeLock wakeLockA = m.a(d.this.f4443a, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                try {
                    h.c().a(str, String.format("Acquiring operation wake lock (%s) %s", action, wakeLockA), new Throwable[0]);
                    wakeLockA.acquire();
                    d dVar3 = d.this;
                    dVar3.f4447f.e(intExtra, dVar3.f4450i, dVar3);
                    h.c().a(str, String.format("Releasing operation wake lock (%s) %s", action, wakeLockA), new Throwable[0]);
                    wakeLockA.release();
                    dVar = d.this;
                    runnableC0034d = new RunnableC0034d(dVar);
                } catch (Throwable th2) {
                    try {
                        h hVarC2 = h.c();
                        String str2 = d.f4442k;
                        hVarC2.b(str2, "Unexpected error in onHandleIntent", th2);
                        h.c().a(str2, String.format("Releasing operation wake lock (%s) %s", action, wakeLockA), new Throwable[0]);
                        wakeLockA.release();
                        dVar = d.this;
                        runnableC0034d = new RunnableC0034d(dVar);
                    } catch (Throwable th3) {
                        h.c().a(d.f4442k, String.format("Releasing operation wake lock (%s) %s", action, wakeLockA), new Throwable[0]);
                        wakeLockA.release();
                        d dVar4 = d.this;
                        dVar4.f(new RunnableC0034d(dVar4));
                        throw th3;
                    }
                }
                dVar.f(runnableC0034d);
            }
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f4453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Intent f4454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4455c;

        public b(int i10, Intent intent, d dVar) {
            this.f4453a = dVar;
            this.f4454b = intent;
            this.f4455c = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f4453a.a(this.f4454b, this.f4455c);
        }
    }

    public interface c {
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.d$d, reason: collision with other inner class name */
    public static class RunnableC0034d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f4456a;

        public RunnableC0034d(d dVar) {
            this.f4456a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            d dVar = this.f4456a;
            dVar.getClass();
            h hVarC = h.c();
            String str = d.f4442k;
            hVarC.a(str, "Checking if commands are complete.", new Throwable[0]);
            dVar.b();
            synchronized (dVar.f4449h) {
                if (dVar.f4450i != null) {
                    h.c().a(str, String.format("Removing command %s", dVar.f4450i), new Throwable[0]);
                    if (!((Intent) dVar.f4449h.remove(0)).equals(dVar.f4450i)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    dVar.f4450i = null;
                }
                z5.j jVar = ((a6.b) dVar.f4444b).f163a;
                if (!dVar.f4447f.d() && dVar.f4449h.isEmpty() && !jVar.a()) {
                    h.c().a(str, "No more commands & intents.", new Throwable[0]);
                    c cVar = dVar.f4451j;
                    if (cVar != null) {
                        ((SystemAlarmService) cVar).b();
                    }
                } else if (!dVar.f4449h.isEmpty()) {
                    dVar.g();
                }
            }
        }
    }

    public d(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f4443a = applicationContext;
        this.f4447f = new androidx.work.impl.background.systemalarm.a(applicationContext);
        this.f4445c = new s();
        j jVarC = j.c(context);
        this.f4446e = jVarC;
        q5.c cVar = jVarC.f15432f;
        this.d = cVar;
        this.f4444b = jVarC.d;
        cVar.a(this);
        this.f4449h = new ArrayList();
        this.f4450i = null;
        this.f4448g = new Handler(Looper.getMainLooper());
    }

    public final void a(Intent intent, int i10) {
        h hVarC = h.c();
        String str = f4442k;
        hVarC.a(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(i10)), new Throwable[0]);
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            h.c().f(str, "Unknown command. Ignoring", new Throwable[0]);
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && d()) {
            return;
        }
        intent.putExtra("KEY_START_ID", i10);
        synchronized (this.f4449h) {
            boolean z10 = !this.f4449h.isEmpty();
            this.f4449h.add(intent);
            if (!z10) {
                g();
            }
        }
    }

    public final void b() {
        if (this.f4448g.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    @Override // q5.a
    public final void c(String str, boolean z10) {
        String str2 = androidx.work.impl.background.systemalarm.a.d;
        Intent intent = new Intent(this.f4443a, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z10);
        f(new b(0, intent, this));
    }

    public final boolean d() {
        b();
        synchronized (this.f4449h) {
            Iterator it = this.f4449h.iterator();
            while (it.hasNext()) {
                if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void e() {
        h.c().a(f4442k, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.d.f(this);
        ScheduledExecutorService scheduledExecutorService = this.f4445c.f19759a;
        if (!scheduledExecutorService.isShutdown()) {
            scheduledExecutorService.shutdownNow();
        }
        this.f4451j = null;
    }

    public final void f(Runnable runnable) {
        this.f4448g.post(runnable);
    }

    public final void g() {
        b();
        PowerManager.WakeLock wakeLockA = m.a(this.f4443a, "ProcessCommand");
        try {
            wakeLockA.acquire();
            ((a6.b) this.f4446e.d).a(new a());
        } finally {
            wakeLockA.release();
        }
    }
}
