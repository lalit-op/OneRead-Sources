package com.google.android.gms.internal.measurement;

import android.app.Activity;
import com.google.android.gms.common.internal.l;
import sb.b;

/* JADX INFO: loaded from: classes2.dex */
final class zzec extends zzdu {
    final /* synthetic */ Activity zza;
    final /* synthetic */ zzbz zzb;
    final /* synthetic */ zzee zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzec(zzee zzeeVar, Activity activity, zzbz zzbzVar) {
        super(zzeeVar.zza, true);
        this.zzc = zzeeVar;
        this.zza = activity;
        this.zzb = zzbzVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public final void zza() {
        zzcc zzccVar = this.zzc.zza.zzj;
        l.h(zzccVar);
        zzccVar.onActivitySaveInstanceState(new b(this.zza), this.zzb, this.zzi);
    }
}
