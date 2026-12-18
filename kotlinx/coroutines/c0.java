package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f13548a;

    public c0(b0 b0Var) {
        this.f13548a = b0Var;
    }

    @Override // kotlinx.coroutines.e
    public final void a(Throwable th2) {
        this.f13548a.dispose();
    }

    @Override // lh.l
    public final /* bridge */ /* synthetic */ eh.d invoke(Throwable th2) {
        a(th2);
        return eh.d.f10775a;
    }

    public final String toString() {
        return "DisposeOnCancel[" + this.f13548a + ']';
    }
}
