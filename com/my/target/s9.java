package com.my.target;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class s9 implements v8, b0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f9844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a1 f9845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u8.a f9846c;
    public v8.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l8 f9847e;

    public s9(Context context) {
        this(new b0(context), new a1(context));
    }

    public s9(b0 b0Var, a1 a1Var) {
        this.f9844a = b0Var;
        this.f9845b = a1Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 1;
        a1Var.addView(b0Var, 0);
        b0Var.setLayoutParams(layoutParams);
        b0Var.setBannerWebViewListener(this);
    }

    public static s9 a(Context context) {
        return new s9(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(String str) {
        f(str);
        this.f9844a.setOnLayoutListener(null);
    }

    @Override // com.my.target.u8
    public void a() {
    }

    @Override // com.my.target.u8
    public void a(int i10) {
        a((v8.a) null);
        a((u8.a) null);
        if (this.f9844a.getParent() != null) {
            ((ViewGroup) this.f9844a.getParent()).removeView(this.f9844a);
        }
        this.f9844a.a(i10);
    }

    @Override // com.my.target.b0.a
    public void a(WebView webView) {
        u8.a aVar = this.f9846c;
        if (aVar != null) {
            aVar.a(webView);
        }
    }

    @Override // com.my.target.u8
    public void a(l8 l8Var) {
        this.f9847e = l8Var;
        String source = l8Var.getSource();
        if (source == null) {
            c("failed to load, null html");
            return;
        }
        if (this.f9844a.getMeasuredHeight() == 0 || this.f9844a.getMeasuredWidth() == 0) {
            this.f9844a.setOnLayoutListener(new u8.c(9, this, source));
        } else {
            f(source);
        }
        v8.a aVar = this.d;
        if (aVar != null) {
            aVar.onLoad();
        }
    }

    @Override // com.my.target.u8
    public void a(u8.a aVar) {
        this.f9846c = aVar;
    }

    @Override // com.my.target.v8
    public void a(v8.a aVar) {
        this.d = aVar;
    }

    @Override // com.my.target.b0.a
    public void a(String str) {
    }

    @Override // com.my.target.u8
    public void a(boolean z10) {
    }

    @Override // com.my.target.u8
    public void b() {
    }

    @Override // com.my.target.b0.a
    public void b(String str) {
        if (this.f9847e != null) {
            d(str);
        }
    }

    @Override // com.my.target.b0.a
    @TargetApi(26)
    public void c() {
        u8.a aVar = this.f9846c;
        if (aVar == null) {
            return;
        }
        i4 i4VarE = i4.a("WebView error").e("WebView renderer crashed");
        l8 l8Var = this.f9847e;
        i4 i4VarD = i4VarE.d(l8Var == null ? null : l8Var.getSource());
        l8 l8Var2 = this.f9847e;
        aVar.a(i4VarD.c(l8Var2 != null ? l8Var2.getId() : null));
    }

    public final void c(String str) {
        v8.a aVar = this.d;
        if (aVar != null) {
            aVar.onNoAd(str);
        }
    }

    public final void d(String str) {
        l8 l8Var;
        u8.a aVar = this.f9846c;
        if (aVar == null || (l8Var = this.f9847e) == null) {
            return;
        }
        aVar.a(l8Var, str);
    }

    @Override // com.my.target.u8
    public void f() {
        l8 l8Var;
        u8.a aVar = this.f9846c;
        if (aVar == null || (l8Var = this.f9847e) == null) {
            return;
        }
        aVar.a(l8Var);
    }

    public final void f(String str) {
        this.f9844a.setData(str);
    }

    @Override // com.my.target.u8
    public a1 getView() {
        return this.f9845b;
    }
}
