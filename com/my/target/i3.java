package com.my.target;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.my.target.common.MyTargetActivity;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class i3 extends c3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g3 f9229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n9 f9230i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public WeakReference<r3> f9231j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public u6 f9232k;

    public class a extends n9.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f9233a;

        public a(View view) {
            this.f9233a = view;
        }

        @Override // com.my.target.n9.a
        public void a() {
            View closeButton;
            super.a();
            if (i3.this.f9232k != null) {
                i3.this.f9232k.a(this.f9233a, new u6.c[0]);
                if (i3.this.f9231j != null && (closeButton = ((r3) i3.this.f9231j.get()).getCloseButton()) != null) {
                    i3.this.f9232k.a(new u6.c(closeButton, 0));
                }
                i3.this.f9232k.c();
            }
        }
    }

    public static class b implements w3.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i3 f9235a;

        public b(i3 i3Var) {
            this.f9235a = i3Var;
        }

        @Override // com.my.target.w3.a
        public void a() {
            this.f9235a.e();
        }

        @Override // com.my.target.w3.a
        public void a(com.my.target.b bVar, Context context) {
            this.f9235a.a(bVar, context);
        }

        @Override // com.my.target.w3.a
        public void a(com.my.target.b bVar, View view) {
            c9.a("InterstitialAdImagineEngine$InterstitialImageListener: Ad shown, banner Id = " + bVar.getId());
            this.f9235a.a(bVar, view);
        }

        @Override // com.my.target.w3.a
        public void a(com.my.target.b bVar, String str, Context context) {
            this.f9235a.b(context);
        }
    }

    public i3(g3 g3Var, x1.a aVar) {
        super(aVar);
        this.f9229h = g3Var;
    }

    public static i3 a(g3 g3Var, x1.a aVar) {
        return new i3(g3Var, aVar);
    }

    public final void a(ViewGroup viewGroup) {
        this.f9232k = u6.a(this.f9229h, 2, null, viewGroup.getContext());
        r3 r3VarA = r3.a(viewGroup.getContext(), new b(this));
        this.f9231j = new WeakReference<>(r3VarA);
        r3VarA.a(this.f9229h);
        viewGroup.addView(r3VarA.j(), new FrameLayout.LayoutParams(-1, -1));
    }

    public void a(com.my.target.b bVar, View view) {
        n9 n9Var = this.f9230i;
        if (n9Var != null) {
            n9Var.h();
        }
        n9 n9VarA = n9.a(this.f9229h.getViewability(), this.f9229h.getStatHolder());
        this.f9230i = n9VarA;
        n9VarA.a(new a(view));
        if (this.f8862b) {
            this.f9230i.b(view);
        }
        c9.a("InterstitialAdImagineEngine: Ad shown, banner Id = " + bVar.getId());
        y8.a(bVar.getStatHolder().b("playbackStarted"), view.getContext());
    }

    public void b(Context context) {
        u0.a().a(this.f9229h, context);
        this.f8861a.onClick();
        dismiss();
    }

    @Override // com.my.target.c3
    public boolean b() {
        return this.f9229h.isAllowBackButton();
    }

    public void e() {
        dismiss();
    }

    @Override // com.my.target.c3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityCreate(MyTargetActivity myTargetActivity, Intent intent, FrameLayout frameLayout) {
        super.onActivityCreate(myTargetActivity, intent, frameLayout);
        a(frameLayout);
    }

    @Override // com.my.target.c3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityDestroy() {
        super.onActivityDestroy();
        n9 n9Var = this.f9230i;
        if (n9Var != null) {
            n9Var.h();
            this.f9230i = null;
        }
        u6 u6Var = this.f9232k;
        if (u6Var != null) {
            u6Var.a();
        }
    }

    @Override // com.my.target.c3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityPause() {
        super.onActivityPause();
        n9 n9Var = this.f9230i;
        if (n9Var != null) {
            n9Var.h();
        }
    }

    @Override // com.my.target.c3, com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityResume() {
        r3 r3Var;
        n9 n9Var;
        super.onActivityResume();
        WeakReference<r3> weakReference = this.f9231j;
        if (weakReference == null || (r3Var = weakReference.get()) == null || (n9Var = this.f9230i) == null) {
            return;
        }
        n9Var.b(r3Var.j());
    }
}
