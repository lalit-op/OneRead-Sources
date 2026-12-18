package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
final class zzbyb {
    final /* synthetic */ zzbyc zza;
    private long zzb = -1;
    private long zzc = -1;

    public zzbyb(zzbyc zzbycVar) {
        this.zza = zzbycVar;
    }

    public final long zza() {
        return this.zzc;
    }

    public final Bundle zzb() {
        Bundle bundle = new Bundle();
        bundle.putLong("topen", this.zzb);
        bundle.putLong("tclose", this.zzc);
        return bundle;
    }

    public final void zzc() {
        this.zzc = this.zza.zza.a();
    }

    public final void zzd() {
        this.zzb = this.zza.zza.a();
    }
}
