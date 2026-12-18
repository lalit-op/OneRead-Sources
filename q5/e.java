package q5;

import android.os.Build;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import y5.p;
import y5.q;
import y5.r;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f15412a = p5.h.e("Schedulers");

    public static void a(androidx.work.a aVar, WorkDatabase workDatabase, List<d> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        q qVarQ = workDatabase.q();
        workDatabase.c();
        try {
            int i10 = Build.VERSION.SDK_INT;
            int i11 = aVar.f4396h;
            if (i10 == 23) {
                i11 /= 2;
            }
            r rVar = (r) qVarQ;
            ArrayList arrayListC = rVar.c(i11);
            ArrayList arrayListB = rVar.b();
            if (arrayListC.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = arrayListC.iterator();
                while (it.hasNext()) {
                    rVar.k(jCurrentTimeMillis, ((p) it.next()).f18894a);
                }
            }
            workDatabase.j();
            workDatabase.g();
            if (arrayListC.size() > 0) {
                p[] pVarArr = (p[]) arrayListC.toArray(new p[arrayListC.size()]);
                for (d dVar : list) {
                    if (dVar.b()) {
                        dVar.a(pVarArr);
                    }
                }
            }
            if (arrayListB.size() > 0) {
                p[] pVarArr2 = (p[]) arrayListB.toArray(new p[arrayListB.size()]);
                for (d dVar2 : list) {
                    if (!dVar2.b()) {
                        dVar2.a(pVarArr2);
                    }
                }
            }
        } catch (Throwable th2) {
            workDatabase.g();
            throw th2;
        }
    }
}
