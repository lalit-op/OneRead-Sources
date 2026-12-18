package com.google.android.gms.internal.ads;

import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzgpt extends zzgot {
    private static final Logger zza = Logger.getLogger(zzgpt.class.getName());
    private static final boolean zzb = zzgtq.zzA();
    public static final /* synthetic */ int zzf = 0;
    zzgpu zze;

    private zzgpt() {
    }

    public /* synthetic */ zzgpt(zzgps zzgpsVar) {
    }

    public static int zzA(zzgrw zzgrwVar, zzgsp zzgspVar) {
        int iZzat = ((zzgon) zzgrwVar).zzat(zzgspVar);
        return zzE(iZzat) + iZzat;
    }

    public static int zzB(int i10) {
        if (i10 > 4096) {
            return 4096;
        }
        return i10;
    }

    public static int zzC(String str) {
        int length;
        try {
            length = zzgtv.zze(str);
        } catch (zzgtu unused) {
            length = str.getBytes(zzgqw.zzb).length;
        }
        return zzE(length) + length;
    }

    public static int zzD(int i10) {
        return zzE(i10 << 3);
    }

    public static int zzE(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int zzF(long j10) {
        int i10;
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if (((-34359738368L) & j10) != 0) {
            j10 >>>= 28;
            i10 = 6;
        } else {
            i10 = 2;
        }
        if (((-2097152) & j10) != 0) {
            j10 >>>= 14;
            i10 += 2;
        }
        return (j10 & (-16384)) != 0 ? i10 + 1 : i10;
    }

    public static zzgpt zzG(byte[] bArr) {
        return new zzgpp(bArr, 0, bArr.length);
    }

    public static zzgpt zzH(OutputStream outputStream, int i10) {
        return new zzgpr(outputStream, i10);
    }

    public static int zzw(zzgpe zzgpeVar) {
        int iZzd = zzgpeVar.zzd();
        return zzE(iZzd) + iZzd;
    }

    @Deprecated
    public static int zzx(int i10, zzgrw zzgrwVar, zzgsp zzgspVar) {
        int iZzat = ((zzgon) zzgrwVar).zzat(zzgspVar);
        int iZzE = zzE(i10 << 3);
        return iZzE + iZzE + iZzat;
    }

    public static int zzy(int i10) {
        if (i10 >= 0) {
            return zzE(i10);
        }
        return 10;
    }

    public static int zzz(zzgrc zzgrcVar) {
        int iZza = zzgrcVar.zza();
        return zzE(iZza) + iZza;
    }

    public final void zzI() {
        if (zzb() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void zzJ(String str, zzgtu zzgtuVar) throws zzgpq {
        zza.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzgtuVar);
        byte[] bytes = str.getBytes(zzgqw.zzb);
        try {
            int length = bytes.length;
            zzs(length);
            zza(bytes, 0, length);
        } catch (IndexOutOfBoundsException e4) {
            throw new zzgpq(e4);
        }
    }

    public abstract void zzN();

    public abstract void zzO(byte b10);

    public abstract void zzP(int i10, boolean z10);

    public abstract void zzQ(int i10, zzgpe zzgpeVar);

    @Override // com.google.android.gms.internal.ads.zzgot
    public abstract void zza(byte[] bArr, int i10, int i11);

    public abstract int zzb();

    public abstract void zzh(int i10, int i11);

    public abstract void zzi(int i10);

    public abstract void zzj(int i10, long j10);

    public abstract void zzk(long j10);

    public abstract void zzl(int i10, int i11);

    public abstract void zzm(int i10);

    public abstract void zzn(int i10, zzgrw zzgrwVar, zzgsp zzgspVar);

    public abstract void zzo(int i10, String str);

    public abstract void zzq(int i10, int i11);

    public abstract void zzr(int i10, int i11);

    public abstract void zzs(int i10);

    public abstract void zzt(int i10, long j10);

    public abstract void zzu(long j10);
}
