package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaie implements zzaja {
    private final zzahn zza;
    private final zzem zzb = new zzem(new byte[10], 10);
    private int zzc = 0;
    private int zzd;
    private zzeu zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    public zzaie(zzahn zzahnVar) {
        this.zza = zzahnVar;
    }

    private final void zzd(int i10) {
        this.zzc = i10;
        this.zzd = 0;
    }

    private final boolean zze(zzen zzenVar, byte[] bArr, int i10) {
        int iMin = Math.min(zzenVar.zza(), i10 - this.zzd);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            zzenVar.zzG(iMin);
        } else {
            zzenVar.zzB(bArr, this.zzd, iMin);
        }
        int i11 = this.zzd + iMin;
        this.zzd = i11;
        return i11 == i10;
    }

    @Override // com.google.android.gms.internal.ads.zzaja
    public final void zza(zzen zzenVar, int i10) {
        long jZzb;
        long j10;
        zzdl.zzb(this.zze);
        int i11 = -1;
        int i12 = 2;
        int i13 = 1;
        if ((i10 & 1) != 0) {
            int i14 = this.zzc;
            if (i14 != 0 && i14 != 1) {
                if (i14 != 2) {
                    int i15 = this.zzj;
                    if (i15 != -1) {
                        zzee.zze("PesReader", "Unexpected start indicator: expected " + i15 + " more bytes");
                    }
                    this.zza.zzc();
                } else {
                    zzee.zze("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            zzd(1);
        }
        int i16 = i10;
        while (zzenVar.zza() > 0) {
            int i17 = this.zzc;
            if (i17 != 0) {
                if (i17 != i13) {
                    if (i17 != i12) {
                        int iZza = zzenVar.zza();
                        int i18 = this.zzj;
                        int i19 = i18 != i11 ? iZza - i18 : 0;
                        if (i19 > 0) {
                            iZza -= i19;
                            zzenVar.zzE(zzenVar.zzc() + iZza);
                        }
                        this.zza.zza(zzenVar);
                        int i20 = this.zzj;
                        if (i20 != i11) {
                            int i21 = i20 - iZza;
                            this.zzj = i21;
                            if (i21 == 0) {
                                this.zza.zzc();
                                zzd(i13);
                            }
                        }
                    } else {
                        if (zze(zzenVar, this.zzb.zza, Math.min(10, this.zzi)) && zze(zzenVar, null, this.zzi)) {
                            this.zzb.zzj(0);
                            if (this.zzf) {
                                this.zzb.zzl(4);
                                long jZzd = this.zzb.zzd(3);
                                this.zzb.zzl(i13);
                                int iZzd = this.zzb.zzd(15) << 15;
                                this.zzb.zzl(i13);
                                long jZzd2 = this.zzb.zzd(15);
                                this.zzb.zzl(i13);
                                if (this.zzh || !this.zzg) {
                                    j10 = jZzd2;
                                } else {
                                    this.zzb.zzl(4);
                                    long jZzd3 = ((long) this.zzb.zzd(3)) << 30;
                                    this.zzb.zzl(i13);
                                    int iZzd2 = this.zzb.zzd(15) << 15;
                                    this.zzb.zzl(i13);
                                    long jZzd4 = this.zzb.zzd(15);
                                    this.zzb.zzl(i13);
                                    j10 = jZzd2;
                                    this.zze.zzb(jZzd3 | ((long) iZzd2) | jZzd4);
                                    this.zzh = true;
                                }
                                jZzb = this.zze.zzb((jZzd << 30) | ((long) iZzd) | j10);
                            } else {
                                jZzb = -9223372036854775807L;
                            }
                            i16 |= true != this.zzk ? 0 : 4;
                            this.zza.zzd(jZzb, i16);
                            zzd(3);
                            i11 = -1;
                            i12 = 2;
                            i13 = 1;
                        }
                    }
                } else if (zze(zzenVar, this.zzb.zza, 9)) {
                    int i22 = 0;
                    this.zzb.zzj(0);
                    int iZzd3 = this.zzb.zzd(24);
                    i13 = 1;
                    if (iZzd3 != 1) {
                        zzee.zze("PesReader", "Unexpected start code prefix: " + iZzd3);
                        i11 = -1;
                        this.zzj = -1;
                    } else {
                        this.zzb.zzl(8);
                        int iZzd4 = this.zzb.zzd(16);
                        this.zzb.zzl(5);
                        this.zzk = this.zzb.zzn();
                        this.zzb.zzl(2);
                        this.zzf = this.zzb.zzn();
                        this.zzg = this.zzb.zzn();
                        this.zzb.zzl(6);
                        int iZzd5 = this.zzb.zzd(8);
                        this.zzi = iZzd5;
                        if (iZzd4 == 0) {
                            this.zzj = -1;
                        } else {
                            int i23 = (iZzd4 - 3) - iZzd5;
                            this.zzj = i23;
                            if (i23 < 0) {
                                zzee.zze("PesReader", "Found negative packet payload size: " + i23);
                                i11 = -1;
                                this.zzj = -1;
                            }
                            i22 = 2;
                        }
                        i11 = -1;
                        i22 = 2;
                    }
                    zzd(i22);
                } else {
                    i11 = -1;
                    i13 = 1;
                }
            } else {
                zzenVar.zzG(zzenVar.zza());
            }
            i12 = 2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaja
    public final void zzb(zzeu zzeuVar, zzzx zzzxVar, zzaiz zzaizVar) {
        this.zze = zzeuVar;
        this.zza.zzb(zzzxVar, zzaizVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaja
    public final void zzc() {
        this.zzc = 0;
        this.zzd = 0;
        this.zzh = false;
        this.zza.zze();
    }
}
