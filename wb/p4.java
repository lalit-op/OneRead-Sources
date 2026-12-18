package wb;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class p4 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f18254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f18256c;
    public final /* synthetic */ u4 d;

    public p4(u4 u4Var, String str, String str2, String str3) {
        this.d = u4Var;
        this.f18254a = str;
        this.f18255b = str2;
        this.f18256c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        u4 u4Var = this.d;
        u4Var.f18345a.b();
        j jVar = u4Var.f18345a.f17928c;
        d7.D(jVar);
        return jVar.E(this.f18254a, this.f18255b, this.f18256c);
    }
}
