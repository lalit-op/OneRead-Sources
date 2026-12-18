package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzfoc extends zzfof {
    final /* synthetic */ zzfod zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfoc(zzfod zzfodVar, zzfoh zzfohVar, CharSequence charSequence) {
        super(zzfohVar, charSequence);
        this.zza = zzfodVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfof
    public final int zzc(int i10) {
        return i10;
    }

    @Override // com.google.android.gms.internal.ads.zzfof
    public final int zzd(int i10) {
        int i11 = i10 + 4000;
        if (i11 < ((zzfof) this).zzb.length()) {
            return i11;
        }
        return -1;
    }
}
