package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzoe extends Exception {
    public final int zza;
    public final boolean zzb;
    public final zzaf zzc;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzoe(int i10, int i11, int i12, int i13, zzaf zzafVar, boolean z10, Exception exc) {
        StringBuilder sbJ = a.a.j("AudioTrack init failed ", i10, " Config(", i11, ", ");
        sbJ.append(i12);
        sbJ.append(", ");
        sbJ.append(i13);
        sbJ.append(")");
        sbJ.append(true != z10 ? "" : " (recoverable)");
        super(sbJ.toString(), exc);
        this.zza = i10;
        this.zzb = z10;
        this.zzc = zzafVar;
    }
}
