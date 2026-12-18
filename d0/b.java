package d0;

import a5.s;
import a5.u;
import android.database.Cursor;
import androidx.room.RoomDatabase;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f10129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f10130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0096b f10131c;

    public class a extends a5.i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "INSERT OR REPLACE INTO `t_cfm` (`id`,`modifiedTimestamp`,`fileName`,`filePath`,`fileLength`,`bl_1`,`bl_2`,`bs_1`,`bs_2`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) {
            e0.a aVar = (e0.a) obj;
            eVar.s(1, aVar.f10447a);
            eVar.s(2, aVar.f10448b);
            String str = aVar.f10449c;
            if (str == null) {
                eVar.E(3);
            } else {
                eVar.j(3, str);
            }
            String str2 = aVar.d;
            if (str2 == null) {
                eVar.E(4);
            } else {
                eVar.j(4, str2);
            }
            eVar.s(5, aVar.f10450e);
            eVar.s(6, aVar.f10451f);
            eVar.s(7, aVar.f10452g);
            String str3 = aVar.f10453h;
            if (str3 == null) {
                eVar.E(8);
            } else {
                eVar.j(8, str3);
            }
            String str4 = aVar.f10454i;
            if (str4 == null) {
                eVar.E(9);
            } else {
                eVar.j(9, str4);
            }
        }
    }

    /* JADX INFO: renamed from: d0.b$b, reason: collision with other inner class name */
    public class C0096b extends u {
        public C0096b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "DELETE FROM t_cfm";
        }
    }

    public b(RoomDatabase roomDatabase) {
        this.f10129a = roomDatabase;
        this.f10130b = new a(roomDatabase);
        new AtomicBoolean(false);
        this.f10131c = new C0096b(roomDatabase);
    }

    @Override // d0.a
    public final ArrayList a() throws Throwable {
        s sVar;
        s sVarB = s.b(0, "SELECT * FROM t_cfm");
        RoomDatabase roomDatabase = this.f10129a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            int iA = c5.b.a(cursorI, FacebookMediationAdapter.KEY_ID);
            int iA2 = c5.b.a(cursorI, "modifiedTimestamp");
            int iA3 = c5.b.a(cursorI, "fileName");
            int iA4 = c5.b.a(cursorI, "filePath");
            int iA5 = c5.b.a(cursorI, "fileLength");
            int iA6 = c5.b.a(cursorI, "bl_1");
            int iA7 = c5.b.a(cursorI, "bl_2");
            int iA8 = c5.b.a(cursorI, "bs_1");
            int iA9 = c5.b.a(cursorI, "bs_2");
            ArrayList arrayList = new ArrayList(cursorI.getCount());
            while (cursorI.moveToNext()) {
                e0.a aVar = new e0.a();
                sVar = sVarB;
                try {
                    aVar.f10447a = cursorI.getLong(iA);
                    aVar.f10448b = cursorI.getLong(iA2);
                    String string = cursorI.isNull(iA3) ? null : cursorI.getString(iA3);
                    kotlin.jvm.internal.f.f(string, "<set-?>");
                    aVar.f10449c = string;
                    String string2 = cursorI.isNull(iA4) ? null : cursorI.getString(iA4);
                    kotlin.jvm.internal.f.f(string2, "<set-?>");
                    aVar.d = string2;
                    aVar.f10450e = cursorI.getLong(iA5);
                    aVar.f10451f = cursorI.getLong(iA6);
                    aVar.f10452g = cursorI.getLong(iA7);
                    String string3 = cursorI.isNull(iA8) ? null : cursorI.getString(iA8);
                    kotlin.jvm.internal.f.f(string3, "<set-?>");
                    aVar.f10453h = string3;
                    String string4 = cursorI.isNull(iA9) ? null : cursorI.getString(iA9);
                    kotlin.jvm.internal.f.f(string4, "<set-?>");
                    aVar.f10454i = string4;
                    arrayList.add(aVar);
                    sVarB = sVar;
                } catch (Throwable th2) {
                    th = th2;
                    cursorI.close();
                    sVar.m();
                    throw th;
                }
            }
            cursorI.close();
            sVarB.m();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            sVar = sVarB;
        }
    }

    @Override // d0.a
    public final void b() {
        RoomDatabase roomDatabase = this.f10129a;
        roomDatabase.b();
        C0096b c0096b = this.f10131c;
        d5.e eVarA = c0096b.a();
        roomDatabase.c();
        try {
            eVarA.k();
            roomDatabase.j();
        } finally {
            roomDatabase.g();
            c0096b.c(eVarA);
        }
    }

    @Override // d0.a
    public final ArrayList c(ArrayList arrayList) {
        RoomDatabase roomDatabase = this.f10129a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            ArrayList arrayListH = this.f10130b.h(arrayList);
            roomDatabase.j();
            return arrayListH;
        } finally {
            roomDatabase.g();
        }
    }
}
