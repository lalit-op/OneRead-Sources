package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class zzafx implements zzzu {
    public static final zzaab zza = new zzaab() { // from class: com.google.android.gms.internal.ads.zzaft
        @Override // com.google.android.gms.internal.ads.zzaab
        public final zzzu[] zza() {
            return new zzzu[]{new zzafx(0, null)};
        }

        @Override // com.google.android.gms.internal.ads.zzaab
        public final /* synthetic */ zzzu[] zzb(Uri uri, Map map) {
            return zzaaa.zza(this, uri, map);
        }
    };
    private static final byte[] zzb = {-94, Field.SYMBOL, Field.AUTOTEXT, 82, Field.LISTNUM, -101, Field.AUTOTEXT, 20, -94, Field.INCLUDETEXT, 108, Field.SECTIONPAGES, 124, 100, -115, -12};
    private static final zzaf zzc;
    private int zzA;
    private int zzB;
    private boolean zzC;
    private zzzx zzD;
    private zzabb[] zzE;
    private zzabb[] zzF;
    private boolean zzG;
    private final List zzd;
    private final SparseArray zze;
    private final zzen zzf;
    private final zzen zzg;
    private final zzen zzh;
    private final byte[] zzi;
    private final zzen zzj;
    private final zzacs zzk;
    private final zzen zzl;
    private final ArrayDeque zzm;
    private final ArrayDeque zzn;
    private int zzo;
    private int zzp;
    private long zzq;
    private int zzr;
    private zzen zzs;
    private long zzt;
    private int zzu;
    private long zzv;
    private long zzw;
    private long zzx;
    private zzafw zzy;
    private int zzz;

    static {
        zzad zzadVar = new zzad();
        zzadVar.zzS("application/x-emsg");
        zzc = zzadVar.zzY();
    }

    public zzafx() {
        this(0, null);
    }

    public zzafx(int i10, zzeu zzeuVar) {
        this.zzd = Collections.unmodifiableList(Collections.emptyList());
        this.zzk = new zzacs();
        this.zzl = new zzen(16);
        this.zzf = new zzen(zzaar.zza);
        this.zzg = new zzen(5);
        this.zzh = new zzen();
        byte[] bArr = new byte[16];
        this.zzi = bArr;
        this.zzj = new zzen(bArr);
        this.zzm = new ArrayDeque();
        this.zzn = new ArrayDeque();
        this.zze = new SparseArray();
        this.zzw = -9223372036854775807L;
        this.zzv = -9223372036854775807L;
        this.zzx = -9223372036854775807L;
        this.zzD = zzzx.zza;
        this.zzE = new zzabb[0];
        this.zzF = new zzabb[0];
    }

    private static int zze(int i10) throws zzbu {
        if (i10 >= 0) {
            return i10;
        }
        throw zzbu.zza("Unexpected negative value: " + i10, null);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    private static zzx zzf(List list) {
        zzagd zzagdVar;
        int size = list.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            zzafi zzafiVar = (zzafi) list.get(i10);
            if (zzafiVar.zzd == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrZzH = zzafiVar.zza.zzH();
                zzen zzenVar = new zzen(bArrZzH);
                if (zzenVar.zzd() < 32) {
                    zzagdVar = null;
                } else {
                    zzenVar.zzF(0);
                    if (zzenVar.zze() == zzenVar.zza() + 4 && zzenVar.zze() == 1886614376) {
                        int iZze = zzafj.zze(zzenVar.zze());
                        if (iZze > 1) {
                            zzee.zze("PsshAtomUtil", "Unsupported pssh version: " + iZze);
                        } else {
                            UUID uuid = new UUID(zzenVar.zzr(), zzenVar.zzr());
                            if (iZze == 1) {
                                zzenVar.zzG(zzenVar.zzn() * 16);
                            }
                            int iZzn = zzenVar.zzn();
                            if (iZzn == zzenVar.zza()) {
                                byte[] bArr = new byte[iZzn];
                                zzenVar.zzB(bArr, 0, iZzn);
                                zzagdVar = new zzagd(uuid, iZze, bArr);
                            }
                        }
                        zzagdVar = null;
                    } else {
                        zzagdVar = null;
                    }
                }
                UUID uuid2 = zzagdVar == null ? null : zzagdVar.zza;
                if (uuid2 == null) {
                    zzee.zze("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new zzw(uuid2, null, "video/mp4", bArrZzH));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new zzx(arrayList);
    }

    private final void zzg() {
        this.zzo = 0;
        this.zzr = 0;
    }

    private static void zzh(zzen zzenVar, int i10, zzagi zzagiVar) throws zzbu {
        zzenVar.zzF(i10 + 8);
        int iZze = zzenVar.zze() & 16777215;
        if ((iZze & 1) != 0) {
            throw zzbu.zzc("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z10 = (iZze & 2) != 0;
        int iZzn = zzenVar.zzn();
        if (iZzn == 0) {
            Arrays.fill(zzagiVar.zzl, 0, zzagiVar.zze, false);
            return;
        }
        int i11 = zzagiVar.zze;
        if (iZzn != i11) {
            throw zzbu.zza("Senc sample count " + iZzn + " is different from fragment sample count" + i11, null);
        }
        Arrays.fill(zzagiVar.zzl, 0, iZzn, z10);
        zzagiVar.zza(zzenVar.zza());
        zzen zzenVar2 = zzagiVar.zzn;
        zzenVar.zzB(zzenVar2.zzH(), 0, zzenVar2.zzd());
        zzagiVar.zzn.zzF(0);
        zzagiVar.zzo = false;
    }

    /* JADX WARN: Code duplicated, block: B:247:0x0616  */
    private final void zzi(long j10) throws zzbu {
        zzafx zzafxVar;
        SparseArray sparseArray;
        zzafh zzafhVar;
        int i10;
        int i11;
        byte[] bArr;
        int i12;
        byte[] bArr2;
        byte[] bArr3;
        int i13;
        boolean z10;
        zzafh zzafhVar2;
        boolean z11;
        int iZze;
        final zzafx zzafxVar2 = this;
        while (!zzafxVar2.zzm.isEmpty() && ((zzafh) zzafxVar2.zzm.peek()).zza == j10) {
            zzafh zzafhVar3 = (zzafh) zzafxVar2.zzm.pop();
            int i14 = zzafhVar3.zzd;
            int i15 = 12;
            int i16 = 8;
            if (i14 == 1836019574) {
                zzx zzxVarZzf = zzf(zzafhVar3.zzb);
                zzafh zzafhVarZza = zzafhVar3.zza(1836475768);
                zzafhVarZza.getClass();
                SparseArray sparseArray2 = new SparseArray();
                int size = zzafhVarZza.zzb.size();
                long jZzs = -9223372036854775807L;
                int i17 = 0;
                while (i17 < size) {
                    zzafi zzafiVar = (zzafi) zzafhVarZza.zzb.get(i17);
                    int i18 = zzafiVar.zzd;
                    if (i18 == 1953654136) {
                        zzen zzenVar = zzafiVar.zza;
                        zzenVar.zzF(i15);
                        Pair pairCreate = Pair.create(Integer.valueOf(zzenVar.zze()), new zzafs(zzenVar.zze() - 1, zzenVar.zze(), zzenVar.zze(), zzenVar.zze()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (zzafs) pairCreate.second);
                    } else if (i18 == 1835362404) {
                        zzen zzenVar2 = zzafiVar.zza;
                        zzenVar2.zzF(8);
                        jZzs = zzafj.zze(zzenVar2.zze()) == 0 ? zzenVar2.zzs() : zzenVar2.zzt();
                    }
                    i17++;
                    i15 = 12;
                }
                List listZzc = zzafr.zzc(zzafhVar3, new zzaaj(), jZzs, zzxVarZzf, false, false, new zzfnj() { // from class: com.google.android.gms.internal.ads.zzafu
                    @Override // com.google.android.gms.internal.ads.zzfnj
                    public final Object apply(Object obj) {
                        return (zzagg) obj;
                    }
                });
                int size2 = listZzc.size();
                if (zzafxVar2.zze.size() == 0) {
                    for (int i19 = 0; i19 < size2; i19++) {
                        zzagj zzagjVar = (zzagj) listZzc.get(i19);
                        zzagg zzaggVar = zzagjVar.zza;
                        zzafxVar2.zze.put(zzaggVar.zza, new zzafw(zzafxVar2.zzD.zzv(i19, zzaggVar.zzb), zzagjVar, zzj(sparseArray2, zzaggVar.zza)));
                        zzafxVar2.zzw = Math.max(zzafxVar2.zzw, zzaggVar.zze);
                    }
                    zzafxVar2.zzD.zzC();
                } else {
                    zzdl.zzf(zzafxVar2.zze.size() == size2);
                    for (int i20 = 0; i20 < size2; i20++) {
                        zzagj zzagjVar2 = (zzagj) listZzc.get(i20);
                        zzagg zzaggVar2 = zzagjVar2.zza;
                        ((zzafw) zzafxVar2.zze.get(zzaggVar2.zza)).zzh(zzagjVar2, zzj(sparseArray2, zzaggVar2.zza));
                    }
                }
            } else {
                if (i14 == 1836019558) {
                    SparseArray sparseArray3 = zzafxVar2.zze;
                    byte[] bArr4 = zzafxVar2.zzi;
                    int size3 = zzafhVar3.zzc.size();
                    int i21 = 0;
                    while (i21 < size3) {
                        zzafh zzafhVar4 = (zzafh) zzafhVar3.zzc.get(i21);
                        if (zzafhVar4.zzd == 1953653094) {
                            zzafi zzafiVarZzb = zzafhVar4.zzb(1952868452);
                            zzafiVarZzb.getClass();
                            zzen zzenVar3 = zzafiVarZzb.zza;
                            zzenVar3.zzF(i16);
                            int iZze2 = zzenVar3.zze() & 16777215;
                            zzafw zzafwVar = (zzafw) sparseArray3.get(zzenVar3.zze());
                            if (zzafwVar == null) {
                                zzafwVar = null;
                            } else {
                                if ((iZze2 & 1) != 0) {
                                    long jZzt = zzenVar3.zzt();
                                    zzagi zzagiVar = zzafwVar.zzb;
                                    zzagiVar.zzb = jZzt;
                                    zzagiVar.zzc = jZzt;
                                }
                                zzafs zzafsVar = zzafwVar.zze;
                                zzafwVar.zzb.zza = new zzafs((iZze2 & 2) != 0 ? zzenVar3.zze() - 1 : zzafsVar.zza, (iZze2 & 8) != 0 ? zzenVar3.zze() : zzafsVar.zzb, (iZze2 & 16) != 0 ? zzenVar3.zze() : zzafsVar.zzc, (iZze2 & 32) != 0 ? zzenVar3.zze() : zzafsVar.zzd);
                            }
                            if (zzafwVar == null) {
                                sparseArray = sparseArray3;
                                zzafhVar = zzafhVar3;
                                i10 = size3;
                                i11 = i21;
                                bArr = bArr4;
                            } else {
                                zzagi zzagiVar2 = zzafwVar.zzb;
                                long j11 = zzagiVar2.zzp;
                                boolean z12 = zzagiVar2.zzq;
                                zzafwVar.zzi();
                                zzafwVar.zzl = true;
                                zzafi zzafiVarZzb2 = zzafhVar4.zzb(1952867444);
                                if (zzafiVarZzb2 != null) {
                                    zzen zzenVar4 = zzafiVarZzb2.zza;
                                    zzenVar4.zzF(i16);
                                    zzagiVar2.zzp = zzafj.zze(zzenVar4.zze()) == 1 ? zzenVar4.zzt() : zzenVar4.zzs();
                                    zzagiVar2.zzq = true;
                                } else {
                                    zzagiVar2.zzp = j11;
                                    zzagiVar2.zzq = z12;
                                }
                                List list = zzafhVar4.zzb;
                                int size4 = list.size();
                                int i22 = 0;
                                int i23 = 0;
                                int i24 = 0;
                                while (true) {
                                    i12 = 1953658222;
                                    if (i22 >= size4) {
                                        break;
                                    }
                                    zzafi zzafiVar2 = (zzafi) list.get(i22);
                                    SparseArray sparseArray4 = sparseArray3;
                                    if (zzafiVar2.zzd == 1953658222) {
                                        zzen zzenVar5 = zzafiVar2.zza;
                                        zzenVar5.zzF(12);
                                        int iZzn = zzenVar5.zzn();
                                        if (iZzn > 0) {
                                            i24 += iZzn;
                                            i23++;
                                        }
                                    }
                                    i22++;
                                    sparseArray3 = sparseArray4;
                                }
                                sparseArray = sparseArray3;
                                zzafwVar.zzh = 0;
                                zzafwVar.zzg = 0;
                                zzafwVar.zzf = 0;
                                zzagi zzagiVar3 = zzafwVar.zzb;
                                zzagiVar3.zzd = i23;
                                zzagiVar3.zze = i24;
                                if (zzagiVar3.zzg.length < i23) {
                                    zzagiVar3.zzf = new long[i23];
                                    zzagiVar3.zzg = new int[i23];
                                }
                                if (zzagiVar3.zzh.length < i24) {
                                    int i25 = (i24 * ShapeTypes.ELLIPSE_RIBBON_2) / 100;
                                    zzagiVar3.zzh = new int[i25];
                                    zzagiVar3.zzi = new long[i25];
                                    zzagiVar3.zzj = new boolean[i25];
                                    zzagiVar3.zzl = new boolean[i25];
                                }
                                int i26 = 0;
                                int i27 = 0;
                                int i28 = 0;
                                while (true) {
                                    long j12 = 0;
                                    if (i26 >= size4) {
                                        break;
                                    }
                                    zzafi zzafiVar3 = (zzafi) list.get(i26);
                                    if (zzafiVar3.zzd == i12) {
                                        int i29 = i27 + 1;
                                        zzen zzenVar6 = zzafiVar3.zza;
                                        zzenVar6.zzF(8);
                                        int iZze3 = zzenVar6.zze() & 16777215;
                                        zzagg zzaggVar3 = zzafwVar.zzd.zza;
                                        zzagi zzagiVar4 = zzafwVar.zzb;
                                        zzafs zzafsVar2 = zzagiVar4.zza;
                                        int i30 = zzew.zza;
                                        zzagiVar4.zzg[i27] = zzenVar6.zzn();
                                        long[] jArr = zzagiVar4.zzf;
                                        long j13 = zzagiVar4.zzb;
                                        jArr[i27] = j13;
                                        if ((iZze3 & 1) != 0) {
                                            jArr[i27] = j13 + ((long) zzenVar6.zze());
                                        }
                                        boolean z13 = (iZze3 & 4) != 0;
                                        int iZze4 = zzafsVar2.zzd;
                                        if (z13) {
                                            iZze4 = zzenVar6.zze();
                                        }
                                        int i31 = iZze3 & 256;
                                        int i32 = iZze3 & 512;
                                        int i33 = iZze3 & 1024;
                                        int i34 = iZze3 & 2048;
                                        int i35 = iZze4;
                                        long[] jArr2 = zzaggVar3.zzh;
                                        if (jArr2 != null) {
                                            zzafhVar2 = zzafhVar4;
                                            if (jArr2.length == 1 && jArr2[0] == 0) {
                                                j12 = ((long[]) zzew.zzH(zzaggVar3.zzi))[0];
                                            }
                                        } else {
                                            zzafhVar2 = zzafhVar4;
                                        }
                                        int[] iArr = zzagiVar4.zzh;
                                        long[] jArr3 = zzagiVar4.zzi;
                                        boolean[] zArr = zzagiVar4.zzj;
                                        int i36 = zzagiVar4.zzg[i27] + i28;
                                        long j14 = zzaggVar3.zzc;
                                        long j15 = zzagiVar4.zzp;
                                        int i37 = i28;
                                        while (i37 < i36) {
                                            int iZze5 = i31 != 0 ? zzenVar6.zze() : zzafsVar2.zzb;
                                            zze(iZze5);
                                            int iZze6 = i32 != 0 ? zzenVar6.zze() : zzafsVar2.zzc;
                                            zze(iZze6);
                                            if (i33 != 0) {
                                                z11 = z13;
                                                iZze = zzenVar6.zze();
                                            } else {
                                                z11 = z13;
                                                if (i37 != 0) {
                                                    iZze = zzafsVar2.zzd;
                                                } else if (z13) {
                                                    iZze = i35;
                                                    i37 = 0;
                                                } else {
                                                    i37 = 0;
                                                    iZze = zzafsVar2.zzd;
                                                }
                                            }
                                            long jZzw = zzew.zzw((((long) (i34 != 0 ? zzenVar6.zze() : 0)) + j15) - j12, 1000000L, j14);
                                            jArr3[i37] = jZzw;
                                            if (!zzagiVar4.zzq) {
                                                jArr3[i37] = jZzw + zzafwVar.zzd.zzh;
                                            }
                                            iArr[i37] = iZze6;
                                            zArr[i37] = 1 == (((iZze >> 16) & 1) ^ 1);
                                            j15 += (long) iZze5;
                                            i37++;
                                            zzafsVar2 = zzafsVar2;
                                            j14 = j14;
                                            i31 = i31;
                                            i32 = i32;
                                            z13 = z11;
                                            i36 = i36;
                                            i33 = i33;
                                            i34 = i34;
                                        }
                                        zzagiVar4.zzp = j15;
                                        i27 = i29;
                                        i28 = i36;
                                    } else {
                                        i26 = i26;
                                        zzafhVar2 = zzafhVar4;
                                    }
                                    i26++;
                                    list = list;
                                    size3 = size3;
                                    size4 = size4;
                                    zzafhVar3 = zzafhVar3;
                                    bArr4 = bArr4;
                                    i21 = i21;
                                    zzafhVar4 = zzafhVar2;
                                    zzagiVar2 = zzagiVar2;
                                    i12 = 1953658222;
                                }
                                zzafhVar = zzafhVar3;
                                byte[] bArr5 = bArr4;
                                zzagi zzagiVar5 = zzagiVar2;
                                i10 = size3;
                                i11 = i21;
                                zzafh zzafhVar5 = zzafhVar4;
                                zzagg zzaggVar4 = zzafwVar.zzd.zza;
                                zzafs zzafsVar3 = zzagiVar5.zza;
                                zzafsVar3.getClass();
                                zzagh zzaghVarZza = zzaggVar4.zza(zzafsVar3.zza);
                                zzafi zzafiVarZzb3 = zzafhVar5.zzb(1935763834);
                                if (zzafiVarZzb3 != null) {
                                    zzaghVarZza.getClass();
                                    zzen zzenVar7 = zzafiVarZzb3.zza;
                                    int i38 = zzaghVarZza.zzd;
                                    zzenVar7.zzF(8);
                                    if ((zzenVar7.zze() & 1) == 1) {
                                        zzenVar7.zzG(8);
                                    }
                                    int iZzk = zzenVar7.zzk();
                                    int iZzn2 = zzenVar7.zzn();
                                    int i39 = zzagiVar5.zze;
                                    if (iZzn2 > i39) {
                                        throw zzbu.zza("Saiz sample count " + iZzn2 + " is greater than fragment sample count" + i39, null);
                                    }
                                    if (iZzk == 0) {
                                        boolean[] zArr2 = zzagiVar5.zzl;
                                        i13 = 0;
                                        for (int i40 = 0; i40 < iZzn2; i40++) {
                                            int iZzk2 = zzenVar7.zzk();
                                            i13 += iZzk2;
                                            zArr2[i40] = iZzk2 > i38;
                                        }
                                        z10 = false;
                                    } else {
                                        boolean z14 = iZzk > i38;
                                        i13 = iZzk * iZzn2;
                                        z10 = false;
                                        Arrays.fill(zzagiVar5.zzl, 0, iZzn2, z14);
                                    }
                                    Arrays.fill(zzagiVar5.zzl, iZzn2, zzagiVar5.zze, z10);
                                    if (i13 > 0) {
                                        zzagiVar5.zza(i13);
                                    }
                                }
                                zzafi zzafiVarZzb4 = zzafhVar5.zzb(1935763823);
                                if (zzafiVarZzb4 != null) {
                                    zzen zzenVar8 = zzafiVarZzb4.zza;
                                    zzenVar8.zzF(8);
                                    int iZze7 = zzenVar8.zze();
                                    if ((iZze7 & 1) == 1) {
                                        zzenVar8.zzG(8);
                                    }
                                    int iZzn3 = zzenVar8.zzn();
                                    if (iZzn3 != 1) {
                                        throw zzbu.zza("Unexpected saio entry count: " + iZzn3, null);
                                    }
                                    zzagiVar5.zzc += zzafj.zze(iZze7) == 0 ? zzenVar8.zzs() : zzenVar8.zzt();
                                }
                                zzafi zzafiVarZzb5 = zzafhVar5.zzb(1936027235);
                                if (zzafiVarZzb5 != null) {
                                    zzh(zzafiVarZzb5.zza, 0, zzagiVar5);
                                }
                                String str = zzaghVarZza != null ? zzaghVarZza.zzb : null;
                                zzen zzenVar9 = null;
                                zzen zzenVar10 = null;
                                for (int i41 = 0; i41 < zzafhVar5.zzb.size(); i41++) {
                                    zzafi zzafiVar4 = (zzafi) zzafhVar5.zzb.get(i41);
                                    zzen zzenVar11 = zzafiVar4.zza;
                                    int i42 = zzafiVar4.zzd;
                                    if (i42 == 1935828848) {
                                        zzenVar11.zzF(12);
                                        if (zzenVar11.zze() == 1936025959) {
                                            zzenVar9 = zzenVar11;
                                        }
                                    } else if (i42 == 1936158820) {
                                        zzenVar11.zzF(12);
                                        if (zzenVar11.zze() == 1936025959) {
                                            zzenVar10 = zzenVar11;
                                        }
                                    }
                                }
                                if (zzenVar9 != null && zzenVar10 != null) {
                                    zzenVar9.zzF(8);
                                    int iZze8 = zzafj.zze(zzenVar9.zze());
                                    zzenVar9.zzG(4);
                                    if (iZze8 == 1) {
                                        zzenVar9.zzG(4);
                                    }
                                    if (zzenVar9.zze() != 1) {
                                        throw zzbu.zzc("Entry count in sbgp != 1 (unsupported).");
                                    }
                                    zzenVar10.zzF(8);
                                    int iZze9 = zzafj.zze(zzenVar10.zze());
                                    zzenVar10.zzG(4);
                                    if (iZze9 == 1) {
                                        if (zzenVar10.zzs() == 0) {
                                            throw zzbu.zzc("Variable length description in sgpd found (unsupported)");
                                        }
                                    } else if (iZze9 >= 2) {
                                        zzenVar10.zzG(4);
                                    }
                                    if (zzenVar10.zzs() != 1) {
                                        throw zzbu.zzc("Entry count in sgpd != 1 (unsupported).");
                                    }
                                    zzenVar10.zzG(1);
                                    int iZzk3 = zzenVar10.zzk();
                                    int i43 = (iZzk3 & 240) >> 4;
                                    int i44 = iZzk3 & 15;
                                    if (zzenVar10.zzk() == 1) {
                                        int iZzk4 = zzenVar10.zzk();
                                        byte[] bArr6 = new byte[16];
                                        zzenVar10.zzB(bArr6, 0, 16);
                                        if (iZzk4 == 0) {
                                            int iZzk5 = zzenVar10.zzk();
                                            byte[] bArr7 = new byte[iZzk5];
                                            zzenVar10.zzB(bArr7, 0, iZzk5);
                                            bArr3 = bArr7;
                                        } else {
                                            bArr3 = null;
                                        }
                                        zzagiVar5.zzk = true;
                                        zzagiVar5.zzm = new zzagh(true, str, iZzk4, bArr6, i43, i44, bArr3);
                                    }
                                }
                                int size5 = zzafhVar5.zzb.size();
                                int i45 = 0;
                                while (i45 < size5) {
                                    zzafi zzafiVar5 = (zzafi) zzafhVar5.zzb.get(i45);
                                    if (zzafiVar5.zzd == 1970628964) {
                                        zzen zzenVar12 = zzafiVar5.zza;
                                        zzenVar12.zzF(8);
                                        bArr2 = bArr5;
                                        zzenVar12.zzB(bArr2, 0, 16);
                                        if (Arrays.equals(bArr2, zzb)) {
                                            zzh(zzenVar12, 16, zzagiVar5);
                                        }
                                    } else {
                                        bArr2 = bArr5;
                                    }
                                    i45++;
                                    bArr5 = bArr2;
                                }
                                bArr = bArr5;
                            }
                        } else {
                            sparseArray = sparseArray3;
                            zzafhVar = zzafhVar3;
                            i10 = size3;
                            i11 = i21;
                            bArr = bArr4;
                        }
                        bArr4 = bArr;
                        size3 = i10;
                        zzafhVar3 = zzafhVar;
                        i16 = 8;
                        i21 = i11 + 1;
                        sparseArray3 = sparseArray;
                    }
                    zzx zzxVarZzf2 = zzf(zzafhVar3.zzb);
                    zzafxVar = this;
                    if (zzxVarZzf2 != null) {
                        int size6 = zzafxVar.zze.size();
                        for (int i46 = 0; i46 < size6; i46++) {
                            zzafw zzafwVar2 = (zzafw) zzafxVar.zze.valueAt(i46);
                            zzagg zzaggVar5 = zzafwVar2.zzd.zza;
                            zzafs zzafsVar4 = zzafwVar2.zzb.zza;
                            int i47 = zzew.zza;
                            zzagh zzaghVarZza2 = zzaggVar5.zza(zzafsVar4.zza);
                            zzx zzxVarZzb = zzxVarZzf2.zzb(zzaghVarZza2 != null ? zzaghVarZza2.zzb : null);
                            zzad zzadVarZzb = zzafwVar2.zzd.zza.zzf.zzb();
                            zzadVarZzb.zzB(zzxVarZzb);
                            zzafwVar2.zza.zzk(zzadVarZzb.zzY());
                        }
                    }
                    if (zzafxVar.zzv != -9223372036854775807L) {
                        int size7 = zzafxVar.zze.size();
                        for (int i48 = 0; i48 < size7; i48++) {
                            zzafw zzafwVar3 = (zzafw) zzafxVar.zze.valueAt(i48);
                            long j16 = zzafxVar.zzv;
                            int i49 = zzafwVar3.zzf;
                            while (true) {
                                zzagi zzagiVar6 = zzafwVar3.zzb;
                                if (i49 >= zzagiVar6.zze || zzagiVar6.zzi[i49] >= j16) {
                                    break;
                                }
                                if (zzagiVar6.zzj[i49]) {
                                    zzafwVar3.zzi = i49;
                                }
                                i49++;
                            }
                        }
                        zzafxVar.zzv = -9223372036854775807L;
                    }
                } else {
                    zzafxVar = zzafxVar2;
                    if (!zzafxVar.zzm.isEmpty()) {
                        ((zzafh) zzafxVar.zzm.peek()).zzc(zzafhVar3);
                    }
                }
                zzafxVar2 = zzafxVar;
            }
        }
        zzg();
    }

    private static final zzafs zzj(SparseArray sparseArray, int i10) {
        if (sparseArray.size() == 1) {
            return (zzafs) sparseArray.valueAt(0);
        }
        zzafs zzafsVar = (zzafs) sparseArray.get(i10);
        zzafsVar.getClass();
        return zzafsVar;
    }

    /* JADX WARN: Code duplicated, block: B:178:0x052c A[PHI: r1 r2 r5
  0x052c: PHI (r1v2 com.google.android.gms.internal.ads.zzzv) = (r1v1 com.google.android.gms.internal.ads.zzzv), (r1v4 com.google.android.gms.internal.ads.zzzv) binds: [B:308:0x0727, B:177:0x0528] A[DONT_GENERATE, DONT_INLINE]
  0x052c: PHI (r2v51 long) = (r2v6 long), (r2v55 long) binds: [B:308:0x0727, B:177:0x0528] A[DONT_GENERATE, DONT_INLINE]
  0x052c: PHI (r5v2 com.google.android.gms.internal.ads.zzafx) = (r5v1 com.google.android.gms.internal.ads.zzafx), (r5v10 com.google.android.gms.internal.ads.zzafx) binds: [B:308:0x0727, B:177:0x0528] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:204:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:212:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:214:0x05f0 A[LOOP:10: B:213:0x05ee->B:214:0x05f0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x0605  */
    /* JADX WARN: Code duplicated, block: B:218:0x0610  */
    /* JADX WARN: Code duplicated, block: B:310:0x072b A[PHI: r5
  0x072b: PHI (r5v5 com.google.android.gms.internal.ads.zzafx) = (r5v1 com.google.android.gms.internal.ads.zzafx), (r5v35 com.google.android.gms.internal.ads.zzafx) binds: [B:308:0x0727, B:29:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:319:0x0730 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzzu
    public final int zza(zzzv zzzvVar, zzaau zzaauVar) throws zzbu, EOFException, InterruptedIOException {
        int i10;
        ?? r10;
        zzafx zzafxVar;
        long jZzf;
        long j10;
        long j11;
        long jZzf2;
        int i11;
        int i12;
        long jZzf3;
        zzen zzenVar;
        int i13;
        int size;
        int i14;
        String str;
        String str2;
        long jZzw;
        long jZzs;
        long j12;
        long j13;
        ArrayDeque arrayDeque;
        zzafv zzafvVar;
        long jZzt;
        long jZzt2;
        zzafw zzafwVar;
        int iZze;
        boolean z10;
        int iZzc;
        zzafx zzafxVar2 = this;
        zzzv zzzvVar2 = zzzvVar;
        while (true) {
            int i15 = zzafxVar2.zzo;
            i10 = 1;
            r10 = 0;
            if (i15 == 0) {
                zzafxVar = zzafxVar2;
                if (zzafxVar.zzr == 0) {
                    if (!zzzvVar2.zzn(zzafxVar.zzl.zzH(), 0, 8, true)) {
                        return -1;
                    }
                    zzafxVar.zzr = 8;
                    zzafxVar.zzl.zzF(0);
                    zzafxVar.zzq = zzafxVar.zzl.zzs();
                    zzafxVar.zzp = zzafxVar.zzl.zze();
                }
                long j14 = zzafxVar.zzq;
                if (j14 == 1) {
                    ((zzzk) zzzvVar2).zzn(zzafxVar.zzl.zzH(), 8, 8, false);
                    zzafxVar.zzr += 8;
                    jZzf = zzafxVar.zzl.zzt();
                } else {
                    if (j14 == 0) {
                        long jZzd = zzzvVar.zzd();
                        if (jZzd == -1) {
                            jZzd = !zzafxVar.zzm.isEmpty() ? ((zzafh) zzafxVar.zzm.peek()).zza : -1L;
                        }
                        if (jZzd != -1) {
                            jZzf = (jZzd - zzzvVar.zzf()) + ((long) zzafxVar.zzr);
                        }
                        zzafxVar.zzo = i13;
                    }
                    j10 = zzafxVar.zzq;
                    j11 = zzafxVar.zzr;
                    if (j10 >= j11) {
                        throw zzbu.zzc("Atom size less than header length (unsupported).");
                    }
                    jZzf2 = zzzvVar.zzf() - j11;
                    i11 = zzafxVar.zzp;
                    if ((i11 != 1836019558 || i11 == 1835295092) && !zzafxVar.zzG) {
                        zzafxVar.zzD.zzN(new zzaaw(zzafxVar.zzw, jZzf2));
                        zzafxVar.zzG = true;
                    }
                    if (zzafxVar.zzp == 1836019558) {
                        size = zzafxVar.zze.size();
                        for (i14 = 0; i14 < size; i14++) {
                            zzagi zzagiVar = ((zzafw) zzafxVar.zze.valueAt(i14)).zzb;
                            zzagiVar.zzc = jZzf2;
                            zzagiVar.zzb = jZzf2;
                        }
                    }
                    i12 = zzafxVar.zzp;
                    if (i12 == 1835295092) {
                        zzafxVar.zzy = null;
                        zzafxVar.zzt = jZzf2 + zzafxVar.zzq;
                        i13 = 2;
                    } else if (i12 != 1836019574 || i12 == 1953653099 || i12 == 1835297121 || i12 == 1835626086 || i12 == 1937007212 || i12 == 1836019558 || i12 == 1953653094 || i12 == 1836475768 || i12 == 1701082227) {
                        jZzf3 = (zzzvVar.zzf() + zzafxVar.zzq) - 8;
                        zzafxVar.zzm.push(new zzafh(i12, jZzf3));
                        if (zzafxVar.zzq == zzafxVar.zzr) {
                            zzafxVar.zzi(jZzf3);
                        } else {
                            zzg();
                        }
                    } else {
                        if (i12 == 1751411826 || i12 == 1835296868 || i12 == 1836476516 || i12 == 1936286840 || i12 == 1937011556 || i12 == 1937011827 || i12 == 1668576371 || i12 == 1937011555 || i12 == 1937011578 || i12 == 1937013298 || i12 == 1937007471 || i12 == 1668232756 || i12 == 1937011571 || i12 == 1952867444 || i12 == 1952868452 || i12 == 1953196132 || i12 == 1953654136 || i12 == 1953658222 || i12 == 1886614376 || i12 == 1935763834 || i12 == 1935763823 || i12 == 1936027235 || i12 == 1970628964 || i12 == 1935828848 || i12 == 1936158820 || i12 == 1701606260 || i12 == 1835362404 || i12 == 1701671783) {
                            if (zzafxVar.zzr != 8) {
                                throw zzbu.zzc("Leaf atom defines extended atom size (unsupported).");
                            }
                            if (zzafxVar.zzq > 2147483647L) {
                                throw zzbu.zzc("Leaf atom with length > 2147483647 (unsupported).");
                            }
                            zzenVar = new zzen((int) zzafxVar.zzq);
                            System.arraycopy(zzafxVar.zzl.zzH(), 0, zzenVar.zzH(), 0, 8);
                        } else {
                            if (zzafxVar.zzq > 2147483647L) {
                                throw zzbu.zzc("Skipping atom with length > 2147483647 (unsupported).");
                            }
                            zzenVar = null;
                        }
                        zzafxVar.zzs = zzenVar;
                        i13 = 1;
                    }
                    zzafxVar.zzo = i13;
                }
                zzafxVar.zzq = jZzf;
                j10 = zzafxVar.zzq;
                j11 = zzafxVar.zzr;
                if (j10 >= j11) {
                    throw zzbu.zzc("Atom size less than header length (unsupported).");
                }
                jZzf2 = zzzvVar.zzf() - j11;
                i11 = zzafxVar.zzp;
                if (i11 != 1836019558) {
                    zzafxVar.zzD.zzN(new zzaaw(zzafxVar.zzw, jZzf2));
                    zzafxVar.zzG = true;
                } else {
                    zzafxVar.zzD.zzN(new zzaaw(zzafxVar.zzw, jZzf2));
                    zzafxVar.zzG = true;
                }
                if (zzafxVar.zzp == 1836019558) {
                    size = zzafxVar.zze.size();
                    while (i14 < size) {
                        zzagi zzagiVar2 = ((zzafw) zzafxVar.zze.valueAt(i14)).zzb;
                        zzagiVar2.zzc = jZzf2;
                        zzagiVar2.zzb = jZzf2;
                    }
                }
                i12 = zzafxVar.zzp;
                if (i12 == 1835295092) {
                    zzafxVar.zzy = null;
                    zzafxVar.zzt = jZzf2 + zzafxVar.zzq;
                    i13 = 2;
                } else {
                    if (i12 != 1836019574) {
                    }
                    jZzf3 = (zzzvVar.zzf() + zzafxVar.zzq) - 8;
                    zzafxVar.zzm.push(new zzafh(i12, jZzf3));
                    if (zzafxVar.zzq == zzafxVar.zzr) {
                        zzafxVar.zzi(jZzf3);
                    } else {
                        zzg();
                    }
                }
                zzafxVar.zzo = i13;
            } else if (i15 == 1) {
                int i16 = ((int) zzafxVar2.zzq) - zzafxVar2.zzr;
                zzen zzenVar2 = zzafxVar2.zzs;
                if (zzenVar2 != null) {
                    ((zzzk) zzzvVar2).zzn(zzenVar2.zzH(), 8, i16, false);
                    zzafi zzafiVar = new zzafi(zzafxVar2.zzp, zzenVar2);
                    long jZzf4 = zzzvVar.zzf();
                    if (zzafxVar2.zzm.isEmpty()) {
                        int i17 = zzafiVar.zzd;
                        if (i17 == 1936286840) {
                            zzen zzenVar3 = zzafiVar.zza;
                            zzenVar3.zzF(8);
                            int iZze2 = zzafj.zze(zzenVar3.zze());
                            zzenVar3.zzG(4);
                            long jZzs2 = zzenVar3.zzs();
                            if (iZze2 == 0) {
                                jZzt = zzenVar3.zzs();
                                jZzt2 = zzenVar3.zzs();
                            } else {
                                jZzt = zzenVar3.zzt();
                                jZzt2 = zzenVar3.zzt();
                            }
                            long j15 = jZzt;
                            long j16 = jZzf4 + jZzt2;
                            long jZzw2 = zzew.zzw(j15, 1000000L, jZzs2);
                            zzenVar3.zzG(2);
                            int iZzo = zzenVar3.zzo();
                            int[] iArr = new int[iZzo];
                            long[] jArr = new long[iZzo];
                            long[] jArr2 = new long[iZzo];
                            long[] jArr3 = new long[iZzo];
                            long j17 = j15;
                            long j18 = jZzw2;
                            int i18 = 0;
                            while (i18 < iZzo) {
                                int iZze3 = zzenVar3.zze();
                                if ((iZze3 & Integer.MIN_VALUE) != 0) {
                                    throw zzbu.zza("Unhandled indirect reference", null);
                                }
                                long jZzs3 = zzenVar3.zzs();
                                iArr[i18] = iZze3 & com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                                jArr[i18] = j16;
                                jArr3[i18] = j18;
                                long j19 = j17 + jZzs3;
                                int i19 = iZzo;
                                long[] jArr4 = jArr2;
                                long[] jArr5 = jArr3;
                                int[] iArr2 = iArr;
                                long jZzw3 = zzew.zzw(j19, 1000000L, jZzs2);
                                jArr4[i18] = jZzw3 - jArr5[i18];
                                zzenVar3.zzG(4);
                                j16 += (long) iArr2[i18];
                                i18++;
                                iArr = iArr2;
                                jArr3 = jArr5;
                                jArr2 = jArr4;
                                jArr = jArr;
                                iZzo = i19;
                                j17 = j19;
                                j18 = jZzw3;
                            }
                            Pair pairCreate = Pair.create(Long.valueOf(jZzw2), new zzzi(iArr, jArr, jArr2, jArr3));
                            zzafxVar = this;
                            zzafxVar.zzx = ((Long) pairCreate.first).longValue();
                            zzafxVar.zzD.zzN((zzaax) pairCreate.second);
                            zzafxVar.zzG = true;
                        } else {
                            zzafxVar = zzafxVar2;
                            if (i17 == 1701671783) {
                                zzen zzenVar4 = zzafiVar.zza;
                                if (zzafxVar.zzE.length != 0) {
                                    zzenVar4.zzF(8);
                                    int iZze4 = zzafj.zze(zzenVar4.zze());
                                    if (iZze4 == 0) {
                                        String strZzv = zzenVar4.zzv((char) 0);
                                        strZzv.getClass();
                                        String strZzv2 = zzenVar4.zzv((char) 0);
                                        strZzv2.getClass();
                                        long jZzs4 = zzenVar4.zzs();
                                        long jZzw4 = zzew.zzw(zzenVar4.zzs(), 1000000L, jZzs4);
                                        long j20 = zzafxVar.zzx;
                                        long j21 = j20 != -9223372036854775807L ? j20 + jZzw4 : -9223372036854775807L;
                                        str = strZzv2;
                                        str2 = strZzv;
                                        jZzw = zzew.zzw(zzenVar4.zzs(), 1000L, jZzs4);
                                        jZzs = zzenVar4.zzs();
                                        j12 = jZzw4;
                                        j13 = j21;
                                    } else if (iZze4 != 1) {
                                        zzee.zze("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iZze4);
                                    } else {
                                        long jZzs5 = zzenVar4.zzs();
                                        long jZzw5 = zzew.zzw(zzenVar4.zzt(), 1000000L, jZzs5);
                                        long jZzw6 = zzew.zzw(zzenVar4.zzs(), 1000L, jZzs5);
                                        long jZzs6 = zzenVar4.zzs();
                                        String strZzv3 = zzenVar4.zzv((char) 0);
                                        strZzv3.getClass();
                                        String strZzv4 = zzenVar4.zzv((char) 0);
                                        strZzv4.getClass();
                                        str = strZzv4;
                                        str2 = strZzv3;
                                        jZzw = jZzw6;
                                        j13 = jZzw5;
                                        jZzs = jZzs6;
                                        j12 = -9223372036854775807L;
                                    }
                                    byte[] bArr = new byte[zzenVar4.zza()];
                                    zzenVar4.zzB(bArr, 0, zzenVar4.zza());
                                    zzen zzenVar5 = new zzen(zzafxVar.zzk.zza(new zzacr(str2, str, jZzw, jZzs, bArr)));
                                    int iZza = zzenVar5.zza();
                                    for (zzabb zzabbVar : zzafxVar.zzE) {
                                        zzenVar5.zzF(0);
                                        zzabbVar.zzq(zzenVar5, iZza);
                                    }
                                    if (j13 == -9223372036854775807L) {
                                        arrayDeque = zzafxVar.zzn;
                                        zzafvVar = new zzafv(j12, true, iZza);
                                    } else if (zzafxVar.zzn.isEmpty()) {
                                        for (zzabb zzabbVar2 : zzafxVar.zzE) {
                                            zzabbVar2.zzs(j13, 1, iZza, 0, null);
                                        }
                                    } else {
                                        arrayDeque = zzafxVar.zzn;
                                        zzafvVar = new zzafv(j13, false, iZza);
                                    }
                                    arrayDeque.addLast(zzafvVar);
                                    zzafxVar.zzu += iZza;
                                }
                            }
                        }
                        zzzvVar2 = zzzvVar;
                    } else {
                        ((zzafh) zzafxVar2.zzm.peek()).zzd(zzafiVar);
                        zzafxVar = zzafxVar2;
                    }
                } else {
                    zzafxVar = zzafxVar2;
                    ((zzzk) zzzvVar2).zzo(i16, false);
                }
                jZzf3 = zzzvVar.zzf();
                zzafxVar.zzi(jZzf3);
            } else if (i15 != 2) {
                zzafwVar = zzafxVar2.zzy;
                if (zzafwVar != null) {
                    break;
                }
                SparseArray sparseArray = zzafxVar2.zze;
                int size2 = sparseArray.size();
                long j22 = Long.MAX_VALUE;
                zzafw zzafwVar2 = null;
                for (int i20 = 0; i20 < size2; i20++) {
                    zzafw zzafwVar3 = (zzafw) sparseArray.valueAt(i20);
                    if ((zzafwVar3.zzl || zzafwVar3.zzf != zzafwVar3.zzd.zzb) && (!zzafwVar3.zzl || zzafwVar3.zzh != zzafwVar3.zzb.zzd)) {
                        long jZzd2 = zzafwVar3.zzd();
                        if (jZzd2 < j22) {
                            zzafwVar2 = zzafwVar3;
                            j22 = jZzd2;
                        }
                    }
                }
                if (zzafwVar2 != null) {
                    int iZzd = (int) (zzafwVar2.zzd() - zzzvVar.zzf());
                    if (iZzd < 0) {
                        zzee.zze("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                        iZzd = 0;
                    }
                    ((zzzk) zzzvVar2).zzo(iZzd, false);
                    zzafxVar2.zzy = zzafwVar2;
                    zzafwVar = zzafwVar2;
                    break;
                }
                int iZzf = (int) (zzafxVar2.zzt - zzzvVar.zzf());
                if (iZzf < 0) {
                    throw zzbu.zza("Offset to end of mdat was negative.", null);
                }
                ((zzzk) zzzvVar2).zzo(iZzf, false);
                zzafxVar = zzafxVar2;
                zzg();
            } else {
                int size3 = zzafxVar2.zze.size();
                long j23 = Long.MAX_VALUE;
                zzafw zzafwVar4 = null;
                for (int i21 = 0; i21 < size3; i21++) {
                    zzagi zzagiVar3 = ((zzafw) zzafxVar2.zze.valueAt(i21)).zzb;
                    if (zzagiVar3.zzo) {
                        long j24 = zzagiVar3.zzc;
                        if (j24 < j23) {
                            zzafwVar4 = (zzafw) zzafxVar2.zze.valueAt(i21);
                            j23 = j24;
                        }
                    }
                }
                if (zzafwVar4 == null) {
                    i13 = 3;
                    zzafxVar = zzafxVar2;
                    zzafxVar.zzo = i13;
                } else {
                    int iZzf2 = (int) (j23 - zzzvVar.zzf());
                    if (iZzf2 < 0) {
                        throw zzbu.zza("Offset to encryption data was negative.", null);
                    }
                    zzzk zzzkVar = (zzzk) zzzvVar2;
                    zzzkVar.zzo(iZzf2, false);
                    zzagi zzagiVar4 = zzafwVar4.zzb;
                    zzen zzenVar6 = zzagiVar4.zzn;
                    zzzkVar.zzn(zzenVar6.zzH(), 0, zzenVar6.zzd(), false);
                    zzagiVar4.zzn.zzF(0);
                    zzagiVar4.zzo = false;
                    zzafxVar = zzafxVar2;
                }
            }
            zzafxVar2 = zzafxVar;
        }
        int i22 = 6;
        if (zzafxVar2.zzo == 3) {
            int iZzb = zzafwVar.zzb();
            zzafxVar2.zzz = iZzb;
            if (zzafwVar.zzf < zzafwVar.zzi) {
                ((zzzk) zzzvVar2).zzo(iZzb, false);
                zzagh zzaghVarZzf = zzafwVar.zzf();
                if (zzaghVarZzf != null) {
                    zzen zzenVar7 = zzafwVar.zzb.zzn;
                    int i23 = zzaghVarZzf.zzd;
                    if (i23 != 0) {
                        zzenVar7.zzG(i23);
                    }
                    if (zzafwVar.zzb.zzb(zzafwVar.zzf)) {
                        zzenVar7.zzG(zzenVar7.zzo() * 6);
                    }
                }
                if (!zzafwVar.zzk()) {
                    zzafxVar2.zzy = null;
                }
                zzafxVar2.zzo = 3;
                return 0;
            }
            if (zzafwVar.zzd.zza.zzg == 1) {
                zzafxVar2.zzz = iZzb - 8;
                ((zzzk) zzzvVar2).zzo(8, false);
            }
            if ("audio/ac4".equals(zzafwVar.zzd.zza.zzf.zzm)) {
                zzafxVar2.zzA = zzafwVar.zzc(zzafxVar2.zzz, 7);
                zzyy.zzb(zzafxVar2.zzz, zzafxVar2.zzj);
                zzafwVar.zza.zzq(zzafxVar2.zzj, 7);
                iZzc = zzafxVar2.zzA + 7;
            } else {
                iZzc = zzafwVar.zzc(zzafxVar2.zzz, 0);
            }
            zzafxVar2.zzA = iZzc;
            zzafxVar2.zzz += iZzc;
            zzafxVar2.zzo = 4;
            zzafxVar2.zzB = 0;
        }
        zzagg zzaggVar = zzafwVar.zzd.zza;
        zzabb zzabbVar3 = zzafwVar.zza;
        long jZze = zzafwVar.zze();
        int i24 = zzaggVar.zzj;
        if (i24 == 0) {
            while (true) {
                int i25 = zzafxVar2.zzA;
                int i26 = zzafxVar2.zzz;
                if (i25 >= i26) {
                    break;
                }
                zzafxVar2.zzA += zzabbVar3.zze(zzzvVar2, i26 - i25, false);
            }
        } else {
            byte[] bArrZzH = zzafxVar2.zzg.zzH();
            bArrZzH[0] = 0;
            bArrZzH[1] = 0;
            bArrZzH[2] = 0;
            int i27 = i24 + 1;
            int i28 = 4 - i24;
            while (zzafxVar2.zzA < zzafxVar2.zzz) {
                int i29 = zzafxVar2.zzB;
                if (i29 == 0) {
                    ((zzzk) zzzvVar2).zzn(bArrZzH, i28, i27, r10);
                    zzafxVar2.zzg.zzF(r10);
                    int iZze5 = zzafxVar2.zzg.zze();
                    if (iZze5 <= 0) {
                        throw zzbu.zza("Invalid NAL length", null);
                    }
                    zzafxVar2.zzB = iZze5 - 1;
                    zzafxVar2.zzf.zzF(r10);
                    zzabbVar3.zzq(zzafxVar2.zzf, 4);
                    zzabbVar3.zzq(zzafxVar2.zzg, i10);
                    if (zzafxVar2.zzF.length > 0) {
                        String str3 = zzaggVar.zzf.zzm;
                        int i30 = bArrZzH[4];
                        byte[] bArr2 = zzaar.zza;
                        if (("video/avc".equals(str3) && (i30 & 31) == i22) || ("video/hevc".equals(str3) && ((i30 & ShapeTypes.LEFT_RIGHT_RIBBON) >> i10) == 39)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    zzafxVar2.zzC = z10;
                    zzafxVar2.zzA += 5;
                    zzafxVar2.zzz += i28;
                } else {
                    if (zzafxVar2.zzC) {
                        zzafxVar2.zzh.zzC(i29);
                        ((zzzk) zzzvVar2).zzn(zzafxVar2.zzh.zzH(), 0, zzafxVar2.zzB, false);
                        zzabbVar3.zzq(zzafxVar2.zzh, zzafxVar2.zzB);
                        iZze = zzafxVar2.zzB;
                        zzen zzenVar8 = zzafxVar2.zzh;
                        int iZzb2 = zzaar.zzb(zzenVar8.zzH(), zzenVar8.zzd());
                        zzafxVar2.zzh.zzF("video/hevc".equals(zzaggVar.zzf.zzm) ? 1 : 0);
                        zzafxVar2.zzh.zzE(iZzb2);
                        zzzh.zza(jZze, zzafxVar2.zzh, zzafxVar2.zzF);
                    } else {
                        iZze = zzabbVar3.zze(zzzvVar2, i29, false);
                    }
                    zzafxVar2.zzA += iZze;
                    zzafxVar2.zzB -= iZze;
                    i22 = 6;
                    i10 = 1;
                }
                r10 = 0;
            }
        }
        int iZza2 = zzafwVar.zza();
        zzagh zzaghVarZzf2 = zzafwVar.zzf();
        zzabbVar3.zzs(jZze, iZza2, zzafxVar2.zzz, 0, zzaghVarZzf2 != null ? zzaghVarZzf2.zzc : null);
        while (!zzafxVar2.zzn.isEmpty()) {
            zzafv zzafvVar2 = (zzafv) zzafxVar2.zzn.removeFirst();
            zzafxVar2.zzu -= zzafvVar2.zzc;
            long j25 = zzafvVar2.zza;
            if (zzafvVar2.zzb) {
                j25 += jZze;
            }
            for (zzabb zzabbVar4 : zzafxVar2.zzE) {
                zzabbVar4.zzs(j25, 1, zzafvVar2.zzc, zzafxVar2.zzu, null);
            }
        }
        if (!zzafwVar.zzk()) {
            zzafxVar2.zzy = null;
        }
        zzafxVar2.zzo = 3;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzb(zzzx zzzxVar) {
        this.zzD = zzzxVar;
        zzg();
        zzabb[] zzabbVarArr = new zzabb[2];
        this.zzE = zzabbVarArr;
        int i10 = 0;
        zzabb[] zzabbVarArr2 = (zzabb[]) zzew.zzaf(zzabbVarArr, 0);
        this.zzE = zzabbVarArr2;
        for (zzabb zzabbVar : zzabbVarArr2) {
            zzabbVar.zzk(zzc);
        }
        this.zzF = new zzabb[this.zzd.size()];
        int i11 = 100;
        while (i10 < this.zzF.length) {
            int i12 = i11 + 1;
            zzabb zzabbVarZzv = this.zzD.zzv(i11, 3);
            zzabbVarZzv.zzk((zzaf) this.zzd.get(i10));
            this.zzF[i10] = zzabbVarZzv;
            i10++;
            i11 = i12;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzc(long j10, long j11) {
        int size = this.zze.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((zzafw) this.zze.valueAt(i10)).zzi();
        }
        this.zzn.clear();
        this.zzu = 0;
        this.zzv = j11;
        this.zzm.clear();
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final boolean zzd(zzzv zzzvVar) {
        return zzagf.zza(zzzvVar);
    }
}
