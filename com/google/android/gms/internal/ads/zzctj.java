package com.google.android.gms.internal.ads;

import android.content.Context;
import ya.o;

/* JADX INFO: loaded from: classes2.dex */
public final class zzctj implements zzgwy {
    private final zzgxl zza;
    private final zzgxl zzb;
    private final zzgxl zzc;

    public zzctj(zzgxl zzgxlVar, zzgxl zzgxlVar2, zzgxl zzgxlVar3) {
        this.zza = zzgxlVar;
        this.zzb = zzgxlVar2;
        this.zzc = zzgxlVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    public final /* bridge */ /* synthetic */ Object zzb() {
        final Context context = (Context) this.zza.zzb();
        final zzbzg zzbzgVarZza = ((zzcgu) this.zzb).zza();
        final zzeyx zzeyxVarZza = ((zzcuf) this.zzc).zza();
        return new zzfnj() { // from class: com.google.android.gms.internal.ads.zzcti
            @Override // com.google.android.gms.internal.ads.zzfnj
            public final Object apply(Object obj) {
                Context context2 = context;
                zzbzg zzbzgVar = zzbzgVarZza;
                zzeyx zzeyxVar = zzeyxVarZza;
                zzeyc zzeycVar = (zzeyc) obj;
                o oVar = new o(context2);
                oVar.f19194c = zzeycVar.zzC;
                oVar.f19196f = zzeycVar.zzD.toString();
                oVar.f19195e = zzbzgVar.zza;
                oVar.d = zzeyxVar.zzf;
                return oVar;
            }
        };
    }
}
