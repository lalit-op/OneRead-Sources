package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
final class zzaol {
    static boolean zza = false;
    private static MessageDigest zzc;
    private static final Object zzd = new Object();
    private static final Object zze = new Object();
    static final CountDownLatch zzb = new CountDownLatch(1);

    public static String zza(zzans zzansVar, String str) throws GeneralSecurityException {
        byte[] bArrZzg;
        zzgqm zzgqmVarZzal;
        byte[] bArrZzax = zzansVar.zzax();
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzcO)).booleanValue()) {
            Vector vectorZzb = zzb(bArrZzax, FunctionEval.FunctionID.EXTERNAL_FUNC);
            if (vectorZzb == null || vectorZzb.size() == 0) {
                bArrZzg = zzg(zzf(4096).zzax(), str, true);
            } else {
                zzaoe zzaoeVarZza = zzaof.zza();
                int size = vectorZzb.size();
                for (int i10 = 0; i10 < size; i10++) {
                    zzaoeVarZza.zza(zzgpe.zzv(zzg((byte[]) vectorZzb.get(i10), str, false)));
                }
                zzaoeVarZza.zzb(zzgpe.zzv(zze(bArrZzax)));
                zzgqmVarZzal = zzaoeVarZza.zzal();
            }
            return zzaoh.zza(bArrZzg, true);
        }
        if (zzaqz.zza == null) {
            throw new GeneralSecurityException();
        }
        byte[] bArrZza = zzaqz.zza.zza(bArrZzax, str != null ? str.getBytes() : new byte[0]);
        zzaoe zzaoeVarZza2 = zzaof.zza();
        zzaoeVarZza2.zza(zzgpe.zzv(bArrZza));
        zzaoeVarZza2.zzc(3);
        zzgqmVarZzal = zzaoeVarZza2.zzal();
        bArrZzg = ((zzaof) zzgqmVarZzal).zzax();
        return zzaoh.zza(bArrZzg, true);
    }

    public static Vector zzb(byte[] bArr, int i10) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return null;
        }
        int i11 = length + 254;
        Vector vector = new Vector();
        for (int i12 = 0; i12 < i11 / FunctionEval.FunctionID.EXTERNAL_FUNC; i12++) {
            int i13 = i12 * FunctionEval.FunctionID.EXTERNAL_FUNC;
            try {
                int length2 = bArr.length;
                if (length2 - i13 > 255) {
                    length2 = i13 + FunctionEval.FunctionID.EXTERNAL_FUNC;
                }
                vector.add(Arrays.copyOfRange(bArr, i13, length2));
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }
        return vector;
    }

    public static void zzd() {
        synchronized (zze) {
            if (!zza) {
                zza = true;
                new Thread(new zzaok(null)).start();
            }
        }
    }

    public static byte[] zze(byte[] bArr) {
        byte[] bArrDigest;
        MessageDigest messageDigest;
        synchronized (zzd) {
            zzd();
            MessageDigest messageDigest2 = null;
            try {
                if (zzb.await(2L, TimeUnit.SECONDS) && (messageDigest = zzc) != null) {
                    messageDigest2 = messageDigest;
                }
            } catch (InterruptedException unused) {
            }
            if (messageDigest2 == null) {
                throw new NoSuchAlgorithmException("Cannot compute hash");
            }
            messageDigest2.reset();
            messageDigest2.update(bArr);
            bArrDigest = zzc.digest();
        }
        return bArrDigest;
    }

    public static zzans zzf(int i10) {
        zzamv zzamvVarZza = zzans.zza();
        zzamvVarZza.zzD(4096L);
        return (zzans) zzamvVarZza.zzal();
    }

    private static byte[] zzg(byte[] bArr, String str, boolean z10) {
        ByteBuffer byteBufferPut;
        int length = bArr.length;
        int i10 = true != z10 ? FunctionEval.FunctionID.EXTERNAL_FUNC : UnknownRecord.PHONETICPR_00EF;
        if (length > i10) {
            bArr = zzf(4096).zzax();
        }
        int length2 = bArr.length;
        if (length2 < i10) {
            byte[] bArr2 = new byte[i10 - length2];
            new SecureRandom().nextBytes(bArr2);
            byteBufferPut = ByteBuffer.allocate(i10 + 1).put((byte) length2).put(bArr).put(bArr2);
        } else {
            byteBufferPut = ByteBuffer.allocate(i10 + 1).put((byte) length2).put(bArr);
        }
        byte[] bArrArray = byteBufferPut.array();
        if (z10) {
            bArrArray = ByteBuffer.allocate(256).put(zze(bArrArray)).put(bArrArray).array();
        }
        byte[] bArr3 = new byte[256];
        zzaom[] zzaomVarArr = new zzapl().zzcG;
        int length3 = zzaomVarArr.length;
        for (int i11 = 0; i11 < 12; i11++) {
            zzaomVarArr[i11].zza(bArrArray, bArr3);
        }
        if (str != null && str.length() > 0) {
            if (str.length() > 32) {
                str = str.substring(0, 32);
            }
            new zzgol(str.getBytes("UTF-8")).zza(bArr3);
        }
        return bArr3;
    }
}
