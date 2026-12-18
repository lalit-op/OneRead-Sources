package wd;

import android.app.ActivityManager;
import android.content.Context;
import android.util.Log;
import ce.c.a;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f18577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final be.c f18578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ce.a f18579c;
    public final xd.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final xd.j f18580e;

    public i0(y yVar, be.c cVar, ce.a aVar, xd.c cVar2, xd.j jVar) {
        this.f18577a = yVar;
        this.f18578b = cVar;
        this.f18579c = aVar;
        this.d = cVar2;
        this.f18580e = jVar;
    }

    public static yd.l a(yd.l lVar, xd.c cVar, xd.j jVar) {
        yd.l.a aVar = new yd.l.a(lVar);
        String strB = cVar.f18778b.b();
        if (strB != null) {
            aVar.f19502e = new yd.u(strB);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        ArrayList arrayListC = c(jVar.d.f18806a.getReference().a());
        ArrayList arrayListC2 = c(jVar.f18804e.f18806a.getReference().a());
        if (!arrayListC.isEmpty() || !arrayListC2.isEmpty()) {
            yd.m.a aVarF = lVar.f19497c.f();
            aVarF.f19508b = new yd.c0<>(arrayListC);
            aVarF.f19509c = new yd.c0<>(arrayListC2);
            aVar.f19501c = aVarF.a();
        }
        return aVar.a();
    }

    public static i0 b(Context context, f0 f0Var, be.d dVar, a aVar, xd.c cVar, xd.j jVar, s2.b bVar, com.google.firebase.crashlytics.internal.settings.a aVar2, androidx.appcompat.widget.r rVar) {
        y yVar = new y(context, f0Var, aVar, bVar, aVar2);
        be.c cVar2 = new be.c(dVar, aVar2);
        zd.a aVar3 = ce.a.f5105b;
        j8.v.b(context);
        j8.v vVarA = j8.v.a();
        h8.a aVar4 = new h8.a(ce.a.f5106c, ce.a.d);
        vVarA.getClass();
        Set setUnmodifiableSet = Collections.unmodifiableSet(h8.a.d);
        j8.j.a aVarA = j8.r.a();
        aVarA.b("cct");
        aVarA.f12958b = aVar4.b();
        j8.j jVarA = aVarA.a();
        g8.b bVar2 = new g8.b("json");
        a5.c cVar3 = ce.a.f5107e;
        Set set = setUnmodifiableSet;
        if (set.contains(bVar2)) {
            return new i0(yVar, cVar2, new ce.a(new ce.c(new j8.t(jVarA, bVar2, cVar3, vVarA), aVar2.b(), rVar)), cVar, jVar);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", bVar2, set));
    }

    public static ArrayList c(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                throw new NullPointerException("Null key");
            }
            String str2 = (String) entry.getValue();
            if (str2 == null) {
                throw new NullPointerException("Null value");
            }
            arrayList.add(new yd.e(str, str2));
        }
        Collections.sort(arrayList, new z9.b(4));
        return arrayList;
    }

    public final void d(Throwable th2, Thread thread, String str, String str2, long j10, boolean z10) {
        ActivityManager.RunningAppProcessInfo next;
        boolean zEquals = str2.equals("crash");
        y yVar = this.f18577a;
        Context context = yVar.f18629a;
        int i10 = context.getResources().getConfiguration().orientation;
        ee.b bVar = yVar.d;
        i6.h hVar = new i6.h(th2, bVar);
        yd.l.a aVar = new yd.l.a();
        aVar.f19500b = str2;
        aVar.f19499a = Long.valueOf(j10);
        String str3 = yVar.f18631c.f18533e;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            next = null;
            break;
        }
        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!next.processName.equals(str3));
        Boolean boolValueOf = next != null ? Boolean.valueOf(next.importance != 100) : null;
        Integer numValueOf = Integer.valueOf(i10);
        ArrayList arrayList = new ArrayList();
        arrayList.add(y.e(thread, (StackTraceElement[]) hVar.f12378c, 4));
        if (z10) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(y.e(key, bVar.d(entry.getValue()), 0));
                }
            }
        }
        yd.c0 c0Var = new yd.c0(arrayList);
        yd.p pVarC = y.c(hVar, 0);
        Long l10 = 0L;
        String str4 = l10 == null ? " address" : "";
        if (!str4.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(str4));
        }
        yd.n nVar = new yd.n(c0Var, pVarC, null, new yd.q("0", "0", l10.longValue()), yVar.a());
        String strConcat = numValueOf == null ? "".concat(" uiOrientation") : "";
        if (!strConcat.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strConcat));
        }
        aVar.f19501c = new yd.m(nVar, null, null, boolValueOf, numValueOf.intValue());
        aVar.d = yVar.b(i10);
        this.f18578b.c(a(aVar.a(), this.d, this.f18580e), str, zEquals);
    }

    public final zb.x e(String str, Executor executor) {
        zb.h<z> hVar;
        ArrayList<File> arrayListB = this.f18578b.b();
        ArrayList<z> arrayList = new ArrayList();
        for (File file : arrayListB) {
            try {
                zd.a aVar = be.c.f4778f;
                String strD = be.c.d(file);
                aVar.getClass();
                arrayList.add(new b(zd.a.h(strD), file.getName(), file));
            } catch (IOException e4) {
                Log.w("FirebaseCrashlytics", "Could not load report file " + file + "; deleting", e4);
                file.delete();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (z zVar : arrayList) {
            if (str == null || str.equals(zVar.c())) {
                ce.a aVar2 = this.f18579c;
                boolean z10 = str != null;
                ce.c cVar = aVar2.f5108a;
                synchronized (cVar.f5116f) {
                    hVar = new zb.h<>();
                    if (z10) {
                        ((AtomicInteger) cVar.f5119i.f2473a).getAndIncrement();
                        if (cVar.f5116f.size() < cVar.f5115e) {
                            a0.b bVar = a0.b.O;
                            bVar.h("Enqueueing report: " + zVar.c());
                            bVar.h("Queue size: " + cVar.f5116f.size());
                            cVar.f5117g.execute(cVar.new a(zVar, hVar));
                            bVar.h("Closing task for report: " + zVar.c());
                        } else {
                            cVar.a();
                            String str2 = "Dropping report due to queue being full: " + zVar.c();
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str2, null);
                            }
                            ((AtomicInteger) cVar.f5119i.f2474b).getAndIncrement();
                        }
                        hVar.d(zVar);
                    } else {
                        cVar.b(zVar, hVar);
                    }
                }
                arrayList2.add(hVar.f19910a.h(executor, new s6.b(this, 13)));
            }
        }
        return zb.j.f(arrayList2);
    }
}
