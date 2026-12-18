package i2;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g[] f12276b;

    public d(int i10) {
        this.f12276b = new g[i10];
    }

    public final void a(g gVar) {
        int i10 = this.f12275a;
        g[] gVarArr = this.f12276b;
        if (i10 >= gVarArr.length) {
            g[] gVarArr2 = new g[i10 + 5];
            System.arraycopy(gVarArr, 0, gVarArr2, 0, i10);
            this.f12276b = gVarArr2;
        }
        g[] gVarArr3 = this.f12276b;
        int i11 = this.f12275a;
        gVarArr3[i11] = gVar;
        this.f12275a = i11 + 1;
    }

    public final void b() {
        if (this.f12276b != null) {
            for (int i10 = 0; i10 < this.f12275a; i10++) {
                this.f12276b[i10].dispose();
                this.f12276b[i10] = null;
            }
            this.f12276b = null;
        }
        this.f12275a = 0;
    }

    public final g c(long j10) {
        int i10;
        int i11 = this.f12275a;
        if (i11 != 0 && j10 >= 0 && j10 < ((a) this.f12276b[i11 - 1]).f12265b) {
            int i12 = 0;
            while (true) {
                i10 = (i11 + i12) / 2;
                a aVar = (a) this.f12276b[i10];
                long j11 = aVar.f12264a;
                long j12 = aVar.f12265b;
                if (j10 >= j11 && j10 < j12) {
                    break;
                }
                if (j11 > j10) {
                    i11 = i10 - 1;
                } else if (j12 <= j10) {
                    i12 = i10 + 1;
                }
            }
        } else {
            i10 = -1;
        }
        return d(i10);
    }

    public final g d(int i10) {
        if (i10 < 0 || i10 >= this.f12275a) {
            return null;
        }
        return this.f12276b[i10];
    }
}
