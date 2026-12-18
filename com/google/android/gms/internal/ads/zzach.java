package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzach extends zzacg {
    private final zzen zzb;
    private final zzen zzc;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    public zzach(zzabb zzabbVar) {
        super(zzabbVar);
        this.zzb = new zzen(zzaar.zza);
        this.zzc = new zzen(4);
    }

    @Override // com.google.android.gms.internal.ads.zzacg
    public final boolean zza(zzen zzenVar) throws zzacf {
        int iZzk = zzenVar.zzk();
        int i10 = iZzk >> 4;
        int i11 = iZzk & 15;
        if (i11 != 7) {
            throw new zzacf(alldocumentreader.office.viewer.filereader.utils.d.b("Video format not supported: ", i11));
        }
        this.zzg = i10;
        return i10 != 5;
    }

    @Override // com.google.android.gms.internal.ads.zzacg
    public final boolean zzb(zzen zzenVar, long j10) throws zzbu {
        int iZzk = zzenVar.zzk();
        long jZzf = zzenVar.zzf();
        if (iZzk == 0) {
            if (!this.zze) {
                zzen zzenVar2 = new zzen(new byte[zzenVar.zza()]);
                zzenVar.zzB(zzenVar2.zzH(), 0, zzenVar.zza());
                zzyz zzyzVarZza = zzyz.zza(zzenVar2);
                this.zzd = zzyzVarZza.zzb;
                zzad zzadVar = new zzad();
                zzadVar.zzS("video/avc");
                zzadVar.zzx(zzyzVarZza.zzf);
                zzadVar.zzX(zzyzVarZza.zzc);
                zzadVar.zzF(zzyzVarZza.zzd);
                zzadVar.zzP(zzyzVarZza.zze);
                zzadVar.zzI(zzyzVarZza.zza);
                this.zza.zzk(zzadVar.zzY());
                this.zze = true;
                return false;
            }
        } else if (iZzk == 1 && this.zze) {
            int i10 = this.zzg == 1 ? 1 : 0;
            if (!this.zzf && i10 == 0) {
                return false;
            }
            byte[] bArrZzH = this.zzc.zzH();
            bArrZzH[0] = 0;
            bArrZzH[1] = 0;
            bArrZzH[2] = 0;
            int i11 = 4 - this.zzd;
            int i12 = 0;
            while (zzenVar.zza() > 0) {
                zzenVar.zzB(this.zzc.zzH(), i11, this.zzd);
                this.zzc.zzF(0);
                int iZzn = this.zzc.zzn();
                this.zzb.zzF(0);
                this.zza.zzq(this.zzb, 4);
                this.zza.zzq(zzenVar, iZzn);
                i12 = i12 + 4 + iZzn;
            }
            this.zza.zzs((jZzf * 1000) + j10, i10, i12, 0, null);
            this.zzf = true;
            return true;
        }
        return false;
    }
}
