package com.my.target;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.my.target.common.models.ImageData;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class q3 implements b0.a, g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f9673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c2 f9674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f9675c;
    public final Handler d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f9676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f9677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f9678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g4.a f9679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f9680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f9681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e3 f9682k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f9683l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f9684m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public f f9685n;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q3.this.d();
        }
    }

    public class b implements com.my.target.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.my.target.b f9687a;

        public b(com.my.target.b bVar) {
            this.f9687a = bVar;
        }

        @Override // com.my.target.d.a
        public void a(Context context) {
            if (q3.this.f9679h != null) {
                q3.this.f9679h.a(this.f9687a, context);
            }
        }
    }

    public static class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q3 f9689a;

        public c(q3 q3Var) {
            this.f9689a = q3Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g4.a aVarF = this.f9689a.f();
            if (aVarF != null) {
                aVarF.a();
            }
        }
    }

    public static class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q3 f9690a;

        public d(q3 q3Var) {
            this.f9690a = q3Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            g4.a aVarF = this.f9690a.f();
            if (aVarF != null) {
                aVarF.b(this.f9690a.f9675c.getContext());
            }
        }
    }

    public static class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c2 f9691a;

        public e(c2 c2Var) {
            this.f9691a = c2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            c9.a("InterstitialHtmlPresenter: Banner became just closeable");
            this.f9691a.setVisibility(0);
        }
    }

    public q3(Context context) {
        b0 b0Var = new b0(context);
        this.f9673a = b0Var;
        c2 c2Var = new c2(context);
        this.f9674b = c2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f9675c = frameLayout;
        c2Var.setContentDescription("Close");
        d9.b(c2Var, "close_button");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388613;
        c2Var.setVisibility(8);
        c2Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 1;
        b0Var.setLayoutParams(layoutParams2);
        frameLayout.addView(b0Var);
        if (c2Var.getParent() == null) {
            frameLayout.addView(c2Var);
        }
        Bitmap bitmapA = c0.a(d9.e(context).b(28));
        if (bitmapA != null) {
            c2Var.a(bitmapA, false);
        }
        i iVar = new i(context);
        this.f9676e = iVar;
        int iA = d9.a(10, context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.setMargins(iA, iA, iA, iA);
        frameLayout.addView(iVar, layoutParams3);
    }

    public static q3 a(Context context) {
        return new q3(context);
    }

    @Override // com.my.target.w3
    public void a() {
        long j10 = this.f9681j;
        if (j10 > 0) {
            a(j10);
        }
        long j11 = this.f9684m;
        if (j11 > 0) {
            b(j11);
        }
    }

    @Override // com.my.target.g4
    public void a(int i10) {
        this.f9673a.b("window.playerDestroy && window.playerDestroy();");
        this.f9675c.removeView(this.f9673a);
        this.f9673a.a(i10);
    }

    public final void a(long j10) {
        e eVar = this.f9677f;
        if (eVar == null) {
            return;
        }
        this.d.removeCallbacks(eVar);
        this.f9680i = System.currentTimeMillis();
        this.d.postDelayed(this.f9677f, j10);
    }

    @Override // com.my.target.b0.a
    public void a(WebView webView) {
        g4.a aVar = this.f9679h;
        if (aVar != null) {
            aVar.a(webView);
        }
    }

    public final void a(com.my.target.b bVar) {
        com.my.target.c adChoices = bVar.getAdChoices();
        if (adChoices == null) {
            this.f9676e.setVisibility(8);
            return;
        }
        this.f9676e.setImageBitmap(adChoices.c().getBitmap());
        this.f9676e.setOnClickListener(new a());
        List<com.my.target.c.a> listA = adChoices.a();
        if (listA == null) {
            return;
        }
        f fVarA = f.a(listA, new b1());
        this.f9685n = fVarA;
        fVarA.a(new b(bVar));
    }

    @Override // com.my.target.g4
    public void a(g4.a aVar) {
        this.f9679h = aVar;
    }

    @Override // com.my.target.g4
    public void a(o3 o3Var, e3 e3Var) {
        this.f9682k = e3Var;
        this.f9673a.setBannerWebViewListener(this);
        String source = e3Var.getSource();
        if (source == null) {
            c("failed to load, null source");
            return;
        }
        this.f9673a.setData(source);
        this.f9673a.setForceMediaPlayback(e3Var.getForceMediaPlayback());
        ImageData closeIcon = e3Var.getCloseIcon();
        if (closeIcon != null) {
            this.f9674b.a(closeIcon.getBitmap(), false);
        }
        this.f9674b.setOnClickListener(new c(this));
        if (e3Var.getAllowCloseDelay() > 0.0f) {
            c9.a("InterstitialHtmlPresenter: Banner will be allowed to close in " + e3Var.getAllowCloseDelay() + " seconds");
            this.f9677f = new e(this.f9674b);
            long allowCloseDelay = (long) (e3Var.getAllowCloseDelay() * 1000.0f);
            this.f9681j = allowCloseDelay;
            a(allowCloseDelay);
        } else {
            c9.a("InterstitialHtmlPresenter: Banner is allowed to close");
            this.f9674b.setVisibility(0);
        }
        float timeToReward = e3Var.getTimeToReward();
        if (timeToReward > 0.0f) {
            this.f9678g = new d(this);
            long j10 = ((long) timeToReward) * 1000;
            this.f9684m = j10;
            b(j10);
        }
        a(e3Var);
        g4.a aVar = this.f9679h;
        if (aVar != null) {
            aVar.a(e3Var, j());
        }
    }

    @Override // com.my.target.b0.a
    public void a(String str) {
        c(str);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    @Override // com.my.target.w3
    public void b() {
        if (this.f9680i > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f9680i;
            if (jCurrentTimeMillis > 0) {
                long j10 = this.f9681j;
                if (jCurrentTimeMillis < j10) {
                    this.f9681j = j10 - jCurrentTimeMillis;
                } else {
                    this.f9681j = 0L;
                }
            } else {
                this.f9681j = 0L;
            }
        }
        if (this.f9683l > 0) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.f9683l;
            if (jCurrentTimeMillis2 > 0) {
                long j11 = this.f9684m;
                if (jCurrentTimeMillis2 < j11) {
                    this.f9684m = j11 - jCurrentTimeMillis2;
                } else {
                    this.f9684m = 0L;
                }
            } else {
                this.f9684m = 0L;
            }
        }
        d dVar = this.f9678g;
        if (dVar != null) {
            this.d.removeCallbacks(dVar);
        }
        e eVar = this.f9677f;
        if (eVar != null) {
            this.d.removeCallbacks(eVar);
        }
    }

    public final void b(long j10) {
        d dVar = this.f9678g;
        if (dVar == null) {
            return;
        }
        this.d.removeCallbacks(dVar);
        this.f9683l = System.currentTimeMillis();
        this.d.postDelayed(this.f9678g, j10);
    }

    @Override // com.my.target.b0.a
    public void b(String str) {
        g4.a aVar = this.f9679h;
        if (aVar != null) {
            aVar.a(this.f9682k, str, j().getContext());
        }
    }

    @Override // com.my.target.b0.a
    @TargetApi(26)
    public void c() {
        g4.a aVar = this.f9679h;
        if (aVar == null) {
            return;
        }
        i4 i4VarE = i4.a("WebView error").e("InterstitialHtml WebView renderer crashed");
        e3 e3Var = this.f9682k;
        i4 i4VarD = i4VarE.d(e3Var == null ? null : e3Var.getSource());
        e3 e3Var2 = this.f9682k;
        aVar.a(i4VarD.c(e3Var2 != null ? e3Var2.getId() : null));
    }

    public final void c(String str) {
        g4.a aVar = this.f9679h;
        if (aVar != null) {
            aVar.onNoAd(str);
        }
    }

    public void d() {
        com.my.target.c adChoices;
        e3 e3Var = this.f9682k;
        if (e3Var == null || (adChoices = e3Var.getAdChoices()) == null) {
            return;
        }
        f fVar = this.f9685n;
        if (fVar == null || !fVar.b()) {
            Context context = j().getContext();
            if (fVar == null) {
                y2.a(adChoices.b(), context);
            } else {
                fVar.a(context);
            }
        }
    }

    @Override // com.my.target.w3
    public void destroy() {
        a(0);
    }

    @Override // com.my.target.w3
    public void e() {
    }

    public g4.a f() {
        return this.f9679h;
    }

    @Override // com.my.target.w3
    public View getCloseButton() {
        return this.f9674b;
    }

    @Override // com.my.target.w3
    public View j() {
        return this.f9675c;
    }
}
