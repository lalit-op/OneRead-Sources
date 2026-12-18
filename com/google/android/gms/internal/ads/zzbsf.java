package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.annotation.ParametersAreNonnullByDefault;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbsf implements zzbsh {
    static zzbsh zza;
    static zzbsh zzb;
    private static final Object zzc = new Object();
    private final Context zze;
    private final ExecutorService zzg;
    private final zzbzg zzh;
    private final Object zzd = new Object();
    private final WeakHashMap zzf = new WeakHashMap();

    public zzbsf(Context context, zzbzg zzbzgVar) {
        zzfkq.zza();
        this.zzg = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        this.zze = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zzh = zzbzgVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0015, B:10:0x0027, B:13:0x0035, B:14:0x003c), top: B:19:0x0003 }] */
    public static zzbsh zza(Context context) {
        synchronized (zzc) {
            try {
                if (zza == null) {
                    if (((Boolean) zzbct.zze.zze()).booleanValue()) {
                        if (((Boolean) u.d.f17802c.zzb(zzbar.zzhf)).booleanValue()) {
                            zza = new zzbsg();
                        } else {
                            zza = new zzbsf(context, zzbzg.zza());
                        }
                    } else {
                        zza = new zzbsg();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zza;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062 A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0015, B:10:0x0027, B:12:0x0036, B:13:0x0038, B:16:0x0041, B:20:0x0050, B:21:0x0051, B:24:0x0062, B:25:0x0069, B:14:0x0039, B:15:0x0040), top: B:30:0x0003, inners: #1 }] */
    public static zzbsh zzb(Context context, zzbzg zzbzgVar) {
        synchronized (zzc) {
            try {
                if (zzb == null) {
                    if (((Boolean) zzbct.zze.zze()).booleanValue()) {
                        if (((Boolean) u.d.f17802c.zzb(zzbar.zzhf)).booleanValue()) {
                            zzb = new zzbsg();
                        } else {
                            zzbsf zzbsfVar = new zzbsf(context, zzbzgVar);
                            Thread thread = Looper.getMainLooper().getThread();
                            if (thread != null) {
                                synchronized (zzbsfVar.zzd) {
                                    zzbsfVar.zzf.put(thread, Boolean.TRUE);
                                }
                                thread.setUncaughtExceptionHandler(new zzbse(zzbsfVar, thread.getUncaughtExceptionHandler()));
                            }
                            Thread.setDefaultUncaughtExceptionHandler(new zzbsd(zzbsfVar, Thread.getDefaultUncaughtExceptionHandler()));
                            zzb = zzbsfVar;
                        }
                    } else {
                        zzb = new zzbsg();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zzb;
    }

    public static String zzc(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static String zzd(Throwable th2) {
        return zzfoj.zzc(zzbyt.zzf(zzc(th2)));
    }

    public final void zze(Thread thread, Throwable th2) {
        if (th2 != null) {
            boolean zZzp = false;
            boolean zEquals = false;
            for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
                for (StackTraceElement stackTraceElement : cause.getStackTrace()) {
                    zZzp |= zzbyt.zzp(stackTraceElement.getClassName());
                    zEquals |= zzbsf.class.getName().equals(stackTraceElement.getClassName());
                }
            }
            if (!zZzp || zEquals) {
                return;
            }
            zzg(th2, "", 1.0f);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbsh
    public final void zzf(Throwable th2, String str) {
        zzg(th2, str, 1.0f);
    }

    @Override // com.google.android.gms.internal.ads.zzbsh
    public final void zzg(Throwable th2, String str, float f10) {
        boolean zC;
        String packageName;
        if (zzbyt.zzg(th2) == null) {
            return;
        }
        String name = th2.getClass().getName();
        String strZzc = zzc(th2);
        String strZzd = ((Boolean) u.d.f17802c.zzb(zzbar.zzib)).booleanValue() ? zzd(th2) : "";
        double d = f10;
        double dRandom = Math.random();
        int i10 = f10 > 0.0f ? (int) (1.0f / f10) : 1;
        if (dRandom < d) {
            ArrayList<String> arrayList = new ArrayList();
            try {
                zC = rb.c.a(this.zze).c();
            } catch (Throwable th3) {
                zzbza.zzh("Error fetching instant app info", th3);
                zC = false;
            }
            try {
                packageName = this.zze.getPackageName();
            } catch (Throwable unused) {
                zzbza.zzj("Cannot obtain package name, proceeding.");
                packageName = "unknown";
            }
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("is_aia", Boolean.toString(zC)).appendQueryParameter(FacebookMediationAdapter.KEY_ID, "gmob-apps-report-exception").appendQueryParameter("os", Build.VERSION.RELEASE).appendQueryParameter("api", String.valueOf(Build.VERSION.SDK_INT));
            String str2 = Build.MANUFACTURER;
            String strD = Build.MODEL;
            if (!strD.startsWith(str2)) {
                strD = alldocumentreader.office.viewer.filereader.utils.d.d(str2, " ", strD);
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("device", strD).appendQueryParameter("js", this.zzh.zza).appendQueryParameter("appid", packageName).appendQueryParameter("exceptiontype", name).appendQueryParameter("stacktrace", strZzc).appendQueryParameter("eids", TextUtils.join(",", zzbar.zza())).appendQueryParameter("exceptionkey", str).appendQueryParameter("cl", "513548808").appendQueryParameter("rc", "dev").appendQueryParameter("sampling_rate", Integer.toString(i10)).appendQueryParameter("pb_tm", String.valueOf(zzbct.zzc.zze()));
            lb.f fVar = lb.f.f13924b;
            Context context = this.zze;
            fVar.getClass();
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("gmscv", String.valueOf(lb.f.a(context))).appendQueryParameter("lite", true != this.zzh.zze ? "0" : "1");
            if (!TextUtils.isEmpty(strZzd)) {
                builderAppendQueryParameter3.appendQueryParameter("hash", strZzd);
            }
            arrayList.add(builderAppendQueryParameter3.toString());
            for (final String str3 : arrayList) {
                final zzbzf zzbzfVar = new zzbzf(null);
                this.zzg.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbsc
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzbzfVar.zza(str3);
                    }
                });
            }
        }
    }
}
