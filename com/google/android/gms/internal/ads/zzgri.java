package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzgri extends zzgrk {
    private zzgri() {
        super(null);
    }

    public /* synthetic */ zzgri(zzgrh zzgrhVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzgrk
    public final List zza(Object obj, long j10) {
        zzgqv zzgqvVar = (zzgqv) zzgtq.zzh(obj, j10);
        if (zzgqvVar.zzc()) {
            return zzgqvVar;
        }
        int size = zzgqvVar.size();
        zzgqv zzgqvVarZzd = zzgqvVar.zzd(size == 0 ? 10 : size + size);
        zzgtq.zzv(obj, j10, zzgqvVarZzd);
        return zzgqvVarZzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgrk
    public final void zzb(Object obj, long j10) {
        ((zzgqv) zzgtq.zzh(obj, j10)).zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzgrk
    public final void zzc(Object obj, Object obj2, long j10) {
        zzgqv zzgqvVarZzd = (zzgqv) zzgtq.zzh(obj, j10);
        zzgqv zzgqvVar = (zzgqv) zzgtq.zzh(obj2, j10);
        int size = zzgqvVarZzd.size();
        int size2 = zzgqvVar.size();
        if (size > 0 && size2 > 0) {
            if (!zzgqvVarZzd.zzc()) {
                zzgqvVarZzd = zzgqvVarZzd.zzd(size2 + size);
            }
            zzgqvVarZzd.addAll(zzgqvVar);
        }
        if (size > 0) {
            zzgqvVar = zzgqvVarZzd;
        }
        zzgtq.zzv(obj, j10, zzgqvVar);
    }
}
