package u9;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.h1;
import com.google.android.exoplayer2.j0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements l, l.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f16528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l.a f16529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a[] f16530c = new a[0];
    public long d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f16531e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f16532f;

    public final class a implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z f16533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f16534b;

        public a(z zVar) {
            this.f16533a = zVar;
        }

        @Override // u9.z
        public final boolean a() {
            return !b.this.f() && this.f16533a.a();
        }

        @Override // u9.z
        public final int b(t1.b bVar, DecoderInputBuffer decoderInputBuffer, int i10) {
            b bVar2 = b.this;
            if (bVar2.f()) {
                return -3;
            }
            if (this.f16534b) {
                decoderInputBuffer.f17580a = 4;
                return -4;
            }
            int iB = this.f16533a.b(bVar, decoderInputBuffer, i10);
            if (iB != -5) {
                long j10 = bVar2.f16532f;
                if (j10 == Long.MIN_VALUE || ((iB != -4 || decoderInputBuffer.f5992e < j10) && !(iB == -3 && bVar2.d() == Long.MIN_VALUE && !decoderInputBuffer.d))) {
                    return iB;
                }
                decoderInputBuffer.h();
                decoderInputBuffer.f17580a = 4;
                this.f16534b = true;
                return -4;
            }
            j0 j0Var = (j0) bVar.f16149c;
            j0Var.getClass();
            int i11 = j0Var.B;
            int i12 = j0Var.C;
            if (i11 != 0 || i12 != 0) {
                if (bVar2.f16531e != 0) {
                    i11 = 0;
                }
                if (bVar2.f16532f != Long.MIN_VALUE) {
                    i12 = 0;
                }
                j0.a aVarA = j0Var.a();
                aVarA.A = i11;
                aVarA.B = i12;
                bVar.f16149c = aVarA.a();
            }
            return -5;
        }

        @Override // u9.z
        public final void d() {
            this.f16533a.d();
        }

        @Override // u9.z
        public final int e(long j10) {
            if (b.this.f()) {
                return -3;
            }
            return this.f16533a.e(j10);
        }
    }

    public b(i iVar, long j10) {
        this.f16528a = iVar;
        this.f16532f = j10;
    }

    @Override // u9.l, u9.a0
    public final long a() {
        long jA = this.f16528a.a();
        if (jA != Long.MIN_VALUE) {
            long j10 = this.f16532f;
            if (j10 == Long.MIN_VALUE || jA < j10) {
                return jA;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // u9.l, u9.a0
    public final boolean b(long j10) {
        return this.f16528a.b(j10);
    }

    @Override // u9.l, u9.a0
    public final boolean c() {
        return this.f16528a.c();
    }

    @Override // u9.l, u9.a0
    public final long d() {
        long jD = this.f16528a.d();
        if (jD != Long.MIN_VALUE) {
            long j10 = this.f16532f;
            if (j10 == Long.MIN_VALUE || jD < j10) {
                return jD;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // u9.l, u9.a0
    public final void e(long j10) {
        this.f16528a.e(j10);
    }

    public final boolean f() {
        return this.d != -9223372036854775807L;
    }

    @Override // u9.l.a
    public final void g(l lVar) {
        l.a aVar = this.f16529b;
        aVar.getClass();
        aVar.g(this);
    }

    @Override // u9.l
    public final void i() {
        this.f16528a.i();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // u9.l
    public final long j(long j10) {
        this.d = -9223372036854775807L;
        boolean z10 = false;
        for (a aVar : this.f16530c) {
            if (aVar != null) {
                aVar.f16534b = false;
            }
        }
        long j11 = this.f16528a.j(j10);
        if (j11 == j10) {
            z10 = true;
        } else if (j11 >= this.f16531e) {
            long j12 = this.f16532f;
            if (j12 == Long.MIN_VALUE || j11 <= j12) {
                z10 = true;
            }
        }
        ka.a.e(z10);
        return j11;
    }

    @Override // u9.l
    public final long k(long j10, h1 h1Var) {
        long j11 = this.f16531e;
        if (j10 == j11) {
            return j11;
        }
        long jI = ka.z.i(h1Var.f6149a, 0L, j10 - j11);
        long j12 = h1Var.f6150b;
        long j13 = this.f16532f;
        long jI2 = ka.z.i(j12, 0L, j13 == Long.MIN_VALUE ? Long.MAX_VALUE : j13 - j10);
        if (jI != h1Var.f6149a || jI2 != h1Var.f6150b) {
            h1Var = new h1(jI, jI2);
        }
        return this.f16528a.k(j10, h1Var);
    }

    @Override // u9.l
    public final void l(l.a aVar, long j10) {
        this.f16529b = aVar;
        this.f16528a.l(this, j10);
    }

    @Override // u9.a0.a
    public final void m(a0 a0Var) {
        l.a aVar = this.f16529b;
        aVar.getClass();
        aVar.m(this);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084  */
    @Override // u9.l
    public final long n(ia.f[] fVarArr, boolean[] zArr, z[] zVarArr, boolean[] zArr2, long j10) {
        long j11;
        boolean z10;
        this.f16530c = new a[zVarArr.length];
        z[] zVarArr2 = new z[zVarArr.length];
        int i10 = 0;
        while (true) {
            z zVar = null;
            if (i10 >= zVarArr.length) {
                break;
            }
            a[] aVarArr = this.f16530c;
            a aVar = (a) zVarArr[i10];
            aVarArr[i10] = aVar;
            if (aVar != null) {
                zVar = aVar.f16533a;
            }
            zVarArr2[i10] = zVar;
            i10++;
        }
        long jN = this.f16528a.n(fVarArr, zArr, zVarArr2, zArr2, j10);
        boolean z11 = true;
        if (f()) {
            long j12 = this.f16531e;
            if (j10 != j12) {
                j11 = -9223372036854775807L;
            } else {
                if (j12 == 0) {
                    z10 = false;
                    break;
                }
                int length = fVarArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        z10 = false;
                        break;
                    }
                    ia.f fVar = fVarArr[i11];
                    if (fVar != null) {
                        j0 j0VarM = fVar.m();
                        if (!ka.n.a(j0VarM.f6183l, j0VarM.f6180i)) {
                            z10 = true;
                            break;
                        }
                    }
                    i11++;
                }
                if (z10) {
                    j11 = jN;
                } else {
                    j11 = -9223372036854775807L;
                }
            }
        } else {
            j11 = -9223372036854775807L;
        }
        this.d = j11;
        if (jN != j10) {
            if (jN >= this.f16531e) {
                long j13 = this.f16532f;
                if (j13 != Long.MIN_VALUE && jN > j13) {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
        }
        ka.a.e(z11);
        for (int i12 = 0; i12 < zVarArr.length; i12++) {
            z zVar2 = zVarArr2[i12];
            if (zVar2 == null) {
                this.f16530c[i12] = null;
            } else {
                a[] aVarArr2 = this.f16530c;
                a aVar2 = aVarArr2[i12];
                if (aVar2 == null || aVar2.f16533a != zVar2) {
                    aVarArr2[i12] = new a(zVar2);
                }
            }
            zVarArr[i12] = this.f16530c[i12];
        }
        return jN;
    }

    @Override // u9.l
    public final long o() {
        if (f()) {
            long j10 = this.d;
            this.d = -9223372036854775807L;
            long jO = o();
            return jO != -9223372036854775807L ? jO : j10;
        }
        long jO2 = this.f16528a.o();
        if (jO2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z10 = true;
        ka.a.e(jO2 >= this.f16531e);
        long j11 = this.f16532f;
        if (j11 != Long.MIN_VALUE && jO2 > j11) {
            z10 = false;
        }
        ka.a.e(z10);
        return jO2;
    }

    @Override // u9.l
    public final f0 p() {
        return this.f16528a.p();
    }

    @Override // u9.l
    public final void t(long j10, boolean z10) {
        this.f16528a.t(j10, z10);
    }
}
