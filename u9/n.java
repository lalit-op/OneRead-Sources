package u9;

import android.os.Handler;
import com.google.android.exoplayer2.l1;
import com.google.android.exoplayer2.n0;

/* JADX INFO: loaded from: classes.dex */
public interface n {

    public interface a {
    }

    public static final class b extends m {
        public b(Object obj) {
            super(obj, -1, -1, -1L, -1);
        }

        public b(m mVar) {
            super(mVar);
        }

        public final b b(Object obj) {
            return new b(this.f16603a.equals(obj) ? this : new m(obj, this.f16604b, this.f16605c, this.d, this.f16606e));
        }

        public b(Object obj, int i10, int i11, long j10) {
            super(obj, i10, i11, j10, -1);
        }

        public b(Object obj, long j10, int i10) {
            super(obj, -1, -1, j10, i10);
        }
    }

    public interface c {
        void a(l1 l1Var);
    }

    void a(c cVar);

    void b(Handler handler, t tVar);

    n0 c();

    void d(Handler handler, com.google.android.exoplayer2.drm.c cVar);

    void e(com.google.android.exoplayer2.drm.c cVar);

    void f(l lVar);

    void g();

    void h();

    void i(t tVar);

    void j();

    l k(b bVar, ja.b bVar2, long j10);

    void l(c cVar);

    void m(c cVar);

    void n(c cVar, ja.x xVar, u8.x xVar2);
}
