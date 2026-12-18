package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzahd implements zzahn {
    private final zzem zza;
    private final zzen zzb;
    private final String zzc;
    private String zzd;
    private zzabb zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private long zzi;
    private zzaf zzj;
    private int zzk;
    private long zzl;

    public zzahd() {
        this(null);
    }

    public zzahd(String str) {
        zzem zzemVar = new zzem(new byte[128], 128);
        this.zza = zzemVar;
        this.zzb = new zzen(zzemVar.zza);
        this.zzf = 0;
        this.zzl = -9223372036854775807L;
        this.zzc = str;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0104  */
    /* JADX WARN: Code duplicated, block: B:36:0x0106  */
    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zza(zzen zzenVar) {
        boolean z10;
        zzdl.zzb(this.zze);
        while (zzenVar.zza() > 0) {
            int i10 = this.zzf;
            if (i10 == 0) {
                while (zzenVar.zza() > 0) {
                    if (this.zzh) {
                        int iZzk = zzenVar.zzk();
                        if (iZzk == 119) {
                            this.zzh = false;
                            this.zzf = 1;
                            zzen zzenVar2 = this.zzb;
                            zzenVar2.zzH()[0] = 11;
                            zzenVar2.zzH()[1] = 119;
                            this.zzg = 2;
                            break;
                        }
                        if (iZzk == 11) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else if (zzenVar.zzk() == 11) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    this.zzh = z10;
                }
            } else if (i10 != 1) {
                int iMin = Math.min(zzenVar.zza(), this.zzk - this.zzg);
                this.zze.zzq(zzenVar, iMin);
                int i11 = this.zzg + iMin;
                this.zzg = i11;
                int i12 = this.zzk;
                if (i11 == i12) {
                    long j10 = this.zzl;
                    if (j10 != -9223372036854775807L) {
                        this.zze.zzs(j10, 1, i12, 0, null);
                        this.zzl += this.zzi;
                    }
                    this.zzf = 0;
                }
            } else {
                byte[] bArrZzH = this.zzb.zzH();
                int iMin2 = Math.min(zzenVar.zza(), 128 - this.zzg);
                zzenVar.zzB(bArrZzH, this.zzg, iMin2);
                int i13 = this.zzg + iMin2;
                this.zzg = i13;
                if (i13 == 128) {
                    this.zza.zzj(0);
                    zzyu zzyuVarZze = zzyv.zze(this.zza);
                    zzaf zzafVar = this.zzj;
                    if (zzafVar == null || zzyuVarZze.zzc != zzafVar.zzz || zzyuVarZze.zzb != zzafVar.zzA || !zzew.zzU(zzyuVarZze.zza, zzafVar.zzm)) {
                        zzad zzadVar = new zzad();
                        zzadVar.zzH(this.zzd);
                        zzadVar.zzS(zzyuVarZze.zza);
                        zzadVar.zzw(zzyuVarZze.zzc);
                        zzadVar.zzT(zzyuVarZze.zzb);
                        zzadVar.zzK(this.zzc);
                        zzadVar.zzO(zzyuVarZze.zzf);
                        if ("audio/ac3".equals(zzyuVarZze.zza)) {
                            zzadVar.zzv(zzyuVarZze.zzf);
                        }
                        zzaf zzafVarZzY = zzadVar.zzY();
                        this.zzj = zzafVarZzY;
                        this.zze.zzk(zzafVarZzY);
                    }
                    this.zzk = zzyuVarZze.zzd;
                    this.zzi = (((long) zzyuVarZze.zze) * 1000000) / ((long) this.zzj.zzA);
                    this.zzb.zzF(0);
                    this.zze.zzq(this.zzb, 128);
                    this.zzf = 2;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzb(zzzx zzzxVar, zzaiz zzaizVar) {
        zzaizVar.zzc();
        this.zzd = zzaizVar.zzb();
        this.zze = zzzxVar.zzv(zzaizVar.zza(), 1);
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzd(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.zzl = j10;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zze() {
        this.zzf = 0;
        this.zzg = 0;
        this.zzh = false;
        this.zzl = -9223372036854775807L;
    }
}
