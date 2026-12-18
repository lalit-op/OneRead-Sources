package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class p3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f18252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18253c;

    public /* synthetic */ p3(int i10, Object obj, boolean z10) {
        this.f18251a = i10;
        this.f18253c = obj;
        this.f18252b = z10;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0087  */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18251a) {
            case 0:
                ((q3) this.f18253c).f18271a.y();
                break;
            default:
                boolean zC = ((m5) this.f18253c).f18367a.c();
                l4 l4Var = ((m5) this.f18253c).f18367a;
                boolean z10 = l4Var.A != null && l4Var.A.booleanValue();
                ((m5) this.f18253c).f18367a.A = Boolean.valueOf(this.f18252b);
                if (z10 == this.f18252b) {
                    i3 i3Var = ((m5) this.f18253c).f18367a.f18131i;
                    l4.g(i3Var);
                    i3Var.f18043n.b(Boolean.valueOf(this.f18252b), "Default data collection state already set to");
                }
                if (((m5) this.f18253c).f18367a.c() != zC) {
                    boolean zC2 = ((m5) this.f18253c).f18367a.c();
                    l4 l4Var2 = ((m5) this.f18253c).f18367a;
                    if (zC2 != (l4Var2.A != null && l4Var2.A.booleanValue())) {
                        i3 i3Var2 = ((m5) this.f18253c).f18367a.f18131i;
                        l4.g(i3Var2);
                        i3Var2.f18040k.c(Boolean.valueOf(this.f18252b), "Default data collection is different than actual status", Boolean.valueOf(zC));
                    }
                } else {
                    i3 i3Var3 = ((m5) this.f18253c).f18367a.f18131i;
                    l4.g(i3Var3);
                    i3Var3.f18040k.c(Boolean.valueOf(this.f18252b), "Default data collection is different than actual status", Boolean.valueOf(zC));
                }
                ((m5) this.f18253c).u();
                break;
        }
    }
}
