package d0;

import a5.s;
import android.database.Cursor;
import androidx.room.RoomDatabase;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f10138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f10139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f10140c;

    public class a extends a5.i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "INSERT OR REPLACE INTO `t_rfm` (`id`,`favoriteTimestamp`,`recentOpenTimestamp`,`modifiedTimestamp`,`fileName`,`filePath`,`fileLength`,`bl_1`,`bl_2`,`bs_1`,`bs_2`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) {
            e0.e eVar2 = (e0.e) obj;
            eVar.s(1, eVar2.f10481a);
            eVar.s(2, eVar2.f10482b);
            eVar.s(3, eVar2.f10483c);
            eVar.s(4, eVar2.d);
            String str = eVar2.f10484e;
            if (str == null) {
                eVar.E(5);
            } else {
                eVar.j(5, str);
            }
            String str2 = eVar2.f10485f;
            if (str2 == null) {
                eVar.E(6);
            } else {
                eVar.j(6, str2);
            }
            eVar.s(7, eVar2.f10486g);
            eVar.s(8, eVar2.f10487h);
            eVar.s(9, eVar2.f10488i);
            String str3 = eVar2.f10489j;
            if (str3 == null) {
                eVar.E(10);
            } else {
                eVar.j(10, str3);
            }
            String str4 = eVar2.f10490k;
            if (str4 == null) {
                eVar.E(11);
            } else {
                eVar.j(11, str4);
            }
        }
    }

    public class b extends a5.i {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "DELETE FROM `t_rfm` WHERE `id` = ?";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) {
            eVar.s(1, ((e0.e) obj).f10481a);
        }
    }

    public h(RoomDatabase roomDatabase) {
        this.f10138a = roomDatabase;
        this.f10139b = new a(roomDatabase);
        this.f10140c = new b(roomDatabase);
        new AtomicBoolean(false);
    }

    @Override // d0.g
    public final ArrayList a() {
        s sVarB = s.b(0, "SELECT * FROM t_rfm ORDER BY recentOpenTimestamp DESC");
        RoomDatabase roomDatabase = this.f10138a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            int iA = c5.b.a(cursorI, FacebookMediationAdapter.KEY_ID);
            int iA2 = c5.b.a(cursorI, "favoriteTimestamp");
            int iA3 = c5.b.a(cursorI, "recentOpenTimestamp");
            int iA4 = c5.b.a(cursorI, "modifiedTimestamp");
            int iA5 = c5.b.a(cursorI, "fileName");
            int iA6 = c5.b.a(cursorI, "filePath");
            int iA7 = c5.b.a(cursorI, "fileLength");
            int iA8 = c5.b.a(cursorI, "bl_1");
            int iA9 = c5.b.a(cursorI, "bl_2");
            int iA10 = c5.b.a(cursorI, "bs_1");
            int iA11 = c5.b.a(cursorI, "bs_2");
            ArrayList arrayList = new ArrayList(cursorI.getCount());
            while (cursorI.moveToNext()) {
                e0.e eVar = new e0.e();
                int i10 = iA11;
                ArrayList arrayList2 = arrayList;
                eVar.f10481a = cursorI.getLong(iA);
                eVar.f10482b = cursorI.getLong(iA2);
                eVar.f10483c = cursorI.getLong(iA3);
                eVar.d = cursorI.getLong(iA4);
                String string = null;
                String string2 = cursorI.isNull(iA5) ? null : cursorI.getString(iA5);
                kotlin.jvm.internal.f.f(string2, "<set-?>");
                eVar.f10484e = string2;
                String string3 = cursorI.isNull(iA6) ? null : cursorI.getString(iA6);
                kotlin.jvm.internal.f.f(string3, "<set-?>");
                eVar.f10485f = string3;
                int i11 = iA;
                int i12 = iA2;
                eVar.f10486g = cursorI.getLong(iA7);
                eVar.f10487h = cursorI.getLong(iA8);
                eVar.f10488i = cursorI.getLong(iA9);
                String string4 = cursorI.isNull(iA10) ? null : cursorI.getString(iA10);
                kotlin.jvm.internal.f.f(string4, "<set-?>");
                eVar.f10489j = string4;
                if (!cursorI.isNull(i10)) {
                    string = cursorI.getString(i10);
                }
                kotlin.jvm.internal.f.f(string, "<set-?>");
                eVar.f10490k = string;
                arrayList2.add(eVar);
                arrayList = arrayList2;
                iA2 = i12;
                iA11 = i10;
                iA = i11;
            }
            return arrayList;
        } finally {
            cursorI.close();
            sVarB.m();
        }
    }

    @Override // d0.g
    public final void b(ArrayList arrayList) {
        RoomDatabase roomDatabase = this.f10138a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            this.f10140c.e(arrayList);
            roomDatabase.j();
        } finally {
            roomDatabase.g();
        }
    }

    @Override // d0.g
    public final long c(e0.e eVar) {
        RoomDatabase roomDatabase = this.f10138a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            long jG = this.f10139b.g(eVar);
            roomDatabase.j();
            return jG;
        } finally {
            roomDatabase.g();
        }
    }
}
