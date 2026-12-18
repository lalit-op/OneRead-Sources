package va;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.internal.ads.zzapp;
import com.google.android.gms.internal.ads.zzaps;
import com.google.android.gms.internal.ads.zzapv;
import com.google.android.gms.internal.ads.zzbaj;
import com.google.android.gms.internal.ads.zzbap;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbyt;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzbzg;
import com.google.android.gms.internal.ads.zzbzn;
import com.google.android.gms.internal.ads.zzfhp;
import com.google.android.gms.internal.ads.zzfir;
import com.google.android.gms.internal.ads.zzfjl;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import wa.s;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable, zzaps {
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f17123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f17124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ExecutorService f17125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zzfhp f17126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Context f17127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f17128j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public zzbzg f17129k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final zzbzg f17130l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f17131m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f17133o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vector f17120a = new Vector();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f17121b = new AtomicReference();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f17122c = new AtomicReference();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CountDownLatch f17132n = new CountDownLatch(1);

    public h(Context context, zzbzg zzbzgVar) {
        this.f17127i = context;
        this.f17128j = context;
        this.f17129k = zzbzgVar;
        this.f17130l = zzbzgVar;
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        this.f17125g = executorServiceNewCachedThreadPool;
        zzbaj zzbajVar = zzbar.zzbX;
        u uVar = u.d;
        boolean zBooleanValue = ((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue();
        this.f17131m = zBooleanValue;
        this.f17126h = zzfhp.zza(context, executorServiceNewCachedThreadPool, zBooleanValue);
        zzbaj zzbajVar2 = zzbar.zzbT;
        zzbap zzbapVar = uVar.f17802c;
        this.f17123e = ((Boolean) zzbapVar.zzb(zzbajVar2)).booleanValue();
        this.f17124f = ((Boolean) zzbapVar.zzb(zzbar.zzbY)).booleanValue();
        if (((Boolean) zzbapVar.zzb(zzbar.zzbW)).booleanValue()) {
            this.f17133o = 2;
        } else {
            this.f17133o = 1;
        }
        if (!((Boolean) zzbapVar.zzb(zzbar.zzcX)).booleanValue()) {
            this.d = a();
        }
        if (!((Boolean) zzbapVar.zzb(zzbar.zzcQ)).booleanValue()) {
            zzbyt zzbytVar = s.f17771f.f17772a;
            if (!zzbyt.zzv()) {
                run();
                return;
            }
        }
        zzbzn.zza.execute(this);
    }

    public final boolean a() {
        Context context = this.f17127i;
        j3.c cVar = new j3.c(this);
        return new zzfjl(this.f17127i, zzfir.zzb(context, this.f17126h), cVar, ((Boolean) u.d.f17802c.zzb(zzbar.zzbU)).booleanValue()).zzd(1);
    }

    public final boolean b() {
        try {
            this.f17132n.await();
            return true;
        } catch (InterruptedException e4) {
            zzbza.zzk("Interrupted during GADSignals creation.", e4);
            return false;
        }
    }

    public final zzaps c() {
        return (zzaps) (((!this.f17123e || this.d) ? this.f17133o : 1) == 2 ? this.f17122c : this.f17121b).get();
    }

    public final void d() {
        zzaps zzapsVarC = c();
        Vector<Object[]> vector = this.f17120a;
        if (vector.isEmpty() || zzapsVarC == null) {
            return;
        }
        for (Object[] objArr : vector) {
            int length = objArr.length;
            if (length == 1) {
                zzapsVarC.zzk((MotionEvent) objArr[0]);
            } else if (length == 3) {
                zzapsVarC.zzl(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
            }
        }
        vector.clear();
    }

    public final void e(boolean z10) {
        String str = this.f17129k.zza;
        Context context = this.f17127i;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        this.f17121b.set(zzapv.zzu(str, context, z10, this.f17133o));
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch = this.f17132n;
        try {
            zzbaj zzbajVar = zzbar.zzcX;
            u uVar = u.d;
            if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                this.d = a();
            }
            final boolean z10 = !((Boolean) uVar.f17802c.zzb(zzbar.zzaQ)).booleanValue() && this.f17129k.zzd;
            if (((!this.f17123e || this.d) ? this.f17133o : 1) == 1) {
                e(z10);
                if (this.f17133o == 2) {
                    this.f17125g.execute(new Runnable() { // from class: va.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z11 = z10;
                            h hVar = this.f17118a;
                            hVar.getClass();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                String str = hVar.f17130l.zza;
                                Context context = hVar.f17128j;
                                Context applicationContext = context.getApplicationContext();
                                if (applicationContext != null) {
                                    context = applicationContext;
                                }
                                zzapp.zza(str, context, z11, hVar.f17131m).zzp();
                            } catch (NullPointerException e4) {
                                hVar.f17126h.zzc(2027, System.currentTimeMillis() - jCurrentTimeMillis, e4);
                            }
                        }
                    });
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    String str = this.f17129k.zza;
                    Context context = this.f17127i;
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    zzapp zzappVarZza = zzapp.zza(str, context, z10, this.f17131m);
                    this.f17122c.set(zzappVarZza);
                    if (this.f17124f && !zzappVarZza.zzr()) {
                        this.f17133o = 1;
                        e(z10);
                    }
                } catch (NullPointerException e4) {
                    this.f17133o = 1;
                    e(z10);
                    this.f17126h.zzc(2031, System.currentTimeMillis() - jCurrentTimeMillis, e4);
                }
            }
            countDownLatch.countDown();
            this.f17127i = null;
            this.f17129k = null;
        } catch (Throwable th2) {
            countDownLatch.countDown();
            this.f17127i = null;
            this.f17129k = null;
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final String zze(Context context, String str, View view) {
        return zzf(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final String zzf(Context context, String str, View view, Activity activity) {
        if (!b()) {
            return "";
        }
        zzaps zzapsVarC = c();
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzja)).booleanValue()) {
            h1 h1Var = q.B.f17160c;
            h1.e(view, 4);
        }
        if (zzapsVarC == null) {
            return "";
        }
        d();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return zzapsVarC.zzf(context, str, view, activity);
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final String zzg(Context context) {
        zzaps zzapsVarC;
        if (!b() || (zzapsVarC = c()) == null) {
            return "";
        }
        d();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return zzapsVarC.zzg(context);
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final String zzh(Context context, View view, Activity activity) {
        zzbaj zzbajVar = zzbar.zziZ;
        u uVar = u.d;
        boolean zBooleanValue = ((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue();
        zzbap zzbapVar = uVar.f17802c;
        if (!zBooleanValue) {
            zzaps zzapsVarC = c();
            if (((Boolean) zzbapVar.zzb(zzbar.zzja)).booleanValue()) {
                h1 h1Var = q.B.f17160c;
                h1.e(view, 2);
            }
            return zzapsVarC != null ? zzapsVarC.zzh(context, view, activity) : "";
        }
        if (!b()) {
            return "";
        }
        zzaps zzapsVarC2 = c();
        if (((Boolean) zzbapVar.zzb(zzbar.zzja)).booleanValue()) {
            h1 h1Var2 = q.B.f17160c;
            h1.e(view, 2);
        }
        return zzapsVarC2 != null ? zzapsVarC2.zzh(context, view, activity) : "";
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final void zzk(MotionEvent motionEvent) {
        zzaps zzapsVarC = c();
        if (zzapsVarC == null) {
            this.f17120a.add(new Object[]{motionEvent});
        } else {
            d();
            zzapsVarC.zzk(motionEvent);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final void zzl(int i10, int i11, int i12) {
        zzaps zzapsVarC = c();
        if (zzapsVarC == null) {
            this.f17120a.add(new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
        } else {
            d();
            zzapsVarC.zzl(i10, i11, i12);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final void zzn(StackTraceElement[] stackTraceElementArr) {
        zzaps zzapsVarC;
        if (!b() || (zzapsVarC = c()) == null) {
            return;
        }
        zzapsVarC.zzn(stackTraceElementArr);
    }

    @Override // com.google.android.gms.internal.ads.zzaps
    public final void zzo(View view) {
        zzaps zzapsVarC = c();
        if (zzapsVarC != null) {
            zzapsVarC.zzo(view);
        }
    }
}
