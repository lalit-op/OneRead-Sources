package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzaev {
    private final zzen zza = new zzen(8);
    private int zzb;

    private final long zzb(zzzv zzzvVar) {
        zzzk zzzkVar = (zzzk) zzzvVar;
        int i10 = 0;
        zzzkVar.zzm(this.zza.zzH(), 0, 1, false);
        int i11 = this.zza.zzH()[0] & 255;
        if (i11 == 0) {
            return Long.MIN_VALUE;
        }
        int i12 = 128;
        int i13 = 0;
        while ((i11 & i12) == 0) {
            i12 >>= 1;
            i13++;
        }
        int i14 = i11 & (~i12);
        zzzkVar.zzm(this.zza.zzH(), 1, i13, false);
        while (i10 < i13) {
            i10++;
            i14 = (this.zza.zzH()[i10] & 255) + (i14 << 8);
        }
        this.zzb = i13 + 1 + this.zzb;
        return i14;
    }

    public final boolean zza(zzzv zzzvVar) throws EOFException, InterruptedIOException {
        long jZzd = zzzvVar.zzd();
        long j10 = 1024;
        if (jZzd != -1 && jZzd <= 1024) {
            j10 = jZzd;
        }
        zzzk zzzkVar = (zzzk) zzzvVar;
        zzzkVar.zzm(this.zza.zzH(), 0, 4, false);
        long jZzs = this.zza.zzs();
        this.zzb = 4;
        while (jZzs != 440786851) {
            int i10 = (int) j10;
            int i11 = this.zzb + 1;
            this.zzb = i11;
            if (i11 == i10) {
                return false;
            }
            zzzkVar.zzm(this.zza.zzH(), 0, 1, false);
            jZzs = ((jZzs << 8) & (-256)) | ((long) (this.zza.zzH()[0] & 255));
        }
        long jZzb = zzb(zzzvVar);
        long j11 = this.zzb;
        if (jZzb != Long.MIN_VALUE && (jZzd == -1 || j11 + jZzb < jZzd)) {
            while (true) {
                long j12 = this.zzb;
                long j13 = j11 + jZzb;
                if (j12 < j13) {
                    if (zzb(zzzvVar) == Long.MIN_VALUE) {
                        return false;
                    }
                    long jZzb2 = zzb(zzzvVar);
                    if (jZzb2 < 0) {
                        return false;
                    }
                    if (jZzb2 != 0) {
                        int i12 = (int) jZzb2;
                        zzzkVar.zzl(i12, false);
                        this.zzb += i12;
                    }
                } else if (j12 == j13) {
                    return true;
                }
            }
        }
        return false;
    }
}
