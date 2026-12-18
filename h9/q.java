package h9;

import com.google.android.exoplayer2.j0;

/* JADX INFO: loaded from: classes.dex */
public final class q implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ka.q f12116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v8.n.a f12117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12118c;
    public y8.w d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f12119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12120f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12122h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12123i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f12124j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12125k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f12126l;

    public q(String str) {
        ka.q qVar = new ka.q(4);
        this.f12116a = qVar;
        qVar.f13436a[0] = -1;
        this.f12117b = new v8.n.a();
        this.f12126l = -9223372036854775807L;
        this.f12118c = str;
    }

    @Override // h9.j
    public final void a() {
        this.f12120f = 0;
        this.f12121g = 0;
        this.f12123i = false;
        this.f12126l = -9223372036854775807L;
    }

    @Override // h9.j
    public final void c(ka.q qVar) {
        ka.a.f(this.d);
        while (true) {
            int i10 = qVar.f13438c;
            int i11 = qVar.f13437b;
            int i12 = i10 - i11;
            if (i12 <= 0) {
                return;
            }
            int i13 = this.f12120f;
            ka.q qVar2 = this.f12116a;
            if (i13 == 0) {
                byte[] bArr = qVar.f13436a;
                while (true) {
                    if (i11 >= i10) {
                        qVar.B(i10);
                        break;
                    }
                    byte b10 = bArr[i11];
                    boolean z10 = (b10 & 255) == 255;
                    boolean z11 = this.f12123i && (b10 & 224) == 224;
                    this.f12123i = z10;
                    if (z11) {
                        qVar.B(i11 + 1);
                        this.f12123i = false;
                        qVar2.f13436a[1] = bArr[i11];
                        this.f12121g = 2;
                        this.f12120f = 1;
                        break;
                    }
                    i11++;
                }
            } else if (i13 == 1) {
                int iMin = Math.min(i12, 4 - this.f12121g);
                qVar.b(this.f12121g, iMin, qVar2.f13436a);
                int i14 = this.f12121g + iMin;
                this.f12121g = i14;
                if (i14 >= 4) {
                    qVar2.B(0);
                    int iC = qVar2.c();
                    v8.n.a aVar = this.f12117b;
                    if (aVar.a(iC)) {
                        this.f12125k = aVar.f17070c;
                        if (!this.f12122h) {
                            long j10 = ((long) aVar.f17073g) * 1000000;
                            int i15 = aVar.d;
                            this.f12124j = j10 / ((long) i15);
                            j0.a aVar2 = new j0.a();
                            aVar2.f6196a = this.f12119e;
                            aVar2.f6205k = aVar.f17069b;
                            aVar2.f6206l = 4096;
                            aVar2.x = aVar.f17071e;
                            aVar2.f6217y = i15;
                            aVar2.f6198c = this.f12118c;
                            this.d.d(new j0(aVar2));
                            this.f12122h = true;
                        }
                        qVar2.B(0);
                        this.d.b(4, qVar2);
                        this.f12120f = 2;
                    } else {
                        this.f12121g = 0;
                        this.f12120f = 1;
                    }
                }
            } else {
                if (i13 != 2) {
                    throw new IllegalStateException();
                }
                int iMin2 = Math.min(i12, this.f12125k - this.f12121g);
                this.d.b(iMin2, qVar);
                int i16 = this.f12121g + iMin2;
                this.f12121g = i16;
                int i17 = this.f12125k;
                if (i16 >= i17) {
                    long j11 = this.f12126l;
                    if (j11 != -9223372036854775807L) {
                        this.d.c(j11, 1, i17, 0, null);
                        this.f12126l += this.f12124j;
                    }
                    this.f12121g = 0;
                    this.f12120f = 0;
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
            this.f12126l = j10;
        }
    }

    @Override // h9.j
    public final void f(y8.j jVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.f12119e = dVar.f11927e;
        dVar.b();
        this.d = jVar.r(dVar.d, 1);
    }
}
