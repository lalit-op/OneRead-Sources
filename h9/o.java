package h9;

import android.util.Log;
import com.google.android.exoplayer2.j0;

/* JADX INFO: loaded from: classes.dex */
public final class o implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y8.w f12093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12094c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12096f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ka.q f12092a = new ka.q(10);
    public long d = -9223372036854775807L;

    @Override // h9.j
    public final void a() {
        this.f12094c = false;
        this.d = -9223372036854775807L;
    }

    @Override // h9.j
    public final void c(ka.q qVar) {
        ka.a.f(this.f12093b);
        if (this.f12094c) {
            int i10 = qVar.f13438c - qVar.f13437b;
            int i11 = this.f12096f;
            if (i11 < 10) {
                int iMin = Math.min(i10, 10 - i11);
                byte[] bArr = qVar.f13436a;
                int i12 = qVar.f13437b;
                ka.q qVar2 = this.f12092a;
                System.arraycopy(bArr, i12, qVar2.f13436a, this.f12096f, iMin);
                if (this.f12096f + iMin == 10) {
                    qVar2.B(0);
                    if (73 != qVar2.r() || 68 != qVar2.r() || 51 != qVar2.r()) {
                        Log.w("Id3Reader", "Discarding invalid ID3 tag");
                        this.f12094c = false;
                        return;
                    } else {
                        qVar2.C(3);
                        this.f12095e = qVar2.q() + 10;
                    }
                }
            }
            int iMin2 = Math.min(i10, this.f12095e - this.f12096f);
            this.f12093b.b(iMin2, qVar);
            this.f12096f += iMin2;
        }
    }

    @Override // h9.j
    public final void d() {
        int i10;
        ka.a.f(this.f12093b);
        if (this.f12094c && (i10 = this.f12095e) != 0 && this.f12096f == i10) {
            long j10 = this.d;
            if (j10 != -9223372036854775807L) {
                this.f12093b.c(j10, 1, i10, 0, null);
            }
            this.f12094c = false;
        }
    }

    @Override // h9.j
    public final void e(int i10, long j10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f12094c = true;
        if (j10 != -9223372036854775807L) {
            this.d = j10;
        }
        this.f12095e = 0;
        this.f12096f = 0;
    }

    @Override // h9.j
    public final void f(y8.j jVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        y8.w wVarR = jVar.r(dVar.d, 5);
        this.f12093b = wVarR;
        j0.a aVar = new j0.a();
        dVar.b();
        aVar.f6196a = dVar.f11927e;
        aVar.f6205k = "application/id3";
        wVarR.d(new j0(aVar));
    }
}
