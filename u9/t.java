package u9;

import android.os.Handler;
import com.google.android.exoplayer2.j0;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public interface t {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n.b f16626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CopyOnWriteArrayList<C0204a> f16627c;
        public final long d;

        /* JADX INFO: renamed from: u9.t$a$a, reason: collision with other inner class name */
        public static final class C0204a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Handler f16628a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final t f16629b;

            public C0204a(Handler handler, t tVar) {
                this.f16628a = handler;
                this.f16629b = tVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public a(CopyOnWriteArrayList copyOnWriteArrayList, int i10, n.b bVar) {
            this.f16627c = copyOnWriteArrayList;
            this.f16625a = i10;
            this.f16626b = bVar;
            this.d = 0L;
        }

        public final long a(long j10) {
            long jH = ka.z.H(j10);
            if (jH == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.d + jH;
        }

        public final void b(k kVar) {
            for (C0204a c0204a : this.f16627c) {
                ka.z.D(c0204a.f16628a, new p(0, this, c0204a.f16629b, kVar));
            }
        }

        public final void c(h hVar, int i10, int i11, j0 j0Var, int i12, Object obj, long j10, long j11) {
            d(hVar, new k(i10, i11, j0Var, i12, obj, a(j10), a(j11)));
        }

        public final void d(final h hVar, final k kVar) {
            for (C0204a c0204a : this.f16627c) {
                final t tVar = c0204a.f16629b;
                ka.z.D(c0204a.f16628a, new Runnable() { // from class: u9.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        t.a aVar = this.f16622a;
                        tVar.H(aVar.f16625a, aVar.f16626b, hVar, kVar);
                    }
                });
            }
        }

        public final void e(h hVar, int i10, int i11, j0 j0Var, int i12, Object obj, long j10, long j11) {
            f(hVar, new k(i10, i11, j0Var, i12, obj, a(j10), a(j11)));
        }

        public final void f(h hVar, k kVar) {
            for (C0204a c0204a : this.f16627c) {
                ka.z.D(c0204a.f16628a, new o8.a(1, this, c0204a.f16629b, hVar, kVar));
            }
        }

        public final void g(h hVar, int i10, int i11, j0 j0Var, int i12, Object obj, long j10, long j11, IOException iOException, boolean z10) {
            i(hVar, new k(i10, i11, j0Var, i12, obj, a(j10), a(j11)), iOException, z10);
        }

        public final void h(h hVar, int i10, IOException iOException, boolean z10) {
            g(hVar, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z10);
        }

        public final void i(final h hVar, final k kVar, final IOException iOException, final boolean z10) {
            for (C0204a c0204a : this.f16627c) {
                final t tVar = c0204a.f16629b;
                ka.z.D(c0204a.f16628a, new Runnable() { // from class: u9.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        t tVar2 = tVar;
                        h hVar2 = hVar;
                        k kVar2 = kVar;
                        IOException iOException2 = iOException;
                        boolean z11 = z10;
                        t.a aVar = this.f16617a;
                        tVar2.G(aVar.f16625a, aVar.f16626b, hVar2, kVar2, iOException2, z11);
                    }
                });
            }
        }

        public final void j(h hVar, int i10, int i11, j0 j0Var, int i12, Object obj, long j10, long j11) {
            k(hVar, new k(i10, i11, j0Var, i12, obj, a(j10), a(j11)));
        }

        public final void k(h hVar, k kVar) {
            for (C0204a c0204a : this.f16627c) {
                ka.z.D(c0204a.f16628a, new o(0, this, c0204a.f16629b, hVar, kVar));
            }
        }

        public final void l(final k kVar) {
            final n.b bVar = this.f16626b;
            bVar.getClass();
            for (C0204a c0204a : this.f16627c) {
                final t tVar = c0204a.f16629b;
                ka.z.D(c0204a.f16628a, new Runnable() { // from class: u9.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        tVar.B(this.f16614a.f16625a, bVar, kVar);
                    }
                });
            }
        }
    }

    void A(int i10, n.b bVar, h hVar, k kVar);

    void B(int i10, n.b bVar, k kVar);

    void C(int i10, n.b bVar, k kVar);

    void G(int i10, n.b bVar, h hVar, k kVar, IOException iOException, boolean z10);

    void H(int i10, n.b bVar, h hVar, k kVar);

    void q(int i10, n.b bVar, h hVar, k kVar);
}
