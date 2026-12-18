package d0;

import a5.s;
import android.database.Cursor;
import androidx.room.RoomDatabase;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f10141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f10142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f10143c;

    public class a extends a5.i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "INSERT OR REPLACE INTO `t_rcfm` (`id`,`modifiedTimestamp`,`fileName`,`filePath`,`fileLength`,`recentOpenTimestamp`,`favoriteTimestamp`,`pwdState`,`recycleTimestamp`,`recyclePath`,`bi_1`,`bi_2`,`bl_1`,`bl_2`,`bs_1`,`bs_2`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) {
            e0.f fVar = (e0.f) obj;
            eVar.s(1, fVar.f10491a);
            eVar.s(2, fVar.f10492b);
            String str = fVar.f10493c;
            if (str == null) {
                eVar.E(3);
            } else {
                eVar.j(3, str);
            }
            String str2 = fVar.d;
            if (str2 == null) {
                eVar.E(4);
            } else {
                eVar.j(4, str2);
            }
            eVar.s(5, fVar.f10494e);
            eVar.s(6, fVar.f10495f);
            eVar.s(7, fVar.f10496g);
            eVar.s(8, fVar.f10497h);
            eVar.s(9, fVar.f10498i);
            String str3 = fVar.f10499j;
            if (str3 == null) {
                eVar.E(10);
            } else {
                eVar.j(10, str3);
            }
            eVar.s(11, fVar.f10500k);
            eVar.s(12, fVar.f10501l);
            eVar.s(13, fVar.f10502m);
            eVar.s(14, fVar.f10503n);
            String str4 = fVar.f10504o;
            if (str4 == null) {
                eVar.E(15);
            } else {
                eVar.j(15, str4);
            }
            String str5 = fVar.f10505p;
            if (str5 == null) {
                eVar.E(16);
            } else {
                eVar.j(16, str5);
            }
        }
    }

    public class b extends a5.i {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "DELETE FROM `t_rcfm` WHERE `id` = ?";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) {
            eVar.s(1, ((e0.f) obj).f10491a);
        }
    }

    public j(RoomDatabase roomDatabase) {
        this.f10141a = roomDatabase;
        this.f10142b = new a(roomDatabase);
        this.f10143c = new b(roomDatabase);
        new AtomicBoolean(false);
    }

    @Override // d0.i
    public final ArrayList a() throws Throwable {
        s sVar;
        s sVarB = s.b(0, "SELECT * FROM t_rcfm");
        RoomDatabase roomDatabase = this.f10141a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            int iA = c5.b.a(cursorI, FacebookMediationAdapter.KEY_ID);
            int iA2 = c5.b.a(cursorI, "modifiedTimestamp");
            int iA3 = c5.b.a(cursorI, "fileName");
            int iA4 = c5.b.a(cursorI, "filePath");
            int iA5 = c5.b.a(cursorI, "fileLength");
            int iA6 = c5.b.a(cursorI, "recentOpenTimestamp");
            int iA7 = c5.b.a(cursorI, "favoriteTimestamp");
            int iA8 = c5.b.a(cursorI, "pwdState");
            int iA9 = c5.b.a(cursorI, "recycleTimestamp");
            int iA10 = c5.b.a(cursorI, "recyclePath");
            int iA11 = c5.b.a(cursorI, "bi_1");
            int iA12 = c5.b.a(cursorI, "bi_2");
            int iA13 = c5.b.a(cursorI, "bl_1");
            sVar = sVarB;
            try {
                int iA14 = c5.b.a(cursorI, "bl_2");
                int iA15 = c5.b.a(cursorI, "bs_1");
                int iA16 = c5.b.a(cursorI, "bs_2");
                int i10 = iA13;
                ArrayList arrayList = new ArrayList(cursorI.getCount());
                while (cursorI.moveToNext()) {
                    e0.f fVar = new e0.f();
                    int i11 = iA11;
                    int i12 = iA12;
                    fVar.f10491a = cursorI.getLong(iA);
                    fVar.f10492b = cursorI.getLong(iA2);
                    String string = null;
                    String string2 = cursorI.isNull(iA3) ? null : cursorI.getString(iA3);
                    kotlin.jvm.internal.f.f(string2, "<set-?>");
                    fVar.f10493c = string2;
                    String string3 = cursorI.isNull(iA4) ? null : cursorI.getString(iA4);
                    kotlin.jvm.internal.f.f(string3, "<set-?>");
                    fVar.d = string3;
                    int i13 = iA;
                    int i14 = iA2;
                    fVar.f10494e = cursorI.getLong(iA5);
                    fVar.f10495f = cursorI.getLong(iA6);
                    fVar.f10496g = cursorI.getLong(iA7);
                    fVar.f10497h = cursorI.getInt(iA8);
                    fVar.f10498i = cursorI.getLong(iA9);
                    String string4 = cursorI.isNull(iA10) ? null : cursorI.getString(iA10);
                    kotlin.jvm.internal.f.f(string4, "<set-?>");
                    fVar.f10499j = string4;
                    int i15 = iA3;
                    fVar.f10500k = cursorI.getLong(i11);
                    int i16 = iA4;
                    fVar.f10501l = cursorI.getLong(i12);
                    int i17 = i10;
                    fVar.f10502m = cursorI.getLong(i17);
                    int i18 = iA14;
                    fVar.f10503n = cursorI.getLong(i18);
                    int i19 = iA15;
                    String string5 = cursorI.isNull(i19) ? null : cursorI.getString(i19);
                    kotlin.jvm.internal.f.f(string5, "<set-?>");
                    fVar.f10504o = string5;
                    int i20 = iA16;
                    if (!cursorI.isNull(i20)) {
                        string = cursorI.getString(i20);
                    }
                    kotlin.jvm.internal.f.f(string, "<set-?>");
                    fVar.f10505p = string;
                    arrayList.add(fVar);
                    iA15 = i19;
                    iA16 = i20;
                    iA12 = i12;
                    iA3 = i15;
                    iA2 = i14;
                    i10 = i17;
                    iA14 = i18;
                    iA = i13;
                    iA11 = i11;
                    iA4 = i16;
                }
                cursorI.close();
                sVar.m();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorI.close();
                sVar.m();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            sVar = sVarB;
        }
    }

    @Override // d0.i
    public final void b(ArrayList arrayList) {
        RoomDatabase roomDatabase = this.f10141a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            this.f10143c.e(arrayList);
            roomDatabase.j();
        } finally {
            roomDatabase.g();
        }
    }

    @Override // d0.i
    public final long c(e0.f fVar) {
        RoomDatabase roomDatabase = this.f10141a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            long jG = this.f10142b.g(fVar);
            roomDatabase.j();
            return jG;
        } finally {
            roomDatabase.g();
        }
    }

    @Override // d0.i
    public final int getCount() {
        s sVarB = s.b(0, "SELECT COUNT(*) FROM t_rcfm");
        RoomDatabase roomDatabase = this.f10141a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            return cursorI.moveToFirst() ? cursorI.getInt(0) : 0;
        } finally {
            cursorI.close();
            sVarB.m();
        }
    }
}
