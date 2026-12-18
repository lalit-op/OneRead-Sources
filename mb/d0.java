package mb;

import com.google.android.gms.common.api.Scope;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements com.google.android.gms.common.internal.b.c, m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.common.api.a.e f14498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a<?> f14499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.gms.common.internal.h f14500c = null;
    public Set<Scope> d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14501e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f14502f;

    public d0(d dVar, com.google.android.gms.common.api.a.e eVar, a<?> aVar) {
        this.f14502f = dVar;
        this.f14498a = eVar;
        this.f14499b = aVar;
    }

    @Override // com.google.android.gms.common.internal.b.c
    public final void a(lb.b bVar) {
        this.f14502f.f14496n.post(new c0(this, bVar));
    }

    public final void b(lb.b bVar) {
        a0 a0Var = (a0) this.f14502f.f14492j.get(this.f14499b);
        if (a0Var != null) {
            com.google.android.gms.common.internal.l.c(a0Var.f14466m.f14496n);
            com.google.android.gms.common.api.a.e eVar = a0Var.f14456b;
            String name = eVar.getClass().getName();
            String strValueOf = String.valueOf(bVar);
            StringBuilder sb2 = new StringBuilder(name.length() + 25 + strValueOf.length());
            sb2.append("onSignInFailed for ");
            sb2.append(name);
            sb2.append(" with ");
            sb2.append(strValueOf);
            eVar.disconnect(sb2.toString());
            a0Var.m(bVar, null);
        }
    }
}
