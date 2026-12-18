package sg;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements cd.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f16089a;

    public e(Context context, a aVar) {
        this.f16089a = aVar;
    }

    @Override // cd.f
    public final void onConsentFormLoadFailure(cd.e eVar) {
        String str;
        if (eVar != null) {
            str = "ConsentManager onConsentFormLoadFailure:" + eVar.f5104a;
        } else {
            str = "ConsentManager onConsentFormLoadFailure";
        }
        fd.b.C().getClass();
        fd.b.O(str);
        a aVar = this.f16089a;
        if (aVar != null) {
            aVar.c();
        }
    }
}
