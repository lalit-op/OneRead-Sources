package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfa implements zzfg {
    private final boolean zza;
    private final ArrayList zzb = new ArrayList(1);
    private int zzc;
    private zzfl zzd;

    public zzfa(boolean z10) {
        this.zza = z10;
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public /* synthetic */ Map zze() {
        return Collections.emptyMap();
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final void zzf(zzgi zzgiVar) {
        zzgiVar.getClass();
        if (this.zzb.contains(zzgiVar)) {
            return;
        }
        this.zzb.add(zzgiVar);
        this.zzc++;
    }

    public final void zzg(int i10) {
        zzfl zzflVar = this.zzd;
        int i11 = zzew.zza;
        for (int i12 = 0; i12 < this.zzc; i12++) {
            ((zzgi) this.zzb.get(i12)).zza(this, zzflVar, this.zza, i10);
        }
    }

    public final void zzh() {
        zzfl zzflVar = this.zzd;
        int i10 = zzew.zza;
        for (int i11 = 0; i11 < this.zzc; i11++) {
            ((zzgi) this.zzb.get(i11)).zzb(this, zzflVar, this.zza);
        }
        this.zzd = null;
    }

    public final void zzi(zzfl zzflVar) {
        for (int i10 = 0; i10 < this.zzc; i10++) {
            ((zzgi) this.zzb.get(i10)).zzc(this, zzflVar, this.zza);
        }
    }

    public final void zzj(zzfl zzflVar) {
        this.zzd = zzflVar;
        for (int i10 = 0; i10 < this.zzc; i10++) {
            ((zzgi) this.zzb.get(i10)).zzd(this, zzflVar, this.zza);
        }
    }
}
