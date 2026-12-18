package com.my.target;

import android.app.Activity;
import com.my.target.ads.MyTargetView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class p8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MyTargetView f9643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f9644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f9645c;
    public final c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y4.a f9646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a2 f9647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9648g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9649h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9650i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f9651j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f9652k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9653l;

    public static class a implements a2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p8 f9654a;

        public a(p8 p8Var) {
            this.f9654a = p8Var;
        }

        @Override // com.my.target.a2.a
        public void a() {
            this.f9654a.f();
        }

        @Override // com.my.target.a2.a
        public void a(i4 i4Var) {
            this.f9654a.a(i4Var);
        }

        @Override // com.my.target.a2.a
        public void b() {
            this.f9654a.h();
        }

        @Override // com.my.target.a2.a
        public void c() {
            this.f9654a.j();
        }

        @Override // com.my.target.a2.a
        public void d() {
            this.f9654a.g();
        }

        @Override // com.my.target.a2.a
        public void onClick() {
            this.f9654a.e();
        }

        @Override // com.my.target.a2.a
        public void onLoad() {
            this.f9654a.i();
        }

        @Override // com.my.target.a2.a
        public void onNoAd(String str) {
            this.f9654a.a(str);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f9655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f9656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f9657c;
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f9658e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f9659f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f9660g;

        public void a(boolean z10) {
            this.d = z10;
        }

        public boolean a() {
            return !this.f9656b && this.f9655a && (this.f9660g || !this.f9658e);
        }

        public void b(boolean z10) {
            this.f9659f = z10;
        }

        public boolean b() {
            return this.f9657c && this.f9655a && (this.f9660g || this.f9658e) && !this.f9659f && this.f9656b;
        }

        public void c(boolean z10) {
            this.f9660g = z10;
        }

        public boolean c() {
            return this.d && this.f9657c && (this.f9660g || this.f9658e) && !this.f9655a;
        }

        public void d(boolean z10) {
            this.f9658e = z10;
        }

        public boolean d() {
            return this.f9655a;
        }

        public void e(boolean z10) {
            this.f9657c = z10;
        }

        public boolean e() {
            return this.f9656b;
        }

        public void f() {
            this.f9659f = false;
            this.f9657c = false;
        }

        public void f(boolean z10) {
            this.f9656b = z10;
        }

        public void g(boolean z10) {
            this.f9655a = z10;
            this.f9656b = false;
        }
    }

    public static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<p8> f9661a;

        public c(p8 p8Var) {
            this.f9661a = new WeakReference<>(p8Var);
        }

        @Override // java.lang.Runnable
        public void run() {
            p8 p8Var = this.f9661a.get();
            if (p8Var != null) {
                p8Var.l();
            }
        }
    }

    public p8(MyTargetView myTargetView, j jVar, y4.a aVar) {
        b bVar = new b();
        this.f9645c = bVar;
        this.f9648g = true;
        this.f9650i = -1;
        this.f9653l = 0;
        this.f9643a = myTargetView;
        this.f9644b = jVar;
        this.f9646e = aVar;
        this.d = new c(this);
        if (myTargetView.getContext() instanceof Activity) {
            bVar.c(false);
        } else {
            c9.a("StandardAdMasterEngine: MyTargetView was created with non-activity focus, so system cannot automatically handle lifecycle");
            bVar.c(true);
        }
    }

    public static p8 a(MyTargetView myTargetView, j jVar, y4.a aVar) {
        return new p8(myTargetView, jVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(s8 s8Var, String str) {
        if (s8Var != null) {
            b(s8Var);
        } else {
            c9.a("StandardAdMasterEngine: No new ad");
            o();
        }
    }

    public void a() {
        if (this.f9645c.d()) {
            q();
        }
        this.f9645c.f();
        m();
    }

    public void a(MyTargetView.AdSize adSize) {
        a2 a2Var = this.f9647f;
        if (a2Var != null) {
            a2Var.a(adSize);
        }
    }

    public void a(i4 i4Var) {
        if (i4Var != null) {
            i4Var.a(this.f9644b.getSlotId()).b(this.f9643a.getContext());
        }
        this.f9653l++;
        c9.b("WebView crashed " + this.f9653l + " times");
        if (this.f9653l <= 2) {
            c9.a("Try reload ad without notifying user");
            l();
            return;
        }
        c9.a("No more try to reload ad, notify user...");
        d();
        MyTargetView.MyTargetViewRenderCrashListener renderCrashListener = this.f9643a.getRenderCrashListener();
        if (renderCrashListener != null) {
            renderCrashListener.onViewRenderCrash(this.f9643a);
        }
    }

    public final void a(s8 s8Var) {
        this.f9649h = s8Var.d() && this.f9644b.isRefreshAd() && !this.f9644b.getFormat().equals("standard_300x250");
        l8 l8VarC = s8Var.c();
        if (l8VarC != null) {
            this.f9647f = n8.a(this.f9643a, l8VarC, this.f9646e);
            this.f9650i = l8VarC.getTimeout() * 1000;
            return;
        }
        o4 o4VarB = s8Var.b();
        if (o4VarB == null) {
            MyTargetView.MyTargetViewListener listener = this.f9643a.getListener();
            if (listener != null) {
                listener.onNoAd("no ad", this.f9643a);
                return;
            }
            return;
        }
        this.f9647f = x4.a(this.f9643a, o4VarB, this.f9644b, this.f9646e);
        if (this.f9649h) {
            int iA = o4VarB.a() * 1000;
            this.f9650i = iA;
            this.f9649h = iA > 0;
        }
    }

    public void a(String str) {
        if (!this.f9648g) {
            m();
            o();
            return;
        }
        this.f9645c.e(false);
        MyTargetView.MyTargetViewListener listener = this.f9643a.getListener();
        if (listener != null) {
            listener.onNoAd(str, this.f9643a);
        }
        this.f9648g = false;
    }

    public void a(boolean z10) {
        this.f9645c.a(z10);
        this.f9645c.d(this.f9643a.hasWindowFocus());
        if (this.f9645c.c()) {
            p();
        } else {
            if (z10 || !this.f9645c.d()) {
                return;
            }
            q();
        }
    }

    public String b() {
        a2 a2Var = this.f9647f;
        if (a2Var != null) {
            return a2Var.c();
        }
        return null;
    }

    public void b(s8 s8Var) {
        if (this.f9645c.d()) {
            q();
        }
        m();
        a(s8Var);
        a2 a2Var = this.f9647f;
        if (a2Var == null) {
            return;
        }
        a2Var.a(new a(this));
        this.f9651j = System.currentTimeMillis() + ((long) this.f9650i);
        this.f9652k = 0L;
        if (this.f9649h && this.f9645c.e()) {
            this.f9652k = this.f9650i;
        }
        this.f9647f.i();
    }

    public void b(boolean z10) {
        this.f9645c.d(z10);
        if (this.f9645c.c()) {
            p();
        } else if (this.f9645c.b()) {
            n();
        } else if (this.f9645c.a()) {
            k();
        }
    }

    public float c() {
        a2 a2Var = this.f9647f;
        if (a2Var != null) {
            return a2Var.d();
        }
        return 0.0f;
    }

    public final void d() {
        r();
        m();
    }

    public final void e() {
        MyTargetView.MyTargetViewListener listener = this.f9643a.getListener();
        if (listener != null) {
            listener.onClick(this.f9643a);
        }
    }

    public void f() {
        this.f9645c.b(false);
        if (this.f9645c.b()) {
            n();
        }
    }

    public void g() {
        m();
    }

    public void h() {
        if (this.f9645c.a()) {
            k();
        }
        this.f9645c.b(true);
    }

    public void i() {
        if (this.f9648g) {
            this.f9645c.e(true);
            MyTargetView.MyTargetViewListener listener = this.f9643a.getListener();
            if (listener != null) {
                listener.onLoad(this.f9643a);
            }
            this.f9648g = false;
        }
        if (this.f9645c.c()) {
            p();
        }
    }

    public final void j() {
        MyTargetView.MyTargetViewListener listener = this.f9643a.getListener();
        if (listener != null) {
            listener.onShow(this.f9643a);
        }
    }

    public void k() {
        r();
        if (this.f9649h) {
            this.f9652k = this.f9651j - System.currentTimeMillis();
        }
        a2 a2Var = this.f9647f;
        if (a2Var != null) {
            a2Var.b();
        }
        this.f9645c.f(true);
    }

    public void l() {
        c9.a("StandardAdMasterEngine: Load new standard ad");
        o8.a(this.f9644b, this.f9646e).a(new alldocumentreader.office.viewer.filereader.viewer.pdf.h(this, 13)).a(this.f9646e.a(), this.f9643a.getContext());
    }

    public void m() {
        a2 a2Var = this.f9647f;
        if (a2Var != null) {
            a2Var.destroy();
            this.f9647f.a((a2.a) null);
            this.f9647f = null;
        }
        this.f9643a.removeAllViews();
    }

    public void n() {
        if (this.f9652k > 0 && this.f9649h) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = this.f9652k;
            this.f9651j = jCurrentTimeMillis + j10;
            this.f9643a.postDelayed(this.d, j10);
            this.f9652k = 0L;
        }
        a2 a2Var = this.f9647f;
        if (a2Var != null) {
            a2Var.a();
        }
        this.f9645c.f(false);
    }

    public void o() {
        if (!this.f9649h || this.f9650i <= 0) {
            return;
        }
        r();
        this.f9643a.postDelayed(this.d, this.f9650i);
    }

    public void p() {
        int i10 = this.f9650i;
        if (i10 > 0 && this.f9649h) {
            this.f9643a.postDelayed(this.d, i10);
        }
        a2 a2Var = this.f9647f;
        if (a2Var != null) {
            a2Var.f();
        }
        this.f9645c.g(true);
    }

    public void q() {
        this.f9645c.g(false);
        r();
        a2 a2Var = this.f9647f;
        if (a2Var != null) {
            a2Var.e();
        }
    }

    public void r() {
        this.f9643a.removeCallbacks(this.d);
    }
}
