package g9;

import java.io.EOFException;
import java.io.IOException;
import ka.z;
import y8.u;
import y8.v;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f11558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f11560c;
    public final h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f11562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f11563g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f11564h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f11565i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f11566j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f11567k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f11568l;

    /* JADX INFO: renamed from: g9.a$a, reason: collision with other inner class name */
    public final class C0124a implements u {
        public C0124a() {
        }

        @Override // y8.u
        public final boolean c() {
            return true;
        }

        @Override // y8.u
        public final u.a h(long j10) {
            a aVar = a.this;
            long j11 = (((long) aVar.d.f11597i) * j10) / 1000000;
            long j12 = aVar.f11559b;
            long j13 = aVar.f11560c;
            v vVar = new v(j10, z.i(((((j13 - j12) * j11) / aVar.f11562f) + j12) - 30000, j12, j13 - 1));
            return new u.a(vVar, vVar);
        }

        @Override // y8.u
        public final long i() {
            a aVar = a.this;
            return (aVar.f11562f * 1000000) / ((long) aVar.d.f11597i);
        }
    }

    public a(h hVar, long j10, long j11, long j12, long j13, boolean z10) {
        ka.a.c(j10 >= 0 && j11 > j10);
        this.d = hVar;
        this.f11559b = j10;
        this.f11560c = j11;
        if (j12 == j11 - j10 || z10) {
            this.f11562f = j13;
            this.f11561e = 4;
        } else {
            this.f11561e = 0;
        }
        this.f11558a = new e();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    @Override // g9.f
    public final long a(y8.i iVar) throws IOException {
        long j10;
        boolean z10;
        long j11;
        long jI;
        int i10 = this.f11561e;
        long j12 = this.f11560c;
        e eVar = this.f11558a;
        if (i10 == 0) {
            long position = iVar.getPosition();
            this.f11563g = position;
            this.f11561e = 1;
            long j13 = j12 - 65307;
            if (j13 > position) {
                return j13;
            }
        } else if (i10 != 1) {
            if (i10 == 2) {
                if (this.f11565i == this.f11566j) {
                    eVar = eVar;
                    j11 = -1;
                    jI = -1;
                } else {
                    long position2 = iVar.getPosition();
                    if (eVar.b(iVar, this.f11566j)) {
                        eVar.a(iVar, false);
                        iVar.i();
                        long j14 = this.f11564h;
                        long j15 = eVar.f11583b;
                        long j16 = j14 - j15;
                        int i11 = eVar.d + eVar.f11585e;
                        if (0 > j16 || j16 >= 72000) {
                            if (j16 < 0) {
                                this.f11566j = position2;
                                this.f11568l = j15;
                            } else {
                                this.f11565i = iVar.getPosition() + ((long) i11);
                                this.f11567k = eVar.f11583b;
                            }
                            long j17 = this.f11566j;
                            long j18 = this.f11565i;
                            if (j17 - j18 < 100000) {
                                this.f11566j = j18;
                                jI = j18;
                            } else {
                                long position3 = iVar.getPosition() - (((long) i11) * (j16 <= 0 ? 2L : 1L));
                                long j19 = this.f11566j;
                                long j20 = this.f11565i;
                                jI = z.i((((j19 - j20) * j16) / (this.f11568l - this.f11567k)) + position3, j20, j19 - 1);
                            }
                        } else {
                            eVar = eVar;
                            j11 = -1;
                            jI = -1;
                        }
                    } else {
                        long j21 = this.f11565i;
                        if (j21 == position2) {
                            throw new IOException("No ogg page can be found.");
                        }
                        jI = j21;
                    }
                    j11 = -1;
                }
                if (jI != j11) {
                    return jI;
                }
                this.f11561e = 3;
            } else {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return -1L;
                    }
                    throw new IllegalStateException();
                }
                eVar = eVar;
                j11 = -1;
            }
            e eVar2 = eVar;
            while (true) {
                eVar2.b(iVar, j11);
                eVar2.a(iVar, false);
                if (eVar2.f11583b > this.f11564h) {
                    iVar.i();
                    this.f11561e = 4;
                    return -(this.f11567k + 2);
                }
                iVar.j(eVar2.d + eVar2.f11585e);
                this.f11565i = iVar.getPosition();
                this.f11567k = eVar2.f11583b;
                j11 = -1;
            }
        }
        eVar.f11582a = 0;
        eVar.f11583b = 0L;
        eVar.f11584c = 0;
        eVar.d = 0;
        eVar.f11585e = 0;
        if (!eVar.b(iVar, -1L)) {
            throw new EOFException();
        }
        eVar.a(iVar, false);
        iVar.j(eVar.d + eVar.f11585e);
        do {
            j10 = eVar.f11583b;
            if ((eVar.f11582a & 4) == 4 || !eVar.b(iVar, -1L) || iVar.getPosition() >= j12 || !eVar.a(iVar, true)) {
                break;
            }
            try {
                iVar.j(eVar.d + eVar.f11585e);
                z10 = true;
            } catch (EOFException unused) {
                z10 = false;
            }
        } while (z10);
        this.f11562f = j10;
        this.f11561e = 4;
        return this.f11563g;
    }

    @Override // g9.f
    public final u b() {
        if (this.f11562f != 0) {
            return new C0124a();
        }
        return null;
    }

    @Override // g9.f
    public final void c(long j10) {
        this.f11564h = z.i(j10, 0L, this.f11562f - 1);
        this.f11561e = 2;
        this.f11565i = this.f11559b;
        this.f11566j = this.f11560c;
        this.f11567k = 0L;
        this.f11568l = this.f11562f;
    }
}
