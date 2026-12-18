package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzabp implements zzabk {
    public final int zza;
    public final int zzb;
    public final int zzc;

    private zzabp(int i10, int i11, int i12, int i13) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = i12;
    }

    public static zzabp zzb(zzen zzenVar) {
        int iZzg = zzenVar.zzg();
        zzenVar.zzG(8);
        int iZzg2 = zzenVar.zzg();
        int iZzg3 = zzenVar.zzg();
        zzenVar.zzG(4);
        int iZzg4 = zzenVar.zzg();
        zzenVar.zzG(12);
        return new zzabp(iZzg, iZzg2, iZzg3, iZzg4);
    }

    @Override // com.google.android.gms.internal.ads.zzabk
    public final int zza() {
        return 1751742049;
    }
}
