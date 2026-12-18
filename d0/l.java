package d0;

import a5.s;
import android.database.Cursor;
import androidx.room.RoomDatabase;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f10144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f10145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f10146c;
    public final c d;

    public class a extends a5.i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "INSERT OR REPLACE INTO `t_spfm` (`id`,`filePath`,`currentPage`,`updateTimestamp`,`bl_1`,`bl_2`,`bs_1`,`bs_2`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) {
            e0.g gVar = (e0.g) obj;
            eVar.s(1, gVar.f10506a);
            String str = gVar.f10507b;
            if (str == null) {
                eVar.E(2);
            } else {
                eVar.j(2, str);
            }
            eVar.s(3, gVar.f10508c);
            eVar.s(4, gVar.d);
            eVar.s(5, gVar.f10509e);
            eVar.s(6, gVar.f10510f);
            String str2 = gVar.f10511g;
            if (str2 == null) {
                eVar.E(7);
            } else {
                eVar.j(7, str2);
            }
            String str3 = gVar.f10512h;
            if (str3 == null) {
                eVar.E(8);
            } else {
                eVar.j(8, str3);
            }
        }
    }

    public class b extends a5.i {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "DELETE FROM `t_spfm` WHERE `id` = ?";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) {
            eVar.s(1, ((e0.g) obj).f10506a);
        }
    }

    public class c extends a5.i {
        public c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "UPDATE OR ABORT `t_spfm` SET `id` = ?,`filePath` = ?,`currentPage` = ?,`updateTimestamp` = ?,`bl_1` = ?,`bl_2` = ?,`bs_1` = ?,`bs_2` = ? WHERE `id` = ?";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) {
            e0.g gVar = (e0.g) obj;
            eVar.s(1, gVar.f10506a);
            String str = gVar.f10507b;
            if (str == null) {
                eVar.E(2);
            } else {
                eVar.j(2, str);
            }
            eVar.s(3, gVar.f10508c);
            eVar.s(4, gVar.d);
            eVar.s(5, gVar.f10509e);
            eVar.s(6, gVar.f10510f);
            String str2 = gVar.f10511g;
            if (str2 == null) {
                eVar.E(7);
            } else {
                eVar.j(7, str2);
            }
            String str3 = gVar.f10512h;
            if (str3 == null) {
                eVar.E(8);
            } else {
                eVar.j(8, str3);
            }
            eVar.s(9, gVar.f10506a);
        }
    }

    public l(RoomDatabase roomDatabase) {
        this.f10144a = roomDatabase;
        this.f10145b = new a(roomDatabase);
        this.f10146c = new b(roomDatabase);
        this.d = new c(roomDatabase);
    }

    @Override // d0.k
    public final ArrayList a() {
        s sVarB = s.b(0, "SELECT * FROM t_spfm ORDER BY updateTimestamp DESC");
        RoomDatabase roomDatabase = this.f10144a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            int iA = c5.b.a(cursorI, FacebookMediationAdapter.KEY_ID);
            int iA2 = c5.b.a(cursorI, "filePath");
            int iA3 = c5.b.a(cursorI, "currentPage");
            int iA4 = c5.b.a(cursorI, "updateTimestamp");
            int iA5 = c5.b.a(cursorI, "bl_1");
            int iA6 = c5.b.a(cursorI, "bl_2");
            int iA7 = c5.b.a(cursorI, "bs_1");
            int iA8 = c5.b.a(cursorI, "bs_2");
            ArrayList arrayList = new ArrayList(cursorI.getCount());
            while (cursorI.moveToNext()) {
                e0.g gVar = new e0.g();
                gVar.f10506a = cursorI.getLong(iA);
                String string = null;
                String string2 = cursorI.isNull(iA2) ? null : cursorI.getString(iA2);
                kotlin.jvm.internal.f.f(string2, "<set-?>");
                gVar.f10507b = string2;
                gVar.f10508c = cursorI.getInt(iA3);
                int i10 = iA;
                int i11 = iA2;
                gVar.d = cursorI.getLong(iA4);
                gVar.f10509e = cursorI.getLong(iA5);
                gVar.f10510f = cursorI.getLong(iA6);
                String string3 = cursorI.isNull(iA7) ? null : cursorI.getString(iA7);
                kotlin.jvm.internal.f.f(string3, "<set-?>");
                gVar.f10511g = string3;
                if (!cursorI.isNull(iA8)) {
                    string = cursorI.getString(iA8);
                }
                kotlin.jvm.internal.f.f(string, "<set-?>");
                gVar.f10512h = string;
                arrayList.add(gVar);
                iA = i10;
                iA2 = i11;
            }
            return arrayList;
        } finally {
            cursorI.close();
            sVarB.m();
        }
    }

    @Override // d0.k
    public final void b(ArrayList arrayList) {
        RoomDatabase roomDatabase = this.f10144a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            this.f10146c.e(arrayList);
            roomDatabase.j();
        } finally {
            roomDatabase.g();
        }
    }

    @Override // d0.k
    public final void c(e0.g gVar) {
        RoomDatabase roomDatabase = this.f10144a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            c cVar = this.d;
            d5.e eVarA = cVar.a();
            try {
                cVar.d(eVarA, gVar);
                eVarA.k();
                cVar.c(eVarA);
                roomDatabase.j();
                roomDatabase.g();
            } catch (Throwable th2) {
                cVar.c(eVarA);
                throw th2;
            }
        } catch (Throwable th3) {
            roomDatabase.g();
            throw th3;
        }
    }

    @Override // d0.k
    public final long d(e0.g gVar) {
        RoomDatabase roomDatabase = this.f10144a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            long jG = this.f10145b.g(gVar);
            roomDatabase.j();
            return jG;
        } finally {
            roomDatabase.g();
        }
    }
}
