package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import va.i;
import va.q;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
final class zzecw implements zzdee {
    private final Context zza;
    private final zzbzg zzb;
    private final zzfut zzc;
    private final zzeyc zzd;
    private final zzcei zze;
    private final zzeyx zzf;
    private final zzbhr zzg;
    private final boolean zzh;

    public zzecw(Context context, zzbzg zzbzgVar, zzfut zzfutVar, zzeyc zzeycVar, zzcei zzceiVar, zzeyx zzeyxVar, boolean z10, zzbhr zzbhrVar) {
        this.zza = context;
        this.zzb = zzbzgVar;
        this.zzc = zzfutVar;
        this.zzd = zzeycVar;
        this.zze = zzceiVar;
        this.zzf = zzeyxVar;
        this.zzg = zzbhrVar;
        this.zzh = z10;
    }

    @Override // com.google.android.gms.internal.ads.zzdee
    public final void zza(boolean z10, Context context, zzcvb zzcvbVar) {
        zzdcw zzdcwVar = (zzdcw) zzfuj.zzp(this.zzc);
        this.zze.zzan(true);
        boolean zZze = this.zzh ? this.zzg.zze(false) : false;
        h1 h1Var = q.B.f17160c;
        boolean zD = h1.d(this.zza);
        boolean z11 = this.zzh;
        i iVar = new i(zZze, zD, z11 ? this.zzg.zzd() : false, z11 ? this.zzg.zza() : 0.0f, z10, this.zzd.zzP, false);
        if (zzcvbVar != null) {
            zzcvbVar.zzf();
        }
        zzddt zzddtVarZzh = zzdcwVar.zzh();
        zzcei zzceiVar = this.zze;
        zzeyc zzeycVar = this.zzd;
        int i10 = zzeycVar.zzR;
        zzbzg zzbzgVar = this.zzb;
        String str = zzeycVar.zzC;
        zzeyh zzeyhVar = zzeycVar.zzt;
        rb.a.v0(context, new AdOverlayInfoParcel(zzddtVarZzh, zzceiVar, i10, zzbzgVar, str, iVar, zzeyhVar.zzb, zzeyhVar.zza, this.zzf.zzf, zzcvbVar), true);
    }
}
