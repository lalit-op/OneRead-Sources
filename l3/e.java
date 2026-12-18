package l3;

import i2.g;
import i2.j;
import i2.k;

/* JADX INFO: loaded from: classes.dex */
public final class e extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i2.d[] f13713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i2.d[] f13714c = new i2.d[6];
    public i2.d[] d = new i2.d[4];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p1.b f13715e;

    public e() {
        i2.d[] dVarArr = new i2.d[6];
        this.f13713b = dVarArr;
        dVarArr[0] = new i2.d(5);
        this.f13713b[1] = new i2.d(3);
        this.f13713b[2] = new i2.d(3);
        this.f13713b[3] = new i2.d(5);
        this.f13713b[4] = new i2.d(5);
        this.f13713b[5] = new i2.d(5);
        this.f13714c[0] = new i2.d(100);
        this.f13714c[1] = new i2.d(3);
        this.f13714c[2] = new i2.d(3);
        this.f13714c[3] = new i2.d(5);
        this.f13714c[4] = new i2.d(5);
        this.f13714c[5] = new i2.d(5);
        this.d[0] = new i2.d(5);
        this.d[1] = new i2.d(5);
        this.d[2] = new i2.d(5);
        this.d[3] = new i2.d(5);
    }

    @Override // i2.j, i2.f
    public final g a(long j10) {
        i2.d dVarO = o(j10);
        if (dVarO != null) {
            return dVarO.c(j10);
        }
        return null;
    }

    @Override // i2.j, i2.f
    public final void c(g gVar, long j10) {
        g gVarQ;
        if (gVar.getType() == 2) {
            i2.d dVarP = p(j10);
            if (dVarP != null) {
                dVarP.a(gVar);
                return;
            }
            return;
        }
        if (((-1152921504606846976L) & j10) == 5764607523034234880L && (gVarQ = q(j10)) != null) {
            ((k) gVarQ).a((i2.a) gVar);
            return;
        }
        i2.d dVarM = m(j10);
        if (dVarM != null) {
            dVarM.a(gVar);
        }
    }

    @Override // i2.j, i2.f
    public final g d(int i10) {
        i2.d dVarM = m(0L);
        if (dVarM != null) {
            return dVarM.d(i10);
        }
        return null;
    }

    @Override // i2.j, i2.f
    public final void dispose() {
        super.dispose();
        int i10 = 0;
        if (this.f13713b != null) {
            int i11 = 0;
            while (true) {
                i2.d[] dVarArr = this.f13713b;
                if (i11 >= dVarArr.length) {
                    break;
                }
                dVarArr[i11].b();
                this.f13713b[i11] = null;
                i11++;
            }
            this.f13713b = null;
        }
        if (this.f13714c != null) {
            int i12 = 0;
            while (true) {
                i2.d[] dVarArr2 = this.f13714c;
                if (i12 >= dVarArr2.length) {
                    break;
                }
                dVarArr2[i12].b();
                this.f13714c[i12] = null;
                i12++;
            }
            this.f13714c = null;
        }
        if (this.d == null) {
            return;
        }
        while (true) {
            i2.d[] dVarArr3 = this.d;
            if (i10 >= dVarArr3.length) {
                this.d = null;
                return;
            } else {
                dVarArr3[i10].b();
                this.d[i10] = null;
                i10++;
            }
        }
    }

    @Override // i2.j, i2.f
    public final int f(long j10) {
        g gVarQ;
        if (((-1152921504606846976L) & j10) == 5764607523034234880L && (gVarQ = q(j10)) != null) {
            return ((k) gVarQ).d.f12275a;
        }
        i2.d dVarM = m(j10);
        if (dVarM != null) {
            return dVarM.f12275a;
        }
        return 0;
    }

    @Override // i2.j, i2.f
    public final void h(k kVar) {
        this.f13713b[0].a(kVar);
    }

    @Override // i2.j, i2.f
    public final g i(long j10) {
        if (((-1152921504606846976L) & j10) == 5764607523034234880L) {
            try {
                g gVarQ = q(j10);
                if (gVarQ != null) {
                    return ((k) gVarQ).d.c(j10);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return null;
            }
        }
        i2.d dVarM = m(j10);
        if (dVarM != null) {
            return dVarM.c(j10);
        }
        return null;
    }

    @Override // i2.j, i2.f
    public final g j() {
        return this.f13713b[0].c(0L);
    }

    @Override // i2.j
    public final long k() {
        i2.d dVarO = o(0L);
        if (dVarO != null) {
            return ((i2.a) dVarO.d(dVarO.f12275a - 1)).f12265b - ((i2.a) dVarO.d(0)).f12264a;
        }
        return 0L;
    }

    public final void l(i2.a aVar, long j10) {
        if (aVar.getType() == 1) {
            c(aVar, j10);
        }
        i2.d dVarO = o(j10);
        if (dVarO != null) {
            dVarO.a(aVar);
        }
    }

    public final i2.d m(long j10) {
        long j11 = j10 & (-1152921504606846976L);
        if (j11 == 0) {
            return this.f13714c[0];
        }
        if (j11 == 1152921504606846976L) {
            return this.f13714c[1];
        }
        if (j11 == 2305843009213693952L) {
            return this.f13714c[2];
        }
        if (j11 == 3458764513820540928L) {
            return this.f13714c[3];
        }
        if (j11 == 4611686018427387904L) {
            return this.f13714c[4];
        }
        if (j11 == 5764607523034234880L) {
            return this.f13714c[5];
        }
        return null;
    }

    public final g n(long j10) {
        i2.d dVarP;
        g gVarI = i(j10);
        int iB = ((i2.b) ((i2.a) gVarI).f12266c).b((short) 4107, true);
        if (iB == Integer.MIN_VALUE) {
            iB = -1;
        }
        return (iB < 0 || (dVarP = p(j10)) == null) ? gVarI : dVarP.c(j10);
    }

    public final i2.d o(long j10) {
        long j11 = j10 & (-1152921504606846976L);
        if (j11 == 0) {
            return this.f13713b[0];
        }
        if (j11 == 1152921504606846976L) {
            return this.f13713b[1];
        }
        if (j11 == 2305843009213693952L) {
            return this.f13713b[2];
        }
        if (j11 == 3458764513820540928L) {
            return this.f13713b[3];
        }
        if (j11 == 4611686018427387904L) {
            return this.f13713b[4];
        }
        if (j11 == 5764607523034234880L) {
            return this.f13713b[5];
        }
        return null;
    }

    public final i2.d p(long j10) {
        long j11 = j10 & (-1152921504606846976L);
        if (j11 == 0) {
            return this.d[0];
        }
        if (j11 == 1152921504606846976L) {
            return this.d[1];
        }
        if (j11 == 2305843009213693952L) {
            return this.d[2];
        }
        if (j11 == 5764607523034234880L) {
            return this.d[3];
        }
        return null;
    }

    public final g q(long j10) {
        long j11 = (j10 & 1152921500311879680L) >> 32;
        try {
            i2.d dVar = this.f13713b[5];
            if (dVar != null) {
                return dVar.d((int) j11);
            }
            return null;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }
}
