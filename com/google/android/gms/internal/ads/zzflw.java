package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
final class zzflw extends zzfmi {
    final /* synthetic */ zzflx zza;
    private final zzfmc zzb;

    public zzflw(zzflx zzflxVar, zzfmc zzfmcVar) {
        this.zza = zzflxVar;
        this.zzb = zzfmcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfmj
    public final void zzb(Bundle bundle) {
        int i10 = bundle.getInt("statusCode", 8150);
        String string = bundle.getString("sessionToken");
        zzfma zzfmaVarZzc = zzfmb.zzc();
        zzfmaVarZzc.zzb(i10);
        if (string != null) {
            zzfmaVarZzc.zza(string);
        }
        this.zzb.zza(zzfmaVarZzc.zzc());
        if (i10 == 8157) {
            this.zza.zzc();
        }
    }
}
