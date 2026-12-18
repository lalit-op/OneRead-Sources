package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzarp extends zzasm {
    private final long zzi;

    public zzarp(zzaqx zzaqxVar, String str, String str2, zzamv zzamvVar, long j10, int i10, int i11) {
        super(zzaqxVar, "xTgGP9w4lMQ/WjLtAFn2v1JjPdma/PcJXQX8pyq+xajYX2HDrjKBZ5k/anX+M/Bo", "vRn7geI+WCeFJoZ7qQQ1ZFwlsU3+f9F9Kf66GT9NZts=", zzamvVar, i10, 25);
        this.zzi = j10;
    }

    @Override // com.google.android.gms.internal.ads.zzasm
    public final void zza() {
        long jLongValue = ((Long) this.zzf.invoke(null, new Object[0])).longValue();
        synchronized (this.zze) {
            this.zze.zzt(jLongValue);
            long j10 = this.zzi;
            if (j10 != 0) {
                this.zze.zzT(jLongValue - j10);
                this.zze.zzU(this.zzi);
            }
        }
    }
}
