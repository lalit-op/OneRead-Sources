package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import va.q;
import wa.u;
import ya.h1;
import ya.m0;
import ya.u0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzatg implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {
    private static final long zzc = ((Long) u.d.f17802c.zzb(zzbar.zzbf)).longValue();
    BroadcastReceiver zza;
    final WeakReference zzb;
    private final Context zzd;
    private Application zze;
    private final WindowManager zzf;
    private final PowerManager zzg;
    private final KeyguardManager zzh;
    private WeakReference zzi;
    private zzats zzj;
    private final m0 zzk = new m0(zzc);
    private boolean zzl = false;
    private int zzm = -1;
    private final HashSet zzn = new HashSet();
    private final DisplayMetrics zzo;
    private final Rect zzp;

    public zzatg(Context context, View view) {
        Context applicationContext = context.getApplicationContext();
        this.zzd = applicationContext;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        this.zzf = windowManager;
        this.zzg = (PowerManager) applicationContext.getSystemService("power");
        this.zzh = (KeyguardManager) context.getSystemService("keyguard");
        if (applicationContext instanceof Application) {
            Application application = (Application) applicationContext;
            this.zze = application;
            this.zzj = new zzats(application, this);
        }
        this.zzo = context.getResources().getDisplayMetrics();
        Rect rect = new Rect();
        this.zzp = rect;
        rect.right = windowManager.getDefaultDisplay().getWidth();
        rect.bottom = windowManager.getDefaultDisplay().getHeight();
        WeakReference weakReference = this.zzb;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view2.removeOnAttachStateChangeListener(this);
            zzm(view2);
        }
        this.zzb = new WeakReference(view);
        if (view != null) {
            if (view.isAttachedToWindow()) {
                zzl(view);
            }
            view.addOnAttachStateChangeListener(this);
        }
    }

    private final int zzh(int i10) {
        return (int) (i10 / this.zzo.density);
    }

    private final void zzi(Activity activity, int i10) {
        Window window;
        if (this.zzb == null || (window = activity.getWindow()) == null) {
            return;
        }
        View viewPeekDecorView = window.peekDecorView();
        View view = (View) this.zzb.get();
        if (view == null || viewPeekDecorView == null || view.getRootView() != viewPeekDecorView.getRootView()) {
            return;
        }
        this.zzm = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r27v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r28v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v6 */
    public final void zzj(int i10) {
        WeakReference weakReference;
        View view;
        boolean z10;
        boolean z11;
        ?? EmptyList;
        ?? r3;
        boolean z12;
        if (this.zzn.isEmpty() || (weakReference = this.zzb) == null) {
            return;
        }
        View view2 = (View) weakReference.get();
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        Rect rect4 = new Rect();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        if (view2 != null) {
            boolean globalVisibleRect = view2.getGlobalVisibleRect(rect2);
            boolean localVisibleRect = view2.getLocalVisibleRect(rect3);
            view2.getHitRect(rect4);
            try {
                view2.getLocationOnScreen(iArr);
                view2.getLocationInWindow(iArr2);
            } catch (Exception e4) {
                zzbza.zzh("Failure getting view location.", e4);
            }
            int i11 = iArr[0];
            rect.left = i11;
            rect.top = iArr[1];
            rect.right = view2.getWidth() + i11;
            rect.bottom = view2.getHeight() + rect.top;
            view = view2;
            z11 = globalVisibleRect;
            z10 = localVisibleRect;
        } else {
            view = null;
            z10 = false;
            z11 = false;
        }
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzbi)).booleanValue() || view == null) {
            EmptyList = Collections.emptyList();
        } else {
            try {
                EmptyList = new ArrayList();
                for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                    View view3 = (View) parent;
                    Rect rect5 = new Rect();
                    if (view3.isScrollContainer() && view3.getGlobalVisibleRect(rect5)) {
                        EmptyList.add(zza(rect5));
                    }
                }
            } catch (Exception e10) {
                q.B.f17163g.zzu(e10, "PositionWatcher.getParentScrollViewRects");
                EmptyList = Collections.emptyList();
            }
        }
        ?? r28 = EmptyList;
        int windowVisibility = view != null ? view.getWindowVisibility() : 8;
        int i12 = this.zzm;
        if (i12 != -1) {
            windowVisibility = i12;
        }
        q qVar = q.B;
        h1 h1Var = qVar.f17160c;
        long jE = h1.E(view);
        zzbaj zzbajVar = zzbar.zziV;
        u uVar = u.d;
        boolean zBooleanValue = ((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue();
        zzbap zzbapVar = uVar.f17802c;
        if (!zBooleanValue ? !(view2 != null && h1.m(view, this.zzg, this.zzh) && z11 && z10 && windowVisibility == 0) : !(view2 != null && h1.m(view, this.zzg, this.zzh) && z11 && z10 && jE >= ((Integer) zzbapVar.zzb(zzbar.zziY)).intValue() && windowVisibility == 0)) {
            r3 = 0;
        } else {
            r3 = 1;
            windowVisibility = 0;
        }
        if (((Boolean) zzbapVar.zzb(zzbar.zzja)).booleanValue()) {
            int i13 = true != h1.m(view, this.zzg, this.zzh) ? 0 : 64;
            int i14 = true != z11 ? 0 : 8;
            h1.e(view, (jE >= ((long) ((Integer) zzbapVar.zzb(zzbar.zziY)).intValue()) ? 32 : 0) | i13 | i14 | (true != z10 ? 0 : 16) | (windowVisibility == 0 ? 128 : 0) | r3);
        }
        if (i10 == 1 && !this.zzk.a() && r3 == this.zzl) {
            return;
        }
        if (r3 != 0 || this.zzl) {
            z12 = true;
        } else {
            z12 = true;
            if (i10 == 1) {
                return;
            }
        }
        qVar.f17166j.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zIsScreenOn = this.zzg.isScreenOn();
        if (view == null || !view.isAttachedToWindow()) {
            z12 = false;
        }
        zzate zzateVar = new zzate(jElapsedRealtime, zIsScreenOn, z12, view != null ? view.getWindowVisibility() : 8, zza(this.zzp), zza(rect), zza(rect2), z11, zza(rect3), z10, jE, zza(rect4), this.zzo.density, r3, r28);
        Iterator it = this.zzn.iterator();
        while (it.hasNext()) {
            ((zzatf) it.next()).zzc(zzateVar);
        }
        this.zzl = r3;
    }

    private final void zzk() {
        h1.f19160i.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzatc
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzd();
            }
        });
    }

    private final void zzl(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.zzi = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.zza == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            zzatd zzatdVar = new zzatd(this);
            this.zza = zzatdVar;
            u0 u0Var = q.B.f17179y;
            Context context = this.zzd;
            synchronized (u0Var) {
                if (u0Var.d) {
                    u0Var.f19227b.put(zzatdVar, intentFilter);
                } else {
                    zzbar.zzc(context);
                    if (!((Boolean) u.d.f17802c.zzb(zzbar.zzjn)).booleanValue() || Build.VERSION.SDK_INT < 33) {
                        context.registerReceiver(zzatdVar, intentFilter);
                    } else {
                        context.registerReceiver(zzatdVar, intentFilter, 4);
                    }
                }
            }
        }
        Application application = this.zze;
        if (application != null) {
            try {
                application.registerActivityLifecycleCallbacks(this.zzj);
            } catch (Exception e4) {
                zzbza.zzh("Error registering activity lifecycle callbacks.", e4);
            }
        }
    }

    private final void zzm(View view) {
        try {
            WeakReference weakReference = this.zzi;
            if (weakReference != null) {
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) weakReference.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this);
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                this.zzi = null;
            }
        } catch (Exception e4) {
            zzbza.zzh("Error while unregistering listeners from the last ViewTreeObserver.", e4);
        }
        try {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnScrollChangedListener(this);
                viewTreeObserver2.removeGlobalOnLayoutListener(this);
            }
        } catch (Exception e10) {
            zzbza.zzh("Error while unregistering listeners from the ViewTreeObserver.", e10);
        }
        BroadcastReceiver broadcastReceiver = this.zza;
        if (broadcastReceiver != null) {
            try {
                q.B.f17179y.b(this.zzd, broadcastReceiver);
            } catch (IllegalStateException e11) {
                zzbza.zzh("Failed trying to unregister the receiver", e11);
            } catch (Exception e12) {
                q.B.f17163g.zzu(e12, "ActiveViewUnit.stopScreenStatusMonitoring");
            }
            this.zza = null;
        }
        Application application = this.zze;
        if (application != null) {
            try {
                application.unregisterActivityLifecycleCallbacks(this.zzj);
            } catch (Exception e13) {
                zzbza.zzh("Error registering activity lifecycle callbacks.", e13);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        zzi(activity, 0);
        zzj(3);
        zzk();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        zzj(3);
        zzk();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        zzi(activity, 4);
        zzj(3);
        zzk();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        zzi(activity, 0);
        zzj(3);
        zzk();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        zzj(3);
        zzk();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        zzi(activity, 0);
        zzj(3);
        zzk();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        zzj(3);
        zzk();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        zzj(2);
        zzk();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        zzj(1);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.zzm = -1;
        zzl(view);
        zzj(3);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.zzm = -1;
        zzj(3);
        zzk();
        zzm(view);
    }

    public final Rect zza(Rect rect) {
        return new Rect(zzh(rect.left), zzh(rect.top), zzh(rect.right), zzh(rect.bottom));
    }

    public final void zzc(zzatf zzatfVar) {
        this.zzn.add(zzatfVar);
        zzj(3);
    }

    public final /* synthetic */ void zzd() {
        zzj(3);
    }

    public final void zze(zzatf zzatfVar) {
        this.zzn.remove(zzatfVar);
    }

    public final void zzf() {
        m0 m0Var = this.zzk;
        long j10 = zzc;
        synchronized (m0Var.f19188c) {
            m0Var.f19186a = j10;
        }
    }

    public final void zzg(long j10) {
        m0 m0Var = this.zzk;
        synchronized (m0Var.f19188c) {
            m0Var.f19186a = j10;
        }
    }
}
