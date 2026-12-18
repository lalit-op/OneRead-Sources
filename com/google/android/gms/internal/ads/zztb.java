package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zztb {
    public final int zza;
    public final zzss zzb;
    private final CopyOnWriteArrayList zzc;

    public zztb() {
        this(new CopyOnWriteArrayList(), 0, null, 0L);
    }

    private zztb(CopyOnWriteArrayList copyOnWriteArrayList, int i10, zzss zzssVar, long j10) {
        this.zzc = copyOnWriteArrayList;
        this.zza = 0;
        this.zzb = zzssVar;
    }

    private static final long zzn(long j10) {
        long jZzz = zzew.zzz(j10);
        if (jZzz == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jZzz;
    }

    public final zztb zza(int i10, zzss zzssVar, long j10) {
        return new zztb(this.zzc, 0, zzssVar, 0L);
    }

    public final void zzb(Handler handler, zztc zztcVar) {
        this.zzc.add(new zzta(handler, zztcVar));
    }

    public final void zzc(final zzso zzsoVar) {
        for (zzta zztaVar : this.zzc) {
            final zztc zztcVar = zztaVar.zzb;
            zzew.zzZ(zztaVar.zza, new Runnable() { // from class: com.google.android.gms.internal.ads.zzsv
                @Override // java.lang.Runnable
                public final void run() {
                    zztb zztbVar = this.zza;
                    zztcVar.zzaf(0, zztbVar.zzb, zzsoVar);
                }
            });
        }
    }

    public final void zzd(int i10, zzaf zzafVar, int i11, Object obj, long j10) {
        zzc(new zzso(1, i10, zzafVar, 0, null, zzn(j10), -9223372036854775807L));
    }

    public final void zze(final zzsj zzsjVar, final zzso zzsoVar) {
        for (zzta zztaVar : this.zzc) {
            final zztc zztcVar = zztaVar.zzb;
            zzew.zzZ(zztaVar.zza, new Runnable() { // from class: com.google.android.gms.internal.ads.zzsw
                @Override // java.lang.Runnable
                public final void run() {
                    zztb zztbVar = this.zza;
                    zztcVar.zzag(0, zztbVar.zzb, zzsjVar, zzsoVar);
                }
            });
        }
    }

    public final void zzf(zzsj zzsjVar, int i10, int i11, zzaf zzafVar, int i12, Object obj, long j10, long j11) {
        zze(zzsjVar, new zzso(1, -1, null, 0, null, zzn(j10), zzn(j11)));
    }

    public final void zzg(final zzsj zzsjVar, final zzso zzsoVar) {
        for (zzta zztaVar : this.zzc) {
            final zztc zztcVar = zztaVar.zzb;
            zzew.zzZ(zztaVar.zza, new Runnable() { // from class: com.google.android.gms.internal.ads.zzsz
                @Override // java.lang.Runnable
                public final void run() {
                    zztb zztbVar = this.zza;
                    zztcVar.zzah(0, zztbVar.zzb, zzsjVar, zzsoVar);
                }
            });
        }
    }

    public final void zzh(zzsj zzsjVar, int i10, int i11, zzaf zzafVar, int i12, Object obj, long j10, long j11) {
        zzg(zzsjVar, new zzso(1, -1, null, 0, null, zzn(j10), zzn(j11)));
    }

    public final void zzi(final zzsj zzsjVar, final zzso zzsoVar, final IOException iOException, final boolean z10) {
        for (zzta zztaVar : this.zzc) {
            final zztc zztcVar = zztaVar.zzb;
            zzew.zzZ(zztaVar.zza, new Runnable() { // from class: com.google.android.gms.internal.ads.zzsx
                @Override // java.lang.Runnable
                public final void run() {
                    zztb zztbVar = this.zza;
                    zztcVar.zzai(0, zztbVar.zzb, zzsjVar, zzsoVar, iOException, z10);
                }
            });
        }
    }

    public final void zzj(zzsj zzsjVar, int i10, int i11, zzaf zzafVar, int i12, Object obj, long j10, long j11, IOException iOException, boolean z10) {
        zzi(zzsjVar, new zzso(1, -1, null, 0, null, zzn(j10), zzn(j11)), iOException, z10);
    }

    public final void zzk(final zzsj zzsjVar, final zzso zzsoVar) {
        for (zzta zztaVar : this.zzc) {
            final zztc zztcVar = zztaVar.zzb;
            zzew.zzZ(zztaVar.zza, new Runnable() { // from class: com.google.android.gms.internal.ads.zzsy
                @Override // java.lang.Runnable
                public final void run() {
                    zztb zztbVar = this.zza;
                    zztcVar.zzaj(0, zztbVar.zzb, zzsjVar, zzsoVar);
                }
            });
        }
    }

    public final void zzl(zzsj zzsjVar, int i10, int i11, zzaf zzafVar, int i12, Object obj, long j10, long j11) {
        zzk(zzsjVar, new zzso(1, -1, null, 0, null, zzn(j10), zzn(j11)));
    }

    public final void zzm(zztc zztcVar) {
        for (zzta zztaVar : this.zzc) {
            if (zztaVar.zzb == zztcVar) {
                this.zzc.remove(zztaVar);
            }
        }
    }
}
