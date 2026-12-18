package com.my.target;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.my.target.common.MyTargetActivity;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c3 implements x1, MyTargetActivity.ActivityEngine {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x1.a f8861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8863c;
    public WeakReference<MyTargetActivity> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public x1.b f8865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Context f8866g;

    public c3(x1.a aVar) {
        this.f8861a = aVar;
    }

    public static c3 a(z2 z2Var, o3 o3Var, boolean z10, x1.a aVar) {
        if (z2Var instanceof j3) {
            return k3.a((j3) z2Var, o3Var, z10, aVar);
        }
        if (z2Var instanceof e3) {
            return f3.a((e3) z2Var, o3Var, aVar);
        }
        if (z2Var instanceof g3) {
            return i3.a((g3) z2Var, aVar);
        }
        return null;
    }

    public x1.b a() {
        return this.f8865f;
    }

    @Override // com.my.target.x1
    public void a(Context context) {
        if (this.f8864e) {
            c9.a("InterstitialAdEngine: Unable to open Interstitial Ad twice, please dismiss currently showing ad first");
            return;
        }
        this.f8861a.onStartDisplaying();
        this.f8864e = true;
        MyTargetActivity.activityEngine = this;
        Intent intent = new Intent(context, (Class<?>) MyTargetActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    public void a(Window window) {
        window.setFlags(1024, 1024);
    }

    public void a(b bVar, Context context) {
        y8.a(bVar.getStatHolder().b("closedByUser"), context);
        dismiss();
    }

    public final void a(i4 i4Var) {
        Context context = this.f8866g;
        if (context != null) {
            i4Var.b(context);
        }
    }

    @Override // com.my.target.x1
    public void a(x1.b bVar) {
        this.f8865f = bVar;
    }

    public abstract boolean b();

    @Override // com.my.target.x1
    public String c() {
        return "myTarget";
    }

    @Override // com.my.target.x1
    public float d() {
        return 0.0f;
    }

    @Override // com.my.target.x1
    public void destroy() {
        dismiss();
    }

    @Override // com.my.target.x1
    public void dismiss() {
        this.f8864e = false;
        WeakReference<MyTargetActivity> weakReference = this.d;
        MyTargetActivity myTargetActivity = weakReference == null ? null : weakReference.get();
        if (myTargetActivity != null) {
            myTargetActivity.finish();
        }
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityAttach(MyTargetActivity myTargetActivity) {
        DisplayCutout displayCutout;
        Window window = myTargetActivity.getWindow();
        if (window == null) {
            return;
        }
        int i10 = Build.VERSION.SDK_INT;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(-16777216);
        View decorView = window.getDecorView();
        if (decorView == null) {
            a(window);
            return;
        }
        decorView.setBackgroundColor(-16777216);
        if (i10 < 28) {
            displayCutout = null;
        } else if (i10 >= 29) {
            Display display = decorView.getDisplay();
            if (display == null) {
                a(window);
                return;
            }
            displayCutout = display.getCutout();
        } else {
            WindowInsets rootWindowInsets = decorView.getRootWindowInsets();
            if (rootWindowInsets == null) {
                a(window);
                return;
            }
            displayCutout = rootWindowInsets.getDisplayCutout();
        }
        if (displayCutout == null) {
            a(window);
        }
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public final boolean onActivityBackPressed() {
        return b();
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityCreate(MyTargetActivity myTargetActivity, Intent intent, FrameLayout frameLayout) {
        myTargetActivity.setTheme(android.R.style.Theme.NoTitleBar);
        this.f8866g = myTargetActivity.getApplicationContext();
        this.d = new WeakReference<>(myTargetActivity);
        this.f8861a.onDisplay();
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityDestroy() {
        this.f8864e = false;
        this.d = null;
        this.f8861a.onDismiss();
        this.f8866g = null;
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public boolean onActivityOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityPause() {
        this.f8862b = false;
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityResume() {
        this.f8862b = true;
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityStart() {
    }

    @Override // com.my.target.common.MyTargetActivity.ActivityEngine
    public void onActivityStop() {
    }
}
