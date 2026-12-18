package com.my.target;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.my.target.ads.Reward;
import com.my.target.common.MyTargetActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class f3 extends c3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e3 f9082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o3 f9083i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<a7> f9084j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public WeakReference<g4> f9085k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public n9 f9086l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public u6 f9087m;

    public static class a implements g4.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f3 f9088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e3 f9089b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final x1.a f9090c;

        public a(f3 f3Var, e3 e3Var, x1.a aVar) {
            this.f9088a = f3Var;
            this.f9089b = e3Var;
            this.f9090c = aVar;
        }

        @Override // com.my.target.w3.a
        public void a() {
            this.f9088a.dismiss();
        }

        @Override // com.my.target.g4.a
        public void a(WebView webView) {
            this.f9088a.a(webView);
        }

        @Override // com.my.target.g4.a
        public void a(b bVar, float f10, float f11, Context context) {
            this.f9088a.a(f10, f11, context);
        }

        @Override // com.my.target.w3.a
        public void a(b bVar, Context context) {
            this.f9088a.a(bVar, context);
        }

        @Override // com.my.target.w3.a
        public void a(b bVar, View view) {
            c9.a("InterstitialAdHtmlEngine$InterstitialWebViewPresenterListener: Ad shown, banner Id = " + this.f9089b.getId());
            this.f9088a.a(bVar, view);
        }

        @Override // com.my.target.w3.a
        public void a(b bVar, String str, Context context) {
            u0 u0VarA = u0.a();
            if (TextUtils.isEmpty(str)) {
                u0VarA.a(this.f9089b, context);
            } else {
                u0VarA.a(this.f9089b, str, context);
            }
            this.f9090c.onClick();
        }

        @Override // com.my.target.g4.a
        public void a(i4 i4Var) {
            if (i4Var != null) {
                this.f9088a.a(i4Var);
            }
            a();
        }

        @Override // com.my.target.g4.a
        public void b(Context context) {
            this.f9088a.b(context);
        }

        @Override // com.my.target.g4.a
        public void b(b bVar, String str, Context context) {
            this.f9088a.a(bVar, str, context);
        }

        @Override // com.my.target.g4.a
        public void onNoAd(String str) {
            this.f9088a.dismiss();
        }
    }

    public f3(e3 e3Var, o3 o3Var, x1.a aVar) {
        super(aVar);
        this.f9082h = e3Var;
        this.f9083i = o3Var;
        ArrayList<a7> arrayList = new ArrayList<>();
        this.f9084j = arrayList;
        arrayList.addAll(e3Var.getStatHolder().c());
    }

    public static f3 a(e3 e3Var, o3 o3Var, x1.a aVar) {
        return new f3(e3Var, o3Var, aVar);
    }

    public void a(float f10, float f11, Context context) {
        if (this.f9084j.isEmpty()) {
            return;
        }
        float f12 = f11 - f10;
        ArrayList arrayList = new ArrayList();
        Iterator<a7> it = this.f9084j.iterator();
        while (it.hasNext()) {
            a7 next = it.next();
            float fE = next.e();
            if (fE < 0.0f && next.d() >= 0.0f) {
                fE = (f11 / 100.0f) * next.d();
            }
            if (fE >= 0.0f && fE <= f12) {
                arrayList.add(next);
                it.remove();
            }
        }
        y8.a(arrayList, context);
    }

    public final void a(ViewGroup viewGroup) {
        this.f9087m = u6.a(this.f9082h, 1, null, viewGroup.getContext());
        g4 g4VarA = "mraid".equals(this.f9082h.getType()) ? v3.a(viewGroup.getContext()) : q3.a(viewGroup.getContext());
        this.f9085k = new WeakReference<>(g4VarA);
        g4VarA.a(new a(this, this.f9082h, this.f8861a));
        g4VarA.a(this.f9083i, this.f9082h);
        viewGroup.addView(g4VarA.j(), new FrameLayout.LayoutParams(-1, -1));
    }

    public void a(WebView webView) {
        g4 g4VarE;
        if (this.f9087m == null || (g4VarE = e()) == null) {
            return;
        }
        this.f9087m.a(webView, new u6.c[0]);
        View closeButton = g4VarE.getCloseButton();
        if (closeButton != null) {
            this.f9087m.a(new u6.c(closeButton, 0));
        }
        this.f9087m.c();
    }

    public void a(b bVar, View view) {
        n9 n9Var = this.f9086l;
        if (n9Var != null) {
            n9Var.h();
        }
        n9 n9VarA = n9.a(this.f9082h.getViewability(), this.f9082h.getStatHolder());
        this.f9086l = n9VarA;
        if (this.f8862b) {
            n9VarA.b(view);
        }
        c9.a("InterstitialAdHtmlEngine: Ad shown, banner Id = " + bVar.getId());
        y8.a(bVar.getStatHolder().b("playbackStarted"), view.getContext());
    }

    public void a(b bVar, String str, Context context) {
        y8.a(bVar.getStatHolder().b(str), context);
    }

    public void b(Context context) {
        if (this.f8863c) {
            return;
        }
        this.f8863c = true;
        this.f8861a.onVideoCompleted();
        y8.a(this.f9082h.getStatHolder().b("reward"), context);
        x1.b bVarA = a();
        if (bVarA != null) {
            bVarA.onReward(Reward.getDefault());
        }
    }

    @Override // com.my.target.c3
    public boolean b() {
        return this.f9082h.isAllowBackButton();
    }

    public g4 e() {
        WeakReference<g4> weakReference = this.f9085k;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.my.target.c3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityCreate(MyTargetActivity myTargetActivity, Intent intent, FrameLayout frameLayout) {
        super.onActivityCreate(myTargetActivity, intent, frameLayout);
        a(frameLayout);
    }

    @Override // com.my.target.c3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityDestroy() {
        g4 g4Var;
        super.onActivityDestroy();
        n9 n9Var = this.f9086l;
        if (n9Var != null) {
            n9Var.h();
            this.f9086l = null;
        }
        u6 u6Var = this.f9087m;
        if (u6Var != null) {
            u6Var.a();
        }
        WeakReference<g4> weakReference = this.f9085k;
        if (weakReference != null && (g4Var = weakReference.get()) != null) {
            g4Var.a(this.f9087m != null ? 7000 : 0);
        }
        this.f9085k = null;
    }

    @Override // com.my.target.c3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityPause() {
        g4 g4Var;
        super.onActivityPause();
        WeakReference<g4> weakReference = this.f9085k;
        if (weakReference != null && (g4Var = weakReference.get()) != null) {
            g4Var.b();
        }
        n9 n9Var = this.f9086l;
        if (n9Var != null) {
            n9Var.h();
        }
    }

    @Override // com.my.target.c3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityResume() {
        g4 g4Var;
        super.onActivityResume();
        WeakReference<g4> weakReference = this.f9085k;
        if (weakReference == null || (g4Var = weakReference.get()) == null) {
            return;
        }
        g4Var.a();
        n9 n9Var = this.f9086l;
        if (n9Var != null) {
            n9Var.b(g4Var.j());
        }
    }
}
