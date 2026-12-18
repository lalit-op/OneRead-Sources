package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzahf implements zzzu {
    public static final zzaab zza = new zzaab() { // from class: com.google.android.gms.internal.ads.zzahe
        @Override // com.google.android.gms.internal.ads.zzaab
        public final zzzu[] zza() {
            return new zzzu[]{new zzahf()};
        }

        @Override // com.google.android.gms.internal.ads.zzaab
        public final /* synthetic */ zzzu[] zzb(Uri uri, Map map) {
            return zzaaa.zza(this, uri, map);
        }
    };
    private final zzahg zzb = new zzahg(null);
    private final zzen zzc = new zzen(16384);
    private boolean zzd;

    @Override // com.google.android.gms.internal.ads.zzzu
    public final int zza(zzzv zzzvVar, zzaau zzaauVar) {
        int iZza = zzzvVar.zza(this.zzc.zzH(), 0, 16384);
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
        int i10;
        zzen zzenVar = new zzen(10);
        int i11 = 0;
        while (true) {
            zzzk zzzkVar = (zzzk) zzzvVar;
            zzzkVar.zzm(zzenVar.zzH(), 0, 10, false);
            zzenVar.zzF(0);
            if (zzenVar.zzm() != 4801587) {
                break;
            }
            zzenVar.zzG(3);
            int iZzj = zzenVar.zzj();
            i11 += iZzj + 10;
            zzzkVar.zzl(iZzj, false);
        }
        zzzvVar.zzj();
        zzzk zzzkVar2 = (zzzk) zzzvVar;
        zzzkVar2.zzl(i11, false);
        int i12 = i11;
        while (true) {
            int i13 = 0;
            while (true) {
                int i14 = 7;
                zzzkVar2.zzm(zzenVar.zzH(), 0, 7, false);
                zzenVar.zzF(0);
                int iZzo = zzenVar.zzo();
                if (iZzo == 44096 || iZzo == 44097) {
                    i13++;
                    if (i13 >= 4) {
                        return true;
                    }
                    byte[] bArrZzH = zzenVar.zzH();
                    if (bArrZzH.length < 7) {
                        i10 = -1;
                    } else {
                        int i15 = ((bArrZzH[2] & 255) << 8) | (bArrZzH[3] & 255);
                        if (i15 == 65535) {
                            i15 = ((bArrZzH[4] & 255) << 16) | ((bArrZzH[5] & 255) << 8) | (bArrZzH[6] & 255);
                        } else {
                            i14 = 4;
                        }
                        if (iZzo == 44097) {
                            i14 += 2;
                        }
                        i10 = i15 + i14;
                    }
                    if (i10 == -1) {
                        return false;
                    }
                    zzzkVar2.zzl(i10 - 7, false);
                }
            }
            zzzvVar.zzj();
            i12++;
            if (i12 - i11 >= 8192) {
                return false;
            }
            zzzkVar2.zzl(i12, false);
        }
    }
}
