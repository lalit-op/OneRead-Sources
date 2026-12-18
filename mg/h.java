package mg;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends rg.c {
    public za.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public rg.a.InterfaceC0190a f14584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public og.a f14585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f14588i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f14589j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f14590k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f14591l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f14592m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f14593n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f14594o = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ug.b f14595p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f14596q = false;

    public class a extends oa.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f14597a;

        public a(Context context) {
            this.f14597a = context;
        }

        @Override // oa.i
        public final void onAdClicked() {
            super.onAdClicked();
            h hVar = h.this;
            rg.a.InterfaceC0190a interfaceC0190a = hVar.f14584e;
            if (interfaceC0190a != null) {
                ((pg.b.a) interfaceC0190a).a(this.f14597a, new og.d("A", "I", hVar.f14594o));
            }
            fd.b.C().getClass();
            fd.b.O("AdmobInterstitial:onAdClicked");
        }

        @Override // oa.i
        public final void onAdDismissedFullScreenContent() {
            qg.a aVar;
            super.onAdDismissedFullScreenContent();
            h hVar = h.this;
            if (!hVar.f14596q) {
                wg.d.b().d(this.f14597a);
            }
            rg.a.InterfaceC0190a interfaceC0190a = hVar.f14584e;
            if (interfaceC0190a != null && (aVar = pg.b.this.f15368f) != null) {
                aVar.onAdClosed();
            }
            fd.b.C().getClass();
            fd.b.O("AdmobInterstitial:onAdDismissedFullScreenContent");
            hVar.g();
        }

        @Override // oa.i
        public final void onAdFailedToShowFullScreenContent(oa.a aVar) {
            qg.a aVar2;
            super.onAdFailedToShowFullScreenContent(aVar);
            h hVar = h.this;
            if (!hVar.f14596q) {
                wg.d.b().d(this.f14597a);
            }
            rg.a.InterfaceC0190a interfaceC0190a = hVar.f14584e;
            if (interfaceC0190a != null && (aVar2 = pg.b.this.f15368f) != null) {
                aVar2.onAdClosed();
            }
            fd.b bVarC = fd.b.C();
            String str = "AdmobInterstitial:onAdFailedToShowFullScreenContent:" + aVar.toString();
            bVarC.getClass();
            fd.b.O(str);
            hVar.g();
        }

        @Override // oa.i
        public final void onAdImpression() {
            super.onAdImpression();
            fd.b.C().getClass();
            fd.b.O("AdmobInterstitial:onAdImpression");
        }

        @Override // oa.i
        public final void onAdShowedFullScreenContent() {
            super.onAdShowedFullScreenContent();
            h hVar = h.this;
            rg.a.InterfaceC0190a interfaceC0190a = hVar.f14584e;
            if (interfaceC0190a != null) {
                ((pg.b.a) interfaceC0190a).b(this.f14597a);
            }
            fd.b.C().getClass();
            fd.b.O("AdmobInterstitial:onAdShowedFullScreenContent");
            hVar.g();
        }
    }

    @Override // rg.a
    public final synchronized void a(Activity activity) {
        try {
            za.a aVar = this.d;
            if (aVar != null) {
                aVar.setFullScreenContentCallback(null);
                this.d = null;
                this.f14595p = null;
            }
            fd.b.C().getClass();
            fd.b.O("AdmobInterstitial:destroy");
        } catch (Throwable th2) {
            fd.b.C().getClass();
            fd.b.Q(th2);
        }
    }

    @Override // rg.a
    public final String b() {
        return "AdmobInterstitial@" + rg.a.c(this.f14594o);
    }

    @Override // rg.a
    public final void d(Activity activity, og.c cVar, pg.b.a aVar) {
        og.a aVar2;
        fd.b.C().getClass();
        fd.b.O("AdmobInterstitial:load");
        if (activity == null || cVar == null || (aVar2 = cVar.f15092b) == null || aVar == null) {
            if (aVar == null) {
                throw new IllegalArgumentException("AdmobInterstitial:Please check MediationListener is right.");
            }
            aVar.d(activity, new c2.e("AdmobInterstitial:Please check params is right.", 1));
            return;
        }
        this.f14584e = aVar;
        this.f14585f = aVar2;
        Bundle bundle = aVar2.f15087b;
        if (bundle != null) {
            this.f14586g = bundle.getBoolean("ad_for_child");
            this.f14588i = this.f14585f.f15087b.getString("adx_id", "");
            this.f14589j = this.f14585f.f15087b.getString("adh_id", "");
            this.f14590k = this.f14585f.f15087b.getString("ads_id", "");
            this.f14591l = this.f14585f.f15087b.getString("adc_id", "");
            this.f14592m = this.f14585f.f15087b.getString("common_config", "");
            this.f14593n = this.f14585f.f15087b.getString("ad_position_key", "");
            this.f14587h = this.f14585f.f15087b.getBoolean("skip_init");
        }
        if (this.f14586g) {
            mg.a.f();
        }
        mg.a.b(activity, this.f14587h, new d(this, activity, aVar));
    }

    @Override // rg.c
    public final synchronized boolean e() {
        return this.d != null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    @Override // rg.c
    public final synchronized void f(Activity activity, s6.b bVar) {
        int iOptInt;
        int i10;
        activity.getApplicationContext();
        try {
            String str = this.f14593n;
            String str2 = this.f14592m;
            try {
                if (TextUtils.isEmpty(str)) {
                    iOptInt = 0;
                } else {
                    String strC = !TextUtils.isEmpty(str2) ? tg.e.c(activity, str2, "admob_i_loading_time", "") : tg.e.c(activity, null, "admob_i_loading_time", "");
                    if (TextUtils.isEmpty(strC)) {
                        iOptInt = 0;
                    } else {
                        iOptInt = new JSONObject(strC).optInt(str, 0);
                    }
                }
            } catch (JSONException e4) {
                e4.printStackTrace();
            }
            if (this.f15884b && (i10 = this.f15885c) > 0) {
                iOptInt = i10;
            }
            ug.b bVar2 = iOptInt > 0 ? new ug.b(activity, iOptInt) : null;
            this.f14595p = bVar2;
            if (bVar2 != null) {
                bVar2.f16779b = new g(this, activity, bVar);
                bVar2.show();
            } else {
                h(activity, bVar);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            g();
            bVar.f(false);
        }
    }

    public final void g() {
        try {
            ug.b bVar = this.f14595p;
            if (bVar == null || !bVar.isShowing()) {
                return;
            }
            this.f14595p.dismiss();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public final void h(Activity activity, rg.c.a aVar) {
        Context applicationContext = activity.getApplicationContext();
        boolean z10 = false;
        try {
            za.a aVar2 = this.d;
            if (aVar2 != null) {
                aVar2.setFullScreenContentCallback(new a(applicationContext));
                if (!this.f14596q) {
                    wg.d.b().c(applicationContext);
                }
                this.d.show(activity);
                z10 = true;
            }
        } catch (Exception e4) {
            e4.printStackTrace();
            g();
        }
        if (aVar != null) {
            ((s6.b) aVar).f(z10);
        }
    }
}
