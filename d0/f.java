package d0;

import a5.s;
import android.database.Cursor;
import androidx.room.RoomDatabase;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f10135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f10136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f10137c;

    public class a extends a5.i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "INSERT OR REPLACE INTO `t_ffm` (`id`,`favoriteTimestamp`,`recentOpenTimestamp`,`modifiedTimestamp`,`fileName`,`filePath`,`fileLength`,`bl_1`,`bl_2`,`bs_1`,`bs_2`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) {
            e0.c cVar = (e0.c) obj;
            eVar.s(1, cVar.f10461a);
            eVar.s(2, cVar.f10462b);
            eVar.s(3, cVar.f10463c);
            eVar.s(4, cVar.d);
            String str = cVar.f10464e;
            if (str == null) {
                eVar.E(5);
            } else {
                eVar.j(5, str);
            }
            String str2 = cVar.f10465f;
            if (str2 == null) {
                eVar.E(6);
            } else {
                eVar.j(6, str2);
            }
            eVar.s(7, cVar.f10466g);
            eVar.s(8, cVar.f10467h);
            eVar.s(9, cVar.f10468i);
            String str3 = cVar.f10469j;
            if (str3 == null) {
                eVar.E(10);
            } else {
                eVar.j(10, str3);
            }
            String str4 = cVar.f10470k;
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
            return "DELETE FROM `t_ffm` WHERE `id` = ?";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) {
            eVar.s(1, ((e0.c) obj).f10461a);
        }
    }

    public f(RoomDatabase roomDatabase) {
        this.f10135a = roomDatabase;
        this.f10136b = new a(roomDatabase);
        this.f10137c = new b(roomDatabase);
        new AtomicBoolean(false);
    }

    @Override // d0.e
    public final ArrayList a() {
        s sVarB = s.b(0, "SELECT * FROM t_ffm ORDER BY favoriteTimestamp DESC");
        RoomDatabase roomDatabase = this.f10135a;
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
                e0.c cVar = new e0.c();
                int i10 = iA11;
                ArrayList arrayList2 = arrayList;
                cVar.f10461a = cursorI.getLong(iA);
                cVar.f10462b = cursorI.getLong(iA2);
                cVar.f10463c = cursorI.getLong(iA3);
                cVar.d = cursorI.getLong(iA4);
                String string = null;
                String string2 = cursorI.isNull(iA5) ? null : cursorI.getString(iA5);
                kotlin.jvm.internal.f.f(string2, "<set-?>");
                cVar.f10464e = string2;
                String string3 = cursorI.isNull(iA6) ? null : cursorI.getString(iA6);
                kotlin.jvm.internal.f.f(string3, "<set-?>");
                cVar.f10465f = string3;
                int i11 = iA;
                int i12 = iA2;
                cVar.f10466g = cursorI.getLong(iA7);
                cVar.f10467h = cursorI.getLong(iA8);
                cVar.f10468i = cursorI.getLong(iA9);
                String string4 = cursorI.isNull(iA10) ? null : cursorI.getString(iA10);
                kotlin.jvm.internal.f.f(string4, "<set-?>");
                cVar.f10469j = string4;
                if (!cursorI.isNull(i10)) {
                    string = cursorI.getString(i10);
                }
                kotlin.jvm.internal.f.f(string, "<set-?>");
                cVar.f10470k = string;
                arrayList2.add(cVar);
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

    @Override // d0.e
    public final void b(ArrayList arrayList) {
        RoomDatabase roomDatabase = this.f10135a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            this.f10137c.e(arrayList);
            roomDatabase.j();
        } finally {
            roomDatabase.g();
        }
    }

    @Override // d0.e
    public final void c(e0.c cVar) {
        RoomDatabase roomDatabase = this.f10135a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            b bVar = this.f10137c;
            d5.e eVarA = bVar.a();
            try {
                bVar.d(eVarA, cVar);
                eVarA.k();
                bVar.c(eVarA);
                roomDatabase.j();
                roomDatabase.g();
            } catch (Throwable th2) {
                bVar.c(eVarA);
                throw th2;
            }
        } catch (Throwable th3) {
            roomDatabase.g();
            throw th3;
        }
    }

    @Override // d0.e
    public final long d(e0.c cVar) {
        RoomDatabase roomDatabase = this.f10135a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            long jG = this.f10136b.g(cVar);
            roomDatabase.j();
            return jG;
        } finally {
            roomDatabase.g();
        }
    }
}
