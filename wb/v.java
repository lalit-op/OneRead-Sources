package wb;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f18353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f18354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p1 f18355c;

    public v(p1 p1Var, String str, long j10) {
        this.f18355c = p1Var;
        this.f18353a = str;
        this.f18354b = j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        p1 p1Var = this.f18355c;
        p1Var.b();
        String str = this.f18353a;
        com.google.android.gms.common.internal.l.e(str);
        t3.b bVar = p1Var.f18249c;
        Integer num = (Integer) bVar.getOrDefault(str, null);
        l4 l4Var = p1Var.f18367a;
        if (num == null) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18035f.b(str, "Call to endAdUnitExposure for unknown ad unit id");
            return;
        }
        w5 w5Var = l4Var.f18137o;
        l4.f(w5Var);
        s5 s5VarI = w5Var.i(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            bVar.put(str, Integer.valueOf(iIntValue));
            return;
        }
        bVar.remove(str);
        t3.b bVar2 = p1Var.f18248b;
        Long l10 = (Long) bVar2.getOrDefault(str, null);
        long j10 = this.f18354b;
        i3 i3Var2 = l4Var.f18131i;
        if (l10 == null) {
            l4.g(i3Var2);
            i3Var2.f18035f.a("First ad unit exposure time was never set");
        } else {
            long jLongValue = j10 - l10.longValue();
            bVar2.remove(str);
            p1Var.h(str, jLongValue, s5VarI);
        }
        if (bVar.isEmpty()) {
            long j11 = p1Var.d;
            if (j11 == 0) {
                l4.g(i3Var2);
                i3Var2.f18035f.a("First ad exposure time was never set");
            } else {
                p1Var.g(j10 - j11, s5VarI);
                p1Var.d = 0L;
            }
        }
    }
}
