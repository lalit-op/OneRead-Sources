package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<e0> f13549a = new ThreadLocal<>();

    public static e0 a() {
        ThreadLocal<e0> threadLocal = f13549a;
        e0 e0Var = threadLocal.get();
        if (e0Var != null) {
            return e0Var;
        }
        c cVar = new c(Thread.currentThread());
        threadLocal.set(cVar);
        return cVar;
    }
}
