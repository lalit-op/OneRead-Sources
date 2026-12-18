package r5;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import androidx.work.WorkInfo$State;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p5.h;
import q5.d;
import q5.j;
import y5.p;
import z5.i;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d, u5.c, q5.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f15742i = h.e("GreedyScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f15744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u5.d f15745c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f15746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15747f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f15749h;
    public final HashSet d = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f15748g = new Object();

    public c(Context context, androidx.work.a aVar, a6.b bVar, j jVar) {
        this.f15743a = context;
        this.f15744b = jVar;
        this.f15745c = new u5.d(context, bVar, this);
        this.f15746e = new b(this, aVar.f4393e);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00e3  */
    @Override // q5.d
    public final void a(p... pVarArr) {
        if (this.f15749h == null) {
            this.f15749h = Boolean.valueOf(i.a(this.f15743a, this.f15744b.f15429b));
        }
        if (!this.f15749h.booleanValue()) {
            h.c().d(f15742i, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        if (!this.f15747f) {
            this.f15744b.f15432f.a(this);
            this.f15747f = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (p pVar : pVarArr) {
            long jA = pVar.a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (pVar.f18895b == WorkInfo$State.ENQUEUED) {
                if (jCurrentTimeMillis < jA) {
                    b bVar = this.f15746e;
                    if (bVar != null) {
                        HashMap map = bVar.f15741c;
                        Runnable runnable = (Runnable) map.remove(pVar.f18894a);
                        k2.c cVar = bVar.f15740b;
                        if (runnable != null) {
                            ((Handler) cVar.f13208a).removeCallbacks(runnable);
                        }
                        a aVar = new a(bVar, pVar);
                        map.put(pVar.f18894a, aVar);
                        ((Handler) cVar.f13208a).postDelayed(aVar, pVar.a() - System.currentTimeMillis());
                    }
                } else if (pVar.b()) {
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 23 && pVar.f18902j.f15193c) {
                        h.c().a(f15742i, String.format("Ignoring WorkSpec %s, Requires device idle.", pVar), new Throwable[0]);
                    } else if (i10 < 24) {
                        hashSet.add(pVar);
                        hashSet2.add(pVar.f18894a);
                    } else if (pVar.f18902j.f15197h.f15201a.size() > 0) {
                        h.c().a(f15742i, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", pVar), new Throwable[0]);
                    } else {
                        hashSet.add(pVar);
                        hashSet2.add(pVar.f18894a);
                    }
                } else {
                    h.c().a(f15742i, String.format("Starting work for %s", pVar.f18894a), new Throwable[0]);
                    this.f15744b.g(pVar.f18894a, null);
                }
            }
        }
        synchronized (this.f15748g) {
            if (!hashSet.isEmpty()) {
                h.c().a(f15742i, String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2)), new Throwable[0]);
                this.d.addAll(hashSet);
                this.f15745c.c(this.d);
            }
        }
    }

    @Override // q5.d
    public final boolean b() {
        return false;
    }

    @Override // q5.a
    public final void c(String str, boolean z10) {
        synchronized (this.f15748g) {
            for (p pVar : this.d) {
                if (pVar.f18894a.equals(str)) {
                    h.c().a(f15742i, String.format("Stopping tracking for %s", str), new Throwable[0]);
                    this.d.remove(pVar);
                    this.f15745c.c(this.d);
                    break;
                }
            }
        }
    }

    @Override // q5.d
    public final void d(String str) {
        Runnable runnable;
        Boolean bool = this.f15749h;
        j jVar = this.f15744b;
        if (bool == null) {
            this.f15749h = Boolean.valueOf(i.a(this.f15743a, jVar.f15429b));
        }
        boolean zBooleanValue = this.f15749h.booleanValue();
        String str2 = f15742i;
        if (!zBooleanValue) {
            h.c().d(str2, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        if (!this.f15747f) {
            jVar.f15432f.a(this);
            this.f15747f = true;
        }
        h.c().a(str2, String.format("Cancelling work ID %s", str), new Throwable[0]);
        b bVar = this.f15746e;
        if (bVar != null && (runnable = (Runnable) bVar.f15741c.remove(str)) != null) {
            ((Handler) bVar.f15740b.f13208a).removeCallbacks(runnable);
        }
        jVar.h(str);
    }

    @Override // u5.c
    public final void e(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            h.c().a(f15742i, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.f15744b.h(str);
        }
    }

    @Override // u5.c
    public final void f(List<String> list) {
        for (String str : (ArrayList) list) {
            h.c().a(f15742i, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.f15744b.g(str, null);
        }
    }
}
