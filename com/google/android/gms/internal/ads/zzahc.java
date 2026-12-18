package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzahc implements zzzu {
    public static final zzaab zza = new zzaab() { // from class: com.google.android.gms.internal.ads.zzahb
        @Override // com.google.android.gms.internal.ads.zzaab
        public final zzzu[] zza() {
            return new zzzu[]{new zzahc()};
        }

        @Override // com.google.android.gms.internal.ads.zzaab
        public final /* synthetic */ zzzu[] zzb(Uri uri, Map map) {
            return zzaaa.zza(this, uri, map);
        }
    };
    private final zzahd zzb = new zzahd(null);
    private final zzen zzc = new zzen(2786);
    private boolean zzd;

    @Override // com.google.android.gms.internal.ads.zzzu
    public final int zza(zzzv zzzvVar, zzaau zzaauVar) {
        int iZza = zzzvVar.zza(this.zzc.zzH(), 0, 2786);
        if (iZza == -1) {
            return -1;
        }
        this.zzc.zzF(0);
        this.zzc.zzE(iZza);
        if (!this.zzd) {
            this.zzb.zzd(0L, 4);
            this.zzd = true;
        }
        this.zzb.zza(this.zzc);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzb(zzzx zzzxVar) {
        this.zzb.zzb(zzzxVar, new zzaiz(Integer.MIN_VALUE, 0, 1));
        zzzxVar.zzC();
        zzzxVar.zzN(new zzaaw(-9223372036854775807L, 0L));
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzc(long j10, long j11) {
        this.zzd = false;
        this.zzb.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final boolean zzd(zzzv zzzvVar) throws EOFException, InterruptedIOException {
        zzen zzenVar = new zzen(10);
        int i10 = 0;
        while (true) {
            zzzk zzzkVar = (zzzk) zzzvVar;
            zzzkVar.zzm(zzenVar.zzH(), 0, 10, false);
            zzenVar.zzF(0);
            if (zzenVar.zzm() != 4801587) {
                break;
            }
            zzenVar.zzG(3);
            int iZzj = zzenVar.zzj();
            i10 += iZzj + 10;
            zzzkVar.zzl(iZzj, false);
        }
        zzzvVar.zzj();
        zzzk zzzkVar2 = (zzzk) zzzvVar;
        zzzkVar2.zzl(i10, false);
        int i11 = i10;
        while (true) {
            int i12 = 0;
            while (true) {
                zzzkVar2.zzm(zzenVar.zzH(), 0, 6, false);
                zzenVar.zzF(0);
                if (zzenVar.zzo() != 2935) {
                    break;
                }
                i12++;
                if (i12 >= 4) {
                    return true;
                }
                int iZzb = zzyv.zzb(zzenVar.zzH());
                if (iZzb == -1) {
                    return false;
                }
                zzzkVar2.zzl(iZzb - 6, false);
            }
            zzzvVar.zzj();
            i11++;
            if (i11 - i10 >= 8192) {
                return false;
            }
            zzzkVar2.zzl(i11, false);
        }
    }
}
