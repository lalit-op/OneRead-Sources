package wb;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.internal.measurement.zzoy;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(14)
public final class l5 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m5 f18147a;

    public l5(m5 m5Var) {
        this.f18147a = m5Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:40:0x0098  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        w5 w5Var;
        Uri uri;
        String stringExtra;
        String str;
        boolean z10;
        m5 m5Var = this.f18147a;
        try {
            try {
                i3 i3Var = m5Var.f18367a.f18131i;
                l4.g(i3Var);
                i3Var.f18043n.a("onActivityCreated");
                Intent intent = activity.getIntent();
                l4 l4Var = m5Var.f18367a;
                if (intent != null) {
                    zzoy.zzc();
                    Uri data = null;
                    if (l4Var.f18129g.k(null, w2.f18418y0)) {
                        Uri data2 = intent.getData();
                        if (data2 == null || !data2.isHierarchical()) {
                            Bundle extras = intent.getExtras();
                            if (extras != null) {
                                String string = extras.getString("com.android.vending.referral_url");
                                if (!TextUtils.isEmpty(string)) {
                                    data = Uri.parse(string);
                                }
                            }
                        } else {
                            uri = data2;
                        }
                        if (uri != null && uri.isHierarchical()) {
                            l4.e(l4Var.f18134l);
                            stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                            if (!"android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) {
                                str = "gs";
                            } else {
                                str = "auto";
                            }
                            String str2 = str;
                            String queryParameter = uri.getQueryParameter("referrer");
                            if (bundle == null) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            k4 k4Var = l4Var.f18132j;
                            l4.g(k4Var);
                            k4Var.k(new i5(this, z10, uri, str2, queryParameter));
                        }
                    } else {
                        data = intent.getData();
                    }
                    uri = data;
                    if (uri != null) {
                        l4.e(l4Var.f18134l);
                        stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                        if ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra)) {
                            str = "gs";
                        } else {
                            str = "gs";
                        }
                        String str3 = str;
                        String queryParameter2 = uri.getQueryParameter("referrer");
                        if (bundle == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        k4 k4Var2 = l4Var.f18132j;
                        l4.g(k4Var2);
                        k4Var2.k(new i5(this, z10, uri, str3, queryParameter2));
                    }
                }
                w5Var = l4Var.f18137o;
            } catch (RuntimeException e4) {
                i3 i3Var2 = m5Var.f18367a.f18131i;
                l4.g(i3Var2);
                i3Var2.f18035f.b(e4, "Throwable caught in onActivityCreated");
                w5Var = m5Var.f18367a.f18137o;
            }
            l4.f(w5Var);
            w5Var.k(activity, bundle);
        } catch (Throwable th2) {
            w5 w5Var2 = m5Var.f18367a.f18137o;
            l4.f(w5Var2);
            w5Var2.k(activity, bundle);
            throw th2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        w5 w5Var = this.f18147a.f18367a.f18137o;
        l4.f(w5Var);
        synchronized (w5Var.f18448l) {
            if (activity == w5Var.f18443g) {
                w5Var.f18443g = null;
            }
        }
        if (w5Var.f18367a.f18129g.l()) {
            w5Var.f18442f.remove(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        int i10;
        w5 w5Var = this.f18147a.f18367a.f18137o;
        l4.f(w5Var);
        synchronized (w5Var.f18448l) {
            w5Var.f18447k = false;
            i10 = 1;
            w5Var.f18444h = true;
        }
        w5Var.f18367a.f18136n.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (w5Var.f18367a.f18129g.l()) {
            s5 s5VarL = w5Var.l(activity);
            w5Var.d = w5Var.f18440c;
            w5Var.f18440c = null;
            k4 k4Var = w5Var.f18367a.f18132j;
            l4.g(k4Var);
            k4Var.k(new v5(w5Var, s5VarL, jElapsedRealtime));
        } else {
            w5Var.f18440c = null;
            k4 k4Var2 = w5Var.f18367a.f18132j;
            l4.g(k4Var2);
            k4Var2.k(new u5(w5Var, jElapsedRealtime));
        }
        u6 u6Var = this.f18147a.f18367a.f18133k;
        l4.f(u6Var);
        u6Var.f18367a.f18136n.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        k4 k4Var3 = u6Var.f18367a.f18132j;
        l4.g(k4Var3);
        k4Var3.k(new g5(u6Var, jElapsedRealtime2, i10));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        u6 u6Var = this.f18147a.f18367a.f18133k;
        l4.f(u6Var);
        u6Var.f18367a.f18136n.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        k4 k4Var = u6Var.f18367a.f18132j;
        l4.g(k4Var);
        k4Var.k(new q6(u6Var, jElapsedRealtime));
        w5 w5Var = this.f18147a.f18367a.f18137o;
        l4.f(w5Var);
        synchronized (w5Var.f18448l) {
            int i10 = 1;
            w5Var.f18447k = true;
            if (activity != w5Var.f18443g) {
                synchronized (w5Var.f18448l) {
                    w5Var.f18443g = activity;
                    w5Var.f18444h = false;
                }
                if (w5Var.f18367a.f18129g.l()) {
                    w5Var.f18445i = null;
                    k4 k4Var2 = w5Var.f18367a.f18132j;
                    l4.g(k4Var2);
                    k4Var2.k(new ya.n(w5Var, i10));
                }
            }
        }
        if (!w5Var.f18367a.f18129g.l()) {
            w5Var.f18440c = w5Var.f18445i;
            k4 k4Var3 = w5Var.f18367a.f18132j;
            l4.g(k4Var3);
            k4Var3.k(new wa.d3(w5Var, 6));
            return;
        }
        w5Var.m(activity, w5Var.l(activity), false);
        p1 p1VarI = w5Var.f18367a.i();
        p1VarI.f18367a.f18136n.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        k4 k4Var4 = p1VarI.f18367a.f18132j;
        l4.g(k4Var4);
        k4Var4.k(new o0(p1VarI, jElapsedRealtime2));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        s5 s5Var;
        w5 w5Var = this.f18147a.f18367a.f18137o;
        l4.f(w5Var);
        if (!w5Var.f18367a.f18129g.l() || bundle == null || (s5Var = (s5) w5Var.f18442f.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong(FacebookMediationAdapter.KEY_ID, s5Var.f18309c);
        bundle2.putString("name", s5Var.f18307a);
        bundle2.putString("referrer_name", s5Var.f18308b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
