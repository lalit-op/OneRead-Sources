package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import zb.h;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"RestrictedApi"})
@TargetApi(18)
final class zzflx {
    private static final zzfmk zzb = new zzfmk("OverlayDisplayService");
    private static final Intent zzc = new Intent("com.google.android.play.core.lmd.BIND_OVERLAY_DISPLAY_SERVICE").setPackage("com.android.vending");
    final zzfmv zza;
    private final String zzd;

    public zzflx(Context context) {
        this.zza = zzfmy.zza(context) ? new zzfmv(context.getApplicationContext(), zzb, "OverlayDisplayService", zzc, zzfls.zza, null, null) : null;
        this.zzd = context.getPackageName();
    }

    public final void zzc() {
        if (this.zza == null) {
            return;
        }
        zzb.zzc("unbind LMD display overlay service", new Object[0]);
        this.zza.zzu();
    }

    public final void zzd(zzflo zzfloVar, zzfmc zzfmcVar) {
        if (this.zza == null) {
            zzb.zza("error: %s", "Play Store not found.");
        } else {
            h hVar = new h();
            this.zza.zzs(new zzflu(this, hVar, zzfloVar, zzfmcVar, hVar), hVar);
        }
    }

    public final void zze(zzflz zzflzVar, zzfmc zzfmcVar) {
        if (this.zza == null) {
            zzb.zza("error: %s", "Play Store not found.");
            return;
        }
        if (zzflzVar.zzg() != null) {
            h hVar = new h();
            this.zza.zzs(new zzflt(this, hVar, zzflzVar, zzfmcVar, hVar), hVar);
        } else {
            zzb.zza("Failed to convert OverlayDisplayShowRequest when to create a new session: appId cannot be null.", new Object[0]);
            zzfma zzfmaVarZzc = zzfmb.zzc();
            zzfmaVarZzc.zzb(8160);
            zzfmcVar.zza(zzfmaVarZzc.zzc());
        }
    }

    public final void zzf(zzfme zzfmeVar, zzfmc zzfmcVar, int i10) {
        if (this.zza == null) {
            zzb.zza("error: %s", "Play Store not found.");
        } else {
            h hVar = new h();
            this.zza.zzs(new zzflv(this, hVar, zzfmeVar, i10, zzfmcVar, hVar), hVar);
        }
    }
}
