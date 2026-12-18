package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f17845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f17846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p1 f17847c;

    public a(p1 p1Var, String str, long j10) {
        this.f17847c = p1Var;
        this.f17845a = str;
        this.f17846b = j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        p1 p1Var = this.f17847c;
        p1Var.b();
        String str = this.f17845a;
        com.google.android.gms.common.internal.l.e(str);
        t3.b bVar = p1Var.f18249c;
        boolean zIsEmpty = bVar.isEmpty();
        long j10 = this.f17846b;
        if (zIsEmpty) {
            p1Var.d = j10;
        }
        Integer num = (Integer) bVar.getOrDefault(str, null);
        if (num != null) {
            bVar.put(str, Integer.valueOf(num.intValue() + 1));
            return;
        }
        if (bVar.f16212c < 100) {
            bVar.put(str, 1);
            p1Var.f18248b.put(str, Long.valueOf(j10));
        } else {
            i3 i3Var = p1Var.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18038i.a("Too many ads visible");
        }
    }
}
