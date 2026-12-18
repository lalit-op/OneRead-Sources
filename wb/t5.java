package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class t5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s5 f18331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s5 f18332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f18333c;
    public final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w5 f18334e;

    public t5(w5 w5Var, s5 s5Var, s5 s5Var2, long j10, boolean z10) {
        this.f18334e = w5Var;
        this.f18331a = s5Var;
        this.f18332b = s5Var2;
        this.f18333c = j10;
        this.d = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18334e.g(this.f18331a, this.f18332b, this.f18333c, this.d, null);
    }
}
