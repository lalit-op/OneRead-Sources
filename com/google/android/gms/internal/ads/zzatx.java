package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.concurrent.GuardedBy;
import va.q;
import wa.u;
import ya.h1;
import ya.y0;

/* JADX INFO: loaded from: classes2.dex */
final class zzatx implements Application.ActivityLifecycleCallbacks {
    private Activity zza;
    private Context zzb;
    private Runnable zzh;
    private long zzj;
    private final Object zzc = new Object();
    private boolean zzd = true;
    private boolean zze = false;

    @GuardedBy("lock")
    private final List zzf = new ArrayList();

    @GuardedBy("lock")
    private final List zzg = new ArrayList();
    private boolean zzi = false;

    private final void zzk(Activity activity) {
        synchronized (this.zzc) {
            if (!activity.getClass().getName().startsWith("com.google.android.gms.ads")) {
                this.zza = activity;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        synchronized (this.zzc) {
            try {
                Activity activity2 = this.zza;
                if (activity2 != null) {
                    if (activity2.equals(activity)) {
                        this.zza = null;
                    }
                    Iterator it = this.zzg.iterator();
                    while (it.hasNext()) {
                        try {
                            if (((zzaum) it.next()).zza()) {
                                it.remove();
                            }
                        } catch (Exception e4) {
                            q.B.f17163g.zzu(e4, "AppActivityTracker.ActivityListener.onActivityDestroyed");
                            zzbza.zzh("", e4);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        zzk(activity);
        synchronized (this.zzc) {
            Iterator it = this.zzg.iterator();
            while (it.hasNext()) {
                try {
                    ((zzaum) it.next()).zzb();
                } catch (Exception e4) {
                    q.B.f17163g.zzu(e4, "AppActivityTracker.ActivityListener.onActivityPaused");
                    zzbza.zzh("", e4);
                }
            }
        }
        this.zze = true;
        Runnable runnable = this.zzh;
        if (runnable != null) {
            h1.f19160i.removeCallbacks(runnable);
        }
        y0 y0Var = h1.f19160i;
        zzatw zzatwVar = new zzatw(this);
        this.zzh = zzatwVar;
        y0Var.postDelayed(zzatwVar, this.zzj);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        zzk(activity);
        this.zze = false;
        boolean z10 = !this.zzd;
        this.zzd = true;
        Runnable runnable = this.zzh;
        if (runnable != null) {
            h1.f19160i.removeCallbacks(runnable);
        }
        synchronized (this.zzc) {
            Iterator it = this.zzg.iterator();
            while (it.hasNext()) {
                try {
                    ((zzaum) it.next()).zzc();
                } catch (Exception e4) {
                    q.B.f17163g.zzu(e4, "AppActivityTracker.ActivityListener.onActivityResumed");
                    zzbza.zzh("", e4);
                }
            }
            if (z10) {
                Iterator it2 = this.zzf.iterator();
                while (it2.hasNext()) {
                    try {
                        ((zzaty) it2.next()).zza(true);
                    } catch (Exception e10) {
                        zzbza.zzh("", e10);
                    }
                }
            } else {
                zzbza.zze("App is still foreground.");
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        zzk(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    public final Activity zza() {
        return this.zza;
    }

    public final Context zzb() {
        return this.zzb;
    }

    public final void zzf(zzaty zzatyVar) {
        synchronized (this.zzc) {
            this.zzf.add(zzatyVar);
        }
    }

    public final void zzg(Application application, Context context) {
        if (this.zzi) {
            return;
        }
        application.registerActivityLifecycleCallbacks(this);
        if (context instanceof Activity) {
            zzk((Activity) context);
        }
        this.zzb = application;
        this.zzj = ((Long) u.d.f17802c.zzb(zzbar.zzaM)).longValue();
        this.zzi = true;
    }

    public final void zzh(zzaty zzatyVar) {
        synchronized (this.zzc) {
            this.zzf.remove(zzatyVar);
        }
    }
}
