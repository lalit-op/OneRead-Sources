package w1;

/* JADX INFO: loaded from: classes.dex */
public final class m extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public l[] f17428k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f17429l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f17430m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f17431n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f17432o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f17433p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f17434q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f17435r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f17436s = false;

    public m(int i10, int i11) {
        if (i10 < 1) {
            throw new IllegalArgumentException("The number of rows must be greater than 1");
        }
        if (i11 < 1) {
            throw new IllegalArgumentException("The number of columns must be greater than 1");
        }
        this.f17429l = i10;
        this.f17430m = i11;
        this.f17428k = new l[i10 * i11];
    }

    @Override // w1.b, w1.g
    public final void dispose() {
        if (this.f17428k == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            l[] lVarArr = this.f17428k;
            if (i10 >= lVarArr.length) {
                this.f17428k = null;
                return;
            }
            l lVar = lVarArr[i10];
            if (lVar != null) {
                n nVar = lVar.f17425e;
                if (nVar != null) {
                    nVar.dispose();
                    lVar.f17425e = null;
                }
                lVar.f17426f = null;
                p1.b bVar = lVar.f17427g;
                if (bVar != null) {
                    bVar.f15137b = null;
                    p1.a aVar = bVar.f15140f;
                    if (aVar != null) {
                        aVar.f15135b = null;
                        bVar.f15140f = null;
                    }
                    lVar.f17427g = null;
                }
            }
            i10++;
        }
    }

    @Override // w1.b, w1.g
    public final short getType() {
        return (short) 6;
    }
}
