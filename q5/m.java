package q5;

import a5.s;
import android.content.Context;
import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.work.ListenableWorker;
import androidx.work.WorkInfo$State;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import p5.n;
import y5.o;
import y5.p;
import y5.q;
import y5.r;
import y5.t;
import y5.u;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {
    public static final String t = p5.h.e("WorkerWrapper");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<d> f15444c;
    public final WorkerParameters.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p f15445e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a6.a f15447g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.work.a f15449i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final x5.a f15450j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final WorkDatabase f15451k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q f15452l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final y5.b f15453m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final t f15454n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f15455o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f15456p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile boolean f15459s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ListenableWorker.a f15448h = new ListenableWorker.a.C0031a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final androidx.work.impl.utils.futures.a<Boolean> f15457q = new androidx.work.impl.utils.futures.a<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ed.a<ListenableWorker.a> f15458r = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ListenableWorker f15446f = null;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f15460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final x5.a f15461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a6.a f15462c;
        public final androidx.work.a d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final WorkDatabase f15463e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f15464f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<d> f15465g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public WorkerParameters.a f15466h = new WorkerParameters.a();

        public a(Context context, androidx.work.a aVar, a6.a aVar2, x5.a aVar3, WorkDatabase workDatabase, String str) {
            this.f15460a = context.getApplicationContext();
            this.f15462c = aVar2;
            this.f15461b = aVar3;
            this.d = aVar;
            this.f15463e = workDatabase;
            this.f15464f = str;
        }
    }

    public m(a aVar) {
        this.f15442a = aVar.f15460a;
        this.f15447g = aVar.f15462c;
        this.f15450j = aVar.f15461b;
        this.f15443b = aVar.f15464f;
        this.f15444c = aVar.f15465g;
        this.d = aVar.f15466h;
        this.f15449i = aVar.d;
        WorkDatabase workDatabase = aVar.f15463e;
        this.f15451k = workDatabase;
        this.f15452l = workDatabase.q();
        this.f15453m = workDatabase.l();
        this.f15454n = workDatabase.r();
    }

    public final void a(ListenableWorker.a aVar) {
        boolean z10 = aVar instanceof ListenableWorker.a.c;
        String str = t;
        if (z10) {
            p5.h.c().d(str, String.format("Worker result SUCCESS for %s", this.f15456p), new Throwable[0]);
            if (!this.f15445e.c()) {
                y5.b bVar = this.f15453m;
                String str2 = this.f15443b;
                q qVar = this.f15452l;
                WorkDatabase workDatabase = this.f15451k;
                workDatabase.c();
                try {
                    ((r) qVar).n(WorkInfo$State.SUCCEEDED, str2);
                    ((r) qVar).l(str2, ((ListenableWorker.a.c) this.f15448h).f4371a);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    for (String str3 : ((y5.c) bVar).a(str2)) {
                        if (((r) qVar).f(str3) == WorkInfo$State.BLOCKED && ((y5.c) bVar).b(str3)) {
                            p5.h.c().d(str, String.format("Setting status to enqueued for %s", str3), new Throwable[0]);
                            ((r) qVar).n(WorkInfo$State.ENQUEUED, str3);
                            ((r) qVar).m(jCurrentTimeMillis, str3);
                        }
                    }
                    workDatabase.j();
                    return;
                } finally {
                    workDatabase.g();
                    f(false);
                }
            }
        } else if (aVar instanceof ListenableWorker.a.b) {
            p5.h.c().d(str, String.format("Worker result RETRY for %s", this.f15456p), new Throwable[0]);
            d();
            return;
        } else {
            p5.h.c().d(str, String.format("Worker result FAILURE for %s", this.f15456p), new Throwable[0]);
            if (!this.f15445e.c()) {
                h();
                return;
            }
        }
        e();
    }

    public final void b(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            r rVar = (r) this.f15452l;
            if (rVar.f(str2) != WorkInfo$State.CANCELLED) {
                rVar.n(WorkInfo$State.FAILED, str2);
            }
            linkedList.addAll(((y5.c) this.f15453m).a(str2));
        }
    }

    public final void c() {
        boolean zI = i();
        String str = this.f15443b;
        WorkDatabase workDatabase = this.f15451k;
        if (!zI) {
            workDatabase.c();
            try {
                WorkInfo$State workInfo$StateF = ((r) this.f15452l).f(str);
                o oVar = (o) workDatabase.p();
                RoomDatabase roomDatabase = oVar.f18891a;
                roomDatabase.b();
                o.b bVar = oVar.f18893c;
                d5.e eVarA = bVar.a();
                if (str == null) {
                    eVarA.E(1);
                } else {
                    eVarA.j(1, str);
                }
                roomDatabase.c();
                try {
                    eVarA.k();
                    roomDatabase.j();
                    roomDatabase.g();
                    bVar.c(eVarA);
                    if (workInfo$StateF == null) {
                        f(false);
                    } else if (workInfo$StateF == WorkInfo$State.RUNNING) {
                        a(this.f15448h);
                    } else if (!workInfo$StateF.isFinished()) {
                        d();
                    }
                    workDatabase.j();
                    workDatabase.g();
                } catch (Throwable th2) {
                    roomDatabase.g();
                    bVar.c(eVarA);
                    throw th2;
                }
            } catch (Throwable th3) {
                workDatabase.g();
                throw th3;
            }
        }
        List<d> list = this.f15444c;
        if (list != null) {
            Iterator<d> it = list.iterator();
            while (it.hasNext()) {
                it.next().d(str);
            }
            e.a(this.f15449i, workDatabase, list);
        }
    }

    public final void d() {
        String str = this.f15443b;
        q qVar = this.f15452l;
        WorkDatabase workDatabase = this.f15451k;
        workDatabase.c();
        try {
            ((r) qVar).n(WorkInfo$State.ENQUEUED, str);
            ((r) qVar).m(System.currentTimeMillis(), str);
            ((r) qVar).k(-1L, str);
            workDatabase.j();
        } finally {
            workDatabase.g();
            f(true);
        }
    }

    public final void e() {
        String str = this.f15443b;
        q qVar = this.f15452l;
        WorkDatabase workDatabase = this.f15451k;
        workDatabase.c();
        try {
            ((r) qVar).m(System.currentTimeMillis(), str);
            ((r) qVar).n(WorkInfo$State.ENQUEUED, str);
            r rVar = (r) qVar;
            RoomDatabase roomDatabase = rVar.f18913a;
            roomDatabase.b();
            r.f fVar = rVar.f18918g;
            d5.e eVarA = fVar.a();
            if (str == null) {
                eVarA.E(1);
            } else {
                eVarA.j(1, str);
            }
            roomDatabase.c();
            try {
                eVarA.k();
                roomDatabase.j();
                roomDatabase.g();
                fVar.c(eVarA);
                ((r) qVar).k(-1L, str);
                workDatabase.j();
                workDatabase.g();
                f(false);
            } catch (Throwable th2) {
                roomDatabase.g();
                fVar.c(eVarA);
                throw th2;
            }
        } catch (Throwable th3) {
            workDatabase.g();
            f(false);
            throw th3;
        }
    }

    public final void f(boolean z10) {
        ListenableWorker listenableWorker;
        this.f15451k.c();
        try {
            r rVar = (r) this.f15451k.q();
            rVar.getClass();
            s sVarB = s.b(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
            RoomDatabase roomDatabase = rVar.f18913a;
            roomDatabase.b();
            Cursor cursorI = roomDatabase.i(sVarB);
            try {
                boolean z11 = cursorI.moveToFirst() && cursorI.getInt(0) != 0;
                cursorI.close();
                sVarB.m();
                if (!z11) {
                    z5.g.a(this.f15442a, RescheduleReceiver.class, false);
                }
                if (z10) {
                    ((r) this.f15452l).n(WorkInfo$State.ENQUEUED, this.f15443b);
                    ((r) this.f15452l).k(-1L, this.f15443b);
                }
                if (this.f15445e != null && (listenableWorker = this.f15446f) != null && listenableWorker.isRunInForeground()) {
                    x5.a aVar = this.f15450j;
                    String str = this.f15443b;
                    c cVar = (c) aVar;
                    synchronized (cVar.f15408k) {
                        cVar.f15403f.remove(str);
                        cVar.i();
                    }
                }
                this.f15451k.j();
                this.f15451k.g();
                this.f15457q.i(Boolean.valueOf(z10));
            } catch (Throwable th2) {
                cursorI.close();
                sVarB.m();
                throw th2;
            }
        } catch (Throwable th3) {
            this.f15451k.g();
            throw th3;
        }
    }

    public final void g() {
        r rVar = (r) this.f15452l;
        String str = this.f15443b;
        WorkInfo$State workInfo$StateF = rVar.f(str);
        WorkInfo$State workInfo$State = WorkInfo$State.RUNNING;
        String str2 = t;
        if (workInfo$StateF == workInfo$State) {
            p5.h.c().a(str2, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", str), new Throwable[0]);
            f(true);
        } else {
            p5.h.c().a(str2, String.format("Status for %s is %s; not doing any work", str, workInfo$StateF), new Throwable[0]);
            f(false);
        }
    }

    public final void h() {
        String str = this.f15443b;
        WorkDatabase workDatabase = this.f15451k;
        workDatabase.c();
        try {
            b(str);
            ((r) this.f15452l).l(str, ((ListenableWorker.a.C0031a) this.f15448h).f4370a);
            workDatabase.j();
        } finally {
            workDatabase.g();
            f(false);
        }
    }

    public final boolean i() {
        if (!this.f15459s) {
            return false;
        }
        p5.h.c().a(t, String.format("Work interrupted for %s", this.f15456p), new Throwable[0]);
        WorkInfo$State workInfo$StateF = ((r) this.f15452l).f(this.f15443b);
        if (workInfo$StateF == null) {
            f(false);
        } else {
            f(!workInfo$StateF.isFinished());
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ad A[Catch: all -> 0x02ce, TryCatch #3 {all -> 0x02ce, blocks: (B:14:0x0050, B:17:0x005d, B:38:0x00e2, B:18:0x0074, B:20:0x007a, B:21:0x0098, B:23:0x009e, B:25:0x00a4, B:40:0x00ea, B:30:0x00ad, B:35:0x00c0, B:37:0x00c8), top: B:110:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    @Override // java.lang.Runnable
    public final void run() {
        p pVar;
        boolean z10;
        p5.f fVar;
        androidx.work.b bVarA;
        boolean z11;
        u uVar = (u) this.f15454n;
        String str = this.f15443b;
        ArrayList<String> arrayListA = uVar.a(str);
        this.f15455o = arrayListA;
        StringBuilder sbF = alldocumentreader.office.viewer.filereader.utils.d.f("Work [ id=", str, ", tags={ ");
        boolean z12 = true;
        for (String str2 : arrayListA) {
            if (z12) {
                z12 = false;
            } else {
                sbF.append(", ");
            }
            sbF.append(str2);
        }
        sbF.append(" } ]");
        this.f15456p = sbF.toString();
        q qVar = this.f15452l;
        if (i()) {
            return;
        }
        WorkDatabase workDatabase = this.f15451k;
        workDatabase.c();
        try {
            p pVarI = ((r) qVar).i(str);
            this.f15445e = pVarI;
            String str3 = t;
            if (pVarI != null) {
                WorkInfo$State workInfo$State = pVarI.f18895b;
                WorkInfo$State workInfo$State2 = WorkInfo$State.ENQUEUED;
                if (workInfo$State == workInfo$State2) {
                    if (pVarI.c()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        pVar = this.f15445e;
                        if (pVar.f18906n == 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (!z10) {
                            p5.h.c().a(str3, String.format("Delaying execution for %s because it is being executed before schedule.", this.f15445e.f18896c), new Throwable[0]);
                            f(true);
                        }
                    } else {
                        p pVar2 = this.f15445e;
                        if (pVar2.f18895b == workInfo$State2 && pVar2.f18903k > 0) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            pVar = this.f15445e;
                            if (pVar.f18906n == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!z10 && jCurrentTimeMillis2 < pVar.a()) {
                                p5.h.c().a(str3, String.format("Delaying execution for %s because it is being executed before schedule.", this.f15445e.f18896c), new Throwable[0]);
                                f(true);
                            }
                        }
                    }
                    workDatabase.j();
                    workDatabase.g();
                    boolean zC = this.f15445e.c();
                    androidx.work.a aVar = this.f15449i;
                    if (!zC) {
                        p5.g gVar = aVar.d;
                        String str4 = this.f15445e.d;
                        gVar.getClass();
                        String str5 = p5.f.f15207a;
                        try {
                            fVar = (p5.f) Class.forName(str4).newInstance();
                        } catch (Exception e4) {
                            p5.h.c().b(p5.f.f15207a, a.a.d("Trouble instantiating + ", str4), e4);
                            fVar = null;
                        }
                        if (fVar == null) {
                            p5.h.c().b(str3, String.format("Could not create Input Merger %s", this.f15445e.d), new Throwable[0]);
                        } else {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(this.f15445e.f18897e);
                            r rVar = (r) qVar;
                            rVar.getClass();
                            s sVarB = s.b(1, "SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                            if (str == null) {
                                sVarB.E(1);
                            } else {
                                sVarB.j(1, str);
                            }
                            RoomDatabase roomDatabase = rVar.f18913a;
                            roomDatabase.b();
                            Cursor cursorI = roomDatabase.i(sVarB);
                            try {
                                ArrayList arrayList2 = new ArrayList(cursorI.getCount());
                                while (cursorI.moveToNext()) {
                                    arrayList2.add(androidx.work.b.a(cursorI.getBlob(0)));
                                }
                                cursorI.close();
                                sVarB.m();
                                arrayList.addAll(arrayList2);
                                bVarA = fVar.a(arrayList);
                            } catch (Throwable th2) {
                                cursorI.close();
                                sVarB.m();
                                throw th2;
                            }
                        }
                        h();
                        return;
                    }
                    bVarA = this.f15445e.f18897e;
                    androidx.work.b bVar = bVarA;
                    UUID uuidFromString = UUID.fromString(str);
                    ArrayList arrayList3 = this.f15455o;
                    WorkerParameters.a aVar2 = this.d;
                    int i10 = this.f15445e.f18903k;
                    ExecutorService executorService = aVar.f4390a;
                    a6.a aVar3 = this.f15447g;
                    n nVar = aVar.f4392c;
                    a6.a aVar4 = this.f15447g;
                    WorkerParameters workerParameters = new WorkerParameters(uuidFromString, bVar, arrayList3, aVar2, i10, executorService, aVar3, nVar, new z5.r(workDatabase, aVar4), new z5.p(workDatabase, this.f15450j, aVar4));
                    if (this.f15446f == null) {
                        this.f15446f = nVar.a(this.f15442a, this.f15445e.f18896c, workerParameters);
                    }
                    ListenableWorker listenableWorker = this.f15446f;
                    if (listenableWorker == null) {
                        p5.h.c().b(str3, String.format("Could not create Worker %s", this.f15445e.f18896c), new Throwable[0]);
                    } else {
                        if (!listenableWorker.isUsed()) {
                            this.f15446f.setUsed();
                            workDatabase.c();
                            try {
                                if (((r) qVar).f(str) == WorkInfo$State.ENQUEUED) {
                                    ((r) qVar).n(WorkInfo$State.RUNNING, str);
                                    r rVar2 = (r) qVar;
                                    RoomDatabase roomDatabase2 = rVar2.f18913a;
                                    roomDatabase2.b();
                                    r.e eVar = rVar2.f18917f;
                                    d5.e eVarA = eVar.a();
                                    if (str == null) {
                                        eVarA.E(1);
                                    } else {
                                        eVarA.j(1, str);
                                    }
                                    roomDatabase2.c();
                                    try {
                                        eVarA.k();
                                        roomDatabase2.j();
                                        roomDatabase2.g();
                                        eVar.c(eVarA);
                                        z11 = true;
                                    } catch (Throwable th3) {
                                        roomDatabase2.g();
                                        eVar.c(eVarA);
                                        throw th3;
                                    }
                                } else {
                                    z11 = false;
                                }
                                workDatabase.j();
                                workDatabase.g();
                                if (!z11) {
                                    g();
                                    return;
                                }
                                if (i()) {
                                    return;
                                }
                                androidx.work.impl.utils.futures.a aVar5 = new androidx.work.impl.utils.futures.a();
                                z5.n nVar2 = new z5.n(this.f15442a, this.f15445e, this.f15446f, workerParameters.f4386j, this.f15447g);
                                a6.b bVar2 = (a6.b) aVar4;
                                bVar2.f165c.execute(nVar2);
                                androidx.work.impl.utils.futures.a<Void> aVar6 = nVar2.f19736a;
                                aVar6.a(new k(this, aVar6, aVar5), bVar2.f165c);
                                aVar5.a(new l(this, aVar5, this.f15456p), bVar2.f163a);
                                return;
                            } catch (Throwable th4) {
                                workDatabase.g();
                                throw th4;
                            }
                        }
                        p5.h.c().b(str3, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.f15445e.f18896c), new Throwable[0]);
                    }
                    h();
                    return;
                }
                g();
                workDatabase.j();
                p5.h.c().a(str3, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.f15445e.f18896c), new Throwable[0]);
                workDatabase.g();
            }
            p5.h.c().b(str3, String.format("Didn't find WorkSpec for id %s", str), new Throwable[0]);
            f(false);
            workDatabase.j();
            workDatabase.g();
        } catch (Throwable th5) {
            workDatabase.g();
            throw th5;
        }
    }
}
