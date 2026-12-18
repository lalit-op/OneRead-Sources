package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.ParametersAreNonnullByDefault;
import qb.h;
import va.q;
import wa.s;
import wa.u;
import ya.b1;
import ya.x0;
import ya.z0;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbyj {
    private final Object zza = new Object();
    private final b1 zzb;
    private final zzbyn zzc;
    private boolean zzd;
    private Context zze;
    private zzbzg zzf;
    private String zzg;
    private zzbaz zzh;
    private Boolean zzi;
    private final AtomicInteger zzj;
    private final zzbyi zzk;
    private final Object zzl;
    private zzfut zzm;
    private final AtomicBoolean zzn;

    public zzbyj() {
        b1 b1Var = new b1();
        this.zzb = b1Var;
        this.zzc = new zzbyn(s.f17771f.f17774c, b1Var);
        this.zzd = false;
        this.zzh = null;
        this.zzi = null;
        this.zzj = new AtomicInteger(0);
        this.zzk = new zzbyi(null);
        this.zzl = new Object();
        this.zzn = new AtomicBoolean();
    }

    public final int zza() {
        return this.zzj.get();
    }

    public final Context zzc() {
        return this.zze;
    }

    public final Resources zzd() {
        if (this.zzf.zzd) {
            return this.zze.getResources();
        }
        try {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzjh)).booleanValue()) {
                return zzbze.zza(this.zze).getResources();
            }
            zzbze.zza(this.zze).getResources();
            return null;
        } catch (zzbzd e4) {
            zzbza.zzk("Cannot load resource from dynamite apk or local jar", e4);
            return null;
        }
    }

    public final zzbaz zzf() {
        zzbaz zzbazVar;
        synchronized (this.zza) {
            zzbazVar = this.zzh;
        }
        return zzbazVar;
    }

    public final zzbyn zzg() {
        return this.zzc;
    }

    public final z0 zzh() {
        b1 b1Var;
        synchronized (this.zza) {
            b1Var = this.zzb;
        }
        return b1Var;
    }

    public final zzfut zzj() {
        if (this.zze != null) {
            if (!((Boolean) u.d.f17802c.zzb(zzbar.zzcp)).booleanValue()) {
                synchronized (this.zzl) {
                    zzfut zzfutVar = this.zzm;
                    if (zzfutVar != null) {
                        return zzfutVar;
                    }
                    zzfut zzfutVarZzb = zzbzn.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzbye
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return this.zza.zzn();
                        }
                    });
                    this.zzm = zzfutVarZzb;
                    return zzfutVarZzb;
                }
            }
        }
        return zzfuj.zzh(new ArrayList());
    }

    public final Boolean zzk() {
        Boolean bool;
        synchronized (this.zza) {
            bool = this.zzi;
        }
        return bool;
    }

    public final String zzm() {
        return this.zzg;
    }

    public final /* synthetic */ ArrayList zzn() {
        Context contextZza = zzbub.zza(this.zze);
        ArrayList arrayList = new ArrayList();
        try {
            PackageInfo packageInfoB = rb.c.a(contextZza).b(4096, contextZza.getApplicationInfo().packageName);
            if (packageInfoB.requestedPermissions != null && packageInfoB.requestedPermissionsFlags != null) {
                int i10 = 0;
                while (true) {
                    String[] strArr = packageInfoB.requestedPermissions;
                    if (i10 >= strArr.length) {
                        break;
                    }
                    if ((packageInfoB.requestedPermissionsFlags[i10] & 2) != 0) {
                        arrayList.add(strArr[i10]);
                    }
                    i10++;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return arrayList;
    }

    public final void zzp() {
        this.zzk.zza();
    }

    public final void zzq() {
        this.zzj.decrementAndGet();
    }

    public final void zzr() {
        this.zzj.incrementAndGet();
    }

    @TargetApi(23)
    public final void zzs(Context context, zzbzg zzbzgVar) {
        zzbaz zzbazVar;
        synchronized (this.zza) {
            try {
                if (!this.zzd) {
                    this.zze = context.getApplicationContext();
                    this.zzf = zzbzgVar;
                    q qVar = q.B;
                    qVar.f17162f.zzc(this.zzc);
                    this.zzb.l(this.zze);
                    zzbsf.zzb(this.zze, this.zzf);
                    zzbba zzbbaVar = qVar.f17168l;
                    if (((Boolean) zzbce.zzc.zze()).booleanValue()) {
                        zzbazVar = new zzbaz();
                    } else {
                        x0.a("CsiReporterFactory: CSI is not enabled. No CSI reporter created.");
                        zzbazVar = null;
                    }
                    this.zzh = zzbazVar;
                    if (zzbazVar != null) {
                        zzbzq.zza(new zzbyf(this).zzb(), "AppState.registerCsiReporter");
                    }
                    if (h.a()) {
                        if (((Boolean) u.d.f17802c.zzb(zzbar.zzhL)).booleanValue()) {
                            ((ConnectivityManager) context.getSystemService("connectivity")).registerDefaultNetworkCallback(new zzbyg(this));
                        }
                    }
                    this.zzd = true;
                    zzj();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        q.B.f17160c.t(context, zzbzgVar.zza);
    }

    public final void zzt(Throwable th2, String str) {
        zzbsf.zzb(this.zze, this.zzf).zzg(th2, str, ((Double) zzbct.zzg.zze()).floatValue());
    }

    public final void zzu(Throwable th2, String str) {
        zzbsf.zzb(this.zze, this.zzf).zzf(th2, str);
    }

    public final void zzv(Boolean bool) {
        synchronized (this.zza) {
            this.zzi = bool;
        }
    }

    public final void zzw(String str) {
        this.zzg = str;
    }

    public final boolean zzx(Context context) {
        if (h.a()) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzhL)).booleanValue()) {
                return this.zzn.get();
            }
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }
}
