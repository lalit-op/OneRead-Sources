package zg;

import android.app.Activity;
import com.my.target.ads.InterstitialAd;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements InterstitialAd.InterstitialAdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rg.a.InterfaceC0190a f19962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f19963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f19964c;

    public c(d dVar, pg.b.a aVar, Activity activity) {
        this.f19964c = dVar;
        this.f19962a = aVar;
        this.f19963b = activity;
    }

    @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
    public final void onClick(InterstitialAd interstitialAd) {
        rg.a.InterfaceC0190a interfaceC0190a = this.f19962a;
        if (interfaceC0190a != null) {
            ((pg.b.a) interfaceC0190a).a(this.f19963b, new og.d("VK", "I", this.f19964c.f19966f));
        }
        fd.b.C().getClass();
        fd.b.O("VKInterstitial:onClick");
    }

    @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
    public final void onDismiss(InterstitialAd interstitialAd) {
        qg.a aVar;
        wg.d.b().d(this.f19963b);
        rg.a.InterfaceC0190a interfaceC0190a = this.f19962a;
        if (interfaceC0190a != null && (aVar = pg.b.this.f15368f) != null) {
            aVar.onAdClosed();
        }
        fd.b.C().getClass();
        fd.b.O("VKInterstitial:onDismiss");
    }

    @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
    public final void onDisplay(InterstitialAd interstitialAd) {
        fd.b.C().getClass();
        fd.b.O("VKInterstitial:onDisplay");
        rg.a.InterfaceC0190a interfaceC0190a = this.f19962a;
        if (interfaceC0190a != null) {
            ((pg.b.a) interfaceC0190a).b(this.f19963b);
        }
    }

    @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
    public final void onLoad(InterstitialAd interstitialAd) {
        rg.a.InterfaceC0190a interfaceC0190a = this.f19962a;
        if (interfaceC0190a != null) {
            d dVar = this.f19964c;
            dVar.f19965e = true;
            ((pg.b.a) interfaceC0190a).c(this.f19963b, new og.d("VK", "I", dVar.f19966f));
        }
        fd.b.C().getClass();
        fd.b.O("VKInterstitial:onLoad");
    }

    @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
    public final void onNoAd(String str, InterstitialAd interstitialAd) {
        rg.a.InterfaceC0190a interfaceC0190a = this.f19962a;
        if (interfaceC0190a != null) {
            ((pg.b.a) interfaceC0190a).d(this.f19963b, new c2.e(a.a.d("VKInterstitial:onAdFailedToLoad errorCode:", str), 1));
        }
        fd.b.C().getClass();
        fd.b.O("VKInterstitial:onNoAd");
    }

    @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
    public final void onVideoCompleted(InterstitialAd interstitialAd) {
        fd.b.C().getClass();
        fd.b.O("VKInterstitial:onVideoCompleted");
    }
}
