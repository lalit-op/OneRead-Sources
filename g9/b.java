package g9;

import java.util.Arrays;
import ka.q;
import ka.z;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import y8.m;
import y8.n;
import y8.o;
import y8.p;
import y8.u;

/* JADX INFO: loaded from: classes.dex */
public final class b extends h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p f11570n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f11571o;

    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p f11572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p.a f11573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f11574c = -1;
        public long d = -1;

        public a(p pVar, p.a aVar) {
            this.f11572a = pVar;
            this.f11573b = aVar;
        }

        @Override // g9.f
        public final long a(y8.i iVar) {
            long j10 = this.d;
            if (j10 < 0) {
                return -1L;
            }
            long j11 = -(j10 + 2);
            this.d = -1L;
            return j11;
        }

        @Override // g9.f
        public final u b() {
            ka.a.e(this.f11574c != -1);
            return new o(this.f11572a, this.f11574c);
        }

        @Override // g9.f
        public final void c(long j10) {
            long[] jArr = this.f11573b.f19013a;
            this.d = jArr[z.f(jArr, j10, true)];
        }
    }

    @Override // g9.h
    public final long b(q qVar) {
        byte[] bArr = qVar.f13436a;
        if (!(bArr[0] == -1)) {
            return -1L;
        }
        int i10 = (bArr[2] & 255) >> 4;
        if (i10 == 6 || i10 == 7) {
            qVar.C(4);
            qVar.x();
        }
        int iB = m.b(i10, qVar);
        qVar.B(0);
        return iB;
    }

    @Override // g9.h
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    public final boolean c(q qVar, long j10, h.a aVar) {
        byte[] bArr = qVar.f13436a;
        p pVar = this.f11570n;
        if (pVar == null) {
            p pVar2 = new p(bArr, 17);
            this.f11570n = pVar2;
            aVar.f11602a = pVar2.c(Arrays.copyOfRange(bArr, 9, qVar.f13438c), null);
            return true;
        }
        byte b10 = bArr[0];
        if ((b10 & 127) == 3) {
            p.a aVarA = n.a(qVar);
            p pVar3 = new p(pVar.f19002a, pVar.f19003b, pVar.f19004c, pVar.d, pVar.f19005e, pVar.f19007g, pVar.f19008h, pVar.f19010j, aVarA, pVar.f19012l);
            this.f11570n = pVar3;
            this.f11571o = new a(pVar3, aVarA);
            return true;
        }
        if (!(b10 == -1)) {
            return true;
        }
        a aVar2 = this.f11571o;
        if (aVar2 != null) {
            aVar2.f11574c = j10;
            aVar.f11603b = aVar2;
        }
        aVar.f11602a.getClass();
        return false;
    }

    @Override // g9.h
    public final void d(boolean z10) {
        super.d(z10);
        if (z10) {
            this.f11570n = null;
            this.f11571o = null;
        }
    }
}
