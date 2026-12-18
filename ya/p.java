package ya;

import android.content.Context;
import wa.q1;
import wa.r2;

/* JADX INFO: loaded from: classes.dex */
public final class p extends q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f19204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f19205b;

    public p(s sVar, Context context) {
        this.f19205b = sVar;
        this.f19204a = context;
    }

    @Override // wa.s1
    public final void zze(r2 r2Var) {
        if (r2Var == null) {
            return;
        }
        this.f19205b.getClass();
        s.e(r2Var.f17768b, this.f19204a, true, true);
    }
}
