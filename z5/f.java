package z5;

import androidx.work.impl.WorkDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WorkDatabase f19718a;

    public f(WorkDatabase workDatabase) {
        this.f19718a = workDatabase;
    }

    public final int a(int i10) {
        int i11;
        synchronized (f.class) {
            WorkDatabase workDatabase = this.f19718a;
            workDatabase.c();
            try {
                Long lA = ((y5.f) workDatabase.m()).a("next_job_scheduler_id");
                i11 = 0;
                int iIntValue = lA != null ? lA.intValue() : 0;
                ((y5.f) workDatabase.m()).b(new y5.d("next_job_scheduler_id", iIntValue == Integer.MAX_VALUE ? 0 : iIntValue + 1));
                workDatabase.j();
                workDatabase.g();
                if (iIntValue < 0 || iIntValue > i10) {
                    ((y5.f) this.f19718a.m()).b(new y5.d("next_job_scheduler_id", 1));
                } else {
                    i11 = iIntValue;
                }
            } catch (Throwable th2) {
                workDatabase.g();
                throw th2;
            }
        }
        return i11;
    }
}
