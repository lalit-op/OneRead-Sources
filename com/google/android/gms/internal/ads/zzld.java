package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes2.dex */
public final class zzld {
    private final zzaa zza;
    private final SparseArray zzb;

    public zzld(zzaa zzaaVar, SparseArray sparseArray) {
        this.zza = zzaaVar;
        SparseArray sparseArray2 = new SparseArray(zzaaVar.zzb());
        for (int i10 = 0; i10 < zzaaVar.zzb(); i10++) {
            int iZza = zzaaVar.zza(i10);
            zzlc zzlcVar = (zzlc) sparseArray.get(iZza);
            zzlcVar.getClass();
            sparseArray2.append(iZza, zzlcVar);
        }
        this.zzb = sparseArray2;
    }

    public final int zza(int i10) {
        return this.zza.zza(i10);
    }

    public final int zzb() {
        return this.zza.zzb();
    }

    public final zzlc zzc(int i10) {
        zzlc zzlcVar = (zzlc) this.zzb.get(i10);
        zzlcVar.getClass();
        return zzlcVar;
    }

    public final boolean zzd(int i10) {
        return this.zza.zzc(i10);
    }
}
