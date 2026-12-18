package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzes implements zzdv {
    private static final List zza = new ArrayList(50);
    private final Handler zzb;

    public zzes(Handler handler) {
        this.zzb = handler;
    }

    public static /* bridge */ /* synthetic */ void zzl(zzer zzerVar) {
        List list = zza;
        synchronized (list) {
            if (list.size() < 50) {
                list.add(zzerVar);
            }
        }
    }

    private static zzer zzm() {
        zzer zzerVar;
        List list = zza;
        synchronized (list) {
            zzerVar = list.isEmpty() ? new zzer(null) : (zzer) list.remove(list.size() - 1);
        }
        return zzerVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdv
    public final Looper zza() {
        return this.zzb.getLooper();
    }

    @Override // com.google.android.gms.internal.ads.zzdv
    public final zzdu zzb(int i10) {
        zzer zzerVarZzm = zzm();
        zzerVarZzm.zzb(this.zzb.obtainMessage(i10), this);
        return zzerVarZzm;
    }

    @Override // com.google.android.gms.internal.ads.zzdv
    public final zzdu zzc(int i10, Object obj) {
        zzer zzerVarZzm = zzm();
        zzerVarZzm.zzb(this.zzb.obtainMessage(i10, obj), this);
        return zzerVarZzm;
    }

    @Override // com.google.android.gms.internal.ads.zzdv
    public final zzdu zzd(int i10, int i11, int i12) {
        zzer zzerVarZzm = zzm();
        zzerVarZzm.zzb(this.zzb.obtainMessage(1, i11, i12), this);
        return zzerVarZzm;
    }

    @Override // com.google.android.gms.internal.ads.zzdv
    public final void zze(Object obj) {
        this.zzb.removeCallbacksAndMessages(null);
    }

    @Override // com.google.android.gms.internal.ads.zzdv
    public final void zzf(int i10) {
        this.zzb.removeMessages(2);
    }

    @Override // com.google.android.gms.internal.ads.zzdv
    public final boolean zzg(int i10) {
        return this.zzb.hasMessages(0);
    }

    @Override // com.google.android.gms.internal.ads.zzdv
    public final boolean zzh(Runnable runnable) {
        return this.zzb.post(runnable);
    }

    @Override // com.google.android.gms.internal.ads.zzdv
    public final boolean zzi(int i10) {
        return this.zzb.sendEmptyMessage(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzdv
    public final boolean zzj(int i10, long j10) {
        return this.zzb.sendEmptyMessageAtTime(2, j10);
    }

    @Override // com.google.android.gms.internal.ads.zzdv
    public final boolean zzk(zzdu zzduVar) {
        return ((zzer) zzduVar).zzc(this.zzb);
    }
}
