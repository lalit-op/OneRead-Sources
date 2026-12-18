package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzajc {
    private final List zza;
    private final zzabb[] zzb;

    public zzajc(List list) {
        this.zza = list;
        this.zzb = new zzabb[list.size()];
    }

    public final void zza(long j10, zzen zzenVar) {
        if (zzenVar.zza() < 9) {
            return;
        }
        int iZze = zzenVar.zze();
        int iZze2 = zzenVar.zze();
        int iZzk = zzenVar.zzk();
        if (iZze == 434 && iZze2 == 1195456820 && iZzk == 3) {
            zzzh.zzb(j10, zzenVar, this.zzb);
        }
    }

    public final void zzb(zzzx zzzxVar, zzaiz zzaizVar) {
        for (int i10 = 0; i10 < this.zzb.length; i10++) {
            zzaizVar.zzc();
            zzabb zzabbVarZzv = zzzxVar.zzv(zzaizVar.zza(), 3);
            zzaf zzafVar = (zzaf) this.zza.get(i10);
            String str = zzafVar.zzm;
            boolean z10 = true;
            if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                z10 = false;
            }
            zzdl.zze(z10, "Invalid closed caption mime type provided: ".concat(String.valueOf(str)));
            zzad zzadVar = new zzad();
            zzadVar.zzH(zzaizVar.zzb());
            zzadVar.zzS(str);
            zzadVar.zzU(zzafVar.zze);
            zzadVar.zzK(zzafVar.zzd);
            zzadVar.zzu(zzafVar.zzE);
            zzadVar.zzI(zzafVar.zzo);
            zzabbVarZzv.zzk(zzadVar.zzY());
            this.zzb[i10] = zzabbVarZzv;
        }
    }
}
