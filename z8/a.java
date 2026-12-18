package z8;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.j0;
import java.io.EOFException;
import java.util.Arrays;
import ka.z;
import y8.d;
import y8.h;
import y8.i;
import y8.j;
import y8.t;
import y8.u;
import y8.w;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f19813q;
    public static final int t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19818c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f19821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f19822h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f19824j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f19825k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public j f19826l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public w f19827m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u f19828n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f19829o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f19812p = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final byte[] f19814r = z.w("#!AMR\n");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f19815s = z.w("#!AMR-WB\n");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19817b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f19816a = new byte[1];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19823i = -1;

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f19813q = iArr;
        t = iArr[8];
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003a  */
    public final int a(i iVar) throws ParserException {
        iVar.i();
        boolean z10 = false;
        byte[] bArr = this.f19816a;
        iVar.a(0, 1, bArr);
        byte b10 = bArr[0];
        if ((b10 & 131) > 0) {
            StringBuilder sb2 = new StringBuilder(42);
            sb2.append("Invalid padding bits for frame header ");
            sb2.append((int) b10);
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
        int i10 = (b10 >> 3) & 15;
        if (i10 >= 0 && i10 <= 15) {
            boolean z11 = this.f19818c;
            if (z11 && (i10 < 10 || i10 > 13)) {
                z10 = true;
            } else {
                if (!z11 && (i10 < 12 || i10 > 14)) {
                    z10 = true;
                }
            }
        }
        if (z10) {
            return this.f19818c ? f19813q[i10] : f19812p[i10];
        }
        String str = this.f19818c ? "WB" : "NB";
        StringBuilder sb3 = new StringBuilder(str.length() + 35);
        sb3.append("Illegal AMR ");
        sb3.append(str);
        sb3.append(" frame type ");
        sb3.append(i10);
        throw ParserException.createForMalformedContainer(sb3.toString(), null);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    @Override // y8.h
    public final int b(i iVar, t tVar) throws ParserException {
        int i10;
        u bVar;
        int i11;
        int iA;
        int i12;
        ka.a.f(this.f19827m);
        int i13 = z.f13456a;
        if (iVar.getPosition() == 0 && !c(iVar)) {
            throw ParserException.createForMalformedContainer("Could not find AMR header.", null);
        }
        if (!this.f19829o) {
            this.f19829o = true;
            boolean z10 = this.f19818c;
            String str = z10 ? "audio/amr-wb" : "audio/3gpp";
            int i14 = z10 ? 16000 : 8000;
            w wVar = this.f19827m;
            j0.a aVar = new j0.a();
            aVar.f6205k = str;
            aVar.f6206l = t;
            aVar.x = 1;
            aVar.f6217y = i14;
            wVar.d(new j0(aVar));
        }
        if (this.f19820f == 0) {
            try {
                int iA2 = a(iVar);
                this.f19819e = iA2;
                this.f19820f = iA2;
                if (this.f19823i == -1) {
                    this.f19822h = iVar.getPosition();
                    this.f19823i = this.f19819e;
                }
                if (this.f19823i == this.f19819e) {
                    this.f19824j++;
                }
                iA = this.f19827m.a(iVar, this.f19820f, true);
                if (iA == -1) {
                    i10 = -1;
                } else {
                    i12 = this.f19820f - iA;
                    this.f19820f = i12;
                    if (i12 <= 0) {
                        this.f19827m.c(this.f19825k + this.d, 1, this.f19819e, 0, null);
                        this.d += 20000;
                    }
                    i10 = 0;
                }
            } catch (EOFException unused) {
            }
        } else {
            iA = this.f19827m.a(iVar, this.f19820f, true);
            if (iA == -1) {
                i10 = -1;
            } else {
                i12 = this.f19820f - iA;
                this.f19820f = i12;
                if (i12 <= 0) {
                    this.f19827m.c(this.f19825k + this.d, 1, this.f19819e, 0, null);
                    this.d += 20000;
                }
                i10 = 0;
            }
        }
        long length = iVar.getLength();
        if (!this.f19821g) {
            int i15 = this.f19817b;
            if ((i15 & 1) == 0 || length == -1 || !((i11 = this.f19823i) == -1 || i11 == this.f19819e)) {
                bVar = new u.b(-9223372036854775807L);
            } else if (this.f19824j >= 20 || i10 == -1) {
                bVar = new d(length, this.f19822h, (int) ((((long) (i11 * 8)) * 1000000) / 20000), i11, (i15 & 2) != 0);
            }
            this.f19828n = bVar;
            this.f19826l.u(bVar);
            this.f19821g = true;
        }
        return i10;
    }

    public final boolean c(i iVar) {
        int length;
        iVar.i();
        byte[] bArr = f19814r;
        byte[] bArr2 = new byte[bArr.length];
        iVar.a(0, bArr.length, bArr2);
        if (Arrays.equals(bArr2, bArr)) {
            this.f19818c = false;
            length = bArr.length;
        } else {
            iVar.i();
            byte[] bArr3 = f19815s;
            byte[] bArr4 = new byte[bArr3.length];
            iVar.a(0, bArr3.length, bArr4);
            if (!Arrays.equals(bArr4, bArr3)) {
                return false;
            }
            this.f19818c = true;
            length = bArr3.length;
        }
        iVar.j(length);
        return true;
    }

    @Override // y8.h
    public final boolean e(i iVar) {
        return c(iVar);
    }

    @Override // y8.h
    public final void f(long j10, long j11) {
        this.d = 0L;
        this.f19819e = 0;
        this.f19820f = 0;
        if (j10 != 0) {
            u uVar = this.f19828n;
            if (uVar instanceof d) {
                d dVar = (d) uVar;
                this.f19825k = ((Math.max(0L, j10 - dVar.f18983b) * 8) * 1000000) / ((long) dVar.f18985e);
                return;
            }
        }
        this.f19825k = 0L;
    }

    @Override // y8.h
    public final void g(j jVar) {
        this.f19826l = jVar;
        this.f19827m = jVar.r(0, 1);
        jVar.m();
    }

    @Override // y8.h
    public final void release() {
    }
}
