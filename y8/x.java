package y8;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f19033a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f19034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19035c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19038g;

    public final void a(w wVar, w.a aVar) {
        if (this.f19035c > 0) {
            wVar.c(this.d, this.f19036e, this.f19037f, this.f19038g, aVar);
            this.f19035c = 0;
        }
    }

    public final void b(w wVar, long j10, int i10, int i11, int i12, w.a aVar) {
        if (!(this.f19038g <= i11 + i12)) {
            throw new IllegalStateException("TrueHD chunk samples must be contiguous in the sample queue.");
        }
        if (this.f19034b) {
            int i13 = this.f19035c;
            int i14 = i13 + 1;
            this.f19035c = i14;
            if (i13 == 0) {
                this.d = j10;
                this.f19036e = i10;
                this.f19037f = 0;
            }
            this.f19037f += i11;
            this.f19038g = i12;
            if (i14 >= 16) {
                a(wVar, aVar);
            }
        }
    }

    public final void c(i iVar) {
        if (this.f19034b) {
            return;
        }
        int i10 = 0;
        byte[] bArr = this.f19033a;
        iVar.a(0, 10, bArr);
        iVar.i();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b10 = bArr[7];
            if ((b10 & 254) == 186) {
                i10 = 40 << ((bArr[((b10 & 255) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i10 == 0) {
            return;
        }
        this.f19034b = true;
    }
}
