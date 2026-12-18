package y5;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class u implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f18923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f18924b;

    public class a extends a5.i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) {
            s sVar = (s) obj;
            String str = sVar.f18921a;
            if (str == null) {
                eVar.E(1);
            } else {
                eVar.j(1, str);
            }
            String str2 = sVar.f18922b;
            if (str2 == null) {
                eVar.E(2);
            } else {
                eVar.j(2, str2);
            }
        }
    }

    public u(RoomDatabase roomDatabase) {
        this.f18923a = roomDatabase;
        this.f18924b = new a(roomDatabase);
    }

    public final ArrayList a(String str) {
        a5.s sVarB = a5.s.b(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (str == null) {
            sVarB.E(1);
        } else {
            sVarB.j(1, str);
        }
        RoomDatabase roomDatabase = this.f18923a;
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
}
