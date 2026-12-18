package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import javax.annotation.concurrent.GuardedBy;
import va.q;
import wa.u;
import wa.z3;
import ya.z0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbyk {
    final String zzf;
    private final z0 zzj;
    long zza = -1;
    long zzb = -1;

    @GuardedBy("lock")
    int zzc = -1;
    int zzd = -1;
    long zze = 0;
    private final Object zzi = new Object();

    @GuardedBy("lock")
    int zzg = 0;

    @GuardedBy("lock")
    int zzh = 0;

    public zzbyk(String str, z0 z0Var) {
        this.zzf = str;
        this.zzj = z0Var;
    }

    private final void zzg() {
        if (((Boolean) zzbcr.zza.zze()).booleanValue()) {
            synchronized (this.zzi) {
                this.zzc--;
                this.zzd--;
            }
        }
    }

    public final Bundle zza(Context context, String str) {
        Bundle bundle;
        String str2;
        synchronized (this.zzi) {
            bundle = new Bundle();
            if (!this.zzj.zzP()) {
                bundle.putString("session_id", this.zzf);
            }
            bundle.putLong("basets", this.zzb);
            bundle.putLong("currts", this.zza);
            bundle.putString("seq_num", str);
            bundle.putInt("preqs", this.zzc);
            bundle.putInt("preqs_in_session", this.zzd);
            bundle.putLong("time_in_session", this.zze);
            bundle.putInt("pclick", this.zzg);
            bundle.putInt("pimp", this.zzh);
            Context contextZza = zzbub.zza(context);
            int identifier = contextZza.getResources().getIdentifier("Theme.Translucent", "style", "android");
            boolean z10 = false;
            if (identifier == 0) {
                str2 = "Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.";
            } else {
                try {
                    if (identifier == contextZza.getPackageManager().getActivityInfo(new ComponentName(contextZza.getPackageName(), "com.google.android.gms.ads.AdActivity"), 0).theme) {
                        z10 = true;
                    } else {
                        zzbza.zzi("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    zzbza.zzj("Fail to fetch AdActivity theme");
                    str2 = "Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.";
                    zzbza.zzi(str2);
                }
                bundle.putBoolean("support_transparent_background", z10);
            }
            zzbza.zzi(str2);
            bundle.putBoolean("support_transparent_background", z10);
        }
        return bundle;
    }

    public final void zzb() {
        synchronized (this.zzi) {
            this.zzg++;
        }
    }

    public final void zzc() {
        synchronized (this.zzi) {
            this.zzh++;
        }
    }

    public final void zzd() {
        zzg();
    }

    public final void zze() {
        zzg();
    }

    public final void zzf(z3 z3Var, long j10) {
        Bundle bundle;
        synchronized (this.zzi) {
            long jZzd = this.zzj.zzd();
            q.B.f17166j.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.zzb == -1) {
                if (jCurrentTimeMillis - jZzd > ((Long) u.d.f17802c.zzb(zzbar.zzaN)).longValue()) {
                    this.zzd = -1;
                } else {
                    this.zzd = this.zzj.zzc();
                }
                this.zzb = j10;
            }
            this.zza = j10;
            if (!((Boolean) u.d.f17802c.zzb(zzbar.zzdd)).booleanValue() && (bundle = z3Var.f17826c) != null && bundle.getInt("gw", 2) == 1) {
                return;
            }
            this.zzc++;
            int i10 = this.zzd + 1;
            this.zzd = i10;
            if (i10 == 0) {
                this.zze = 0L;
                this.zzj.o(jCurrentTimeMillis);
            } else {
                this.zze = jCurrentTimeMillis - this.zzj.zze();
            }
        }
    }
}
