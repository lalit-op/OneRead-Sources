package w1;

/* JADX INFO: loaded from: classes.dex */
public final class t extends p {
    public byte C;
    public String D;
    public float I;
    public v1.b J;
    public boolean E = false;
    public int F = 36;
    public int G = -16777216;
    public int H = -1;
    public float K = 0.2f;

    @Override // w1.p, w1.h, w1.e, w1.b, w1.g
    public final void dispose() {
        this.D = null;
        v1.b bVar = this.J;
        if (bVar != null) {
            bVar.f16806a = null;
            bVar.f16807b = null;
            bVar.f16808c = null;
            bVar.d = null;
            bVar.f16809e = null;
            bVar.f16811g = null;
            this.J = null;
        }
    }

    @Override // w1.p, w1.h, w1.e, w1.b, w1.g
    public final short getType() {
        return this.C == 0 ? (short) 2 : (short) 0;
    }
}
