package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzahi implements zzzu {
    public static final zzaab zza = new zzaab() { // from class: com.google.android.gms.internal.ads.zzahh
        @Override // com.google.android.gms.internal.ads.zzaab
        public final zzzu[] zza() {
            return new zzzu[]{new zzahi(0)};
        }

        @Override // com.google.android.gms.internal.ads.zzaab
        public final /* synthetic */ zzzu[] zzb(Uri uri, Map map) {
            return zzaaa.zza(this, uri, map);
        }
    };
    private final zzahj zzb;
    private final zzen zzc;
    private final zzen zzd;
    private final zzem zze;
    private zzzx zzf;
    private long zzg;
    private long zzh;
    private boolean zzi;
    private boolean zzj;

    public zzahi() {
        this(0);
    }

    public zzahi(int i10) {
        this.zzb = new zzahj(true, null);
        this.zzc = new zzen(2048);
        this.zzh = -1L;
        zzen zzenVar = new zzen(10);
        this.zzd = zzenVar;
        byte[] bArrZzH = zzenVar.zzH();
        this.zze = new zzem(bArrZzH, bArrZzH.length);
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final int zza(zzzv zzzvVar, zzaau zzaauVar) {
        zzdl.zzb(this.zzf);
        int iZza = zzzvVar.zza(this.zzc.zzH(), 0, 2048);
        if (!this.zzj) {
            this.zzf.zzN(new zzaaw(-9223372036854775807L, 0L));
            this.zzj = true;
        }
        if (iZza == -1) {
            return -1;
        }
        this.zzc.zzF(0);
        this.zzc.zzE(iZza);
        if (!this.zzi) {
            this.zzb.zzd(this.zzg, 4);
            this.zzi = true;
        }
        this.zzb.zza(this.zzc);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzb(zzzx zzzxVar) {
        this.zzf = zzzxVar;
        this.zzb.zzb(zzzxVar, new zzaiz(Integer.MIN_VALUE, 0, 1));
        zzzxVar.zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzc(long j10, long j11) {
        this.zzi = false;
        this.zzb.zze();
        this.zzg = j11;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0052  */
    @Override // com.google.android.gms.internal.ads.zzzu
    public final boolean zzd(zzzv zzzvVar) throws EOFException, InterruptedIOException {
        int i10 = 0;
        while (true) {
            zzzk zzzkVar = (zzzk) zzzvVar;
            zzzkVar.zzm(this.zzd.zzH(), 0, 10, false);
            this.zzd.zzF(0);
            if (this.zzd.zzm() != 4801587) {
                break;
            }
            this.zzd.zzG(3);
            int iZzj = this.zzd.zzj();
            i10 += iZzj + 10;
            zzzkVar.zzl(iZzj, false);
        }
        zzzvVar.zzj();
        zzzk zzzkVar2 = (zzzk) zzzvVar;
        zzzkVar2.zzl(i10, false);
        if (this.zzh == -1) {
            this.zzh = i10;
        }
        int i11 = i10;
        int i12 = 0;
        int i13 = 0;
        do {
            zzzkVar2.zzm(this.zzd.zzH(), 0, 2, false);
            this.zzd.zzF(0);
            if (zzahj.zzf(this.zzd.zzo())) {
                i12++;
                if (i12 >= 4 && i13 > 188) {
                    return true;
                }
                zzzkVar2.zzm(this.zzd.zzH(), 0, 4, false);
                this.zze.zzj(14);
                int iZzd = this.zze.zzd(13);
                if (iZzd <= 6) {
                    i11++;
                    zzzvVar.zzj();
                    zzzkVar2.zzl(i11, false);
                    i12 = 0;
                    i13 = 0;
                } else {
                    zzzkVar2.zzl(iZzd - 6, false);
                    i13 += iZzd;
                }
            } else {
                i11++;
                zzzvVar.zzj();
                zzzkVar2.zzl(i11, false);
                i12 = 0;
                i13 = 0;
            }
        } while (i11 - i10 < 8192);
        return false;
    }
}
