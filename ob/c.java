package ob;

import android.content.Context;
import com.google.android.gms.common.internal.o;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.internal.base.zad;
import mb.n;
import mb.o0;
import zb.g;

/* JADX INFO: loaded from: classes.dex */
public final class c extends com.google.android.gms.common.api.c<p> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a<p> f15080a = new com.google.android.gms.common.api.a<>("ClientTelemetry.API", new b(), new com.google.android.gms.common.api.a.f());

    public c(Context context) {
        super(context, f15080a, p.f7338c, com.google.android.gms.common.api.c.a.f7234c);
    }

    public final g<Void> a(o oVar) {
        n.a aVar = new n.a();
        aVar.f14525c = new lb.d[]{zad.zaa};
        aVar.f14524b = false;
        aVar.f14523a = new j3.c(oVar);
        return doBestEffortWrite(new o0(aVar, aVar.f14525c, aVar.f14524b, aVar.d));
    }
}
