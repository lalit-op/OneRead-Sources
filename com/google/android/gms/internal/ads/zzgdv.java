package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzgdv {
    private final Class zza;
    private final Class zzb;

    public /* synthetic */ zzgdv(Class cls, Class cls2, zzgdu zzgduVar) {
        this.zza = cls;
        this.zzb = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgdv)) {
            return false;
        }
        zzgdv zzgdvVar = (zzgdv) obj;
        return zzgdvVar.zza.equals(this.zza) && zzgdvVar.zzb.equals(this.zzb);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb});
    }

    public final String toString() {
        return alldocumentreader.office.viewer.filereader.utils.d.d(this.zza.getSimpleName(), " with primitive type: ", this.zzb.getSimpleName());
    }
}
