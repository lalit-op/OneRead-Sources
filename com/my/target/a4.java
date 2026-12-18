package com.my.target;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.my.target.common.models.VideoData;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a4 implements w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j3 f8757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f8758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e4 f8759c;
    public final Handler d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f8760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f f8761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d4 f8762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s0 f8763h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p3 f8764i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public t3 f8765j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f8766k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f8767l;

    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a4 f8768a;

        public a(a4 a4Var) {
            this.f8768a = a4Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            t3 t3VarF = this.f8768a.f();
            if (t3VarF != null) {
                t3VarF.d();
            }
            this.f8768a.g().a();
        }
    }

    public interface b {
        void c();
    }

    public interface c extends w3.a {
        void a(Context context);
    }

    public static class d implements e4.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a4 f8769a;

        public d(a4 a4Var) {
            this.f8769a = a4Var;
        }

        public final void a() {
            Context context = this.f8769a.j().getContext();
            com.my.target.c adChoices = this.f8769a.d().getAdChoices();
            if (adChoices == null) {
                return;
            }
            f fVar = this.f8769a.f8761f;
            if (fVar == null || !fVar.b()) {
                if (fVar == null) {
                    y2.a(adChoices.b(), context);
                } else {
                    fVar.a(context);
                }
            }
        }

        @Override // com.my.target.d.a
        public void a(Context context) {
            t3 t3VarF = this.f8769a.f();
            if (t3VarF != null) {
                t3VarF.a();
            }
            this.f8769a.g().a(this.f8769a.d(), context);
        }

        @Override // com.my.target.e4.a
        public void d() {
            a();
        }

        @Override // com.my.target.e4.a
        public void e() {
            this.f8769a.g().a(this.f8769a.d(), null, this.f8769a.j().getContext());
        }
    }

    public static class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e4 f8770a;

        public e(e4 e4Var) {
            this.f8770a = e4Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            c9.a("InterstitialPromoPresenter$ShowCloseButtonRunnable: Banner became just closeable");
            this.f8770a.d();
        }
    }

    public a4(i7 i7Var, j3 j3Var, c cVar, Context context) {
        s0 s0Var;
        s0 s0Var2;
        this.f8757a = j3Var;
        this.f8760e = cVar;
        d dVar = new d(this);
        k4<VideoData> videoBanner = j3Var.getVideoBanner();
        if (j3Var.getInterstitialAdCards().isEmpty()) {
            d4 d4VarB = (videoBanner == null || j3Var.getStyle() != 1) ? i7Var.b() : i7Var.c();
            this.f8762g = d4VarB;
            s0Var = d4VarB;
        } else {
            s0 s0VarA = i7Var.a();
            this.f8763h = s0VarA;
            s0Var = s0VarA;
        }
        this.f8759c = s0Var;
        this.f8758b = new e(this.f8759c);
        this.f8759c.setInterstitialPromoViewListener(dVar);
        this.f8759c.getCloseButton().setOnClickListener(new a(this));
        d4 d4Var = this.f8762g;
        if (d4Var != null && videoBanner != null) {
            t3 t3VarA = t3.a(i7Var, videoBanner, d4Var, cVar, new alldocumentreader.office.viewer.filereader.pages.d(this, 9));
            this.f8765j = t3VarA;
            t3VarA.a(videoBanner, context);
            if (videoBanner.isAutoPlay()) {
                this.f8767l = 0L;
            }
        }
        this.f8759c.setBanner(j3Var);
        this.f8759c.setClickArea(j3Var.getClickArea());
        if (videoBanner == null || !videoBanner.isAutoPlay()) {
            long allowCloseDelay = (long) (j3Var.getAllowCloseDelay() * 1000.0f);
            this.f8766k = allowCloseDelay;
            if (allowCloseDelay > 0) {
                c9.a("InterstitialPromoPresenter: Banner will be allowed to close in " + this.f8766k + " millis");
                a(this.f8766k);
            } else {
                c9.a("InterstitialPromoPresenter: Banner is allowed to close");
                this.f8759c.d();
            }
        }
        List<b3> interstitialAdCards = j3Var.getInterstitialAdCards();
        if (!interstitialAdCards.isEmpty() && (s0Var2 = this.f8763h) != null) {
            this.f8764i = p3.a(interstitialAdCards, s0Var2);
        }
        p3 p3Var = this.f8764i;
        if (p3Var != null) {
            p3Var.a(cVar);
        }
        com.my.target.c adChoices = j3Var.getAdChoices();
        if (adChoices != null) {
            a(dVar, adChoices);
        }
        cVar.a(j3Var, this.f8759c.getView());
    }

    public static a4 a(i7 i7Var, j3 j3Var, c cVar, Context context) {
        return new a4(i7Var, j3Var, cVar, context);
    }

    @Override // com.my.target.w3
    public void a() {
        if (this.f8765j == null) {
            long j10 = this.f8766k;
            if (j10 > 0) {
                a(j10);
            }
        }
    }

    public final void a(long j10) {
        this.d.removeCallbacks(this.f8758b);
        this.f8767l = System.currentTimeMillis();
        this.d.postDelayed(this.f8758b, j10);
    }

    public final void a(e4.a aVar, com.my.target.c cVar) {
        List<com.my.target.c.a> listA = cVar.a();
        if (listA != null) {
            f fVarA = f.a(listA, new b1());
            this.f8761f = fVarA;
            fVarA.a(aVar);
        }
    }

    @Override // com.my.target.w3
    public void b() {
        t3 t3Var = this.f8765j;
        if (t3Var != null) {
            t3Var.e();
        }
        this.d.removeCallbacks(this.f8758b);
        if (this.f8767l > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f8767l;
            if (jCurrentTimeMillis > 0) {
                long j10 = this.f8766k;
                if (jCurrentTimeMillis < j10) {
                    this.f8766k = j10 - jCurrentTimeMillis;
                    return;
                }
            }
            this.f8766k = 0L;
        }
    }

    public void c() {
        t3 t3Var = this.f8765j;
        if (t3Var != null) {
            t3Var.a(this.f8757a);
            this.f8765j.a();
            this.f8765j = null;
        }
    }

    public j3 d() {
        return this.f8757a;
    }

    @Override // com.my.target.w3
    public void destroy() {
        this.d.removeCallbacks(this.f8758b);
        t3 t3Var = this.f8765j;
        if (t3Var != null) {
            t3Var.a();
        }
    }

    @Override // com.my.target.w3
    public void e() {
        t3 t3Var = this.f8765j;
        if (t3Var != null) {
            t3Var.g();
        }
    }

    public t3 f() {
        return this.f8765j;
    }

    public c g() {
        return this.f8760e;
    }

    @Override // com.my.target.w3
    public View getCloseButton() {
        return this.f8759c.getCloseButton();
    }

    @Override // com.my.target.w3
    public View j() {
        return this.f8759c.getView();
    }
}
