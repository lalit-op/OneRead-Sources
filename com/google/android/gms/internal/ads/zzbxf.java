package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.lang.reflect.Method;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;
import wa.o3;
import wa.s;
import wa.u;
import wa.z3;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbxf {
    private final AtomicReference zzb = new AtomicReference(null);
    private final Object zzc = new Object();

    @GuardedBy("gmpAppIdLock")
    private String zzd = null;

    @GuardedBy("gmpAppIdLock")
    private String zze = null;
    final AtomicBoolean zza = new AtomicBoolean(false);
    private final AtomicInteger zzf = new AtomicInteger(-1);
    private final AtomicReference zzg = new AtomicReference(null);
    private final AtomicReference zzh = new AtomicReference(null);
    private final ConcurrentMap zzi = new ConcurrentHashMap(9);
    private final AtomicReference zzj = new AtomicReference(null);

    @GuardedBy("proxyReference")
    private final BlockingQueue zzk = new ArrayBlockingQueue(20);
    private final Object zzl = new Object();

    private final void zzA(Context context, String str, String str2) {
        if (zzE(context, "com.google.android.gms.measurement.AppMeasurement", this.zzg, true)) {
            Method declaredMethod = (Method) this.zzi.get(str2);
            if (declaredMethod == null) {
                try {
                    declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(str2, String.class);
                    this.zzi.put(str2, declaredMethod);
                } catch (Exception unused) {
                    zzC(str2, false);
                    declaredMethod = null;
                }
            }
            try {
                declaredMethod.invoke(this.zzg.get(), str);
                x0.a("Invoke Firebase method " + str2 + ", Ad Unit Id: " + str);
            } catch (Exception unused2) {
                zzC(str2, false);
            }
        }
    }

    private final void zzB(Context context, final String str, String str2, Bundle bundle) {
        if (zzu(context)) {
            final Bundle bundle2 = new Bundle();
            try {
                bundle2.putLong("_aeid", Long.parseLong(str2));
            } catch (NullPointerException | NumberFormatException e4) {
                zzbza.zzh("Invalid event ID: ".concat(String.valueOf(str2)), e4);
            }
            if ("_ac".equals(str)) {
                bundle2.putInt("_r", 1);
            }
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            if (zzv(context)) {
                zzD("logEventInternal", new zzbxe() { // from class: com.google.android.gms.internal.ads.zzbwr
                    @Override // com.google.android.gms.internal.ads.zzbxe
                    public final void zza(zzcfz zzcfzVar) {
                        zzcfzVar.zzo("am", str, bundle2);
                    }
                });
                return;
            }
            if (zzE(context, "com.google.android.gms.measurement.AppMeasurement", this.zzg, true)) {
                Method declaredMethod = (Method) this.zzi.get("logEventInternal");
                if (declaredMethod == null) {
                    try {
                        declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod("logEventInternal", String.class, String.class, Bundle.class);
                        this.zzi.put("logEventInternal", declaredMethod);
                    } catch (Exception unused) {
                        zzC("logEventInternal", true);
                        declaredMethod = null;
                    }
                }
                try {
                    declaredMethod.invoke(this.zzg.get(), "am", str, bundle2);
                } catch (Exception unused2) {
                    zzC("logEventInternal", true);
                }
            }
        }
    }

    private final void zzC(String str, boolean z10) {
        if (this.zza.get()) {
            return;
        }
        zzbza.zzj("Invoke Firebase method " + str + " error.");
        if (z10) {
            zzbza.zzj("The Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires the latest Firebase SDK jar, but Firebase SDK is either missing or out of date");
            this.zza.set(true);
        }
    }

    private final void zzD(final String str, final zzbxe zzbxeVar) {
        synchronized (this.zzj) {
            FutureTask futureTask = new FutureTask(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbws
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzj(zzbxeVar, str);
                }
            }, null);
            if (this.zzj.get() != null) {
                futureTask.run();
            } else {
                this.zzk.offer(futureTask);
            }
        }
    }

    private final boolean zzE(Context context, String str, AtomicReference atomicReference, boolean z10) {
        if (atomicReference.get() == null) {
            try {
                zzbwo.zza(atomicReference, null, context.getClassLoader().loadClass(str).getDeclaredMethod("getInstance", Context.class).invoke(null, context));
            } catch (Exception unused) {
                zzC("getInstance", z10);
                return false;
            }
        }
        return true;
    }

    public static final boolean zzv(Context context) {
        zzbaj zzbajVar = zzbar.zzaf;
        u uVar = u.d;
        if (!((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            return false;
        }
        if (DynamiteModule.a(context, ModuleDescriptor.MODULE_ID) < ((Integer) uVar.f17802c.zzb(zzbar.zzag)).intValue()) {
            return false;
        }
        if (((Boolean) uVar.f17802c.zzb(zzbar.zzah)).booleanValue()) {
            try {
                context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                return false;
            } catch (ClassNotFoundException unused) {
            }
        }
        return true;
    }

    private final Object zzw(String str, Object obj, zzbxd zzbxdVar) {
        synchronized (this.zzj) {
            if (((zzcfz) this.zzj.get()) != null) {
                try {
                    return zzbxdVar.zza((zzcfz) this.zzj.get());
                } catch (Exception unused) {
                    zzC(str, false);
                }
            }
            return obj;
        }
    }

    private final Object zzx(String str, Context context) {
        if (!zzE(context, "com.google.android.gms.measurement.AppMeasurement", this.zzg, true)) {
            return null;
        }
        try {
            return zzy(context, str).invoke(this.zzg.get(), new Object[0]);
        } catch (Exception unused) {
            zzC(str, true);
            return null;
        }
    }

    private final Method zzy(Context context, String str) {
        Method method = (Method) this.zzi.get(str);
        if (method != null) {
            return method;
        }
        try {
            Method declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(str, new Class[0]);
            this.zzi.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception unused) {
            zzC(str, false);
            return null;
        }
    }

    private final ExecutorService zzz() {
        if (this.zzb.get() == null) {
            zzbaj zzbajVar = zzbar.zzae;
            u uVar = u.d;
            zzbwo.zza(this.zzb, null, new ThreadPoolExecutor(((Integer) uVar.f17802c.zzb(zzbajVar)).intValue(), ((Integer) uVar.f17802c.zzb(zzbajVar)).intValue(), 1L, TimeUnit.MINUTES, new LinkedBlockingQueue(), new zzbxc(this)));
        }
        return (ExecutorService) this.zzb.get();
    }

    public final String zza(Context context) {
        if (!zzu(context)) {
            return null;
        }
        if (zzv(context)) {
            Long l10 = (Long) zzw("getAdEventId", null, new zzbxd() { // from class: com.google.android.gms.internal.ads.zzbwt
                @Override // com.google.android.gms.internal.ads.zzbxd
                public final Object zza(zzcfz zzcfzVar) {
                    return Long.valueOf(zzcfzVar.zzc());
                }
            });
            if (l10 != null) {
                return Long.toString(l10.longValue());
            }
            return null;
        }
        Object objZzx = zzx("generateEventId", context);
        if (objZzx != null) {
            return objZzx.toString();
        }
        return null;
    }

    public final String zzb(Context context) {
        if (!zzu(context)) {
            return null;
        }
        synchronized (this.zzc) {
            String str = this.zze;
            if (str != null) {
                return str;
            }
            this.zze = zzv(context) ? (String) zzw("getAppIdOrigin", this.zze, new zzbxd() { // from class: com.google.android.gms.internal.ads.zzbwx
                @Override // com.google.android.gms.internal.ads.zzbxd
                public final Object zza(zzcfz zzcfzVar) {
                    return zzcfzVar.zze();
                }
            }) : "fa";
            return this.zze;
        }
    }

    public final String zzc(final Context context) {
        if (!zzu(context)) {
            return null;
        }
        long jLongValue = ((Long) u.d.f17802c.zzb(zzbar.zzad)).longValue();
        if (zzv(context)) {
            try {
                return jLongValue < 0 ? (String) zzw("getAppInstanceId", null, zzbwy.zza) : (String) zzz().submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzbwz
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return this.zza.zzf();
                    }
                }).get(jLongValue, TimeUnit.MILLISECONDS);
            } catch (TimeoutException unused) {
                return "TIME_OUT";
            } catch (Exception unused2) {
                return null;
            }
        }
        if (jLongValue < 0) {
            return (String) zzx("getAppInstanceId", context);
        }
        try {
            return (String) zzz().submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzbxa
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.zza.zzg(context);
                }
            }).get(jLongValue, TimeUnit.MILLISECONDS);
        } catch (TimeoutException unused3) {
            return "TIME_OUT";
        } catch (Exception unused4) {
            return null;
        }
    }

    public final String zzd(Context context) {
        if (!zzu(context)) {
            return "";
        }
        if (zzv(context)) {
            return (String) zzw("getCurrentScreenNameOrScreenClass", "", new zzbxd() { // from class: com.google.android.gms.internal.ads.zzbwu
                @Override // com.google.android.gms.internal.ads.zzbxd
                public final Object zza(zzcfz zzcfzVar) {
                    String strZzh = zzcfzVar.zzh();
                    return (strZzh == null && (strZzh = zzcfzVar.zzg()) == null) ? "" : strZzh;
                }
            });
        }
        if (!zzE(context, "com.google.android.gms.measurement.AppMeasurement", this.zzg, true)) {
            return "";
        }
        try {
            String str = (String) zzy(context, "getCurrentScreenName").invoke(this.zzg.get(), new Object[0]);
            if (str == null) {
                str = (String) zzy(context, "getCurrentScreenClass").invoke(this.zzg.get(), new Object[0]);
            }
            return str == null ? "" : str;
        } catch (Exception unused) {
            zzC("getCurrentScreenName", false);
            return "";
        }
    }

    public final String zze(Context context) {
        if (!zzu(context)) {
            return null;
        }
        synchronized (this.zzc) {
            String str = this.zzd;
            if (str != null) {
                return str;
            }
            this.zzd = zzv(context) ? (String) zzw("getGmpAppId", this.zzd, new zzbxd() { // from class: com.google.android.gms.internal.ads.zzbwq
                @Override // com.google.android.gms.internal.ads.zzbxd
                public final Object zza(zzcfz zzcfzVar) {
                    return zzcfzVar.zzi();
                }
            }) : (String) zzx("getGmpAppId", context);
            return this.zzd;
        }
    }

    public final /* synthetic */ String zzf() {
        return (String) zzw("getAppInstanceId", null, zzbwy.zza);
    }

    public final /* synthetic */ String zzg(Context context) {
        return (String) zzx("getAppInstanceId", context);
    }

    public final void zzh(Context context, final String str) {
        if (zzu(context)) {
            if (zzv(context)) {
                zzD("beginAdUnitExposure", new zzbxe() { // from class: com.google.android.gms.internal.ads.zzbwp
                    @Override // com.google.android.gms.internal.ads.zzbxe
                    public final void zza(zzcfz zzcfzVar) {
                        zzcfzVar.zzl(str);
                    }
                });
            } else {
                zzA(context, str, "beginAdUnitExposure");
            }
        }
    }

    public final void zzi(Context context, final String str) {
        if (zzu(context)) {
            if (zzv(context)) {
                zzD("endAdUnitExposure", new zzbxe() { // from class: com.google.android.gms.internal.ads.zzbww
                    @Override // com.google.android.gms.internal.ads.zzbxe
                    public final void zza(zzcfz zzcfzVar) {
                        zzcfzVar.zzn(str);
                    }
                });
            } else {
                zzA(context, str, "endAdUnitExposure");
            }
        }
    }

    public final /* synthetic */ void zzj(zzbxe zzbxeVar, String str) {
        if (((zzcfz) this.zzj.get()) != null) {
            try {
                zzbxeVar.zza((zzcfz) this.zzj.get());
            } catch (Exception unused) {
                zzC(str, false);
            }
        }
    }

    public final void zzk(Context context, String str) {
        zzB(context, "_aa", str, null);
    }

    public final void zzl(Context context, String str) {
        zzB(context, "_aq", str, null);
    }

    public final void zzm(Context context, String str) {
        zzB(context, "_ac", str, null);
    }

    public final void zzn(Context context, String str) {
        zzB(context, "_ai", str, null);
    }

    public final void zzo(Context context, String str, String str2, String str3, int i10) {
        if (zzu(context)) {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str2);
            bundle.putString("reward_type", str3);
            bundle.putInt("reward_value", i10);
            zzB(context, "_ar", str, bundle);
            x0.a("Log a Firebase reward video event, reward type: " + str3 + ", reward value: " + i10);
        }
    }

    public final void zzp(Context context, z3 z3Var) {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzak)).booleanValue() && zzu(context) && zzv(context)) {
            synchronized (this.zzl) {
            }
        }
    }

    public final void zzq(Context context, o3 o3Var) {
        zzbxg.zzd(context).zzb().zzd(o3Var);
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzak)).booleanValue() && zzu(context) && zzv(context)) {
            synchronized (this.zzl) {
            }
        }
    }

    public final void zzr(final Bundle bundle) {
        zzD("setConsent", new zzbxe() { // from class: com.google.android.gms.internal.ads.zzbxb
            @Override // com.google.android.gms.internal.ads.zzbxe
            public final void zza(zzcfz zzcfzVar) {
                zzcfzVar.zzr(bundle);
            }
        });
    }

    @Deprecated
    public final void zzs(final Context context, final String str) {
        if (zzu(context) && (context instanceof Activity)) {
            if (zzv(context)) {
                zzD("setScreenName", new zzbxe() { // from class: com.google.android.gms.internal.ads.zzbwv
                    @Override // com.google.android.gms.internal.ads.zzbxe
                    public final void zza(zzcfz zzcfzVar) {
                        Context context2 = context;
                        zzcfzVar.zzs(new sb.b(context2), str, context2.getPackageName());
                    }
                });
                return;
            }
            if (zzE(context, "com.google.firebase.analytics.FirebaseAnalytics", this.zzh, false)) {
                Method declaredMethod = (Method) this.zzi.get("setCurrentScreen");
                if (declaredMethod == null) {
                    try {
                        declaredMethod = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod("setCurrentScreen", Activity.class, String.class, String.class);
                        this.zzi.put("setCurrentScreen", declaredMethod);
                    } catch (Exception unused) {
                        zzC("setCurrentScreen", false);
                        declaredMethod = null;
                    }
                }
                try {
                    declaredMethod.invoke(this.zzh.get(), (Activity) context, str, context.getPackageName());
                } catch (Exception unused2) {
                    zzC("setCurrentScreen", false);
                }
            }
        }
    }

    public final boolean zzt() {
        synchronized (this.zzl) {
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0057  */
    public final boolean zzu(Context context) {
        zzbaj zzbajVar = zzbar.zzY;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() && !this.zza.get()) {
            if (((Boolean) uVar.f17802c.zzb(zzbar.zzai)).booleanValue()) {
                return true;
            }
            if (this.zzf.get() == -1) {
                s sVar = s.f17771f;
                zzbyt zzbytVar = sVar.f17772a;
                if (zzbyt.zzt(context, 12451000)) {
                    this.zzf.set(1);
                } else {
                    zzbyt zzbytVar2 = sVar.f17772a;
                    if (zzbyt.zzu(context)) {
                        zzbza.zzj("Google Play Service is out of date, the Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires updated Google Play Service.");
                        this.zzf.set(0);
                    } else {
                        this.zzf.set(1);
                    }
                }
            }
            if (this.zzf.get() == 1) {
                return true;
            }
        }
        return false;
    }
}
