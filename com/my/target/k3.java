package com.my.target;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.my.target.ads.Reward;
import com.my.target.common.MyTargetActivity;
import com.my.target.common.models.VideoData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class k3 extends c3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o3 f9329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<a7> f9330i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f9331j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public u6 f9332k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public j3 f9333l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public WeakReference<w3> f9334m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public n9 f9335n;

    public class a extends n9.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f9336a;

        public a(View view) {
            this.f9336a = view;
        }

        @Override // com.my.target.n9.a
        public void a() {
            View closeButton;
            super.a();
            u6 u6Var = k3.this.f9332k;
            if (u6Var == null || u6Var.b()) {
                return;
            }
            k3.this.f9332k.a(this.f9336a, new u6.c[0]);
            w3 w3VarE = k3.this.e();
            if (w3VarE != null && (closeButton = w3VarE.getCloseButton()) != null) {
                k3.this.f9332k.a(new u6.c(closeButton, 0));
            }
            k3.this.f9332k.c();
        }
    }

    public static class b implements a4.c, g4.a, b4.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k3 f9338a;

        public b(k3 k3Var) {
            this.f9338a = k3Var;
        }

        @Override // com.my.target.w3.a
        public void a() {
            this.f9338a.f();
        }

        @Override // com.my.target.a4.c, com.my.target.b4.b
        public void a(Context context) {
            this.f9338a.b(context);
        }

        @Override // com.my.target.g4.a
        public void a(WebView webView) {
            this.f9338a.a(webView);
        }

        @Override // com.my.target.g4.a
        public void a(com.my.target.b bVar, float f10, float f11, Context context) {
            this.f9338a.a(f10, f11, context);
        }

        @Override // com.my.target.w3.a
        public void a(com.my.target.b bVar, Context context) {
            this.f9338a.a(bVar, context);
        }

        @Override // com.my.target.w3.a
        public void a(com.my.target.b bVar, View view) {
            this.f9338a.a(bVar, view);
        }

        @Override // com.my.target.w3.a
        public void a(com.my.target.b bVar, String str, Context context) {
            if (bVar != null) {
                this.f9338a.a(bVar, str, context);
            }
        }

        @Override // com.my.target.g4.a
        public void a(i4 i4Var) {
            if (i4Var != null) {
                this.f9338a.a(i4Var);
            }
            a();
        }

        @Override // com.my.target.g4.a
        public void b(Context context) {
        }

        @Override // com.my.target.g4.a
        public void b(com.my.target.b bVar, String str, Context context) {
            this.f9338a.b(bVar, str, context);
        }

        @Override // com.my.target.g4.a
        public void onNoAd(String str) {
        }
    }

    public k3(j3 j3Var, o3 o3Var, boolean z10, x1.a aVar) {
        super(aVar);
        this.f9333l = j3Var;
        this.f9329h = o3Var;
        this.f9331j = z10;
        ArrayList<a7> arrayList = new ArrayList<>();
        this.f9330i = arrayList;
        arrayList.addAll(j3Var.getStatHolder().c());
    }

    public static k3 a(j3 j3Var, o3 o3Var, boolean z10, x1.a aVar) {
        return new k3(j3Var, o3Var, z10, aVar);
    }

    public void a(float f10, float f11, Context context) {
        if (this.f9330i.isEmpty()) {
            return;
        }
        float f12 = f11 - f10;
        ArrayList arrayList = new ArrayList();
        Iterator<a7> it = this.f9330i.iterator();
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

    public void a(WebView webView) {
        u6 u6Var = this.f9332k;
        if (u6Var == null || !u6Var.b()) {
            return;
        }
        this.f9332k.a(webView, new u6.c[0]);
        w3 w3VarE = e();
        if (w3VarE == null) {
            return;
        }
        View closeButton = w3VarE.getCloseButton();
        if (closeButton != null) {
            this.f9332k.a(new u6.c(closeButton, 0));
        }
        this.f9332k.c();
    }

    public void a(com.my.target.b bVar, View view) {
        n9 n9Var = this.f9335n;
        if (n9Var != null) {
            n9Var.h();
        }
        n9 n9VarA = n9.a(bVar.getViewability(), bVar.getStatHolder());
        this.f9335n = n9VarA;
        n9VarA.a(new a(view));
        if (this.f8862b) {
            this.f9335n.b(view);
        }
        c9.a("InterstitialAdPromoEngine: Ad shown, banner Id = " + bVar.getId());
        y8.a(bVar.getStatHolder().b("playbackStarted"), view.getContext());
    }

    public void a(com.my.target.b bVar, String str, Context context) {
        if (e() == null) {
            return;
        }
        u0 u0VarA = u0.a();
        if (TextUtils.isEmpty(str)) {
            u0VarA.a(bVar, context);
        } else {
            u0VarA.a(bVar, str, context);
        }
        boolean z10 = bVar instanceof b3;
        if (z10) {
            y8.a(this.f9333l.getStatHolder().b("click"), context);
        }
        this.f8861a.onClick();
        if ((z10 || (bVar instanceof j3)) && this.f9333l.isCloseOnClick()) {
            dismiss();
        }
    }

    public final void a(g3 g3Var, ViewGroup viewGroup) {
        u6 u6Var = this.f9332k;
        if (u6Var != null) {
            u6Var.a();
        }
        this.f9332k = u6.a(g3Var, 2, null, viewGroup.getContext());
        r3 r3VarA = r3.a(viewGroup.getContext(), new b(this));
        this.f9334m = new WeakReference<>(r3VarA);
        r3VarA.a(g3Var);
        viewGroup.addView(r3VarA.j(), new FrameLayout.LayoutParams(-1, -1));
    }

    public final void a(j3 j3Var, ViewGroup viewGroup) {
        w3 w3VarA;
        u6 u6Var = this.f9332k;
        if (u6Var != null) {
            u6Var.a();
        }
        k4<VideoData> videoBanner = j3Var.getVideoBanner();
        this.f9332k = u6.a(j3Var, videoBanner != null ? 3 : 2, videoBanner, viewGroup.getContext());
        if (j3Var.getStyle() != 2) {
            i7 i7VarA = i7.a(this.f9332k, viewGroup.getContext());
            i7VarA.a(this.f9331j);
            w3VarA = a4.a(i7VarA, j3Var, new b(this), viewGroup.getContext());
        } else {
            j7 j7VarA = j7.a(j3Var.getPromoStyleSettings(), this.f9332k, viewGroup.getContext());
            j7VarA.a(this.f9331j);
            b4 b4VarA = b4.a(j7VarA, j3Var, new b(this));
            b4VarA.u();
            w3VarA = b4VarA;
        }
        this.f9334m = new WeakReference<>(w3VarA);
        viewGroup.addView(w3VarA.j(), new FrameLayout.LayoutParams(-1, -1));
        this.f9333l = j3Var;
    }

    public final void a(z2 z2Var, ViewGroup viewGroup) {
        w3 w3VarE = e();
        if (w3VarE != null) {
            w3VarE.destroy();
        }
        if (z2Var instanceof e3) {
            viewGroup.removeAllViews();
            b(z2Var, viewGroup);
        } else if (z2Var instanceof g3) {
            viewGroup.removeAllViews();
            a((g3) z2Var, viewGroup);
        } else if (z2Var instanceof j3) {
            viewGroup.removeAllViews();
            a((j3) z2Var, viewGroup);
        }
    }

    public void b(Context context) {
        this.f8861a.onVideoCompleted();
        if (!this.f8863c) {
            this.f8863c = true;
            y8.a(this.f9333l.getStatHolder().b("reward"), context);
            x1.b bVarA = a();
            if (bVarA != null) {
                bVarA.onReward(Reward.getDefault());
            }
        }
        z2 endCard = this.f9333l.getEndCard();
        w3 w3VarE = e();
        ViewParent parent = w3VarE != null ? w3VarE.j().getParent() : null;
        if (endCard == null || !(parent instanceof ViewGroup)) {
            return;
        }
        a(endCard, (ViewGroup) parent);
    }

    public void b(com.my.target.b bVar, String str, Context context) {
        y8.a(bVar.getStatHolder().b(str), context);
    }

    public final void b(z2 z2Var, ViewGroup viewGroup) {
        u6 u6Var = this.f9332k;
        if (u6Var != null) {
            u6Var.a();
        }
        this.f9332k = u6.a(z2Var, 2, null, viewGroup.getContext());
        g4 g4VarA = "mraid".equals(z2Var.getType()) ? v3.a(viewGroup.getContext()) : q3.a(viewGroup.getContext());
        this.f9334m = new WeakReference<>(g4VarA);
        g4VarA.a(new b(this));
        g4VarA.a(this.f9329h, (e3) z2Var);
        viewGroup.addView(g4VarA.j(), new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.my.target.c3
    public boolean b() {
        return this.f9333l.isAllowBackButton();
    }

    public w3 e() {
        WeakReference<w3> weakReference = this.f9334m;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public void f() {
        dismiss();
    }

    @Override // com.my.target.c3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityCreate(MyTargetActivity myTargetActivity, Intent intent, FrameLayout frameLayout) {
        super.onActivityCreate(myTargetActivity, intent, frameLayout);
        a(this.f9333l, (ViewGroup) frameLayout);
    }

    @Override // com.my.target.c3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityDestroy() {
        super.onActivityDestroy();
        WeakReference<w3> weakReference = this.f9334m;
        if (weakReference != null) {
            w3 w3Var = weakReference.get();
            if (w3Var != null) {
                View viewJ = w3Var.j();
                ViewParent parent = viewJ.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(viewJ);
                }
                w3Var.destroy();
            }
            this.f9334m.clear();
            this.f9334m = null;
        }
        n9 n9Var = this.f9335n;
        if (n9Var != null) {
            n9Var.h();
            this.f9335n = null;
        }
        u6 u6Var = this.f9332k;
        if (u6Var != null) {
            u6Var.a();
        }
    }

    @Override // com.my.target.c3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityPause() {
        super.onActivityPause();
        w3 w3VarE = e();
        if (w3VarE != null) {
            w3VarE.b();
        }
        n9 n9Var = this.f9335n;
        if (n9Var != null) {
            n9Var.h();
        }
    }

    @Override // com.my.target.c3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityResume() {
        super.onActivityResume();
        w3 w3VarE = e();
        if (w3VarE != null) {
            w3VarE.a();
            n9 n9Var = this.f9335n;
            if (n9Var != null) {
                n9Var.b(w3VarE.j());
            }
        }
    }

    @Override // com.my.target.c3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityStop() {
        super.onActivityStop();
        w3 w3VarE = e();
        if (w3VarE != null) {
            w3VarE.e();
        }
    }
}
