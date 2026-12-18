package com.my.target;

import android.content.Context;
import android.view.View;
import com.my.target.common.menu.MenuFactory;
import com.my.target.common.models.ShoppableAdsItem;
import com.my.target.common.models.VideoData;
import com.my.target.instreamads.InstreamAd;
import com.my.target.instreamads.InstreamAdPlayer;
import com.my.target.j2;
import com.my.target.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InstreamAd f9057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j2 f9058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f9059c;
    public final l2 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u0 f9060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y4.a f9061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MenuFactory f9062g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e8 f9064i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public m4<VideoData> f9065j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public k4<VideoData> f9066k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public InstreamAd.InstreamAdBanner f9067l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List<InstreamAd.InstreamAdCompanionBanner> f9068m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List<k4<VideoData>> f9069n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public f f9070o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f9071p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f9074s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f9075u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f9076v;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d.a f9063h = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float[] f9072q = new float[0];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f9073r = 0;

    public class a implements d.a {
        public a() {
        }

        @Override // com.my.target.d.a
        public void a(Context context) {
            if (f2.this.f9057a.getListener() != null) {
                f2.this.f9057a.getListener().onBannerShouldClose();
                c9.a("InstreamAdEngine: onBannerShouldClose called by adChoicesOption");
            }
        }
    }

    public static final class b implements e8.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h8 f9078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final u0 f9079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WeakReference<Context> f9080c;

        public b(h8 h8Var, u0 u0Var, Context context) {
            this.f9078a = h8Var;
            this.f9079b = u0Var;
            this.f9080c = new WeakReference<>(context.getApplicationContext());
        }

        @Override // com.my.target.e8.b
        public void a(String str) {
            Context context = this.f9080c.get();
            if (context == null) {
                return;
            }
            i4.a("WebView error").e(str).c(this.f9078a.getId()).b(context);
        }

        @Override // com.my.target.e8.b
        public void b(String str) {
            Context context = this.f9080c.get();
            if (context == null) {
                return;
            }
            this.f9079b.a(this.f9078a, str, context);
        }

        @Override // com.my.target.e8.b
        public void c() {
            Context context = this.f9080c.get();
            if (context == null) {
                return;
            }
            y8.a(this.f9078a.getStatHolder().b("playbackStarted"), context);
        }
    }

    public class c implements l2.a {
        public c() {
        }

        @Override // com.my.target.l2.a
        public void a(float f10, float f11, k4 k4Var) {
            InstreamAd.InstreamAdListener listener;
            f2 f2Var = f2.this;
            if (f2Var.f9065j == null || f2Var.f9066k != k4Var || f2Var.f9067l == null || (listener = f2Var.f9057a.getListener()) == null) {
                return;
            }
            listener.onBannerTimeLeftChange(f10, f11, f2.this.f9057a);
        }

        @Override // com.my.target.l2.a
        public void a(k4 k4Var) {
            InstreamAd.InstreamAdListener listener;
            f2 f2Var = f2.this;
            if (f2Var.f9065j == null || f2Var.f9066k != k4Var || f2Var.f9067l == null || (listener = f2Var.f9057a.getListener()) == null) {
                return;
            }
            f2 f2Var2 = f2.this;
            listener.onBannerPause(f2Var2.f9057a, f2Var2.f9067l);
        }

        @Override // com.my.target.l2.a
        public void a(String str, k4 k4Var) {
            f2 f2Var = f2.this;
            if (f2Var.f9065j == null || f2Var.f9066k != k4Var || f2Var.f9067l == null) {
                return;
            }
            InstreamAd.InstreamAdListener listener = f2Var.f9057a.getListener();
            if (listener != null) {
                listener.onError(str, f2.this.f9057a);
            }
            f2.this.h();
        }

        @Override // com.my.target.l2.a
        public void b(k4 k4Var) {
            f2 f2Var = f2.this;
            if (f2Var.f9065j == null || f2Var.f9066k != k4Var || f2Var.f9067l == null || f2Var.f9073r != 0) {
                return;
            }
            c9.a("InstreamAdEngine$VideoControllerListener: Ad shown, banner Id = " + k4Var.getId());
            InstreamAd.InstreamAdListener listener = f2.this.f9057a.getListener();
            if (listener != null) {
                f2 f2Var2 = f2.this;
                listener.onBannerStart(f2Var2.f9057a, f2Var2.f9067l);
            }
        }

        @Override // com.my.target.l2.a
        public void c(k4 k4Var) {
            f2 f2Var = f2.this;
            if (f2Var.f9065j == null || f2Var.f9066k != k4Var || f2Var.f9067l == null) {
                return;
            }
            h8 shoppableBanner = k4Var.getShoppableBanner();
            if (shoppableBanner != null && f2.this.f() && f2.this.f9064i != null) {
                if (System.currentTimeMillis() - f2.this.f9064i.b() < shoppableBanner.getInteractionTimeoutMillis()) {
                    f2.this.a(shoppableBanner, "shoppableReplay");
                    f2.this.d.a(k4Var, true);
                    return;
                } else {
                    f2.this.d.l();
                    f2.this.f9073r = 2;
                }
            }
            InstreamAd.InstreamAdListener listener = f2.this.f9057a.getListener();
            if (listener != null) {
                f2 f2Var2 = f2.this;
                listener.onBannerComplete(f2Var2.f9057a, f2Var2.f9067l);
            }
            f2 f2Var3 = f2.this;
            if (f2Var3.f9073r == 0) {
                f2Var3.h();
            }
        }

        @Override // com.my.target.l2.a
        public void d(k4 k4Var) {
            InstreamAd.InstreamAdListener listener;
            f2 f2Var = f2.this;
            if (f2Var.f9065j == null || f2Var.f9066k != k4Var || f2Var.f9067l == null || (listener = f2Var.f9057a.getListener()) == null) {
                return;
            }
            f2 f2Var2 = f2.this;
            listener.onBannerComplete(f2Var2.f9057a, f2Var2.f9067l);
        }

        @Override // com.my.target.l2.a
        public void e(k4 k4Var) {
            InstreamAd.InstreamAdListener listener;
            f2 f2Var = f2.this;
            if (f2Var.f9065j == null || f2Var.f9066k != k4Var || f2Var.f9067l == null || (listener = f2Var.f9057a.getListener()) == null) {
                return;
            }
            f2 f2Var2 = f2.this;
            listener.onBannerResume(f2Var2.f9057a, f2Var2.f9067l);
        }
    }

    public f2(InstreamAd instreamAd, j2 j2Var, j jVar, y4.a aVar, MenuFactory menuFactory) {
        this.f9057a = instreamAd;
        this.f9058b = j2Var;
        this.f9059c = jVar;
        this.f9061f = aVar;
        l2 l2VarI = l2.i();
        this.d = l2VarI;
        l2VarI.a(new c());
        this.f9060e = u0.a();
        this.f9062g = menuFactory;
    }

    public static f2 a(InstreamAd instreamAd, j2 j2Var, j jVar, y4.a aVar, MenuFactory menuFactory) {
        return new f2(instreamAd, j2Var, jVar, aVar, menuFactory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(m4 m4Var, float f10, j2 j2Var, String str) {
        a((m4<VideoData>) m4Var, j2Var, str, f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(m4 m4Var, j2 j2Var, String str) {
        a((m4<VideoData>) m4Var, j2Var, str);
    }

    public View a(Context context) {
        String str;
        e8 e8Var = this.f9064i;
        if (e8Var != null) {
            return e8Var.c();
        }
        k4<VideoData> k4Var = this.f9066k;
        if (k4Var == null) {
            str = "InstreamAdEngine: no current banner";
        } else {
            h8 shoppableBanner = k4Var.getShoppableBanner();
            if (shoppableBanner != null) {
                e8 e8Var2 = new e8(shoppableBanner, context);
                this.f9064i = e8Var2;
                e8Var2.a(new b(shoppableBanner, this.f9060e, context));
                return this.f9064i.c();
            }
            str = "InstreamAdEngine: no shoppable banner";
        }
        c9.a(str);
        return null;
    }

    public z0 a(InstreamAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        String str;
        k4<VideoData> k4Var;
        if (this.f9068m == null || this.f9067l == null || (k4Var = this.f9066k) == null) {
            str = "InstreamAdEngine: can't find companion banner - no playing banner";
        } else {
            ArrayList<z0> companionBanners = k4Var.getCompanionBanners();
            int iIndexOf = this.f9068m.indexOf(instreamAdCompanionBanner);
            if (iIndexOf >= 0 && iIndexOf < companionBanners.size()) {
                return companionBanners.get(iIndexOf);
            }
            str = "InstreamAdEngine: can't find companion banner - provided instreamAdCompanionBanner not found in current playing banner";
        }
        c9.a(str);
        return null;
    }

    public void a() {
        this.d.c();
        b();
    }

    public void a(float f10) {
        this.d.b(f10);
    }

    public void a(int i10) {
        this.t = i10;
    }

    public void a(com.my.target.b bVar, String str) {
        if (bVar == null) {
            c9.a("InstreamAdEngine: Can't send stat - banner is null");
            return;
        }
        Context contextD = this.d.d();
        if (contextD == null) {
            c9.a("InstreamAdEngine: Can't send stat - context is null");
        } else {
            y8.a(bVar.getStatHolder().b(str), contextD);
        }
    }

    public void a(InstreamAd.InstreamAdCompanionBanner instreamAdCompanionBanner, Context context) {
        z0 z0VarA = a(instreamAdCompanionBanner);
        if (z0VarA == null) {
            c9.a("InstreamAdEngine: can't handle click - companion banner is null");
        } else {
            this.f9060e.a(z0VarA, context);
        }
    }

    public void a(InstreamAdPlayer instreamAdPlayer) {
        this.d.a(instreamAdPlayer);
    }

    public void a(m4 m4Var) {
        if (m4Var != this.f9065j) {
            return;
        }
        b();
        if ("midroll".equals(m4Var.h())) {
            this.f9065j.b(this.f9076v);
        }
        this.f9065j = null;
        this.f9066k = null;
        this.f9067l = null;
        this.f9075u = -1;
        InstreamAd.InstreamAdListener listener = this.f9057a.getListener();
        if (listener != null) {
            listener.onComplete(m4Var.h(), this.f9057a);
        }
    }

    public void a(m4<VideoData> m4Var, float f10) {
        p pVarJ = m4Var.j();
        if (pVarJ == null) {
            a(m4Var);
            return;
        }
        if (!"midroll".equals(m4Var.h())) {
            a(pVarJ, m4Var);
            return;
        }
        pVarJ.c(true);
        pVarJ.b(f10);
        ArrayList<p> arrayList = new ArrayList<>();
        arrayList.add(pVarJ);
        c9.a("InstreamAdEngine: Using doAfter service for point - " + f10);
        a(arrayList, m4Var, f10);
    }

    public void a(m4<VideoData> m4Var, j2 j2Var, String str) {
        if (j2Var == null) {
            if (str != null) {
                c9.a("InstreamAdEngine: Loading doAfter service failed - ".concat(str));
            }
            if (m4Var == this.f9065j) {
                a(m4Var, this.f9074s);
                return;
            }
            return;
        }
        m4<VideoData> m4VarA = j2Var.a(m4Var.h());
        if (m4VarA != null) {
            m4Var.a(m4VarA);
        }
        if (m4Var == this.f9065j) {
            this.f9069n = m4Var.d();
            h();
        }
    }

    public void a(m4<VideoData> m4Var, j2 j2Var, String str, float f10) {
        if (j2Var == null) {
            if (str != null) {
                c9.a("InstreamAdEngine: loading midpoint services failed - ".concat(str));
            }
            if (m4Var == this.f9065j && f10 == this.f9074s) {
                a(m4Var, f10);
                return;
            }
            return;
        }
        m4<VideoData> m4VarA = j2Var.a(m4Var.h());
        if (m4VarA != null) {
            m4Var.a(m4VarA);
        }
        if (m4Var == this.f9065j && f10 == this.f9074s) {
            b(m4Var, f10);
        }
    }

    public void a(p pVar, m4<VideoData> m4Var) {
        Context contextD = this.d.d();
        if (contextD == null) {
            c9.a("InstreamAdEngine: Can't load doAfter service: context is null");
            return;
        }
        c9.a("InstreamAdEngine: Loading doAfter service - " + pVar.f9564b);
        g2.a(pVar, this.f9059c, this.f9061f, this.t).a(new a5.g(7, this, m4Var)).a(this.f9061f.a(), contextD);
    }

    public void a(String str) {
        a(str, "shoppableAdsItemClick");
    }

    public void a(String str, String str2) {
        boolean z10;
        Context contextD = this.d.d();
        if (contextD == null) {
            c9.a("InstreamAdEngine: Can't send stat - context is null");
            return;
        }
        k4<VideoData> k4Var = this.f9066k;
        if (k4Var == null) {
            c9.a("InstreamAdEngine: hasn't current banner");
            return;
        }
        f8 shoppableAdsData = k4Var.getShoppableAdsData();
        if (shoppableAdsData == null) {
            c9.a("InstreamAdEngine: hasn't shoppableAdsData");
            return;
        }
        Iterator<ShoppableAdsItem> it = shoppableAdsData.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            } else if (str.equals(it.next().f8926id)) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            y8.a(shoppableAdsData.b().b(str2), contextD);
        } else {
            c9.a("InstreamAdEngine: wrong shoppableAdsItemId");
        }
    }

    public void a(ArrayList<p> arrayList, final m4<VideoData> m4Var, final float f10) {
        Context contextD = this.d.d();
        if (contextD == null) {
            c9.a("InstreamAdEngine: can't load midpoint services - context is null");
            return;
        }
        c9.a("InstreamAdEngine: Loading midpoint services for point - " + f10);
        g2.a(arrayList, this.f9059c, this.f9061f, this.t).a(new l.b() { // from class: ye.e
            @Override // com.my.target.l.b
            public final void a(o oVar, String str) {
                this.f19577a.a(m4Var, f10, (j2) oVar, str);
            }
        }).a(this.f9061f.a(), contextD);
    }

    public void a(boolean z10) {
        a(this.f9066k, z10 ? "fullscreenOn" : "fullscreenOff");
    }

    public void a(float[] fArr) {
        this.f9072q = fArr;
    }

    public void b() {
        this.f9073r = 0;
        e8 e8Var = this.f9064i;
        if (e8Var == null) {
            return;
        }
        e8Var.a();
        this.f9064i.a((e8.b) null);
        this.f9064i = null;
    }

    public void b(float f10) {
        l();
        boolean z10 = false;
        for (float f11 : this.f9072q) {
            if (Float.compare(f11, f10) == 0) {
                z10 = true;
                break;
            }
        }
        if (!z10) {
            c9.a("InstreamAdEngine: Attempt to start wrong midpoint, use one of InstreamAd.getMidPoints()");
            return;
        }
        m4<VideoData> m4VarA = this.f9058b.a("midroll");
        this.f9065j = m4VarA;
        if (m4VarA != null) {
            this.d.b(m4VarA.e());
            this.f9076v = this.f9065j.f();
            this.f9075u = -1;
            this.f9074s = f10;
            b(this.f9065j, f10);
        }
    }

    public void b(Context context) {
        c9.a("InstreamAdEngine: handleAdChoicesClick called");
        f fVar = this.f9070o;
        if (fVar != null) {
            if (fVar.b()) {
                return;
            }
            this.f9070o.a(context);
            this.f9070o.a(this.f9063h);
            return;
        }
        c9.a("InstreamAdEngine: hasn't adChoicesOptions");
        if (this.f9071p != null) {
            c9.a("InstreamAdEngine: open adChoicesClickLink");
            y2.a(this.f9071p, context);
        }
    }

    public void b(InstreamAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        Context contextD = this.d.d();
        if (contextD == null) {
            c9.a("InstreamAdEngine: can't handle click - context is null");
        } else {
            a(instreamAdCompanionBanner, contextD);
        }
    }

    public void b(InstreamAdPlayer instreamAdPlayer) {
        this.d.b(instreamAdPlayer);
    }

    public void b(m4<VideoData> m4Var, float f10) {
        ArrayList arrayList = new ArrayList();
        Iterator it = m4Var.d().iterator();
        while (it.hasNext()) {
            k4 k4Var = (k4) it.next();
            if (k4Var.getPoint() == f10) {
                arrayList.add(k4Var);
            }
        }
        int size = arrayList.size();
        if (size > 0 && this.f9075u < size - 1) {
            this.f9069n = arrayList;
            h();
            return;
        }
        ArrayList<p> arrayListA = m4Var.a(f10);
        if (arrayListA.size() > 0) {
            a(arrayListA, m4Var, f10);
            return;
        }
        c9.a("InstreamAdEngine: There is no one midpoint service for point - " + f10);
        a(m4Var, f10);
    }

    public void b(String str) {
        a(str, "shoppableAdsItemShow");
    }

    public void b(boolean z10) {
        k4<VideoData> k4Var = this.f9066k;
        if (k4Var == null || k4Var.getShoppableBanner() == null) {
            return;
        }
        if (!z10 && this.f9073r == 2) {
            h();
        }
        this.f9073r = z10 ? 1 : 0;
        a(this.f9066k, z10 ? "shoppableOn" : "shoppableOff");
    }

    public InstreamAdPlayer c() {
        return this.d.e();
    }

    public void c(InstreamAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        Context contextD = this.d.d();
        if (contextD == null) {
            c9.a("can't handle show: context is null");
            return;
        }
        z0 z0VarA = a(instreamAdCompanionBanner);
        if (z0VarA == null) {
            c9.a("can't handle show: companion banner not found");
        } else {
            y8.a(z0VarA.getStatHolder().b("playbackStarted"), contextD);
        }
    }

    public void c(String str) {
        l();
        m4<VideoData> m4VarA = this.f9058b.a(str);
        this.f9065j = m4VarA;
        if (m4VarA == null) {
            c9.a("InstreamAdEngine: No section with name " + str);
        } else {
            this.d.b(m4VarA.e());
            this.f9076v = this.f9065j.f();
            this.f9075u = -1;
            this.f9069n = this.f9065j.d();
            h();
        }
    }

    public float d() {
        return this.d.f();
    }

    public void e() {
        if (this.f9066k == null) {
            c9.a("InstreamAdEngine: can't handle click - no playing banner");
            return;
        }
        Context contextD = this.d.d();
        if (contextD == null) {
            c9.a("InstreamAdEngine: can't handle click - context is null");
        } else {
            this.f9060e.a(this.f9066k, contextD);
        }
    }

    public boolean f() {
        return this.f9073r != 0;
    }

    public void g() {
        if (this.f9065j != null) {
            this.d.j();
        }
    }

    public void h() {
        List<k4<VideoData>> list;
        List<com.my.target.c.a> listA;
        b();
        m4<VideoData> m4Var = this.f9065j;
        if (m4Var == null) {
            return;
        }
        if (this.f9076v == 0 || (list = this.f9069n) == null) {
            a(m4Var, this.f9074s);
            return;
        }
        int i10 = this.f9075u + 1;
        if (i10 >= list.size()) {
            a(this.f9065j, this.f9074s);
            return;
        }
        this.f9075u = i10;
        k4<VideoData> k4Var = this.f9069n.get(i10);
        if ("statistics".equals(k4Var.getType())) {
            a(k4Var, "playbackStarted");
            h();
            return;
        }
        int i11 = this.f9076v;
        if (i11 > 0) {
            this.f9076v = i11 - 1;
        }
        this.f9066k = k4Var;
        this.f9067l = InstreamAd.InstreamAdBanner.newBanner(k4Var);
        this.f9068m = new ArrayList(this.f9067l.companionBanners);
        com.my.target.c adChoices = this.f9066k.getAdChoices();
        if (adChoices != null) {
            this.f9071p = adChoices.b();
            listA = adChoices.a();
        } else {
            listA = null;
        }
        if (listA != null) {
            this.f9070o = f.a(listA, this.f9062g);
        }
        this.d.a(k4Var);
    }

    public void i() {
        if (this.f9065j != null) {
            this.d.k();
        }
    }

    public void j() {
        a(this.f9066k, "closedByUser");
        this.d.m();
        l();
    }

    public void k() {
        a(this.f9066k, "closedByUser");
        this.d.m();
        this.d.l();
        h();
    }

    public void l() {
        if (this.f9065j != null) {
            this.d.l();
            a(this.f9065j);
        }
    }
}
