package w1;

/* JADX INFO: loaded from: classes.dex */
public final class s extends p {
    public i C;

    @Override // w1.p, w1.h, w1.e, w1.b, w1.g
    public final void dispose() {
        i iVar = this.C;
        if (iVar != null) {
            iVar.dispose();
            this.C = null;
        }
    }

    @Override // w1.p, w1.h, w1.e, w1.b, w1.g
    public final short getType() {
        return (short) 0;
    }

    public final void s(i iVar) {
        this.C = iVar;
        if (this.d == null) {
            this.d = iVar.d;
        }
    }
}
