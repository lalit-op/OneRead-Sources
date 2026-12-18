package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class h4 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k4 f18024b;

    public h4(k4 k4Var, String str) {
        this.f18024b = k4Var;
        this.f18023a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th2) {
        i3 i3Var = this.f18024b.f18367a.f18131i;
        l4.g(i3Var);
        i3Var.f18035f.b(th2, this.f18023a);
    }
}
