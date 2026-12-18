package ya;

import android.content.ComponentName;
import android.content.Context;
import wb.i6;
import wb.j6;
import wb.w5;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19190b;

    public /* synthetic */ n(Object obj, int i10) {
        this.f19189a = i10;
        this.f19190b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f19189a;
        Object obj = this.f19190b;
        switch (i10) {
            case 0:
                o oVar = (o) obj;
                oVar.getClass();
                va.q.B.f17169m.a(oVar.f19192a);
                break;
            case 1:
                ((w5) obj).f18446j = null;
                break;
            default:
                i6 i6Var = (i6) obj;
                j6 j6Var = i6Var.f18054c;
                Context context = j6Var.f18367a.f18124a;
                i6Var.f18054c.f18367a.getClass();
                j6.p(j6Var, new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementService"));
                break;
        }
    }
}
