package a9;

import java.util.Objects;
import ka.q;
import y8.i;
import y8.m;
import y8.p;

/* JADX INFO: loaded from: classes.dex */
public final class a extends y8.a {

    /* JADX INFO: renamed from: a9.a$a, reason: collision with other inner class name */
    public static final class C0003a implements y8.a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p f194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final m.a f196c = new m.a();

        public C0003a(p pVar, int i10) {
            this.f194a = pVar;
            this.f195b = i10;
        }

        @Override // y8.a.f
        public final y8.a.e a(i iVar, long j10) {
            long position = iVar.getPosition();
            long jC = c(iVar);
            long jF = iVar.f();
            iVar.g(Math.max(6, this.f194a.f19004c));
            long jC2 = c(iVar);
            long jF2 = iVar.f();
            if (jC > j10 || jC2 <= j10) {
                return jC2 <= j10 ? new y8.a.e(-2, jC2, jF2) : new y8.a.e(-1, jC, position);
            }
            return y8.a.e.a(jF);
        }

        @Override // y8.a.f
        public final /* synthetic */ void b() {
        }

        public final long c(i iVar) {
            m.a aVar;
            p pVar;
            int iD;
            while (true) {
                long jF = iVar.f();
                long length = iVar.getLength() - 6;
                aVar = this.f196c;
                pVar = this.f194a;
                if (jF >= length) {
                    break;
                }
                long jF2 = iVar.f();
                byte[] bArr = new byte[2];
                int i10 = 0;
                boolean zA = false;
                iVar.a(0, 2, bArr);
                int i11 = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
                int i12 = this.f195b;
                if (i11 != i12) {
                    iVar.i();
                    iVar.g((int) (jF2 - iVar.getPosition()));
                } else {
                    q qVar = new q(16);
                    System.arraycopy(bArr, 0, qVar.f13436a, 0, 2);
                    byte[] bArr2 = qVar.f13436a;
                    while (i10 < 14 && (iD = iVar.d(2 + i10, 14 - i10, bArr2)) != -1) {
                        i10 += iD;
                    }
                    qVar.A(i10);
                    iVar.i();
                    iVar.g((int) (jF2 - iVar.getPosition()));
                    zA = m.a(qVar, pVar, i12, aVar);
                }
                if (zA) {
                    break;
                }
                iVar.g(1);
            }
            if (iVar.f() < iVar.getLength() - 6) {
                return aVar.f18999a;
            }
            iVar.g((int) (iVar.getLength() - iVar.f()));
            return pVar.f19010j;
        }
    }

    public a(p pVar, int i10, long j10, long j11) {
        long j12;
        long j13;
        Objects.requireNonNull(pVar);
        s6.b bVar = new s6.b(pVar, 9);
        C0003a c0003a = new C0003a(pVar, i10);
        long jB = pVar.b();
        long j14 = pVar.f19010j;
        int i11 = pVar.f19004c;
        int i12 = pVar.d;
        if (i12 > 0) {
            j12 = (((long) i12) + ((long) i11)) / 2;
            j13 = 1;
        } else {
            int i13 = pVar.f19003b;
            int i14 = pVar.f19002a;
            j12 = ((((i14 != i13 || i14 <= 0) ? 4096L : i14) * ((long) pVar.f19007g)) * ((long) pVar.f19008h)) / 8;
            j13 = 64;
        }
        super(bVar, c0003a, jB, j14, j10, j11, j12 + j13, Math.max(6, i11));
    }
}
