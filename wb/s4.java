package wb;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class s4 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u4 f18306a;

    public s4(u4 u4Var, s sVar, String str) {
        this.f18306a = u4Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        u4 u4Var = this.f18306a;
        u4Var.f18345a.b();
        r5 r5Var = u4Var.f18345a.f17932h;
        d7.D(r5Var);
        r5Var.b();
        throw new IllegalStateException("Unexpected call on client side");
    }
}
