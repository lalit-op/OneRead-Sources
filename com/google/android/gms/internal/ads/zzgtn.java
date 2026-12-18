package com.google.android.gms.internal.ads;

import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class zzgtn extends zzgtp {
    public zzgtn(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.ads.zzgtp
    public final byte zza(long j10) {
        return Memory.peekByte((int) j10);
    }

    @Override // com.google.android.gms.internal.ads.zzgtp
    public final double zzb(Object obj, long j10) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.ads.zzgtp
    public final float zzc(Object obj, long j10) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j10));
    }

    @Override // com.google.android.gms.internal.ads.zzgtp
    public final void zzd(long j10, byte[] bArr, long j11, long j12) {
        Memory.peekByteArray((int) j10, bArr, (int) j11, (int) j12);
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.ads.zzgtq.zzk(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.ads.zzgtq.zzl(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to replace arg (r3v0 'z' boolean A[IMMUTABLE_TYPE, METHOD_ARGUMENT]) for method inline: com.google.android.gms.internal.ads.zzgtq.zzk(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z' boolean)' in method call: com.google.android.gms.internal.ads.zzgtq.zzl(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.ads.zzgtp
    public final void zze(Object obj, long j10, boolean z10) {
        if (zzgtq.zzb) {
            zzgtq.zzk(obj, j10, z10);
        } else {
            zzgtq.zzl(obj, j10, z10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgtp
    public final void zzf(Object obj, long j10, byte b10) {
        if (zzgtq.zzb) {
            zzgtq.zzG(obj, j10, b10);
        } else {
            zzgtq.zzH(obj, j10, b10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgtp
    public final void zzg(Object obj, long j10, double d) {
        this.zza.putLong(obj, j10, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.ads.zzgtp
    public final void zzh(Object obj, long j10, float f10) {
        this.zza.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.ads.zzgtp
    public final boolean zzi(Object obj, long j10) {
        return zzgtq.zzb ? zzgtq.zzw(obj, j10) : zzgtq.zzx(obj, j10);
    }
}
