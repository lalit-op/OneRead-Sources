package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import va.i;
import va.q;
import wa.k4;

/* JADX INFO: loaded from: classes2.dex */
final class zzebh implements zzdee {
    private final zzbzg zza;
    private final zzfut zzb;
    private final zzeyc zzc;
    private final zzcei zzd;
    private final zzeyx zze;
    private final zzbhr zzf;
    private final boolean zzg;

    public zzebh(zzbzg zzbzgVar, zzfut zzfutVar, zzeyc zzeycVar, zzcei zzceiVar, zzeyx zzeyxVar, boolean z10, zzbhr zzbhrVar) {
        this.zza = zzbzgVar;
        this.zzb = zzfutVar;
        this.zzc = zzeycVar;
        this.zzd = zzceiVar;
        this.zze = zzeyxVar;
        this.zzg = z10;
        this.zzf = zzbhrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdee
    public final void zza(boolean z10, Context context, zzcvb zzcvbVar) {
        int i10;
        zzcnv zzcnvVar = (zzcnv) zzfuj.zzp(this.zzb);
        this.zzd.zzan(true);
        boolean zZze = this.zzg ? this.zzf.zze(true) : true;
        boolean z11 = this.zzg;
        i iVar = new i(zZze, true, z11 ? this.zzf.zzd() : false, z11 ? this.zzf.zza() : 0.0f, z10, this.zzc.zzP, false);
        if (zzcvbVar != null) {
            zzcvbVar.zzf();
        }
        rb.a aVar = q.B.f17159b;
        zzddt zzddtVarZzg = zzcnvVar.zzg();
        zzcei zzceiVar = this.zzd;
        int i11 = this.zzc.zzR;
        if (i11 == -1) {
            k4 k4Var = this.zze.zzj;
            if (k4Var != null) {
                int i12 = k4Var.f17707a;
                if (i12 == 1) {
                    i10 = 7;
                } else if (i12 == 2) {
                    i10 = 6;
                }
            }
            zzbza.zze("Error setting app open orientation; no targeting orientation available.");
            i11 = this.zzc.zzR;
            i10 = i11;
        } else {
            i10 = i11;
        }
        zzbzg zzbzgVar = this.zza;
        zzeyc zzeycVar = this.zzc;
        String str = zzeycVar.zzC;
        zzeyh zzeyhVar = zzeycVar.zzt;
        rb.a.v0(context, new AdOverlayInfoParcel(zzddtVarZzg, zzceiVar, i10, zzbzgVar, str, iVar, zzeyhVar.zzb, zzeyhVar.zza, this.zze.zzf, zzcvbVar), true);
    }
}
