package com.google.android.gms.internal.ads;

import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
final class zzacb extends zzacg {
    private static final int[] zzb = {5512, 11025, 22050, 44100};
    private boolean zzc;
    private boolean zzd;
    private int zze;

    public zzacb(zzabb zzabbVar) {
        super(zzabbVar);
    }

    @Override // com.google.android.gms.internal.ads.zzacg
    public final boolean zza(zzen zzenVar) throws zzacf {
        zzaf zzafVarZzY;
        if (this.zzc) {
            zzenVar.zzG(1);
        } else {
            int iZzk = zzenVar.zzk();
            int i10 = iZzk >> 4;
            this.zze = i10;
            if (i10 == 2) {
                int i11 = zzb[(iZzk >> 2) & 3];
                zzad zzadVar = new zzad();
                zzadVar.zzS("audio/mpeg");
                zzadVar.zzw(1);
                zzadVar.zzT(i11);
                zzafVarZzY = zzadVar.zzY();
            } else {
                if (i10 == 7 || i10 == 8) {
                    zzad zzadVar2 = new zzad();
                    zzadVar2.zzS(i10 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw");
                    zzadVar2.zzw(1);
                    zzadVar2.zzT(8000);
                    zzafVarZzY = zzadVar2.zzY();
                } else if (i10 != 10) {
                    throw new zzacf(alldocumentreader.office.viewer.filereader.utils.d.b("Audio format not supported: ", i10));
                }
                this.zzc = true;
            }
            this.zza.zzk(zzafVarZzY);
            this.zzd = true;
            this.zzc = true;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzacg
    public final boolean zzb(zzen zzenVar, long j10) {
        if (this.zze == 2) {
            int iZza = zzenVar.zza();
            this.zza.zzq(zzenVar, iZza);
            this.zza.zzs(j10, 1, iZza, 0, null);
            return true;
        }
        int iZzk = zzenVar.zzk();
        if (iZzk != 0 || this.zzd) {
            if (this.zze == 10 && iZzk != 1) {
                return false;
            }
            int iZza2 = zzenVar.zza();
            this.zza.zzq(zzenVar, iZza2);
            this.zza.zzs(j10, 1, iZza2, 0, null);
            return true;
        }
        int iZza3 = zzenVar.zza();
        byte[] bArr = new byte[iZza3];
        zzenVar.zzB(bArr, 0, iZza3);
        zzyr zzyrVarZza = zzys.zza(bArr);
        zzad zzadVar = new zzad();
        zzadVar.zzS("audio/mp4a-latm");
        zzadVar.zzx(zzyrVarZza.zzc);
        zzadVar.zzw(zzyrVarZza.zzb);
        zzadVar.zzT(zzyrVarZza.zza);
        zzadVar.zzI(Collections.singletonList(bArr));
        this.zza.zzk(zzadVar.zzY());
        this.zzd = true;
        return false;
    }
}
