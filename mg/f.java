package mg;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends za.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f14580b;

    public f(h hVar, Context context) {
        this.f14580b = hVar;
        this.f14579a = context;
    }

    @Override // oa.c
    public final void onAdFailedToLoad(oa.j jVar) {
        super.onAdFailedToLoad(jVar);
        rg.a.InterfaceC0190a interfaceC0190a = this.f14580b.f14584e;
        if (interfaceC0190a != null) {
            ((pg.b.a) interfaceC0190a).d(this.f14579a, new c2.e("AdmobInterstitial:onAdFailedToLoad errorCode:" + jVar.f15026a + " -> " + jVar.f15027b, 1));
        }
        fd.b.C().getClass();
        fd.b.O("AdmobInterstitial:onAdFailedToLoad");
    }

    @Override // oa.c
    public final void onAdLoaded(za.a aVar) {
        za.a aVar2 = aVar;
        super.onAdLoaded(aVar2);
        h hVar = this.f14580b;
        hVar.d = aVar2;
        rg.a.InterfaceC0190a interfaceC0190a = hVar.f14584e;
        if (interfaceC0190a != null) {
            ((pg.b.a) interfaceC0190a).c(this.f14579a, new og.d("A", "I", hVar.f14594o));
            za.a aVar3 = hVar.d;
            if (aVar3 != null) {
                aVar3.setOnPaidEventListener(new e(this));
            }
        }
        fd.b.C().getClass();
        fd.b.O("AdmobInterstitial:onAdLoaded");
    }
}
