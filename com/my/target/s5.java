package com.my.target;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class s5 implements k.a, b0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r5 f9808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n9 f9809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference<k> f9810c;
    public WeakReference<b0> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f9811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u6 f9812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b0 f9813g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9814h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9815i;

    public interface a {
        void a(r5 r5Var, String str, Context context);
    }

    public s5(r5 r5Var) {
        this.f9808a = r5Var;
    }

    public static s5 a(r5 r5Var) {
        return new s5(r5Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ProgressBar progressBar) {
        a(this.f9813g, progressBar);
    }

    public void a(Context context) {
        k kVarA = k.a(this, context);
        this.f9810c = new WeakReference<>(kVarA);
        try {
            kVarA.show();
        } catch (Throwable th2) {
            th2.printStackTrace();
            c9.b("Unable to start video dialog! Check myTarget MediaAdView, maybe it was created with non-Activity context");
            q();
        }
    }

    @Override // com.my.target.b0.a
    public void a(WebView webView) {
        u6 u6Var = this.f9812f;
        if (u6Var == null) {
            return;
        }
        u6Var.a(webView, new u6.c[0]);
        this.f9812f.c();
    }

    public final void a(b0 b0Var, ProgressBar progressBar) {
        this.f9812f = u6.a(this.f9808a, 1, null, b0Var.getContext());
        this.d = new WeakReference<>(b0Var);
        progressBar.setVisibility(8);
        b0Var.setVisibility(0);
        n9 n9Var = this.f9809b;
        if (n9Var != null) {
            n9Var.h();
        }
        n9 n9VarA = n9.a(this.f9808a.getViewability(), this.f9808a.getStatHolder());
        this.f9809b = n9VarA;
        if (this.f9815i) {
            n9VarA.b(b0Var);
        }
        y8.a(this.f9808a.getStatHolder().b("playbackStarted"), b0Var.getContext());
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void b(k kVar) {
        if (kVar.isShowing()) {
            kVar.dismiss();
        }
    }

    @Override // com.my.target.k.a
    public void a(k kVar, FrameLayout frameLayout) {
        v0 v0Var = new v0(frameLayout.getContext());
        v0Var.setOnCloseListener(new p8.e(5, this, kVar));
        frameLayout.addView(v0Var, -1, -1);
        b0 b0Var = new b0(frameLayout.getContext());
        this.f9813g = b0Var;
        b0Var.setVisibility(8);
        this.f9813g.setBannerWebViewListener(this);
        v0Var.addView(this.f9813g, new FrameLayout.LayoutParams(-1, -1));
        this.f9813g.setData(this.f9808a.getSource());
        View progressBar = new ProgressBar(frameLayout.getContext(), null, android.R.attr.progressBarStyle);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        frameLayout.addView(progressBar, layoutParams);
        frameLayout.postDelayed(new a.b(10, this, progressBar), 555L);
    }

    public void a(a aVar) {
        this.f9811e = aVar;
    }

    @Override // com.my.target.b0.a
    public void a(String str) {
        c9.a("NativeAdContentController: Content JS error - " + str);
    }

    @Override // com.my.target.b0.a
    public void b(String str) {
        k kVar;
        WeakReference<k> weakReference = this.f9810c;
        if (weakReference == null || (kVar = weakReference.get()) == null) {
            return;
        }
        a aVar = this.f9811e;
        if (aVar != null) {
            aVar.a(this.f9808a, str, kVar.getContext());
        }
        this.f9814h = true;
        b(kVar);
    }

    @Override // com.my.target.k.a
    public void b(boolean z10) {
        b0 b0Var;
        if (z10 == this.f9815i) {
            return;
        }
        this.f9815i = z10;
        n9 n9Var = this.f9809b;
        if (n9Var == null) {
            return;
        }
        if (!z10) {
            n9Var.h();
            return;
        }
        WeakReference<b0> weakReference = this.d;
        if (weakReference == null || (b0Var = weakReference.get()) == null) {
            return;
        }
        this.f9809b.b(b0Var);
    }

    @Override // com.my.target.b0.a
    @TargetApi(26)
    public void c() {
    }

    @Override // com.my.target.k.a
    public void q() {
        WeakReference<k> weakReference = this.f9810c;
        if (weakReference != null) {
            k kVar = weakReference.get();
            if (!this.f9814h) {
                y8.a(this.f9808a.getStatHolder().b("closedByUser"), kVar.getContext());
            }
            this.f9810c.clear();
            this.f9810c = null;
        }
        n9 n9Var = this.f9809b;
        if (n9Var != null) {
            n9Var.h();
            this.f9809b = null;
        }
        WeakReference<b0> weakReference2 = this.d;
        if (weakReference2 != null) {
            weakReference2.clear();
            this.d = null;
        }
        u6 u6Var = this.f9812f;
        if (u6Var != null) {
            u6Var.a();
        }
        b0 b0Var = this.f9813g;
        if (b0Var != null) {
            b0Var.a(this.f9812f != null ? 7000 : 0);
        }
    }
}
