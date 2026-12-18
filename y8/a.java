package y8;

import ka.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0222a f18958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f18959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f18960c;
    public final int d;

    /* JADX INFO: renamed from: y8.a$a, reason: collision with other inner class name */
    public static class C0222a implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f18961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f18962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f18963c = 0;
        public final long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f18964e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f18965f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f18966g;

        public C0222a(d dVar, long j10, long j11, long j12, long j13, long j14) {
            this.f18961a = dVar;
            this.f18962b = j10;
            this.d = j11;
            this.f18964e = j12;
            this.f18965f = j13;
            this.f18966g = j14;
        }

        @Override // y8.u
        public final boolean c() {
            return true;
        }

        @Override // y8.u
        public final u.a h(long j10) {
            v vVar = new v(j10, c.a(this.f18961a.a(j10), this.f18963c, this.d, this.f18964e, this.f18965f, this.f18966g));
            return new u.a(vVar, vVar);
        }

        @Override // y8.u
        public final long i() {
            return this.f18962b;
        }
    }

    public static final class b implements d {
        @Override // y8.a.d
        public final long a(long j10) {
            return j10;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f18967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f18968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f18969c;
        public long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f18970e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f18971f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f18972g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f18973h;

        public c(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
            this.f18967a = j10;
            this.f18968b = j11;
            this.d = j12;
            this.f18970e = j13;
            this.f18971f = j14;
            this.f18972g = j15;
            this.f18969c = j16;
            this.f18973h = a(j11, j12, j13, j14, j15, j16);
        }

        public static long a(long j10, long j11, long j12, long j13, long j14, long j15) {
            if (j13 + 1 >= j14 || j11 + 1 >= j12) {
                return j13;
            }
            long j16 = (long) ((j10 - j11) * ((j14 - j13) / (j12 - j11)));
            return z.i(((j16 + j13) - j15) - (j16 / 20), j13, j14 - 1);
        }
    }

    public interface d {
        long a(long j10);
    }

    public static final class e {
        public static final e d = new e(-3, -9223372036854775807L, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f18974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f18975b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f18976c;

        public e(int i10, long j10, long j11) {
            this.f18974a = i10;
            this.f18975b = j10;
            this.f18976c = j11;
        }

        public static e a(long j10) {
            return new e(0, -9223372036854775807L, j10);
        }
    }

    public interface f {
        e a(i iVar, long j10);

        void b();
    }

    public a(d dVar, f fVar, long j10, long j11, long j12, long j13, long j14, int i10) {
        this.f18959b = fVar;
        this.d = i10;
        this.f18958a = new C0222a(dVar, j10, j11, j12, j13, j14);
    }

    public static int b(i iVar, long j10, t tVar) {
        if (j10 == iVar.getPosition()) {
            return 0;
        }
        tVar.f19022a = j10;
        return 1;
    }

    public final int a(i iVar, t tVar) {
        boolean z10;
        while (true) {
            c cVar = this.f18960c;
            ka.a.f(cVar);
            long j10 = cVar.f18971f;
            long j11 = cVar.f18972g;
            long j12 = cVar.f18973h;
            long j13 = j11 - j10;
            long j14 = this.d;
            f fVar = this.f18959b;
            if (j13 <= j14) {
                this.f18960c = null;
                fVar.b();
                return b(iVar, j10, tVar);
            }
            long position = j12 - iVar.getPosition();
            if (position < 0 || position > 262144) {
                z10 = false;
            } else {
                iVar.j((int) position);
                z10 = true;
            }
            if (!z10) {
                return b(iVar, j12, tVar);
            }
            iVar.i();
            e eVarA = fVar.a(iVar, cVar.f18968b);
            int i10 = eVarA.f18974a;
            if (i10 == -3) {
                this.f18960c = null;
                fVar.b();
                return b(iVar, j12, tVar);
            }
            long j15 = eVarA.f18975b;
            long j16 = eVarA.f18976c;
            if (i10 == -2) {
                cVar.d = j15;
                cVar.f18971f = j16;
                cVar.f18973h = c.a(cVar.f18968b, j15, cVar.f18970e, j16, cVar.f18972g, cVar.f18969c);
            } else {
                if (i10 != -1) {
                    if (i10 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    long position2 = j16 - iVar.getPosition();
                    if (position2 >= 0 && position2 <= 262144) {
                        iVar.j((int) position2);
                    }
                    this.f18960c = null;
                    fVar.b();
                    return b(iVar, j16, tVar);
                }
                cVar.f18970e = j15;
                cVar.f18972g = j16;
                cVar.f18973h = c.a(cVar.f18968b, cVar.d, j15, cVar.f18971f, j16, cVar.f18969c);
            }
        }
    }

    public final void c(long j10) {
        c cVar = this.f18960c;
        if (cVar == null || cVar.f18967a != j10) {
            C0222a c0222a = this.f18958a;
            this.f18960c = new c(j10, c0222a.f18961a.a(j10), c0222a.f18963c, c0222a.d, c0222a.f18964e, c0222a.f18965f, c0222a.f18966g);
        }
    }
}
