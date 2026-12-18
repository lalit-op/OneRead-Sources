package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzabo implements zzzu {
    private int zzc;
    private zzabp zze;
    private long zzh;
    private zzabr zzi;
    private int zzm;
    private boolean zzn;
    private final zzen zza = new zzen(12);
    private final zzabn zzb = new zzabn(null);
    private zzzx zzd = new zzzs();
    private zzabr[] zzg = new zzabr[0];
    private long zzk = -1;
    private long zzl = -1;
    private int zzj = -1;
    private long zzf = -9223372036854775807L;

    private final zzabr zzf(int i10) {
        for (zzabr zzabrVar : this.zzg) {
            if (zzabrVar.zzg(i10)) {
                return zzabrVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x030c  */
    @Override // com.google.android.gms.internal.ads.zzzu
    public final int zza(zzzv zzzvVar, zzaau zzaauVar) throws zzbu, EOFException, InterruptedIOException {
        boolean z10;
        int i10;
        int i11;
        int i12;
        String str;
        long j10;
        long jZzf;
        long j11 = this.zzh;
        int i13 = 0;
        if (j11 != -1) {
            long jZzf2 = zzzvVar.zzf();
            if (j11 < jZzf2 || j11 > 262144 + jZzf2) {
                zzaauVar.zza = j11;
                z10 = true;
            } else {
                ((zzzk) zzzvVar).zzo((int) (j11 - jZzf2), false);
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.zzh = -1L;
        if (z10) {
            return 1;
        }
        int i14 = this.zzc;
        zzabr zzabrVar = null;
        if (i14 == 0) {
            if (!zzd(zzzvVar)) {
                throw zzbu.zza("AVI Header List not found", null);
            }
            ((zzzk) zzzvVar).zzo(12, false);
            this.zzc = 1;
            return 0;
        }
        if (i14 == 1) {
            ((zzzk) zzzvVar).zzn(this.zza.zzH(), 0, 12, false);
            this.zza.zzF(0);
            zzabn zzabnVar = this.zzb;
            zzen zzenVar = this.zza;
            zzabnVar.zza(zzenVar);
            int i15 = zzabnVar.zza;
            if (i15 != 1414744396) {
                throw zzbu.zza("LIST expected, found: " + i15, null);
            }
            zzabnVar.zzc = zzenVar.zzg();
            zzabn zzabnVar2 = this.zzb;
            int i16 = zzabnVar2.zzc;
            if (i16 == 1819436136) {
                this.zzj = zzabnVar2.zzb;
                this.zzc = 2;
                return 0;
            }
            throw zzbu.zza("hdrl expected, found: " + i16, null);
        }
        if (i14 == 2) {
            int i17 = this.zzj - 4;
            zzen zzenVar2 = new zzen(i17);
            ((zzzk) zzzvVar).zzn(zzenVar2.zzH(), 0, i17, false);
            zzabs zzabsVarZzc = zzabs.zzc(1819436136, zzenVar2);
            if (zzabsVarZzc.zza() != 1819436136) {
                throw zzbu.zza("Unexpected header list type " + zzabsVarZzc.zza(), null);
            }
            zzabp zzabpVar = (zzabp) zzabsVarZzc.zzb(zzabp.class);
            if (zzabpVar == null) {
                throw zzbu.zza("AviHeader not found", null);
            }
            this.zze = zzabpVar;
            this.zzf = ((long) zzabpVar.zzc) * ((long) zzabpVar.zza);
            ArrayList arrayList = new ArrayList();
            zzfqk zzfqkVar = zzabsVarZzc.zza;
            int size = zzfqkVar.size();
            int i18 = 0;
            int i19 = 0;
            while (i18 < size) {
                zzabk zzabkVar = (zzabk) zzfqkVar.get(i18);
                if (zzabkVar.zza() == 1819440243) {
                    zzabs zzabsVar = (zzabs) zzabkVar;
                    int i20 = i19 + 1;
                    zzabq zzabqVar = (zzabq) zzabsVar.zzb(zzabq.class);
                    zzabt zzabtVar = (zzabt) zzabsVar.zzb(zzabt.class);
                    if (zzabqVar == null) {
                        str = "Missing Stream Header";
                    } else {
                        if (zzabtVar == null) {
                            str = "Missing Stream Format";
                        } else {
                            i11 = i20;
                            i10 = i18;
                            long jZzw = zzew.zzw(zzabqVar.zzd, ((long) zzabqVar.zzb) * 1000000, zzabqVar.zzc);
                            zzaf zzafVar = zzabtVar.zza;
                            zzad zzadVarZzb = zzafVar.zzb();
                            zzadVarZzb.zzG(i19);
                            int i21 = zzabqVar.zze;
                            if (i21 != 0) {
                                zzadVarZzb.zzL(i21);
                            }
                            zzabu zzabuVar = (zzabu) zzabsVar.zzb(zzabu.class);
                            if (zzabuVar != null) {
                                zzadVarZzb.zzJ(zzabuVar.zza);
                            }
                            int iZzb = zzbt.zzb(zzafVar.zzm);
                            if (iZzb == 1) {
                                i12 = iZzb;
                            } else if (iZzb == 2) {
                                i12 = 2;
                            } else {
                                zzabrVar = null;
                            }
                            zzabb zzabbVarZzv = this.zzd.zzv(i19, i12);
                            zzabbVarZzv.zzk(zzadVarZzb.zzY());
                            zzabrVar = new zzabr(i19, i12, jZzw, zzabqVar.zzd, zzabbVarZzv);
                            this.zzf = jZzw;
                        }
                        if (zzabrVar != null) {
                            arrayList.add(zzabrVar);
                        }
                        i19 = i11;
                    }
                    zzee.zze("AviExtractor", str);
                    i10 = i18;
                    i11 = i20;
                    if (zzabrVar != null) {
                        arrayList.add(zzabrVar);
                    }
                    i19 = i11;
                } else {
                    i10 = i18;
                }
                i18 = i10 + 1;
                i13 = 0;
                zzabrVar = null;
            }
            this.zzg = (zzabr[]) arrayList.toArray(new zzabr[i13]);
            this.zzd.zzC();
            this.zzc = 3;
            return i13;
        }
        if (i14 == 3) {
            long j12 = this.zzk;
            if (j12 != -1 && zzzvVar.zzf() != j12) {
                this.zzh = j12;
                return 0;
            }
            ((zzzk) zzzvVar).zzm(this.zza.zzH(), 0, 12, false);
            zzzvVar.zzj();
            this.zza.zzF(0);
            this.zzb.zza(this.zza);
            int iZzg = this.zza.zzg();
            zzabn zzabnVar3 = this.zzb;
            int i22 = zzabnVar3.zza;
            if (i22 == 1179011410) {
                ((zzzk) zzzvVar).zzo(12, false);
                return 0;
            }
            if (i22 != 1414744396 || iZzg != 1769369453) {
                this.zzh = zzzvVar.zzf() + ((long) zzabnVar3.zzb) + 8;
                return 0;
            }
            long jZzf3 = zzzvVar.zzf();
            this.zzk = jZzf3;
            long j13 = jZzf3 + ((long) zzabnVar3.zzb) + 8;
            this.zzl = j13;
            if (!this.zzn) {
                zzabp zzabpVar2 = this.zze;
                zzabpVar2.getClass();
                if ((zzabpVar2.zzb & 16) == 16) {
                    this.zzc = 4;
                    this.zzh = j13;
                    return 0;
                }
                this.zzd.zzN(new zzaaw(this.zzf, 0L));
                this.zzn = true;
            }
            this.zzh = zzzvVar.zzf() + 12;
            this.zzc = 6;
            return 0;
        }
        if (i14 == 4) {
            ((zzzk) zzzvVar).zzn(this.zza.zzH(), 0, 8, false);
            this.zza.zzF(0);
            int iZzg2 = this.zza.zzg();
            int iZzg3 = this.zza.zzg();
            if (iZzg2 == 829973609) {
                this.zzc = 5;
                this.zzm = iZzg3;
            } else {
                this.zzh = zzzvVar.zzf() + ((long) iZzg3);
            }
            return 0;
        }
        if (i14 == 5) {
            zzen zzenVar3 = new zzen(this.zzm);
            ((zzzk) zzzvVar).zzn(zzenVar3.zzH(), 0, this.zzm, false);
            if (zzenVar3.zza() < 16) {
                j10 = 0;
            } else {
                int iZzc = zzenVar3.zzc();
                zzenVar3.zzG(8);
                long jZzg = zzenVar3.zzg();
                long j14 = this.zzk;
                j10 = jZzg > j14 ? 0L : j14 + 8;
                zzenVar3.zzF(iZzc);
            }
            while (zzenVar3.zza() >= 16) {
                int iZzg4 = zzenVar3.zzg();
                int iZzg5 = zzenVar3.zzg();
                long jZzg2 = ((long) zzenVar3.zzg()) + j10;
                zzenVar3.zzg();
                zzabr zzabrVarZzf = zzf(iZzg4);
                if (zzabrVarZzf != null) {
                    if ((iZzg5 & 16) == 16) {
                        zzabrVarZzf.zzb(jZzg2);
                    }
                    zzabrVarZzf.zzd();
                }
            }
            for (zzabr zzabrVar2 : this.zzg) {
                zzabrVar2.zzc();
            }
            this.zzn = true;
            this.zzd.zzN(new zzabl(this, this.zzf));
            this.zzc = 6;
            this.zzh = this.zzk;
            return 0;
        }
        if (zzzvVar.zzf() >= this.zzl) {
            return -1;
        }
        zzabr zzabrVar3 = this.zzi;
        if (zzabrVar3 != null) {
            if (!zzabrVar3.zzh(zzzvVar)) {
                return 0;
            }
            this.zzi = null;
            return 0;
        }
        if ((zzzvVar.zzf() & 1) == 1) {
            ((zzzk) zzzvVar).zzo(1, false);
        }
        zzzk zzzkVar = (zzzk) zzzvVar;
        zzzkVar.zzm(this.zza.zzH(), 0, 12, false);
        this.zza.zzF(0);
        int iZzg6 = this.zza.zzg();
        if (iZzg6 == 1414744396) {
            this.zza.zzF(8);
            zzzkVar.zzo(this.zza.zzg() != 1769369453 ? 8 : 12, false);
            zzzvVar.zzj();
            return 0;
        }
        int iZzg7 = this.zza.zzg();
        if (iZzg6 == 1263424842) {
            jZzf = zzzvVar.zzf() + ((long) iZzg7) + 8;
        } else {
            zzzkVar.zzo(8, false);
            zzzvVar.zzj();
            zzabr zzabrVarZzf2 = zzf(iZzg6);
            if (zzabrVarZzf2 != null) {
                zzabrVarZzf2.zze(iZzg7);
                this.zzi = zzabrVarZzf2;
                return 0;
            }
            jZzf = zzzvVar.zzf() + ((long) iZzg7);
        }
        this.zzh = jZzf;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzb(zzzx zzzxVar) {
        this.zzc = 0;
        this.zzd = zzzxVar;
        this.zzh = -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzc(long j10, long j11) {
        int i10;
        this.zzh = -1L;
        this.zzi = null;
        for (zzabr zzabrVar : this.zzg) {
            zzabrVar.zzf(j10);
        }
        if (j10 != 0) {
            i10 = 6;
        } else {
            if (this.zzg.length == 0) {
                this.zzc = 0;
                return;
            }
            i10 = 3;
        }
        this.zzc = i10;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final boolean zzd(zzzv zzzvVar) {
        ((zzzk) zzzvVar).zzm(this.zza.zzH(), 0, 12, false);
        this.zza.zzF(0);
        if (this.zza.zzg() != 1179011410) {
            return false;
        }
        this.zza.zzG(4);
        return this.zza.zzg() == 541677121;
    }
}
