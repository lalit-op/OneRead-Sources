package com.my.target;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.Window;
import android.widget.FrameLayout;
import com.my.target.common.MyTargetActivity;
import com.my.target.common.NavigationType;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WeakHashMap<com.my.target.b, Boolean> f9910a = new WeakHashMap<>();

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.my.target.b f9911a;

        public a(com.my.target.b bVar) {
            this.f9911a = bVar;
        }

        public static a a(com.my.target.b bVar) {
            return new b(bVar);
        }

        public static a a(String str, com.my.target.b bVar) {
            return e9.d(str) ? new c(str, bVar) : new d(str, bVar);
        }

        public abstract boolean a(Context context);
    }

    public static final class b extends a {
        public b(com.my.target.b bVar) {
            super(bVar);
        }

        @Override // com.my.target.u0.a
        public boolean a(Context context) {
            String bundleId;
            Intent launchIntentForPackage;
            if (!NavigationType.STORE.equals(this.f9911a.getNavigationType())) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 30 || this.f9911a.isAppInWhiteList()) {
                bundleId = this.f9911a.getBundleId();
                if (bundleId == null || (launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(bundleId)) == null) {
                    return false;
                }
            } else {
                bundleId = null;
                launchIntentForPackage = null;
            }
            if (a(bundleId, this.f9911a.getDeeplink(), context)) {
                y8.a(this.f9911a.getStatHolder().b("deeplinkClick"), context);
                return true;
            }
            if (!b(bundleId, this.f9911a.getUrlscheme(), context) && !a(launchIntentForPackage, context)) {
                return false;
            }
            y8.a(this.f9911a.getStatHolder().b("click"), context);
            String trackingLink = this.f9911a.getTrackingLink();
            if (trackingLink != null && !e9.d(trackingLink)) {
                e9.g(trackingLink).b(context);
            }
            return true;
        }

        public final boolean a(Intent intent, Context context) {
            if (intent == null) {
                return false;
            }
            return y2.a(intent, context);
        }

        public final boolean a(String str, String str2, Context context) {
            if (str2 == null) {
                return false;
            }
            return c(str, str2, context);
        }

        public final boolean b(String str, String str2, Context context) {
            if (str2 == null) {
                return false;
            }
            return c(str, str2, context);
        }

        public final boolean c(String str, String str2, Context context) {
            return str == null ? y2.a(str2, context) : y2.a(str2, str, context);
        }
    }

    public static final class c extends d {
        public c(String str, com.my.target.b bVar) {
            super(str, bVar);
        }

        @Override // com.my.target.u0.d, com.my.target.u0.a
        public boolean a(Context context) {
            if (d(this.f9912b, context)) {
                return true;
            }
            return super.a(context);
        }

        public final boolean d(String str, Context context) {
            return y2.a(str, context);
        }
    }

    public static class d extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f9912b;

        public d(String str, com.my.target.b bVar) {
            super(bVar);
            this.f9912b = str;
        }

        @Override // com.my.target.u0.a
        public boolean a(Context context) {
            if (b(context)) {
                return true;
            }
            if (this.f9911a.isOpenInBrowser()) {
                return b(this.f9912b, context);
            }
            int i10 = Build.VERSION.SDK_INT;
            if (a(this.f9912b, context)) {
                return true;
            }
            return (NavigationType.STORE.equals(this.f9911a.getNavigationType()) || (i10 >= 28 && !e9.c(this.f9912b))) ? b(this.f9912b, context) : c(this.f9912b, context);
        }

        @TargetApi(18)
        public final boolean a(String str, Context context) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            return y2.a(str, "com.android.chrome", bundle, context);
        }

        public final boolean b(Context context) {
            if (!context.getPackageName().equals("ru.mail.browser")) {
                return false;
            }
            Bundle bundle = new Bundle();
            bundle.putString("com.android.browser.application_id", "ru.mail.browser");
            return y2.a(this.f9912b, "ru.mail.browser", bundle, context);
        }

        public final boolean b(String str, Context context) {
            return y2.a(str, context);
        }

        public final boolean c(String str, Context context) {
            e.a(str).a(context);
            return true;
        }
    }

    public static final class e implements MyTargetActivity.ActivityEngine {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public r9 f9914b;

        public e(String str) {
            this.f9913a = str;
        }

        public static e a(String str) {
            return new e(str);
        }

        public void a(Context context) {
            MyTargetActivity.activityEngine = this;
            Intent intent = new Intent(context, (Class<?>) MyTargetActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityAttach(MyTargetActivity myTargetActivity) {
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public boolean onActivityBackPressed() {
            r9 r9Var = this.f9914b;
            if (r9Var == null || !r9Var.a()) {
                return true;
            }
            this.f9914b.c();
            return false;
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityCreate(MyTargetActivity myTargetActivity, Intent intent, FrameLayout frameLayout) {
            myTargetActivity.setTheme(android.R.style.Theme.Light.NoTitleBar);
            Window window = myTargetActivity.getWindow();
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(-12232092);
            try {
                r9 r9Var = new r9(myTargetActivity);
                this.f9914b = r9Var;
                frameLayout.addView(r9Var);
                this.f9914b.d();
                this.f9914b.setUrl(this.f9913a);
                this.f9914b.setListener(new alldocumentreader.office.viewer.filereader.pages.d(myTargetActivity, 13));
            } catch (Throwable th2) {
                c9.b("ClickHandler: Error - " + th2.getMessage());
                myTargetActivity.finish();
            }
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityDestroy() {
            r9 r9Var = this.f9914b;
            if (r9Var == null) {
                return;
            }
            r9Var.b();
            this.f9914b = null;
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public boolean onActivityOptionsItemSelected(MenuItem menuItem) {
            return false;
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityPause() {
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityResume() {
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityStart() {
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityStop() {
        }
    }

    public static u0 a() {
        return new u0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.my.target.b bVar, Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            a(str, bVar, context);
        }
        f9910a.remove(bVar);
    }

    public void a(com.my.target.b bVar, Context context) {
        a(bVar, bVar.getTrackingLink(), context);
    }

    public void a(com.my.target.b bVar, String str, Context context) {
        if (f9910a.containsKey(bVar) || a.a(bVar).a(context)) {
            return;
        }
        if (str != null) {
            b(str, bVar, context);
        }
        y8.a(bVar.getStatHolder().b("click"), context);
    }

    public final void a(String str, com.my.target.b bVar, Context context) {
        a.a(str, bVar).a(context);
    }

    public final void b(String str, com.my.target.b bVar, Context context) {
        if (bVar.isDirectLink() || e9.d(str)) {
            a(str, bVar, context);
        } else {
            f9910a.put(bVar, Boolean.TRUE);
            e9.g(str).a(new u8.g(3, this, bVar, context)).b(context);
        }
    }
}
