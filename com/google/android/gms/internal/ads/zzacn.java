package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzacn implements zzzx {
    private final long zzb;
    private final zzzx zzc;

    public zzacn(long j10, zzzx zzzxVar) {
        this.zzb = j10;
        this.zzc = zzzxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzzx
    public final void zzC() {
        this.zzc.zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzzx
    public final void zzN(zzaax zzaaxVar) {
        this.zzc.zzN(new zzacm(this, zzaaxVar));
    }

    @Override // com.google.android.gms.internal.ads.zzzx
    public final zzabb zzv(int i10, int i11) {
        return this.zzc.zzv(i10, i11);
    }
}
