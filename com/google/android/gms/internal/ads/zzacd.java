package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zzacd implements zzzu {
    public static final zzaab zza = new zzaab() { // from class: com.google.android.gms.internal.ads.zzacc
        @Override // com.google.android.gms.internal.ads.zzaab
        public final zzzu[] zza() {
            return new zzzu[]{new zzacd()};
        }

        @Override // com.google.android.gms.internal.ads.zzaab
        public final /* synthetic */ zzzu[] zzb(Uri uri, Map map) {
            return zzaaa.zza(this, uri, map);
        }
    };
    private zzzx zzg;
    private boolean zzi;
    private long zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private boolean zzo;
    private zzacb zzp;
    private zzach zzq;
    private final zzen zzb = new zzen(4);
    private final zzen zzc = new zzen(9);
    private final zzen zzd = new zzen(11);
    private final zzen zze = new zzen();
    private final zzace zzf = new zzace();
    private int zzh = 1;

    private final zzen zze(zzzv zzzvVar) throws EOFException, InterruptedIOException {
        if (this.zzm > this.zze.zzb()) {
            zzen zzenVar = this.zze;
            int iZzb = zzenVar.zzb();
            zzenVar.zzD(new byte[Math.max(iZzb + iZzb, this.zzm)], 0);
        } else {
            this.zze.zzF(0);
        }
        this.zze.zzE(this.zzm);
        ((zzzk) zzzvVar).zzn(this.zze.zzH(), 0, this.zzm, false);
        return this.zze;
    }

    @RequiresNonNull({"extractorOutput"})
    private final void zzf() {
        if (this.zzo) {
            return;
        }
        this.zzg.zzN(new zzaaw(-9223372036854775807L, 0L));
        this.zzo = true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0009 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzzu
    public final int zza(zzzv zzzvVar, zzaau zzaauVar) throws EOFException, InterruptedIOException {
        long j10;
        boolean zZzf;
        boolean z10;
        zzacg zzacgVar;
        long j11;
        zzdl.zzb(this.zzg);
        while (true) {
            int i10 = this.zzh;
            int i11 = 8;
            if (i10 != 1) {
                if (i10 == 2) {
                    ((zzzk) zzzvVar).zzo(this.zzk, false);
                    this.zzk = 0;
                    this.zzh = 3;
                } else if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException();
                    }
                    if (this.zzi) {
                        j10 = this.zzj + this.zzn;
                    } else {
                        j10 = this.zzf.zzc() == -9223372036854775807L ? 0L : this.zzn;
                    }
                    int i12 = this.zzl;
                    if (i12 == 8) {
                        if (this.zzp != null) {
                            zzf();
                            zzacgVar = this.zzp;
                        }
                        zZzf = zzacgVar.zzf(zze(zzzvVar), j10);
                        z10 = true;
                        if (!this.zzi && zZzf) {
                            this.zzi = true;
                            if (this.zzf.zzc() == -9223372036854775807L) {
                                j11 = -this.zzn;
                            } else {
                                j11 = 0;
                            }
                            this.zzj = j11;
                        }
                        this.zzk = 4;
                        this.zzh = 2;
                        if (z10) {
                            return 0;
                        }
                    } else {
                        i11 = i12;
                    }
                    if (i11 == 9) {
                        if (this.zzq != null) {
                            zzf();
                            zzacgVar = this.zzq;
                            zZzf = zzacgVar.zzf(zze(zzzvVar), j10);
                            z10 = true;
                        }
                        if (!this.zzi) {
                            this.zzi = true;
                            if (this.zzf.zzc() == -9223372036854775807L) {
                                j11 = -this.zzn;
                            } else {
                                j11 = 0;
                            }
                            this.zzj = j11;
                        }
                        this.zzk = 4;
                        this.zzh = 2;
                        if (z10) {
                            return 0;
                        }
                    } else {
                        if (i11 == 18 && !this.zzo) {
                            zZzf = this.zzf.zzf(zze(zzzvVar), j10);
                            zzace zzaceVar = this.zzf;
                            long jZzc = zzaceVar.zzc();
                            if (jZzc != -9223372036854775807L) {
                                this.zzg.zzN(new zzaam(zzaceVar.zzd(), zzaceVar.zze(), jZzc));
                                this.zzo = true;
                            }
                            z10 = true;
                        }
                        if (!this.zzi) {
                            this.zzi = true;
                            if (this.zzf.zzc() == -9223372036854775807L) {
                                j11 = -this.zzn;
                            } else {
                                j11 = 0;
                            }
                            this.zzj = j11;
                        }
                        this.zzk = 4;
                        this.zzh = 2;
                        if (z10) {
                            return 0;
                        }
                    }
                    ((zzzk) zzzvVar).zzo(this.zzm, false);
                    zZzf = false;
                    z10 = false;
                    if (!this.zzi) {
                        this.zzi = true;
                        if (this.zzf.zzc() == -9223372036854775807L) {
                            j11 = -this.zzn;
                        } else {
                            j11 = 0;
                        }
                        this.zzj = j11;
                    }
                    this.zzk = 4;
                    this.zzh = 2;
                    if (z10) {
                        return 0;
                    }
                } else {
                    if (!zzzvVar.zzn(this.zzd.zzH(), 0, 11, true)) {
                        return -1;
                    }
                    this.zzd.zzF(0);
                    this.zzl = this.zzd.zzk();
                    this.zzm = this.zzd.zzm();
                    this.zzn = this.zzd.zzm();
                    this.zzn = (((long) (this.zzd.zzk() << 24)) | this.zzn) * 1000;
                    this.zzd.zzG(3);
                    this.zzh = 4;
                }
            } else {
                if (!zzzvVar.zzn(this.zzc.zzH(), 0, 9, true)) {
                    return -1;
                }
                this.zzc.zzF(0);
                this.zzc.zzG(4);
                int iZzk = this.zzc.zzk();
                int i13 = iZzk & 4;
                int i14 = iZzk & 1;
                if (i13 != 0 && this.zzp == null) {
                    this.zzp = new zzacb(this.zzg.zzv(8, 1));
                }
                if (i14 != 0 && this.zzq == null) {
                    this.zzq = new zzach(this.zzg.zzv(9, 2));
                }
                this.zzg.zzC();
                this.zzk = this.zzc.zze() - 5;
                this.zzh = 2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzb(zzzx zzzxVar) {
        this.zzg = zzzxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzc(long j10, long j11) {
        if (j10 == 0) {
            this.zzh = 1;
            this.zzi = false;
        } else {
            this.zzh = 3;
        }
        this.zzk = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final boolean zzd(zzzv zzzvVar) throws EOFException, InterruptedIOException {
        zzzk zzzkVar = (zzzk) zzzvVar;
        zzzkVar.zzm(this.zzb.zzH(), 0, 3, false);
        this.zzb.zzF(0);
        if (this.zzb.zzm() != 4607062) {
            return false;
        }
        zzzkVar.zzm(this.zzb.zzH(), 0, 2, false);
        this.zzb.zzF(0);
        if ((this.zzb.zzo() & 250) != 0) {
            return false;
        }
        zzzkVar.zzm(this.zzb.zzH(), 0, 4, false);
        this.zzb.zzF(0);
        int iZze = this.zzb.zze();
        zzzvVar.zzj();
        zzzk zzzkVar2 = (zzzk) zzzvVar;
        zzzkVar2.zzl(iZze, false);
        zzzkVar2.zzm(this.zzb.zzH(), 0, 4, false);
        this.zzb.zzF(0);
        return this.zzb.zze() == 0;
    }
}
