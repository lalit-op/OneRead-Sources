package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public class p0 extends r0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f13617b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(n0 n0Var) {
        super(true);
        boolean z10 = true;
        z(n0Var);
        j jVarT = t();
        k kVar = jVarT instanceof k ? (k) jVarT : null;
        if (kVar != null) {
            do {
                r0 r0VarL = kVar.l();
                if (!r0VarL.p()) {
                    j jVarT2 = r0VarL.t();
                    kVar = jVarT2 instanceof k ? (k) jVarT2 : null;
                }
            } while (kVar != null);
            z10 = false;
        } else {
            z10 = false;
        }
        this.f13617b = z10;
    }

    @Override // kotlinx.coroutines.r0
    public final boolean p() {
        return this.f13617b;
    }

    @Override // kotlinx.coroutines.r0
    public final boolean r() {
        return true;
    }
}
