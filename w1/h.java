package w1;

/* JADX INFO: loaded from: classes.dex */
public class h extends e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d f17417n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d f17418o;

    @Override // w1.e, w1.b, w1.g
    public void dispose() {
        this.f17417n = null;
        this.f17418o = null;
    }

    @Override // w1.e, w1.b, w1.g
    public short getType() {
        return (short) 4;
    }

    public final void n(byte b10, int i10, int i11) {
        d dVar = this.f17418o;
        if (dVar == null) {
            this.f17418o = new d(b10, i10, i11);
            return;
        }
        dVar.f17410c = b10;
        dVar.f17408a = i10;
        dVar.f17409b = i11;
    }

    public final void o(byte b10, int i10, int i11) {
        d dVar = this.f17417n;
        if (dVar == null) {
            this.f17417n = new d(b10, i10, i11);
            return;
        }
        dVar.f17410c = b10;
        dVar.f17408a = i10;
        dVar.f17409b = i11;
    }

    public final boolean p() {
        return this.f17418o != null;
    }

    public final boolean q() {
        return this.f17417n != null;
    }
}
