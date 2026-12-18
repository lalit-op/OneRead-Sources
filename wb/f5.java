package wb;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class f5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f17986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17987c;
    public final /* synthetic */ Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f17988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n3 f17989f;

    public /* synthetic */ f5(n3 n3Var, Object obj, Object obj2, Object obj3, long j10, int i10) {
        this.f17985a = i10;
        this.f17989f = n3Var;
        this.f17987c = obj;
        this.d = obj2;
        this.f17988e = obj3;
        this.f17986b = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f17985a;
        Object obj = this.d;
        Object obj2 = this.f17987c;
        n3 n3Var = this.f17989f;
        switch (i10) {
            case 0:
                Object obj3 = this.f17988e;
                ((m5) n3Var).s(this.f17986b, obj3, (String) obj2, (String) obj);
                break;
            default:
                w5 w5Var = (w5) n3Var;
                Bundle bundle = (Bundle) obj2;
                s5 s5Var = (s5) this.f17988e;
                long j10 = this.f17986b;
                bundle.remove("screen_name");
                bundle.remove("screen_class");
                k7 k7Var = w5Var.f18367a.f18134l;
                l4.e(k7Var);
                w5Var.g((s5) obj, s5Var, j10, true, k7Var.k0("screen_view", bundle, null, false));
                break;
        }
    }
}
