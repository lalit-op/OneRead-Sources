package h9;

import com.google.android.exoplayer2.j0;

/* JADX INFO: loaded from: classes.dex */
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i9.b f11907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ka.q f11908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11909c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y8.w f11910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11914i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f11915j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j0 f11916k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11917l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f11918m;

    public d(String str) {
        i9.b bVar = new i9.b(new byte[16], 1, 0);
        this.f11907a = bVar;
        this.f11908b = new ka.q(bVar.f12455b);
        this.f11911f = 0;
        this.f11912g = 0;
        this.f11913h = false;
        this.f11914i = false;
        this.f11918m = -9223372036854775807L;
        this.f11909c = str;
    }

    @Override // h9.j
    public final void a() {
        this.f11911f = 0;
        this.f11912g = 0;
        this.f11913h = false;
        this.f11914i = false;
        this.f11918m = -9223372036854775807L;
    }

    @Override // h9.j
    public final void c(ka.q qVar) {
        boolean z10;
        ka.a.f(this.f11910e);
        while (true) {
            int i10 = qVar.f13438c - qVar.f13437b;
            if (i10 <= 0) {
                return;
            }
            int i11 = this.f11911f;
            ka.q qVar2 = this.f11908b;
            if (i11 == 0) {
                while (true) {
                    if (qVar.f13438c - qVar.f13437b <= 0) {
                        z10 = false;
                        break;
                    }
                    if (this.f11913h) {
                        int iR = qVar.r();
                        this.f11913h = iR == 172;
                        if (iR == 64 || iR == 65) {
                            this.f11914i = iR == 65;
                            z10 = true;
                            break;
                        }
                    } else {
                        this.f11913h = qVar.r() == 172;
                    }
                }
                if (z10) {
                    this.f11911f = 1;
                    byte[] bArr = qVar2.f13436a;
                    bArr[0] = -84;
                    bArr[1] = (byte) (this.f11914i ? 65 : 64);
                    this.f11912g = 2;
                }
            } else if (i11 == 1) {
                byte[] bArr2 = qVar2.f13436a;
                int iMin = Math.min(i10, 16 - this.f11912g);
                qVar.b(this.f11912g, iMin, bArr2);
                int i12 = this.f11912g + iMin;
                this.f11912g = i12;
                if (i12 == 16) {
                    i9.b bVar = this.f11907a;
                    bVar.k(0);
                    v8.c.a aVarB = v8.c.b(bVar);
                    j0 j0Var = this.f11916k;
                    int i13 = aVarB.f17024a;
                    if (j0Var == null || 2 != j0Var.f6194y || i13 != j0Var.f6195z || !"audio/ac4".equals(j0Var.f6183l)) {
                        j0.a aVar = new j0.a();
                        aVar.f6196a = this.d;
                        aVar.f6205k = "audio/ac4";
                        aVar.x = 2;
                        aVar.f6217y = i13;
                        aVar.f6198c = this.f11909c;
                        j0 j0Var2 = new j0(aVar);
                        this.f11916k = j0Var2;
                        this.f11910e.d(j0Var2);
                    }
                    this.f11917l = aVarB.f17025b;
                    this.f11915j = (((long) aVarB.f17026c) * 1000000) / ((long) this.f11916k.f6195z);
                    qVar2.B(0);
                    this.f11910e.b(16, qVar2);
                    this.f11911f = 2;
                }
            } else if (i11 == 2) {
                int iMin2 = Math.min(i10, this.f11917l - this.f11912g);
                this.f11910e.b(iMin2, qVar);
                int i14 = this.f11912g + iMin2;
                this.f11912g = i14;
                int i15 = this.f11917l;
                if (i14 == i15) {
                    long j10 = this.f11918m;
                    if (j10 != -9223372036854775807L) {
                        this.f11910e.c(j10, 1, i15, 0, null);
                        this.f11918m += this.f11915j;
                    }
                    this.f11911f = 0;
                }
            }
        }
    }

    @Override // h9.j
    public final void d() {
    }

    @Override // h9.j
    public final void e(int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            this.f11918m = j10;
        }
    }

    @Override // h9.j
    public final void f(y8.j jVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.d = dVar.f11927e;
        dVar.b();
        this.f11910e = jVar.r(dVar.d, 1);
    }
}
