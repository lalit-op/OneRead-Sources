package mb;

import android.content.Context;
import android.os.Handler;
import com.google.android.gms.common.api.Scope;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends yb.d implements com.google.android.gms.common.api.d.a, com.google.android.gms.common.api.d.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final xb.b f14526h = xb.e.f18771a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f14528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final xb.b f14529c = f14526h;
    public final Set<Scope> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.gms.common.internal.c f14530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public xb.f f14531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m0 f14532g;

    public n0(Context context, Handler handler, com.google.android.gms.common.internal.c cVar) {
        this.f14527a = context;
        this.f14528b = handler;
        this.f14530e = cVar;
        this.d = cVar.f7260b;
    }

    @Override // mb.i
    public final void onConnectionFailed(lb.b bVar) {
        ((d0) this.f14532g).b(bVar);
    }

    @Override // mb.c
    public final void onConnectionSuspended(int i10) {
        this.f14531f.disconnect();
    }

    @Override // mb.c
    public final void r() {
        this.f14531f.a(this);
    }
}
