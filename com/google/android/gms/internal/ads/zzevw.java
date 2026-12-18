package com.google.android.gms.internal.ads;

import android.content.Context;
import va.q;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzevw implements zzgwy {
    private final zzgxl zza;
    private final zzgxl zzb;
    private final zzgxl zzc;

    public zzevw(zzgxl zzgxlVar, zzgxl zzgxlVar2, zzgxl zzgxlVar3) {
        this.zza = zzgxlVar;
        this.zzb = zzgxlVar2;
        this.zzc = zzgxlVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzevt zzb() {
        Context context = (Context) this.zza.zzb();
        zzfaf zzfafVar = (zzfaf) this.zzb.zzb();
        zzfax zzfaxVar = (zzfax) this.zzc.zzb();
        zzbaj zzbajVar = zzbar.zzfT;
        u uVar = u.d;
        zzbyd zzbydVarZzh = ((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() ? q.B.f17163g.zzh().zzh() : q.B.f17163g.zzh().zzi();
        boolean z10 = false;
        if (zzbydVarZzh != null && zzbydVarZzh.zzh()) {
            z10 = true;
        }
        if (((Integer) uVar.f17802c.zzb(zzbar.zzfV)).intValue() > 0) {
            if (!((Boolean) uVar.f17802c.zzb(zzbar.zzfS)).booleanValue() || z10) {
                zzfaw zzfawVarZza = zzfaxVar.zza(zzfan.Rewarded, context, zzfafVar, new zzeux(new zzeuu()));
                zzevj zzevjVar = new zzevj(new zzevi());
                zzfaj zzfajVar = zzfawVarZza.zza;
                zzfuu zzfuuVar = zzbzn.zza;
                return new zzeuz(zzevjVar, new zzevf(zzfajVar, zzfuuVar), zzfawVarZza.zzb, zzfawVarZza.zza.zza().zzf, zzfuuVar);
            }
        }
        return new zzevi();
    }
}
