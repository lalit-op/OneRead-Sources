package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class t4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f18327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f18329c;
    public final /* synthetic */ long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u4 f18330e;

    public t4(u4 u4Var, String str, String str2, String str3, long j10) {
        this.f18330e = u4Var;
        this.f18327a = str;
        this.f18328b = str2;
        this.f18329c = str3;
        this.d = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f18328b;
        u4 u4Var = this.f18330e;
        String str2 = this.f18327a;
        if (str2 == null) {
            d7 d7Var = u4Var.f18345a;
            d7Var.zzaB().b();
            String str3 = d7Var.D;
            if (str3 == null || str3.equals(str)) {
                d7Var.D = str;
                d7Var.C = null;
                return;
            }
            return;
        }
        s5 s5Var = new s5(this.f18329c, str2, this.d);
        d7 d7Var2 = u4Var.f18345a;
        d7Var2.zzaB().b();
        String str4 = d7Var2.D;
        if (str4 != null) {
            str4.equals(str);
        }
        d7Var2.D = str;
        d7Var2.C = s5Var;
    }
}
