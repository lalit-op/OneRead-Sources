package com.my.target;

import android.content.Context;
import com.my.target.common.menu.MenuFactory;
import com.my.target.common.models.AudioData;
import com.my.target.instreamads.InstreamAudioAd;
import com.my.target.instreamads.InstreamAudioAdPlayer;
import com.my.target.o;
import com.my.target.r2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InstreamAudioAd f9474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MenuFactory f9475b;
    public final r2 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f9477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y4.a f9478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e2 f9479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u0 f9480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f9481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f9482j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public m4<AudioData> f9483k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public k4<AudioData> f9484l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public InstreamAudioAd.InstreamAudioAdBanner f9485m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List<InstreamAudioAd.InstreamAdCompanionBanner> f9486n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List<k4<AudioData>> f9487o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f9489q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f9490r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9491s;
    public int t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d.a f9476c = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float[] f9488p = new float[0];

    public class a implements d.a {
        public a() {
        }

        @Override // com.my.target.d.a
        public void a(Context context) {
            InstreamAudioAd.InstreamAudioAdListener listener = n2.this.f9474a.getListener();
            if (listener != null) {
                n2 n2Var = n2.this;
                listener.onBannerShouldClose(n2Var.f9474a, n2Var.f9485m);
                c9.a("InstreamAudioAdEngine: onBannerShouldClose called by adChoicesOption");
            }
        }
    }

    public class b implements e2.c {
        public b() {
        }

        @Override // com.my.target.e2.c
        public void a(float f10, float f11, k4 k4Var) {
            InstreamAudioAd.InstreamAudioAdListener listener;
            n2 n2Var = n2.this;
            if (n2Var.f9483k == null || n2Var.f9484l != k4Var || n2Var.f9485m == null || (listener = n2Var.f9474a.getListener()) == null) {
                return;
            }
            listener.onBannerTimeLeftChange(f10, f11, n2.this.f9474a);
        }

        @Override // com.my.target.e2.c
        public void a(k4 k4Var) {
            n2 n2Var = n2.this;
            if (n2Var.f9483k == null || n2Var.f9484l != k4Var || n2Var.f9485m == null) {
                return;
            }
            InstreamAudioAd.InstreamAudioAdListener listener = n2Var.f9474a.getListener();
            if (listener != null) {
                n2 n2Var2 = n2.this;
                listener.onBannerComplete(n2Var2.f9474a, n2Var2.f9485m);
            }
            n2.this.f();
        }

        @Override // com.my.target.e2.c
        public void a(String str, k4 k4Var) {
            n2 n2Var = n2.this;
            if (n2Var.f9483k == null || n2Var.f9484l != k4Var) {
                return;
            }
            InstreamAudioAd.InstreamAudioAdListener listener = n2Var.f9474a.getListener();
            if (listener != null) {
                listener.onError(str, n2.this.f9474a);
            }
            n2.this.f();
        }

        @Override // com.my.target.e2.c
        public void b(k4 k4Var) {
            InstreamAudioAd.InstreamAudioAdListener listener;
            n2 n2Var = n2.this;
            if (n2Var.f9483k == null || n2Var.f9484l != k4Var || n2Var.f9485m == null || (listener = n2Var.f9474a.getListener()) == null) {
                return;
            }
            n2 n2Var2 = n2.this;
            listener.onBannerComplete(n2Var2.f9474a, n2Var2.f9485m);
        }

        @Override // com.my.target.e2.c
        public void c(k4 k4Var) {
            n2 n2Var = n2.this;
            if (n2Var.f9483k == null || n2Var.f9484l != k4Var || n2Var.f9485m == null) {
                return;
            }
            c9.a("InstreamAudioAdEngine: Ad shown, banner Id = " + k4Var.getId());
            InstreamAudioAd.InstreamAudioAdListener listener = n2.this.f9474a.getListener();
            if (listener != null) {
                n2 n2Var2 = n2.this;
                listener.onBannerStart(n2Var2.f9474a, n2Var2.f9485m);
            }
        }
    }

    public n2(InstreamAudioAd instreamAudioAd, r2 r2Var, j jVar, y4.a aVar, MenuFactory menuFactory) {
        this.f9474a = instreamAudioAd;
        this.d = r2Var;
        this.f9477e = jVar;
        this.f9478f = aVar;
        e2 e2VarH = e2.h();
        this.f9479g = e2VarH;
        e2VarH.a(new b());
        this.f9480h = u0.a();
        this.f9475b = menuFactory;
    }

    public static n2 a(InstreamAudioAd instreamAudioAd, r2 r2Var, j jVar, y4.a aVar, MenuFactory menuFactory) {
        return new n2(instreamAudioAd, r2Var, jVar, aVar, menuFactory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(m4 m4Var, float f10, r2 r2Var, String str) {
        a((m4<AudioData>) m4Var, r2Var, str, f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(m4 m4Var, r2 r2Var, String str) {
        a((m4<AudioData>) m4Var, r2Var, str);
    }

    public final z0 a(InstreamAudioAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        String str;
        k4<AudioData> k4Var;
        if (this.f9486n == null || this.f9485m == null || (k4Var = this.f9484l) == null) {
            str = "InstreamAudioAdEngine: Can't find companion banner - no playing banner";
        } else {
            ArrayList<z0> companionBanners = k4Var.getCompanionBanners();
            int iIndexOf = this.f9486n.indexOf(instreamAdCompanionBanner);
            if (iIndexOf >= 0 && iIndexOf < companionBanners.size()) {
                return companionBanners.get(iIndexOf);
            }
            str = "InstreamAudioAdEngine: Can't find companion banner - provided instreamAdCompanionBanner not found in current playing banner";
        }
        c9.a(str);
        return null;
    }

    public void a() {
        this.f9479g.c();
    }

    public void a(float f10) {
        this.f9479g.c(f10);
    }

    public void a(int i10) {
        this.f9490r = i10;
    }

    public void a(Context context) {
        c9.a("InstreamAudioAdEngine: handleAdChoicesClick called");
        f fVar = this.f9481i;
        if (fVar != null) {
            if (fVar.b()) {
                return;
            }
            this.f9481i.a(context);
            this.f9481i.a(this.f9476c);
            return;
        }
        c9.a("InstreamAudioAdEngine: hasn't adChoicesOptions");
        if (this.f9482j != null) {
            c9.a("InstreamAudioAdEngine: open adChoicesClickLink");
            y2.a(this.f9482j, context);
        }
    }

    public void a(InstreamAudioAd.InstreamAdCompanionBanner instreamAdCompanionBanner, Context context) {
        z0 z0VarA = a(instreamAdCompanionBanner);
        if (z0VarA == null) {
            c9.a("InstreamAudioAdEngine: Can't handle click - companion banner not found");
        } else {
            this.f9480h.a(z0VarA, context);
        }
    }

    public void a(InstreamAudioAdPlayer instreamAudioAdPlayer) {
        this.f9479g.a(instreamAudioAdPlayer);
    }

    public final void a(k4 k4Var, String str) {
        if (k4Var == null) {
            c9.a("InstreamAudioAdEngine: Can't send stat: banner is null");
            return;
        }
        Context contextD = this.f9479g.d();
        if (contextD == null) {
            c9.a("InstreamAudioAdEngine: Can't send stat: context is null");
        } else {
            y8.a(k4Var.getStatHolder().b(str), contextD);
        }
    }

    public final void a(m4<AudioData> m4Var) {
        if (m4Var == this.f9483k) {
            if ("midroll".equals(m4Var.h())) {
                this.f9483k.b(this.t);
            }
            this.f9483k = null;
            this.f9484l = null;
            this.f9485m = null;
            this.f9491s = -1;
            InstreamAudioAd.InstreamAudioAdListener listener = this.f9474a.getListener();
            if (listener != null) {
                listener.onComplete(m4Var.h(), this.f9474a);
            }
        }
    }

    public final void a(m4<AudioData> m4Var, float f10) {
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
        c9.a("InstreamAudioAdEngine: Using doAfter service for point - " + f10);
        a(arrayList, m4Var, f10);
    }

    public final void a(m4<AudioData> m4Var, r2 r2Var, String str) {
        if (r2Var == null) {
            if (str != null) {
                c9.a("InstreamAudioAdEngine: Loading doAfter service failed - ".concat(str));
            }
            if (m4Var == this.f9483k) {
                a(m4Var, this.f9489q);
                return;
            }
            return;
        }
        m4<AudioData> m4VarA = r2Var.a(m4Var.h());
        if (m4VarA != null) {
            m4Var.a(m4VarA);
        }
        if (m4Var == this.f9483k) {
            this.f9487o = m4Var.d();
            f();
        }
    }

    public final void a(m4<AudioData> m4Var, r2 r2Var, String str, float f10) {
        if (r2Var == null) {
            if (str != null) {
                c9.a("InstreamAudioAdEngine: Loading midpoint services failed - ".concat(str));
            }
            if (m4Var == this.f9483k && f10 == this.f9489q) {
                a(m4Var, f10);
                return;
            }
            return;
        }
        m4<AudioData> m4VarA = r2Var.a(m4Var.h());
        if (m4VarA != null) {
            m4Var.a(m4VarA);
        }
        if (m4Var == this.f9483k && f10 == this.f9489q) {
            b(m4Var, f10);
        }
    }

    public final void a(p pVar, m4<AudioData> m4Var) {
        Context contextD = this.f9479g.d();
        if (contextD == null) {
            c9.a("InstreamAudioAdEngine: Can't load doAfter service - context is null");
            return;
        }
        c9.a("InstreamAudioAdEngine: Loading doAfter service - " + pVar.f9564b);
        o2.a(pVar, this.f9477e, this.f9478f, this.f9490r).a(new u8.c(8, this, m4Var)).a(this.f9478f.a(), contextD);
    }

    public void a(String str) {
        j();
        m4<AudioData> m4VarA = this.d.a(str);
        this.f9483k = m4VarA;
        if (m4VarA == null) {
            c9.a("InstreamAudioAdEngine: No section with name " + str);
        } else {
            this.f9479g.a(m4VarA.e());
            this.t = this.f9483k.f();
            this.f9491s = -1;
            this.f9487o = this.f9483k.d();
            f();
        }
    }

    public final void a(ArrayList<p> arrayList, final m4<AudioData> m4Var, final float f10) {
        Context contextD = this.f9479g.d();
        if (contextD == null) {
            c9.a("InstreamAudioAdEngine: Can't load midpoint services - context is null");
            return;
        }
        c9.a("InstreamAudioAdEngine: Loading midpoint services for point - " + f10);
        o2.a(arrayList, this.f9477e, this.f9478f, this.f9490r).a(new l.b() { // from class: ye.i
            @Override // com.my.target.l.b
            public final void a(o oVar, String str) {
                this.f19591a.a(m4Var, f10, (r2) oVar, str);
            }
        }).a(this.f9478f.a(), contextD);
    }

    public void a(float[] fArr) {
        this.f9488p = fArr;
    }

    public InstreamAudioAd.InstreamAudioAdBanner b() {
        return this.f9485m;
    }

    public void b(float f10) {
        j();
        boolean z10 = false;
        for (float f11 : this.f9488p) {
            if (Float.compare(f11, f10) == 0) {
                z10 = true;
                break;
            }
        }
        if (!z10) {
            c9.a("InstreamAudioAdEngine: Attempt to start wrong midpoint, use one of InstreamAd.getMidPoints()");
            return;
        }
        m4<AudioData> m4VarA = this.d.a("midroll");
        this.f9483k = m4VarA;
        if (m4VarA != null) {
            this.f9479g.a(m4VarA.e());
            this.t = this.f9483k.f();
            this.f9491s = -1;
            this.f9489q = f10;
            b(this.f9483k, f10);
        }
    }

    public void b(InstreamAudioAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        Context contextD = this.f9479g.d();
        if (contextD == null) {
            c9.a("InstreamAudioAdEngine: Can't handle click - context is null");
            return;
        }
        z0 z0VarA = a(instreamAdCompanionBanner);
        if (z0VarA == null) {
            c9.a("InstreamAudioAdEngine: Can't handle click - companion banner not found");
        } else {
            this.f9480h.a(z0VarA, contextD);
        }
    }

    public final void b(m4<AudioData> m4Var, float f10) {
        ArrayList arrayList = new ArrayList();
        Iterator it = m4Var.d().iterator();
        while (it.hasNext()) {
            k4 k4Var = (k4) it.next();
            if (k4Var.getPoint() == f10) {
                arrayList.add(k4Var);
            }
        }
        int size = arrayList.size();
        if (size > 0 && this.f9491s < size - 1) {
            this.f9487o = arrayList;
            f();
            return;
        }
        ArrayList<p> arrayListA = m4Var.a(f10);
        if (arrayListA.size() > 0) {
            a(arrayListA, m4Var, f10);
            return;
        }
        c9.a("InstreamAudioAdEngine: There is no one midpoint service for point - " + f10);
        a(m4Var, f10);
    }

    public InstreamAudioAdPlayer c() {
        return this.f9479g.e();
    }

    public void c(InstreamAudioAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        Context contextD = this.f9479g.d();
        if (contextD == null) {
            c9.a("InstreamAudioAdEngine: Can't handle show - context is null");
            return;
        }
        z0 z0VarA = a(instreamAdCompanionBanner);
        if (z0VarA == null) {
            c9.a("InstreamAudioAdEngine: Can't handle show - companion banner not found");
        } else {
            y8.a(z0VarA.getStatHolder().b("playbackStarted"), contextD);
        }
    }

    public float d() {
        return this.f9479g.f();
    }

    public void e() {
        if (this.f9483k != null) {
            this.f9479g.i();
        }
    }

    public void f() {
        List<k4<AudioData>> list;
        List<c.a> listA;
        m4<AudioData> m4Var = this.f9483k;
        if (m4Var == null) {
            return;
        }
        if (this.t == 0 || (list = this.f9487o) == null) {
            a(m4Var, this.f9489q);
            return;
        }
        int i10 = this.f9491s + 1;
        if (i10 >= list.size()) {
            a(this.f9483k, this.f9489q);
            return;
        }
        this.f9491s = i10;
        k4<AudioData> k4Var = this.f9487o.get(i10);
        if ("statistics".equals(k4Var.getType())) {
            a(k4Var, "playbackStarted");
            f();
            return;
        }
        int i11 = this.t;
        if (i11 > 0) {
            this.t = i11 - 1;
        }
        this.f9484l = k4Var;
        this.f9485m = InstreamAudioAd.InstreamAudioAdBanner.newBanner(k4Var);
        this.f9486n = new ArrayList(this.f9485m.companionBanners);
        c adChoices = this.f9484l.getAdChoices();
        if (adChoices != null) {
            this.f9482j = adChoices.b();
            listA = adChoices.a();
        } else {
            listA = null;
        }
        if (listA != null) {
            this.f9481i = f.a(listA, this.f9475b);
        }
        this.f9479g.a(k4Var);
    }

    public void g() {
        if (this.f9483k != null) {
            this.f9479g.j();
        }
    }

    public void h() {
        a(this.f9484l, "closedByUser");
        j();
    }

    public void i() {
        a(this.f9484l, "closedByUser");
        this.f9479g.k();
        f();
    }

    public void j() {
        if (this.f9483k != null) {
            this.f9479g.k();
            a(this.f9483k);
        }
    }
}
