package h9;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class t implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f12134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i9.b f12135b = new i9.b(new byte[10], 1, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12136c = 0;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ka.w f12137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12141i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12142j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12143k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f12144l;

    public t(j jVar) {
        this.f12134a = jVar;
    }

    @Override // h9.d0
    public final void a() {
        this.f12136c = 0;
        this.d = 0;
        this.f12140h = false;
        this.f12134a.a();
    }

    @Override // h9.d0
    public final void b(ka.w wVar, y8.j jVar, d0.d dVar) {
        this.f12137e = wVar;
        this.f12134a.f(jVar, dVar);
    }

    @Override // h9.d0
    public final void c(int i10, ka.q qVar) {
        boolean z10;
        int i11;
        ka.a.f(this.f12137e);
        int i12 = i10 & 1;
        j jVar = this.f12134a;
        int i13 = -1;
        int i14 = 3;
        int i15 = 2;
        if (i12 != 0) {
            int i16 = this.f12136c;
            if (i16 != 0 && i16 != 1) {
                if (i16 == 2) {
                    Log.w("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i16 != 3) {
                        throw new IllegalStateException();
                    }
                    int i17 = this.f12142j;
                    if (i17 != -1) {
                        StringBuilder sb2 = new StringBuilder(59);
                        sb2.append("Unexpected start indicator: expected ");
                        sb2.append(i17);
                        sb2.append(" more bytes");
                        Log.w("PesReader", sb2.toString());
                    }
                    jVar.d();
                }
            }
            this.f12136c = 1;
            this.d = 0;
        }
        int i18 = i10;
        while (true) {
            int i19 = qVar.f13438c;
            int i20 = qVar.f13437b;
            int i21 = i19 - i20;
            if (i21 <= 0) {
                return;
            }
            int i22 = this.f12136c;
            if (i22 != 0) {
                i9.b bVar = this.f12135b;
                if (i22 != 1) {
                    if (i22 != i15) {
                        if (i22 != i14) {
                            throw new IllegalStateException();
                        }
                        int i23 = this.f12142j;
                        int i24 = i23 == i13 ? 0 : i21 - i23;
                        if (i24 > 0) {
                            i21 -= i24;
                            qVar.A(i20 + i21);
                        }
                        jVar.c(qVar);
                        int i25 = this.f12142j;
                        if (i25 != i13) {
                            int i26 = i25 - i21;
                            this.f12142j = i26;
                            if (i26 == 0) {
                                jVar.d();
                                this.f12136c = 1;
                                this.d = 0;
                            }
                        }
                    } else if (d(Math.min(10, this.f12141i), qVar, bVar.f12455b) && d(this.f12141i, qVar, null)) {
                        bVar.k(0);
                        this.f12144l = -9223372036854775807L;
                        if (this.f12138f) {
                            bVar.m(4);
                            long jG = ((long) bVar.g(i14)) << 30;
                            bVar.m(1);
                            long jG2 = jG | ((long) (bVar.g(15) << 15));
                            bVar.m(1);
                            long jG3 = jG2 | ((long) bVar.g(15));
                            bVar.m(1);
                            if (!this.f12140h && this.f12139g) {
                                bVar.m(4);
                                long jG4 = ((long) bVar.g(3)) << 30;
                                bVar.m(1);
                                long jG5 = ((long) (bVar.g(15) << 15)) | jG4;
                                bVar.m(1);
                                long jG6 = jG5 | ((long) bVar.g(15));
                                bVar.m(1);
                                this.f12137e.b(jG6);
                                this.f12140h = true;
                            }
                            this.f12144l = this.f12137e.b(jG3);
                        }
                        i18 |= this.f12143k ? 4 : 0;
                        jVar.e(i18, this.f12144l);
                        i11 = 3;
                        this.f12136c = i11;
                        this.d = 0;
                    }
                } else if (d(9, qVar, bVar.f12455b)) {
                    bVar.k(0);
                    int iG = bVar.g(24);
                    if (iG != 1) {
                        a.a.m(41, "Unexpected start code prefix: ", iG, "PesReader");
                        this.f12142j = -1;
                        z10 = false;
                    } else {
                        bVar.m(8);
                        int iG2 = bVar.g(16);
                        bVar.m(5);
                        this.f12143k = bVar.f();
                        bVar.m(2);
                        this.f12138f = bVar.f();
                        this.f12139g = bVar.f();
                        bVar.m(6);
                        int iG3 = bVar.g(8);
                        this.f12141i = iG3;
                        if (iG2 == 0) {
                            this.f12142j = -1;
                        } else {
                            int i27 = ((iG2 + 6) - 9) - iG3;
                            this.f12142j = i27;
                            if (i27 < 0) {
                                a.a.m(47, "Found negative packet payload size: ", i27, "PesReader");
                                this.f12142j = -1;
                            }
                        }
                        z10 = true;
                    }
                    i11 = z10 ? 2 : 0;
                    this.f12136c = i11;
                    this.d = 0;
                }
            } else {
                qVar.C(i21);
            }
            i13 = -1;
            i14 = 3;
            i15 = 2;
        }
    }

    public final boolean d(int i10, ka.q qVar, byte[] bArr) {
        int iMin = Math.min(qVar.f13438c - qVar.f13437b, i10 - this.d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            qVar.C(iMin);
        } else {
            qVar.b(this.d, iMin, bArr);
        }
        int i11 = this.d + iMin;
        this.d = i11;
        return i11 == i10;
    }
}
