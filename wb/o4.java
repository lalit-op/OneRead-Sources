package wb;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class o4 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f18239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f18241c;
    public final /* synthetic */ u4 d;

    public o4(u4 u4Var, String str, String str2, String str3) {
        this.d = u4Var;
        this.f18239a = str;
        this.f18240b = str2;
        this.f18241c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        u4 u4Var = this.d;
        u4Var.f18345a.b();
        j jVar = u4Var.f18345a.f17928c;
        d7.D(jVar);
        return jVar.H(this.f18239a, this.f18240b, this.f18241c);
    }
}
