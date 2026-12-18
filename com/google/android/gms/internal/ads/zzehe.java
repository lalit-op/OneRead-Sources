package com.google.android.gms.internal.ads;

import android.content.Context;
import ra.g;
import wa.a0;
import wa.e4;
import wa.g0;
import wa.i0;
import wa.y0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzehe extends i0 {
    final zzeyv zza;
    final zzdgr zzb;
    private final Context zzc;
    private final zzcgd zzd;
    private a0 zze;

    public zzehe(zzcgd zzcgdVar, Context context, String str) {
        zzeyv zzeyvVar = new zzeyv();
        this.zza = zzeyvVar;
        this.zzb = new zzdgr();
        this.zzd = zzcgdVar;
        zzeyvVar.zzs(str);
        this.zzc = context;
    }

    @Override // wa.j0
    public final g0 zze() {
        zzdgt zzdgtVarZzg = this.zzb.zzg();
        this.zza.zzB(zzdgtVarZzg.zzi());
        this.zza.zzC(zzdgtVarZzg.zzh());
        zzeyv zzeyvVar = this.zza;
        if (zzeyvVar.zzg() == null) {
            zzeyvVar.zzr(e4.t());
        }
        return new zzehf(this.zzc, this.zzd, this.zza, zzdgtVarZzg, this.zze);
    }

    @Override // wa.j0
    public final void zzf(zzbev zzbevVar) {
        this.zzb.zza(zzbevVar);
    }

    @Override // wa.j0
    public final void zzg(zzbey zzbeyVar) {
        this.zzb.zzb(zzbeyVar);
    }

    @Override // wa.j0
    public final void zzh(String str, zzbfe zzbfeVar, zzbfb zzbfbVar) {
        this.zzb.zzc(str, zzbfeVar, zzbfbVar);
    }

    @Override // wa.j0
    public final void zzi(zzbkg zzbkgVar) {
        this.zzb.zzd(zzbkgVar);
    }

    @Override // wa.j0
    public final void zzj(zzbfi zzbfiVar, e4 e4Var) {
        this.zzb.zze(zzbfiVar);
        this.zza.zzr(e4Var);
    }

    @Override // wa.j0
    public final void zzk(zzbfl zzbflVar) {
        this.zzb.zzf(zzbflVar);
    }

    @Override // wa.j0
    public final void zzl(a0 a0Var) {
        this.zze = a0Var;
    }

    @Override // wa.j0
    public final void zzm(ra.a aVar) {
        this.zza.zzq(aVar);
    }

    @Override // wa.j0
    public final void zzn(zzbjx zzbjxVar) {
        this.zza.zzv(zzbjxVar);
    }

    @Override // wa.j0
    public final void zzo(zzbdl zzbdlVar) {
        this.zza.zzA(zzbdlVar);
    }

    @Override // wa.j0
    public final void zzp(g gVar) {
        this.zza.zzD(gVar);
    }

    @Override // wa.j0
    public final void zzq(y0 y0Var) {
        this.zza.zzQ(y0Var);
    }
}
