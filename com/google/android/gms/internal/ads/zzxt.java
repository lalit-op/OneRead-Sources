package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;

/* JADX INFO: loaded from: classes2.dex */
final class zzxt extends HandlerThread implements Handler.Callback {
    private zzdr zza;
    private Handler zzb;
    private Error zzc;
    private RuntimeException zzd;
    private zzxv zze;

    public zzxt() {
        super("ExoPlayer:PlaceholderSurface");
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        try {
            if (i10 != 1) {
                if (i10 != 2) {
                    return true;
                }
                try {
                    zzdr zzdrVar = this.zza;
                    zzdrVar.getClass();
                    zzdrVar.zzc();
                } catch (Throwable th2) {
                    try {
                        zzee.zzc("PlaceholderSurface", "Failed to release placeholder surface", th2);
                    } finally {
                        quit();
                    }
                }
                return true;
            }
            try {
                int i11 = message.arg1;
                zzdr zzdrVar2 = this.zza;
                zzdrVar2.getClass();
                zzdrVar2.zzb(i11);
                this.zze = new zzxv(this, this.zza.zza(), i11 != 0, null);
                synchronized (this) {
                    notify();
                }
            } catch (zzds e4) {
                zzee.zzc("PlaceholderSurface", "Failed to initialize placeholder surface", e4);
                this.zzd = new IllegalStateException(e4);
                synchronized (this) {
                    notify();
                }
            } catch (Error e10) {
                zzee.zzc("PlaceholderSurface", "Failed to initialize placeholder surface", e10);
                this.zzc = e10;
                synchronized (this) {
                    notify();
                }
            } catch (RuntimeException e11) {
                zzee.zzc("PlaceholderSurface", "Failed to initialize placeholder surface", e11);
                this.zzd = e11;
                synchronized (this) {
                    notify();
                }
            }
            return true;
        } catch (Throwable th3) {
            synchronized (this) {
                notify();
                throw th3;
            }
        }
    }

    public final zzxv zza(int i10) {
        boolean z10;
        start();
        Handler handler = new Handler(getLooper(), this);
        this.zzb = handler;
        this.zza = new zzdr(handler, null);
        synchronized (this) {
            z10 = false;
            this.zzb.obtainMessage(1, i10, 0).sendToTarget();
            while (this.zze == null && this.zzd == null && this.zzc == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z10 = true;
                }
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = this.zzd;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = this.zzc;
        if (error != null) {
            throw error;
        }
        zzxv zzxvVar = this.zze;
        zzxvVar.getClass();
        return zzxvVar;
    }

    public final void zzb() {
        Handler handler = this.zzb;
        handler.getClass();
        handler.sendEmptyMessage(2);
    }
}
