package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import com.facebook.ads.AdError;
import com.google.android.exoplayer2.PlaybackException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zzfhy implements com.google.android.gms.common.internal.b.a, com.google.android.gms.common.internal.b.InterfaceC0072b {
    protected final zzfiw zza;
    private final String zzb;
    private final String zzc;
    private final LinkedBlockingQueue zzd;
    private final HandlerThread zze;
    private final zzfhp zzf;
    private final long zzg;
    private final int zzh;

    public zzfhy(Context context, int i10, int i11, String str, String str2, String str3, zzfhp zzfhpVar) {
        this.zzb = str;
        this.zzh = i11;
        this.zzc = str2;
        this.zzf = zzfhpVar;
        HandlerThread handlerThread = new HandlerThread("GassDGClient");
        this.zze = handlerThread;
        handlerThread.start();
        this.zzg = System.currentTimeMillis();
        zzfiw zzfiwVar = new zzfiw(context, handlerThread.getLooper(), this, this, 19621000);
        this.zza = zzfiwVar;
        this.zzd = new LinkedBlockingQueue();
        zzfiwVar.checkAvailabilityAndConnect();
    }

    public static zzfji zza() {
        return new zzfji(null, 1);
    }

    private final void zze(int i10, long j10, Exception exc) {
        this.zzf.zzc(i10, System.currentTimeMillis() - j10, exc);
    }

    @Override // com.google.android.gms.common.internal.b.a
    public final void onConnected(Bundle bundle) {
        zzfjb zzfjbVarZzd = zzd();
        if (zzfjbVarZzd != null) {
            try {
                zzfji zzfjiVarZzf = zzfjbVarZzd.zzf(new zzfjg(1, this.zzh, this.zzb, this.zzc));
                zze(5011, this.zzg, null);
                this.zzd.put(zzfjiVarZzf);
            } catch (Throwable th2) {
                try {
                    zze(2010, this.zzg, new Exception(th2));
                } finally {
                    zzc();
                    this.zze.quit();
                }
            }
        }
    }

    @Override // com.google.android.gms.common.internal.b.InterfaceC0072b
    public final void onConnectionFailed(lb.b bVar) {
        try {
            zze(4012, this.zzg, null);
            this.zzd.put(zza());
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.google.android.gms.common.internal.b.a
    public final void onConnectionSuspended(int i10) {
        try {
            zze(4011, this.zzg, null);
            this.zzd.put(zza());
        } catch (InterruptedException unused) {
        }
    }

    public final zzfji zzb(int i10) {
        zzfji zzfjiVar;
        try {
            zzfjiVar = (zzfji) this.zzd.poll(50000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e4) {
            zze(AdError.INTERSTITIAL_AD_TIMEOUT, this.zzg, e4);
            zzfjiVar = null;
        }
        zze(PlaybackException.ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED, this.zzg, null);
        if (zzfjiVar != null) {
            zzfhp.zzg(zzfjiVar.zzc == 7 ? 3 : 2);
        }
        return zzfjiVar == null ? zza() : zzfjiVar;
    }

    public final void zzc() {
        zzfiw zzfiwVar = this.zza;
        if (zzfiwVar != null) {
            if (zzfiwVar.isConnected() || this.zza.isConnecting()) {
                this.zza.disconnect();
            }
        }
    }

    public final zzfjb zzd() {
        try {
            return this.zza.zzp();
        } catch (DeadObjectException | IllegalStateException unused) {
            return null;
        }
    }
}
