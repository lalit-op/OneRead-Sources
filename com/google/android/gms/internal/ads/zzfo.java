package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfo implements zzff {
    private zzgi zzb;
    private String zzc;
    private boolean zzf;
    private final zzgc zza = new zzgc();
    private int zzd = 8000;
    private int zze = 8000;

    public final zzfo zzb(boolean z10) {
        this.zzf = true;
        return this;
    }

    public final zzfo zzc(int i10) {
        this.zzd = i10;
        return this;
    }

    public final zzfo zzd(int i10) {
        this.zze = i10;
        return this;
    }

    public final zzfo zze(zzgi zzgiVar) {
        this.zzb = zzgiVar;
        return this;
    }

    public final zzfo zzf(String str) {
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzff
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final zzft zza() {
        zzft zzftVar = new zzft(this.zzc, this.zzd, this.zze, this.zzf, this.zza);
        zzgi zzgiVar = this.zzb;
        if (zzgiVar != null) {
            zzftVar.zzf(zzgiVar);
        }
        return zzftVar;
    }
}
