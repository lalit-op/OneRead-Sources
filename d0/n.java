package d0;

import a5.s;
import android.database.Cursor;
import androidx.room.RoomDatabase;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f10147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f10148b;

    public class a extends a5.i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "INSERT OR REPLACE INTO `t_ufpm` (`id`,`filePath`,`bl_1`,`bl_2`,`bs_1`,`bs_2`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) {
            e0.h hVar = (e0.h) obj;
            eVar.s(1, hVar.f10513a);
            String str = hVar.f10514b;
            if (str == null) {
                eVar.E(2);
            } else {
                eVar.j(2, str);
            }
            eVar.s(3, hVar.f10515c);
            eVar.s(4, hVar.d);
            String str2 = hVar.f10516e;
            if (str2 == null) {
                eVar.E(5);
            } else {
                eVar.j(5, str2);
            }
            String str3 = hVar.f10517f;
            if (str3 == null) {
                eVar.E(6);
            } else {
                eVar.j(6, str3);
            }
        }
    }

    public n(RoomDatabase roomDatabase) {
        this.f10147a = roomDatabase;
        this.f10148b = new a(roomDatabase);
    }

    @Override // d0.m
    public final ArrayList a() {
        s sVarB = s.b(0, "SELECT * FROM t_ufpm");
        RoomDatabase roomDatabase = this.f10147a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            int iA = c5.b.a(cursorI, FacebookMediationAdapter.KEY_ID);
            int iA2 = c5.b.a(cursorI, "filePath");
            int iA3 = c5.b.a(cursorI, "bl_1");
            int iA4 = c5.b.a(cursorI, "bl_2");
            int iA5 = c5.b.a(cursorI, "bs_1");
            int iA6 = c5.b.a(cursorI, "bs_2");
            ArrayList arrayList = new ArrayList(cursorI.getCount());
            while (cursorI.moveToNext()) {
                e0.h hVar = new e0.h();
                hVar.f10513a = cursorI.getLong(iA);
                String string = null;
                String string2 = cursorI.isNull(iA2) ? null : cursorI.getString(iA2);
                kotlin.jvm.internal.f.f(string2, "<set-?>");
                hVar.f10514b = string2;
                hVar.f10515c = cursorI.getLong(iA3);
                hVar.d = cursorI.getLong(iA4);
                String string3 = cursorI.isNull(iA5) ? null : cursorI.getString(iA5);
                kotlin.jvm.internal.f.f(string3, "<set-?>");
                hVar.f10516e = string3;
                if (!cursorI.isNull(iA6)) {
                    string = cursorI.getString(iA6);
                }
                kotlin.jvm.internal.f.f(string, "<set-?>");
                hVar.f10517f = string;
                arrayList.add(hVar);
            }
            return arrayList;
        } finally {
            cursorI.close();
            sVarB.m();
        }
    }

    @Override // d0.m
    public final long b(e0.h hVar) {
        RoomDatabase roomDatabase = this.f10147a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            long jG = this.f10148b.g(hVar);
            roomDatabase.j();
            return jG;
        } finally {
            roomDatabase.g();
        }
    }
}
