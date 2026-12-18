package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzhh implements zzjq {
    private final zzkt zza;
    private final zzhg zzb;
    private zzkn zzc;
    private zzjq zzd;
    private boolean zze = true;
    private boolean zzf;

    public zzhh(zzhg zzhgVar, zzdm zzdmVar) {
        this.zzb = zzhgVar;
        this.zza = new zzkt(zzdmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzjq
    public final long zza() {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    public final long zzb(boolean z10) {
        zzby zzbyVarZzc;
        zzkn zzknVar = this.zzc;
        if (zzknVar == null || zzknVar.zzM() || (!this.zzc.zzN() && (z10 || this.zzc.zzG()))) {
            this.zze = true;
            if (this.zzf) {
                this.zza.zzd();
            }
        } else {
            zzjq zzjqVar = this.zzd;
            zzjqVar.getClass();
            long jZza = zzjqVar.zza();
            if (!this.zze) {
                this.zza.zzb(jZza);
                zzbyVarZzc = zzjqVar.zzc();
                if (!zzbyVarZzc.equals(this.zza.zzc())) {
                    this.zza.zzg(zzbyVarZzc);
                    this.zzb.zza(zzbyVarZzc);
                }
            } else if (jZza < this.zza.zza()) {
                this.zza.zze();
            } else {
                this.zze = false;
                if (this.zzf) {
                    this.zza.zzd();
                }
                this.zza.zzb(jZza);
                zzbyVarZzc = zzjqVar.zzc();
                if (!zzbyVarZzc.equals(this.zza.zzc())) {
                    this.zza.zzg(zzbyVarZzc);
                    this.zzb.zza(zzbyVarZzc);
                }
            }
        }
        if (this.zze) {
            return this.zza.zza();
        }
        zzjq zzjqVar2 = this.zzd;
        zzjqVar2.getClass();
        return zzjqVar2.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzjq
    public final zzby zzc() {
        zzjq zzjqVar = this.zzd;
        return zzjqVar != null ? zzjqVar.zzc() : this.zza.zzc();
    }

    public final void zzd(zzkn zzknVar) {
        if (zzknVar == this.zzc) {
            this.zzd = null;
            this.zzc = null;
            this.zze = true;
        }
    }

    public final void zze(zzkn zzknVar) throws zzhj {
        zzjq zzjqVar;
        zzjq zzjqVarZzi = zzknVar.zzi();
        if (zzjqVarZzi == null || zzjqVarZzi == (zzjqVar = this.zzd)) {
            return;
        }
        if (zzjqVar != null) {
            throw zzhj.zzd(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.zzd = zzjqVarZzi;
        this.zzc = zzknVar;
        zzjqVarZzi.zzg(this.zza.zzc());
    }

    public final void zzf(long j10) {
        this.zza.zzb(j10);
    }

    @Override // com.google.android.gms.internal.ads.zzjq
    public final void zzg(zzby zzbyVar) {
        zzjq zzjqVar = this.zzd;
        if (zzjqVar != null) {
            zzjqVar.zzg(zzbyVar);
            zzbyVar = this.zzd.zzc();
        }
        this.zza.zzg(zzbyVar);
    }

    public final void zzh() {
        this.zzf = true;
        this.zza.zzd();
    }

    public final void zzi() {
        this.zzf = false;
        this.zza.zze();
    }
}
