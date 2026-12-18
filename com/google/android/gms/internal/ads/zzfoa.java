package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzfoa extends zzfof {
    final /* synthetic */ zzfob zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfoa(zzfob zzfobVar, zzfoh zzfohVar, CharSequence charSequence) {
        super(zzfohVar, charSequence);
        this.zza = zzfobVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfof
    public final int zzc(int i10) {
        return i10 + 1;
    }

    @Override // com.google.android.gms.internal.ads.zzfof
    public final int zzd(int i10) {
        zzfng zzfngVar = this.zza.zza;
        CharSequence charSequence = ((zzfof) this).zzb;
        int length = charSequence.length();
        zzfnu.zzb(i10, length, "index");
        while (i10 < length) {
            if (zzfngVar.zzb(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }
}
