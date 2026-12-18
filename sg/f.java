package sg;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements cd.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f16090a;

    public f(g gVar, Context context) {
        this.f16090a = gVar;
    }

    @Override // cd.b.a
    public final void a(cd.e eVar) {
        String str;
        g gVar = this.f16090a;
        if (eVar != null || gVar.f16091a == null) {
            String str2 = "ConsentManager onConsentFormDismissed:" + eVar.f5104a;
            fd.b.C().getClass();
            fd.b.O(str2);
            a aVar = gVar.f16093c;
            if (aVar != null) {
                aVar.c();
                return;
            }
            return;
        }
        fd.b bVarC = fd.b.C();
        int consentStatus = gVar.f16091a.getConsentStatus();
        if (consentStatus == 1) {
            str = "NOT_REQUIRED";
        } else if (consentStatus != 2) {
            str = consentStatus != 3 ? "UNKNOWN" : "OBTAINED";
        } else {
            str = "REQUIRED";
        }
        String strConcat = "ConsentManager ConsentStatus:".concat(str);
        bVarC.getClass();
        fd.b.O(strConcat);
        a aVar2 = gVar.f16093c;
        if (aVar2 != null) {
            gVar.f16091a.getConsentStatus();
            aVar2.d();
        }
    }
}
