package z5;

import android.database.Cursor;
import android.os.Build;
import android.text.TextUtils;
import androidx.room.RoomDatabase;
import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import y5.t;
import y5.u;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f19715c = p5.h.e("EnqueueRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q5.f f19716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q5.b f19717b = new q5.b();

    public e(q5.f fVar) {
        this.f19716a = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x020a  */
    /* JADX WARN: Code duplicated, block: B:137:0x025b  */
    /* JADX WARN: Code duplicated, block: B:139:0x025f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0273 A[Catch: ClassNotFoundException -> 0x0287, TRY_LEAVE, TryCatch #0 {ClassNotFoundException -> 0x0287, blocks: (B:142:0x0267, B:143:0x026d, B:145:0x0273), top: B:201:0x0267 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x028b A[PHI: r6
  0x028b: PHI (r6v13 q5.j) = (r6v9 q5.j), (r6v15 q5.j) binds: [B:151:0x0289, B:136:0x0258] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:154:0x029d  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:160:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:163:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:164:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:169:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:171:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:180:0x033f  */
    /* JADX WARN: Code duplicated, block: B:187:0x036f  */
    /* JADX WARN: Code duplicated, block: B:231:0x0397 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x0288 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:? A[LOOP:7: B:143:0x026d->B:237:?, LOOP_END, SYNTHETIC] */
    public static boolean a(q5.f fVar) throws Throwable {
        boolean zA;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        q5.j jVar;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        int i10;
        boolean z19;
        q5.j jVar2;
        boolean z20;
        Class<?> cls;
        Iterator<q5.d> it;
        boolean z21;
        RoomDatabase roomDatabase;
        UUID uuid;
        RoomDatabase roomDatabase2;
        RoomDatabase roomDatabase3;
        int length;
        int i11;
        RoomDatabase roomDatabase4;
        String str;
        boolean z22;
        List listEmptyList;
        boolean z23;
        List<q5.f> list = fVar.f15419g;
        String str2 = f19715c;
        if (list != null) {
            zA = false;
            for (q5.f fVar2 : list) {
                if (fVar2.f15420h) {
                    p5.h.c().f(str2, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", fVar2.f15417e)), new Throwable[0]);
                } else {
                    zA |= a(fVar2);
                }
            }
        } else {
            zA = false;
        }
        String[] strArr = (String[]) q5.f.b(fVar).toArray(new String[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        q5.j jVar3 = fVar.f15414a;
        WorkDatabase workDatabase = jVar3.f15430c;
        boolean z24 = strArr != null && strArr.length > 0;
        if (z24) {
            int length2 = strArr.length;
            int i12 = 0;
            z10 = true;
            z11 = false;
            z12 = false;
            while (true) {
                if (i12 < length2) {
                    String str3 = strArr[i12];
                    y5.p pVarI = ((y5.r) workDatabase.q()).i(str3);
                    if (pVarI == null) {
                        p5.h.c().b(str2, String.format("Prerequisite %s doesn't exist; not enqueuing", str3), new Throwable[0]);
                    } else {
                        WorkInfo$State workInfo$State = pVarI.f18895b;
                        z10 &= workInfo$State == WorkInfo$State.SUCCEEDED;
                        if (workInfo$State == WorkInfo$State.FAILED) {
                            z12 = true;
                        } else if (workInfo$State == WorkInfo$State.CANCELLED) {
                            z11 = true;
                        }
                        i12++;
                    }
                }
                z14 = zA;
                z18 = true;
                z17 = false;
                fVar.f15420h = z18;
                return z14 | z17;
            }
        }
        z10 = true;
        z11 = false;
        z12 = false;
        String str4 = fVar.f15415b;
        boolean z25 = !TextUtils.isEmpty(str4);
        if (z25 && !z24) {
            ArrayList arrayListJ = ((y5.r) workDatabase.q()).j(str4);
            if (arrayListJ.isEmpty()) {
                z13 = z25;
                z14 = zA;
                jVar = jVar3;
                z15 = z24;
            } else {
                ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.APPEND;
                ExistingWorkPolicy existingWorkPolicy2 = fVar.f15416c;
                if (existingWorkPolicy2 == existingWorkPolicy || existingWorkPolicy2 == ExistingWorkPolicy.APPEND_OR_REPLACE) {
                    y5.b bVarL = workDatabase.l();
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = arrayListJ.iterator();
                    while (it2.hasNext()) {
                        Iterator it3 = it2;
                        y5.p.a aVar = (y5.p.a) it2.next();
                        boolean z26 = zA;
                        String str5 = aVar.f18911a;
                        boolean z27 = z25;
                        y5.c cVar = (y5.c) bVarL;
                        cVar.getClass();
                        y5.b bVar = bVarL;
                        q5.j jVar4 = jVar3;
                        a5.s sVarB = a5.s.b(1, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                        if (str5 == null) {
                            sVarB.E(1);
                        } else {
                            sVarB.j(1, str5);
                        }
                        RoomDatabase roomDatabase5 = cVar.f18874a;
                        roomDatabase5.b();
                        Cursor cursorI = roomDatabase5.i(sVarB);
                        try {
                            boolean z28 = cursorI.moveToFirst() && cursorI.getInt(0) != 0;
                            cursorI.close();
                            sVarB.m();
                            if (!z28) {
                                WorkInfo$State workInfo$State2 = aVar.f18912b;
                                boolean z29 = (workInfo$State2 == WorkInfo$State.SUCCEEDED) & z10;
                                if (workInfo$State2 == WorkInfo$State.FAILED) {
                                    z23 = z11;
                                    z12 = true;
                                } else {
                                    z23 = workInfo$State2 == WorkInfo$State.CANCELLED ? true : z11;
                                }
                                arrayList.add(aVar.f18911a);
                                z11 = z23;
                                z10 = z29;
                            }
                            bVarL = bVar;
                            it2 = it3;
                            zA = z26;
                            z25 = z27;
                            jVar3 = jVar4;
                        } catch (Throwable th2) {
                            cursorI.close();
                            sVarB.m();
                            throw th2;
                        }
                    }
                    z13 = z25;
                    z14 = zA;
                    jVar = jVar3;
                    if (existingWorkPolicy2 == ExistingWorkPolicy.APPEND_OR_REPLACE && (z11 || z12)) {
                        y5.r rVar = (y5.r) workDatabase.q();
                        Iterator it4 = rVar.j(str4).iterator();
                        while (it4.hasNext()) {
                            rVar.a(((y5.p.a) it4.next()).f18911a);
                        }
                        z22 = false;
                        z12 = false;
                        listEmptyList = Collections.emptyList();
                    } else {
                        z22 = z11;
                        listEmptyList = arrayList;
                    }
                    strArr = (String[]) listEmptyList.toArray(strArr);
                    z11 = z22;
                    z15 = strArr.length > 0;
                } else {
                    if (existingWorkPolicy2 == ExistingWorkPolicy.KEEP) {
                        Iterator it5 = arrayListJ.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                WorkInfo$State workInfo$State3 = ((y5.p.a) it5.next()).f18912b;
                                boolean z30 = z24;
                                if (workInfo$State3 == WorkInfo$State.ENQUEUED || workInfo$State3 == WorkInfo$State.RUNNING) {
                                    z14 = zA;
                                    z18 = true;
                                    z17 = false;
                                    fVar.f15420h = z18;
                                    return z14 | z17;
                                }
                                z24 = z30;
                            }
                        }
                    }
                    boolean z31 = z24;
                    new c(jVar3, str4).run();
                    y5.q qVarQ = workDatabase.q();
                    Iterator it6 = arrayListJ.iterator();
                    while (it6.hasNext()) {
                        ((y5.r) qVarQ).a(((y5.p.a) it6.next()).f18911a);
                    }
                    z13 = z25;
                    z14 = zA;
                    jVar = jVar3;
                    z15 = z31;
                    z16 = true;
                }
            }
            z16 = false;
        } else {
            z13 = z25;
            z14 = zA;
            jVar = jVar3;
            z15 = z24;
            z16 = false;
        }
        for (p5.m mVar : fVar.d) {
            y5.p pVar = mVar.f15214b;
            try {
                if (!z15 || z10) {
                    if (pVar.c()) {
                        pVar.f18906n = 0L;
                    } else {
                        pVar.f18906n = jCurrentTimeMillis;
                    }
                    i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 23 || i10 > 25) {
                        if (i10 <= 22) {
                            try {
                                cls = Class.forName("androidx.work.impl.background.gcm.GcmScheduler");
                                jVar2 = jVar;
                                try {
                                    it = jVar2.f15431e.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            z20 = false;
                                            break;
                                        }
                                        if (cls.isAssignableFrom(it.next().getClass())) {
                                            z20 = true;
                                            break;
                                        }
                                    }
                                } catch (ClassNotFoundException unused) {
                                }
                            } catch (ClassNotFoundException unused2) {
                                jVar2 = jVar;
                            }
                            if (z20) {
                                z19 = z16;
                            }
                        } else {
                            z19 = z16;
                            jVar2 = jVar;
                        }
                        if (pVar.f18895b == WorkInfo$State.ENQUEUED) {
                            z21 = true;
                        } else {
                            z21 = z19;
                        }
                        y5.r rVar2 = (y5.r) workDatabase.q();
                        roomDatabase = rVar2.f18913a;
                        roomDatabase.b();
                        roomDatabase.c();
                        rVar2.f18914b.f(pVar);
                        roomDatabase.j();
                        roomDatabase.g();
                        uuid = mVar.f15213a;
                        if (z15) {
                            length = strArr.length;
                            i11 = 0;
                            while (i11 < length) {
                                String[] strArr2 = strArr;
                                boolean z32 = z21;
                                y5.a aVar2 = new y5.a(uuid.toString(), strArr[i11]);
                                y5.c cVar2 = (y5.c) workDatabase.l();
                                roomDatabase4 = cVar2.f18874a;
                                roomDatabase4.b();
                                roomDatabase4.c();
                                try {
                                    cVar2.f18875b.f(aVar2);
                                    roomDatabase4.j();
                                    roomDatabase4.g();
                                    i11++;
                                    z21 = z32;
                                    strArr = strArr2;
                                } catch (Throwable th3) {
                                    roomDatabase4.g();
                                    throw th3;
                                }
                            }
                        }
                        String[] strArr3 = strArr;
                        boolean z33 = z21;
                        for (String str6 : mVar.f15215c) {
                            t tVarR = workDatabase.r();
                            y5.s sVar = new y5.s(str6, uuid.toString());
                            u uVar = (u) tVarR;
                            roomDatabase3 = uVar.f18923a;
                            roomDatabase3.b();
                            roomDatabase3.c();
                            try {
                                uVar.f18924b.f(sVar);
                                roomDatabase3.j();
                                roomDatabase3.g();
                            } catch (Throwable th4) {
                                roomDatabase3.g();
                                throw th4;
                            }
                        }
                        if (z13) {
                            y5.k kVarO = workDatabase.o();
                            y5.j jVar5 = new y5.j(str4, uuid.toString());
                            y5.l lVar = (y5.l) kVarO;
                            roomDatabase2 = lVar.f18887a;
                            roomDatabase2.b();
                            roomDatabase2.c();
                            try {
                                lVar.f18888b.f(jVar5);
                                roomDatabase2.j();
                                roomDatabase2.g();
                            } catch (Throwable th5) {
                                roomDatabase2.g();
                                throw th5;
                            }
                        }
                        jVar = jVar2;
                        jCurrentTimeMillis = jCurrentTimeMillis;
                        z16 = z33;
                        strArr = strArr3;
                    } else {
                        jVar2 = jVar;
                    }
                    p5.b bVar2 = pVar.f18902j;
                    str = pVar.f18896c;
                    z19 = z16;
                    if (!str.equals(ConstraintTrackingWorker.class.getName()) && (bVar2.d || bVar2.f15194e)) {
                        androidx.work.b.a aVar3 = new androidx.work.b.a();
                        aVar3.a(pVar.f18897e.f4399a);
                        HashMap map = aVar3.f4400a;
                        map.put("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
                        pVar.f18896c = ConstraintTrackingWorker.class.getName();
                        androidx.work.b bVar3 = new androidx.work.b(map);
                        androidx.work.b.b(bVar3);
                        pVar.f18897e = bVar3;
                    }
                    if (pVar.f18895b == WorkInfo$State.ENQUEUED) {
                        z21 = true;
                    } else {
                        z21 = z19;
                    }
                    y5.r rVar3 = (y5.r) workDatabase.q();
                    roomDatabase = rVar3.f18913a;
                    roomDatabase.b();
                    roomDatabase.c();
                    rVar3.f18914b.f(pVar);
                    roomDatabase.j();
                    roomDatabase.g();
                    uuid = mVar.f15213a;
                    if (z15) {
                        length = strArr.length;
                        i11 = 0;
                        while (i11 < length) {
                            String[] strArr4 = strArr;
                            boolean z34 = z21;
                            y5.a aVar4 = new y5.a(uuid.toString(), strArr[i11]);
                            y5.c cVar3 = (y5.c) workDatabase.l();
                            roomDatabase4 = cVar3.f18874a;
                            roomDatabase4.b();
                            roomDatabase4.c();
                            cVar3.f18875b.f(aVar4);
                            roomDatabase4.j();
                            roomDatabase4.g();
                            i11++;
                            z21 = z34;
                            strArr = strArr4;
                        }
                    }
                    String[] strArr5 = strArr;
                    boolean z35 = z21;
                    while (r1.hasNext()) {
                        t tVarR2 = workDatabase.r();
                        y5.s sVar2 = new y5.s(str6, uuid.toString());
                        u uVar2 = (u) tVarR2;
                        roomDatabase3 = uVar2.f18923a;
                        roomDatabase3.b();
                        roomDatabase3.c();
                        uVar2.f18924b.f(sVar2);
                        roomDatabase3.j();
                        roomDatabase3.g();
                    }
                    if (z13) {
                        y5.k kVarO2 = workDatabase.o();
                        y5.j jVar6 = new y5.j(str4, uuid.toString());
                        y5.l lVar2 = (y5.l) kVarO2;
                        roomDatabase2 = lVar2.f18887a;
                        roomDatabase2.b();
                        roomDatabase2.c();
                        lVar2.f18888b.f(jVar6);
                        roomDatabase2.j();
                        roomDatabase2.g();
                    }
                    jVar = jVar2;
                    jCurrentTimeMillis = jCurrentTimeMillis;
                    z16 = z35;
                    strArr = strArr5;
                } else {
                    pVar.f18895b = z12 ? WorkInfo$State.FAILED : z11 ? WorkInfo$State.CANCELLED : WorkInfo$State.BLOCKED;
                }
                rVar3.f18914b.f(pVar);
                roomDatabase.j();
                roomDatabase.g();
                uuid = mVar.f15213a;
                if (z15) {
                    length = strArr.length;
                    i11 = 0;
                    while (i11 < length) {
                        String[] strArr6 = strArr;
                        boolean z36 = z21;
                        y5.a aVar5 = new y5.a(uuid.toString(), strArr[i11]);
                        y5.c cVar4 = (y5.c) workDatabase.l();
                        roomDatabase4 = cVar4.f18874a;
                        roomDatabase4.b();
                        roomDatabase4.c();
                        cVar4.f18875b.f(aVar5);
                        roomDatabase4.j();
                        roomDatabase4.g();
                        i11++;
                        z21 = z36;
                        strArr = strArr6;
                    }
                }
                String[] strArr7 = strArr;
                boolean z37 = z21;
                while (r1.hasNext()) {
                    t tVarR3 = workDatabase.r();
                    y5.s sVar3 = new y5.s(str6, uuid.toString());
                    u uVar3 = (u) tVarR3;
                    roomDatabase3 = uVar3.f18923a;
                    roomDatabase3.b();
                    roomDatabase3.c();
                    uVar3.f18924b.f(sVar3);
                    roomDatabase3.j();
                    roomDatabase3.g();
                }
                if (z13) {
                    y5.k kVarO3 = workDatabase.o();
                    y5.j jVar7 = new y5.j(str4, uuid.toString());
                    y5.l lVar3 = (y5.l) kVarO3;
                    roomDatabase2 = lVar3.f18887a;
                    roomDatabase2.b();
                    roomDatabase2.c();
                    lVar3.f18888b.f(jVar7);
                    roomDatabase2.j();
                    roomDatabase2.g();
                }
                jVar = jVar2;
                jCurrentTimeMillis = jCurrentTimeMillis;
                z16 = z37;
                strArr = strArr7;
            } catch (Throwable th6) {
                roomDatabase.g();
                throw th6;
            }
            i10 = Build.VERSION.SDK_INT;
            if (i10 >= 23) {
                if (i10 <= 22) {
                    cls = Class.forName("androidx.work.impl.background.gcm.GcmScheduler");
                    jVar2 = jVar;
                    it = jVar2.f15431e.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z20 = false;
                            break;
                        }
                        if (cls.isAssignableFrom(it.next().getClass())) {
                            z20 = true;
                            break;
                        }
                    }
                    if (z20) {
                        z19 = z16;
                    } else {
                        p5.b bVar4 = pVar.f18902j;
                        str = pVar.f18896c;
                        z19 = z16;
                        if (!str.equals(ConstraintTrackingWorker.class.getName())) {
                            androidx.work.b.a aVar6 = new androidx.work.b.a();
                            aVar6.a(pVar.f18897e.f4399a);
                            HashMap map2 = aVar6.f4400a;
                            map2.put("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
                            pVar.f18896c = ConstraintTrackingWorker.class.getName();
                            androidx.work.b bVar5 = new androidx.work.b(map2);
                            androidx.work.b.b(bVar5);
                            pVar.f18897e = bVar5;
                        }
                    }
                } else {
                    z19 = z16;
                    jVar2 = jVar;
                }
            } else if (i10 <= 22) {
                cls = Class.forName("androidx.work.impl.background.gcm.GcmScheduler");
                jVar2 = jVar;
                it = jVar2.f15431e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z20 = false;
                        break;
                    }
                    if (cls.isAssignableFrom(it.next().getClass())) {
                        z20 = true;
                        break;
                    }
                }
                if (z20) {
                    p5.b bVar6 = pVar.f18902j;
                    str = pVar.f18896c;
                    z19 = z16;
                    if (!str.equals(ConstraintTrackingWorker.class.getName())) {
                        androidx.work.b.a aVar7 = new androidx.work.b.a();
                        aVar7.a(pVar.f18897e.f4399a);
                        HashMap map3 = aVar7.f4400a;
                        map3.put("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
                        pVar.f18896c = ConstraintTrackingWorker.class.getName();
                        androidx.work.b bVar7 = new androidx.work.b(map3);
                        androidx.work.b.b(bVar7);
                        pVar.f18897e = bVar7;
                    }
                } else {
                    z19 = z16;
                }
            } else {
                z19 = z16;
                jVar2 = jVar;
            }
            if (pVar.f18895b == WorkInfo$State.ENQUEUED) {
                z21 = true;
            } else {
                z21 = z19;
            }
            y5.r rVar4 = (y5.r) workDatabase.q();
            roomDatabase = rVar4.f18913a;
            roomDatabase.b();
            roomDatabase.c();
        }
        z17 = z16;
        z18 = true;
        fVar.f15420h = z18;
        return z14 | z17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q5.b bVar = this.f19717b;
        q5.f fVar = this.f19716a;
        try {
            fVar.getClass();
            q5.j jVar = fVar.f15414a;
            if (q5.f.a(fVar, new HashSet())) {
                throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", fVar));
            }
            WorkDatabase workDatabase = jVar.f15430c;
            workDatabase.c();
            try {
                boolean zA = a(fVar);
                workDatabase.j();
                workDatabase.g();
                if (zA) {
                    g.a(jVar.f15428a, RescheduleReceiver.class, true);
                    q5.e.a(jVar.f15429b, jVar.f15430c, jVar.f15431e);
                }
                bVar.a(p5.j.f15210a);
            } catch (Throwable th2) {
                workDatabase.g();
                throw th2;
            }
        } catch (Throwable th3) {
            bVar.a(new p5.j.a.C0177a(th3));
        }
    }
}
