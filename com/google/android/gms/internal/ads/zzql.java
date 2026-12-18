package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
final class zzql {
    private static final ArrayDeque zza = new ArrayDeque();
    private static final Object zzb = new Object();
    private final MediaCodec zzc;
    private final HandlerThread zzd;
    private Handler zze;
    private final AtomicReference zzf;
    private final zzdo zzg;
    private boolean zzh;

    public zzql(MediaCodec mediaCodec, HandlerThread handlerThread) {
        zzdo zzdoVar = new zzdo(zzdm.zza);
        this.zzc = mediaCodec;
        this.zzd = handlerThread;
        this.zzg = zzdoVar;
        this.zzf = new AtomicReference();
    }

    public static /* bridge */ /* synthetic */ void zza(zzql zzqlVar, Message message) {
        zzqk zzqkVar;
        int i10 = message.what;
        zzqk zzqkVar2 = null;
        if (i10 == 0) {
            zzqkVar = (zzqk) message.obj;
            try {
                zzqlVar.zzc.queueInputBuffer(zzqkVar.zza, 0, zzqkVar.zzc, zzqkVar.zze, zzqkVar.zzf);
            } catch (RuntimeException e4) {
                e = e4;
                zzqi.zza(zzqlVar.zzf, null, e);
            }
            zzqkVar2 = zzqkVar;
        } else if (i10 == 1) {
            zzqkVar = (zzqk) message.obj;
            int i11 = zzqkVar.zza;
            MediaCodec.CryptoInfo cryptoInfo = zzqkVar.zzd;
            long j10 = zzqkVar.zze;
            int i12 = zzqkVar.zzf;
            try {
                synchronized (zzb) {
                    zzqlVar.zzc.queueSecureInputBuffer(i11, 0, cryptoInfo, j10, i12);
                }
            } catch (RuntimeException e10) {
                e = e10;
                zzqi.zza(zzqlVar.zzf, null, e);
            }
            zzqkVar2 = zzqkVar;
        } else if (i10 != 2) {
            zzqi.zza(zzqlVar.zzf, null, new IllegalStateException(String.valueOf(message.what)));
        } else {
            zzqlVar.zzg.zze();
        }
        if (zzqkVar2 != null) {
            ArrayDeque arrayDeque = zza;
            synchronized (arrayDeque) {
                arrayDeque.add(zzqkVar2);
            }
        }
    }

    private static zzqk zzg() {
        ArrayDeque arrayDeque = zza;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new zzqk();
            }
            return (zzqk) arrayDeque.removeFirst();
        }
    }

    private final void zzh() {
        RuntimeException runtimeException = (RuntimeException) this.zzf.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    private static byte[] zzi(byte[] bArr, byte[] bArr2) {
        int length;
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < (length = bArr.length)) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private static int[] zzj(int[] iArr, int[] iArr2) {
        int length;
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < (length = iArr.length)) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, length);
        return iArr2;
    }

    public final void zzb() {
        if (this.zzh) {
            try {
                Handler handler = this.zze;
                handler.getClass();
                handler.removeCallbacksAndMessages(null);
                this.zzg.zzc();
                Handler handler2 = this.zze;
                handler2.getClass();
                handler2.obtainMessage(2).sendToTarget();
                this.zzg.zza();
            } catch (InterruptedException e4) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e4);
            }
        }
    }

    public final void zzc(int i10, int i11, int i12, long j10, int i13) {
        zzh();
        zzqk zzqkVarZzg = zzg();
        zzqkVarZzg.zza(i10, 0, i12, j10, i13);
        Handler handler = this.zze;
        int i14 = zzew.zza;
        handler.obtainMessage(0, zzqkVarZzg).sendToTarget();
    }

    public final void zzd(int i10, int i11, zzgo zzgoVar, long j10, int i12) {
        zzh();
        zzqk zzqkVarZzg = zzg();
        zzqkVarZzg.zza(i10, 0, 0, j10, 0);
        MediaCodec.CryptoInfo cryptoInfo = zzqkVarZzg.zzd;
        cryptoInfo.numSubSamples = zzgoVar.zzf;
        cryptoInfo.numBytesOfClearData = zzj(zzgoVar.zzd, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = zzj(zzgoVar.zze, cryptoInfo.numBytesOfEncryptedData);
        byte[] bArrZzi = zzi(zzgoVar.zzb, cryptoInfo.key);
        bArrZzi.getClass();
        cryptoInfo.key = bArrZzi;
        byte[] bArrZzi2 = zzi(zzgoVar.zza, cryptoInfo.iv);
        bArrZzi2.getClass();
        cryptoInfo.iv = bArrZzi2;
        cryptoInfo.mode = zzgoVar.zzc;
        if (zzew.zza >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(zzgoVar.zzg, zzgoVar.zzh));
        }
        this.zze.obtainMessage(1, zzqkVarZzg).sendToTarget();
    }

    public final void zze() {
        if (this.zzh) {
            zzb();
            this.zzd.quit();
        }
        this.zzh = false;
    }

    public final void zzf() {
        if (this.zzh) {
            return;
        }
        this.zzd.start();
        this.zze = new zzqj(this, this.zzd.getLooper());
        this.zzh = true;
    }
}
