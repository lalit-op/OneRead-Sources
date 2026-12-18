package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"HandlerLeak"})
final class zzxb extends Handler implements Runnable {
    final /* synthetic */ zzxg zza;
    private final zzxc zzb;
    private final long zzc;
    private zzwy zzd;
    private IOException zze;
    private int zzf;
    private Thread zzg;
    private boolean zzh;
    private volatile boolean zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzxb(zzxg zzxgVar, Looper looper, zzxc zzxcVar, zzwy zzwyVar, int i10, long j10) {
        super(looper);
        this.zza = zzxgVar;
        this.zzb = zzxcVar;
        this.zzd = zzwyVar;
        this.zzc = j10;
    }

    private final void zzd() {
        this.zze = null;
        zzxg zzxgVar = this.zza;
        ExecutorService executorService = zzxgVar.zze;
        zzxb zzxbVar = zzxgVar.zzf;
        zzxbVar.getClass();
        executorService.execute(zzxbVar);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.zzi) {
            return;
        }
        int i10 = message.what;
        if (i10 == 0) {
            zzd();
            return;
        }
        if (i10 == 3) {
            throw ((Error) message.obj);
        }
        this.zza.zzf = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = jElapsedRealtime - this.zzc;
        zzwy zzwyVar = this.zzd;
        zzwyVar.getClass();
        if (this.zzh) {
            zzwyVar.zzI(this.zzb, jElapsedRealtime, j10, false);
            return;
        }
        int i11 = message.what;
        if (i11 == 1) {
            try {
                zzwyVar.zzJ(this.zzb, jElapsedRealtime, j10);
                return;
            } catch (RuntimeException e4) {
                zzee.zzc("LoadTask", "Unexpected exception handling load completed", e4);
                this.zza.zzg = new zzxf(e4);
                return;
            }
        }
        if (i11 != 2) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.zze = iOException;
        int i12 = this.zzf + 1;
        this.zzf = i12;
        zzxa zzxaVarZzt = zzwyVar.zzt(this.zzb, jElapsedRealtime, j10, iOException, i12);
        if (zzxaVarZzt.zza == 3) {
            this.zza.zzg = this.zze;
        } else if (zzxaVarZzt.zza != 2) {
            if (zzxaVarZzt.zza == 1) {
                this.zzf = 1;
            }
            zzc(zzxaVarZzt.zzb != -9223372036854775807L ? zzxaVarZzt.zzb : Math.min((this.zzf - 1) * 1000, 5000));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object zzxfVar;
        Message messageObtainMessage;
        boolean z10;
        try {
            synchronized (this) {
                z10 = !this.zzh;
                this.zzg = Thread.currentThread();
            }
            if (z10) {
                String strConcat = "load:".concat(this.zzb.getClass().getSimpleName());
                int i10 = zzew.zza;
                Trace.beginSection(strConcat);
                try {
                    this.zzb.zzh();
                    Trace.endSection();
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            }
            synchronized (this) {
                this.zzg = null;
                Thread.interrupted();
            }
            if (this.zzi) {
                return;
            }
            sendEmptyMessage(1);
        } catch (IOException e4) {
            if (this.zzi) {
                return;
            }
            messageObtainMessage = obtainMessage(2, e4);
            messageObtainMessage.sendToTarget();
        } catch (OutOfMemoryError e10) {
            if (this.zzi) {
                return;
            }
            zzee.zzc("LoadTask", "OutOfMemory error loading stream", e10);
            zzxfVar = new zzxf(e10);
            messageObtainMessage = obtainMessage(2, zzxfVar);
            messageObtainMessage.sendToTarget();
        } catch (Error e11) {
            if (!this.zzi) {
                zzee.zzc("LoadTask", "Unexpected error loading stream", e11);
                obtainMessage(3, e11).sendToTarget();
            }
            throw e11;
        } catch (Exception e12) {
            if (this.zzi) {
                return;
            }
            zzee.zzc("LoadTask", "Unexpected exception loading stream", e12);
            zzxfVar = new zzxf(e12);
            messageObtainMessage = obtainMessage(2, zzxfVar);
            messageObtainMessage.sendToTarget();
        }
    }

    public final void zza(boolean z10) {
        this.zzi = z10;
        this.zze = null;
        if (hasMessages(0)) {
            this.zzh = true;
            removeMessages(0);
            if (!z10) {
                sendEmptyMessage(1);
            }
        } else {
            synchronized (this) {
                this.zzh = true;
                this.zzb.zzg();
                Thread thread = this.zzg;
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
        if (z10) {
            this.zza.zzf = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            zzwy zzwyVar = this.zzd;
            zzwyVar.getClass();
            zzwyVar.zzI(this.zzb, jElapsedRealtime, jElapsedRealtime - this.zzc, true);
            this.zzd = null;
        }
    }

    public final void zzb(int i10) {
        IOException iOException = this.zze;
        if (iOException != null && this.zzf > i10) {
            throw iOException;
        }
    }

    public final void zzc(long j10) {
        zzdl.zzf(this.zza.zzf == null);
        this.zza.zzf = this;
        if (j10 > 0) {
            sendEmptyMessageDelayed(0, j10);
        } else {
            zzd();
        }
    }
}
