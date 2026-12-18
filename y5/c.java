package y5;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f18874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f18875b;

    public class a extends a5.i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) {
            y5.a aVar = (y5.a) obj;
            String str = aVar.f18872a;
            if (str == null) {
                eVar.E(1);
            } else {
                eVar.j(1, str);
            }
            String str2 = aVar.f18873b;
            if (str2 == null) {
                eVar.E(2);
            } else {
                eVar.j(2, str2);
            }
        }
    }

    public c(RoomDatabase roomDatabase) {
        this.f18874a = roomDatabase;
        this.f18875b = new a(roomDatabase);
    }

    public final ArrayList a(String str) {
        a5.s sVarB = a5.s.b(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            sVarB.E(1);
        } else {
            sVarB.j(1, str);
        }
        RoomDatabase roomDatabase = this.f18874a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            ArrayList arrayList = new ArrayList(cursorI.getCount());
            while (cursorI.moveToNext()) {
                arrayList.add(cursorI.getString(0));
            }
            cursorI.close();
            sVarB.m();
            return arrayList;
        } catch (Throwable th2) {
            cursorI.close();
            sVarB.m();
            throw th2;
        }
    }

    public final boolean b(String str) {
        a5.s sVarB = a5.s.b(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
        if (str == null) {
            sVarB.E(1);
        } else {
            sVarB.j(1, str);
        }
        RoomDatabase roomDatabase = this.f18874a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            boolean z10 = false;
            if (cursorI.moveToFirst()) {
                z10 = cursorI.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorI.close();
            sVarB.m();
        }
    }
}
