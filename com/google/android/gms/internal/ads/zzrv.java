package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.EOFException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzrv implements zztl {
    private final zzaab zza;
    private zzzu zzb;
    private zzzv zzc;

    public zzrv(zzaab zzaabVar) {
        this.zza = zzaabVar;
    }

    @Override // com.google.android.gms.internal.ads.zztl
    public final int zza(zzaau zzaauVar) {
        zzzu zzzuVar = this.zzb;
        zzzuVar.getClass();
        zzzv zzzvVar = this.zzc;
        zzzvVar.getClass();
        return zzzuVar.zza(zzzvVar, zzaauVar);
    }

    @Override // com.google.android.gms.internal.ads.zztl
    public final long zzb() {
        zzzv zzzvVar = this.zzc;
        if (zzzvVar != null) {
            return zzzvVar.zzf();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zztl
    public final void zzc() {
        zzzu zzzuVar = this.zzb;
        if (zzzuVar instanceof zzafc) {
            ((zzafc) zzzuVar).zze();
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    @Override // com.google.android.gms.internal.ads.zztl
    public final void zzd(zzr zzrVar, Uri uri, Map map, long j10, long j11, zzzx zzzxVar) throws zzus {
        zzzk zzzkVar = new zzzk(zzrVar, j10, j11);
        this.zzc = zzzkVar;
        if (this.zzb != null) {
            return;
        }
        zzzu[] zzzuVarArrZzb = this.zza.zzb(uri, map);
        if (zzzuVarArrZzb.length == 1) {
            this.zzb = zzzuVarArrZzb[0];
        } else {
            for (zzzu zzzuVar : zzzuVarArrZzb) {
                try {
                    if (zzzuVar.zzd(zzzkVar)) {
                        this.zzb = zzzuVar;
                        zzdl.zzf(true);
                        zzzkVar.zzj();
                        break;
                    } else {
                        boolean z10 = this.zzb != null || zzzkVar.zzf() == j10;
                        zzdl.zzf(z10);
                        zzzkVar.zzj();
                    }
                } catch (EOFException unused) {
                    if (this.zzb != null || zzzkVar.zzf() == j10) {
                    }
                } catch (Throwable th2) {
                    zzdl.zzf(this.zzb != null || zzzkVar.zzf() == j10);
                    zzzkVar.zzj();
                    throw th2;
                }
                zzdl.zzf(z10);
                zzzkVar.zzj();
            }
            if (this.zzb == null) {
                throw new zzus(androidx.appcompat.widget.wps.fc.codec.a.i("None of the available extractors (", zzew.zzK(zzzuVarArrZzb), ") could read the stream."), uri);
            }
        }
        this.zzb.zzb(zzzxVar);
    }

    @Override // com.google.android.gms.internal.ads.zztl
    public final void zze() {
        if (this.zzb != null) {
            this.zzb = null;
        }
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zztl
    public final void zzf(long j10, long j11) {
        zzzu zzzuVar = this.zzb;
        zzzuVar.getClass();
        zzzuVar.zzc(j10, j11);
    }
}
