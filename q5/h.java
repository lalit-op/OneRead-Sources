package q5;

import androidx.room.RoomDatabase;
import androidx.work.impl.WorkDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class h extends RoomDatabase.b {
    @Override // androidx.room.RoomDatabase.b
    public final void a(e5.a aVar) {
        aVar.c();
        try {
            int i10 = WorkDatabase.f4402l;
            aVar.i("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < " + (System.currentTimeMillis() - WorkDatabase.f4401k) + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
            aVar.t();
        } finally {
            aVar.z();
        }
    }
}
