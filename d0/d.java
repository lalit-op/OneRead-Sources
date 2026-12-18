package d0;

import a5.s;
import a5.u;
import android.database.Cursor;
import androidx.room.RoomDatabase;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f10132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f10133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f10134c;

    public class a extends a5.i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "INSERT OR REPLACE INTO `t_cfom` (`id`,`filePath`,`fileCount`,`bl_1`,`bl_2`,`bs_1`,`bs_2`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) {
            e0.b bVar = (e0.b) obj;
            eVar.s(1, bVar.f10455a);
            String str = bVar.f10456b;
            if (str == null) {
                eVar.E(2);
            } else {
                eVar.j(2, str);
            }
            eVar.s(3, bVar.f10457c);
            eVar.s(4, bVar.d);
            eVar.s(5, bVar.f10458e);
            String str2 = bVar.f10459f;
            if (str2 == null) {
                eVar.E(6);
            } else {
                eVar.j(6, str2);
            }
            String str3 = bVar.f10460g;
            if (str3 == null) {
                eVar.E(7);
            } else {
                eVar.j(7, str3);
            }
        }
    }

    public class b extends u {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "DELETE FROM t_cfom";
        }
    }

    public d(RoomDatabase roomDatabase) {
        this.f10132a = roomDatabase;
        this.f10133b = new a(roomDatabase);
        new AtomicBoolean(false);
        this.f10134c = new b(roomDatabase);
    }

    @Override // d0.c
    public final ArrayList a() {
        s sVarB = s.b(0, "SELECT * FROM t_cfom");
        RoomDatabase roomDatabase = this.f10132a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            int iA = c5.b.a(cursorI, FacebookMediationAdapter.KEY_ID);
            int iA2 = c5.b.a(cursorI, "filePath");
            int iA3 = c5.b.a(cursorI, "fileCount");
            int iA4 = c5.b.a(cursorI, "bl_1");
            int iA5 = c5.b.a(cursorI, "bl_2");
            int iA6 = c5.b.a(cursorI, "bs_1");
            int iA7 = c5.b.a(cursorI, "bs_2");
            ArrayList arrayList = new ArrayList(cursorI.getCount());
            while (cursorI.moveToNext()) {
                e0.b bVar = new e0.b();
                bVar.f10455a = cursorI.getLong(iA);
                String string = cursorI.isNull(iA2) ? null : cursorI.getString(iA2);
                kotlin.jvm.internal.f.f(string, "<set-?>");
                bVar.f10456b = string;
                bVar.f10457c = cursorI.getInt(iA3);
                bVar.d = cursorI.getLong(iA4);
                bVar.f10458e = cursorI.getLong(iA5);
                String string2 = cursorI.isNull(iA6) ? null : cursorI.getString(iA6);
                kotlin.jvm.internal.f.f(string2, "<set-?>");
                bVar.f10459f = string2;
                String string3 = cursorI.isNull(iA7) ? null : cursorI.getString(iA7);
                kotlin.jvm.internal.f.f(string3, "<set-?>");
                bVar.f10460g = string3;
                arrayList.add(bVar);
            }
            return arrayList;
        } finally {
            cursorI.close();
            sVarB.m();
        }
    }

    @Override // d0.c
    public final void b() {
        RoomDatabase roomDatabase = this.f10132a;
        roomDatabase.b();
        b bVar = this.f10134c;
        d5.e eVarA = bVar.a();
        roomDatabase.c();
        try {
            eVarA.k();
            roomDatabase.j();
        } finally {
            roomDatabase.g();
            bVar.c(eVarA);
        }
    }

    @Override // d0.c
    public final ArrayList c(List list) {
        RoomDatabase roomDatabase = this.f10132a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            ArrayList arrayListH = this.f10133b.h(list);
            roomDatabase.j();
            return arrayListH;
        } finally {
            roomDatabase.g();
        }
    }
}
