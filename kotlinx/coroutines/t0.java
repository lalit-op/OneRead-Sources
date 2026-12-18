package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t0 extends CoroutineDispatcher {
    public abstract t0 Y();

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        t0 t0VarY;
        String str;
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        t0 t0Var = kotlinx.coroutines.internal.i.f13595a;
        if (this == t0Var) {
            str = "Dispatchers.Main";
        } else {
            try {
                t0VarY = t0Var.Y();
            } catch (UnsupportedOperationException unused) {
                t0VarY = null;
            }
            str = this == t0VarY ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        return getClass().getSimpleName() + '@' + u.c(this);
    }
}
