package mg;

import android.app.Activity;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends rg.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public rg.a.InterfaceC0190a f14618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m f14619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o f14620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public og.a f14621h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f14622i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f14623j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f14624k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f14625l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f14626m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f14627n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f14628o;
    public qa.a d = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f14629p = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f14630q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f14631r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f14632s = false;
    public boolean t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f14633u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f14634v = false;

    @Override // rg.a
    public final void a(Activity activity) {
        this.d = null;
        this.f14618e = null;
        this.f14619f = null;
        this.f14620g = null;
    }

    @Override // rg.a
    public final String b() {
        return "AdmobOpenAd@" + rg.a.c(this.f14629p);
    }

    @Override // rg.a
    public final void d(Activity activity, og.c cVar, pg.b.a aVar) {
        og.a aVar2;
        fd.b.C().getClass();
        fd.b.O("AdmobOpenAd:load");
        if (activity == null || cVar == null || (aVar2 = cVar.f15092b) == null || aVar == null) {
            if (aVar == null) {
                throw new IllegalArgumentException("AdmobOpenAd:Please check MediationListener is right.");
            }
            aVar.d(activity, new c2.e("AdmobOpenAd:Please check params is right.", 1));
        } else {
            this.f14618e = aVar;
            this.f14621h = aVar2;
            a.b(activity, this.f14628o, new k(this, activity, aVar));
        }
    }

    @Override // rg.c
    public final boolean e() {
        if (System.currentTimeMillis() - this.f14630q <= 14400000) {
            return this.d != null;
        }
        this.d = null;
        return false;
    }

    @Override // rg.c
    public final void f(Activity activity, s6.b bVar) {
        if (!(activity instanceof Activity)) {
            throw new IllegalArgumentException("Admob OpenAd need activity context, please set a activity context!");
        }
        if (!e()) {
            bVar.f(false);
            return;
        }
        this.f14620g = new o(this, activity, bVar);
        new Thread(new p(this, activity, bVar), "OpenAdShowTimeout").start();
        this.d.setFullScreenContentCallback(this.f14620g);
        if (!this.f14634v) {
            wg.d.b().c(activity);
        }
        this.d.show(activity);
    }
}
