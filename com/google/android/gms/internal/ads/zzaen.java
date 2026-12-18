package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes2.dex */
final class zzaen implements zzaep {
    private final byte[] zza = new byte[8];
    private final ArrayDeque zzb = new ArrayDeque();
    private final zzaew zzc = new zzaew();
    private zzaeo zzd;
    private int zze;
    private int zzf;
    private long zzg;

    private final long zzd(zzzv zzzvVar, int i10) throws EOFException, InterruptedIOException {
        ((zzzk) zzzvVar).zzn(this.zza, 0, i10, false);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = (j10 << 8) | ((long) (this.zza[i11] & 255));
        }
        return j10;
    }

    @Override // com.google.android.gms.internal.ads.zzaep
    public final void zza(zzaeo zzaeoVar) {
        this.zzd = zzaeoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaep
    public final void zzb() {
        this.zze = 0;
        this.zzb.clear();
        this.zzc.zze();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00af  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:57:0x0101  */
    /* JADX WARN: Code duplicated, block: B:59:0x010a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0110 A[LOOP:2: B:58:0x0108->B:61:0x0110, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x011f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0132  */
    /* JADX WARN: Code duplicated, block: B:69:0x0138  */
    /* JADX WARN: Code duplicated, block: B:71:0x0145  */
    /* JADX WARN: Code duplicated, block: B:73:0x0158  */
    /* JADX WARN: Code duplicated, block: B:75:0x017a A[LOOP:0: B:3:0x0005->B:75:0x017a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:78:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0112 A[EDGE_INSN: B:84:0x0112->B:62:0x0112 BREAK  A[LOOP:2: B:58:0x0108->B:61:0x0110], SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x011f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x0145, please report this as an issue */
    @Override // com.google.android.gms.internal.ads.zzaep
    public final boolean zzc(zzzv zzzvVar) throws zzbu, EOFException, InterruptedIOException {
        int i10;
        zzaes zzaesVar;
        zzaeu zzaeuVar;
        int iZzn;
        long j10;
        long j11;
        int i11;
        byte[] bArr;
        String str;
        int i12;
        long j12;
        int i13;
        long jZzd;
        double dLongBitsToDouble;
        zzzk zzzkVar;
        int iZzb;
        int iZzc;
        zzdl.zzb(this.zzd);
        while (true) {
            zzaem zzaemVar = (zzaem) this.zzb.peek();
            if (zzaemVar != null && zzzvVar.zzf() >= zzaemVar.zzb) {
                ((zzaes) this.zzd).zza.zzh(((zzaem) this.zzb.pop()).zza);
                return true;
            }
            int i14 = this.zze;
            if (i14 == 0) {
                long jZzd2 = this.zzc.zzd(zzzvVar, true, false, 4);
                if (jZzd2 == -2) {
                    zzzvVar.zzj();
                    while (true) {
                        zzzkVar = (zzzk) zzzvVar;
                        zzzkVar.zzm(this.zza, 0, 4, false);
                        iZzb = zzaew.zzb(this.zza[0]);
                        if (iZzb != -1 && iZzb <= 4) {
                            iZzc = (int) zzaew.zzc(this.zza, iZzb, false);
                            zzaeu zzaeuVar2 = ((zzaes) this.zzd).zza;
                            if (zzaeu.zzo(iZzc)) {
                                break;
                            }
                        }
                        zzzkVar.zzo(1, false);
                    }
                    zzzkVar.zzo(iZzb, false);
                    jZzd2 = iZzc;
                }
                if (jZzd2 == -1) {
                    return false;
                }
                this.zzf = (int) jZzd2;
                this.zze = 1;
            } else {
                if (i14 == 1) {
                }
                zzaeo zzaeoVar = this.zzd;
                i10 = this.zzf;
                zzaesVar = (zzaes) zzaeoVar;
                zzaeuVar = zzaesVar.zza;
                iZzn = zzaeu.zzn(i10);
                if (iZzn != 0) {
                    if (iZzn != 1) {
                        long jZzf = zzzvVar.zzf();
                        this.zzb.push(new zzaem(i10, this.zzg + jZzf, null));
                        ((zzaes) this.zzd).zza.zzk(this.zzf, jZzf, this.zzg);
                        this.zze = 0;
                        return true;
                    }
                    if (iZzn != 2) {
                        j10 = this.zzg;
                        if (j10 <= 8) {
                            throw zzbu.zza("Invalid integer size: " + j10, null);
                        }
                        zzaesVar.zza.zzj(i10, zzd(zzzvVar, (int) j10));
                        this.zze = 0;
                        return true;
                    }
                    if (iZzn != 3) {
                        if (iZzn != 4) {
                            zzaeuVar.zzg(i10, (int) this.zzg, zzzvVar);
                            this.zze = 0;
                            return true;
                        }
                        j12 = this.zzg;
                        if (j12 == 4 && j12 != 8) {
                            throw zzbu.zza("Invalid float size: " + j12, null);
                        }
                        i13 = (int) j12;
                        jZzd = zzd(zzzvVar, i13);
                        if (i13 == 4) {
                            dLongBitsToDouble = Float.intBitsToFloat((int) jZzd);
                        } else {
                            dLongBitsToDouble = Double.longBitsToDouble(jZzd);
                        }
                        zzaesVar.zza.zzi(i10, dLongBitsToDouble);
                        this.zze = 0;
                        return true;
                    }
                    j11 = this.zzg;
                    if (j11 <= 2147483647L) {
                        throw zzbu.zza("String element size: " + j11, null);
                    }
                    i11 = (int) j11;
                    if (i11 == 0) {
                        str = "";
                    } else {
                        bArr = new byte[i11];
                        ((zzzk) zzzvVar).zzn(bArr, 0, i11, false);
                        while (i11 > 0) {
                            i12 = i11 - 1;
                            if (bArr[i12] == 0) {
                                break;
                            }
                            i11 = i12;
                        }
                        str = new String(bArr, 0, i11);
                    }
                    zzaesVar.zza.zzl(i10, str);
                    this.zze = 0;
                    return true;
                }
                ((zzzk) zzzvVar).zzo((int) this.zzg, false);
                this.zze = 0;
            }
            this.zzg = this.zzc.zzd(zzzvVar, false, true, 8);
            this.zze = 2;
            zzaeo zzaeoVar2 = this.zzd;
            i10 = this.zzf;
            zzaesVar = (zzaes) zzaeoVar2;
            zzaeuVar = zzaesVar.zza;
            iZzn = zzaeu.zzn(i10);
            if (iZzn != 0) {
                if (iZzn != 1) {
                    long jZzf2 = zzzvVar.zzf();
                    this.zzb.push(new zzaem(i10, this.zzg + jZzf2, null));
                    ((zzaes) this.zzd).zza.zzk(this.zzf, jZzf2, this.zzg);
                    this.zze = 0;
                    return true;
                }
                if (iZzn != 2) {
                    j10 = this.zzg;
                    if (j10 <= 8) {
                        throw zzbu.zza("Invalid integer size: " + j10, null);
                    }
                    zzaesVar.zza.zzj(i10, zzd(zzzvVar, (int) j10));
                    this.zze = 0;
                    return true;
                }
                if (iZzn != 3) {
                    if (iZzn != 4) {
                        zzaeuVar.zzg(i10, (int) this.zzg, zzzvVar);
                        this.zze = 0;
                        return true;
                    }
                    j12 = this.zzg;
                    if (j12 == 4) {
                    }
                    i13 = (int) j12;
                    jZzd = zzd(zzzvVar, i13);
                    if (i13 == 4) {
                        dLongBitsToDouble = Float.intBitsToFloat((int) jZzd);
                    } else {
                        dLongBitsToDouble = Double.longBitsToDouble(jZzd);
                    }
                    zzaesVar.zza.zzi(i10, dLongBitsToDouble);
                    this.zze = 0;
                    return true;
                }
                j11 = this.zzg;
                if (j11 <= 2147483647L) {
                    throw zzbu.zza("String element size: " + j11, null);
                }
                i11 = (int) j11;
                if (i11 == 0) {
                    str = "";
                } else {
                    bArr = new byte[i11];
                    ((zzzk) zzzvVar).zzn(bArr, 0, i11, false);
                    while (i11 > 0) {
                        i12 = i11 - 1;
                        if (bArr[i12] == 0) {
                            break;
                            break;
                        }
                        i11 = i12;
                    }
                    str = new String(bArr, 0, i11);
                }
                zzaesVar.zza.zzl(i10, str);
                this.zze = 0;
                return true;
            }
            ((zzzk) zzzvVar).zzo((int) this.zzg, false);
            this.zze = 0;
        }
    }
}
