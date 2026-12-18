package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.EOFException;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zzafc implements zzzu {
    public static final zzaab zza = new zzaab() { // from class: com.google.android.gms.internal.ads.zzafa
        @Override // com.google.android.gms.internal.ads.zzaab
        public final zzzu[] zza() {
            return new zzzu[]{new zzafc(0)};
        }

        @Override // com.google.android.gms.internal.ads.zzaab
        public final /* synthetic */ zzzu[] zzb(Uri uri, Map map) {
            return zzaaa.zza(this, uri, map);
        }
    };
    private static final zzadm zzb = new zzadm() { // from class: com.google.android.gms.internal.ads.zzafb
    };
    private final zzen zzc;
    private final zzaan zzd;
    private final zzaaj zze;
    private final zzaal zzf;
    private final zzabb zzg;
    private zzzx zzh;
    private zzabb zzi;
    private zzabb zzj;
    private int zzk;
    private zzbq zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private int zzp;
    private zzafe zzq;
    private boolean zzr;

    public zzafc() {
        this(0);
    }

    public zzafc(int i10) {
        this.zzc = new zzen(10);
        this.zzd = new zzaan();
        this.zze = new zzaaj();
        this.zzm = -9223372036854775807L;
        this.zzf = new zzaal();
        zzzt zzztVar = new zzzt();
        this.zzg = zzztVar;
        this.zzj = zzztVar;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0247  */
    /* JADX WARN: Code duplicated, block: B:110:0x0250  */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0044  */
    /* JADX WARN: Code duplicated, block: B:23:0x006d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    /* JADX WARN: Code duplicated, block: B:27:0x007e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    @RequiresNonNull({"extractorOutput", "realTrackOutput"})
    private final int zzf(zzzv zzzvVar) throws Throwable {
        int iZze;
        int i10;
        int i11;
        int i12;
        zzafe zzafeVarZzh;
        zzaez zzaezVarZza;
        long jZzv;
        if (this.zzk == 0) {
            try {
                zzk(zzzvVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.zzq == null) {
            zzen zzenVar = new zzen(this.zzd.zzc);
            ((zzzk) zzzvVar).zzm(zzenVar.zzH(), 0, this.zzd.zzc, false);
            zzaan zzaanVar = this.zzd;
            int i13 = zzaanVar.zza & 1;
            int i14 = zzaanVar.zze;
            if (i13 != 0) {
                if (i14 != 1) {
                    i11 = 36;
                } else {
                    i11 = 21;
                }
            } else if (i14 != 1) {
                i11 = 21;
            } else {
                i11 = 13;
            }
            if (zzenVar.zzd() >= i11 + 4) {
                zzenVar.zzF(i11);
                int iZze2 = zzenVar.zze();
                if (iZze2 == 1483304551) {
                    i12 = iZze2;
                } else if (iZze2 == 1231971951) {
                    i12 = 1231971951;
                } else if (zzenVar.zzd() >= 40) {
                    zzenVar.zzF(36);
                    if (zzenVar.zze() == 1447187017) {
                        i12 = 1447187017;
                    } else {
                        i12 = 0;
                    }
                } else {
                    i12 = 0;
                }
            } else if (zzenVar.zzd() >= 40) {
                zzenVar.zzF(36);
                if (zzenVar.zze() == 1447187017) {
                    i12 = 1447187017;
                } else {
                    i12 = 0;
                }
            } else {
                i12 = 0;
            }
            if (i12 == 1483304551 || i12 == 1231971951) {
                int i15 = i12;
                zzafg zzafgVarZza = zzafg.zza(zzzvVar.zzd(), zzzvVar.zzf(), this.zzd, zzenVar);
                if (zzafgVarZza != null && !this.zze.zza()) {
                    zzzvVar.zzj();
                    zzzk zzzkVar = (zzzk) zzzvVar;
                    zzzkVar.zzl(i11 + ShapeTypes.FLOW_CHART_MANUAL_INPUT, false);
                    zzzkVar.zzm(this.zzc.zzH(), 0, 3, false);
                    this.zzc.zzF(0);
                    zzaaj zzaajVar = this.zze;
                    int iZzm = this.zzc.zzm();
                    int i16 = iZzm >> 12;
                    int i17 = iZzm & 4095;
                    if (i16 > 0 || i17 > 0) {
                        zzaajVar.zza = i16;
                        zzaajVar.zzb = i17;
                    }
                }
                ((zzzk) zzzvVar).zzo(this.zzd.zzc, false);
                zzafeVarZzh = (zzafgVarZza == null || zzafgVarZza.zzh() || i15 != 1231971951) ? zzafgVarZza : zzh(zzzvVar, false);
            } else if (i12 == 1447187017) {
                zzafeVarZzh = zzaff.zza(zzzvVar.zzd(), zzzvVar.zzf(), this.zzd, zzenVar);
                ((zzzk) zzzvVar).zzo(this.zzd.zzc, false);
            } else {
                zzzvVar.zzj();
                zzafeVarZzh = null;
            }
            zzbq zzbqVar = this.zzl;
            long jZzf = zzzvVar.zzf();
            if (zzbqVar == null) {
                zzaezVarZza = null;
                break;
            }
            int iZza = zzbqVar.zza();
            int i18 = 0;
            while (true) {
                if (i18 >= iZza) {
                    zzaezVarZza = null;
                    break;
                }
                zzbp zzbpVarZzb = zzbqVar.zzb(i18);
                if (zzbpVarZzb instanceof zzadt) {
                    zzadt zzadtVar = (zzadt) zzbpVarZzb;
                    int iZza2 = zzbqVar.zza();
                    int i19 = 0;
                    while (true) {
                        if (i19 >= iZza2) {
                            jZzv = -9223372036854775807L;
                            break;
                        }
                        zzbp zzbpVarZzb2 = zzbqVar.zzb(i19);
                        if (zzbpVarZzb2 instanceof zzadx) {
                            zzadx zzadxVar = (zzadx) zzbpVarZzb2;
                            if (zzadxVar.zzf.equals("TLEN")) {
                                jZzv = zzew.zzv(Long.parseLong((String) zzadxVar.zzc.get(0)));
                                break;
                            }
                        }
                        i19++;
                    }
                    zzaezVarZza = zzaez.zza(jZzf, zzadtVar, jZzv);
                    break;
                }
                i18++;
            }
            if (this.zzr) {
                zzafeVarZzh = new zzafd();
            } else {
                if (zzaezVarZza != null) {
                    zzafeVarZzh = zzaezVarZza;
                } else if (zzafeVarZzh == null) {
                    zzafeVarZzh = null;
                }
                if (zzafeVarZzh != null) {
                    zzafeVarZzh.zzh();
                } else {
                    zzafeVarZzh = zzh(zzzvVar, false);
                }
            }
            this.zzq = zzafeVarZzh;
            this.zzh.zzN(zzafeVarZzh);
            zzabb zzabbVar = this.zzj;
            zzad zzadVar = new zzad();
            zzadVar.zzS(this.zzd.zzb);
            zzadVar.zzL(4096);
            zzadVar.zzw(this.zzd.zze);
            zzadVar.zzT(this.zzd.zzd);
            zzadVar.zzC(this.zze.zza);
            zzadVar.zzD(this.zze.zzb);
            zzadVar.zzM(this.zzl);
            zzabbVar.zzk(zzadVar.zzY());
            this.zzo = zzzvVar.zzf();
        } else {
            long j10 = this.zzo;
            if (j10 != 0) {
                long jZzf2 = zzzvVar.zzf();
                if (jZzf2 < j10) {
                    ((zzzk) zzzvVar).zzo((int) (j10 - jZzf2), false);
                }
            }
        }
        int i20 = this.zzp;
        if (i20 == 0) {
            zzzvVar.zzj();
            if (zzj(zzzvVar)) {
                return -1;
            }
            this.zzc.zzF(0);
            int iZze3 = this.zzc.zze();
            if (!zzi(iZze3, this.zzk) || zzaao.zzb(iZze3) == -1) {
                ((zzzk) zzzvVar).zzo(1, false);
                this.zzk = 0;
            } else {
                this.zzd.zza(iZze3);
                if (this.zzm == -9223372036854775807L) {
                    this.zzm = this.zzq.zzc(zzzvVar.zzf());
                }
                zzaan zzaanVar2 = this.zzd;
                int i21 = zzaanVar2.zzc;
                this.zzp = i21;
                zzafe zzafeVar = this.zzq;
                if (zzafeVar instanceof zzaey) {
                    zzg(this.zzn + ((long) zzaanVar2.zzg));
                    throw null;
                }
                i20 = i21;
                iZze = this.zzj.zze(zzzvVar, i20, true);
                if (iZze == -1) {
                    return -1;
                }
                i10 = this.zzp - iZze;
                this.zzp = i10;
                if (i10 <= 0) {
                    this.zzj.zzs(zzg(this.zzn), 1, this.zzd.zzc, 0, null);
                    this.zzn += (long) this.zzd.zzg;
                    this.zzp = 0;
                    return 0;
                }
            }
        } else {
            iZze = this.zzj.zze(zzzvVar, i20, true);
            if (iZze == -1) {
                return -1;
            }
            i10 = this.zzp - iZze;
            this.zzp = i10;
            if (i10 <= 0) {
                this.zzj.zzs(zzg(this.zzn), 1, this.zzd.zzc, 0, null);
                this.zzn += (long) this.zzd.zzg;
                this.zzp = 0;
                return 0;
            }
        }
        return 0;
    }

    private final long zzg(long j10) {
        return ((j10 * 1000000) / ((long) this.zzd.zzd)) + this.zzm;
    }

    private final zzafe zzh(zzzv zzzvVar, boolean z10) {
        ((zzzk) zzzvVar).zzm(this.zzc.zzH(), 0, 4, false);
        this.zzc.zzF(0);
        this.zzd.zza(this.zzc.zze());
        return new zzaex(zzzvVar.zzd(), zzzvVar.zzf(), this.zzd, false);
    }

    private static boolean zzi(int i10, long j10) {
        return ((long) (i10 & (-128000))) == (j10 & (-128000));
    }

    private final boolean zzj(zzzv zzzvVar) {
        zzafe zzafeVar = this.zzq;
        if (zzafeVar != null) {
            long jZzb = zzafeVar.zzb();
            if (jZzb != -1 && zzzvVar.zze() > jZzb - 4) {
                return true;
            }
        }
        try {
            return !zzzvVar.zzm(this.zzc.zzH(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private final boolean zzk(zzzv zzzvVar, boolean z10) throws Throwable {
        int i10;
        int iZze;
        int iZzb;
        zzzvVar.zzj();
        if (zzzvVar.zzf() == 0) {
            zzbq zzbqVarZza = this.zzf.zza(zzzvVar, null);
            this.zzl = zzbqVarZza;
            if (zzbqVarZza != null) {
                this.zze.zzb(zzbqVarZza);
            }
            iZze = (int) zzzvVar.zze();
            if (!z10) {
                ((zzzk) zzzvVar).zzo(iZze, false);
            }
            i10 = 0;
        } else {
            i10 = 0;
            iZze = 0;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (zzj(zzzvVar)) {
                if (i11 > 0) {
                    break;
                }
                throw new EOFException();
            }
            this.zzc.zzF(0);
            int iZze2 = this.zzc.zze();
            if ((i10 == 0 || zzi(iZze2, i10)) && (iZzb = zzaao.zzb(iZze2)) != -1) {
                i11++;
                if (i11 != 1) {
                    if (i11 == 4) {
                        break;
                    }
                } else {
                    this.zzd.zza(iZze2);
                    i10 = iZze2;
                }
                ((zzzk) zzzvVar).zzl(iZzb - 4, false);
            } else {
                int i13 = i12 + 1;
                if (i12 == (true != z10 ? 131072 : Variant.VT_RESERVED)) {
                    if (z10) {
                        return false;
                    }
                    throw zzbu.zza("Searched too many bytes.", null);
                }
                if (z10) {
                    zzzvVar.zzj();
                    ((zzzk) zzzvVar).zzl(iZze + i13, false);
                } else {
                    ((zzzk) zzzvVar).zzo(1, false);
                }
                i12 = i13;
                i10 = 0;
                i11 = 0;
            }
        }
        if (z10) {
            ((zzzk) zzzvVar).zzo(iZze + i12, false);
        } else {
            zzzvVar.zzj();
        }
        this.zzk = i10;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final int zza(zzzv zzzvVar, zzaau zzaauVar) throws Throwable {
        zzdl.zzb(this.zzi);
        int i10 = zzew.zza;
        int iZzf = zzf(zzzvVar);
        if (iZzf == -1 && (this.zzq instanceof zzaey)) {
            if (this.zzq.zze() != zzg(this.zzn)) {
                throw null;
            }
        }
        return iZzf;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzb(zzzx zzzxVar) {
        this.zzh = zzzxVar;
        zzabb zzabbVarZzv = zzzxVar.zzv(0, 1);
        this.zzi = zzabbVarZzv;
        this.zzj = zzabbVarZzv;
        this.zzh.zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzc(long j10, long j11) {
        this.zzk = 0;
        this.zzm = -9223372036854775807L;
        this.zzn = 0L;
        this.zzp = 0;
        zzafe zzafeVar = this.zzq;
        if (zzafeVar instanceof zzaey) {
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final boolean zzd(zzzv zzzvVar) {
        return zzk(zzzvVar, true);
    }

    public final void zze() {
        this.zzr = true;
    }
}
