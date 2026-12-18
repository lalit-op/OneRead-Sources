package com.my.target;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class b4 implements w3, r7.a, z3.a, l7.a, f4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j3 f8798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t0 f8799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f8800c;
    public final r7 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f8801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n7 f8802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f8803g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8805i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u3 f8806j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f8807k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f8809m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f8810n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8811o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f8812p;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Runnable f8804h = new h.j(this, 14);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f8808l = a.DISABLED;

    public enum a {
        DISABLED,
        RULED_BY_POST,
        RULED_BY_VIDEO
    }

    public interface b extends w3.a {
        void a(Context context);
    }

    public static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b4 f8816a;

        public c(b4 b4Var) {
            this.f8816a = b4Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f8816a.r()) {
                this.f8816a.t();
            } else {
                this.f8816a.v();
            }
        }
    }

    public b4(j7 j7Var, j3 j3Var, b bVar) {
        this.f8798a = j3Var;
        t0 clickArea = j3Var.getClickArea();
        this.f8799b = clickArea;
        this.f8800c = bVar;
        this.f8803g = j7Var.d();
        n7 n7VarE = j7Var.e();
        this.f8802f = n7VarE;
        n7VarE.setColor(j3Var.getPromoStyleSettings().h());
        l7 l7VarA = j7Var.a(this);
        l7VarA.setBanner(j3Var);
        k4<VideoData> videoBanner = j3Var.getVideoBanner();
        List<b3> interstitialAdCards = j3Var.getInterstitialAdCards();
        if (!interstitialAdCards.isEmpty()) {
            f7 f7VarC = j7Var.c();
            j7Var.a(f7VarC, interstitialAdCards, this);
            this.d = j7Var.a(j3Var, l7VarA.a(), n7VarE.a(), f7VarC, this);
        } else if (videoBanner != null) {
            this.f8805i = clickArea.f9862n || clickArea.f9861m;
            u uVarB = j7Var.b();
            r7 r7VarA = j7Var.a(j3Var, l7VarA.a(), n7VarE.a(), uVarB, this);
            this.d = r7VarA;
            uVarB.a(videoBanner.getWidth(), videoBanner.getHeight());
            this.f8806j = j7Var.a(videoBanner, uVarB, this);
            n7VarE.setMaxTime(videoBanner.getDuration());
            ImageData preview = videoBanner.getPreview();
            r7VarA.setBackgroundImage(preview == null ? j3Var.getImage() : preview);
        } else {
            r7 r7VarA2 = j7Var.a(j3Var, l7VarA.a(), n7VarE.a(), null, this);
            this.d = r7VarA2;
            r7VarA2.g();
            r7VarA2.setBackgroundImage(j3Var.getImage());
        }
        this.d.setBanner(j3Var);
        this.f8801e = new c(this);
        a(j3Var);
        bVar.a(j3Var, this.d.a());
        a(j3Var.getAdChoices());
    }

    public static b4 a(j7 j7Var, j3 j3Var, b bVar) {
        return new b4(j7Var, j3Var, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Context context) {
        q();
    }

    @Override // com.my.target.w3
    public void a() {
        if (this.f8808l != a.DISABLED && this.f8809m > 0) {
            v();
        }
        w();
    }

    @Override // com.my.target.z3.a
    public void a(float f10, float f11) {
        if (this.f8808l == a.RULED_BY_VIDEO) {
            this.f8809m = (long) (this.f8810n - (1000.0f * f10));
        }
        this.f8802f.setTimeChanged(f10);
    }

    @Override // com.my.target.r7.a, com.my.target.l7.a, com.my.target.f4.a
    public void a(com.my.target.b bVar) {
        if (bVar != null) {
            this.f8800c.a(bVar, null, j().getContext());
        } else {
            this.f8800c.a(this.f8798a, null, j().getContext());
        }
    }

    public final void a(com.my.target.c cVar) {
        List<com.my.target.c.a> listA;
        if (cVar == null || (listA = cVar.a()) == null) {
            return;
        }
        f fVarA = f.a(listA, new b1());
        this.f8807k = fVarA;
        fVarA.a(new alldocumentreader.office.viewer.filereader.viewer.pdf.h(this, 10));
    }

    public final void a(j3 j3Var) {
        a aVar;
        k4<VideoData> videoBanner = j3Var.getVideoBanner();
        if (videoBanner != null && videoBanner.isAutoPlay()) {
            if (videoBanner.isAllowClose()) {
                long allowCloseDelay = (long) (videoBanner.getAllowCloseDelay() * 1000.0f);
                this.f8810n = allowCloseDelay;
                this.f8809m = allowCloseDelay;
                if (allowCloseDelay > 0) {
                    aVar = a.RULED_BY_VIDEO;
                    this.f8808l = aVar;
                    v();
                }
                t();
                return;
            }
            this.d.e();
            return;
        }
        if (!j3Var.isAllowClose()) {
            this.f8808l = a.DISABLED;
            this.d.e();
            return;
        }
        long allowCloseDelay2 = (long) (j3Var.getAllowCloseDelay() * 1000.0f);
        this.f8810n = allowCloseDelay2;
        this.f8809m = allowCloseDelay2;
        if (allowCloseDelay2 <= 0) {
            c9.a("InterstitialPromoPresenterS2: Banner is allowed to close");
            t();
            return;
        }
        c9.a("InterstitialPromoPresenterS2: Banner will be allowed to close in " + this.f8809m + " millis");
        aVar = a.RULED_BY_POST;
        this.f8808l = aVar;
        v();
    }

    @Override // com.my.target.r7.a
    public void a(boolean z10) {
        q7 promoStyleSettings = this.f8798a.getPromoStyleSettings();
        int iB = promoStyleSettings.b();
        int iArgb = Color.argb((int) (promoStyleSettings.c() * 255.0f), Color.red(iB), Color.green(iB), Color.blue(iB));
        r7 r7Var = this.d;
        if (z10) {
            iB = iArgb;
        }
        r7Var.setPanelColor(iB);
    }

    @Override // com.my.target.w3
    public void b() {
        u3 u3Var = this.f8806j;
        if (u3Var != null) {
            u3Var.d();
        }
        this.f8803g.removeCallbacks(this.f8801e);
        w();
    }

    @Override // com.my.target.r7.a
    public void b(int i10) {
        u3 u3Var = this.f8806j;
        if (u3Var != null) {
            u3Var.m();
        }
        w();
    }

    @Override // com.my.target.f4.a
    public void b(com.my.target.b bVar) {
        Context context = this.d.a().getContext();
        String strD = d9.d(context);
        if (strD != null) {
            y8.a(bVar.getStatHolder().a(strD), context);
        }
        y8.a(bVar.getStatHolder().b("playbackStarted"), context);
        y8.a(bVar.getStatHolder().b("show"), context);
    }

    @Override // com.my.target.z3.a
    public void c() {
        this.d.c(false);
        this.d.a(true);
        this.d.g();
        this.d.b(false);
        this.d.d();
        this.f8802f.setVisible(false);
        t();
    }

    @Override // com.my.target.f4.a
    public void c(com.my.target.b bVar) {
        y8.a(bVar.getStatHolder().b("render"), this.d.a().getContext());
    }

    @Override // com.my.target.r7.a
    public void d() {
        com.my.target.c adChoices = this.f8798a.getAdChoices();
        if (adChoices == null) {
            return;
        }
        w();
        f fVar = this.f8807k;
        if (fVar == null || !fVar.b()) {
            Context context = this.d.a().getContext();
            f fVar2 = this.f8807k;
            if (fVar2 == null) {
                y2.a(adChoices.b(), context);
            } else {
                fVar2.a(context);
            }
        }
    }

    @Override // com.my.target.w3
    public void destroy() {
        u3 u3Var = this.f8806j;
        if (u3Var != null) {
            u3Var.destroy();
        }
        w();
    }

    @Override // com.my.target.w3
    public void e() {
        u3 u3Var = this.f8806j;
        if (u3Var != null) {
            u3Var.d();
        }
        w();
    }

    @Override // com.my.target.z3.a
    public void f() {
        this.d.c(true);
        this.d.a(0, (String) null);
        this.d.b(false);
    }

    @Override // com.my.target.z3.a
    public void g() {
        this.d.c(true);
        this.d.g();
        this.d.a(false);
        this.d.b(true);
        this.f8802f.setVisible(true);
    }

    @Override // com.my.target.w3
    public View getCloseButton() {
        return this.d.getCloseButton();
    }

    @Override // com.my.target.r7.a
    public void h() {
        u3 u3Var = this.f8806j;
        if (u3Var != null) {
            u3Var.h();
        }
    }

    @Override // com.my.target.z3.a
    public void i() {
        this.d.c(false);
        this.d.a(false);
        this.d.g();
        this.d.b(false);
    }

    @Override // com.my.target.w3
    public View j() {
        return this.d.a();
    }

    @Override // com.my.target.z3.a
    public void k() {
        this.d.c(false);
        this.d.a(false);
        this.d.g();
        this.d.b(false);
        this.f8802f.setVisible(true);
    }

    @Override // com.my.target.z3.a
    public void l() {
        this.d.c(true);
        this.d.a(0, (String) null);
        this.d.b(false);
        this.f8802f.setVisible(false);
    }

    @Override // com.my.target.r7.a
    public void m() {
        u3 u3Var = this.f8806j;
        if (u3Var != null) {
            u3Var.a();
        }
        w();
        this.f8800c.a();
    }

    @Override // com.my.target.r7.a
    public void n() {
        w();
        String adIconClickLink = this.f8798a.getAdIconClickLink();
        if (adIconClickLink == null) {
            return;
        }
        y2.a(adIconClickLink, this.d.a().getContext());
    }

    @Override // com.my.target.r7.a
    public void o() {
        if (this.f8805i) {
            a((com.my.target.b) this.f8798a);
            return;
        }
        if (this.f8812p) {
            if (this.f8799b.d) {
                a((com.my.target.b) null);
            }
        } else {
            this.d.c(true);
            this.d.a(1, (String) null);
            this.d.b(false);
            w();
            this.f8803g.postDelayed(this.f8804h, 4000L);
            this.f8811o = true;
        }
    }

    @Override // com.my.target.z3.a
    public void onVideoCompleted() {
        k4<VideoData> videoBanner = this.f8798a.getVideoBanner();
        if (videoBanner != null) {
            if (videoBanner.isAllowReplay()) {
                this.d.a(2, !TextUtils.isEmpty(videoBanner.getReplayActionText()) ? videoBanner.getReplayActionText() : null);
                this.d.c(true);
            } else {
                this.f8812p = true;
            }
        }
        this.d.a(true);
        this.d.b(false);
        this.f8802f.setVisible(false);
        this.f8802f.setTimeChanged(0.0f);
        this.f8800c.a(this.d.a().getContext());
        t();
    }

    @Override // com.my.target.z3.a
    public void onVolumeChanged(float f10) {
        this.d.setSoundState(f10 != 0.0f);
    }

    @Override // com.my.target.r7.a
    public void p() {
        if (this.f8805i) {
            a((com.my.target.b) this.f8798a);
        } else if (this.f8811o) {
            s();
        }
    }

    public void q() {
        u3 u3Var = this.f8806j;
        if (u3Var != null) {
            u3Var.destroy();
        }
        w();
        this.f8800c.a(this.f8798a, j().getContext());
    }

    public boolean r() {
        a aVar = this.f8808l;
        if (aVar == a.DISABLED) {
            return true;
        }
        if (aVar == a.RULED_BY_POST) {
            this.f8809m -= 200;
        }
        return this.f8809m <= 0;
    }

    public final void s() {
        if (this.f8811o) {
            w();
            this.d.c(false);
            this.d.g();
            this.f8811o = false;
        }
    }

    public void t() {
        this.d.c();
        this.f8803g.removeCallbacks(this.f8801e);
        this.f8808l = a.DISABLED;
    }

    public void u() {
        u3 u3Var = this.f8806j;
        if (u3Var != null) {
            u3Var.e();
        }
    }

    public void v() {
        this.f8803g.removeCallbacks(this.f8801e);
        this.f8803g.postDelayed(this.f8801e, 200L);
        float f10 = this.f8810n;
        long j10 = this.f8809m;
        this.d.a((int) ((j10 / 1000) + 1), (f10 - j10) / f10);
    }

    public final void w() {
        this.f8811o = false;
        this.f8803g.removeCallbacks(this.f8804h);
    }
}
