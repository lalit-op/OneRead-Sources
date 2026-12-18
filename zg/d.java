package zg;

import a.m;
import android.app.Activity;
import com.my.target.ads.InterstitialAd;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends rg.c {
    public InterstitialAd d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19965e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f19966f;

    @Override // rg.a
    public final synchronized void a(Activity activity) {
        try {
            InterstitialAd interstitialAd = this.d;
            if (interstitialAd != null) {
                interstitialAd.setListener(null);
                this.d.destroy();
                this.d = null;
            }
            fd.b.C().getClass();
            fd.b.O("VKInterstitial:destroy");
        } catch (Throwable th2) {
            fd.b.C().getClass();
            fd.b.Q(th2);
        }
    }

    @Override // rg.a
    public final String b() {
        return "VKInterstitial@" + rg.a.c(this.f19966f);
    }

    @Override // rg.a
    public final void d(Activity activity, og.c cVar, pg.b.a aVar) {
        og.a aVar2;
        fd.b.C().getClass();
        fd.b.O("VKInterstitial:load");
        if (activity == null || cVar == null || (aVar2 = cVar.f15092b) == null || aVar == null) {
            if (aVar == null) {
                throw new IllegalArgumentException("VKInterstitial:Please check MediationListener is right.");
            }
            aVar.d(activity, new c2.e("VKInterstitial:Please check params is right.", 1));
            return;
        }
        if (m.g0(activity)) {
            aVar.d(activity, new c2.e("VKInterstitial:not support mute!", 1));
            return;
        }
        if (!a.f19961f) {
            a.f19961f = true;
        }
        try {
            String str = aVar2.f15086a;
            this.f19966f = str;
            InterstitialAd interstitialAd = new InterstitialAd(Integer.parseInt(str), activity.getApplicationContext());
            this.d = interstitialAd;
            interstitialAd.setListener(new c(this, aVar, activity));
            this.d.load();
        } catch (Throwable th2) {
            aVar.d(activity, new c2.e("VKInterstitial:load exception, please check log", 1));
            fd.b.C().getClass();
            fd.b.Q(th2);
        }
    }

    @Override // rg.c
    public final synchronized boolean e() {
        return this.d != null && this.f19965e;
    }

    @Override // rg.c
    public final synchronized void f(Activity activity, s6.b bVar) {
        boolean z10;
        try {
            if (this.d == null || !this.f19965e) {
                z10 = false;
            } else {
                wg.d.b().c(activity);
                this.d.show();
                z10 = true;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            wg.d.b().d(activity);
        }
        bVar.f(z10);
    }
}
