package com.google.android.gms.internal.ads;

import va.q;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
final class zzezf implements zzfuf {
    final /* synthetic */ zzcei zza;
    final /* synthetic */ zzfff zzb;
    final /* synthetic */ zzeaf zzc;

    public zzezf(zzcei zzceiVar, zzfff zzfffVar, zzeaf zzeafVar) {
        this.zza = zzceiVar;
        this.zzb = zzfffVar;
        this.zzc = zzeafVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zza(Throwable th2) {
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0057  */
    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zzb(Object obj) {
        int i10;
        String str = (String) obj;
        if (!this.zza.zzD().zzaj) {
            this.zzb.zzc(str, null);
            return;
        }
        q qVar = q.B;
        qVar.f17166j.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = this.zza.zzP().zzb;
        if (qVar.f17163g.zzx(this.zza.getContext())) {
            i10 = 2;
        } else {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzfQ)).booleanValue() && this.zza.zzD().zzT) {
                i10 = 2;
            } else {
                i10 = 1;
            }
        }
        this.zzc.zzd(new zzeah(jCurrentTimeMillis, str2, str, i10));
    }
}
