package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class zzqp {
    private long zza;
    private long zzb;
    private boolean zzc;

    private final long zzd(long j10) {
        return Math.max(0L, ((this.zzb - 529) * 1000000) / j10) + this.zza;
    }

    public final long zza(zzaf zzafVar) {
        return zzd(zzafVar.zzA);
    }

    public final long zzb(zzaf zzafVar, zzgr zzgrVar) {
        if (this.zzb == 0) {
            this.zza = zzgrVar.zzd;
        }
        if (this.zzc) {
            return zzgrVar.zzd;
        }
        ByteBuffer byteBuffer = zzgrVar.zzb;
        byteBuffer.getClass();
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            i10 = (i10 << 8) | (byteBuffer.get(i11) & 255);
        }
        int iZzc = zzaao.zzc(i10);
        if (iZzc != -1) {
            long jZzd = zzd(zzafVar.zzA);
            this.zzb += (long) iZzc;
            return jZzd;
        }
        this.zzc = true;
        this.zzb = 0L;
        this.zza = zzgrVar.zzd;
        zzee.zze("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
        return zzgrVar.zzd;
    }

    public final void zzc() {
        this.zza = 0L;
        this.zzb = 0L;
        this.zzc = false;
    }
}
