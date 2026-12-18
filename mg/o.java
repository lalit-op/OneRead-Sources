package mg;

import android.app.Activity;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends oa.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f14611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rg.c.a f14612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f14613c;

    public o(q qVar, Activity activity, s6.b bVar) {
        this.f14613c = qVar;
        this.f14611a = activity;
        this.f14612b = bVar;
    }

    @Override // oa.i
    public final void onAdClicked() {
        super.onAdClicked();
        q qVar = this.f14613c;
        rg.a.InterfaceC0190a interfaceC0190a = qVar.f14618e;
        if (interfaceC0190a != null) {
            ((pg.b.a) interfaceC0190a).a(this.f14611a, new og.d("A", "O", qVar.f14629p));
        }
        fd.b.C().getClass();
        fd.b.O("AdmobOpenAd:onAdClicked");
    }

    @Override // oa.i
    public final void onAdDismissedFullScreenContent() {
        qg.a aVar;
        q qVar = this.f14613c;
        qVar.d = null;
        Activity activity = this.f14611a;
        if (activity != null) {
            if (!qVar.f14634v) {
                wg.d.b().d(activity);
            }
            fd.b.C().getClass();
            fd.b.O("onAdDismissedFullScreenContent");
            rg.a.InterfaceC0190a interfaceC0190a = qVar.f14618e;
            if (interfaceC0190a == null || (aVar = pg.b.this.f15368f) == null) {
                return;
            }
            aVar.onAdClosed();
        }
    }

    @Override // oa.i
    public final void onAdFailedToShowFullScreenContent(oa.a aVar) {
        synchronized (this.f14613c.f15883a) {
            q qVar = this.f14613c;
            if (qVar.t) {
                return;
            }
            qVar.f14633u = true;
            if (this.f14611a != null) {
                if (!qVar.f14634v) {
                    wg.d.b().d(this.f14611a);
                }
                fd.b bVarC = fd.b.C();
                String str = "onAdFailedToShowFullScreenContent:" + aVar.f15027b;
                bVarC.getClass();
                fd.b.O(str);
                rg.c.a aVar2 = this.f14612b;
                if (aVar2 != null) {
                    ((s6.b) aVar2).f(false);
                }
            }
        }
    }

    @Override // oa.i
    public final void onAdImpression() {
        super.onAdImpression();
        fd.b.C().getClass();
        fd.b.O("AdmobOpenAd:onAdImpression");
    }

    @Override // oa.i
    public final void onAdShowedFullScreenContent() {
        synchronized (this.f14613c.f15883a) {
            q qVar = this.f14613c;
            if (qVar.t) {
                return;
            }
            qVar.f14633u = true;
            if (this.f14611a != null) {
                fd.b.C().getClass();
                fd.b.O("AdmobOpenAd onAdShowedFullScreenContent");
                rg.c.a aVar = this.f14612b;
                if (aVar != null) {
                    ((s6.b) aVar).f(true);
                }
            }
        }
    }
}
