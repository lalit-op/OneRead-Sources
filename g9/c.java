package g9;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.j0;
import java.util.Arrays;
import ka.q;
import ka.z;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import y8.j;
import y8.t;
import y8.u;
import y8.w;
import y8.y;

/* JADX INFO: loaded from: classes.dex */
public final class c implements y8.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f11575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f11576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11577c;

    @EnsuresNonNullIf(expression = {"streamReader"}, result = true)
    public final boolean a(y8.i iVar) {
        boolean zC;
        h gVar;
        e eVar = new e();
        if (eVar.a(iVar, true) && (eVar.f11582a & 2) == 2) {
            int iMin = Math.min(eVar.f11585e, 8);
            q qVar = new q(iMin);
            iVar.a(0, iMin, qVar.f13436a);
            qVar.B(0);
            if (qVar.f13438c - qVar.f13437b >= 5 && qVar.r() == 127 && qVar.s() == 1179402563) {
                gVar = new b();
            } else {
                qVar.B(0);
                try {
                    zC = y.c(1, qVar, true);
                } catch (ParserException unused) {
                    zC = false;
                }
                if (zC) {
                    gVar = new i();
                } else {
                    qVar.B(0);
                    if (g.e(qVar, g.f11588n)) {
                        gVar = new g();
                    }
                }
            }
            this.f11576b = gVar;
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0173  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    @Override // y8.h
    public final int b(y8.i iVar, t tVar) throws ParserException {
        q qVar;
        boolean z10;
        byte[] bArr;
        ka.a.f(this.f11575a);
        if (this.f11576b == null) {
            if (!a(iVar)) {
                throw ParserException.createForMalformedContainer("Failed to determine bitstream type", null);
            }
            iVar.i();
        }
        if (!this.f11577c) {
            w wVarR = this.f11575a.r(0, 1);
            this.f11575a.m();
            h hVar = this.f11576b;
            hVar.f11592c = this.f11575a;
            hVar.f11591b = wVarR;
            hVar.d(true);
            this.f11577c = true;
        }
        h hVar2 = this.f11576b;
        ka.a.f(hVar2.f11591b);
        int i10 = z.f13456a;
        int i11 = hVar2.f11596h;
        d dVar = hVar2.f11590a;
        if (i11 == 0) {
            while (true) {
                boolean zA = dVar.a(iVar);
                qVar = dVar.f11579b;
                if (!zA) {
                    hVar2.f11596h = 3;
                    z10 = false;
                    break;
                }
                long position = iVar.getPosition();
                long j10 = hVar2.f11594f;
                hVar2.f11599k = position - j10;
                if (!hVar2.c(qVar, j10, hVar2.f11598j)) {
                    z10 = true;
                    break;
                }
                hVar2.f11594f = iVar.getPosition();
            }
            if (z10) {
                j0 j0Var = hVar2.f11598j.f11602a;
                hVar2.f11597i = j0Var.f6195z;
                if (!hVar2.f11601m) {
                    hVar2.f11591b.d(j0Var);
                    hVar2.f11601m = true;
                }
                b.a aVar = hVar2.f11598j.f11603b;
                if (aVar == null) {
                    if (iVar.getLength() == -1) {
                        hVar2.d = new h.b();
                    } else {
                        e eVar = dVar.f11578a;
                        hVar2.d = new a(hVar2, hVar2.f11594f, iVar.getLength(), eVar.d + eVar.f11585e, eVar.f11583b, (eVar.f11582a & 4) != 0);
                    }
                    hVar2.f11596h = 2;
                    bArr = qVar.f13436a;
                    if (bArr.length == 65025) {
                        return 0;
                    }
                    qVar.z(qVar.f13438c, Arrays.copyOf(bArr, Math.max(65025, qVar.f13438c)));
                    return 0;
                }
                hVar2.d = aVar;
                hVar2.f11596h = 2;
                bArr = qVar.f13436a;
                if (bArr.length == 65025) {
                    return 0;
                }
                qVar.z(qVar.f13438c, Arrays.copyOf(bArr, Math.max(65025, qVar.f13438c)));
                return 0;
            }
        } else {
            if (i11 == 1) {
                iVar.j((int) hVar2.f11594f);
                hVar2.f11596h = 2;
                return 0;
            }
            if (i11 == 2) {
                long jA = hVar2.d.a(iVar);
                if (jA >= 0) {
                    tVar.f19022a = jA;
                    return 1;
                }
                if (jA < -1) {
                    hVar2.a(-(jA + 2));
                }
                if (!hVar2.f11600l) {
                    u uVarB = hVar2.d.b();
                    ka.a.f(uVarB);
                    hVar2.f11592c.u(uVarB);
                    hVar2.f11600l = true;
                }
                if (hVar2.f11599k > 0 || dVar.a(iVar)) {
                    hVar2.f11599k = 0L;
                    q qVar2 = dVar.f11579b;
                    long jB = hVar2.b(qVar2);
                    if (jB >= 0) {
                        long j11 = hVar2.f11595g;
                        if (j11 + jB >= hVar2.f11593e) {
                            long j12 = (j11 * 1000000) / ((long) hVar2.f11597i);
                            hVar2.f11591b.b(qVar2.f13438c, qVar2);
                            hVar2.f11591b.c(j12, 1, qVar2.f13438c, 0, null);
                            hVar2.f11593e = -1L;
                        }
                    }
                    hVar2.f11595g += jB;
                    return 0;
                }
                hVar2.f11596h = 3;
            } else if (i11 != 3) {
                throw new IllegalStateException();
            }
        }
        return -1;
    }

    @Override // y8.h
    public final boolean e(y8.i iVar) {
        try {
            return a(iVar);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // y8.h
    public final void f(long j10, long j11) {
        h hVar = this.f11576b;
        if (hVar != null) {
            d dVar = hVar.f11590a;
            e eVar = dVar.f11578a;
            eVar.f11582a = 0;
            eVar.f11583b = 0L;
            eVar.f11584c = 0;
            eVar.d = 0;
            eVar.f11585e = 0;
            dVar.f11579b.y(0);
            dVar.f11580c = -1;
            dVar.f11581e = false;
            if (j10 == 0) {
                hVar.d(!hVar.f11600l);
                return;
            }
            if (hVar.f11596h != 0) {
                long j12 = (((long) hVar.f11597i) * j11) / 1000000;
                hVar.f11593e = j12;
                f fVar = hVar.d;
                int i10 = z.f13456a;
                fVar.c(j12);
                hVar.f11596h = 2;
            }
        }
    }

    @Override // y8.h
    public final void g(j jVar) {
        this.f11575a = jVar;
    }

    @Override // y8.h
    public final void release() {
    }
}
