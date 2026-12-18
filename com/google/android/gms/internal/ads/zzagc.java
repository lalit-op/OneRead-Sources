package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzagc implements zzzu, zzaax {
    public static final zzaab zza = new zzaab() { // from class: com.google.android.gms.internal.ads.zzafz
        @Override // com.google.android.gms.internal.ads.zzaab
        public final zzzu[] zza() {
            return new zzzu[]{new zzagc(0)};
        }

        @Override // com.google.android.gms.internal.ads.zzaab
        public final /* synthetic */ zzzu[] zzb(Uri uri, Map map) {
            return zzaaa.zza(this, uri, map);
        }
    };
    private final zzen zzb;
    private final zzen zzc;
    private final zzen zzd;
    private final zzen zze;
    private final ArrayDeque zzf;
    private final zzage zzg;
    private final List zzh;
    private int zzi;
    private int zzj;
    private long zzk;
    private int zzl;
    private zzen zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private zzzx zzr;
    private zzagb[] zzs;
    private long[][] zzt;
    private int zzu;
    private long zzv;
    private int zzw;
    private zzaef zzx;

    public zzagc() {
        this(0);
    }

    public zzagc(int i10) {
        this.zzi = 0;
        this.zzg = new zzage();
        this.zzh = new ArrayList();
        this.zze = new zzen(16);
        this.zzf = new ArrayDeque();
        this.zzb = new zzen(zzaar.zza);
        this.zzc = new zzen(4);
        this.zzd = new zzen();
        this.zzn = -1;
        this.zzr = zzzx.zza;
        this.zzs = new zzagb[0];
    }

    private static int zzf(int i10) {
        if (i10 != 1751476579) {
            return i10 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static int zzi(zzagj zzagjVar, long j10) {
        int iZza = zzagjVar.zza(j10);
        return iZza == -1 ? zzagjVar.zzb(j10) : iZza;
    }

    private static long zzj(zzagj zzagjVar, long j10, long j11) {
        int iZzi = zzi(zzagjVar, j10);
        return iZzi == -1 ? j11 : Math.min(zzagjVar.zzc[iZzi], j11);
    }

    private final void zzk() {
        this.zzi = 0;
        this.zzl = 0;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0188 A[LOOP:2: B:72:0x0185->B:74:0x0188, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0197  */
    private final void zzl(long j10) throws zzbu {
        zzbq zzbqVar;
        zzbq zzbqVar2;
        long j11;
        long j12;
        int i10;
        int i11;
        while (!this.zzf.isEmpty() && ((zzafh) this.zzf.peek()).zza == j10) {
            zzafh zzafhVar = (zzafh) this.zzf.pop();
            if (zzafhVar.zzd == 1836019574) {
                ArrayList arrayList = new ArrayList();
                int i12 = this.zzw;
                zzaaj zzaajVar = new zzaaj();
                zzafi zzafiVarZzb = zzafhVar.zzb(1969517665);
                if (zzafiVarZzb != null) {
                    Pair pairZza = zzafr.zza(zzafiVarZzb);
                    zzbq zzbqVar3 = (zzbq) pairZza.first;
                    zzbq zzbqVar4 = (zzbq) pairZza.second;
                    if (zzbqVar3 != null) {
                        zzaajVar.zzb(zzbqVar3);
                    }
                    zzbqVar = zzbqVar4;
                    zzbqVar2 = zzbqVar3;
                } else {
                    zzbqVar = null;
                    zzbqVar2 = null;
                }
                zzafh zzafhVarZza = zzafhVar.zza(1835365473);
                zzbq zzbqVarZzb = zzafhVarZza != null ? zzafr.zzb(zzafhVarZza) : null;
                List listZzc = zzafr.zzc(zzafhVar, zzaajVar, -9223372036854775807L, null, false, i12 == 1, new zzfnj() { // from class: com.google.android.gms.internal.ads.zzaga
                    @Override // com.google.android.gms.internal.ads.zzfnj
                    public final Object apply(Object obj) {
                        zzagg zzaggVar = (zzagg) obj;
                        zzaab zzaabVar = zzagc.zza;
                        return zzaggVar;
                    }
                });
                int size = listZzc.size();
                long j13 = -9223372036854775807L;
                zzbq zzbqVar5 = zzbqVar;
                int size2 = -1;
                int i13 = 0;
                long j14 = -9223372036854775807L;
                while (true) {
                    j11 = 0;
                    if (i13 >= size) {
                        break;
                    }
                    zzagj zzagjVar = (zzagj) listZzc.get(i13);
                    if (zzagjVar.zzb == 0) {
                        j12 = j13;
                    } else {
                        zzagg zzaggVar = zzagjVar.zza;
                        long j15 = zzaggVar.zze;
                        if (j15 == j13) {
                            j15 = zzagjVar.zzh;
                        }
                        long jMax = Math.max(j14, j15);
                        zzagb zzagbVar = new zzagb(zzaggVar, zzagjVar, this.zzr.zzv(i13, zzaggVar.zzb));
                        int i14 = "audio/true-hd".equals(zzaggVar.zzf.zzm) ? zzagjVar.zze * 16 : zzagjVar.zze + 30;
                        zzad zzadVarZzb = zzaggVar.zzf.zzb();
                        zzadVarZzb.zzL(i14);
                        if (zzaggVar.zzb == 2 && j15 > 0 && (i11 = zzagjVar.zzb) > 1) {
                            zzadVarZzb.zzE(i11 / (j15 / 1000000.0f));
                        }
                        if (zzaggVar.zzb == 1 && zzaajVar.zza()) {
                            zzadVarZzb.zzC(zzaajVar.zza);
                            zzadVarZzb.zzD(zzaajVar.zzb);
                        }
                        int i15 = zzaggVar.zzb;
                        zzbq[] zzbqVarArr = new zzbq[2];
                        zzbqVarArr[0] = zzbqVar5;
                        zzbqVarArr[1] = this.zzh.isEmpty() ? null : new zzbq(this.zzh);
                        zzbq zzbqVar6 = new zzbq(-9223372036854775807L, new zzbp[0]);
                        if (i15 != 1) {
                            if (i15 == 2 && zzbqVarZzb != null) {
                                int i16 = 0;
                                while (true) {
                                    if (i16 < zzbqVarZzb.zza()) {
                                        zzbp zzbpVarZzb = zzbqVarZzb.zzb(i16);
                                        if (zzbpVarZzb instanceof zzaec) {
                                            zzaec zzaecVar = (zzaec) zzbpVarZzb;
                                            if ("com.android.capture.fps".equals(zzaecVar.zza)) {
                                                zzbqVar6 = new zzbq(-9223372036854775807L, zzaecVar);
                                                j12 = -9223372036854775807L;
                                                break;
                                            }
                                        }
                                        i16++;
                                    }
                                }
                            }
                            for (i10 = 0; i10 < 2; i10++) {
                                zzbqVar6 = zzbqVar6.zzd(zzbqVarArr[i10]);
                            }
                            if (zzbqVar6.zza() > 0) {
                                zzadVarZzb.zzM(zzbqVar6);
                            }
                            zzagbVar.zzc.zzk(zzadVarZzb.zzY());
                            if (zzaggVar.zzb == 2 && size2 == -1) {
                                size2 = arrayList.size();
                            }
                            arrayList.add(zzagbVar);
                            j14 = jMax;
                        } else if (zzbqVar2 != null) {
                            zzbqVar6 = zzbqVar2;
                        }
                        j12 = -9223372036854775807L;
                        while (i10 < 2) {
                            zzbqVar6 = zzbqVar6.zzd(zzbqVarArr[i10]);
                        }
                        if (zzbqVar6.zza() > 0) {
                            zzadVarZzb.zzM(zzbqVar6);
                        }
                        zzagbVar.zzc.zzk(zzadVarZzb.zzY());
                        if (zzaggVar.zzb == 2) {
                            size2 = arrayList.size();
                        }
                        arrayList.add(zzagbVar);
                        j14 = jMax;
                    }
                    i13++;
                    j13 = j12;
                    zzbqVar5 = zzbqVar5;
                    listZzc = listZzc;
                    size = size;
                }
                this.zzu = size2;
                this.zzv = j14;
                zzagb[] zzagbVarArr = (zzagb[]) arrayList.toArray(new zzagb[0]);
                this.zzs = zzagbVarArr;
                int length = zzagbVarArr.length;
                long[][] jArr = new long[length][];
                int[] iArr = new int[length];
                long[] jArr2 = new long[length];
                boolean[] zArr = new boolean[length];
                for (int i17 = 0; i17 < zzagbVarArr.length; i17++) {
                    jArr[i17] = new long[zzagbVarArr[i17].zzb.zzb];
                    jArr2[i17] = zzagbVarArr[i17].zzb.zzf[0];
                }
                int i18 = 0;
                while (i18 < zzagbVarArr.length) {
                    long j16 = Long.MAX_VALUE;
                    int i19 = -1;
                    for (int i20 = 0; i20 < zzagbVarArr.length; i20++) {
                        if (!zArr[i20]) {
                            long j17 = jArr2[i20];
                            if (j17 <= j16) {
                                i19 = i20;
                                j16 = j17;
                            }
                        }
                    }
                    int i21 = iArr[i19];
                    long[] jArr3 = jArr[i19];
                    jArr3[i21] = j11;
                    zzagj zzagjVar2 = zzagbVarArr[i19].zzb;
                    j11 += (long) zzagjVar2.zzd[i21];
                    int i22 = i21 + 1;
                    iArr[i19] = i22;
                    if (i22 < jArr3.length) {
                        jArr2[i19] = zzagjVar2.zzf[i22];
                    } else {
                        zArr[i19] = true;
                        i18++;
                    }
                }
                this.zzt = jArr;
                this.zzr.zzC();
                this.zzr.zzN(this);
                this.zzf.clear();
                this.zzi = 2;
            } else if (!this.zzf.isEmpty()) {
                ((zzafh) this.zzf.peek()).zzc(zzafhVar);
            }
        }
        if (this.zzi != 2) {
            zzk();
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:218:0x03fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x03f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    /* JADX WARN: Code duplicated, block: B:33:0x007f  */
    @Override // com.google.android.gms.internal.ads.zzzu
    public final int zza(zzzv zzzvVar, zzaau zzaauVar) throws zzbu {
        boolean z10;
        boolean z11;
        long jZzf;
        long j10;
        int i10;
        int i11;
        long j11;
        long j12;
        long j13;
        zzen zzenVar;
        while (true) {
            int i12 = this.zzi;
            if (i12 == 0) {
                if (this.zzl == 0) {
                    if (!zzzvVar.zzn(this.zze.zzH(), 0, 8, true)) {
                        return -1;
                    }
                    this.zzl = 8;
                    this.zze.zzF(0);
                    this.zzk = this.zze.zzs();
                    this.zzj = this.zze.zze();
                }
                long j14 = this.zzk;
                if (j14 == 1) {
                    zzzvVar.zzi(this.zze.zzH(), 8, 8);
                    this.zzl += 8;
                    jZzf = this.zze.zzt();
                } else {
                    if (j14 == 0) {
                        long jZzd = zzzvVar.zzd();
                        if (jZzd == -1) {
                            zzafh zzafhVar = (zzafh) this.zzf.peek();
                            jZzd = zzafhVar != null ? zzafhVar.zza : -1L;
                        }
                        if (jZzd != -1) {
                            jZzf = (jZzd - zzzvVar.zzf()) + ((long) this.zzl);
                        }
                    }
                    j10 = this.zzk;
                    i10 = this.zzl;
                    if (j10 >= i10) {
                        throw zzbu.zzc("Atom size less than header length (unsupported).");
                    }
                    i11 = this.zzj;
                    if (i11 != 1836019574 || i11 == 1953653099 || i11 == 1835297121 || i11 == 1835626086 || i11 == 1937007212 || i11 == 1701082227 || i11 == 1835365473) {
                        long jZzf2 = zzzvVar.zzf();
                        j11 = this.zzk;
                        long j15 = jZzf2 + j11;
                        j12 = this.zzl;
                        if (j11 != j12 && this.zzj == 1835365473) {
                            this.zzd.zzC(8);
                            zzzvVar.zzh(this.zzd.zzH(), 0, 8);
                            zzafr.zzd(this.zzd);
                            zzzvVar.zzk(this.zzd.zzc());
                            zzzvVar.zzj();
                        }
                        j13 = j15 - j12;
                        this.zzf.push(new zzafh(this.zzj, j13));
                        if (this.zzk == this.zzl) {
                            zzl(j13);
                        } else {
                            zzk();
                        }
                    } else {
                        if (i11 == 1835296868 || i11 == 1836476516 || i11 == 1751411826 || i11 == 1937011556 || i11 == 1937011827 || i11 == 1937011571 || i11 == 1668576371 || i11 == 1701606260 || i11 == 1937011555 || i11 == 1937011578 || i11 == 1937013298 || i11 == 1937007471 || i11 == 1668232756 || i11 == 1953196132 || i11 == 1718909296 || i11 == 1969517665 || i11 == 1801812339 || i11 == 1768715124) {
                            zzdl.zzf(i10 == 8);
                            zzdl.zzf(this.zzk <= 2147483647L);
                            zzenVar = new zzen((int) this.zzk);
                            System.arraycopy(this.zze.zzH(), 0, zzenVar.zzH(), 0, 8);
                        } else {
                            long jZzf3 = zzzvVar.zzf();
                            long j16 = this.zzl;
                            long j17 = jZzf3 - j16;
                            if (this.zzj == 1836086884) {
                                this.zzx = new zzaef(0L, j17, -9223372036854775807L, j17 + j16, this.zzk - j16);
                            }
                            zzenVar = null;
                        }
                        this.zzm = zzenVar;
                        this.zzi = 1;
                    }
                }
                this.zzk = jZzf;
                j10 = this.zzk;
                i10 = this.zzl;
                if (j10 >= i10) {
                    throw zzbu.zzc("Atom size less than header length (unsupported).");
                }
                i11 = this.zzj;
                if (i11 != 1836019574) {
                }
                long jZzf4 = zzzvVar.zzf();
                j11 = this.zzk;
                long j18 = jZzf4 + j11;
                j12 = this.zzl;
                if (j11 != j12) {
                    this.zzd.zzC(8);
                    zzzvVar.zzh(this.zzd.zzH(), 0, 8);
                    zzafr.zzd(this.zzd);
                    zzzvVar.zzk(this.zzd.zzc());
                    zzzvVar.zzj();
                }
                j13 = j18 - j12;
                this.zzf.push(new zzafh(this.zzj, j13));
                if (this.zzk == this.zzl) {
                    zzl(j13);
                } else {
                    zzk();
                }
            } else {
                if (i12 != 1) {
                    long jZzf5 = zzzvVar.zzf();
                    int i13 = this.zzn;
                    if (i13 == -1) {
                        long j19 = Long.MAX_VALUE;
                        long j20 = Long.MAX_VALUE;
                        long j21 = Long.MAX_VALUE;
                        int i14 = 0;
                        boolean z12 = true;
                        int i15 = -1;
                        int i16 = -1;
                        boolean z13 = true;
                        while (true) {
                            zzagb[] zzagbVarArr = this.zzs;
                            if (i14 >= zzagbVarArr.length) {
                                break;
                            }
                            zzagb zzagbVar = zzagbVarArr[i14];
                            int i17 = zzagbVar.zze;
                            zzagj zzagjVar = zzagbVar.zzb;
                            if (i17 != zzagjVar.zzb) {
                                long j22 = zzagjVar.zzc[i17];
                                long j23 = ((long[][]) zzew.zzH(this.zzt))[i14][i17];
                                long j24 = j22 - jZzf5;
                                boolean z14 = j24 < 0 || j24 >= 262144;
                                if (z14) {
                                    z10 = z13;
                                } else {
                                    if (z13) {
                                        z13 = z14;
                                        i16 = i14;
                                        j21 = j24;
                                        j20 = j23;
                                    } else {
                                        z10 = false;
                                    }
                                    if (j23 < j19) {
                                        z12 = z14;
                                        i15 = i14;
                                        j19 = j23;
                                    }
                                }
                                if (z14 != z10 || j24 >= j21) {
                                    z13 = z10;
                                } else {
                                    z13 = z14;
                                    i16 = i14;
                                    j21 = j24;
                                    j20 = j23;
                                }
                                if (j23 < j19) {
                                    z12 = z14;
                                    i15 = i14;
                                    j19 = j23;
                                }
                            }
                            i14++;
                        }
                        i13 = (j19 == Long.MAX_VALUE || !z12 || j20 < j19 + 10485760) ? i16 : i15;
                        this.zzn = i13;
                        if (i13 == -1) {
                            return -1;
                        }
                    }
                    zzagb zzagbVar2 = this.zzs[i13];
                    zzabb zzabbVar = zzagbVar2.zzc;
                    int i18 = zzagbVar2.zze;
                    zzagj zzagjVar2 = zzagbVar2.zzb;
                    long j25 = zzagjVar2.zzc[i18];
                    int i19 = zzagjVar2.zzd[i18];
                    zzabc zzabcVar = zzagbVar2.zzd;
                    long j26 = (j25 - jZzf5) + ((long) this.zzo);
                    if (j26 < 0 || j26 >= 262144) {
                        zzaauVar.zza = j25;
                        return 1;
                    }
                    if (zzagbVar2.zza.zzg == 1) {
                        j26 += 8;
                        i19 -= 8;
                    }
                    zzzvVar.zzk((int) j26);
                    zzagg zzaggVar = zzagbVar2.zza;
                    int i20 = zzaggVar.zzj;
                    if (i20 == 0) {
                        if ("audio/ac4".equals(zzaggVar.zzf.zzm)) {
                            if (this.zzp == 0) {
                                zzyy.zzb(i19, this.zzd);
                                zzabbVar.zzq(this.zzd, 7);
                                this.zzp += 7;
                            }
                            i19 += 7;
                        } else if (zzabcVar != null) {
                            zzabcVar.zzd(zzzvVar);
                        }
                        while (true) {
                            int i21 = this.zzp;
                            if (i21 >= i19) {
                                break;
                            }
                            int iZze = zzabbVar.zze(zzzvVar, i19 - i21, false);
                            this.zzo += iZze;
                            this.zzp += iZze;
                            this.zzq -= iZze;
                        }
                    } else {
                        byte[] bArrZzH = this.zzc.zzH();
                        bArrZzH[0] = 0;
                        bArrZzH[1] = 0;
                        bArrZzH[2] = 0;
                        int i22 = 4 - i20;
                        while (this.zzp < i19) {
                            int i23 = this.zzq;
                            if (i23 == 0) {
                                zzzvVar.zzi(bArrZzH, i22, i20);
                                this.zzo += i20;
                                this.zzc.zzF(0);
                                int iZze2 = this.zzc.zze();
                                if (iZze2 < 0) {
                                    throw zzbu.zza("Invalid NAL length", null);
                                }
                                this.zzq = iZze2;
                                this.zzb.zzF(0);
                                zzabbVar.zzq(this.zzb, 4);
                                this.zzp += 4;
                                i19 += i22;
                            } else {
                                int iZze3 = zzabbVar.zze(zzzvVar, i23, false);
                                this.zzo += iZze3;
                                this.zzp += iZze3;
                                this.zzq -= iZze3;
                            }
                        }
                    }
                    zzagj zzagjVar3 = zzagbVar2.zzb;
                    long j27 = zzagjVar3.zzf[i18];
                    int i24 = zzagjVar3.zzg[i18];
                    if (zzabcVar != null) {
                        zzabcVar.zzc(zzabbVar, j27, i24, i19, 0, null);
                        if (i18 + 1 == zzagbVar2.zzb.zzb) {
                            zzabcVar.zza(zzabbVar, null);
                        }
                    } else {
                        zzabbVar.zzs(j27, i24, i19, 0, null);
                    }
                    zzagbVar2.zze++;
                    this.zzn = -1;
                    this.zzo = 0;
                    this.zzp = 0;
                    this.zzq = 0;
                    return 0;
                }
                long j28 = this.zzk - ((long) this.zzl);
                long jZzf6 = zzzvVar.zzf() + j28;
                zzen zzenVar2 = this.zzm;
                if (zzenVar2 != null) {
                    zzzvVar.zzi(zzenVar2.zzH(), this.zzl, (int) j28);
                    if (this.zzj == 1718909296) {
                        zzenVar2.zzF(8);
                        int iZzf = zzf(zzenVar2.zze());
                        if (iZzf == 0) {
                            zzenVar2.zzG(4);
                            do {
                                if (zzenVar2.zza() <= 0) {
                                    iZzf = 0;
                                    break;
                                }
                                iZzf = zzf(zzenVar2.zze());
                            } while (iZzf == 0);
                        }
                        this.zzw = iZzf;
                    } else if (!this.zzf.isEmpty()) {
                        ((zzafh) this.zzf.peek()).zzd(new zzafi(this.zzj, zzenVar2));
                    }
                } else {
                    if (j28 < 262144) {
                        zzzvVar.zzk((int) j28);
                    } else {
                        zzaauVar.zza = zzzvVar.zzf() + j28;
                        z11 = true;
                    }
                    zzl(jZzf6);
                    if (z11 && this.zzi != 2) {
                        return 1;
                    }
                }
                z11 = false;
                zzl(jZzf6);
                if (z11) {
                    continue;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzb(zzzx zzzxVar) {
        this.zzr = zzzxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzc(long j10, long j11) {
        this.zzf.clear();
        this.zzl = 0;
        this.zzn = -1;
        this.zzo = 0;
        this.zzp = 0;
        this.zzq = 0;
        if (j10 == 0) {
            zzk();
            return;
        }
        for (zzagb zzagbVar : this.zzs) {
            zzagj zzagjVar = zzagbVar.zzb;
            int iZza = zzagjVar.zza(j11);
            if (iZza == -1) {
                iZza = zzagjVar.zzb(j11);
            }
            zzagbVar.zze = iZza;
            zzabc zzabcVar = zzagbVar.zzd;
            if (zzabcVar != null) {
                zzabcVar.zzb();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final boolean zzd(zzzv zzzvVar) {
        return zzagf.zzb(zzzvVar, false);
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final long zze() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final zzaav zzg(long j10) {
        long j11;
        long j12;
        int iZzb;
        zzagb[] zzagbVarArr = this.zzs;
        if (zzagbVarArr.length == 0) {
            zzaay zzaayVar = zzaay.zza;
            return new zzaav(zzaayVar, zzaayVar);
        }
        int i10 = this.zzu;
        long jZzj = -1;
        if (i10 != -1) {
            zzagj zzagjVar = zzagbVarArr[i10].zzb;
            int iZzi = zzi(zzagjVar, j10);
            if (iZzi == -1) {
                zzaay zzaayVar2 = zzaay.zza;
                return new zzaav(zzaayVar2, zzaayVar2);
            }
            long j13 = zzagjVar.zzf[iZzi];
            j11 = zzagjVar.zzc[iZzi];
            if (j13 >= j10 || iZzi >= zzagjVar.zzb - 1 || (iZzb = zzagjVar.zzb(j10)) == -1 || iZzb == iZzi) {
                j12 = -9223372036854775807L;
            } else {
                j12 = zzagjVar.zzf[iZzb];
                jZzj = zzagjVar.zzc[iZzb];
            }
            j10 = j13;
        } else {
            j11 = Long.MAX_VALUE;
            j12 = -9223372036854775807L;
        }
        int i11 = 0;
        while (true) {
            zzagb[] zzagbVarArr2 = this.zzs;
            if (i11 >= zzagbVarArr2.length) {
                break;
            }
            if (i11 != this.zzu) {
                zzagj zzagjVar2 = zzagbVarArr2[i11].zzb;
                long jZzj2 = zzj(zzagjVar2, j10, j11);
                if (j12 != -9223372036854775807L) {
                    jZzj = zzj(zzagjVar2, j12, jZzj);
                }
                j11 = jZzj2;
            }
            i11++;
        }
        zzaay zzaayVar3 = new zzaay(j10, j11);
        return j12 == -9223372036854775807L ? new zzaav(zzaayVar3, zzaayVar3) : new zzaav(zzaayVar3, new zzaay(j12, jZzj));
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final boolean zzh() {
        return true;
    }
}
