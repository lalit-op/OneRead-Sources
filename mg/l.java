package mg;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements oa.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f14604a;

    public l(m mVar) {
        this.f14604a = mVar;
    }

    @Override // oa.n
    public final void a(oa.g gVar) {
        m mVar = this.f14604a;
        Context context = mVar.f14605a;
        q qVar = mVar.f14606b;
        a.d(context, gVar, qVar.f14629p, qVar.d.getResponseInfo() != null ? qVar.d.getResponseInfo().a() : "", "AdmobOpenAd", qVar.f14626m);
    }
}
