package y5;

import androidx.room.RoomDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class o implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f18891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f18892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f18893c;
    public final c d;

    public class a extends a5.i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // a5.i
        public final void d(d5.e eVar, Object obj) throws Throwable {
            m mVar = (m) obj;
            String str = mVar.f18889a;
            if (str == null) {
                eVar.E(1);
            } else {
                eVar.j(1, str);
            }
            byte[] bArrB = androidx.work.b.b(mVar.f18890b);
            if (bArrB == null) {
                eVar.E(2);
            } else {
                eVar.x(2, bArrB);
            }
        }
    }

    public class b extends a5.u {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    public class c extends a5.u {
        public c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "DELETE FROM WorkProgress";
        }
    }

    public o(RoomDatabase roomDatabase) {
        this.f18891a = roomDatabase;
        this.f18892b = new a(roomDatabase);
        this.f18893c = new b(roomDatabase);
        this.d = new c(roomDatabase);
    }
}
