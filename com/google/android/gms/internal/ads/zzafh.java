package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzafh extends zzafj {
    public final long zza;
    public final List zzb;
    public final List zzc;

    public zzafh(int i10, long j10) {
        super(i10);
        this.zza = j10;
        this.zzb = new ArrayList();
        this.zzc = new ArrayList();
    }

    @Override // com.google.android.gms.internal.ads.zzafj
    public final String toString() {
        return zzafj.zzf(this.zzd) + " leaves: " + Arrays.toString(this.zzb.toArray()) + " containers: " + Arrays.toString(this.zzc.toArray());
    }

    public final zzafh zza(int i10) {
        int size = this.zzc.size();
        for (int i11 = 0; i11 < size; i11++) {
            zzafh zzafhVar = (zzafh) this.zzc.get(i11);
            if (zzafhVar.zzd == i10) {
                return zzafhVar;
            }
        }
        return null;
    }

    public final zzafi zzb(int i10) {
        int size = this.zzb.size();
        for (int i11 = 0; i11 < size; i11++) {
            zzafi zzafiVar = (zzafi) this.zzb.get(i11);
            if (zzafiVar.zzd == i10) {
                return zzafiVar;
            }
        }
        return null;
    }

    public final void zzc(zzafh zzafhVar) {
        this.zzc.add(zzafhVar);
    }

    public final void zzd(zzafi zzafiVar) {
        this.zzb.add(zzafiVar);
    }
}
