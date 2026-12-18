package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzccf {
    private long zza;

    public final long zza(ByteBuffer byteBuffer) {
        zzame zzameVar;
        zzamd zzamdVar;
        long j10 = this.zza;
        if (j10 > 0) {
            return j10;
        }
        try {
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.flip();
            Iterator it = new zzalz(new zzcce(byteBufferDuplicate), zzcch.zzb).zze().iterator();
            while (true) {
                zzameVar = null;
                if (!it.hasNext()) {
                    zzamdVar = null;
                    break;
                }
                zzamb zzambVar = (zzamb) it.next();
                if (zzambVar instanceof zzamd) {
                    zzamdVar = (zzamd) zzambVar;
                    break;
                }
            }
            for (zzamb zzambVar2 : zzamdVar.zze()) {
                if (zzambVar2 instanceof zzame) {
                    zzameVar = (zzame) zzambVar2;
                    break;
                }
            }
            long jZzd = (zzameVar.zzd() * 1000) / zzameVar.zze();
            this.zza = jZzd;
            return jZzd;
        } catch (IOException | RuntimeException unused) {
            return 0L;
        }
    }
}
