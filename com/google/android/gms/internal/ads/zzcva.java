package com.google.android.gms.internal.ads;

import java.util.Set;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcva extends zzczy implements zzcus {
    public zzcva(Set set) {
        super(set);
    }

    @Override // com.google.android.gms.internal.ads.zzcus
    public final void zza(final r2 r2Var) {
        zzp(new zzczx() { // from class: com.google.android.gms.internal.ads.zzcux
            @Override // com.google.android.gms.internal.ads.zzczx
            public final void zza(Object obj) {
                ((zzcve) obj).zzk(r2Var);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcus
    public final void zzb() {
        zzp(new zzczx() { // from class: com.google.android.gms.internal.ads.zzcuy
            @Override // com.google.android.gms.internal.ads.zzczx
            public final void zza(Object obj) {
                ((zzcve) obj).zzk(zzezx.zzd(11, null, null));
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcus
    public final void zzc(final zzded zzdedVar) {
        zzp(new zzczx() { // from class: com.google.android.gms.internal.ads.zzcuz
            @Override // com.google.android.gms.internal.ads.zzczx
            public final void zza(Object obj) {
                ((zzcve) obj).zzk(zzezx.zzd(12, zzdedVar.getMessage(), null));
            }
        });
    }
}
