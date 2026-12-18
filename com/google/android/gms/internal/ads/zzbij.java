package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbij extends zzbil {
    private final sa.b zza;

    public zzbij(sa.b bVar) {
        this.zza = bVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbim
    public final void zzb(String str) {
        this.zza.onH5AdsEvent(str);
    }
}
