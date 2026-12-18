package b9;

import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import java.io.EOFException;
import java.io.InterruptedIOException;
import ka.q;
import y8.e;
import y8.h;
import y8.i;
import y8.j;
import y8.s;
import y8.t;
import y8.u;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j f4733f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4735h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4736i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4737j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4738k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4739l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f4740m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4741n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.flv.a f4742o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.flv.b f4743p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f4729a = new q(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f4730b = new q(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f4731c = new q(11);
    public final q d = new q();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f4732e = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4734g = 1;

    public final q a(i iVar) {
        int i10 = this.f4739l;
        q qVar = this.d;
        byte[] bArr = qVar.f13436a;
        if (i10 > bArr.length) {
            qVar.z(0, new byte[Math.max(bArr.length * 2, i10)]);
        } else {
            qVar.B(0);
        }
        qVar.A(this.f4739l);
        iVar.readFully(qVar.f13436a, 0, this.f4739l);
        return qVar;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00be  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:91:0x00cc A[SYNTHETIC] */
    @Override // y8.h
    public final int b(i iVar, t tVar) {
        long j10;
        boolean z10;
        boolean z11;
        TagPayloadReader tagPayloadReader;
        long j11;
        ka.a.f(this.f4733f);
        while (true) {
            int i10 = this.f4734g;
            boolean z12 = false;
            if (i10 == 1) {
                q qVar = this.f4730b;
                if (iVar.c(qVar.f13436a, 0, 9, true)) {
                    qVar.B(0);
                    qVar.C(4);
                    int iR = qVar.r();
                    boolean z13 = (iR & 4) != 0;
                    z12 = (iR & 1) != 0;
                    if (z13 && this.f4742o == null) {
                        this.f4742o = new com.google.android.exoplayer2.extractor.flv.a(this.f4733f.r(8, 1));
                    }
                    if (z12 && this.f4743p == null) {
                        this.f4743p = new com.google.android.exoplayer2.extractor.flv.b(this.f4733f.r(9, 2));
                    }
                    this.f4733f.m();
                    this.f4737j = (qVar.c() - 9) + 4;
                    this.f4734g = 2;
                    z12 = true;
                }
                if (!z12) {
                    return -1;
                }
            } else if (i10 == 2) {
                iVar.j(this.f4737j);
                this.f4737j = 0;
                this.f4734g = 3;
            } else if (i10 == 3) {
                q qVar2 = this.f4731c;
                if (iVar.c(qVar2.f13436a, 0, 11, true)) {
                    qVar2.B(0);
                    this.f4738k = qVar2.r();
                    this.f4739l = qVar2.t();
                    this.f4740m = qVar2.t();
                    this.f4740m = (((long) (qVar2.r() << 24)) | this.f4740m) * 1000;
                    qVar2.C(3);
                    this.f4734g = 4;
                    z12 = true;
                }
                if (!z12) {
                    return -1;
                }
            } else {
                if (i10 != 4) {
                    throw new IllegalStateException();
                }
                boolean z14 = this.f4735h;
                b bVar = this.f4732e;
                if (z14) {
                    j10 = this.f4736i + this.f4740m;
                } else {
                    j10 = bVar.f4744b == -9223372036854775807L ? 0L : this.f4740m;
                }
                int i11 = this.f4738k;
                if (i11 != 8 || this.f4742o == null) {
                    if (i11 == 9 && this.f4743p != null) {
                        if (!this.f4741n) {
                            this.f4733f.u(new u.b(-9223372036854775807L));
                            this.f4741n = true;
                        }
                        tagPayloadReader = this.f4743p;
                    } else if (i11 != 18 || this.f4741n) {
                        iVar.j(this.f4739l);
                        z10 = false;
                        z11 = false;
                    } else {
                        q qVarA = a(iVar);
                        bVar.getClass();
                        bVar.b(j10, qVarA);
                        long j12 = bVar.f4744b;
                        if (j12 != -9223372036854775807L) {
                            this.f4733f.u(new s(bVar.d, bVar.f4745c, j12));
                            this.f4741n = true;
                        }
                        z11 = true;
                    }
                    if (!this.f4735h && z10) {
                        this.f4735h = true;
                        if (bVar.f4744b == -9223372036854775807L) {
                            j11 = -this.f4740m;
                        } else {
                            j11 = 0;
                        }
                        this.f4736i = j11;
                    }
                    this.f4737j = 4;
                    this.f4734g = 2;
                    if (z11) {
                        return 0;
                    }
                } else {
                    if (!this.f4741n) {
                        this.f4733f.u(new u.b(-9223372036854775807L));
                        this.f4741n = true;
                    }
                    tagPayloadReader = this.f4742o;
                }
                q qVarA2 = a(iVar);
                z10 = tagPayloadReader.a(qVarA2) && tagPayloadReader.b(j10, qVarA2);
                z11 = true;
                if (!this.f4735h) {
                    this.f4735h = true;
                    if (bVar.f4744b == -9223372036854775807L) {
                        j11 = -this.f4740m;
                    } else {
                        j11 = 0;
                    }
                    this.f4736i = j11;
                }
                this.f4737j = 4;
                this.f4734g = 2;
                if (z11) {
                    return 0;
                }
            }
        }
    }

    @Override // y8.h
    public final boolean e(i iVar) throws EOFException, InterruptedIOException {
        q qVar = this.f4729a;
        e eVar = (e) iVar;
        eVar.e(qVar.f13436a, 0, 3, false);
        qVar.B(0);
        if (qVar.t() != 4607062) {
            return false;
        }
        eVar.e(qVar.f13436a, 0, 2, false);
        qVar.B(0);
        if ((qVar.w() & 250) != 0) {
            return false;
        }
        eVar.e(qVar.f13436a, 0, 4, false);
        qVar.B(0);
        int iC = qVar.c();
        eVar.f18992f = 0;
        eVar.k(iC, false);
        eVar.e(qVar.f13436a, 0, 4, false);
        qVar.B(0);
        return qVar.c() == 0;
    }

    @Override // y8.h
    public final void f(long j10, long j11) {
        if (j10 == 0) {
            this.f4734g = 1;
            this.f4735h = false;
        } else {
            this.f4734g = 3;
        }
        this.f4737j = 0;
    }

    @Override // y8.h
    public final void g(j jVar) {
        this.f4733f = jVar;
    }

    @Override // y8.h
    public final void release() {
    }
}
