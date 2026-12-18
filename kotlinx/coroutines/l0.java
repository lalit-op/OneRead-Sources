package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class l0 extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final lh.l<Throwable, eh.d> f13605a;

    /* JADX WARN: Multi-variable type inference failed */
    public l0(lh.l<? super Throwable, eh.d> lVar) {
        this.f13605a = lVar;
    }

    @Override // kotlinx.coroutines.e
    public final void a(Throwable th2) {
        this.f13605a.invoke(th2);
    }

    @Override // lh.l
    public final /* bridge */ /* synthetic */ eh.d invoke(Throwable th2) {
        a(th2);
        return eh.d.f10775a;
    }

    public final String toString() {
        return "InvokeOnCancel[" + this.f13605a.getClass().getSimpleName() + '@' + u.c(this) + ']';
    }
}
