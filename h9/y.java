package h9;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;

/* JADX INFO: loaded from: classes.dex */
public final class y implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f12170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ka.q f12171b = new ka.q(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12172c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12174f;

    public y(x xVar) {
        this.f12170a = xVar;
    }

    @Override // h9.d0
    public final void a() {
        this.f12174f = true;
    }

    @Override // h9.d0
    public final void b(ka.w wVar, y8.j jVar, d0.d dVar) {
        this.f12170a.b(wVar, jVar, dVar);
        this.f12174f = true;
    }

    @Override // h9.d0
    public final void c(int i10, ka.q qVar) {
        boolean z10 = (i10 & 1) != 0;
        int iR = z10 ? qVar.f13437b + qVar.r() : -1;
        if (this.f12174f) {
            if (!z10) {
                return;
            }
            this.f12174f = false;
            qVar.B(iR);
            this.d = 0;
        }
        while (true) {
            int i11 = qVar.f13438c;
            int i12 = qVar.f13437b;
            if (i11 - i12 <= 0) {
                return;
            }
            int i13 = this.d;
            ka.q qVar2 = this.f12171b;
            if (i13 < 3) {
                if (i13 == 0) {
                    int iR2 = qVar.r();
                    qVar.B(qVar.f13437b - 1);
                    if (iR2 == 255) {
                        this.f12174f = true;
                        return;
                    }
                }
                int iMin = Math.min(qVar.f13438c - qVar.f13437b, 3 - this.d);
                qVar.b(this.d, iMin, qVar2.f13436a);
                int i14 = this.d + iMin;
                this.d = i14;
                if (i14 == 3) {
                    qVar2.B(0);
                    qVar2.A(3);
                    qVar2.C(1);
                    int iR3 = qVar2.r();
                    int iR4 = qVar2.r();
                    this.f12173e = (iR3 & 128) != 0;
                    int i15 = (((iR3 & 15) << 8) | iR4) + 3;
                    this.f12172c = i15;
                    byte[] bArr = qVar2.f13436a;
                    if (bArr.length < i15) {
                        qVar2.a(Math.min(4098, Math.max(i15, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(i11 - i12, this.f12172c - i13);
                qVar.b(this.d, iMin2, qVar2.f13436a);
                int i16 = this.d + iMin2;
                this.d = i16;
                int i17 = this.f12172c;
                if (i16 != i17) {
                    continue;
                } else {
                    if (this.f12173e) {
                        byte[] bArr2 = qVar2.f13436a;
                        int i18 = ka.z.f13456a;
                        int i19 = -1;
                        for (int i20 = 0; i20 < i17; i20++) {
                            i19 = ka.z.f13466l[((i19 >>> 24) ^ (bArr2[i20] & 255)) & FunctionEval.FunctionID.EXTERNAL_FUNC] ^ (i19 << 8);
                        }
                        if (i19 != 0) {
                            this.f12174f = true;
                            return;
                        }
                        i17 = this.f12172c - 4;
                    }
                    qVar2.A(i17);
                    qVar2.B(0);
                    this.f12170a.c(qVar2);
                    this.d = 0;
                }
            }
        }
    }
}
