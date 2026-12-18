package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.openxml4j.opc.ContentTypes;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaci implements zzzu {
    private zzzx zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private zzaef zzg;
    private zzzv zzh;
    private zzacl zzi;
    private zzagc zzj;
    private final zzen zza = new zzen(6);
    private long zzf = -1;

    private final int zze(zzzv zzzvVar) {
        this.zza.zzC(2);
        ((zzzk) zzzvVar).zzm(this.zza.zzH(), 0, 2, false);
        return this.zza.zzo();
    }

    private final void zzf() {
        zzg(new zzbp[0]);
        zzzx zzzxVar = this.zzb;
        zzzxVar.getClass();
        zzzxVar.zzC();
        this.zzb.zzN(new zzaaw(-9223372036854775807L, 0L));
        this.zzc = 6;
    }

    private final void zzg(zzbp... zzbpVarArr) {
        zzzx zzzxVar = this.zzb;
        zzzxVar.getClass();
        zzabb zzabbVarZzv = zzzxVar.zzv(1024, 4);
        zzad zzadVar = new zzad();
        zzadVar.zzz(ContentTypes.IMAGE_JPEG);
        zzadVar.zzM(new zzbq(-9223372036854775807L, zzbpVarArr));
        zzabbVarZzv.zzk(zzadVar.zzY());
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e0  */
    @Override // com.google.android.gms.internal.ads.zzzu
    public final int zza(zzzv zzzvVar, zzaau zzaauVar) throws zzbu, EOFException, InterruptedIOException {
        int i10;
        String strZzv;
        zzack zzackVarZza;
        zzaef zzaefVar;
        long j10;
        int i11 = this.zzc;
        if (i11 == 0) {
            this.zza.zzC(2);
            ((zzzk) zzzvVar).zzn(this.zza.zzH(), 0, 2, false);
            int iZzo = this.zza.zzo();
            this.zzd = iZzo;
            if (iZzo == 65498) {
                if (this.zzf != -1) {
                    this.zzc = 4;
                    return 0;
                }
                zzf();
                return 0;
            }
            if ((iZzo >= 65488 && iZzo <= 65497) || iZzo == 65281) {
                return 0;
            }
            this.zzc = 1;
            return 0;
        }
        if (i11 == 1) {
            this.zza.zzC(2);
            ((zzzk) zzzvVar).zzn(this.zza.zzH(), 0, 2, false);
            this.zze = this.zza.zzo() - 2;
            this.zzc = 2;
            return 0;
        }
        if (i11 != 2) {
            if (i11 != 4) {
                if (i11 != 5) {
                    if (i11 == 6) {
                        return -1;
                    }
                    throw new IllegalStateException();
                }
                if (this.zzi == null || zzzvVar != this.zzh) {
                    this.zzh = zzzvVar;
                    this.zzi = new zzacl(zzzvVar, this.zzf);
                }
                zzagc zzagcVar = this.zzj;
                zzagcVar.getClass();
                int iZza = zzagcVar.zza(this.zzi, zzaauVar);
                if (iZza == 1) {
                    zzaauVar.zza += this.zzf;
                }
                return iZza;
            }
            long jZzf = zzzvVar.zzf();
            long j11 = this.zzf;
            if (jZzf != j11) {
                zzaauVar.zza = j11;
                return 1;
            }
            if (zzzvVar.zzm(this.zza.zzH(), 0, 1, true)) {
                zzzvVar.zzj();
                if (this.zzj == null) {
                    this.zzj = new zzagc(0);
                }
                zzacl zzaclVar = new zzacl(zzzvVar, this.zzf);
                this.zzi = zzaclVar;
                if (this.zzj.zzd(zzaclVar)) {
                    zzagc zzagcVar2 = this.zzj;
                    long j12 = this.zzf;
                    zzzx zzzxVar = this.zzb;
                    zzzxVar.getClass();
                    zzagcVar2.zzb(new zzacn(j12, zzzxVar));
                    zzaef zzaefVar2 = this.zzg;
                    zzaefVar2.getClass();
                    zzg(zzaefVar2);
                    this.zzc = 5;
                } else {
                    zzf();
                }
            } else {
                zzf();
            }
            return 0;
        }
        if (this.zzd == 65505) {
            zzen zzenVar = new zzen(this.zze);
            ((zzzk) zzzvVar).zzn(zzenVar.zzH(), 0, this.zze, false);
            if (this.zzg == null && "http://ns.adobe.com/xap/1.0/".equals(zzenVar.zzv((char) 0)) && (strZzv = zzenVar.zzv((char) 0)) != null) {
                long jZzd = zzzvVar.zzd();
                if (jZzd == -1 || (zzackVarZza = zzaco.zza(strZzv)) == null || zzackVarZza.zzb.size() < 2) {
                    zzaefVar = null;
                } else {
                    int size = zzackVarZza.zzb.size() - 1;
                    long j13 = -1;
                    long j14 = -1;
                    long j15 = -1;
                    long j16 = -1;
                    boolean z10 = false;
                    while (size >= 0) {
                        zzacj zzacjVar = (zzacj) zzackVarZza.zzb.get(size);
                        boolean zEquals = "video/mp4".equals(zzacjVar.zza) | z10;
                        if (size == 0) {
                            jZzd -= zzacjVar.zzd;
                            j10 = 0;
                        } else {
                            j10 = jZzd - zzacjVar.zzc;
                        }
                        long j17 = jZzd;
                        jZzd = j10;
                        if (zEquals && jZzd != j17) {
                            j16 = j17 - jZzd;
                            j15 = jZzd;
                            zEquals = false;
                        }
                        if (size == 0) {
                            j14 = j17;
                        }
                        if (size == 0) {
                            j13 = jZzd;
                        }
                        size--;
                        z10 = zEquals;
                    }
                    if (j15 == -1 || j16 == -1 || j13 == -1 || j14 == -1) {
                        zzaefVar = null;
                    } else {
                        zzaefVar = new zzaef(j13, j14, zzackVarZza.zza, j15, j16);
                    }
                }
                this.zzg = zzaefVar;
                if (zzaefVar != null) {
                    this.zzf = zzaefVar.zzd;
                }
            }
            i10 = 0;
        } else {
            i10 = 0;
            ((zzzk) zzzvVar).zzo(this.zze, false);
        }
        this.zzc = i10;
        return i10;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzb(zzzx zzzxVar) {
        this.zzb = zzzxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzc(long j10, long j11) {
        if (j10 == 0) {
            this.zzc = 0;
            this.zzj = null;
        } else if (this.zzc == 5) {
            zzagc zzagcVar = this.zzj;
            zzagcVar.getClass();
            zzagcVar.zzc(j10, j11);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final boolean zzd(zzzv zzzvVar) throws EOFException, InterruptedIOException {
        if (zze(zzzvVar) != 65496) {
            return false;
        }
        int iZze = zze(zzzvVar);
        this.zzd = iZze;
        if (iZze == 65504) {
            this.zza.zzC(2);
            zzzk zzzkVar = (zzzk) zzzvVar;
            zzzkVar.zzm(this.zza.zzH(), 0, 2, false);
            zzzkVar.zzl(this.zza.zzo() - 2, false);
            iZze = zze(zzzvVar);
            this.zzd = iZze;
        }
        if (iZze == 65505) {
            zzzk zzzkVar2 = (zzzk) zzzvVar;
            zzzkVar2.zzl(2, false);
            this.zza.zzC(6);
            zzzkVar2.zzm(this.zza.zzH(), 0, 6, false);
            if (this.zza.zzs() == 1165519206 && this.zza.zzo() == 0) {
                return true;
            }
        }
        return false;
    }
}
