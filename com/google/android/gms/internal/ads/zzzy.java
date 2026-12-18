package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.InterruptedIOException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes2.dex */
public final class zzzy {
    public static int zza(zzzv zzzvVar, byte[] bArr, int i10, int i11) {
        int i12 = 0;
        while (i12 < i11) {
            int iZzb = zzzvVar.zzb(bArr, i10 + i12, i11 - i12);
            if (iZzb == -1) {
                break;
            }
            i12 += iZzb;
        }
        return i12;
    }

    @Pure
    public static void zzb(boolean z10, String str) throws zzbu {
        if (!z10) {
            throw zzbu.zza(str, null);
        }
    }

    public static boolean zzc(zzzv zzzvVar, byte[] bArr, int i10, int i11, boolean z10) throws EOFException {
        try {
            return zzzvVar.zzm(bArr, 0, i11, z10);
        } catch (EOFException e4) {
            if (z10) {
                return false;
            }
            throw e4;
        }
    }

    public static boolean zzd(zzzv zzzvVar, byte[] bArr, int i10, int i11) throws InterruptedIOException {
        try {
            ((zzzk) zzzvVar).zzn(bArr, i10, i11, false);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean zze(zzzv zzzvVar, int i10) throws InterruptedIOException {
        try {
            ((zzzk) zzzvVar).zzo(i10, false);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
