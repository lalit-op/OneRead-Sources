package y5;

import androidx.room.RoomDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f18887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f18888b;

    public class a extends a5.i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) {
            j jVar = (j) obj;
            String str = jVar.f18885a;
            if (str == null) {
                eVar.E(1);
            } else {
                eVar.j(1, str);
            }
            String str2 = jVar.f18886b;
            if (str2 == null) {
                eVar.E(2);
            } else {
                eVar.j(2, str2);
            }
        }
    }

    public l(RoomDatabase roomDatabase) {
        this.f18887a = roomDatabase;
        this.f18888b = new a(roomDatabase);
    }
}
