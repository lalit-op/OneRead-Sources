package w1;

/* JADX INFO: loaded from: classes.dex */
public final class n extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f17437k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public i2.k f17438l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j2.h f17439m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte f17440n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f17441o;

    public n() {
        this.f17406j = -1;
    }

    @Override // w1.b, w1.g
    public final void dispose() {
        super.dispose();
        i2.k kVar = this.f17438l;
        if (kVar != null) {
            kVar.dispose();
            this.f17438l = null;
        }
    }

    @Override // w1.b, w1.g
    public final short getType() {
        return (short) 1;
    }
}
