package q5;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class c implements q5.a, x5.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f15398l = p5.h.e("Processor");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f15400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.work.a f15401c;
    public final a6.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WorkDatabase f15402e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<d> f15405h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f15404g = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f15403f = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f15406i = new HashSet();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f15407j = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PowerManager.WakeLock f15399a = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f15408k = new Object();

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q5.a f15409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f15410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ed.a<Boolean> f15411c;

        public a(q5.a aVar, String str, androidx.work.impl.utils.futures.a aVar2) {
            this.f15409a = aVar;
            this.f15410b = str;
            this.f15411c = aVar2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean zBooleanValue;
            try {
                zBooleanValue = this.f15411c.get().booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                zBooleanValue = true;
            }
            this.f15409a.c(this.f15410b, zBooleanValue);
        }
    }

    public c(Context context, androidx.work.a aVar, a6.b bVar, WorkDatabase workDatabase, List list) {
        this.f15400b = context;
        this.f15401c = aVar;
        this.d = bVar;
        this.f15402e = workDatabase;
        this.f15405h = list;
    }

    public static boolean b(String str, m mVar) {
        boolean zIsDone;
        if (mVar == null) {
            p5.h.c().a(f15398l, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
            return false;
        }
        mVar.f15459s = true;
        mVar.i();
        ed.a<ListenableWorker.a> aVar = mVar.f15458r;
        if (aVar != null) {
            zIsDone = aVar.isDone();
            mVar.f15458r.cancel(true);
        } else {
            zIsDone = false;
        }
        ListenableWorker listenableWorker = mVar.f15446f;
        if (listenableWorker == null || zIsDone) {
            p5.h.c().a(m.t, String.format("WorkSpec %s is already done. Not interrupting.", mVar.f15445e), new Throwable[0]);
        } else {
            listenableWorker.stop();
        }
        p5.h.c().a(f15398l, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
        return true;
    }

    public final void a(q5.a aVar) {
        synchronized (this.f15408k) {
            this.f15407j.add(aVar);
        }
    }

    @Override // q5.a
    public final void c(String str, boolean z10) {
        synchronized (this.f15408k) {
            this.f15404g.remove(str);
            p5.h.c().a(f15398l, String.format("%s %s executed; reschedule = %s", c.class.getSimpleName(), str, Boolean.valueOf(z10)), new Throwable[0]);
            Iterator it = this.f15407j.iterator();
            while (it.hasNext()) {
                ((q5.a) it.next()).c(str, z10);
            }
        }
    }

    public final boolean d(String str) {
        boolean zContains;
        synchronized (this.f15408k) {
            zContains = this.f15406i.contains(str);
        }
        return zContains;
    }

    public final boolean e(String str) {
        boolean z10;
        synchronized (this.f15408k) {
            z10 = this.f15404g.containsKey(str) || this.f15403f.containsKey(str);
        }
        return z10;
    }

    public final void f(q5.a aVar) {
        synchronized (this.f15408k) {
            this.f15407j.remove(aVar);
        }
    }

    public final void g(String str, p5.d dVar) {
        synchronized (this.f15408k) {
            p5.h.c().d(f15398l, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
            m mVar = (m) this.f15404g.remove(str);
            if (mVar != null) {
                if (this.f15399a == null) {
                    PowerManager.WakeLock wakeLockA = z5.m.a(this.f15400b, "ProcessorForegroundLck");
                    this.f15399a = wakeLockA;
                    wakeLockA.acquire();
                }
                this.f15403f.put(str, mVar);
                Intent intentB = androidx.work.impl.foreground.a.b(this.f15400b, str, dVar);
                Context context = this.f15400b;
                Object obj = androidx.core.content.a.f3557a;
                if (Build.VERSION.SDK_INT >= 26) {
                    androidx.core.content.a.f.a(context, intentB);
                } else {
                    context.startService(intentB);
                }
            }
        }
    }

    public final boolean h(String str, WorkerParameters.a aVar) {
        synchronized (this.f15408k) {
            if (e(str)) {
                p5.h.c().a(f15398l, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                return false;
            }
            m.a aVar2 = new m.a(this.f15400b, this.f15401c, this.d, this, this.f15402e, str);
            aVar2.f15465g = this.f15405h;
            if (aVar != null) {
                aVar2.f15466h = aVar;
            }
            m mVar = new m(aVar2);
            androidx.work.impl.utils.futures.a<Boolean> aVar3 = mVar.f15457q;
            aVar3.a(new a(this, str, aVar3), ((a6.b) this.d).f165c);
            this.f15404g.put(str, mVar);
            ((a6.b) this.d).f163a.execute(mVar);
            p5.h.c().a(f15398l, String.format("%s: processing %s", c.class.getSimpleName(), str), new Throwable[0]);
            return true;
        }
    }

    public final void i() {
        synchronized (this.f15408k) {
            if (!(!this.f15403f.isEmpty())) {
                Context context = this.f15400b;
                String str = androidx.work.impl.foreground.a.f4465j;
                Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                intent.setAction("ACTION_STOP_FOREGROUND");
                try {
                    this.f15400b.startService(intent);
                } catch (Throwable th2) {
                    p5.h.c().b(f15398l, "Unable to stop foreground service", th2);
                }
                PowerManager.WakeLock wakeLock = this.f15399a;
                if (wakeLock != null) {
                    wakeLock.release();
                    this.f15399a = null;
                }
            }
        }
    }

    public final boolean j(String str) {
        boolean zB;
        synchronized (this.f15408k) {
            p5.h.c().a(f15398l, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            zB = b(str, (m) this.f15403f.remove(str));
        }
        return zB;
    }

    public final boolean k(String str) {
        boolean zB;
        synchronized (this.f15408k) {
            p5.h.c().a(f15398l, String.format("Processor stopping background work %s", str), new Throwable[0]);
            zB = b(str, (m) this.f15404g.remove(str));
        }
        return zB;
    }
}
