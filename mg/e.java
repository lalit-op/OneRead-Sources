package mg;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements oa.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f14578a;

    public e(f fVar) {
        this.f14578a = fVar;
    }

    @Override // oa.n
    public final void a(oa.g gVar) {
        f fVar = this.f14578a;
        Context context = fVar.f14579a;
        h hVar = fVar.f14580b;
        a.d(context, gVar, hVar.f14594o, hVar.d.getResponseInfo() != null ? hVar.d.getResponseInfo().a() : "", "AdmobInterstitial", hVar.f14592m);
    }
}
