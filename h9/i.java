package h9;

import com.google.android.exoplayer2.j0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<d0.a> f11973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y8.w[] f11974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11975c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f11977f = -9223372036854775807L;

    public i(List<d0.a> list) {
        this.f11973a = list;
        this.f11974b = new y8.w[list.size()];
    }

    @Override // h9.j
    public final void a() {
        this.f11975c = false;
        this.f11977f = -9223372036854775807L;
    }

    @Override // h9.j
    public final void c(ka.q qVar) {
        boolean z10;
        boolean z11;
        if (this.f11975c) {
            if (this.d == 2) {
                if (qVar.f13438c - qVar.f13437b == 0) {
                    z11 = false;
                } else {
                    if (qVar.r() != 32) {
                        this.f11975c = false;
                    }
                    this.d--;
                    z11 = this.f11975c;
                }
                if (!z11) {
                    return;
                }
            }
            if (this.d == 1) {
                if (qVar.f13438c - qVar.f13437b == 0) {
                    z10 = false;
                } else {
                    if (qVar.r() != 0) {
                        this.f11975c = false;
                    }
                    this.d--;
                    z10 = this.f11975c;
                }
                if (!z10) {
                    return;
                }
            }
            int i10 = qVar.f13437b;
            int i11 = qVar.f13438c - i10;
            for (y8.w wVar : this.f11974b) {
                qVar.B(i10);
                wVar.b(i11, qVar);
            }
            this.f11976e += i11;
        }
    }

    @Override // h9.j
    public final void d() {
        if (this.f11975c) {
            if (this.f11977f != -9223372036854775807L) {
                for (y8.w wVar : this.f11974b) {
                    wVar.c(this.f11977f, 1, this.f11976e, 0, null);
                }
            }
            this.f11975c = false;
        }
    }

    @Override // h9.j
    public final void e(int i10, long j10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f11975c = true;
        if (j10 != -9223372036854775807L) {
            this.f11977f = j10;
        }
        this.f11976e = 0;
        this.d = 2;
    }

    @Override // h9.j
    public final void f(y8.j jVar, d0.d dVar) {
        int i10 = 0;
        while (true) {
            y8.w[] wVarArr = this.f11974b;
            if (i10 >= wVarArr.length) {
                return;
            }
            d0.a aVar = this.f11973a.get(i10);
            dVar.a();
            dVar.b();
            y8.w wVarR = jVar.r(dVar.d, 3);
            j0.a aVar2 = new j0.a();
            dVar.b();
            aVar2.f6196a = dVar.f11927e;
            aVar2.f6205k = "application/dvbsubs";
            aVar2.f6207m = Collections.singletonList(aVar.f11920b);
            aVar2.f6198c = aVar.f11919a;
            wVarR.d(new j0(aVar2));
            wVarArr[i10] = wVarR;
            i10++;
        }
    }
}
