package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes2.dex */
public final class zzagq implements zzzu {
    public static final zzaab zza = new zzaab() { // from class: com.google.android.gms.internal.ads.zzagp
        @Override // com.google.android.gms.internal.ads.zzaab
        public final zzzu[] zza() {
            return new zzzu[]{new zzagq()};
        }

        @Override // com.google.android.gms.internal.ads.zzaab
        public final /* synthetic */ zzzu[] zzb(Uri uri, Map map) {
            return zzaaa.zza(this, uri, map);
        }
    };
    private zzzx zzb;
    private zzagy zzc;
    private boolean zzd;

    @EnsuresNonNullIf(expression = {"streamReader"}, result = true)
    private final boolean zze(zzzv zzzvVar) {
        zzagy zzaguVar;
        zzags zzagsVar = new zzags();
        if (zzagsVar.zzb(zzzvVar, true) && (zzagsVar.zza & 2) == 2) {
            int iMin = Math.min(zzagsVar.zze, 8);
            zzen zzenVar = new zzen(iMin);
            ((zzzk) zzzvVar).zzm(zzenVar.zzH(), 0, iMin, false);
            zzenVar.zzF(0);
            if (zzenVar.zza() >= 5 && zzenVar.zzk() == 127 && zzenVar.zzs() == 1179402563) {
                zzaguVar = new zzago();
            } else {
                zzenVar.zzF(0);
                try {
                    if (zzabh.zzd(1, zzenVar, true)) {
                        zzaguVar = new zzaha();
                    } else {
                        zzenVar.zzF(0);
                        if (zzagu.zzd(zzenVar)) {
                            zzaguVar = new zzagu();
                        }
                    }
                } catch (zzbu unused) {
                }
            }
            this.zzc = zzaguVar;
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final int zza(zzzv zzzvVar, zzaau zzaauVar) throws zzbu {
        zzdl.zzb(this.zzb);
        if (this.zzc == null) {
            if (!zze(zzzvVar)) {
                throw zzbu.zza("Failed to determine bitstream type", null);
            }
            zzzvVar.zzj();
        }
        if (!this.zzd) {
            zzabb zzabbVarZzv = this.zzb.zzv(0, 1);
            this.zzb.zzC();
            this.zzc.zzh(this.zzb, zzabbVarZzv);
            this.zzd = true;
        }
        return this.zzc.zze(zzzvVar, zzaauVar);
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzb(zzzx zzzxVar) {
        this.zzb = zzzxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzc(long j10, long j11) {
        zzagy zzagyVar = this.zzc;
        if (zzagyVar != null) {
            zzagyVar.zzj(j10, j11);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final boolean zzd(zzzv zzzvVar) {
        try {
            return zze(zzzvVar);
        } catch (zzbu unused) {
            return false;
        }
    }
}
