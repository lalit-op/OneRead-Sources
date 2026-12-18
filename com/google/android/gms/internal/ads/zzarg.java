package com.google.android.gms.internal.ads;

import android.app.AppOpsManager;

/* JADX INFO: loaded from: classes2.dex */
final class zzarg implements AppOpsManager.OnOpActiveChangedListener {
    final /* synthetic */ zzarh zza;

    public zzarg(zzarh zzarhVar) {
        this.zza = zzarhVar;
    }

    @Override // android.app.AppOpsManager.OnOpActiveChangedListener
    public final void onOpActiveChanged(String str, int i10, String str2, boolean z10) {
        zzarh zzarhVar;
        boolean z11;
        if (z10) {
            this.zza.zzb = System.currentTimeMillis();
            zzarhVar = this.zza;
            z11 = true;
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            zzarh zzarhVar2 = this.zza;
            if (zzarhVar2.zzc > 0 && jCurrentTimeMillis >= zzarhVar2.zzc) {
                zzarhVar2.zzd = jCurrentTimeMillis - zzarhVar2.zzc;
            }
            zzarhVar = this.zza;
            z11 = false;
        }
        zzarhVar.zze = z11;
    }
}
