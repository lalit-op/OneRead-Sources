package h9;

import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes.dex */
public final class e implements y8.h {
    public final ka.q d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i9.b f11931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y8.j f11932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f11933g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11936j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11937k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11938l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11928a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f11929b = new f(true, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ka.q f11930c = new ka.q(2048);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11935i = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f11934h = -1;

    public e(int i10) {
        ka.q qVar = new ka.q(10);
        this.d = qVar;
        this.f11931e = new i9.b(qVar.f13436a, 1, 0);
    }

    public final int a(y8.i iVar) {
        int i10 = 0;
        while (true) {
            ka.q qVar = this.d;
            iVar.a(0, 10, qVar.f13436a);
            qVar.B(0);
            if (qVar.t() != 4801587) {
                break;
            }
            qVar.C(3);
            int iQ = qVar.q();
            i10 += iQ + 10;
            iVar.g(iQ);
        }
        iVar.i();
        iVar.g(i10);
        if (this.f11934h == -1) {
            this.f11934h = i10;
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00de  */
    /* JADX WARN: Code duplicated, block: B:76:0x0108  */
    @Override // y8.h
    public final int b(y8.i iVar, y8.t tVar) throws ParserException {
        int i10;
        boolean z10;
        ka.a.f(this.f11932f);
        long length = iVar.getLength();
        int i11 = this.f11928a;
        int i12 = i11 & 2;
        int i13 = 4;
        if ((i12 == 0 && ((i11 & 1) == 0 || length == -1)) ? false : true) {
            i9.b bVar = this.f11931e;
            ka.q qVar = this.d;
            if (this.f11936j) {
                i10 = -1;
            } else {
                this.f11935i = -1;
                iVar.i();
                long j10 = 0;
                if (iVar.getPosition() == 0) {
                    a(iVar);
                }
                int i14 = 0;
                while (iVar.e(qVar.f13436a, 0, 2, true)) {
                    try {
                        qVar.B(0);
                        if (!((qVar.w() & 65526) == 65520)) {
                            i14 = 0;
                            break;
                        }
                        if (!iVar.e(qVar.f13436a, 0, i13, true)) {
                            break;
                        }
                        bVar.k(14);
                        int iG = bVar.g(13);
                        if (iG <= 6) {
                            this.f11936j = true;
                            throw ParserException.createForMalformedContainer("Malformed ADTS stream", null);
                        }
                        j10 += (long) iG;
                        i14++;
                        if (i14 == 1000 || !iVar.k(iG - 6, true)) {
                            break;
                            break;
                        }
                        i13 = 4;
                    } catch (EOFException unused) {
                    }
                }
                iVar.i();
                if (i14 > 0) {
                    this.f11935i = (int) (j10 / ((long) i14));
                    i10 = -1;
                } else {
                    i10 = -1;
                    this.f11935i = -1;
                }
                this.f11936j = true;
            }
        } else {
            i10 = -1;
        }
        ka.q qVar2 = this.f11930c;
        int i15 = iVar.read(qVar2.f13436a, 0, 2048);
        boolean z11 = i15 == i10;
        boolean z12 = this.f11938l;
        f fVar = this.f11929b;
        if (z12) {
            z10 = true;
        } else {
            boolean z13 = (i11 & 1) != 0 && this.f11935i > 0;
            if (z13 && fVar.f11957q == -9223372036854775807L && !z11) {
                z10 = true;
            } else {
                if (z13) {
                    long j11 = fVar.f11957q;
                    if (j11 != -9223372036854775807L) {
                        y8.j jVar = this.f11932f;
                        boolean z14 = i12 != 0;
                        int i16 = this.f11935i;
                        jVar.u(new y8.d(length, this.f11934h, (int) ((((long) (i16 * 8)) * 1000000) / j11), i16, z14));
                    } else {
                        this.f11932f.u(new y8.u.b(-9223372036854775807L));
                    }
                } else {
                    this.f11932f.u(new y8.u.b(-9223372036854775807L));
                }
                z10 = true;
                this.f11938l = true;
            }
        }
        if (z11) {
            return -1;
        }
        qVar2.B(0);
        qVar2.A(i15);
        if (!this.f11937k) {
            fVar.e(4, this.f11933g);
            this.f11937k = z10;
        }
        fVar.c(qVar2);
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    @Override // y8.h
    public final boolean e(y8.i iVar) throws EOFException, InterruptedIOException {
        int iA = a(iVar);
        int i10 = iA;
        int i11 = 0;
        int i12 = 0;
        do {
            ka.q qVar = this.d;
            y8.e eVar = (y8.e) iVar;
            eVar.e(qVar.f13436a, 0, 2, false);
            qVar.B(0);
            if ((qVar.w() & 65526) == 65520) {
                i11++;
                if (i11 >= 4 && i12 > 188) {
                    return true;
                }
                eVar.e(qVar.f13436a, 0, 4, false);
                i9.b bVar = this.f11931e;
                bVar.k(14);
                int iG = bVar.g(13);
                if (iG <= 6) {
                    i10++;
                    eVar.f18992f = 0;
                    eVar.k(i10, false);
                    i11 = 0;
                    i12 = 0;
                } else {
                    eVar.k(iG - 6, false);
                    i12 += iG;
                }
            } else {
                i10++;
                eVar.f18992f = 0;
                eVar.k(i10, false);
                i11 = 0;
                i12 = 0;
            }
        } while (i10 - iA < 8192);
        return false;
    }

    @Override // y8.h
    public final void f(long j10, long j11) {
        this.f11937k = false;
        this.f11929b.a();
        this.f11933g = j11;
    }

    @Override // y8.h
    public final void g(y8.j jVar) {
        this.f11932f = jVar;
        this.f11929b.f(jVar, new d0.d(0, 1));
        jVar.m();
    }

    @Override // y8.h
    public final void release() {
    }
}
