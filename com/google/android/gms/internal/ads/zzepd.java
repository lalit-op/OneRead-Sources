package com.google.android.gms.internal.ads;

import android.os.Bundle;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzepd implements zzepm {
    public final boolean zza;
    public final boolean zzb;
    public final String zzc;
    public final boolean zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;

    public zzepd(boolean z10, boolean z11, String str, boolean z12, int i10, int i11, int i12) {
        this.zza = z10;
        this.zzb = z11;
        this.zzc = str;
        this.zzd = z12;
        this.zze = i10;
        this.zzf = i11;
        this.zzg = i12;
    }

    @Override // com.google.android.gms.internal.ads.zzepm
    public final void zzh(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putString("js", this.zzc);
        bundle.putBoolean("is_nonagon", true);
        zzbaj zzbajVar = zzbar.zzdk;
        u uVar = u.d;
        bundle.putString("extra_caps", (String) uVar.f17802c.zzb(zzbajVar));
        bundle.putInt("target_api", this.zze);
        bundle.putInt("dv", this.zzf);
        bundle.putInt("lv", this.zzg);
        if (((Boolean) uVar.f17802c.zzb(zzbar.zzfx)).booleanValue()) {
            bundle.putString("ev", "22.0.0");
        }
        Bundle bundleZza = zzezi.zza(bundle, "sdk_env");
        bundleZza.putBoolean("mf", ((Boolean) zzbck.zza.zze()).booleanValue());
        bundleZza.putBoolean("instant_app", this.zza);
        bundleZza.putBoolean("lite", this.zzb);
        bundleZza.putBoolean("is_privileged_process", this.zzd);
        bundle.putBundle("sdk_env", bundleZza);
        Bundle bundleZza2 = zzezi.zza(bundleZza, "build_meta");
        bundleZza2.putString("cl", "513548808");
        bundleZza2.putString("rapid_rc", "dev");
        bundleZza2.putString("rapid_rollup", "HEAD");
        bundleZza.putBundle("build_meta", bundleZza2);
    }
}
