package com.iab.omid.library.corpmailru.b;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class b implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static b f8672a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8674c;
    private a d;

    public interface a {
        void a(boolean z10);
    }

    private b() {
    }

    public static b a() {
        return f8672a;
    }

    private void a(boolean z10) {
        if (this.f8674c != z10) {
            this.f8674c = z10;
            if (this.f8673b) {
                e();
                a aVar = this.d;
                if (aVar != null) {
                    aVar.a(!z10);
                }
            }
        }
    }

    private void e() {
        boolean z10 = !this.f8674c;
        Iterator<com.iab.omid.library.corpmailru.adsession.a> it = com.iab.omid.library.corpmailru.b.a.a().b().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(z10);
        }
    }

    public void a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    public void a(a aVar) {
        this.d = aVar;
    }

    public void b() {
        this.f8673b = true;
        this.f8674c = false;
        e();
    }

    public void c() {
        this.f8673b = false;
        this.f8674c = false;
        this.d = null;
    }

    public ActivityManager.RunningAppProcessInfo d() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        a(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        View viewD;
        boolean z10 = d().importance != 100;
        boolean z11 = true;
        for (com.iab.omid.library.corpmailru.adsession.a aVar : com.iab.omid.library.corpmailru.b.a.a().c()) {
            if (aVar.e() && (viewD = aVar.d()) != null && viewD.hasWindowFocus()) {
                z11 = false;
            }
        }
        a(z10 && z11);
    }
}
