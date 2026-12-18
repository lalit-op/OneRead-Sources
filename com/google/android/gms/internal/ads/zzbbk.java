package com.google.android.gms.internal.ads;

import android.view.View;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbbk extends zzbbl {
    private final va.f zza;
    private final String zzb;
    private final String zzc;

    public zzbbk(va.f fVar, String str, String str2) {
        this.zza = fVar;
        this.zzb = str;
        this.zzc = str2;
    }

    @Override // com.google.android.gms.internal.ads.zzbbm
    public final String zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbbm
    public final String zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzbbm
    public final void zzd(sb.a aVar) {
        if (aVar == null) {
            return;
        }
        this.zza.zza((View) sb.b.I(aVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbbm
    public final void zze() {
        this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbbm
    public final void zzf() {
        this.zza.zzc();
    }
}
