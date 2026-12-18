package com.google.android.gms.internal.ads;

import va.q;
import ya.v;

/* JADX INFO: loaded from: classes2.dex */
final class zzbyf extends v {
    final /* synthetic */ zzbyj zza;

    public zzbyf(zzbyj zzbyjVar) {
        this.zza = zzbyjVar;
    }

    @Override // ya.v
    public final void zza() {
        zzbyj zzbyjVar = this.zza;
        zzbax zzbaxVar = new zzbax(zzbyjVar.zze, zzbyjVar.zzf.zza);
        synchronized (this.zza.zza) {
            try {
                zzbba zzbbaVar = q.B.f17168l;
                zzbba.zza(this.zza.zzh, zzbaxVar);
            } catch (IllegalArgumentException e4) {
                zzbza.zzk("Cannot config CSI reporter.", e4);
            }
        }
    }
}
