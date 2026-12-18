package h9;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.j0;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class p implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ka.q f12098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i9.b f12099c;
    public y8.w d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f12100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j0 f12101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f12106k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f12107l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12108m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12109n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12110o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f12111p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f12112q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f12113r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f12114s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f12115u;

    public p(String str) {
        this.f12097a = str;
        ka.q qVar = new ka.q(1024);
        this.f12098b = qVar;
        this.f12099c = new i9.b(qVar.f13436a, 1, 0);
        this.f12106k = -9223372036854775807L;
    }

    @Override // h9.j
    public final void a() {
        this.f12102g = 0;
        this.f12106k = -9223372036854775807L;
        this.f12107l = false;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x014c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x014e  */
    /* JADX WARN: Code duplicated, block: B:55:0x015d A[LOOP:1: B:55:0x015d->B:139:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:59:0x0174  */
    @Override // h9.j
    public final void c(ka.q qVar) throws ParserException {
        int iG;
        int i10;
        boolean zF;
        boolean zF2;
        ka.a.f(this.d);
        while (true) {
            int i11 = qVar.f13438c - qVar.f13437b;
            if (i11 <= 0) {
                return;
            }
            int i12 = this.f12102g;
            if (i12 != 0) {
                if (i12 != 1) {
                    ka.q qVar2 = this.f12098b;
                    i9.b bVar = this.f12099c;
                    if (i12 == 2) {
                        int iR = ((this.f12105j & (-225)) << 8) | qVar.r();
                        this.f12104i = iR;
                        if (iR > qVar2.f13436a.length) {
                            qVar2.y(iR);
                            byte[] bArr = qVar2.f13436a;
                            bVar.getClass();
                            bVar.j(bArr.length, bArr);
                        }
                        this.f12103h = 0;
                        this.f12102g = 3;
                    } else {
                        if (i12 != 3) {
                            throw new IllegalStateException();
                        }
                        int iMin = Math.min(i11, this.f12104i - this.f12103h);
                        qVar.b(this.f12103h, iMin, bVar.f12455b);
                        int i13 = this.f12103h + iMin;
                        this.f12103h = i13;
                        if (i13 == this.f12104i) {
                            bVar.k(0);
                            if (bVar.f()) {
                                if (this.f12107l) {
                                }
                                this.f12102g = 0;
                            } else {
                                this.f12107l = true;
                                int iG2 = bVar.g(1);
                                int iG3 = iG2 == 1 ? bVar.g(1) : 0;
                                this.f12108m = iG3;
                                if (iG3 != 0) {
                                    throw ParserException.createForMalformedContainer(null, null);
                                }
                                if (iG2 == 1) {
                                    bVar.g((bVar.g(2) + 1) * 8);
                                }
                                if (!bVar.f()) {
                                    throw ParserException.createForMalformedContainer(null, null);
                                }
                                int i14 = 6;
                                this.f12109n = bVar.g(6);
                                int iG4 = bVar.g(4);
                                int iG5 = bVar.g(3);
                                if (iG4 != 0 || iG5 != 0) {
                                    throw ParserException.createForMalformedContainer(null, null);
                                }
                                if (iG2 == 0) {
                                    int iE = bVar.e();
                                    int iB = bVar.b();
                                    v8.a.C0210a c0210aB = v8.a.b(bVar, true);
                                    this.f12115u = c0210aB.f17017c;
                                    this.f12113r = c0210aB.f17015a;
                                    this.t = c0210aB.f17016b;
                                    int iB2 = iB - bVar.b();
                                    bVar.k(iE);
                                    byte[] bArr2 = new byte[(iB2 + 7) / 8];
                                    bVar.h(iB2, bArr2);
                                    j0.a aVar = new j0.a();
                                    aVar.f6196a = this.f12100e;
                                    aVar.f6205k = "audio/mp4a-latm";
                                    aVar.f6202h = this.f12115u;
                                    aVar.x = this.t;
                                    aVar.f6217y = this.f12113r;
                                    aVar.f6207m = Collections.singletonList(bArr2);
                                    aVar.f6198c = this.f12097a;
                                    j0 j0Var = new j0(aVar);
                                    if (!j0Var.equals(this.f12101f)) {
                                        this.f12101f = j0Var;
                                        this.f12114s = 1024000000 / ((long) j0Var.f6195z);
                                        this.d.d(j0Var);
                                    }
                                } else {
                                    int iG6 = bVar.g((bVar.g(2) + 1) * 8);
                                    int iB3 = bVar.b();
                                    v8.a.C0210a c0210aB2 = v8.a.b(bVar, true);
                                    this.f12115u = c0210aB2.f17017c;
                                    this.f12113r = c0210aB2.f17015a;
                                    this.t = c0210aB2.f17016b;
                                    bVar.m(iG6 - (iB3 - bVar.b()));
                                }
                                int iG7 = bVar.g(3);
                                this.f12110o = iG7;
                                if (iG7 == 0) {
                                    i14 = 8;
                                } else if (iG7 != 1) {
                                    if (iG7 != 3 && iG7 != 4 && iG7 != 5) {
                                        if (iG7 != 6 && iG7 != 7) {
                                            throw new IllegalStateException();
                                        }
                                        bVar.m(1);
                                    }
                                    zF = bVar.f();
                                    this.f12111p = zF;
                                    this.f12112q = 0L;
                                    if (zF) {
                                        if (iG2 == 1) {
                                            this.f12112q = bVar.g((bVar.g(2) + 1) * 8);
                                        } else {
                                            do {
                                                zF2 = bVar.f();
                                                this.f12112q = (this.f12112q << 8) + ((long) bVar.g(8));
                                            } while (zF2);
                                        }
                                    }
                                    if (bVar.f()) {
                                        bVar.m(8);
                                    }
                                } else {
                                    i14 = 9;
                                }
                                bVar.m(i14);
                                zF = bVar.f();
                                this.f12111p = zF;
                                this.f12112q = 0L;
                                if (zF) {
                                    if (iG2 == 1) {
                                        this.f12112q = bVar.g((bVar.g(2) + 1) * 8);
                                    } else {
                                        do {
                                            zF2 = bVar.f();
                                            this.f12112q = (this.f12112q << 8) + ((long) bVar.g(8));
                                        } while (zF2);
                                    }
                                }
                                if (bVar.f()) {
                                    bVar.m(8);
                                }
                            }
                            if (this.f12108m != 0) {
                                throw ParserException.createForMalformedContainer(null, null);
                            }
                            if (this.f12109n != 0) {
                                throw ParserException.createForMalformedContainer(null, null);
                            }
                            if (this.f12110o != 0) {
                                throw ParserException.createForMalformedContainer(null, null);
                            }
                            int i15 = 0;
                            do {
                                iG = bVar.g(8);
                                i15 += iG;
                            } while (iG == 255);
                            int iE2 = bVar.e();
                            if ((iE2 & 7) == 0) {
                                i10 = iE2 >> 3;
                            } else {
                                bVar.h(i15 * 8, qVar2.f13436a);
                                i10 = 0;
                            }
                            qVar2.B(i10);
                            this.d.b(i15, qVar2);
                            long j10 = this.f12106k;
                            if (j10 != -9223372036854775807L) {
                                this.d.c(j10, 1, i15, 0, null);
                                this.f12106k += this.f12114s;
                            }
                            if (this.f12111p) {
                                bVar.m((int) this.f12112q);
                            }
                            this.f12102g = 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int iR2 = qVar.r();
                    if ((iR2 & 224) == 224) {
                        this.f12105j = iR2;
                        this.f12102g = 2;
                    } else if (iR2 != 86) {
                        this.f12102g = 0;
                    }
                }
            } else if (qVar.r() == 86) {
                this.f12102g = 1;
            }
        }
    }

    @Override // h9.j
    public final void d() {
    }

    @Override // h9.j
    public final void e(int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            this.f12106k = j10;
        }
    }

    @Override // h9.j
    public final void f(y8.j jVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.d = jVar.r(dVar.d, 1);
        dVar.b();
        this.f12100e = dVar.f11927e;
    }
}
