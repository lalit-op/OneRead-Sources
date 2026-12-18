package z5;

import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q5.b f19714a = new q5.b();

    public static void a(q5.j jVar, String str) {
        WorkDatabase workDatabase = jVar.f15430c;
        y5.q qVarQ = workDatabase.q();
        y5.b bVarL = workDatabase.l();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (true) {
            if (linkedList.isEmpty()) {
                break;
            }
            String str2 = (String) linkedList.remove();
            y5.r rVar = (y5.r) qVarQ;
            WorkInfo$State workInfo$StateF = rVar.f(str2);
            if (workInfo$StateF != WorkInfo$State.SUCCEEDED && workInfo$StateF != WorkInfo$State.FAILED) {
                rVar.n(WorkInfo$State.CANCELLED, str2);
            }
            linkedList.addAll(((y5.c) bVarL).a(str2));
        }
        q5.c cVar = jVar.f15432f;
        synchronized (cVar.f15408k) {
            p5.h.c().a(q5.c.f15398l, String.format("Processor cancelling %s", str), new Throwable[0]);
            cVar.f15406i.add(str);
            q5.m mVar = (q5.m) cVar.f15403f.remove(str);
            boolean z10 = mVar != null;
            if (mVar == null) {
                mVar = (q5.m) cVar.f15404g.remove(str);
            }
            q5.c.b(str, mVar);
            if (z10) {
                cVar.i();
            }
        }
        Iterator<q5.d> it = jVar.f15431e.iterator();
        while (it.hasNext()) {
            it.next().d(str);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        q5.b bVar = this.f19714a;
        try {
            b();
            bVar.a(p5.j.f15210a);
        } catch (Throwable th2) {
            bVar.a(new p5.j.a.C0177a(th2));
        }
    }
}
