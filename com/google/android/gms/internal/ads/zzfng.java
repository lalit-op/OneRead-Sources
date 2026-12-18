package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfng implements zzfnv {
    public static zzfng zzc(char c4) {
        return new zzfnd(c4);
    }

    @Override // com.google.android.gms.internal.ads.zzfnv
    @Deprecated
    public final /* synthetic */ boolean zza(Object obj) {
        return zzb(((Character) obj).charValue());
    }

    public abstract boolean zzb(char c4);
}
