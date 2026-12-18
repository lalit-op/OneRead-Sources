package y5;

import android.database.Cursor;
import androidx.room.RoomDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f18878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f18879b;

    public class a extends a5.i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) {
            d dVar = (d) obj;
            String str = dVar.f18876a;
            if (str == null) {
                eVar.E(1);
            } else {
                eVar.j(1, str);
            }
            Long l10 = dVar.f18877b;
            if (l10 == null) {
                eVar.E(2);
            } else {
                eVar.s(2, l10.longValue());
            }
        }
    }

    public f(RoomDatabase roomDatabase) {
        this.f18878a = roomDatabase;
        this.f18879b = new a(roomDatabase);
    }

    public final Long a(String str) {
        a5.s sVarB = a5.s.b(1, "SELECT long_value FROM Preference where `key`=?");
        sVarB.j(1, str);
        RoomDatabase roomDatabase = this.f18878a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            return (!cursorI.moveToFirst() || cursorI.isNull(0)) ? null : Long.valueOf(cursorI.getLong(0));
        } finally {
            cursorI.close();
            sVarB.m();
        }
    }

    public final void b(d dVar) {
        RoomDatabase roomDatabase = this.f18878a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            this.f18879b.f(dVar);
            roomDatabase.j();
        } finally {
            roomDatabase.g();
        }
    }
}
