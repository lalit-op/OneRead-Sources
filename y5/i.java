package y5;

import android.database.Cursor;
import androidx.room.RoomDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f18882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f18883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f18884c;

    public class a extends a5.i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) {
            g gVar = (g) obj;
            String str = gVar.f18880a;
            if (str == null) {
                eVar.E(1);
            } else {
                eVar.j(1, str);
            }
            eVar.s(2, gVar.f18881b);
        }
    }

    public class b extends a5.u {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public i(RoomDatabase roomDatabase) {
        this.f18882a = roomDatabase;
        this.f18883b = new a(roomDatabase);
        this.f18884c = new b(roomDatabase);
    }

    public final g a(String str) {
        a5.s sVarB = a5.s.b(1, "SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?");
        if (str == null) {
            sVarB.E(1);
        } else {
            sVarB.j(1, str);
        }
        RoomDatabase roomDatabase = this.f18882a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            return cursorI.moveToFirst() ? new g(cursorI.getString(c5.b.a(cursorI, "work_spec_id")), cursorI.getInt(c5.b.a(cursorI, "system_id"))) : null;
        } finally {
            cursorI.close();
            sVarB.m();
        }
    }

    public final void b(String str) {
        RoomDatabase roomDatabase = this.f18882a;
        roomDatabase.b();
        b bVar = this.f18884c;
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
        } finally {
            roomDatabase.g();
            bVar.c(eVarA);
        }
    }
}
