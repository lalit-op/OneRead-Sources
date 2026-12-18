package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;
import xa.k;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcrg implements k {
    private final zzcvv zza;
    private final AtomicBoolean zzb = new AtomicBoolean(false);
    private final AtomicBoolean zzc = new AtomicBoolean(false);

    public zzcrg(zzcvv zzcvvVar) {
        this.zza = zzcvvVar;
    }

    private final void zzh() {
        if (this.zzc.get()) {
            return;
        }
        this.zzc.set(true);
        this.zza.zza();
    }

    @Override // xa.k
    public final void zzb() {
        this.zza.zzc();
    }

    @Override // xa.k
    public final void zzbF() {
    }

    @Override // xa.k
    public final void zzbo() {
    }

    @Override // xa.k
    public final void zzby() {
        zzh();
    }

    @Override // xa.k
    public final void zze() {
    }

    @Override // xa.k
    public final void zzf(int i10) {
        this.zzb.set(true);
        zzh();
    }

    public final boolean zzg() {
        return this.zzb.get();
    }
}
