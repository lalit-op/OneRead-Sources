package com.google.android.gms.internal.ads;

import android.view.View;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzasj extends zzasm {
    private final View zzi;

    public zzasj(zzaqx zzaqxVar, String str, String str2, zzamv zzamvVar, int i10, int i11, View view) {
        super(zzaqxVar, "5jsrpffMyqRCbSKE996yDJ4IoI5qc646KRWjOLMSbw18UnvhA6jyNpaXxK5q8Rhj", "83UKU58KVDl1XjXA/sXoYfPwdBBAdREF/fSwIBsg4EE=", zzamvVar, i10, 57);
        this.zzi = view;
    }

    @Override // com.google.android.gms.internal.ads.zzasm
    public final void zza() {
        if (this.zzi != null) {
            zzbaj zzbajVar = zzbar.zzcV;
            u uVar = u.d;
            Boolean bool = (Boolean) uVar.f17802c.zzb(zzbajVar);
            Boolean bool2 = (Boolean) uVar.f17802c.zzb(zzbar.zzjl);
            zzarc zzarcVar = new zzarc((String) this.zzf.invoke(null, this.zzi, this.zzb.zzb().getResources().getDisplayMetrics(), bool, bool2));
            zzanq zzanqVarZza = zzanr.zza();
            zzanqVarZza.zzb(zzarcVar.zza.longValue());
            zzanqVarZza.zzd(zzarcVar.zzb.longValue());
            zzanqVarZza.zze(zzarcVar.zzc.longValue());
            if (bool2.booleanValue()) {
                zzanqVarZza.zzc(zzarcVar.zze.longValue());
            }
            if (bool.booleanValue()) {
                zzanqVarZza.zza(zzarcVar.zzd.longValue());
            }
            this.zze.zzY((zzanr) zzanqVarZza.zzal());
        }
    }
}
