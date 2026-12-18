package mg;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends qa.a.AbstractC0181a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f14606b;

    public m(q qVar, Context context) {
        this.f14606b = qVar;
        this.f14605a = context;
    }

    @Override // oa.c
    public final void onAdFailedToLoad(oa.j jVar) {
        synchronized (this.f14606b.f15883a) {
            q qVar = this.f14606b;
            if (qVar.f14631r) {
                return;
            }
            qVar.f14632s = true;
            qVar.d = null;
            rg.a.InterfaceC0190a interfaceC0190a = qVar.f14618e;
            if (interfaceC0190a != null) {
                ((pg.b.a) interfaceC0190a).d(this.f14605a, new c2.e("AdmobOpenAd:onAppOpenAdFailedToLoad:" + jVar.f15027b, 1));
            }
            fd.b bVarC = fd.b.C();
            String str = "AdmobOpenAd:onAppOpenAdFailedToLoad:" + jVar.f15027b;
            bVarC.getClass();
            fd.b.O(str);
        }
    }

    @Override // oa.c
    public final void onAdLoaded(qa.a aVar) {
        qa.a aVar2 = aVar;
        synchronized (this.f14606b.f15883a) {
            q qVar = this.f14606b;
            if (!qVar.f14631r) {
                qVar.f14632s = true;
                qVar.d = aVar2;
                qVar.f14630q = System.currentTimeMillis();
                q qVar2 = this.f14606b;
                rg.a.InterfaceC0190a interfaceC0190a = qVar2.f14618e;
                if (interfaceC0190a != null) {
                    ((pg.b.a) interfaceC0190a).c(this.f14605a, new og.d("A", "O", qVar2.f14629p));
                    qa.a aVar3 = this.f14606b.d;
                    if (aVar3 != null) {
                        aVar3.setOnPaidEventListener(new l(this));
                    }
                }
                fd.b.C().getClass();
                fd.b.O("AdmobOpenAd onAppOpenAdLoaded");
            }
        }
    }
}
