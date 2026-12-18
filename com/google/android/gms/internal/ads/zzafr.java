package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzafr {
    private static final byte[] zza = zzew.zzab("OpusHead");

    public static Pair zza(zzafi zzafiVar) {
        zzen zzenVar = zzafiVar.zza;
        zzenVar.zzF(8);
        zzbq zzbqVar = null;
        zzbq zzbqVar2 = null;
        while (zzenVar.zza() >= 8) {
            int iZzc = zzenVar.zzc();
            int iZze = zzenVar.zze();
            int iZze2 = zzenVar.zze();
            if (iZze2 == 1835365473) {
                zzenVar.zzF(iZzc);
                int i10 = iZzc + iZze;
                zzenVar.zzG(8);
                zzd(zzenVar);
                while (true) {
                    if (zzenVar.zzc() < i10) {
                        int iZzc2 = zzenVar.zzc();
                        int iZze3 = zzenVar.zze();
                        if (zzenVar.zze() == 1768715124) {
                            zzenVar.zzF(iZzc2);
                            int i11 = iZzc2 + iZze3;
                            zzenVar.zzG(8);
                            ArrayList arrayList = new ArrayList();
                            while (zzenVar.zzc() < i11) {
                                zzbp zzbpVarZza = zzafy.zza(zzenVar);
                                if (zzbpVarZza != null) {
                                    arrayList.add(zzbpVarZza);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                zzbqVar = new zzbq(arrayList);
                                break;
                            }
                        } else {
                            zzenVar.zzF(iZzc2 + iZze3);
                        }
                    }
                    zzbqVar = null;
                    break;
                }
            }
            if (iZze2 == 1936553057) {
                zzenVar.zzF(iZzc);
                int i12 = iZzc + iZze;
                zzenVar.zzG(12);
                while (true) {
                    if (zzenVar.zzc() < i12) {
                        int iZzc3 = zzenVar.zzc();
                        int iZze4 = zzenVar.zze();
                        if (zzenVar.zze() != 1935766900) {
                            zzenVar.zzF(iZzc3 + iZze4);
                        } else if (iZze4 >= 14) {
                            zzenVar.zzG(5);
                            int iZzk = zzenVar.zzk();
                            float f10 = 120.0f;
                            if (iZzk != 12) {
                                if (iZzk != 13) {
                                }
                            } else if (iZzk == 12) {
                                f10 = 240.0f;
                            }
                            zzenVar.zzG(1);
                            zzbqVar2 = new zzbq(-9223372036854775807L, new zzaei(f10, zzenVar.zzk()));
                            break;
                        }
                    }
                    zzbqVar2 = null;
                    break;
                }
            }
            zzenVar.zzF(iZzc + iZze);
        }
        return Pair.create(zzbqVar, zzbqVar2);
    }

    public static zzbq zzb(zzafh zzafhVar) {
        zzaec zzaecVar;
        zzafi zzafiVarZzb = zzafhVar.zzb(1751411826);
        zzafi zzafiVarZzb2 = zzafhVar.zzb(1801812339);
        zzafi zzafiVarZzb3 = zzafhVar.zzb(1768715124);
        if (zzafiVarZzb == null || zzafiVarZzb2 == null || zzafiVarZzb3 == null || zzg(zzafiVarZzb.zza) != 1835299937) {
            return null;
        }
        zzen zzenVar = zzafiVarZzb2.zza;
        zzenVar.zzF(12);
        int iZze = zzenVar.zze();
        String[] strArr = new String[iZze];
        for (int i10 = 0; i10 < iZze; i10++) {
            int iZze2 = zzenVar.zze();
            zzenVar.zzG(4);
            strArr[i10] = zzenVar.zzx(iZze2 - 8, zzfnh.zzc);
        }
        zzen zzenVar2 = zzafiVarZzb3.zza;
        zzenVar2.zzF(8);
        ArrayList arrayList = new ArrayList();
        while (zzenVar2.zza() > 8) {
            int iZzc = zzenVar2.zzc();
            int iZze3 = zzenVar2.zze();
            int iZze4 = zzenVar2.zze() - 1;
            if (iZze4 < 0 || iZze4 >= iZze) {
                zzee.zze("AtomParsers", "Skipped metadata with unknown key index: " + iZze4);
            } else {
                String str = strArr[iZze4];
                int i11 = iZzc + iZze3;
                while (true) {
                    int iZzc2 = zzenVar2.zzc();
                    if (iZzc2 >= i11) {
                        zzaecVar = null;
                        break;
                    }
                    int iZze5 = zzenVar2.zze();
                    if (zzenVar2.zze() == 1684108385) {
                        int iZze6 = zzenVar2.zze();
                        int iZze7 = zzenVar2.zze();
                        int i12 = iZze5 - 16;
                        byte[] bArr = new byte[i12];
                        zzenVar2.zzB(bArr, 0, i12);
                        zzaecVar = new zzaec(str, bArr, iZze7, iZze6);
                        break;
                    }
                    zzenVar2.zzF(iZzc2 + iZze5);
                }
                if (zzaecVar != null) {
                    arrayList.add(zzaecVar);
                }
            }
            zzenVar2.zzF(iZzc + iZze3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new zzbq(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:372:0x07af  */
    /* JADX WARN: Code duplicated, block: B:388:0x085e  */
    /* JADX WARN: Code duplicated, block: B:390:0x0885  */
    /* JADX WARN: Code duplicated, block: B:391:0x088d  */
    /* JADX WARN: Code duplicated, block: B:393:0x0896  */
    /* JADX WARN: Code duplicated, block: B:396:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:397:0x08be  */
    /* JADX WARN: Code duplicated, block: B:399:0x08c7  */
    /* JADX WARN: Code duplicated, block: B:400:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:403:0x08f7  */
    /* JADX WARN: Code duplicated, block: B:404:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:407:0x0904  */
    /* JADX WARN: Code duplicated, block: B:408:0x0907  */
    /* JADX WARN: Code duplicated, block: B:411:0x0921  */
    /* JADX WARN: Code duplicated, block: B:412:0x0929  */
    /* JADX WARN: Code duplicated, block: B:414:0x092c  */
    /* JADX WARN: Code duplicated, block: B:416:0x0935  */
    /* JADX WARN: Code duplicated, block: B:417:0x093c  */
    /* JADX WARN: Code duplicated, block: B:418:0x093e  */
    /* JADX WARN: Code duplicated, block: B:422:0x094c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:43:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:446:0x09ee A[PHI: r5
  0x09ee: PHI (r5v19 int) = (r5v18 int), (r5v18 int), (r5v46 int), (r5v18 int) binds: [B:421:0x094a, B:428:0x0964, B:445:0x09ed, B:427:0x0962] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:448:0x0a18  */
    /* JADX WARN: Code duplicated, block: B:44:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:450:0x0a1c  */
    /* JADX WARN: Code duplicated, block: B:452:0x0a22 A[LOOP:11: B:449:0x0a1a->B:452:0x0a22, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:457:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:45:0x010c  */
    /* JADX WARN: Code duplicated, block: B:460:0x0a68 A[ADDED_TO_REGION, LOOP:12: B:460:0x0a68->B:462:0x0a6c, LOOP_START, PHI: r11 r18 r24
  0x0a68: PHI (r11v32 int) = (r11v31 int), (r11v33 int) binds: [B:458:0x0a63, B:462:0x0a6c] A[DONT_GENERATE, DONT_INLINE]
  0x0a68: PHI (r18v16 int) = (r18v8 int), (r18v20 int) binds: [B:458:0x0a63, B:462:0x0a6c] A[DONT_GENERATE, DONT_INLINE]
  0x0a68: PHI (r24v4 int) = (r24v3 int), (r24v5 int) binds: [B:458:0x0a63, B:462:0x0a6c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:461:0x0a6a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:462:0x0a6c A[LOOP:12: B:460:0x0a68->B:462:0x0a6c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:467:0x0a88  */
    /* JADX WARN: Code duplicated, block: B:46:0x010f  */
    /* JADX WARN: Code duplicated, block: B:470:0x0a93  */
    /* JADX WARN: Code duplicated, block: B:471:0x0a95  */
    /* JADX WARN: Code duplicated, block: B:474:0x0a9a  */
    /* JADX WARN: Code duplicated, block: B:476:0x0aa1  */
    /* JADX WARN: Code duplicated, block: B:477:0x0aaf A[PHI: r16
  0x0aaf: PHI (r16v20 int) = (r16v12 int), (r16v22 int) binds: [B:473:0x0a98, B:475:0x0a9f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:480:0x0abb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:481:0x0abd  */
    /* JADX WARN: Code duplicated, block: B:482:0x0ac8  */
    /* JADX WARN: Code duplicated, block: B:483:0x0acc  */
    /* JADX WARN: Code duplicated, block: B:489:0x0af8  */
    /* JADX WARN: Code duplicated, block: B:491:0x0afc  */
    /* JADX WARN: Code duplicated, block: B:494:0x0b04 A[LOOP:13: B:490:0x0afa->B:494:0x0b04, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:495:0x0b0a A[EDGE_INSN: B:495:0x0b0a->B:496:0x0b0b BREAK  A[LOOP:13: B:490:0x0afa->B:494:0x0b04]] */
    /* JADX WARN: Code duplicated, block: B:497:0x0b0d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:498:0x0b0f  */
    /* JADX WARN: Code duplicated, block: B:499:0x0b11 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0116 A[DONT_INVERT, PHI: r0 r6 r8
  0x0116: PHI (r0v5 int) = (r0v4 int), (r0v8 int) binds: [B:41:0x0104, B:48:0x0115] A[DONT_GENERATE, DONT_INLINE]
  0x0116: PHI (r6v5 int) = (r6v4 int), (r6v6 int) binds: [B:41:0x0104, B:48:0x0115] A[DONT_GENERATE, DONT_INLINE]
  0x0116: PHI (r8v6 int) = (r8v5 int), (r8v7 int) binds: [B:41:0x0104, B:48:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:500:0x0b13 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:501:0x0b15 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:502:0x0b17  */
    /* JADX WARN: Code duplicated, block: B:503:0x0b1f  */
    /* JADX WARN: Code duplicated, block: B:504:0x0b2a  */
    /* JADX WARN: Code duplicated, block: B:506:0x0b35  */
    /* JADX WARN: Code duplicated, block: B:507:0x0b39  */
    /* JADX WARN: Code duplicated, block: B:509:0x0b3e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0118 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:510:0x0b40 A[PHI: r16
  0x0b40: PHI (r16v13 int) = (r16v12 int), (r16v17 int) binds: [B:496:0x0b0b, B:509:0x0b3e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:514:0x0b7d  */
    /* JADX WARN: Code duplicated, block: B:515:0x0b80  */
    /* JADX WARN: Code duplicated, block: B:520:0x0ba6  */
    /* JADX WARN: Code duplicated, block: B:521:0x0bbe  */
    /* JADX WARN: Code duplicated, block: B:523:0x0bc2  */
    /* JADX WARN: Code duplicated, block: B:539:0x0c5b  */
    /* JADX WARN: Code duplicated, block: B:541:0x0c63  */
    /* JADX WARN: Code duplicated, block: B:543:0x0c6c  */
    /* JADX WARN: Code duplicated, block: B:546:0x0c77 A[LOOP:5: B:544:0x0c74->B:546:0x0c77, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:548:0x0ca8  */
    /* JADX WARN: Code duplicated, block: B:549:0x0ca9 A[PHI: r4
  0x0ca9: PHI (r4v72 int A[IMMUTABLE_TYPE]) = (r4v71 int), (r4v90 int) binds: [B:540:0x0c61, B:548:0x0ca8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x0121  */
    /* JADX WARN: Code duplicated, block: B:551:0x0cae  */
    /* JADX WARN: Code duplicated, block: B:552:0x0cb0  */
    /* JADX WARN: Code duplicated, block: B:556:0x0cc3  */
    /* JADX WARN: Code duplicated, block: B:558:0x0cce  */
    /* JADX WARN: Code duplicated, block: B:561:0x0cf8  */
    /* JADX WARN: Code duplicated, block: B:566:0x0d0a  */
    /* JADX WARN: Code duplicated, block: B:567:0x0d0c  */
    /* JADX WARN: Code duplicated, block: B:569:0x0d13  */
    /* JADX WARN: Code duplicated, block: B:573:0x0d2a  */
    /* JADX WARN: Code duplicated, block: B:574:0x0d2c  */
    /* JADX WARN: Code duplicated, block: B:577:0x0d31  */
    /* JADX WARN: Code duplicated, block: B:578:0x0d34  */
    /* JADX WARN: Code duplicated, block: B:580:0x0d38  */
    /* JADX WARN: Code duplicated, block: B:581:0x0d3b  */
    /* JADX WARN: Code duplicated, block: B:584:0x0d40  */
    /* JADX WARN: Code duplicated, block: B:586:0x0d44  */
    /* JADX WARN: Code duplicated, block: B:587:0x0d47  */
    /* JADX WARN: Code duplicated, block: B:591:0x0d55  */
    /* JADX WARN: Code duplicated, block: B:593:0x0d63  */
    /* JADX WARN: Code duplicated, block: B:594:0x0d75  */
    /* JADX WARN: Code duplicated, block: B:597:0x0d7d  */
    /* JADX WARN: Code duplicated, block: B:599:0x0dae  */
    /* JADX WARN: Code duplicated, block: B:608:0x0e0a  */
    /* JADX WARN: Code duplicated, block: B:616:0x0e02 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x0d22 A[EDGE_INSN: B:625:0x0d22->B:571:0x0d22 BREAK  A[LOOP:6: B:554:0x0cbe->B:570:0x0d18], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x0d03 A[ADDED_TO_REGION, EDGE_INSN: B:628:0x0d03->B:564:0x0d03 BREAK  A[LOOP:7: B:559:0x0cf2->B:563:0x0cfd], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x0db5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:635:0x0a49 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x0ae9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x0a3f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x0a37 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x0a77 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x0b0a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x0b02 A[SYNTHETIC] */
    public static List zzc(zzafh zzafhVar, zzaaj zzaajVar, long j10, zzx zzxVar, boolean z10, boolean z11, zzfnj zzfnjVar) throws zzbu {
        long jZzs;
        int i10;
        ArrayList arrayList;
        int i11;
        String str;
        zzafh zzafhVar2;
        long[] jArr;
        long[] jArr2;
        zzagg zzaggVar;
        Pair pairZzh;
        int i12;
        String str2;
        Pair pair;
        ArrayList arrayList2;
        int i13;
        zzafh zzafhVar3;
        int i14;
        String str3;
        int i15;
        zzafq zzafqVar;
        zzafn zzafnVar;
        zzx zzxVarZzb;
        String str4;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        zzafn zzafnVar2;
        int i21;
        int i22;
        int i23;
        int i24;
        zzafn zzafnVar3;
        String str5;
        float f10;
        byte[] bArr;
        String str6;
        List list;
        boolean z12;
        List listZzp;
        String str7;
        List list2;
        String str8;
        String str9;
        String str10;
        zzfqk zzfqkVarZzp;
        long j11;
        zzagg zzaggVar2;
        ArrayList arrayList3;
        zzafh zzafhVarZza;
        zzafi zzafiVarZzb;
        zzafi zzafiVarZzb2;
        zzafm zzafpVar;
        int iZzb;
        zzafi zzafiVarZzb3;
        boolean z13;
        zzen zzenVar;
        zzafi zzafiVarZzb4;
        zzen zzenVar2;
        zzafi zzafiVarZzb5;
        zzen zzenVar3;
        zzafk zzafkVar;
        int iZzn;
        int iZzn2;
        int iZzn3;
        int iZzn4;
        int iZzn5;
        int iZzn6;
        int iZza;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        long[] jArrCopyOf2;
        int i25;
        int[] iArrCopyOf2;
        int i26;
        int iZzn7;
        long j12;
        long j13;
        int i27;
        int i28;
        int iZze;
        int i29;
        int i30;
        int i31;
        boolean z14;
        int i32;
        boolean z15;
        int i33;
        int i34;
        long[] jArr3;
        long j14;
        int[] iArr;
        int[] iArr2;
        long[] jArr4;
        int i35;
        String str11;
        int i36;
        boolean zZza;
        int i37;
        int i38;
        int iZzc;
        int i39;
        int iZzn8;
        int iZze2;
        long jZzw;
        long[] jArr5;
        long[] jArr6;
        int length;
        boolean z16;
        int[] iArr3;
        int[] iArr4;
        long[] jArr7;
        int i40;
        int i41;
        boolean z17;
        int i42;
        long[] jArr8;
        long[] jArr9;
        int[] iArr5;
        boolean z18;
        boolean z19;
        long[] jArr10;
        int[] iArr6;
        int[] iArr7;
        long[] jArr11;
        int i43;
        long j15;
        int i44;
        int i45;
        zzagj zzagjVar;
        long j16;
        int i46;
        int i47;
        int[] iArr8;
        long j17;
        int i48;
        int i49;
        int i50;
        int i51;
        boolean z20;
        long j18;
        int i52;
        long j19;
        ArrayList arrayList4 = new ArrayList();
        int i53 = 0;
        while (i53 < zzafhVar.zzc.size()) {
            zzafh zzafhVar4 = (zzafh) zzafhVar.zzc.get(i53);
            if (zzafhVar4.zzd != 1953653099) {
                arrayList3 = arrayList4;
                i11 = i53;
            } else {
                zzafi zzafiVarZzb6 = zzafhVar.zzb(1836476516);
                zzafiVarZzb6.getClass();
                zzafh zzafhVarZza2 = zzafhVar4.zza(1835297121);
                zzafhVarZza2.getClass();
                zzafi zzafiVarZzb7 = zzafhVarZza2.zzb(1751411826);
                zzafiVarZzb7.getClass();
                int iZze3 = zze(zzg(zzafiVarZzb7.zza));
                int i54 = -1;
                if (iZze3 == -1) {
                    arrayList = arrayList4;
                    i11 = i53;
                    zzafhVar2 = zzafhVar4;
                    str = "AtomParsers";
                } else {
                    zzafi zzafiVarZzb8 = zzafhVar4.zzb(1953196132);
                    zzafiVarZzb8.getClass();
                    zzen zzenVar4 = zzafiVarZzb8.zza;
                    zzenVar4.zzF(8);
                    int iZze4 = zzafj.zze(zzenVar4.zze());
                    zzenVar4.zzG(iZze4 == 0 ? 8 : 16);
                    int iZze5 = zzenVar4.zze();
                    zzenVar4.zzG(4);
                    int iZzc2 = zzenVar4.zzc();
                    int i55 = 0;
                    while (true) {
                        int i56 = iZze4 == 0 ? 4 : 8;
                        if (i55 >= i56) {
                            zzenVar4.zzG(i56);
                        } else {
                            if (zzenVar4.zzH()[iZzc2 + i55] != -1) {
                                jZzs = iZze4 == 0 ? zzenVar4.zzs() : zzenVar4.zzt();
                                if (jZzs != 0) {
                                    break;
                                }
                                break;
                            }
                            i55++;
                        }
                        jZzs = -9223372036854775807L;
                        break;
                    }
                    zzenVar4.zzG(16);
                    int iZze6 = zzenVar4.zze();
                    int iZze7 = zzenVar4.zze();
                    zzenVar4.zzG(4);
                    int iZze8 = zzenVar4.zze();
                    int iZze9 = zzenVar4.zze();
                    String str12 = "AtomParsers";
                    int i57 = 65536;
                    int i58 = iZze3;
                    if (iZze6 == 0) {
                        if (iZze7 == 65536) {
                            if (iZze8 != -65536) {
                                iZze7 = 65536;
                            } else if (iZze9 == 0) {
                                i10 = 90;
                            } else {
                                iZze7 = 65536;
                                iZze8 = -65536;
                            }
                        }
                        iZze6 = 0;
                        if (iZze6 != 0) {
                            if (iZze7 == -65536) {
                                if (iZze8 == 65536) {
                                    i57 = iZze8;
                                } else if (iZze9 == 0) {
                                    i10 = 270;
                                }
                                iZze8 = i57;
                                iZze7 = -65536;
                            }
                            iZze6 = 0;
                            if (iZze6 != -65536) {
                                i10 = 0;
                            } else {
                                i10 = 0;
                            }
                        } else if (iZze6 != -65536) {
                            i10 = 0;
                        } else {
                            i10 = 0;
                        }
                    } else if (iZze6 != 0) {
                        if (iZze7 == -65536) {
                            if (iZze8 == 65536) {
                                i57 = iZze8;
                            } else if (iZze9 == 0) {
                                i10 = 270;
                            }
                            iZze8 = i57;
                            iZze7 = -65536;
                        }
                        iZze6 = 0;
                        if (iZze6 != -65536) {
                            i10 = 0;
                        } else {
                            i10 = 0;
                        }
                    } else if (iZze6 != -65536 && iZze7 == 0 && iZze8 == 0 && iZze9 == -65536) {
                        i10 = ShapeTypes.MATH_EQUAL;
                    } else {
                        i10 = 0;
                    }
                    zzafq zzafqVar2 = new zzafq(iZze5, jZzs, i10);
                    long j20 = j10 == -9223372036854775807L ? zzafqVar2.zzb : j10;
                    zzen zzenVar5 = zzafiVarZzb6.zza;
                    zzenVar5.zzF(8);
                    zzenVar5.zzG(zzafj.zze(zzenVar5.zze()) == 0 ? 8 : 16);
                    long jZzs2 = zzenVar5.zzs();
                    long jZzw2 = j20 == -9223372036854775807L ? -9223372036854775807L : zzew.zzw(j20, 1000000L, jZzs2);
                    zzafh zzafhVarZza3 = zzafhVarZza2.zza(1835626086);
                    zzafhVarZza3.getClass();
                    zzafh zzafhVarZza4 = zzafhVarZza3.zza(1937007212);
                    zzafhVarZza4.getClass();
                    zzafi zzafiVarZzb9 = zzafhVarZza2.zzb(1835296868);
                    zzafiVarZzb9.getClass();
                    Pair pairZzi = zzi(zzafiVarZzb9.zza);
                    zzafi zzafiVarZzb10 = zzafhVarZza4.zzb(1937011556);
                    if (zzafiVarZzb10 == null) {
                        throw zzbu.zza("Malformed sample table (stbl) missing sample description (stsd)", null);
                    }
                    zzen zzenVar6 = zzafiVarZzb10.zza;
                    int i59 = zzafqVar2.zza;
                    int i60 = zzafqVar2.zzc;
                    String str13 = (String) pairZzi.second;
                    zzenVar6.zzF(12);
                    int iZze10 = zzenVar6.zze();
                    zzafn zzafnVar4 = new zzafn(iZze10);
                    int i61 = 0;
                    while (i61 < iZze10) {
                        int iZzc3 = zzenVar6.zzc();
                        int iZze11 = zzenVar6.zze();
                        zzzy.zzb(iZze11 > 0, "childAtomSize must be positive");
                        int iZze12 = zzenVar6.zze();
                        int i62 = i60;
                        if (iZze12 == 1635148593 || iZze12 == 1635148595 || iZze12 == 1701733238 || iZze12 == 1831958048 || iZze12 == 1836070006 || iZze12 == 1752589105 || iZze12 == 1751479857 || iZze12 == 1932670515 || iZze12 == 1211250227 || iZze12 == 1987063864 || iZze12 == 1987063865 || iZze12 == 1635135537 || iZze12 == 1685479798 || iZze12 == 1685479729 || iZze12 == 1685481573 || iZze12 == 1685481521) {
                            i12 = iZze11;
                            zzafn zzafnVar5 = zzafnVar4;
                            str2 = str13;
                            pair = pairZzi;
                            arrayList2 = arrayList4;
                            i13 = i53;
                            zzafhVar3 = zzafhVar4;
                            i14 = i58;
                            str3 = str12;
                            int i63 = iZzc3;
                            i15 = i59;
                            zzafqVar = zzafqVar2;
                            zzenVar6.zzF(i63 + 16);
                            zzenVar6.zzG(16);
                            int iZzo = zzenVar6.zzo();
                            int iZzo2 = zzenVar6.zzo();
                            zzenVar6.zzG(50);
                            int iZzc4 = zzenVar6.zzc();
                            if (iZze12 == 1701733238) {
                                Pair pairZzj = zzj(zzenVar6, i63, i12);
                                if (pairZzj != null) {
                                    int iIntValue = ((Integer) pairZzj.first).intValue();
                                    zzxVarZzb = zzxVar == null ? null : zzxVar.zzb(((zzagh) pairZzj.second).zzb);
                                    zzafnVar = zzafnVar5;
                                    zzafnVar.zza[i61] = (zzagh) pairZzj.second;
                                    iZze12 = iIntValue;
                                } else {
                                    zzafnVar = zzafnVar5;
                                    iZze12 = 1701733238;
                                    zzxVarZzb = zzxVar;
                                }
                                zzenVar6.zzF(iZzc4);
                            } else {
                                zzafnVar = zzafnVar5;
                                zzxVarZzb = zzxVar;
                            }
                            if (iZze12 == 1831958048) {
                                str4 = "video/mpeg";
                            } else if (iZze12 == 1211250227) {
                                str4 = "video/3gpp";
                                iZze12 = 1211250227;
                            } else {
                                str4 = null;
                            }
                            String str14 = null;
                            float fZzn = 1.0f;
                            int i64 = -1;
                            ByteBuffer byteBufferZzl = null;
                            zzafl zzaflVarZzk = null;
                            boolean z21 = false;
                            byte[] bArrCopyOfRange = null;
                            List list3 = null;
                            int iZzb2 = -1;
                            int i65 = -1;
                            int iZza2 = -1;
                            zzx zzxVar2 = zzxVarZzb;
                            while (true) {
                                if (iZzc4 - i63 >= i12) {
                                    i16 = i64;
                                    break;
                                }
                                zzenVar6.zzF(iZzc4);
                                int iZzc5 = zzenVar6.zzc();
                                int iZze13 = zzenVar6.zze();
                                if (iZze13 == 0) {
                                    i16 = i64;
                                    if (zzenVar6.zzc() - i63 == i12) {
                                        break;
                                    }
                                    i21 = 0;
                                } else {
                                    i16 = i64;
                                    i21 = iZze13;
                                }
                                zzzy.zzb(i21 > 0, "childAtomSize must be positive");
                                int iZze14 = zzenVar6.zze();
                                if (iZze14 == 1635148611) {
                                    zzzy.zzb(str4 == null, null);
                                    zzenVar6.zzF(iZzc5 + 8);
                                    zzyz zzyzVarZza = zzyz.zza(zzenVar6);
                                    list2 = zzyzVarZza.zza;
                                    zzafnVar.zzc = zzyzVarZza.zzb;
                                    if (!z21) {
                                        fZzn = zzyzVarZza.zze;
                                    }
                                    str6 = zzyzVarZza.zzf;
                                    str8 = "video/avc";
                                } else {
                                    if (iZze14 == 1752589123) {
                                        zzzy.zzb(str4 == null, null);
                                        zzenVar6.zzF(iZzc5 + 8);
                                        zzaak zzaakVarZza = zzaak.zza(zzenVar6);
                                        list2 = zzaakVarZza.zza;
                                        zzafnVar.zzc = zzaakVarZza.zzb;
                                        if (!z21) {
                                            fZzn = zzaakVarZza.zzc;
                                        }
                                        str6 = zzaakVarZza.zzd;
                                        str8 = "video/hevc";
                                    } else {
                                        if (iZze14 == 1685480259 || iZze14 == 1685485123) {
                                            i22 = iZzo;
                                            i23 = iZzo2;
                                            i24 = iZze12;
                                            zzafnVar3 = zzafnVar;
                                            str5 = str14;
                                            f10 = fZzn;
                                            bArr = bArrCopyOfRange;
                                            zzzq zzzqVarZza = zzzq.zza(zzenVar6);
                                            if (zzzqVarZza != null) {
                                                str6 = zzzqVarZza.zza;
                                                str4 = "video/dolby-vision";
                                                list = list3;
                                                fZzn = f10;
                                                str14 = str6;
                                                list3 = list;
                                                bArrCopyOfRange = bArr;
                                            }
                                        } else {
                                            if (iZze14 == 1987076931) {
                                                zzzy.zzb(str4 == null, null);
                                                str7 = iZze12 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                            } else if (iZze14 == 1635135811) {
                                                zzzy.zzb(str4 == null, null);
                                                str7 = "video/av01";
                                            } else if (iZze14 == 1668050025) {
                                                if (byteBufferZzl == null) {
                                                    byteBufferZzl = zzl();
                                                }
                                                ByteBuffer byteBuffer = byteBufferZzl;
                                                byteBuffer.position(21);
                                                byteBuffer.putShort(zzenVar6.zzy());
                                                byteBuffer.putShort(zzenVar6.zzy());
                                                byteBufferZzl = byteBuffer;
                                                i22 = iZzo;
                                                i23 = iZzo2;
                                                i24 = iZze12;
                                                zzafnVar3 = zzafnVar;
                                                str5 = str14;
                                                f10 = fZzn;
                                                listZzp = list3;
                                                list3 = listZzp;
                                                fZzn = f10;
                                                str14 = str5;
                                            } else {
                                                if (iZze14 == 1835295606) {
                                                    if (byteBufferZzl == null) {
                                                        byteBufferZzl = zzl();
                                                    }
                                                    ByteBuffer byteBuffer2 = byteBufferZzl;
                                                    short sZzy = zzenVar6.zzy();
                                                    short sZzy2 = zzenVar6.zzy();
                                                    i24 = iZze12;
                                                    short sZzy3 = zzenVar6.zzy();
                                                    zzafnVar3 = zzafnVar;
                                                    short sZzy4 = zzenVar6.zzy();
                                                    bArr = bArrCopyOfRange;
                                                    short sZzy5 = zzenVar6.zzy();
                                                    f10 = fZzn;
                                                    short sZzy6 = zzenVar6.zzy();
                                                    i23 = iZzo2;
                                                    short sZzy7 = zzenVar6.zzy();
                                                    i22 = iZzo;
                                                    short sZzy8 = zzenVar6.zzy();
                                                    long jZzs3 = zzenVar6.zzs();
                                                    long jZzs4 = zzenVar6.zzs();
                                                    str5 = str14;
                                                    byteBuffer2.position(1);
                                                    byteBuffer2.putShort(sZzy5);
                                                    byteBuffer2.putShort(sZzy6);
                                                    byteBuffer2.putShort(sZzy);
                                                    byteBuffer2.putShort(sZzy2);
                                                    byteBuffer2.putShort(sZzy3);
                                                    byteBuffer2.putShort(sZzy4);
                                                    byteBuffer2.putShort(sZzy7);
                                                    byteBuffer2.putShort(sZzy8);
                                                    byteBuffer2.putShort((short) (jZzs3 / 10000));
                                                    byteBuffer2.putShort((short) (jZzs4 / 10000));
                                                    byteBufferZzl = byteBuffer2;
                                                } else {
                                                    i22 = iZzo;
                                                    i23 = iZzo2;
                                                    i24 = iZze12;
                                                    zzafnVar3 = zzafnVar;
                                                    str5 = str14;
                                                    f10 = fZzn;
                                                    bArr = bArrCopyOfRange;
                                                    if (iZze14 == 1681012275) {
                                                        zzzy.zzb(str4 == null, null);
                                                        str4 = "video/3gpp";
                                                    } else if (iZze14 == 1702061171) {
                                                        zzzy.zzb(str4 == null, null);
                                                        zzaflVarZzk = zzk(zzenVar6, iZzc5);
                                                        str4 = zzaflVarZzk.zza;
                                                        byte[] bArr2 = zzaflVarZzk.zzb;
                                                        if (bArr2 != null) {
                                                            listZzp = zzfqk.zzp(bArr2);
                                                        }
                                                        bArrCopyOfRange = bArr;
                                                        list3 = listZzp;
                                                        fZzn = f10;
                                                        str14 = str5;
                                                    } else if (iZze14 == 1885434736) {
                                                        zzenVar6.zzF(iZzc5 + 8);
                                                        fZzn = zzenVar6.zzn() / zzenVar6.zzn();
                                                        bArrCopyOfRange = bArr;
                                                        str14 = str5;
                                                        z21 = true;
                                                    } else if (iZze14 == 1937126244) {
                                                        int i66 = iZzc5 + 8;
                                                        while (true) {
                                                            if (i66 - iZzc5 < i21) {
                                                                zzenVar6.zzF(i66);
                                                                int iZze15 = zzenVar6.zze();
                                                                if (zzenVar6.zze() == 1886547818) {
                                                                    bArrCopyOfRange = Arrays.copyOfRange(zzenVar6.zzH(), i66, iZze15 + i66);
                                                                    listZzp = list3;
                                                                    list3 = listZzp;
                                                                } else {
                                                                    i66 += iZze15;
                                                                }
                                                            } else {
                                                                bArrCopyOfRange = null;
                                                            }
                                                            fZzn = f10;
                                                            str14 = str5;
                                                        }
                                                    } else if (iZze14 == 1936995172) {
                                                        int iZzk = zzenVar6.zzk();
                                                        zzenVar6.zzG(3);
                                                        if (iZzk == 0) {
                                                            int iZzk2 = zzenVar6.zzk();
                                                            if (iZzk2 == 0) {
                                                                bArrCopyOfRange = bArr;
                                                                fZzn = f10;
                                                                str14 = str5;
                                                                i16 = 0;
                                                            } else if (iZzk2 == 1) {
                                                                bArrCopyOfRange = bArr;
                                                                fZzn = f10;
                                                                str14 = str5;
                                                                i16 = 1;
                                                            } else if (iZzk2 == 2) {
                                                                bArrCopyOfRange = bArr;
                                                                fZzn = f10;
                                                                str14 = str5;
                                                                i16 = 2;
                                                            } else if (iZzk2 == 3) {
                                                                bArrCopyOfRange = bArr;
                                                                fZzn = f10;
                                                                str14 = str5;
                                                                i16 = 3;
                                                            }
                                                        }
                                                    } else if (iZze14 == 1668246642) {
                                                        int iZze16 = zzenVar6.zze();
                                                        if (iZze16 == 1852009592 || iZze16 == 1852009571) {
                                                            int iZzo3 = zzenVar6.zzo();
                                                            int iZzo4 = zzenVar6.zzo();
                                                            zzenVar6.zzG(2);
                                                            if (i21 == 19) {
                                                                z12 = (zzenVar6.zzk() & 128) != 0;
                                                                i21 = 19;
                                                            } else {
                                                                z12 = false;
                                                            }
                                                            iZza2 = zzq.zza(iZzo3);
                                                            i65 = true != z12 ? 2 : 1;
                                                            iZzb2 = zzq.zzb(iZzo4);
                                                        } else {
                                                            zzee.zze(str3, "Unsupported color type: ".concat(zzafj.zzf(iZze16)));
                                                        }
                                                    }
                                                }
                                                listZzp = list3;
                                                bArrCopyOfRange = bArr;
                                                list3 = listZzp;
                                                fZzn = f10;
                                                str14 = str5;
                                            }
                                            str4 = str7;
                                            i22 = iZzo;
                                            i23 = iZzo2;
                                            i24 = iZze12;
                                            zzafnVar3 = zzafnVar;
                                            str5 = str14;
                                            f10 = fZzn;
                                            listZzp = list3;
                                            list3 = listZzp;
                                            fZzn = f10;
                                            str14 = str5;
                                        }
                                        bArrCopyOfRange = bArr;
                                        fZzn = f10;
                                        str14 = str5;
                                    }
                                    iZzc4 += i21;
                                    i63 = i63;
                                    iZze12 = i24;
                                    i64 = i16;
                                    i12 = i12;
                                    zzafnVar = zzafnVar3;
                                    iZzo2 = i23;
                                    iZzo = i22;
                                }
                                String str15 = str8;
                                list = list2;
                                str4 = str15;
                                i22 = iZzo;
                                i23 = iZzo2;
                                i24 = iZze12;
                                zzafnVar3 = zzafnVar;
                                bArr = bArrCopyOfRange;
                                str14 = str6;
                                list3 = list;
                                bArrCopyOfRange = bArr;
                                iZzc4 += i21;
                                i63 = i63;
                                iZze12 = i24;
                                i64 = i16;
                                i12 = i12;
                                zzafnVar = zzafnVar3;
                                iZzo2 = i23;
                                iZzo = i22;
                            }
                            byte[] bArr3 = bArrCopyOfRange;
                            i17 = i63;
                            if (str4 == null) {
                                i18 = i62;
                                zzafnVar2 = zzafnVar;
                            } else {
                                zzad zzadVar = new zzad();
                                zzadVar.zzG(i15);
                                zzadVar.zzS(str4);
                                zzadVar.zzx(str14);
                                zzadVar.zzX(iZzo);
                                zzadVar.zzF(iZzo2);
                                zzadVar.zzP(fZzn);
                                i18 = i62;
                                zzadVar.zzR(i18);
                                zzadVar.zzQ(bArr3);
                                zzadVar.zzV(i16);
                                zzadVar.zzI(list3);
                                zzadVar.zzB(zzxVar2);
                                int i67 = iZza2;
                                if (i67 == -1) {
                                    i20 = i65;
                                    i19 = iZzb2;
                                    if (i20 != -1 || i19 != -1 || byteBufferZzl != null) {
                                    }
                                    if (zzaflVarZzk != null) {
                                        zzadVar.zzv(zzfsr.zzc(zzaflVarZzk.zzc));
                                        zzadVar.zzO(zzfsr.zzc(zzaflVarZzk.zzd));
                                    }
                                    zzafnVar2 = zzafnVar;
                                    zzafnVar2.zzb = zzadVar.zzY();
                                } else {
                                    i19 = iZzb2;
                                    i20 = i65;
                                }
                                zzadVar.zzy(new zzq(i67, i20, i19, byteBufferZzl != null ? byteBufferZzl.array() : null));
                                if (zzaflVarZzk != null) {
                                    zzadVar.zzv(zzfsr.zzc(zzaflVarZzk.zzc));
                                    zzadVar.zzO(zzfsr.zzc(zzaflVarZzk.zzd));
                                }
                                zzafnVar2 = zzafnVar;
                                zzafnVar2.zzb = zzadVar.zzY();
                            }
                        } else if (iZze12 == 1836069985 || iZze12 == 1701733217 || iZze12 == 1633889587 || iZze12 == 1700998451 || iZze12 == 1633889588 || iZze12 == 1835823201 || iZze12 == 1685353315 || iZze12 == 1685353317 || iZze12 == 1685353320 || iZze12 == 1685353324 || iZze12 == 1685353336 || iZze12 == 1935764850 || iZze12 == 1935767394 || iZze12 == 1819304813 || iZze12 == 1936684916 || iZze12 == 1953984371 || iZze12 == 778924082 || iZze12 == 778924083 || iZze12 == 1835557169 || iZze12 == 1835560241 || iZze12 == 1634492771 || iZze12 == 1634492791 || iZze12 == 1970037111 || iZze12 == 1332770163 || iZze12 == 1716281667) {
                            zzafn zzafnVar6 = zzafnVar4;
                            i13 = i53;
                            str2 = str13;
                            arrayList2 = arrayList4;
                            zzafhVar3 = zzafhVar4;
                            i15 = i59;
                            pair = pairZzi;
                            str3 = str12;
                            i14 = i58;
                            zzafqVar = zzafqVar2;
                            zzm(zzenVar6, iZze12, iZzc3, iZze11, i59, str13, z11, zzxVar, zzafnVar6, i61);
                            i12 = iZze11;
                            i17 = iZzc3;
                            i18 = i62;
                            zzafnVar2 = zzafnVar6;
                        } else {
                            if (iZze12 == 1414810956 || iZze12 == 1954034535 || iZze12 == 2004251764 || iZze12 == 1937010800 || iZze12 == 1664495672) {
                                zzenVar6.zzF(iZzc3 + 16);
                                long j21 = Long.MAX_VALUE;
                                if (iZze12 == 1414810956) {
                                    str9 = "application/ttml+xml";
                                } else {
                                    if (iZze12 == 1954034535) {
                                        int i68 = iZze11 - 16;
                                        byte[] bArr4 = new byte[i68];
                                        zzenVar6.zzB(bArr4, 0, i68);
                                        zzfqkVarZzp = zzfqk.zzp(bArr4);
                                        str10 = "application/x-quicktime-tx3g";
                                    } else if (iZze12 == 2004251764) {
                                        str9 = "application/x-mp4-vtt";
                                    } else if (iZze12 == 1937010800) {
                                        str10 = "application/ttml+xml";
                                        zzfqkVarZzp = null;
                                        j21 = 0;
                                    } else {
                                        zzafnVar4.zzd = 1;
                                        str9 = "application/x-mp4-cea-608";
                                    }
                                    j11 = j21;
                                    zzad zzadVar2 = new zzad();
                                    zzadVar2.zzG(i59);
                                    zzadVar2.zzS(str10);
                                    zzadVar2.zzK(str13);
                                    zzadVar2.zzW(j11);
                                    zzadVar2.zzI(zzfqkVarZzp);
                                    zzafnVar4.zzb = zzadVar2.zzY();
                                }
                                j11 = Long.MAX_VALUE;
                                str10 = str9;
                                zzfqkVarZzp = null;
                                zzad zzadVar3 = new zzad();
                                zzadVar3.zzG(i59);
                                zzadVar3.zzS(str10);
                                zzadVar3.zzK(str13);
                                zzadVar3.zzW(j11);
                                zzadVar3.zzI(zzfqkVarZzp);
                                zzafnVar4.zzb = zzadVar3.zzY();
                            } else {
                                if (iZze12 == 1835365492) {
                                    zzn(zzenVar6, 1835365492, iZzc3, i59, zzafnVar4);
                                } else if (iZze12 == 1667329389) {
                                    zzad zzadVar4 = new zzad();
                                    zzadVar4.zzG(i59);
                                    zzadVar4.zzS("application/x-camera-motion");
                                    zzafnVar4.zzb = zzadVar4.zzY();
                                }
                                iZze11 = iZze11;
                                iZzc3 = iZzc3;
                            }
                            zzafnVar2 = zzafnVar4;
                            pair = pairZzi;
                            arrayList2 = arrayList4;
                            i13 = i53;
                            zzafhVar3 = zzafhVar4;
                            i14 = i58;
                            i18 = i62;
                            i12 = iZze11;
                            str3 = str12;
                            str2 = str13;
                            i15 = i59;
                            zzafqVar = zzafqVar2;
                            i17 = iZzc3;
                        }
                        zzenVar6.zzF(i17 + i12);
                        i61++;
                        zzxVar = zzxVar;
                        i60 = i18;
                        zzafnVar4 = zzafnVar2;
                        str12 = str3;
                        i59 = i15;
                        zzafqVar2 = zzafqVar;
                        iZze10 = iZze10;
                        str13 = str2;
                        i58 = i14;
                        i53 = i13;
                        arrayList4 = arrayList2;
                        zzafhVar4 = zzafhVar3;
                        pairZzi = pair;
                    }
                    zzafn zzafnVar7 = zzafnVar4;
                    Pair pair2 = pairZzi;
                    arrayList = arrayList4;
                    i11 = i53;
                    int i69 = i58;
                    str = str12;
                    zzafq zzafqVar3 = zzafqVar2;
                    i54 = -1;
                    zzafhVar2 = zzafhVar4;
                    zzafh zzafhVarZza5 = zzafhVar2.zza(1701082227);
                    if (zzafhVarZza5 == null || (pairZzh = zzh(zzafhVarZza5)) == null) {
                        jArr = null;
                        jArr2 = null;
                    } else {
                        long[] jArr12 = (long[]) pairZzh.first;
                        jArr2 = (long[]) pairZzh.second;
                        jArr = jArr12;
                    }
                    if (zzafnVar7.zzb != null) {
                        zzaggVar = new zzagg(zzafqVar3.zza, i69, ((Long) pair2.first).longValue(), jZzs2, jZzw2, zzafnVar7.zzb, zzafnVar7.zzd, zzafnVar7.zza, zzafnVar7.zzc, jArr, jArr2);
                    }
                    zzaggVar2 = (zzagg) zzfnjVar.apply(zzaggVar);
                    if (zzaggVar2 != null) {
                        zzafh zzafhVarZza6 = zzafhVar2.zza(1835297121);
                        zzafhVarZza6.getClass();
                        zzafh zzafhVarZza7 = zzafhVarZza6.zza(1835626086);
                        zzafhVarZza7.getClass();
                        zzafhVarZza = zzafhVarZza7.zza(1937007212);
                        zzafhVarZza.getClass();
                        zzafiVarZzb = zzafhVarZza.zzb(1937011578);
                        if (zzafiVarZzb != null) {
                            zzafpVar = new zzafo(zzafiVarZzb, zzaggVar2.zzf);
                        } else {
                            zzafiVarZzb2 = zzafhVarZza.zzb(1937013298);
                            if (zzafiVarZzb2 != null) {
                                throw zzbu.zza("Track has no sample table size information", null);
                            }
                            zzafpVar = new zzafp(zzafiVarZzb2);
                        }
                        iZzb = zzafpVar.zzb();
                        if (iZzb == 0) {
                            zzagjVar = new zzagj(zzaggVar2, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                        } else {
                            zzafiVarZzb3 = zzafhVarZza.zzb(1937007471);
                            if (zzafiVarZzb3 == null) {
                                zzafiVarZzb3 = zzafhVarZza.zzb(1668232756);
                                zzafiVarZzb3.getClass();
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            zzen zzenVar7 = zzafiVarZzb3.zza;
                            zzafi zzafiVarZzb11 = zzafhVarZza.zzb(1937011555);
                            zzafiVarZzb11.getClass();
                            zzen zzenVar8 = zzafiVarZzb11.zza;
                            zzafi zzafiVarZzb12 = zzafhVarZza.zzb(1937011827);
                            zzafiVarZzb12.getClass();
                            zzenVar = zzafiVarZzb12.zza;
                            zzafiVarZzb4 = zzafhVarZza.zzb(1937011571);
                            if (zzafiVarZzb4 != null) {
                                zzenVar2 = zzafiVarZzb4.zza;
                            } else {
                                zzenVar2 = null;
                            }
                            zzafiVarZzb5 = zzafhVarZza.zzb(1668576371);
                            if (zzafiVarZzb5 != null) {
                                zzenVar3 = zzafiVarZzb5.zza;
                            } else {
                                zzenVar3 = null;
                            }
                            zzafkVar = new zzafk(zzenVar8, zzenVar7, z13);
                            zzenVar.zzF(12);
                            iZzn = zzenVar.zzn() + i54;
                            iZzn2 = zzenVar.zzn();
                            iZzn3 = zzenVar.zzn();
                            if (zzenVar3 != null) {
                                zzenVar3.zzF(12);
                                iZzn4 = zzenVar3.zzn();
                            } else {
                                iZzn4 = 0;
                            }
                            if (zzenVar2 != null) {
                                zzenVar2.zzF(12);
                                iZzn5 = zzenVar2.zzn();
                                if (iZzn5 > 0) {
                                    iZzn6 = zzenVar2.zzn() - 1;
                                } else {
                                    zzenVar2 = null;
                                }
                                iZza = zzafpVar.zza();
                                String str16 = zzaggVar2.zzf.zzm;
                                if (iZza != i54 || ((!"audio/raw".equals(str16) && !"audio/g711-mlaw".equals(str16) && !"audio/g711-alaw".equals(str16)) || iZzn != 0)) {
                                    jArrCopyOf = new long[iZzb];
                                    iArrCopyOf = new int[iZzb];
                                    jArrCopyOf2 = new long[iZzb];
                                    i25 = iZzn5;
                                    iArrCopyOf2 = new int[iZzb];
                                    i26 = 0;
                                    iZzn7 = 0;
                                    j12 = 0;
                                    j13 = 0;
                                    i27 = 0;
                                    i28 = 0;
                                    iZze = 0;
                                    i29 = iZzn2;
                                    i30 = iZzn4;
                                    i31 = iZzn3;
                                    while (true) {
                                        if (i28 < iZzb) {
                                            i29 = i29;
                                            break;
                                        }
                                        zZza = true;
                                        while (true) {
                                            if (i26 != 0) {
                                                i37 = i26;
                                                break;
                                            }
                                            zZza = zzafkVar.zza();
                                            if (zZza) {
                                                i37 = 0;
                                                break;
                                            }
                                            int i70 = i29;
                                            long j22 = zzafkVar.zzd;
                                            i26 = zzafkVar.zzc;
                                            j12 = j22;
                                            i29 = i70;
                                            i31 = i31;
                                            iZzb = iZzb;
                                        }
                                        if (!zZza) {
                                            zzee.zze(str, "Unexpected end of chunk data");
                                            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i28);
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i28);
                                            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i28);
                                            iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i28);
                                            iZzb = i28;
                                            break;
                                        }
                                        i38 = i30;
                                        if (zzenVar3 != null) {
                                            while (iZzn7 == 0) {
                                                if (i38 > 0) {
                                                    iZzn7 = 0;
                                                    break;
                                                }
                                                i38--;
                                                iZzn7 = zzenVar3.zzn();
                                                iZze = zzenVar3.zze();
                                            }
                                            iZzn7--;
                                        }
                                        int i71 = iZze;
                                        jArrCopyOf[i28] = j12;
                                        long[] jArr13 = jArrCopyOf;
                                        iZzc = zzafpVar.zzc();
                                        iArrCopyOf[i28] = iZzc;
                                        if (iZzc > i27) {
                                            i27 = iZzc;
                                        }
                                        zzafk zzafkVar2 = zzafkVar;
                                        i30 = i38;
                                        jArrCopyOf2[i28] = j13 + ((long) i71);
                                        if (zzenVar2 == null) {
                                            i39 = 1;
                                        } else {
                                            i39 = 0;
                                        }
                                        iArrCopyOf2[i28] = i39;
                                        if (i28 == iZzn6) {
                                            iArrCopyOf2[i28] = 1;
                                            i25--;
                                            if (i25 > 0) {
                                                zzenVar2.getClass();
                                                iZzn6 = zzenVar2.zzn() - 1;
                                            }
                                        }
                                        int[] iArr9 = iArrCopyOf2;
                                        j13 += (long) i31;
                                        iZzn8 = i29 - 1;
                                        if (iZzn8 == 0) {
                                            if (iZzn > 0) {
                                                iZzn8 = zzenVar.zzn();
                                                iZze2 = zzenVar.zze();
                                                iZzn--;
                                            } else {
                                                iZze2 = i31;
                                                i29 = 0;
                                            }
                                            j12 += (long) iArrCopyOf[i28];
                                            i28++;
                                            zzafpVar = zzafpVar;
                                            iZze = i71;
                                            i31 = iZze2;
                                            iArrCopyOf2 = iArr9;
                                            zzafkVar = zzafkVar2;
                                            i26 = i37 - 1;
                                            jArrCopyOf = jArr13;
                                            iZzb = iZzb;
                                        } else {
                                            iZze2 = i31;
                                        }
                                        i29 = iZzn8;
                                        j12 += (long) iArrCopyOf[i28];
                                        i28++;
                                        zzafpVar = zzafpVar;
                                        iZze = i71;
                                        i31 = iZze2;
                                        iArrCopyOf2 = iArr9;
                                        zzafkVar = zzafkVar2;
                                        i26 = i37 - 1;
                                        jArrCopyOf = jArr13;
                                        iZzb = iZzb;
                                    }
                                    long j23 = j13 + ((long) iZze);
                                    if (zzenVar3 != null) {
                                        z14 = true;
                                        break;
                                    }
                                    i36 = i30;
                                    while (true) {
                                        if (i36 > 0) {
                                            z14 = true;
                                            break;
                                        }
                                        if (zzenVar3.zzn() != 0) {
                                            z14 = false;
                                            break;
                                        }
                                        zzenVar3.zze();
                                        i36--;
                                    }
                                    if (i25 != 0) {
                                        i32 = i29;
                                        z15 = z14;
                                        i33 = i25;
                                        i34 = i26;
                                        zzaggVar2 = zzaggVar2;
                                        StringBuilder sbJ = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                        sbJ.append(i32);
                                        sbJ.append(", remainingSamplesInChunk ");
                                        sbJ.append(i34);
                                        sbJ.append(", remainingTimestampDeltaChanges ");
                                        sbJ.append(iZzn);
                                        sbJ.append(", remainingSamplesAtTimestampOffset ");
                                        sbJ.append(iZzn7);
                                        if (true != z15) {
                                            str11 = ", ctts invalid";
                                        } else {
                                            str11 = "";
                                        }
                                        sbJ.append(str11);
                                        zzee.zze(str, sbJ.toString());
                                    } else if (i29 == 0) {
                                        if (i26 != 0) {
                                            if (iZzn == 0) {
                                                if (iZzn7 == 0) {
                                                    z15 = z14;
                                                    i33 = 0;
                                                    i34 = 0;
                                                    iZzn = 0;
                                                } else if (z14) {
                                                    jArrCopyOf = jArrCopyOf;
                                                    zzaggVar2 = zzaggVar2;
                                                } else {
                                                    i33 = 0;
                                                    i34 = 0;
                                                    iZzn = 0;
                                                    z15 = false;
                                                    iZzn7 = 0;
                                                }
                                                i32 = 0;
                                                zzaggVar2 = zzaggVar2;
                                                StringBuilder sbJ2 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                                sbJ2.append(i32);
                                                sbJ2.append(", remainingSamplesInChunk ");
                                                sbJ2.append(i34);
                                                sbJ2.append(", remainingTimestampDeltaChanges ");
                                                sbJ2.append(iZzn);
                                                sbJ2.append(", remainingSamplesAtTimestampOffset ");
                                                sbJ2.append(iZzn7);
                                                if (true != z15) {
                                                    str11 = ", ctts invalid";
                                                } else {
                                                    str11 = "";
                                                }
                                                sbJ2.append(str11);
                                                zzee.zze(str, sbJ2.toString());
                                            } else {
                                                i26 = 0;
                                            }
                                        }
                                        i25 = 0;
                                        i32 = 0;
                                        z15 = z14;
                                        i33 = i25;
                                        i34 = i26;
                                        zzaggVar2 = zzaggVar2;
                                        StringBuilder sbJ3 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                        sbJ3.append(i32);
                                        sbJ3.append(", remainingSamplesInChunk ");
                                        sbJ3.append(i34);
                                        sbJ3.append(", remainingTimestampDeltaChanges ");
                                        sbJ3.append(iZzn);
                                        sbJ3.append(", remainingSamplesAtTimestampOffset ");
                                        sbJ3.append(iZzn7);
                                        if (true != z15) {
                                            str11 = ", ctts invalid";
                                        } else {
                                            str11 = "";
                                        }
                                        sbJ3.append(str11);
                                        zzee.zze(str, sbJ3.toString());
                                    } else {
                                        i25 = 0;
                                        i32 = i29;
                                        z15 = z14;
                                        i33 = i25;
                                        i34 = i26;
                                        zzaggVar2 = zzaggVar2;
                                        StringBuilder sbJ4 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                        sbJ4.append(i32);
                                        sbJ4.append(", remainingSamplesInChunk ");
                                        sbJ4.append(i34);
                                        sbJ4.append(", remainingTimestampDeltaChanges ");
                                        sbJ4.append(iZzn);
                                        sbJ4.append(", remainingSamplesAtTimestampOffset ");
                                        sbJ4.append(iZzn7);
                                        if (true != z15) {
                                            str11 = ", ctts invalid";
                                        } else {
                                            str11 = "";
                                        }
                                        sbJ4.append(str11);
                                        zzee.zze(str, sbJ4.toString());
                                    }
                                    jArr3 = jArrCopyOf2;
                                    j14 = j23;
                                    iZzb = iZzb;
                                    iArr = iArrCopyOf2;
                                    iArr2 = iArrCopyOf;
                                    jArr4 = jArrCopyOf;
                                    i35 = i27;
                                } else if (iZzn4 == 0 && iZzn5 == 0) {
                                    int i72 = zzafkVar.zza;
                                    long[] jArr14 = new long[i72];
                                    int[] iArr10 = new int[i72];
                                    while (zzafkVar.zza()) {
                                        int i73 = zzafkVar.zzb;
                                        jArr14[i73] = zzafkVar.zzd;
                                        iArr10[i73] = zzafkVar.zzc;
                                    }
                                    long j24 = iZzn3;
                                    int i74 = 8192 / iZza;
                                    int iZze17 = 0;
                                    for (int i75 = 0; i75 < i72; i75++) {
                                        iZze17 += zzew.zze(iArr10[i75], i74);
                                    }
                                    long[] jArr15 = new long[iZze17];
                                    int[] iArr11 = new int[iZze17];
                                    long[] jArr16 = new long[iZze17];
                                    int[] iArr12 = new int[iZze17];
                                    int i76 = 0;
                                    int i77 = 0;
                                    int iMax = 0;
                                    int i78 = 0;
                                    while (i76 < i72) {
                                        int i79 = iArr10[i76];
                                        long j25 = jArr14[i76];
                                        int i80 = i72;
                                        int i81 = i79;
                                        while (i81 > 0) {
                                            int iMin = Math.min(i74, i81);
                                            jArr15[i78] = j25;
                                            long[] jArr17 = jArr14;
                                            int i82 = iZza * iMin;
                                            iArr11[i78] = i82;
                                            iMax = Math.max(iMax, i82);
                                            jArr16[i78] = ((long) i77) * j24;
                                            iArr12[i78] = 1;
                                            j25 += (long) iArr11[i78];
                                            i77 += iMin;
                                            i81 -= iMin;
                                            i78++;
                                            jArr14 = jArr17;
                                            iArr10 = iArr10;
                                        }
                                        i76++;
                                        i72 = i80;
                                    }
                                    j14 = j24 * ((long) i77);
                                    iArr = iArr12;
                                    jArr3 = jArr16;
                                    i35 = iMax;
                                    iArr2 = iArr11;
                                    jArr4 = jArr15;
                                } else {
                                    iZzn = 0;
                                    jArrCopyOf = new long[iZzb];
                                    iArrCopyOf = new int[iZzb];
                                    jArrCopyOf2 = new long[iZzb];
                                    i25 = iZzn5;
                                    iArrCopyOf2 = new int[iZzb];
                                    i26 = 0;
                                    iZzn7 = 0;
                                    j12 = 0;
                                    j13 = 0;
                                    i27 = 0;
                                    i28 = 0;
                                    iZze = 0;
                                    i29 = iZzn2;
                                    i30 = iZzn4;
                                    i31 = iZzn3;
                                    while (true) {
                                        if (i28 < iZzb) {
                                            i29 = i29;
                                            break;
                                        }
                                        zZza = true;
                                        while (true) {
                                            if (i26 != 0) {
                                                i37 = i26;
                                                break;
                                            }
                                            zZza = zzafkVar.zza();
                                            if (zZza) {
                                                i37 = 0;
                                                break;
                                            }
                                            int i710 = i29;
                                            long j26 = zzafkVar.zzd;
                                            i26 = zzafkVar.zzc;
                                            j12 = j26;
                                            i29 = i710;
                                            i31 = i31;
                                            iZzb = iZzb;
                                        }
                                        if (!zZza) {
                                            zzee.zze(str, "Unexpected end of chunk data");
                                            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i28);
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i28);
                                            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i28);
                                            iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i28);
                                            iZzb = i28;
                                            break;
                                        }
                                        i38 = i30;
                                        if (zzenVar3 != null) {
                                            while (iZzn7 == 0) {
                                                if (i38 > 0) {
                                                    iZzn7 = 0;
                                                    break;
                                                }
                                                i38--;
                                                iZzn7 = zzenVar3.zzn();
                                                iZze = zzenVar3.zze();
                                            }
                                            iZzn7--;
                                        }
                                        int i711 = iZze;
                                        jArrCopyOf[i28] = j12;
                                        long[] jArr18 = jArrCopyOf;
                                        iZzc = zzafpVar.zzc();
                                        iArrCopyOf[i28] = iZzc;
                                        if (iZzc > i27) {
                                            i27 = iZzc;
                                        }
                                        zzafk zzafkVar3 = zzafkVar;
                                        i30 = i38;
                                        jArrCopyOf2[i28] = j13 + ((long) i711);
                                        if (zzenVar2 == null) {
                                            i39 = 1;
                                        } else {
                                            i39 = 0;
                                        }
                                        iArrCopyOf2[i28] = i39;
                                        if (i28 == iZzn6) {
                                            iArrCopyOf2[i28] = 1;
                                            i25--;
                                            if (i25 > 0) {
                                                zzenVar2.getClass();
                                                iZzn6 = zzenVar2.zzn() - 1;
                                            }
                                        }
                                        int[] iArr13 = iArrCopyOf2;
                                        j13 += (long) i31;
                                        iZzn8 = i29 - 1;
                                        if (iZzn8 == 0) {
                                            if (iZzn > 0) {
                                                iZzn8 = zzenVar.zzn();
                                                iZze2 = zzenVar.zze();
                                                iZzn--;
                                            } else {
                                                iZze2 = i31;
                                                i29 = 0;
                                            }
                                            j12 += (long) iArrCopyOf[i28];
                                            i28++;
                                            zzafpVar = zzafpVar;
                                            iZze = i711;
                                            i31 = iZze2;
                                            iArrCopyOf2 = iArr13;
                                            zzafkVar = zzafkVar3;
                                            i26 = i37 - 1;
                                            jArrCopyOf = jArr18;
                                            iZzb = iZzb;
                                        } else {
                                            iZze2 = i31;
                                        }
                                        i29 = iZzn8;
                                        j12 += (long) iArrCopyOf[i28];
                                        i28++;
                                        zzafpVar = zzafpVar;
                                        iZze = i711;
                                        i31 = iZze2;
                                        iArrCopyOf2 = iArr13;
                                        zzafkVar = zzafkVar3;
                                        i26 = i37 - 1;
                                        jArrCopyOf = jArr18;
                                        iZzb = iZzb;
                                    }
                                    long j27 = j13 + ((long) iZze);
                                    if (zzenVar3 != null) {
                                        z14 = true;
                                        break;
                                    }
                                    i36 = i30;
                                    while (true) {
                                        if (i36 > 0) {
                                            z14 = true;
                                            break;
                                        }
                                        if (zzenVar3.zzn() != 0) {
                                            z14 = false;
                                            break;
                                        }
                                        zzenVar3.zze();
                                        i36--;
                                    }
                                    if (i25 != 0) {
                                        i32 = i29;
                                        z15 = z14;
                                        i33 = i25;
                                        i34 = i26;
                                        zzaggVar2 = zzaggVar2;
                                        StringBuilder sbJ5 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                        sbJ5.append(i32);
                                        sbJ5.append(", remainingSamplesInChunk ");
                                        sbJ5.append(i34);
                                        sbJ5.append(", remainingTimestampDeltaChanges ");
                                        sbJ5.append(iZzn);
                                        sbJ5.append(", remainingSamplesAtTimestampOffset ");
                                        sbJ5.append(iZzn7);
                                        if (true != z15) {
                                            str11 = ", ctts invalid";
                                        } else {
                                            str11 = "";
                                        }
                                        sbJ5.append(str11);
                                        zzee.zze(str, sbJ5.toString());
                                    } else if (i29 == 0) {
                                        if (i26 != 0) {
                                            if (iZzn == 0) {
                                                if (iZzn7 == 0) {
                                                    z15 = z14;
                                                    i33 = 0;
                                                    i34 = 0;
                                                    iZzn = 0;
                                                } else if (z14) {
                                                    i33 = 0;
                                                    i34 = 0;
                                                    iZzn = 0;
                                                    z15 = false;
                                                    iZzn7 = 0;
                                                } else {
                                                    jArrCopyOf = jArrCopyOf;
                                                    zzaggVar2 = zzaggVar2;
                                                }
                                                i32 = 0;
                                                zzaggVar2 = zzaggVar2;
                                                StringBuilder sbJ6 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                                sbJ6.append(i32);
                                                sbJ6.append(", remainingSamplesInChunk ");
                                                sbJ6.append(i34);
                                                sbJ6.append(", remainingTimestampDeltaChanges ");
                                                sbJ6.append(iZzn);
                                                sbJ6.append(", remainingSamplesAtTimestampOffset ");
                                                sbJ6.append(iZzn7);
                                                if (true != z15) {
                                                    str11 = ", ctts invalid";
                                                } else {
                                                    str11 = "";
                                                }
                                                sbJ6.append(str11);
                                                zzee.zze(str, sbJ6.toString());
                                            } else {
                                                i26 = 0;
                                            }
                                        }
                                        i25 = 0;
                                        i32 = 0;
                                        z15 = z14;
                                        i33 = i25;
                                        i34 = i26;
                                        zzaggVar2 = zzaggVar2;
                                        StringBuilder sbJ7 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                        sbJ7.append(i32);
                                        sbJ7.append(", remainingSamplesInChunk ");
                                        sbJ7.append(i34);
                                        sbJ7.append(", remainingTimestampDeltaChanges ");
                                        sbJ7.append(iZzn);
                                        sbJ7.append(", remainingSamplesAtTimestampOffset ");
                                        sbJ7.append(iZzn7);
                                        if (true != z15) {
                                            str11 = ", ctts invalid";
                                        } else {
                                            str11 = "";
                                        }
                                        sbJ7.append(str11);
                                        zzee.zze(str, sbJ7.toString());
                                    } else {
                                        i25 = 0;
                                        i32 = i29;
                                        z15 = z14;
                                        i33 = i25;
                                        i34 = i26;
                                        zzaggVar2 = zzaggVar2;
                                        StringBuilder sbJ8 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                        sbJ8.append(i32);
                                        sbJ8.append(", remainingSamplesInChunk ");
                                        sbJ8.append(i34);
                                        sbJ8.append(", remainingTimestampDeltaChanges ");
                                        sbJ8.append(iZzn);
                                        sbJ8.append(", remainingSamplesAtTimestampOffset ");
                                        sbJ8.append(iZzn7);
                                        if (true != z15) {
                                            str11 = ", ctts invalid";
                                        } else {
                                            str11 = "";
                                        }
                                        sbJ8.append(str11);
                                        zzee.zze(str, sbJ8.toString());
                                    }
                                    jArr3 = jArrCopyOf2;
                                    j14 = j27;
                                    iZzb = iZzb;
                                    iArr = iArrCopyOf2;
                                    iArr2 = iArrCopyOf;
                                    jArr4 = jArrCopyOf;
                                    i35 = i27;
                                }
                                jZzw = zzew.zzw(j14, 1000000L, zzaggVar2.zzc);
                                jArr5 = zzaggVar2.zzh;
                                if (jArr5 == null) {
                                    zzew.zzS(jArr3, 1000000L, zzaggVar2.zzc);
                                    zzagjVar = new zzagj(zzaggVar2, jArr4, iArr2, i35, jArr3, iArr, jZzw);
                                } else if (jArr5.length == 1 || zzaggVar2.zzb != 1 || jArr3.length < 2) {
                                    jArr6 = zzaggVar2.zzh;
                                    length = jArr6.length;
                                    if (length != 1) {
                                        if (zzaggVar2.zzb == 1) {
                                            z16 = true;
                                        } else {
                                            z16 = false;
                                        }
                                        iArr3 = new int[length];
                                        iArr4 = new int[length];
                                        jArr7 = zzaggVar2.zzi;
                                        jArr7.getClass();
                                        i40 = 0;
                                        i41 = 0;
                                        z17 = false;
                                        i42 = 0;
                                        while (true) {
                                            jArr8 = zzaggVar2.zzh;
                                            if (i40 < jArr8.length) {
                                                break;
                                            }
                                            long[] jArr19 = jArr4;
                                            int[] iArr14 = iArr2;
                                            j17 = jArr7[i40];
                                            if (j17 != -1) {
                                                boolean z22 = z17;
                                                i48 = i42;
                                                long jZzw3 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                                i49 = 1;
                                                iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                                iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw3, z16, false);
                                                while (true) {
                                                    i50 = iArr3[i40];
                                                    i51 = iArr4[i40];
                                                    if (i50 >= i51 || (i49 & iArr[i50]) != 0) {
                                                        break;
                                                    }
                                                    iArr3[i40] = i50 + 1;
                                                    i49 = 1;
                                                }
                                                int i83 = (i51 - i50) + i41;
                                                if (i48 != i50) {
                                                    z20 = true;
                                                } else {
                                                    z20 = false;
                                                }
                                                i42 = i51;
                                                i41 = i83;
                                                z17 = z22 | z20;
                                            }
                                            i40++;
                                            jArr4 = jArr19;
                                            jArr7 = jArr7;
                                            iArr2 = iArr14;
                                        }
                                        boolean z23 = z17;
                                        jArr9 = jArr4;
                                        iArr5 = iArr2;
                                        if (i41 != iZzb) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                        z19 = z23 | z18;
                                        if (z19) {
                                            jArr10 = new long[i41];
                                        } else {
                                            jArr10 = jArr9;
                                        }
                                        if (z19) {
                                            iArr6 = new int[i41];
                                        } else {
                                            iArr6 = iArr5;
                                        }
                                        if (true == z19) {
                                            i35 = 0;
                                        }
                                        if (z19) {
                                            iArr7 = new int[i41];
                                        } else {
                                            iArr7 = iArr;
                                        }
                                        jArr11 = new long[i41];
                                        i43 = 0;
                                        j15 = 0;
                                        i44 = 0;
                                        i45 = i35;
                                        while (i43 < zzaggVar2.zzh.length) {
                                            j16 = zzaggVar2.zzi[i43];
                                            i46 = iArr3[i43];
                                            int[] iArr15 = iArr3;
                                            i47 = iArr4[i43];
                                            int[] iArr16 = iArr4;
                                            if (z19) {
                                                int i84 = i47 - i46;
                                                System.arraycopy(jArr9, i46, jArr10, i44, i84);
                                                iArr8 = iArr5;
                                                System.arraycopy(iArr8, i46, iArr6, i44, i84);
                                                System.arraycopy(iArr, i46, iArr7, i44, i84);
                                            } else {
                                                iArr8 = iArr5;
                                            }
                                            int i85 = i45;
                                            while (i46 < i47) {
                                                int i86 = i47;
                                                long[] jArr20 = jArr10;
                                                long[] jArr21 = jArr3;
                                                int[] iArr17 = iArr;
                                                long j28 = j15;
                                                jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                                if (!z19 && iArr6[i44] > i85) {
                                                    i85 = iArr8[i46];
                                                }
                                                i44++;
                                                i46++;
                                                jArr10 = jArr20;
                                                j15 = j28;
                                                jArr3 = jArr21;
                                                iArr = iArr17;
                                                i47 = i86;
                                            }
                                            j15 += zzaggVar2.zzh[i43];
                                            i43++;
                                            iArr3 = iArr15;
                                            iArr5 = iArr8;
                                            i45 = i85;
                                            iArr4 = iArr16;
                                        }
                                        zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                    } else if (jArr6[0] == 0) {
                                        long[] jArr22 = zzaggVar2.zzi;
                                        jArr22.getClass();
                                        j18 = jArr22[0];
                                        for (i52 = 0; i52 < jArr3.length; i52++) {
                                            jArr3[i52] = zzew.zzw(jArr3[i52] - j18, 1000000L, zzaggVar2.zzc);
                                        }
                                        zzagjVar = new zzagj(zzaggVar2, jArr4, iArr2, i35, jArr3, iArr, zzew.zzw(j14 - j18, 1000000L, zzaggVar2.zzc));
                                    } else {
                                        length = 1;
                                        if (zzaggVar2.zzb == 1) {
                                            z16 = true;
                                        } else {
                                            z16 = false;
                                        }
                                        iArr3 = new int[length];
                                        iArr4 = new int[length];
                                        jArr7 = zzaggVar2.zzi;
                                        jArr7.getClass();
                                        i40 = 0;
                                        i41 = 0;
                                        z17 = false;
                                        i42 = 0;
                                        while (true) {
                                            jArr8 = zzaggVar2.zzh;
                                            if (i40 < jArr8.length) {
                                                break;
                                                break;
                                            }
                                            long[] jArr110 = jArr4;
                                            int[] iArr18 = iArr2;
                                            j17 = jArr7[i40];
                                            if (j17 != -1) {
                                                boolean z24 = z17;
                                                i48 = i42;
                                                long jZzw4 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                                i49 = 1;
                                                iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                                iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw4, z16, false);
                                                while (true) {
                                                    i50 = iArr3[i40];
                                                    i51 = iArr4[i40];
                                                    if (i50 >= i51) {
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr3[i40] = i50 + 1;
                                                    i49 = 1;
                                                }
                                                int i87 = (i51 - i50) + i41;
                                                if (i48 != i50) {
                                                    z20 = true;
                                                } else {
                                                    z20 = false;
                                                }
                                                i42 = i51;
                                                i41 = i87;
                                                z17 = z24 | z20;
                                            }
                                            i40++;
                                            jArr4 = jArr110;
                                            jArr7 = jArr7;
                                            iArr2 = iArr18;
                                        }
                                        boolean z25 = z17;
                                        jArr9 = jArr4;
                                        iArr5 = iArr2;
                                        if (i41 != iZzb) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                        z19 = z25 | z18;
                                        if (z19) {
                                            jArr10 = new long[i41];
                                        } else {
                                            jArr10 = jArr9;
                                        }
                                        if (z19) {
                                            iArr6 = new int[i41];
                                        } else {
                                            iArr6 = iArr5;
                                        }
                                        if (true == z19) {
                                            i35 = 0;
                                        }
                                        if (z19) {
                                            iArr7 = new int[i41];
                                        } else {
                                            iArr7 = iArr;
                                        }
                                        jArr11 = new long[i41];
                                        i43 = 0;
                                        j15 = 0;
                                        i44 = 0;
                                        i45 = i35;
                                        while (i43 < zzaggVar2.zzh.length) {
                                            j16 = zzaggVar2.zzi[i43];
                                            i46 = iArr3[i43];
                                            int[] iArr19 = iArr3;
                                            i47 = iArr4[i43];
                                            int[] iArr110 = iArr4;
                                            if (z19) {
                                                int i88 = i47 - i46;
                                                System.arraycopy(jArr9, i46, jArr10, i44, i88);
                                                iArr8 = iArr5;
                                                System.arraycopy(iArr8, i46, iArr6, i44, i88);
                                                System.arraycopy(iArr, i46, iArr7, i44, i88);
                                            } else {
                                                iArr8 = iArr5;
                                            }
                                            int i89 = i45;
                                            while (i46 < i47) {
                                                int i810 = i47;
                                                long[] jArr23 = jArr10;
                                                long[] jArr24 = jArr3;
                                                int[] iArr111 = iArr;
                                                long j29 = j15;
                                                jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                                if (!z19) {
                                                }
                                                i44++;
                                                i46++;
                                                jArr10 = jArr23;
                                                j15 = j29;
                                                jArr3 = jArr24;
                                                iArr = iArr111;
                                                i47 = i810;
                                            }
                                            j15 += zzaggVar2.zzh[i43];
                                            i43++;
                                            iArr3 = iArr19;
                                            iArr5 = iArr8;
                                            i45 = i89;
                                            iArr4 = iArr110;
                                        }
                                        zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                    }
                                } else {
                                    long[] jArr25 = zzaggVar2.zzi;
                                    jArr25.getClass();
                                    long j30 = jArr25[0];
                                    long jZzw5 = j30 + zzew.zzw(jArr5[0], zzaggVar2.zzc, zzaggVar2.zzd);
                                    if (zzo(jArr3, j14, j30, jZzw5)) {
                                        long jZzw6 = zzew.zzw(j30 - jArr3[0], zzaggVar2.zzf.zzA, zzaggVar2.zzc);
                                        long jZzw7 = zzew.zzw(j14 - jZzw5, zzaggVar2.zzf.zzA, zzaggVar2.zzc);
                                        if (jZzw6 != 0) {
                                            j19 = jZzw6;
                                            if (j19 <= 2147483647L || jZzw7 > 2147483647L) {
                                                jArr6 = zzaggVar2.zzh;
                                                length = jArr6.length;
                                                if (length != 1) {
                                                    if (zzaggVar2.zzb == 1) {
                                                        z16 = true;
                                                    } else {
                                                        z16 = false;
                                                    }
                                                    iArr3 = new int[length];
                                                    iArr4 = new int[length];
                                                    jArr7 = zzaggVar2.zzi;
                                                    jArr7.getClass();
                                                    i40 = 0;
                                                    i41 = 0;
                                                    z17 = false;
                                                    i42 = 0;
                                                    while (true) {
                                                        jArr8 = zzaggVar2.zzh;
                                                        if (i40 < jArr8.length) {
                                                            break;
                                                            break;
                                                        }
                                                        long[] jArr111 = jArr4;
                                                        int[] iArr112 = iArr2;
                                                        j17 = jArr7[i40];
                                                        if (j17 != -1) {
                                                            boolean z26 = z17;
                                                            i48 = i42;
                                                            long jZzw8 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                                            i49 = 1;
                                                            iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                                            iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw8, z16, false);
                                                            while (true) {
                                                                i50 = iArr3[i40];
                                                                i51 = iArr4[i40];
                                                                if (i50 >= i51) {
                                                                    break;
                                                                    break;
                                                                }
                                                                break;
                                                                break;
                                                                iArr3[i40] = i50 + 1;
                                                                i49 = 1;
                                                            }
                                                            int i811 = (i51 - i50) + i41;
                                                            if (i48 != i50) {
                                                                z20 = true;
                                                            } else {
                                                                z20 = false;
                                                            }
                                                            i42 = i51;
                                                            i41 = i811;
                                                            z17 = z26 | z20;
                                                        }
                                                        i40++;
                                                        jArr4 = jArr111;
                                                        jArr7 = jArr7;
                                                        iArr2 = iArr112;
                                                    }
                                                    boolean z27 = z17;
                                                    jArr9 = jArr4;
                                                    iArr5 = iArr2;
                                                    if (i41 != iZzb) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    z19 = z27 | z18;
                                                    if (z19) {
                                                        jArr10 = new long[i41];
                                                    } else {
                                                        jArr10 = jArr9;
                                                    }
                                                    if (z19) {
                                                        iArr6 = new int[i41];
                                                    } else {
                                                        iArr6 = iArr5;
                                                    }
                                                    if (true == z19) {
                                                        i35 = 0;
                                                    }
                                                    if (z19) {
                                                        iArr7 = new int[i41];
                                                    } else {
                                                        iArr7 = iArr;
                                                    }
                                                    jArr11 = new long[i41];
                                                    i43 = 0;
                                                    j15 = 0;
                                                    i44 = 0;
                                                    i45 = i35;
                                                    while (i43 < zzaggVar2.zzh.length) {
                                                        j16 = zzaggVar2.zzi[i43];
                                                        i46 = iArr3[i43];
                                                        int[] iArr113 = iArr3;
                                                        i47 = iArr4[i43];
                                                        int[] iArr114 = iArr4;
                                                        if (z19) {
                                                            int i812 = i47 - i46;
                                                            System.arraycopy(jArr9, i46, jArr10, i44, i812);
                                                            iArr8 = iArr5;
                                                            System.arraycopy(iArr8, i46, iArr6, i44, i812);
                                                            System.arraycopy(iArr, i46, iArr7, i44, i812);
                                                        } else {
                                                            iArr8 = iArr5;
                                                        }
                                                        int i813 = i45;
                                                        while (i46 < i47) {
                                                            int i814 = i47;
                                                            long[] jArr26 = jArr10;
                                                            long[] jArr27 = jArr3;
                                                            int[] iArr115 = iArr;
                                                            long j210 = j15;
                                                            jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                                            if (!z19) {
                                                            }
                                                            i44++;
                                                            i46++;
                                                            jArr10 = jArr26;
                                                            j15 = j210;
                                                            jArr3 = jArr27;
                                                            iArr = iArr115;
                                                            i47 = i814;
                                                        }
                                                        j15 += zzaggVar2.zzh[i43];
                                                        i43++;
                                                        iArr3 = iArr113;
                                                        iArr5 = iArr8;
                                                        i45 = i813;
                                                        iArr4 = iArr114;
                                                    }
                                                    zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                                } else if (jArr6[0] == 0) {
                                                    long[] jArr28 = zzaggVar2.zzi;
                                                    jArr28.getClass();
                                                    j18 = jArr28[0];
                                                    while (i52 < jArr3.length) {
                                                        jArr3[i52] = zzew.zzw(jArr3[i52] - j18, 1000000L, zzaggVar2.zzc);
                                                    }
                                                    zzagjVar = new zzagj(zzaggVar2, jArr4, iArr2, i35, jArr3, iArr, zzew.zzw(j14 - j18, 1000000L, zzaggVar2.zzc));
                                                } else {
                                                    length = 1;
                                                    if (zzaggVar2.zzb == 1) {
                                                        z16 = true;
                                                    } else {
                                                        z16 = false;
                                                    }
                                                    iArr3 = new int[length];
                                                    iArr4 = new int[length];
                                                    jArr7 = zzaggVar2.zzi;
                                                    jArr7.getClass();
                                                    i40 = 0;
                                                    i41 = 0;
                                                    z17 = false;
                                                    i42 = 0;
                                                    while (true) {
                                                        jArr8 = zzaggVar2.zzh;
                                                        if (i40 < jArr8.length) {
                                                            break;
                                                            break;
                                                        }
                                                        long[] jArr112 = jArr4;
                                                        int[] iArr116 = iArr2;
                                                        j17 = jArr7[i40];
                                                        if (j17 != -1) {
                                                            boolean z28 = z17;
                                                            i48 = i42;
                                                            long jZzw9 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                                            i49 = 1;
                                                            iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                                            iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw9, z16, false);
                                                            while (true) {
                                                                i50 = iArr3[i40];
                                                                i51 = iArr4[i40];
                                                                if (i50 >= i51) {
                                                                    break;
                                                                    break;
                                                                }
                                                                break;
                                                                break;
                                                                iArr3[i40] = i50 + 1;
                                                                i49 = 1;
                                                            }
                                                            int i815 = (i51 - i50) + i41;
                                                            if (i48 != i50) {
                                                                z20 = true;
                                                            } else {
                                                                z20 = false;
                                                            }
                                                            i42 = i51;
                                                            i41 = i815;
                                                            z17 = z28 | z20;
                                                        }
                                                        i40++;
                                                        jArr4 = jArr112;
                                                        jArr7 = jArr7;
                                                        iArr2 = iArr116;
                                                    }
                                                    boolean z29 = z17;
                                                    jArr9 = jArr4;
                                                    iArr5 = iArr2;
                                                    if (i41 != iZzb) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    z19 = z29 | z18;
                                                    if (z19) {
                                                        jArr10 = new long[i41];
                                                    } else {
                                                        jArr10 = jArr9;
                                                    }
                                                    if (z19) {
                                                        iArr6 = new int[i41];
                                                    } else {
                                                        iArr6 = iArr5;
                                                    }
                                                    if (true == z19) {
                                                        i35 = 0;
                                                    }
                                                    if (z19) {
                                                        iArr7 = new int[i41];
                                                    } else {
                                                        iArr7 = iArr;
                                                    }
                                                    jArr11 = new long[i41];
                                                    i43 = 0;
                                                    j15 = 0;
                                                    i44 = 0;
                                                    i45 = i35;
                                                    while (i43 < zzaggVar2.zzh.length) {
                                                        j16 = zzaggVar2.zzi[i43];
                                                        i46 = iArr3[i43];
                                                        int[] iArr117 = iArr3;
                                                        i47 = iArr4[i43];
                                                        int[] iArr118 = iArr4;
                                                        if (z19) {
                                                            int i816 = i47 - i46;
                                                            System.arraycopy(jArr9, i46, jArr10, i44, i816);
                                                            iArr8 = iArr5;
                                                            System.arraycopy(iArr8, i46, iArr6, i44, i816);
                                                            System.arraycopy(iArr, i46, iArr7, i44, i816);
                                                        } else {
                                                            iArr8 = iArr5;
                                                        }
                                                        int i817 = i45;
                                                        while (i46 < i47) {
                                                            int i818 = i47;
                                                            long[] jArr29 = jArr10;
                                                            long[] jArr210 = jArr3;
                                                            int[] iArr119 = iArr;
                                                            long j211 = j15;
                                                            jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                                            if (!z19) {
                                                            }
                                                            i44++;
                                                            i46++;
                                                            jArr10 = jArr29;
                                                            j15 = j211;
                                                            jArr3 = jArr210;
                                                            iArr = iArr119;
                                                            i47 = i818;
                                                        }
                                                        j15 += zzaggVar2.zzh[i43];
                                                        i43++;
                                                        iArr3 = iArr117;
                                                        iArr5 = iArr8;
                                                        i45 = i817;
                                                        iArr4 = iArr118;
                                                    }
                                                    zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                                }
                                            } else {
                                                zzaajVar.zza = (int) j19;
                                                zzaajVar.zzb = (int) jZzw7;
                                                zzew.zzS(jArr3, 1000000L, zzaggVar2.zzc);
                                                zzagjVar = new zzagj(zzaggVar2, jArr4, iArr2, i35, jArr3, iArr, zzew.zzw(zzaggVar2.zzh[0], 1000000L, zzaggVar2.zzd));
                                            }
                                        } else if (jZzw7 != 0) {
                                            jZzw6 = 0;
                                            j19 = jZzw6;
                                            if (j19 <= 2147483647L) {
                                                jArr6 = zzaggVar2.zzh;
                                                length = jArr6.length;
                                                if (length != 1) {
                                                    if (zzaggVar2.zzb == 1) {
                                                        z16 = true;
                                                    } else {
                                                        z16 = false;
                                                    }
                                                    iArr3 = new int[length];
                                                    iArr4 = new int[length];
                                                    jArr7 = zzaggVar2.zzi;
                                                    jArr7.getClass();
                                                    i40 = 0;
                                                    i41 = 0;
                                                    z17 = false;
                                                    i42 = 0;
                                                    while (true) {
                                                        jArr8 = zzaggVar2.zzh;
                                                        if (i40 < jArr8.length) {
                                                            break;
                                                            break;
                                                        }
                                                        long[] jArr113 = jArr4;
                                                        int[] iArr1110 = iArr2;
                                                        j17 = jArr7[i40];
                                                        if (j17 != -1) {
                                                            boolean z210 = z17;
                                                            i48 = i42;
                                                            long jZzw10 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                                            i49 = 1;
                                                            iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                                            iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw10, z16, false);
                                                            while (true) {
                                                                i50 = iArr3[i40];
                                                                i51 = iArr4[i40];
                                                                if (i50 >= i51) {
                                                                    break;
                                                                    break;
                                                                }
                                                                break;
                                                                break;
                                                                iArr3[i40] = i50 + 1;
                                                                i49 = 1;
                                                            }
                                                            int i819 = (i51 - i50) + i41;
                                                            if (i48 != i50) {
                                                                z20 = true;
                                                            } else {
                                                                z20 = false;
                                                            }
                                                            i42 = i51;
                                                            i41 = i819;
                                                            z17 = z210 | z20;
                                                        }
                                                        i40++;
                                                        jArr4 = jArr113;
                                                        jArr7 = jArr7;
                                                        iArr2 = iArr1110;
                                                    }
                                                    boolean z211 = z17;
                                                    jArr9 = jArr4;
                                                    iArr5 = iArr2;
                                                    if (i41 != iZzb) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    z19 = z211 | z18;
                                                    if (z19) {
                                                        jArr10 = new long[i41];
                                                    } else {
                                                        jArr10 = jArr9;
                                                    }
                                                    if (z19) {
                                                        iArr6 = new int[i41];
                                                    } else {
                                                        iArr6 = iArr5;
                                                    }
                                                    if (true == z19) {
                                                        i35 = 0;
                                                    }
                                                    if (z19) {
                                                        iArr7 = new int[i41];
                                                    } else {
                                                        iArr7 = iArr;
                                                    }
                                                    jArr11 = new long[i41];
                                                    i43 = 0;
                                                    j15 = 0;
                                                    i44 = 0;
                                                    i45 = i35;
                                                    while (i43 < zzaggVar2.zzh.length) {
                                                        j16 = zzaggVar2.zzi[i43];
                                                        i46 = iArr3[i43];
                                                        int[] iArr1111 = iArr3;
                                                        i47 = iArr4[i43];
                                                        int[] iArr1112 = iArr4;
                                                        if (z19) {
                                                            int i8110 = i47 - i46;
                                                            System.arraycopy(jArr9, i46, jArr10, i44, i8110);
                                                            iArr8 = iArr5;
                                                            System.arraycopy(iArr8, i46, iArr6, i44, i8110);
                                                            System.arraycopy(iArr, i46, iArr7, i44, i8110);
                                                        } else {
                                                            iArr8 = iArr5;
                                                        }
                                                        int i8111 = i45;
                                                        while (i46 < i47) {
                                                            int i8112 = i47;
                                                            long[] jArr211 = jArr10;
                                                            long[] jArr212 = jArr3;
                                                            int[] iArr1113 = iArr;
                                                            long j212 = j15;
                                                            jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                                            if (!z19) {
                                                            }
                                                            i44++;
                                                            i46++;
                                                            jArr10 = jArr211;
                                                            j15 = j212;
                                                            jArr3 = jArr212;
                                                            iArr = iArr1113;
                                                            i47 = i8112;
                                                        }
                                                        j15 += zzaggVar2.zzh[i43];
                                                        i43++;
                                                        iArr3 = iArr1111;
                                                        iArr5 = iArr8;
                                                        i45 = i8111;
                                                        iArr4 = iArr1112;
                                                    }
                                                    zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                                } else if (jArr6[0] == 0) {
                                                    long[] jArr213 = zzaggVar2.zzi;
                                                    jArr213.getClass();
                                                    j18 = jArr213[0];
                                                    while (i52 < jArr3.length) {
                                                        jArr3[i52] = zzew.zzw(jArr3[i52] - j18, 1000000L, zzaggVar2.zzc);
                                                    }
                                                    zzagjVar = new zzagj(zzaggVar2, jArr4, iArr2, i35, jArr3, iArr, zzew.zzw(j14 - j18, 1000000L, zzaggVar2.zzc));
                                                } else {
                                                    length = 1;
                                                    if (zzaggVar2.zzb == 1) {
                                                        z16 = true;
                                                    } else {
                                                        z16 = false;
                                                    }
                                                    iArr3 = new int[length];
                                                    iArr4 = new int[length];
                                                    jArr7 = zzaggVar2.zzi;
                                                    jArr7.getClass();
                                                    i40 = 0;
                                                    i41 = 0;
                                                    z17 = false;
                                                    i42 = 0;
                                                    while (true) {
                                                        jArr8 = zzaggVar2.zzh;
                                                        if (i40 < jArr8.length) {
                                                            break;
                                                            break;
                                                        }
                                                        long[] jArr114 = jArr4;
                                                        int[] iArr1114 = iArr2;
                                                        j17 = jArr7[i40];
                                                        if (j17 != -1) {
                                                            boolean z212 = z17;
                                                            i48 = i42;
                                                            long jZzw11 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                                            i49 = 1;
                                                            iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                                            iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw11, z16, false);
                                                            while (true) {
                                                                i50 = iArr3[i40];
                                                                i51 = iArr4[i40];
                                                                if (i50 >= i51) {
                                                                    break;
                                                                    break;
                                                                }
                                                                break;
                                                                break;
                                                                iArr3[i40] = i50 + 1;
                                                                i49 = 1;
                                                            }
                                                            int i8113 = (i51 - i50) + i41;
                                                            if (i48 != i50) {
                                                                z20 = true;
                                                            } else {
                                                                z20 = false;
                                                            }
                                                            i42 = i51;
                                                            i41 = i8113;
                                                            z17 = z212 | z20;
                                                        }
                                                        i40++;
                                                        jArr4 = jArr114;
                                                        jArr7 = jArr7;
                                                        iArr2 = iArr1114;
                                                    }
                                                    boolean z213 = z17;
                                                    jArr9 = jArr4;
                                                    iArr5 = iArr2;
                                                    if (i41 != iZzb) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    z19 = z213 | z18;
                                                    if (z19) {
                                                        jArr10 = new long[i41];
                                                    } else {
                                                        jArr10 = jArr9;
                                                    }
                                                    if (z19) {
                                                        iArr6 = new int[i41];
                                                    } else {
                                                        iArr6 = iArr5;
                                                    }
                                                    if (true == z19) {
                                                        i35 = 0;
                                                    }
                                                    if (z19) {
                                                        iArr7 = new int[i41];
                                                    } else {
                                                        iArr7 = iArr;
                                                    }
                                                    jArr11 = new long[i41];
                                                    i43 = 0;
                                                    j15 = 0;
                                                    i44 = 0;
                                                    i45 = i35;
                                                    while (i43 < zzaggVar2.zzh.length) {
                                                        j16 = zzaggVar2.zzi[i43];
                                                        i46 = iArr3[i43];
                                                        int[] iArr1115 = iArr3;
                                                        i47 = iArr4[i43];
                                                        int[] iArr1116 = iArr4;
                                                        if (z19) {
                                                            int i8114 = i47 - i46;
                                                            System.arraycopy(jArr9, i46, jArr10, i44, i8114);
                                                            iArr8 = iArr5;
                                                            System.arraycopy(iArr8, i46, iArr6, i44, i8114);
                                                            System.arraycopy(iArr, i46, iArr7, i44, i8114);
                                                        } else {
                                                            iArr8 = iArr5;
                                                        }
                                                        int i8115 = i45;
                                                        while (i46 < i47) {
                                                            int i8116 = i47;
                                                            long[] jArr214 = jArr10;
                                                            long[] jArr215 = jArr3;
                                                            int[] iArr1117 = iArr;
                                                            long j213 = j15;
                                                            jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                                            if (!z19) {
                                                            }
                                                            i44++;
                                                            i46++;
                                                            jArr10 = jArr214;
                                                            j15 = j213;
                                                            jArr3 = jArr215;
                                                            iArr = iArr1117;
                                                            i47 = i8116;
                                                        }
                                                        j15 += zzaggVar2.zzh[i43];
                                                        i43++;
                                                        iArr3 = iArr1115;
                                                        iArr5 = iArr8;
                                                        i45 = i8115;
                                                        iArr4 = iArr1116;
                                                    }
                                                    zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                                }
                                            } else {
                                                jArr6 = zzaggVar2.zzh;
                                                length = jArr6.length;
                                                if (length != 1) {
                                                    if (zzaggVar2.zzb == 1) {
                                                        z16 = true;
                                                    } else {
                                                        z16 = false;
                                                    }
                                                    iArr3 = new int[length];
                                                    iArr4 = new int[length];
                                                    jArr7 = zzaggVar2.zzi;
                                                    jArr7.getClass();
                                                    i40 = 0;
                                                    i41 = 0;
                                                    z17 = false;
                                                    i42 = 0;
                                                    while (true) {
                                                        jArr8 = zzaggVar2.zzh;
                                                        if (i40 < jArr8.length) {
                                                            break;
                                                            break;
                                                        }
                                                        long[] jArr115 = jArr4;
                                                        int[] iArr1118 = iArr2;
                                                        j17 = jArr7[i40];
                                                        if (j17 != -1) {
                                                            boolean z214 = z17;
                                                            i48 = i42;
                                                            long jZzw12 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                                            i49 = 1;
                                                            iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                                            iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw12, z16, false);
                                                            while (true) {
                                                                i50 = iArr3[i40];
                                                                i51 = iArr4[i40];
                                                                if (i50 >= i51) {
                                                                    break;
                                                                    break;
                                                                }
                                                                break;
                                                                break;
                                                                iArr3[i40] = i50 + 1;
                                                                i49 = 1;
                                                            }
                                                            int i8117 = (i51 - i50) + i41;
                                                            if (i48 != i50) {
                                                                z20 = true;
                                                            } else {
                                                                z20 = false;
                                                            }
                                                            i42 = i51;
                                                            i41 = i8117;
                                                            z17 = z214 | z20;
                                                        }
                                                        i40++;
                                                        jArr4 = jArr115;
                                                        jArr7 = jArr7;
                                                        iArr2 = iArr1118;
                                                    }
                                                    boolean z215 = z17;
                                                    jArr9 = jArr4;
                                                    iArr5 = iArr2;
                                                    if (i41 != iZzb) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    z19 = z215 | z18;
                                                    if (z19) {
                                                        jArr10 = new long[i41];
                                                    } else {
                                                        jArr10 = jArr9;
                                                    }
                                                    if (z19) {
                                                        iArr6 = new int[i41];
                                                    } else {
                                                        iArr6 = iArr5;
                                                    }
                                                    if (true == z19) {
                                                        i35 = 0;
                                                    }
                                                    if (z19) {
                                                        iArr7 = new int[i41];
                                                    } else {
                                                        iArr7 = iArr;
                                                    }
                                                    jArr11 = new long[i41];
                                                    i43 = 0;
                                                    j15 = 0;
                                                    i44 = 0;
                                                    i45 = i35;
                                                    while (i43 < zzaggVar2.zzh.length) {
                                                        j16 = zzaggVar2.zzi[i43];
                                                        i46 = iArr3[i43];
                                                        int[] iArr1119 = iArr3;
                                                        i47 = iArr4[i43];
                                                        int[] iArr11110 = iArr4;
                                                        if (z19) {
                                                            int i8118 = i47 - i46;
                                                            System.arraycopy(jArr9, i46, jArr10, i44, i8118);
                                                            iArr8 = iArr5;
                                                            System.arraycopy(iArr8, i46, iArr6, i44, i8118);
                                                            System.arraycopy(iArr, i46, iArr7, i44, i8118);
                                                        } else {
                                                            iArr8 = iArr5;
                                                        }
                                                        int i8119 = i45;
                                                        while (i46 < i47) {
                                                            int i81110 = i47;
                                                            long[] jArr216 = jArr10;
                                                            long[] jArr217 = jArr3;
                                                            int[] iArr11111 = iArr;
                                                            long j214 = j15;
                                                            jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                                            if (!z19) {
                                                            }
                                                            i44++;
                                                            i46++;
                                                            jArr10 = jArr216;
                                                            j15 = j214;
                                                            jArr3 = jArr217;
                                                            iArr = iArr11111;
                                                            i47 = i81110;
                                                        }
                                                        j15 += zzaggVar2.zzh[i43];
                                                        i43++;
                                                        iArr3 = iArr1119;
                                                        iArr5 = iArr8;
                                                        i45 = i8119;
                                                        iArr4 = iArr11110;
                                                    }
                                                    zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                                } else if (jArr6[0] == 0) {
                                                    long[] jArr218 = zzaggVar2.zzi;
                                                    jArr218.getClass();
                                                    j18 = jArr218[0];
                                                    while (i52 < jArr3.length) {
                                                        jArr3[i52] = zzew.zzw(jArr3[i52] - j18, 1000000L, zzaggVar2.zzc);
                                                    }
                                                    zzagjVar = new zzagj(zzaggVar2, jArr4, iArr2, i35, jArr3, iArr, zzew.zzw(j14 - j18, 1000000L, zzaggVar2.zzc));
                                                } else {
                                                    length = 1;
                                                    if (zzaggVar2.zzb == 1) {
                                                        z16 = true;
                                                    } else {
                                                        z16 = false;
                                                    }
                                                    iArr3 = new int[length];
                                                    iArr4 = new int[length];
                                                    jArr7 = zzaggVar2.zzi;
                                                    jArr7.getClass();
                                                    i40 = 0;
                                                    i41 = 0;
                                                    z17 = false;
                                                    i42 = 0;
                                                    while (true) {
                                                        jArr8 = zzaggVar2.zzh;
                                                        if (i40 < jArr8.length) {
                                                            break;
                                                            break;
                                                        }
                                                        long[] jArr116 = jArr4;
                                                        int[] iArr11112 = iArr2;
                                                        j17 = jArr7[i40];
                                                        if (j17 != -1) {
                                                            boolean z216 = z17;
                                                            i48 = i42;
                                                            long jZzw13 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                                            i49 = 1;
                                                            iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                                            iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw13, z16, false);
                                                            while (true) {
                                                                i50 = iArr3[i40];
                                                                i51 = iArr4[i40];
                                                                if (i50 >= i51) {
                                                                    break;
                                                                    break;
                                                                }
                                                                break;
                                                                break;
                                                                iArr3[i40] = i50 + 1;
                                                                i49 = 1;
                                                            }
                                                            int i81111 = (i51 - i50) + i41;
                                                            if (i48 != i50) {
                                                                z20 = true;
                                                            } else {
                                                                z20 = false;
                                                            }
                                                            i42 = i51;
                                                            i41 = i81111;
                                                            z17 = z216 | z20;
                                                        }
                                                        i40++;
                                                        jArr4 = jArr116;
                                                        jArr7 = jArr7;
                                                        iArr2 = iArr11112;
                                                    }
                                                    boolean z217 = z17;
                                                    jArr9 = jArr4;
                                                    iArr5 = iArr2;
                                                    if (i41 != iZzb) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    z19 = z217 | z18;
                                                    if (z19) {
                                                        jArr10 = new long[i41];
                                                    } else {
                                                        jArr10 = jArr9;
                                                    }
                                                    if (z19) {
                                                        iArr6 = new int[i41];
                                                    } else {
                                                        iArr6 = iArr5;
                                                    }
                                                    if (true == z19) {
                                                        i35 = 0;
                                                    }
                                                    if (z19) {
                                                        iArr7 = new int[i41];
                                                    } else {
                                                        iArr7 = iArr;
                                                    }
                                                    jArr11 = new long[i41];
                                                    i43 = 0;
                                                    j15 = 0;
                                                    i44 = 0;
                                                    i45 = i35;
                                                    while (i43 < zzaggVar2.zzh.length) {
                                                        j16 = zzaggVar2.zzi[i43];
                                                        i46 = iArr3[i43];
                                                        int[] iArr11113 = iArr3;
                                                        i47 = iArr4[i43];
                                                        int[] iArr11114 = iArr4;
                                                        if (z19) {
                                                            int i81112 = i47 - i46;
                                                            System.arraycopy(jArr9, i46, jArr10, i44, i81112);
                                                            iArr8 = iArr5;
                                                            System.arraycopy(iArr8, i46, iArr6, i44, i81112);
                                                            System.arraycopy(iArr, i46, iArr7, i44, i81112);
                                                        } else {
                                                            iArr8 = iArr5;
                                                        }
                                                        int i81113 = i45;
                                                        while (i46 < i47) {
                                                            int i81114 = i47;
                                                            long[] jArr219 = jArr10;
                                                            long[] jArr2110 = jArr3;
                                                            int[] iArr11115 = iArr;
                                                            long j215 = j15;
                                                            jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                                            if (!z19) {
                                                            }
                                                            i44++;
                                                            i46++;
                                                            jArr10 = jArr219;
                                                            j15 = j215;
                                                            jArr3 = jArr2110;
                                                            iArr = iArr11115;
                                                            i47 = i81114;
                                                        }
                                                        j15 += zzaggVar2.zzh[i43];
                                                        i43++;
                                                        iArr3 = iArr11113;
                                                        iArr5 = iArr8;
                                                        i45 = i81113;
                                                        iArr4 = iArr11114;
                                                    }
                                                    zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                                }
                                            }
                                        } else {
                                            jArr6 = zzaggVar2.zzh;
                                            length = jArr6.length;
                                            if (length != 1) {
                                                if (zzaggVar2.zzb == 1) {
                                                    z16 = true;
                                                } else {
                                                    z16 = false;
                                                }
                                                iArr3 = new int[length];
                                                iArr4 = new int[length];
                                                jArr7 = zzaggVar2.zzi;
                                                jArr7.getClass();
                                                i40 = 0;
                                                i41 = 0;
                                                z17 = false;
                                                i42 = 0;
                                                while (true) {
                                                    jArr8 = zzaggVar2.zzh;
                                                    if (i40 < jArr8.length) {
                                                        break;
                                                        break;
                                                    }
                                                    long[] jArr117 = jArr4;
                                                    int[] iArr11116 = iArr2;
                                                    j17 = jArr7[i40];
                                                    if (j17 != -1) {
                                                        boolean z218 = z17;
                                                        i48 = i42;
                                                        long jZzw14 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                                        i49 = 1;
                                                        iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                                        iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw14, z16, false);
                                                        while (true) {
                                                            i50 = iArr3[i40];
                                                            i51 = iArr4[i40];
                                                            if (i50 >= i51) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                            iArr3[i40] = i50 + 1;
                                                            i49 = 1;
                                                        }
                                                        int i81115 = (i51 - i50) + i41;
                                                        if (i48 != i50) {
                                                            z20 = true;
                                                        } else {
                                                            z20 = false;
                                                        }
                                                        i42 = i51;
                                                        i41 = i81115;
                                                        z17 = z218 | z20;
                                                    }
                                                    i40++;
                                                    jArr4 = jArr117;
                                                    jArr7 = jArr7;
                                                    iArr2 = iArr11116;
                                                }
                                                boolean z219 = z17;
                                                jArr9 = jArr4;
                                                iArr5 = iArr2;
                                                if (i41 != iZzb) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                z19 = z219 | z18;
                                                if (z19) {
                                                    jArr10 = new long[i41];
                                                } else {
                                                    jArr10 = jArr9;
                                                }
                                                if (z19) {
                                                    iArr6 = new int[i41];
                                                } else {
                                                    iArr6 = iArr5;
                                                }
                                                if (true == z19) {
                                                    i35 = 0;
                                                }
                                                if (z19) {
                                                    iArr7 = new int[i41];
                                                } else {
                                                    iArr7 = iArr;
                                                }
                                                jArr11 = new long[i41];
                                                i43 = 0;
                                                j15 = 0;
                                                i44 = 0;
                                                i45 = i35;
                                                while (i43 < zzaggVar2.zzh.length) {
                                                    j16 = zzaggVar2.zzi[i43];
                                                    i46 = iArr3[i43];
                                                    int[] iArr11117 = iArr3;
                                                    i47 = iArr4[i43];
                                                    int[] iArr11118 = iArr4;
                                                    if (z19) {
                                                        int i81116 = i47 - i46;
                                                        System.arraycopy(jArr9, i46, jArr10, i44, i81116);
                                                        iArr8 = iArr5;
                                                        System.arraycopy(iArr8, i46, iArr6, i44, i81116);
                                                        System.arraycopy(iArr, i46, iArr7, i44, i81116);
                                                    } else {
                                                        iArr8 = iArr5;
                                                    }
                                                    int i81117 = i45;
                                                    while (i46 < i47) {
                                                        int i81118 = i47;
                                                        long[] jArr2111 = jArr10;
                                                        long[] jArr2112 = jArr3;
                                                        int[] iArr11119 = iArr;
                                                        long j216 = j15;
                                                        jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                                        if (!z19) {
                                                        }
                                                        i44++;
                                                        i46++;
                                                        jArr10 = jArr2111;
                                                        j15 = j216;
                                                        jArr3 = jArr2112;
                                                        iArr = iArr11119;
                                                        i47 = i81118;
                                                    }
                                                    j15 += zzaggVar2.zzh[i43];
                                                    i43++;
                                                    iArr3 = iArr11117;
                                                    iArr5 = iArr8;
                                                    i45 = i81117;
                                                    iArr4 = iArr11118;
                                                }
                                                zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                            } else if (jArr6[0] == 0) {
                                                long[] jArr2113 = zzaggVar2.zzi;
                                                jArr2113.getClass();
                                                j18 = jArr2113[0];
                                                while (i52 < jArr3.length) {
                                                    jArr3[i52] = zzew.zzw(jArr3[i52] - j18, 1000000L, zzaggVar2.zzc);
                                                }
                                                zzagjVar = new zzagj(zzaggVar2, jArr4, iArr2, i35, jArr3, iArr, zzew.zzw(j14 - j18, 1000000L, zzaggVar2.zzc));
                                            } else {
                                                length = 1;
                                                if (zzaggVar2.zzb == 1) {
                                                    z16 = true;
                                                } else {
                                                    z16 = false;
                                                }
                                                iArr3 = new int[length];
                                                iArr4 = new int[length];
                                                jArr7 = zzaggVar2.zzi;
                                                jArr7.getClass();
                                                i40 = 0;
                                                i41 = 0;
                                                z17 = false;
                                                i42 = 0;
                                                while (true) {
                                                    jArr8 = zzaggVar2.zzh;
                                                    if (i40 < jArr8.length) {
                                                        break;
                                                        break;
                                                    }
                                                    long[] jArr118 = jArr4;
                                                    int[] iArr111110 = iArr2;
                                                    j17 = jArr7[i40];
                                                    if (j17 != -1) {
                                                        boolean z2110 = z17;
                                                        i48 = i42;
                                                        long jZzw15 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                                        i49 = 1;
                                                        iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                                        iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw15, z16, false);
                                                        while (true) {
                                                            i50 = iArr3[i40];
                                                            i51 = iArr4[i40];
                                                            if (i50 >= i51) {
                                                                break;
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                            iArr3[i40] = i50 + 1;
                                                            i49 = 1;
                                                        }
                                                        int i81119 = (i51 - i50) + i41;
                                                        if (i48 != i50) {
                                                            z20 = true;
                                                        } else {
                                                            z20 = false;
                                                        }
                                                        i42 = i51;
                                                        i41 = i81119;
                                                        z17 = z2110 | z20;
                                                    }
                                                    i40++;
                                                    jArr4 = jArr118;
                                                    jArr7 = jArr7;
                                                    iArr2 = iArr111110;
                                                }
                                                boolean z2111 = z17;
                                                jArr9 = jArr4;
                                                iArr5 = iArr2;
                                                if (i41 != iZzb) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                z19 = z2111 | z18;
                                                if (z19) {
                                                    jArr10 = new long[i41];
                                                } else {
                                                    jArr10 = jArr9;
                                                }
                                                if (z19) {
                                                    iArr6 = new int[i41];
                                                } else {
                                                    iArr6 = iArr5;
                                                }
                                                if (true == z19) {
                                                    i35 = 0;
                                                }
                                                if (z19) {
                                                    iArr7 = new int[i41];
                                                } else {
                                                    iArr7 = iArr;
                                                }
                                                jArr11 = new long[i41];
                                                i43 = 0;
                                                j15 = 0;
                                                i44 = 0;
                                                i45 = i35;
                                                while (i43 < zzaggVar2.zzh.length) {
                                                    j16 = zzaggVar2.zzi[i43];
                                                    i46 = iArr3[i43];
                                                    int[] iArr111111 = iArr3;
                                                    i47 = iArr4[i43];
                                                    int[] iArr111112 = iArr4;
                                                    if (z19) {
                                                        int i811110 = i47 - i46;
                                                        System.arraycopy(jArr9, i46, jArr10, i44, i811110);
                                                        iArr8 = iArr5;
                                                        System.arraycopy(iArr8, i46, iArr6, i44, i811110);
                                                        System.arraycopy(iArr, i46, iArr7, i44, i811110);
                                                    } else {
                                                        iArr8 = iArr5;
                                                    }
                                                    int i811111 = i45;
                                                    while (i46 < i47) {
                                                        int i811112 = i47;
                                                        long[] jArr2114 = jArr10;
                                                        long[] jArr2115 = jArr3;
                                                        int[] iArr111113 = iArr;
                                                        long j217 = j15;
                                                        jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                                        if (!z19) {
                                                        }
                                                        i44++;
                                                        i46++;
                                                        jArr10 = jArr2114;
                                                        j15 = j217;
                                                        jArr3 = jArr2115;
                                                        iArr = iArr111113;
                                                        i47 = i811112;
                                                    }
                                                    j15 += zzaggVar2.zzh[i43];
                                                    i43++;
                                                    iArr3 = iArr111111;
                                                    iArr5 = iArr8;
                                                    i45 = i811111;
                                                    iArr4 = iArr111112;
                                                }
                                                zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                            }
                                        }
                                    } else {
                                        jArr6 = zzaggVar2.zzh;
                                        length = jArr6.length;
                                        if (length != 1) {
                                            if (zzaggVar2.zzb == 1) {
                                                z16 = true;
                                            } else {
                                                z16 = false;
                                            }
                                            iArr3 = new int[length];
                                            iArr4 = new int[length];
                                            jArr7 = zzaggVar2.zzi;
                                            jArr7.getClass();
                                            i40 = 0;
                                            i41 = 0;
                                            z17 = false;
                                            i42 = 0;
                                            while (true) {
                                                jArr8 = zzaggVar2.zzh;
                                                if (i40 < jArr8.length) {
                                                    break;
                                                    break;
                                                }
                                                long[] jArr119 = jArr4;
                                                int[] iArr111114 = iArr2;
                                                j17 = jArr7[i40];
                                                if (j17 != -1) {
                                                    boolean z2112 = z17;
                                                    i48 = i42;
                                                    long jZzw16 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                                    i49 = 1;
                                                    iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                                    iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw16, z16, false);
                                                    while (true) {
                                                        i50 = iArr3[i40];
                                                        i51 = iArr4[i40];
                                                        if (i50 >= i51) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                        iArr3[i40] = i50 + 1;
                                                        i49 = 1;
                                                    }
                                                    int i811113 = (i51 - i50) + i41;
                                                    if (i48 != i50) {
                                                        z20 = true;
                                                    } else {
                                                        z20 = false;
                                                    }
                                                    i42 = i51;
                                                    i41 = i811113;
                                                    z17 = z2112 | z20;
                                                }
                                                i40++;
                                                jArr4 = jArr119;
                                                jArr7 = jArr7;
                                                iArr2 = iArr111114;
                                            }
                                            boolean z2113 = z17;
                                            jArr9 = jArr4;
                                            iArr5 = iArr2;
                                            if (i41 != iZzb) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            z19 = z2113 | z18;
                                            if (z19) {
                                                jArr10 = new long[i41];
                                            } else {
                                                jArr10 = jArr9;
                                            }
                                            if (z19) {
                                                iArr6 = new int[i41];
                                            } else {
                                                iArr6 = iArr5;
                                            }
                                            if (true == z19) {
                                                i35 = 0;
                                            }
                                            if (z19) {
                                                iArr7 = new int[i41];
                                            } else {
                                                iArr7 = iArr;
                                            }
                                            jArr11 = new long[i41];
                                            i43 = 0;
                                            j15 = 0;
                                            i44 = 0;
                                            i45 = i35;
                                            while (i43 < zzaggVar2.zzh.length) {
                                                j16 = zzaggVar2.zzi[i43];
                                                i46 = iArr3[i43];
                                                int[] iArr111115 = iArr3;
                                                i47 = iArr4[i43];
                                                int[] iArr111116 = iArr4;
                                                if (z19) {
                                                    int i811114 = i47 - i46;
                                                    System.arraycopy(jArr9, i46, jArr10, i44, i811114);
                                                    iArr8 = iArr5;
                                                    System.arraycopy(iArr8, i46, iArr6, i44, i811114);
                                                    System.arraycopy(iArr, i46, iArr7, i44, i811114);
                                                } else {
                                                    iArr8 = iArr5;
                                                }
                                                int i811115 = i45;
                                                while (i46 < i47) {
                                                    int i811116 = i47;
                                                    long[] jArr2116 = jArr10;
                                                    long[] jArr2117 = jArr3;
                                                    int[] iArr111117 = iArr;
                                                    long j218 = j15;
                                                    jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                                    if (!z19) {
                                                    }
                                                    i44++;
                                                    i46++;
                                                    jArr10 = jArr2116;
                                                    j15 = j218;
                                                    jArr3 = jArr2117;
                                                    iArr = iArr111117;
                                                    i47 = i811116;
                                                }
                                                j15 += zzaggVar2.zzh[i43];
                                                i43++;
                                                iArr3 = iArr111115;
                                                iArr5 = iArr8;
                                                i45 = i811115;
                                                iArr4 = iArr111116;
                                            }
                                            zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                        } else if (jArr6[0] == 0) {
                                            long[] jArr2118 = zzaggVar2.zzi;
                                            jArr2118.getClass();
                                            j18 = jArr2118[0];
                                            while (i52 < jArr3.length) {
                                                jArr3[i52] = zzew.zzw(jArr3[i52] - j18, 1000000L, zzaggVar2.zzc);
                                            }
                                            zzagjVar = new zzagj(zzaggVar2, jArr4, iArr2, i35, jArr3, iArr, zzew.zzw(j14 - j18, 1000000L, zzaggVar2.zzc));
                                        } else {
                                            length = 1;
                                            if (zzaggVar2.zzb == 1) {
                                                z16 = true;
                                            } else {
                                                z16 = false;
                                            }
                                            iArr3 = new int[length];
                                            iArr4 = new int[length];
                                            jArr7 = zzaggVar2.zzi;
                                            jArr7.getClass();
                                            i40 = 0;
                                            i41 = 0;
                                            z17 = false;
                                            i42 = 0;
                                            while (true) {
                                                jArr8 = zzaggVar2.zzh;
                                                if (i40 < jArr8.length) {
                                                    break;
                                                    break;
                                                }
                                                long[] jArr1110 = jArr4;
                                                int[] iArr111118 = iArr2;
                                                j17 = jArr7[i40];
                                                if (j17 != -1) {
                                                    boolean z2114 = z17;
                                                    i48 = i42;
                                                    long jZzw17 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                                    i49 = 1;
                                                    iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                                    iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw17, z16, false);
                                                    while (true) {
                                                        i50 = iArr3[i40];
                                                        i51 = iArr4[i40];
                                                        if (i50 >= i51) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                        iArr3[i40] = i50 + 1;
                                                        i49 = 1;
                                                    }
                                                    int i811117 = (i51 - i50) + i41;
                                                    if (i48 != i50) {
                                                        z20 = true;
                                                    } else {
                                                        z20 = false;
                                                    }
                                                    i42 = i51;
                                                    i41 = i811117;
                                                    z17 = z2114 | z20;
                                                }
                                                i40++;
                                                jArr4 = jArr1110;
                                                jArr7 = jArr7;
                                                iArr2 = iArr111118;
                                            }
                                            boolean z2115 = z17;
                                            jArr9 = jArr4;
                                            iArr5 = iArr2;
                                            if (i41 != iZzb) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            z19 = z2115 | z18;
                                            if (z19) {
                                                jArr10 = new long[i41];
                                            } else {
                                                jArr10 = jArr9;
                                            }
                                            if (z19) {
                                                iArr6 = new int[i41];
                                            } else {
                                                iArr6 = iArr5;
                                            }
                                            if (true == z19) {
                                                i35 = 0;
                                            }
                                            if (z19) {
                                                iArr7 = new int[i41];
                                            } else {
                                                iArr7 = iArr;
                                            }
                                            jArr11 = new long[i41];
                                            i43 = 0;
                                            j15 = 0;
                                            i44 = 0;
                                            i45 = i35;
                                            while (i43 < zzaggVar2.zzh.length) {
                                                j16 = zzaggVar2.zzi[i43];
                                                i46 = iArr3[i43];
                                                int[] iArr111119 = iArr3;
                                                i47 = iArr4[i43];
                                                int[] iArr1111110 = iArr4;
                                                if (z19) {
                                                    int i811118 = i47 - i46;
                                                    System.arraycopy(jArr9, i46, jArr10, i44, i811118);
                                                    iArr8 = iArr5;
                                                    System.arraycopy(iArr8, i46, iArr6, i44, i811118);
                                                    System.arraycopy(iArr, i46, iArr7, i44, i811118);
                                                } else {
                                                    iArr8 = iArr5;
                                                }
                                                int i811119 = i45;
                                                while (i46 < i47) {
                                                    int i8111110 = i47;
                                                    long[] jArr2119 = jArr10;
                                                    long[] jArr21110 = jArr3;
                                                    int[] iArr1111111 = iArr;
                                                    long j219 = j15;
                                                    jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                                    if (!z19) {
                                                    }
                                                    i44++;
                                                    i46++;
                                                    jArr10 = jArr2119;
                                                    j15 = j219;
                                                    jArr3 = jArr21110;
                                                    iArr = iArr1111111;
                                                    i47 = i8111110;
                                                }
                                                j15 += zzaggVar2.zzh[i43];
                                                i43++;
                                                iArr3 = iArr111119;
                                                iArr5 = iArr8;
                                                i45 = i811119;
                                                iArr4 = iArr1111110;
                                            }
                                            zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                        }
                                    }
                                }
                            } else {
                                iZzn5 = 0;
                            }
                            iZzn6 = -1;
                            iZza = zzafpVar.zza();
                            String str17 = zzaggVar2.zzf.zzm;
                            if (iZza != i54) {
                                jArrCopyOf = new long[iZzb];
                                iArrCopyOf = new int[iZzb];
                                jArrCopyOf2 = new long[iZzb];
                                i25 = iZzn5;
                                iArrCopyOf2 = new int[iZzb];
                                i26 = 0;
                                iZzn7 = 0;
                                j12 = 0;
                                j13 = 0;
                                i27 = 0;
                                i28 = 0;
                                iZze = 0;
                                i29 = iZzn2;
                                i30 = iZzn4;
                                i31 = iZzn3;
                                while (true) {
                                    if (i28 < iZzb) {
                                        i29 = i29;
                                        break;
                                    }
                                    zZza = true;
                                    while (true) {
                                        if (i26 != 0) {
                                            i37 = i26;
                                            break;
                                        }
                                        zZza = zzafkVar.zza();
                                        if (zZza) {
                                            i37 = 0;
                                            break;
                                        }
                                        int i712 = i29;
                                        long j220 = zzafkVar.zzd;
                                        i26 = zzafkVar.zzc;
                                        j12 = j220;
                                        i29 = i712;
                                        i31 = i31;
                                        iZzb = iZzb;
                                    }
                                    if (!zZza) {
                                        zzee.zze(str, "Unexpected end of chunk data");
                                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i28);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i28);
                                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i28);
                                        iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i28);
                                        iZzb = i28;
                                        break;
                                    }
                                    i38 = i30;
                                    if (zzenVar3 != null) {
                                        while (iZzn7 == 0) {
                                            if (i38 > 0) {
                                                iZzn7 = 0;
                                                break;
                                            }
                                            i38--;
                                            iZzn7 = zzenVar3.zzn();
                                            iZze = zzenVar3.zze();
                                        }
                                        iZzn7--;
                                    }
                                    int i713 = iZze;
                                    jArrCopyOf[i28] = j12;
                                    long[] jArr120 = jArrCopyOf;
                                    iZzc = zzafpVar.zzc();
                                    iArrCopyOf[i28] = iZzc;
                                    if (iZzc > i27) {
                                        i27 = iZzc;
                                    }
                                    zzafk zzafkVar4 = zzafkVar;
                                    i30 = i38;
                                    jArrCopyOf2[i28] = j13 + ((long) i713);
                                    if (zzenVar2 == null) {
                                        i39 = 1;
                                    } else {
                                        i39 = 0;
                                    }
                                    iArrCopyOf2[i28] = i39;
                                    if (i28 == iZzn6) {
                                        iArrCopyOf2[i28] = 1;
                                        i25--;
                                        if (i25 > 0) {
                                            zzenVar2.getClass();
                                            iZzn6 = zzenVar2.zzn() - 1;
                                        }
                                    }
                                    int[] iArr120 = iArrCopyOf2;
                                    j13 += (long) i31;
                                    iZzn8 = i29 - 1;
                                    if (iZzn8 == 0) {
                                        if (iZzn > 0) {
                                            iZzn8 = zzenVar.zzn();
                                            iZze2 = zzenVar.zze();
                                            iZzn--;
                                        } else {
                                            iZze2 = i31;
                                            i29 = 0;
                                        }
                                        j12 += (long) iArrCopyOf[i28];
                                        i28++;
                                        zzafpVar = zzafpVar;
                                        iZze = i713;
                                        i31 = iZze2;
                                        iArrCopyOf2 = iArr120;
                                        zzafkVar = zzafkVar4;
                                        i26 = i37 - 1;
                                        jArrCopyOf = jArr120;
                                        iZzb = iZzb;
                                    } else {
                                        iZze2 = i31;
                                    }
                                    i29 = iZzn8;
                                    j12 += (long) iArrCopyOf[i28];
                                    i28++;
                                    zzafpVar = zzafpVar;
                                    iZze = i713;
                                    i31 = iZze2;
                                    iArrCopyOf2 = iArr120;
                                    zzafkVar = zzafkVar4;
                                    i26 = i37 - 1;
                                    jArrCopyOf = jArr120;
                                    iZzb = iZzb;
                                }
                                long j221 = j13 + ((long) iZze);
                                if (zzenVar3 != null) {
                                    z14 = true;
                                    break;
                                }
                                i36 = i30;
                                while (true) {
                                    if (i36 > 0) {
                                        z14 = true;
                                        break;
                                    }
                                    if (zzenVar3.zzn() != 0) {
                                        z14 = false;
                                        break;
                                    }
                                    zzenVar3.zze();
                                    i36--;
                                }
                                if (i25 != 0) {
                                    i32 = i29;
                                    z15 = z14;
                                    i33 = i25;
                                    i34 = i26;
                                    zzaggVar2 = zzaggVar2;
                                    StringBuilder sbJ9 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                    sbJ9.append(i32);
                                    sbJ9.append(", remainingSamplesInChunk ");
                                    sbJ9.append(i34);
                                    sbJ9.append(", remainingTimestampDeltaChanges ");
                                    sbJ9.append(iZzn);
                                    sbJ9.append(", remainingSamplesAtTimestampOffset ");
                                    sbJ9.append(iZzn7);
                                    if (true != z15) {
                                        str11 = ", ctts invalid";
                                    } else {
                                        str11 = "";
                                    }
                                    sbJ9.append(str11);
                                    zzee.zze(str, sbJ9.toString());
                                } else if (i29 == 0) {
                                    if (i26 != 0) {
                                        if (iZzn == 0) {
                                            if (iZzn7 == 0) {
                                                z15 = z14;
                                                i33 = 0;
                                                i34 = 0;
                                                iZzn = 0;
                                            } else if (z14) {
                                                i33 = 0;
                                                i34 = 0;
                                                iZzn = 0;
                                                z15 = false;
                                                iZzn7 = 0;
                                            } else {
                                                jArrCopyOf = jArrCopyOf;
                                                zzaggVar2 = zzaggVar2;
                                            }
                                            i32 = 0;
                                            zzaggVar2 = zzaggVar2;
                                            StringBuilder sbJ10 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                            sbJ10.append(i32);
                                            sbJ10.append(", remainingSamplesInChunk ");
                                            sbJ10.append(i34);
                                            sbJ10.append(", remainingTimestampDeltaChanges ");
                                            sbJ10.append(iZzn);
                                            sbJ10.append(", remainingSamplesAtTimestampOffset ");
                                            sbJ10.append(iZzn7);
                                            if (true != z15) {
                                                str11 = ", ctts invalid";
                                            } else {
                                                str11 = "";
                                            }
                                            sbJ10.append(str11);
                                            zzee.zze(str, sbJ10.toString());
                                        } else {
                                            i26 = 0;
                                        }
                                    }
                                    i25 = 0;
                                    i32 = 0;
                                    z15 = z14;
                                    i33 = i25;
                                    i34 = i26;
                                    zzaggVar2 = zzaggVar2;
                                    StringBuilder sbJ11 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                    sbJ11.append(i32);
                                    sbJ11.append(", remainingSamplesInChunk ");
                                    sbJ11.append(i34);
                                    sbJ11.append(", remainingTimestampDeltaChanges ");
                                    sbJ11.append(iZzn);
                                    sbJ11.append(", remainingSamplesAtTimestampOffset ");
                                    sbJ11.append(iZzn7);
                                    if (true != z15) {
                                        str11 = ", ctts invalid";
                                    } else {
                                        str11 = "";
                                    }
                                    sbJ11.append(str11);
                                    zzee.zze(str, sbJ11.toString());
                                } else {
                                    i25 = 0;
                                    i32 = i29;
                                    z15 = z14;
                                    i33 = i25;
                                    i34 = i26;
                                    zzaggVar2 = zzaggVar2;
                                    StringBuilder sbJ12 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                    sbJ12.append(i32);
                                    sbJ12.append(", remainingSamplesInChunk ");
                                    sbJ12.append(i34);
                                    sbJ12.append(", remainingTimestampDeltaChanges ");
                                    sbJ12.append(iZzn);
                                    sbJ12.append(", remainingSamplesAtTimestampOffset ");
                                    sbJ12.append(iZzn7);
                                    if (true != z15) {
                                        str11 = ", ctts invalid";
                                    } else {
                                        str11 = "";
                                    }
                                    sbJ12.append(str11);
                                    zzee.zze(str, sbJ12.toString());
                                }
                                jArr3 = jArrCopyOf2;
                                j14 = j221;
                                iZzb = iZzb;
                                iArr = iArrCopyOf2;
                                iArr2 = iArrCopyOf;
                                jArr4 = jArrCopyOf;
                                i35 = i27;
                            } else {
                                jArrCopyOf = new long[iZzb];
                                iArrCopyOf = new int[iZzb];
                                jArrCopyOf2 = new long[iZzb];
                                i25 = iZzn5;
                                iArrCopyOf2 = new int[iZzb];
                                i26 = 0;
                                iZzn7 = 0;
                                j12 = 0;
                                j13 = 0;
                                i27 = 0;
                                i28 = 0;
                                iZze = 0;
                                i29 = iZzn2;
                                i30 = iZzn4;
                                i31 = iZzn3;
                                while (true) {
                                    if (i28 < iZzb) {
                                        i29 = i29;
                                        break;
                                    }
                                    zZza = true;
                                    while (true) {
                                        if (i26 != 0) {
                                            i37 = i26;
                                            break;
                                        }
                                        zZza = zzafkVar.zza();
                                        if (zZza) {
                                            i37 = 0;
                                            break;
                                        }
                                        int i714 = i29;
                                        long j222 = zzafkVar.zzd;
                                        i26 = zzafkVar.zzc;
                                        j12 = j222;
                                        i29 = i714;
                                        i31 = i31;
                                        iZzb = iZzb;
                                    }
                                    if (!zZza) {
                                        zzee.zze(str, "Unexpected end of chunk data");
                                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i28);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i28);
                                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i28);
                                        iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i28);
                                        iZzb = i28;
                                        break;
                                    }
                                    i38 = i30;
                                    if (zzenVar3 != null) {
                                        while (iZzn7 == 0) {
                                            if (i38 > 0) {
                                                iZzn7 = 0;
                                                break;
                                            }
                                            i38--;
                                            iZzn7 = zzenVar3.zzn();
                                            iZze = zzenVar3.zze();
                                        }
                                        iZzn7--;
                                    }
                                    int i715 = iZze;
                                    jArrCopyOf[i28] = j12;
                                    long[] jArr121 = jArrCopyOf;
                                    iZzc = zzafpVar.zzc();
                                    iArrCopyOf[i28] = iZzc;
                                    if (iZzc > i27) {
                                        i27 = iZzc;
                                    }
                                    zzafk zzafkVar5 = zzafkVar;
                                    i30 = i38;
                                    jArrCopyOf2[i28] = j13 + ((long) i715);
                                    if (zzenVar2 == null) {
                                        i39 = 1;
                                    } else {
                                        i39 = 0;
                                    }
                                    iArrCopyOf2[i28] = i39;
                                    if (i28 == iZzn6) {
                                        iArrCopyOf2[i28] = 1;
                                        i25--;
                                        if (i25 > 0) {
                                            zzenVar2.getClass();
                                            iZzn6 = zzenVar2.zzn() - 1;
                                        }
                                    }
                                    int[] iArr121 = iArrCopyOf2;
                                    j13 += (long) i31;
                                    iZzn8 = i29 - 1;
                                    if (iZzn8 == 0) {
                                        if (iZzn > 0) {
                                            iZzn8 = zzenVar.zzn();
                                            iZze2 = zzenVar.zze();
                                            iZzn--;
                                        } else {
                                            iZze2 = i31;
                                            i29 = 0;
                                        }
                                        j12 += (long) iArrCopyOf[i28];
                                        i28++;
                                        zzafpVar = zzafpVar;
                                        iZze = i715;
                                        i31 = iZze2;
                                        iArrCopyOf2 = iArr121;
                                        zzafkVar = zzafkVar5;
                                        i26 = i37 - 1;
                                        jArrCopyOf = jArr121;
                                        iZzb = iZzb;
                                    } else {
                                        iZze2 = i31;
                                    }
                                    i29 = iZzn8;
                                    j12 += (long) iArrCopyOf[i28];
                                    i28++;
                                    zzafpVar = zzafpVar;
                                    iZze = i715;
                                    i31 = iZze2;
                                    iArrCopyOf2 = iArr121;
                                    zzafkVar = zzafkVar5;
                                    i26 = i37 - 1;
                                    jArrCopyOf = jArr121;
                                    iZzb = iZzb;
                                }
                                long j223 = j13 + ((long) iZze);
                                if (zzenVar3 != null) {
                                    z14 = true;
                                    break;
                                }
                                i36 = i30;
                                while (true) {
                                    if (i36 > 0) {
                                        z14 = true;
                                        break;
                                    }
                                    if (zzenVar3.zzn() != 0) {
                                        z14 = false;
                                        break;
                                    }
                                    zzenVar3.zze();
                                    i36--;
                                }
                                if (i25 != 0) {
                                    i32 = i29;
                                    z15 = z14;
                                    i33 = i25;
                                    i34 = i26;
                                    zzaggVar2 = zzaggVar2;
                                    StringBuilder sbJ13 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                    sbJ13.append(i32);
                                    sbJ13.append(", remainingSamplesInChunk ");
                                    sbJ13.append(i34);
                                    sbJ13.append(", remainingTimestampDeltaChanges ");
                                    sbJ13.append(iZzn);
                                    sbJ13.append(", remainingSamplesAtTimestampOffset ");
                                    sbJ13.append(iZzn7);
                                    if (true != z15) {
                                        str11 = ", ctts invalid";
                                    } else {
                                        str11 = "";
                                    }
                                    sbJ13.append(str11);
                                    zzee.zze(str, sbJ13.toString());
                                } else if (i29 == 0) {
                                    if (i26 != 0) {
                                        if (iZzn == 0) {
                                            if (iZzn7 == 0) {
                                                z15 = z14;
                                                i33 = 0;
                                                i34 = 0;
                                                iZzn = 0;
                                            } else if (z14) {
                                                i33 = 0;
                                                i34 = 0;
                                                iZzn = 0;
                                                z15 = false;
                                                iZzn7 = 0;
                                            } else {
                                                jArrCopyOf = jArrCopyOf;
                                                zzaggVar2 = zzaggVar2;
                                            }
                                            i32 = 0;
                                            zzaggVar2 = zzaggVar2;
                                            StringBuilder sbJ14 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                            sbJ14.append(i32);
                                            sbJ14.append(", remainingSamplesInChunk ");
                                            sbJ14.append(i34);
                                            sbJ14.append(", remainingTimestampDeltaChanges ");
                                            sbJ14.append(iZzn);
                                            sbJ14.append(", remainingSamplesAtTimestampOffset ");
                                            sbJ14.append(iZzn7);
                                            if (true != z15) {
                                                str11 = ", ctts invalid";
                                            } else {
                                                str11 = "";
                                            }
                                            sbJ14.append(str11);
                                            zzee.zze(str, sbJ14.toString());
                                        } else {
                                            i26 = 0;
                                        }
                                    }
                                    i25 = 0;
                                    i32 = 0;
                                    z15 = z14;
                                    i33 = i25;
                                    i34 = i26;
                                    zzaggVar2 = zzaggVar2;
                                    StringBuilder sbJ15 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                    sbJ15.append(i32);
                                    sbJ15.append(", remainingSamplesInChunk ");
                                    sbJ15.append(i34);
                                    sbJ15.append(", remainingTimestampDeltaChanges ");
                                    sbJ15.append(iZzn);
                                    sbJ15.append(", remainingSamplesAtTimestampOffset ");
                                    sbJ15.append(iZzn7);
                                    if (true != z15) {
                                        str11 = ", ctts invalid";
                                    } else {
                                        str11 = "";
                                    }
                                    sbJ15.append(str11);
                                    zzee.zze(str, sbJ15.toString());
                                } else {
                                    i25 = 0;
                                    i32 = i29;
                                    z15 = z14;
                                    i33 = i25;
                                    i34 = i26;
                                    zzaggVar2 = zzaggVar2;
                                    StringBuilder sbJ16 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                    sbJ16.append(i32);
                                    sbJ16.append(", remainingSamplesInChunk ");
                                    sbJ16.append(i34);
                                    sbJ16.append(", remainingTimestampDeltaChanges ");
                                    sbJ16.append(iZzn);
                                    sbJ16.append(", remainingSamplesAtTimestampOffset ");
                                    sbJ16.append(iZzn7);
                                    if (true != z15) {
                                        str11 = ", ctts invalid";
                                    } else {
                                        str11 = "";
                                    }
                                    sbJ16.append(str11);
                                    zzee.zze(str, sbJ16.toString());
                                }
                                jArr3 = jArrCopyOf2;
                                j14 = j223;
                                iZzb = iZzb;
                                iArr = iArrCopyOf2;
                                iArr2 = iArrCopyOf;
                                jArr4 = jArrCopyOf;
                                i35 = i27;
                            }
                            jZzw = zzew.zzw(j14, 1000000L, zzaggVar2.zzc);
                            jArr5 = zzaggVar2.zzh;
                            if (jArr5 == null) {
                                zzew.zzS(jArr3, 1000000L, zzaggVar2.zzc);
                                zzagjVar = new zzagj(zzaggVar2, jArr4, iArr2, i35, jArr3, iArr, jZzw);
                            } else if (jArr5.length == 1) {
                                jArr6 = zzaggVar2.zzh;
                                length = jArr6.length;
                                if (length != 1) {
                                    if (zzaggVar2.zzb == 1) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    iArr3 = new int[length];
                                    iArr4 = new int[length];
                                    jArr7 = zzaggVar2.zzi;
                                    jArr7.getClass();
                                    i40 = 0;
                                    i41 = 0;
                                    z17 = false;
                                    i42 = 0;
                                    while (true) {
                                        jArr8 = zzaggVar2.zzh;
                                        if (i40 < jArr8.length) {
                                            break;
                                            break;
                                        }
                                        long[] jArr1111 = jArr4;
                                        int[] iArr1111112 = iArr2;
                                        j17 = jArr7[i40];
                                        if (j17 != -1) {
                                            boolean z2116 = z17;
                                            i48 = i42;
                                            long jZzw18 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                            i49 = 1;
                                            iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                            iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw18, z16, false);
                                            while (true) {
                                                i50 = iArr3[i40];
                                                i51 = iArr4[i40];
                                                if (i50 >= i51) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr3[i40] = i50 + 1;
                                                i49 = 1;
                                            }
                                            int i8111111 = (i51 - i50) + i41;
                                            if (i48 != i50) {
                                                z20 = true;
                                            } else {
                                                z20 = false;
                                            }
                                            i42 = i51;
                                            i41 = i8111111;
                                            z17 = z2116 | z20;
                                        }
                                        i40++;
                                        jArr4 = jArr1111;
                                        jArr7 = jArr7;
                                        iArr2 = iArr1111112;
                                    }
                                    boolean z2117 = z17;
                                    jArr9 = jArr4;
                                    iArr5 = iArr2;
                                    if (i41 != iZzb) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    z19 = z2117 | z18;
                                    if (z19) {
                                        jArr10 = new long[i41];
                                    } else {
                                        jArr10 = jArr9;
                                    }
                                    if (z19) {
                                        iArr6 = new int[i41];
                                    } else {
                                        iArr6 = iArr5;
                                    }
                                    if (true == z19) {
                                        i35 = 0;
                                    }
                                    if (z19) {
                                        iArr7 = new int[i41];
                                    } else {
                                        iArr7 = iArr;
                                    }
                                    jArr11 = new long[i41];
                                    i43 = 0;
                                    j15 = 0;
                                    i44 = 0;
                                    i45 = i35;
                                    while (i43 < zzaggVar2.zzh.length) {
                                        j16 = zzaggVar2.zzi[i43];
                                        i46 = iArr3[i43];
                                        int[] iArr1111113 = iArr3;
                                        i47 = iArr4[i43];
                                        int[] iArr1111114 = iArr4;
                                        if (z19) {
                                            int i8111112 = i47 - i46;
                                            System.arraycopy(jArr9, i46, jArr10, i44, i8111112);
                                            iArr8 = iArr5;
                                            System.arraycopy(iArr8, i46, iArr6, i44, i8111112);
                                            System.arraycopy(iArr, i46, iArr7, i44, i8111112);
                                        } else {
                                            iArr8 = iArr5;
                                        }
                                        int i8111113 = i45;
                                        while (i46 < i47) {
                                            int i8111114 = i47;
                                            long[] jArr21111 = jArr10;
                                            long[] jArr21112 = jArr3;
                                            int[] iArr1111115 = iArr;
                                            long j2110 = j15;
                                            jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                            if (!z19) {
                                            }
                                            i44++;
                                            i46++;
                                            jArr10 = jArr21111;
                                            j15 = j2110;
                                            jArr3 = jArr21112;
                                            iArr = iArr1111115;
                                            i47 = i8111114;
                                        }
                                        j15 += zzaggVar2.zzh[i43];
                                        i43++;
                                        iArr3 = iArr1111113;
                                        iArr5 = iArr8;
                                        i45 = i8111113;
                                        iArr4 = iArr1111114;
                                    }
                                    zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                } else if (jArr6[0] == 0) {
                                    long[] jArr21113 = zzaggVar2.zzi;
                                    jArr21113.getClass();
                                    j18 = jArr21113[0];
                                    while (i52 < jArr3.length) {
                                        jArr3[i52] = zzew.zzw(jArr3[i52] - j18, 1000000L, zzaggVar2.zzc);
                                    }
                                    zzagjVar = new zzagj(zzaggVar2, jArr4, iArr2, i35, jArr3, iArr, zzew.zzw(j14 - j18, 1000000L, zzaggVar2.zzc));
                                } else {
                                    length = 1;
                                    if (zzaggVar2.zzb == 1) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    iArr3 = new int[length];
                                    iArr4 = new int[length];
                                    jArr7 = zzaggVar2.zzi;
                                    jArr7.getClass();
                                    i40 = 0;
                                    i41 = 0;
                                    z17 = false;
                                    i42 = 0;
                                    while (true) {
                                        jArr8 = zzaggVar2.zzh;
                                        if (i40 < jArr8.length) {
                                            break;
                                            break;
                                        }
                                        long[] jArr1112 = jArr4;
                                        int[] iArr1111116 = iArr2;
                                        j17 = jArr7[i40];
                                        if (j17 != -1) {
                                            boolean z2118 = z17;
                                            i48 = i42;
                                            long jZzw19 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                            i49 = 1;
                                            iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                            iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw19, z16, false);
                                            while (true) {
                                                i50 = iArr3[i40];
                                                i51 = iArr4[i40];
                                                if (i50 >= i51) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr3[i40] = i50 + 1;
                                                i49 = 1;
                                            }
                                            int i8111115 = (i51 - i50) + i41;
                                            if (i48 != i50) {
                                                z20 = true;
                                            } else {
                                                z20 = false;
                                            }
                                            i42 = i51;
                                            i41 = i8111115;
                                            z17 = z2118 | z20;
                                        }
                                        i40++;
                                        jArr4 = jArr1112;
                                        jArr7 = jArr7;
                                        iArr2 = iArr1111116;
                                    }
                                    boolean z2119 = z17;
                                    jArr9 = jArr4;
                                    iArr5 = iArr2;
                                    if (i41 != iZzb) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    z19 = z2119 | z18;
                                    if (z19) {
                                        jArr10 = new long[i41];
                                    } else {
                                        jArr10 = jArr9;
                                    }
                                    if (z19) {
                                        iArr6 = new int[i41];
                                    } else {
                                        iArr6 = iArr5;
                                    }
                                    if (true == z19) {
                                        i35 = 0;
                                    }
                                    if (z19) {
                                        iArr7 = new int[i41];
                                    } else {
                                        iArr7 = iArr;
                                    }
                                    jArr11 = new long[i41];
                                    i43 = 0;
                                    j15 = 0;
                                    i44 = 0;
                                    i45 = i35;
                                    while (i43 < zzaggVar2.zzh.length) {
                                        j16 = zzaggVar2.zzi[i43];
                                        i46 = iArr3[i43];
                                        int[] iArr1111117 = iArr3;
                                        i47 = iArr4[i43];
                                        int[] iArr1111118 = iArr4;
                                        if (z19) {
                                            int i8111116 = i47 - i46;
                                            System.arraycopy(jArr9, i46, jArr10, i44, i8111116);
                                            iArr8 = iArr5;
                                            System.arraycopy(iArr8, i46, iArr6, i44, i8111116);
                                            System.arraycopy(iArr, i46, iArr7, i44, i8111116);
                                        } else {
                                            iArr8 = iArr5;
                                        }
                                        int i8111117 = i45;
                                        while (i46 < i47) {
                                            int i8111118 = i47;
                                            long[] jArr21114 = jArr10;
                                            long[] jArr21115 = jArr3;
                                            int[] iArr1111119 = iArr;
                                            long j2111 = j15;
                                            jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                            if (!z19) {
                                            }
                                            i44++;
                                            i46++;
                                            jArr10 = jArr21114;
                                            j15 = j2111;
                                            jArr3 = jArr21115;
                                            iArr = iArr1111119;
                                            i47 = i8111118;
                                        }
                                        j15 += zzaggVar2.zzh[i43];
                                        i43++;
                                        iArr3 = iArr1111117;
                                        iArr5 = iArr8;
                                        i45 = i8111117;
                                        iArr4 = iArr1111118;
                                    }
                                    zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                }
                            } else {
                                jArr6 = zzaggVar2.zzh;
                                length = jArr6.length;
                                if (length != 1) {
                                    if (zzaggVar2.zzb == 1) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    iArr3 = new int[length];
                                    iArr4 = new int[length];
                                    jArr7 = zzaggVar2.zzi;
                                    jArr7.getClass();
                                    i40 = 0;
                                    i41 = 0;
                                    z17 = false;
                                    i42 = 0;
                                    while (true) {
                                        jArr8 = zzaggVar2.zzh;
                                        if (i40 < jArr8.length) {
                                            break;
                                            break;
                                        }
                                        long[] jArr1113 = jArr4;
                                        int[] iArr11111110 = iArr2;
                                        j17 = jArr7[i40];
                                        if (j17 != -1) {
                                            boolean z21110 = z17;
                                            i48 = i42;
                                            long jZzw110 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                            i49 = 1;
                                            iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                            iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw110, z16, false);
                                            while (true) {
                                                i50 = iArr3[i40];
                                                i51 = iArr4[i40];
                                                if (i50 >= i51) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr3[i40] = i50 + 1;
                                                i49 = 1;
                                            }
                                            int i8111119 = (i51 - i50) + i41;
                                            if (i48 != i50) {
                                                z20 = true;
                                            } else {
                                                z20 = false;
                                            }
                                            i42 = i51;
                                            i41 = i8111119;
                                            z17 = z21110 | z20;
                                        }
                                        i40++;
                                        jArr4 = jArr1113;
                                        jArr7 = jArr7;
                                        iArr2 = iArr11111110;
                                    }
                                    boolean z21111 = z17;
                                    jArr9 = jArr4;
                                    iArr5 = iArr2;
                                    if (i41 != iZzb) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    z19 = z21111 | z18;
                                    if (z19) {
                                        jArr10 = new long[i41];
                                    } else {
                                        jArr10 = jArr9;
                                    }
                                    if (z19) {
                                        iArr6 = new int[i41];
                                    } else {
                                        iArr6 = iArr5;
                                    }
                                    if (true == z19) {
                                        i35 = 0;
                                    }
                                    if (z19) {
                                        iArr7 = new int[i41];
                                    } else {
                                        iArr7 = iArr;
                                    }
                                    jArr11 = new long[i41];
                                    i43 = 0;
                                    j15 = 0;
                                    i44 = 0;
                                    i45 = i35;
                                    while (i43 < zzaggVar2.zzh.length) {
                                        j16 = zzaggVar2.zzi[i43];
                                        i46 = iArr3[i43];
                                        int[] iArr11111111 = iArr3;
                                        i47 = iArr4[i43];
                                        int[] iArr11111112 = iArr4;
                                        if (z19) {
                                            int i81111110 = i47 - i46;
                                            System.arraycopy(jArr9, i46, jArr10, i44, i81111110);
                                            iArr8 = iArr5;
                                            System.arraycopy(iArr8, i46, iArr6, i44, i81111110);
                                            System.arraycopy(iArr, i46, iArr7, i44, i81111110);
                                        } else {
                                            iArr8 = iArr5;
                                        }
                                        int i81111111 = i45;
                                        while (i46 < i47) {
                                            int i81111112 = i47;
                                            long[] jArr21116 = jArr10;
                                            long[] jArr21117 = jArr3;
                                            int[] iArr11111113 = iArr;
                                            long j2112 = j15;
                                            jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                            if (!z19) {
                                            }
                                            i44++;
                                            i46++;
                                            jArr10 = jArr21116;
                                            j15 = j2112;
                                            jArr3 = jArr21117;
                                            iArr = iArr11111113;
                                            i47 = i81111112;
                                        }
                                        j15 += zzaggVar2.zzh[i43];
                                        i43++;
                                        iArr3 = iArr11111111;
                                        iArr5 = iArr8;
                                        i45 = i81111111;
                                        iArr4 = iArr11111112;
                                    }
                                    zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                } else if (jArr6[0] == 0) {
                                    long[] jArr21118 = zzaggVar2.zzi;
                                    jArr21118.getClass();
                                    j18 = jArr21118[0];
                                    while (i52 < jArr3.length) {
                                        jArr3[i52] = zzew.zzw(jArr3[i52] - j18, 1000000L, zzaggVar2.zzc);
                                    }
                                    zzagjVar = new zzagj(zzaggVar2, jArr4, iArr2, i35, jArr3, iArr, zzew.zzw(j14 - j18, 1000000L, zzaggVar2.zzc));
                                } else {
                                    length = 1;
                                    if (zzaggVar2.zzb == 1) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    iArr3 = new int[length];
                                    iArr4 = new int[length];
                                    jArr7 = zzaggVar2.zzi;
                                    jArr7.getClass();
                                    i40 = 0;
                                    i41 = 0;
                                    z17 = false;
                                    i42 = 0;
                                    while (true) {
                                        jArr8 = zzaggVar2.zzh;
                                        if (i40 < jArr8.length) {
                                            break;
                                            break;
                                        }
                                        long[] jArr1114 = jArr4;
                                        int[] iArr11111114 = iArr2;
                                        j17 = jArr7[i40];
                                        if (j17 != -1) {
                                            boolean z21112 = z17;
                                            i48 = i42;
                                            long jZzw111 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                            i49 = 1;
                                            iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                            iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw111, z16, false);
                                            while (true) {
                                                i50 = iArr3[i40];
                                                i51 = iArr4[i40];
                                                if (i50 >= i51) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr3[i40] = i50 + 1;
                                                i49 = 1;
                                            }
                                            int i81111113 = (i51 - i50) + i41;
                                            if (i48 != i50) {
                                                z20 = true;
                                            } else {
                                                z20 = false;
                                            }
                                            i42 = i51;
                                            i41 = i81111113;
                                            z17 = z21112 | z20;
                                        }
                                        i40++;
                                        jArr4 = jArr1114;
                                        jArr7 = jArr7;
                                        iArr2 = iArr11111114;
                                    }
                                    boolean z21113 = z17;
                                    jArr9 = jArr4;
                                    iArr5 = iArr2;
                                    if (i41 != iZzb) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    z19 = z21113 | z18;
                                    if (z19) {
                                        jArr10 = new long[i41];
                                    } else {
                                        jArr10 = jArr9;
                                    }
                                    if (z19) {
                                        iArr6 = new int[i41];
                                    } else {
                                        iArr6 = iArr5;
                                    }
                                    if (true == z19) {
                                        i35 = 0;
                                    }
                                    if (z19) {
                                        iArr7 = new int[i41];
                                    } else {
                                        iArr7 = iArr;
                                    }
                                    jArr11 = new long[i41];
                                    i43 = 0;
                                    j15 = 0;
                                    i44 = 0;
                                    i45 = i35;
                                    while (i43 < zzaggVar2.zzh.length) {
                                        j16 = zzaggVar2.zzi[i43];
                                        i46 = iArr3[i43];
                                        int[] iArr11111115 = iArr3;
                                        i47 = iArr4[i43];
                                        int[] iArr11111116 = iArr4;
                                        if (z19) {
                                            int i81111114 = i47 - i46;
                                            System.arraycopy(jArr9, i46, jArr10, i44, i81111114);
                                            iArr8 = iArr5;
                                            System.arraycopy(iArr8, i46, iArr6, i44, i81111114);
                                            System.arraycopy(iArr, i46, iArr7, i44, i81111114);
                                        } else {
                                            iArr8 = iArr5;
                                        }
                                        int i81111115 = i45;
                                        while (i46 < i47) {
                                            int i81111116 = i47;
                                            long[] jArr21119 = jArr10;
                                            long[] jArr211110 = jArr3;
                                            int[] iArr11111117 = iArr;
                                            long j2113 = j15;
                                            jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                            if (!z19) {
                                            }
                                            i44++;
                                            i46++;
                                            jArr10 = jArr21119;
                                            j15 = j2113;
                                            jArr3 = jArr211110;
                                            iArr = iArr11111117;
                                            i47 = i81111116;
                                        }
                                        j15 += zzaggVar2.zzh[i43];
                                        i43++;
                                        iArr3 = iArr11111115;
                                        iArr5 = iArr8;
                                        i45 = i81111115;
                                        iArr4 = iArr11111116;
                                    }
                                    zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                }
                            }
                        }
                        arrayList3 = arrayList;
                        arrayList3.add(zzagjVar);
                    } else {
                        arrayList3 = arrayList;
                    }
                }
                zzaggVar = null;
                zzaggVar2 = (zzagg) zzfnjVar.apply(zzaggVar);
                if (zzaggVar2 != null) {
                    zzafh zzafhVarZza8 = zzafhVar2.zza(1835297121);
                    zzafhVarZza8.getClass();
                    zzafh zzafhVarZza9 = zzafhVarZza8.zza(1835626086);
                    zzafhVarZza9.getClass();
                    zzafhVarZza = zzafhVarZza9.zza(1937007212);
                    zzafhVarZza.getClass();
                    zzafiVarZzb = zzafhVarZza.zzb(1937011578);
                    if (zzafiVarZzb != null) {
                        zzafpVar = new zzafo(zzafiVarZzb, zzaggVar2.zzf);
                    } else {
                        zzafiVarZzb2 = zzafhVarZza.zzb(1937013298);
                        if (zzafiVarZzb2 != null) {
                            throw zzbu.zza("Track has no sample table size information", null);
                        }
                        zzafpVar = new zzafp(zzafiVarZzb2);
                    }
                    iZzb = zzafpVar.zzb();
                    if (iZzb == 0) {
                        zzagjVar = new zzagj(zzaggVar2, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                    } else {
                        zzafiVarZzb3 = zzafhVarZza.zzb(1937007471);
                        if (zzafiVarZzb3 == null) {
                            zzafiVarZzb3 = zzafhVarZza.zzb(1668232756);
                            zzafiVarZzb3.getClass();
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        zzen zzenVar9 = zzafiVarZzb3.zza;
                        zzafi zzafiVarZzb13 = zzafhVarZza.zzb(1937011555);
                        zzafiVarZzb13.getClass();
                        zzen zzenVar10 = zzafiVarZzb13.zza;
                        zzafi zzafiVarZzb14 = zzafhVarZza.zzb(1937011827);
                        zzafiVarZzb14.getClass();
                        zzenVar = zzafiVarZzb14.zza;
                        zzafiVarZzb4 = zzafhVarZza.zzb(1937011571);
                        if (zzafiVarZzb4 != null) {
                            zzenVar2 = zzafiVarZzb4.zza;
                        } else {
                            zzenVar2 = null;
                        }
                        zzafiVarZzb5 = zzafhVarZza.zzb(1668576371);
                        if (zzafiVarZzb5 != null) {
                            zzenVar3 = zzafiVarZzb5.zza;
                        } else {
                            zzenVar3 = null;
                        }
                        zzafkVar = new zzafk(zzenVar10, zzenVar9, z13);
                        zzenVar.zzF(12);
                        iZzn = zzenVar.zzn() + i54;
                        iZzn2 = zzenVar.zzn();
                        iZzn3 = zzenVar.zzn();
                        if (zzenVar3 != null) {
                            zzenVar3.zzF(12);
                            iZzn4 = zzenVar3.zzn();
                        } else {
                            iZzn4 = 0;
                        }
                        if (zzenVar2 != null) {
                            zzenVar2.zzF(12);
                            iZzn5 = zzenVar2.zzn();
                            if (iZzn5 > 0) {
                                iZzn6 = zzenVar2.zzn() - 1;
                            } else {
                                zzenVar2 = null;
                            }
                            iZza = zzafpVar.zza();
                            String str18 = zzaggVar2.zzf.zzm;
                            if (iZza != i54) {
                                jArrCopyOf = new long[iZzb];
                                iArrCopyOf = new int[iZzb];
                                jArrCopyOf2 = new long[iZzb];
                                i25 = iZzn5;
                                iArrCopyOf2 = new int[iZzb];
                                i26 = 0;
                                iZzn7 = 0;
                                j12 = 0;
                                j13 = 0;
                                i27 = 0;
                                i28 = 0;
                                iZze = 0;
                                i29 = iZzn2;
                                i30 = iZzn4;
                                i31 = iZzn3;
                                while (true) {
                                    if (i28 < iZzb) {
                                        i29 = i29;
                                        break;
                                    }
                                    zZza = true;
                                    while (true) {
                                        if (i26 != 0) {
                                            i37 = i26;
                                            break;
                                        }
                                        zZza = zzafkVar.zza();
                                        if (zZza) {
                                            i37 = 0;
                                            break;
                                        }
                                        int i716 = i29;
                                        long j224 = zzafkVar.zzd;
                                        i26 = zzafkVar.zzc;
                                        j12 = j224;
                                        i29 = i716;
                                        i31 = i31;
                                        iZzb = iZzb;
                                    }
                                    if (!zZza) {
                                        zzee.zze(str, "Unexpected end of chunk data");
                                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i28);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i28);
                                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i28);
                                        iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i28);
                                        iZzb = i28;
                                        break;
                                    }
                                    i38 = i30;
                                    if (zzenVar3 != null) {
                                        while (iZzn7 == 0) {
                                            if (i38 > 0) {
                                                iZzn7 = 0;
                                                break;
                                            }
                                            i38--;
                                            iZzn7 = zzenVar3.zzn();
                                            iZze = zzenVar3.zze();
                                        }
                                        iZzn7--;
                                    }
                                    int i717 = iZze;
                                    jArrCopyOf[i28] = j12;
                                    long[] jArr122 = jArrCopyOf;
                                    iZzc = zzafpVar.zzc();
                                    iArrCopyOf[i28] = iZzc;
                                    if (iZzc > i27) {
                                        i27 = iZzc;
                                    }
                                    zzafk zzafkVar6 = zzafkVar;
                                    i30 = i38;
                                    jArrCopyOf2[i28] = j13 + ((long) i717);
                                    if (zzenVar2 == null) {
                                        i39 = 1;
                                    } else {
                                        i39 = 0;
                                    }
                                    iArrCopyOf2[i28] = i39;
                                    if (i28 == iZzn6) {
                                        iArrCopyOf2[i28] = 1;
                                        i25--;
                                        if (i25 > 0) {
                                            zzenVar2.getClass();
                                            iZzn6 = zzenVar2.zzn() - 1;
                                        }
                                    }
                                    int[] iArr122 = iArrCopyOf2;
                                    j13 += (long) i31;
                                    iZzn8 = i29 - 1;
                                    if (iZzn8 == 0) {
                                        if (iZzn > 0) {
                                            iZzn8 = zzenVar.zzn();
                                            iZze2 = zzenVar.zze();
                                            iZzn--;
                                        } else {
                                            iZze2 = i31;
                                            i29 = 0;
                                        }
                                        j12 += (long) iArrCopyOf[i28];
                                        i28++;
                                        zzafpVar = zzafpVar;
                                        iZze = i717;
                                        i31 = iZze2;
                                        iArrCopyOf2 = iArr122;
                                        zzafkVar = zzafkVar6;
                                        i26 = i37 - 1;
                                        jArrCopyOf = jArr122;
                                        iZzb = iZzb;
                                    } else {
                                        iZze2 = i31;
                                    }
                                    i29 = iZzn8;
                                    j12 += (long) iArrCopyOf[i28];
                                    i28++;
                                    zzafpVar = zzafpVar;
                                    iZze = i717;
                                    i31 = iZze2;
                                    iArrCopyOf2 = iArr122;
                                    zzafkVar = zzafkVar6;
                                    i26 = i37 - 1;
                                    jArrCopyOf = jArr122;
                                    iZzb = iZzb;
                                }
                                long j225 = j13 + ((long) iZze);
                                if (zzenVar3 != null) {
                                    z14 = true;
                                    break;
                                }
                                i36 = i30;
                                while (true) {
                                    if (i36 > 0) {
                                        z14 = true;
                                        break;
                                    }
                                    if (zzenVar3.zzn() != 0) {
                                        z14 = false;
                                        break;
                                    }
                                    zzenVar3.zze();
                                    i36--;
                                }
                                if (i25 != 0) {
                                    i32 = i29;
                                    z15 = z14;
                                    i33 = i25;
                                    i34 = i26;
                                    zzaggVar2 = zzaggVar2;
                                    StringBuilder sbJ17 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                    sbJ17.append(i32);
                                    sbJ17.append(", remainingSamplesInChunk ");
                                    sbJ17.append(i34);
                                    sbJ17.append(", remainingTimestampDeltaChanges ");
                                    sbJ17.append(iZzn);
                                    sbJ17.append(", remainingSamplesAtTimestampOffset ");
                                    sbJ17.append(iZzn7);
                                    if (true != z15) {
                                        str11 = ", ctts invalid";
                                    } else {
                                        str11 = "";
                                    }
                                    sbJ17.append(str11);
                                    zzee.zze(str, sbJ17.toString());
                                } else if (i29 == 0) {
                                    if (i26 != 0) {
                                        if (iZzn == 0) {
                                            if (iZzn7 == 0) {
                                                z15 = z14;
                                                i33 = 0;
                                                i34 = 0;
                                                iZzn = 0;
                                            } else if (z14) {
                                                i33 = 0;
                                                i34 = 0;
                                                iZzn = 0;
                                                z15 = false;
                                                iZzn7 = 0;
                                            } else {
                                                jArrCopyOf = jArrCopyOf;
                                                zzaggVar2 = zzaggVar2;
                                            }
                                            i32 = 0;
                                            zzaggVar2 = zzaggVar2;
                                            StringBuilder sbJ18 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                            sbJ18.append(i32);
                                            sbJ18.append(", remainingSamplesInChunk ");
                                            sbJ18.append(i34);
                                            sbJ18.append(", remainingTimestampDeltaChanges ");
                                            sbJ18.append(iZzn);
                                            sbJ18.append(", remainingSamplesAtTimestampOffset ");
                                            sbJ18.append(iZzn7);
                                            if (true != z15) {
                                                str11 = ", ctts invalid";
                                            } else {
                                                str11 = "";
                                            }
                                            sbJ18.append(str11);
                                            zzee.zze(str, sbJ18.toString());
                                        } else {
                                            i26 = 0;
                                        }
                                    }
                                    i25 = 0;
                                    i32 = 0;
                                    z15 = z14;
                                    i33 = i25;
                                    i34 = i26;
                                    zzaggVar2 = zzaggVar2;
                                    StringBuilder sbJ19 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                    sbJ19.append(i32);
                                    sbJ19.append(", remainingSamplesInChunk ");
                                    sbJ19.append(i34);
                                    sbJ19.append(", remainingTimestampDeltaChanges ");
                                    sbJ19.append(iZzn);
                                    sbJ19.append(", remainingSamplesAtTimestampOffset ");
                                    sbJ19.append(iZzn7);
                                    if (true != z15) {
                                        str11 = ", ctts invalid";
                                    } else {
                                        str11 = "";
                                    }
                                    sbJ19.append(str11);
                                    zzee.zze(str, sbJ19.toString());
                                } else {
                                    i25 = 0;
                                    i32 = i29;
                                    z15 = z14;
                                    i33 = i25;
                                    i34 = i26;
                                    zzaggVar2 = zzaggVar2;
                                    StringBuilder sbJ110 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                    sbJ110.append(i32);
                                    sbJ110.append(", remainingSamplesInChunk ");
                                    sbJ110.append(i34);
                                    sbJ110.append(", remainingTimestampDeltaChanges ");
                                    sbJ110.append(iZzn);
                                    sbJ110.append(", remainingSamplesAtTimestampOffset ");
                                    sbJ110.append(iZzn7);
                                    if (true != z15) {
                                        str11 = ", ctts invalid";
                                    } else {
                                        str11 = "";
                                    }
                                    sbJ110.append(str11);
                                    zzee.zze(str, sbJ110.toString());
                                }
                                jArr3 = jArrCopyOf2;
                                j14 = j225;
                                iZzb = iZzb;
                                iArr = iArrCopyOf2;
                                iArr2 = iArrCopyOf;
                                jArr4 = jArrCopyOf;
                                i35 = i27;
                            } else {
                                jArrCopyOf = new long[iZzb];
                                iArrCopyOf = new int[iZzb];
                                jArrCopyOf2 = new long[iZzb];
                                i25 = iZzn5;
                                iArrCopyOf2 = new int[iZzb];
                                i26 = 0;
                                iZzn7 = 0;
                                j12 = 0;
                                j13 = 0;
                                i27 = 0;
                                i28 = 0;
                                iZze = 0;
                                i29 = iZzn2;
                                i30 = iZzn4;
                                i31 = iZzn3;
                                while (true) {
                                    if (i28 < iZzb) {
                                        i29 = i29;
                                        break;
                                    }
                                    zZza = true;
                                    while (true) {
                                        if (i26 != 0) {
                                            i37 = i26;
                                            break;
                                        }
                                        zZza = zzafkVar.zza();
                                        if (zZza) {
                                            i37 = 0;
                                            break;
                                        }
                                        int i718 = i29;
                                        long j226 = zzafkVar.zzd;
                                        i26 = zzafkVar.zzc;
                                        j12 = j226;
                                        i29 = i718;
                                        i31 = i31;
                                        iZzb = iZzb;
                                    }
                                    if (!zZza) {
                                        zzee.zze(str, "Unexpected end of chunk data");
                                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i28);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i28);
                                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i28);
                                        iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i28);
                                        iZzb = i28;
                                        break;
                                    }
                                    i38 = i30;
                                    if (zzenVar3 != null) {
                                        while (iZzn7 == 0) {
                                            if (i38 > 0) {
                                                iZzn7 = 0;
                                                break;
                                            }
                                            i38--;
                                            iZzn7 = zzenVar3.zzn();
                                            iZze = zzenVar3.zze();
                                        }
                                        iZzn7--;
                                    }
                                    int i719 = iZze;
                                    jArrCopyOf[i28] = j12;
                                    long[] jArr123 = jArrCopyOf;
                                    iZzc = zzafpVar.zzc();
                                    iArrCopyOf[i28] = iZzc;
                                    if (iZzc > i27) {
                                        i27 = iZzc;
                                    }
                                    zzafk zzafkVar7 = zzafkVar;
                                    i30 = i38;
                                    jArrCopyOf2[i28] = j13 + ((long) i719);
                                    if (zzenVar2 == null) {
                                        i39 = 1;
                                    } else {
                                        i39 = 0;
                                    }
                                    iArrCopyOf2[i28] = i39;
                                    if (i28 == iZzn6) {
                                        iArrCopyOf2[i28] = 1;
                                        i25--;
                                        if (i25 > 0) {
                                            zzenVar2.getClass();
                                            iZzn6 = zzenVar2.zzn() - 1;
                                        }
                                    }
                                    int[] iArr123 = iArrCopyOf2;
                                    j13 += (long) i31;
                                    iZzn8 = i29 - 1;
                                    if (iZzn8 == 0) {
                                        if (iZzn > 0) {
                                            iZzn8 = zzenVar.zzn();
                                            iZze2 = zzenVar.zze();
                                            iZzn--;
                                        } else {
                                            iZze2 = i31;
                                            i29 = 0;
                                        }
                                        j12 += (long) iArrCopyOf[i28];
                                        i28++;
                                        zzafpVar = zzafpVar;
                                        iZze = i719;
                                        i31 = iZze2;
                                        iArrCopyOf2 = iArr123;
                                        zzafkVar = zzafkVar7;
                                        i26 = i37 - 1;
                                        jArrCopyOf = jArr123;
                                        iZzb = iZzb;
                                    } else {
                                        iZze2 = i31;
                                    }
                                    i29 = iZzn8;
                                    j12 += (long) iArrCopyOf[i28];
                                    i28++;
                                    zzafpVar = zzafpVar;
                                    iZze = i719;
                                    i31 = iZze2;
                                    iArrCopyOf2 = iArr123;
                                    zzafkVar = zzafkVar7;
                                    i26 = i37 - 1;
                                    jArrCopyOf = jArr123;
                                    iZzb = iZzb;
                                }
                                long j227 = j13 + ((long) iZze);
                                if (zzenVar3 != null) {
                                    z14 = true;
                                    break;
                                }
                                i36 = i30;
                                while (true) {
                                    if (i36 > 0) {
                                        z14 = true;
                                        break;
                                    }
                                    if (zzenVar3.zzn() != 0) {
                                        z14 = false;
                                        break;
                                    }
                                    zzenVar3.zze();
                                    i36--;
                                }
                                if (i25 != 0) {
                                    i32 = i29;
                                    z15 = z14;
                                    i33 = i25;
                                    i34 = i26;
                                    zzaggVar2 = zzaggVar2;
                                    StringBuilder sbJ111 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                    sbJ111.append(i32);
                                    sbJ111.append(", remainingSamplesInChunk ");
                                    sbJ111.append(i34);
                                    sbJ111.append(", remainingTimestampDeltaChanges ");
                                    sbJ111.append(iZzn);
                                    sbJ111.append(", remainingSamplesAtTimestampOffset ");
                                    sbJ111.append(iZzn7);
                                    if (true != z15) {
                                        str11 = ", ctts invalid";
                                    } else {
                                        str11 = "";
                                    }
                                    sbJ111.append(str11);
                                    zzee.zze(str, sbJ111.toString());
                                } else if (i29 == 0) {
                                    if (i26 != 0) {
                                        if (iZzn == 0) {
                                            if (iZzn7 == 0) {
                                                z15 = z14;
                                                i33 = 0;
                                                i34 = 0;
                                                iZzn = 0;
                                            } else if (z14) {
                                                i33 = 0;
                                                i34 = 0;
                                                iZzn = 0;
                                                z15 = false;
                                                iZzn7 = 0;
                                            } else {
                                                jArrCopyOf = jArrCopyOf;
                                                zzaggVar2 = zzaggVar2;
                                            }
                                            i32 = 0;
                                            zzaggVar2 = zzaggVar2;
                                            StringBuilder sbJ112 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                            sbJ112.append(i32);
                                            sbJ112.append(", remainingSamplesInChunk ");
                                            sbJ112.append(i34);
                                            sbJ112.append(", remainingTimestampDeltaChanges ");
                                            sbJ112.append(iZzn);
                                            sbJ112.append(", remainingSamplesAtTimestampOffset ");
                                            sbJ112.append(iZzn7);
                                            if (true != z15) {
                                                str11 = ", ctts invalid";
                                            } else {
                                                str11 = "";
                                            }
                                            sbJ112.append(str11);
                                            zzee.zze(str, sbJ112.toString());
                                        } else {
                                            i26 = 0;
                                        }
                                    }
                                    i25 = 0;
                                    i32 = 0;
                                    z15 = z14;
                                    i33 = i25;
                                    i34 = i26;
                                    zzaggVar2 = zzaggVar2;
                                    StringBuilder sbJ113 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                    sbJ113.append(i32);
                                    sbJ113.append(", remainingSamplesInChunk ");
                                    sbJ113.append(i34);
                                    sbJ113.append(", remainingTimestampDeltaChanges ");
                                    sbJ113.append(iZzn);
                                    sbJ113.append(", remainingSamplesAtTimestampOffset ");
                                    sbJ113.append(iZzn7);
                                    if (true != z15) {
                                        str11 = ", ctts invalid";
                                    } else {
                                        str11 = "";
                                    }
                                    sbJ113.append(str11);
                                    zzee.zze(str, sbJ113.toString());
                                } else {
                                    i25 = 0;
                                    i32 = i29;
                                    z15 = z14;
                                    i33 = i25;
                                    i34 = i26;
                                    zzaggVar2 = zzaggVar2;
                                    StringBuilder sbJ114 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                    sbJ114.append(i32);
                                    sbJ114.append(", remainingSamplesInChunk ");
                                    sbJ114.append(i34);
                                    sbJ114.append(", remainingTimestampDeltaChanges ");
                                    sbJ114.append(iZzn);
                                    sbJ114.append(", remainingSamplesAtTimestampOffset ");
                                    sbJ114.append(iZzn7);
                                    if (true != z15) {
                                        str11 = ", ctts invalid";
                                    } else {
                                        str11 = "";
                                    }
                                    sbJ114.append(str11);
                                    zzee.zze(str, sbJ114.toString());
                                }
                                jArr3 = jArrCopyOf2;
                                j14 = j227;
                                iZzb = iZzb;
                                iArr = iArrCopyOf2;
                                iArr2 = iArrCopyOf;
                                jArr4 = jArrCopyOf;
                                i35 = i27;
                            }
                            jZzw = zzew.zzw(j14, 1000000L, zzaggVar2.zzc);
                            jArr5 = zzaggVar2.zzh;
                            if (jArr5 == null) {
                                zzew.zzS(jArr3, 1000000L, zzaggVar2.zzc);
                                zzagjVar = new zzagj(zzaggVar2, jArr4, iArr2, i35, jArr3, iArr, jZzw);
                            } else if (jArr5.length == 1) {
                                jArr6 = zzaggVar2.zzh;
                                length = jArr6.length;
                                if (length != 1) {
                                    if (zzaggVar2.zzb == 1) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    iArr3 = new int[length];
                                    iArr4 = new int[length];
                                    jArr7 = zzaggVar2.zzi;
                                    jArr7.getClass();
                                    i40 = 0;
                                    i41 = 0;
                                    z17 = false;
                                    i42 = 0;
                                    while (true) {
                                        jArr8 = zzaggVar2.zzh;
                                        if (i40 < jArr8.length) {
                                            break;
                                            break;
                                        }
                                        long[] jArr1115 = jArr4;
                                        int[] iArr11111118 = iArr2;
                                        j17 = jArr7[i40];
                                        if (j17 != -1) {
                                            boolean z21114 = z17;
                                            i48 = i42;
                                            long jZzw112 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                            i49 = 1;
                                            iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                            iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw112, z16, false);
                                            while (true) {
                                                i50 = iArr3[i40];
                                                i51 = iArr4[i40];
                                                if (i50 >= i51) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr3[i40] = i50 + 1;
                                                i49 = 1;
                                            }
                                            int i81111117 = (i51 - i50) + i41;
                                            if (i48 != i50) {
                                                z20 = true;
                                            } else {
                                                z20 = false;
                                            }
                                            i42 = i51;
                                            i41 = i81111117;
                                            z17 = z21114 | z20;
                                        }
                                        i40++;
                                        jArr4 = jArr1115;
                                        jArr7 = jArr7;
                                        iArr2 = iArr11111118;
                                    }
                                    boolean z21115 = z17;
                                    jArr9 = jArr4;
                                    iArr5 = iArr2;
                                    if (i41 != iZzb) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    z19 = z21115 | z18;
                                    if (z19) {
                                        jArr10 = new long[i41];
                                    } else {
                                        jArr10 = jArr9;
                                    }
                                    if (z19) {
                                        iArr6 = new int[i41];
                                    } else {
                                        iArr6 = iArr5;
                                    }
                                    if (true == z19) {
                                        i35 = 0;
                                    }
                                    if (z19) {
                                        iArr7 = new int[i41];
                                    } else {
                                        iArr7 = iArr;
                                    }
                                    jArr11 = new long[i41];
                                    i43 = 0;
                                    j15 = 0;
                                    i44 = 0;
                                    i45 = i35;
                                    while (i43 < zzaggVar2.zzh.length) {
                                        j16 = zzaggVar2.zzi[i43];
                                        i46 = iArr3[i43];
                                        int[] iArr11111119 = iArr3;
                                        i47 = iArr4[i43];
                                        int[] iArr111111110 = iArr4;
                                        if (z19) {
                                            int i81111118 = i47 - i46;
                                            System.arraycopy(jArr9, i46, jArr10, i44, i81111118);
                                            iArr8 = iArr5;
                                            System.arraycopy(iArr8, i46, iArr6, i44, i81111118);
                                            System.arraycopy(iArr, i46, iArr7, i44, i81111118);
                                        } else {
                                            iArr8 = iArr5;
                                        }
                                        int i81111119 = i45;
                                        while (i46 < i47) {
                                            int i811111110 = i47;
                                            long[] jArr211111 = jArr10;
                                            long[] jArr211112 = jArr3;
                                            int[] iArr111111111 = iArr;
                                            long j2114 = j15;
                                            jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                            if (!z19) {
                                            }
                                            i44++;
                                            i46++;
                                            jArr10 = jArr211111;
                                            j15 = j2114;
                                            jArr3 = jArr211112;
                                            iArr = iArr111111111;
                                            i47 = i811111110;
                                        }
                                        j15 += zzaggVar2.zzh[i43];
                                        i43++;
                                        iArr3 = iArr11111119;
                                        iArr5 = iArr8;
                                        i45 = i81111119;
                                        iArr4 = iArr111111110;
                                    }
                                    zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                } else if (jArr6[0] == 0) {
                                    long[] jArr211113 = zzaggVar2.zzi;
                                    jArr211113.getClass();
                                    j18 = jArr211113[0];
                                    while (i52 < jArr3.length) {
                                        jArr3[i52] = zzew.zzw(jArr3[i52] - j18, 1000000L, zzaggVar2.zzc);
                                    }
                                    zzagjVar = new zzagj(zzaggVar2, jArr4, iArr2, i35, jArr3, iArr, zzew.zzw(j14 - j18, 1000000L, zzaggVar2.zzc));
                                } else {
                                    length = 1;
                                    if (zzaggVar2.zzb == 1) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    iArr3 = new int[length];
                                    iArr4 = new int[length];
                                    jArr7 = zzaggVar2.zzi;
                                    jArr7.getClass();
                                    i40 = 0;
                                    i41 = 0;
                                    z17 = false;
                                    i42 = 0;
                                    while (true) {
                                        jArr8 = zzaggVar2.zzh;
                                        if (i40 < jArr8.length) {
                                            break;
                                            break;
                                        }
                                        long[] jArr1116 = jArr4;
                                        int[] iArr111111112 = iArr2;
                                        j17 = jArr7[i40];
                                        if (j17 != -1) {
                                            boolean z21116 = z17;
                                            i48 = i42;
                                            long jZzw113 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                            i49 = 1;
                                            iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                            iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw113, z16, false);
                                            while (true) {
                                                i50 = iArr3[i40];
                                                i51 = iArr4[i40];
                                                if (i50 >= i51) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr3[i40] = i50 + 1;
                                                i49 = 1;
                                            }
                                            int i811111111 = (i51 - i50) + i41;
                                            if (i48 != i50) {
                                                z20 = true;
                                            } else {
                                                z20 = false;
                                            }
                                            i42 = i51;
                                            i41 = i811111111;
                                            z17 = z21116 | z20;
                                        }
                                        i40++;
                                        jArr4 = jArr1116;
                                        jArr7 = jArr7;
                                        iArr2 = iArr111111112;
                                    }
                                    boolean z21117 = z17;
                                    jArr9 = jArr4;
                                    iArr5 = iArr2;
                                    if (i41 != iZzb) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    z19 = z21117 | z18;
                                    if (z19) {
                                        jArr10 = new long[i41];
                                    } else {
                                        jArr10 = jArr9;
                                    }
                                    if (z19) {
                                        iArr6 = new int[i41];
                                    } else {
                                        iArr6 = iArr5;
                                    }
                                    if (true == z19) {
                                        i35 = 0;
                                    }
                                    if (z19) {
                                        iArr7 = new int[i41];
                                    } else {
                                        iArr7 = iArr;
                                    }
                                    jArr11 = new long[i41];
                                    i43 = 0;
                                    j15 = 0;
                                    i44 = 0;
                                    i45 = i35;
                                    while (i43 < zzaggVar2.zzh.length) {
                                        j16 = zzaggVar2.zzi[i43];
                                        i46 = iArr3[i43];
                                        int[] iArr111111113 = iArr3;
                                        i47 = iArr4[i43];
                                        int[] iArr111111114 = iArr4;
                                        if (z19) {
                                            int i811111112 = i47 - i46;
                                            System.arraycopy(jArr9, i46, jArr10, i44, i811111112);
                                            iArr8 = iArr5;
                                            System.arraycopy(iArr8, i46, iArr6, i44, i811111112);
                                            System.arraycopy(iArr, i46, iArr7, i44, i811111112);
                                        } else {
                                            iArr8 = iArr5;
                                        }
                                        int i811111113 = i45;
                                        while (i46 < i47) {
                                            int i811111114 = i47;
                                            long[] jArr211114 = jArr10;
                                            long[] jArr211115 = jArr3;
                                            int[] iArr111111115 = iArr;
                                            long j2115 = j15;
                                            jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                            if (!z19) {
                                            }
                                            i44++;
                                            i46++;
                                            jArr10 = jArr211114;
                                            j15 = j2115;
                                            jArr3 = jArr211115;
                                            iArr = iArr111111115;
                                            i47 = i811111114;
                                        }
                                        j15 += zzaggVar2.zzh[i43];
                                        i43++;
                                        iArr3 = iArr111111113;
                                        iArr5 = iArr8;
                                        i45 = i811111113;
                                        iArr4 = iArr111111114;
                                    }
                                    zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                }
                            } else {
                                jArr6 = zzaggVar2.zzh;
                                length = jArr6.length;
                                if (length != 1) {
                                    if (zzaggVar2.zzb == 1) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    iArr3 = new int[length];
                                    iArr4 = new int[length];
                                    jArr7 = zzaggVar2.zzi;
                                    jArr7.getClass();
                                    i40 = 0;
                                    i41 = 0;
                                    z17 = false;
                                    i42 = 0;
                                    while (true) {
                                        jArr8 = zzaggVar2.zzh;
                                        if (i40 < jArr8.length) {
                                            break;
                                            break;
                                        }
                                        long[] jArr1117 = jArr4;
                                        int[] iArr111111116 = iArr2;
                                        j17 = jArr7[i40];
                                        if (j17 != -1) {
                                            boolean z21118 = z17;
                                            i48 = i42;
                                            long jZzw114 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                            i49 = 1;
                                            iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                            iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw114, z16, false);
                                            while (true) {
                                                i50 = iArr3[i40];
                                                i51 = iArr4[i40];
                                                if (i50 >= i51) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr3[i40] = i50 + 1;
                                                i49 = 1;
                                            }
                                            int i811111115 = (i51 - i50) + i41;
                                            if (i48 != i50) {
                                                z20 = true;
                                            } else {
                                                z20 = false;
                                            }
                                            i42 = i51;
                                            i41 = i811111115;
                                            z17 = z21118 | z20;
                                        }
                                        i40++;
                                        jArr4 = jArr1117;
                                        jArr7 = jArr7;
                                        iArr2 = iArr111111116;
                                    }
                                    boolean z21119 = z17;
                                    jArr9 = jArr4;
                                    iArr5 = iArr2;
                                    if (i41 != iZzb) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    z19 = z21119 | z18;
                                    if (z19) {
                                        jArr10 = new long[i41];
                                    } else {
                                        jArr10 = jArr9;
                                    }
                                    if (z19) {
                                        iArr6 = new int[i41];
                                    } else {
                                        iArr6 = iArr5;
                                    }
                                    if (true == z19) {
                                        i35 = 0;
                                    }
                                    if (z19) {
                                        iArr7 = new int[i41];
                                    } else {
                                        iArr7 = iArr;
                                    }
                                    jArr11 = new long[i41];
                                    i43 = 0;
                                    j15 = 0;
                                    i44 = 0;
                                    i45 = i35;
                                    while (i43 < zzaggVar2.zzh.length) {
                                        j16 = zzaggVar2.zzi[i43];
                                        i46 = iArr3[i43];
                                        int[] iArr111111117 = iArr3;
                                        i47 = iArr4[i43];
                                        int[] iArr111111118 = iArr4;
                                        if (z19) {
                                            int i811111116 = i47 - i46;
                                            System.arraycopy(jArr9, i46, jArr10, i44, i811111116);
                                            iArr8 = iArr5;
                                            System.arraycopy(iArr8, i46, iArr6, i44, i811111116);
                                            System.arraycopy(iArr, i46, iArr7, i44, i811111116);
                                        } else {
                                            iArr8 = iArr5;
                                        }
                                        int i811111117 = i45;
                                        while (i46 < i47) {
                                            int i811111118 = i47;
                                            long[] jArr211116 = jArr10;
                                            long[] jArr211117 = jArr3;
                                            int[] iArr111111119 = iArr;
                                            long j2116 = j15;
                                            jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                            if (!z19) {
                                            }
                                            i44++;
                                            i46++;
                                            jArr10 = jArr211116;
                                            j15 = j2116;
                                            jArr3 = jArr211117;
                                            iArr = iArr111111119;
                                            i47 = i811111118;
                                        }
                                        j15 += zzaggVar2.zzh[i43];
                                        i43++;
                                        iArr3 = iArr111111117;
                                        iArr5 = iArr8;
                                        i45 = i811111117;
                                        iArr4 = iArr111111118;
                                    }
                                    zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                } else if (jArr6[0] == 0) {
                                    long[] jArr211118 = zzaggVar2.zzi;
                                    jArr211118.getClass();
                                    j18 = jArr211118[0];
                                    while (i52 < jArr3.length) {
                                        jArr3[i52] = zzew.zzw(jArr3[i52] - j18, 1000000L, zzaggVar2.zzc);
                                    }
                                    zzagjVar = new zzagj(zzaggVar2, jArr4, iArr2, i35, jArr3, iArr, zzew.zzw(j14 - j18, 1000000L, zzaggVar2.zzc));
                                } else {
                                    length = 1;
                                    if (zzaggVar2.zzb == 1) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    iArr3 = new int[length];
                                    iArr4 = new int[length];
                                    jArr7 = zzaggVar2.zzi;
                                    jArr7.getClass();
                                    i40 = 0;
                                    i41 = 0;
                                    z17 = false;
                                    i42 = 0;
                                    while (true) {
                                        jArr8 = zzaggVar2.zzh;
                                        if (i40 < jArr8.length) {
                                            break;
                                            break;
                                        }
                                        long[] jArr1118 = jArr4;
                                        int[] iArr1111111110 = iArr2;
                                        j17 = jArr7[i40];
                                        if (j17 != -1) {
                                            boolean z211110 = z17;
                                            i48 = i42;
                                            long jZzw115 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                            i49 = 1;
                                            iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                            iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw115, z16, false);
                                            while (true) {
                                                i50 = iArr3[i40];
                                                i51 = iArr4[i40];
                                                if (i50 >= i51) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr3[i40] = i50 + 1;
                                                i49 = 1;
                                            }
                                            int i811111119 = (i51 - i50) + i41;
                                            if (i48 != i50) {
                                                z20 = true;
                                            } else {
                                                z20 = false;
                                            }
                                            i42 = i51;
                                            i41 = i811111119;
                                            z17 = z211110 | z20;
                                        }
                                        i40++;
                                        jArr4 = jArr1118;
                                        jArr7 = jArr7;
                                        iArr2 = iArr1111111110;
                                    }
                                    boolean z211111 = z17;
                                    jArr9 = jArr4;
                                    iArr5 = iArr2;
                                    if (i41 != iZzb) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    z19 = z211111 | z18;
                                    if (z19) {
                                        jArr10 = new long[i41];
                                    } else {
                                        jArr10 = jArr9;
                                    }
                                    if (z19) {
                                        iArr6 = new int[i41];
                                    } else {
                                        iArr6 = iArr5;
                                    }
                                    if (true == z19) {
                                        i35 = 0;
                                    }
                                    if (z19) {
                                        iArr7 = new int[i41];
                                    } else {
                                        iArr7 = iArr;
                                    }
                                    jArr11 = new long[i41];
                                    i43 = 0;
                                    j15 = 0;
                                    i44 = 0;
                                    i45 = i35;
                                    while (i43 < zzaggVar2.zzh.length) {
                                        j16 = zzaggVar2.zzi[i43];
                                        i46 = iArr3[i43];
                                        int[] iArr1111111111 = iArr3;
                                        i47 = iArr4[i43];
                                        int[] iArr1111111112 = iArr4;
                                        if (z19) {
                                            int i8111111110 = i47 - i46;
                                            System.arraycopy(jArr9, i46, jArr10, i44, i8111111110);
                                            iArr8 = iArr5;
                                            System.arraycopy(iArr8, i46, iArr6, i44, i8111111110);
                                            System.arraycopy(iArr, i46, iArr7, i44, i8111111110);
                                        } else {
                                            iArr8 = iArr5;
                                        }
                                        int i8111111111 = i45;
                                        while (i46 < i47) {
                                            int i8111111112 = i47;
                                            long[] jArr211119 = jArr10;
                                            long[] jArr2111110 = jArr3;
                                            int[] iArr1111111113 = iArr;
                                            long j2117 = j15;
                                            jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                            if (!z19) {
                                            }
                                            i44++;
                                            i46++;
                                            jArr10 = jArr211119;
                                            j15 = j2117;
                                            jArr3 = jArr2111110;
                                            iArr = iArr1111111113;
                                            i47 = i8111111112;
                                        }
                                        j15 += zzaggVar2.zzh[i43];
                                        i43++;
                                        iArr3 = iArr1111111111;
                                        iArr5 = iArr8;
                                        i45 = i8111111111;
                                        iArr4 = iArr1111111112;
                                    }
                                    zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                                }
                            }
                        } else {
                            iZzn5 = 0;
                        }
                        iZzn6 = -1;
                        iZza = zzafpVar.zza();
                        String str19 = zzaggVar2.zzf.zzm;
                        if (iZza != i54) {
                            jArrCopyOf = new long[iZzb];
                            iArrCopyOf = new int[iZzb];
                            jArrCopyOf2 = new long[iZzb];
                            i25 = iZzn5;
                            iArrCopyOf2 = new int[iZzb];
                            i26 = 0;
                            iZzn7 = 0;
                            j12 = 0;
                            j13 = 0;
                            i27 = 0;
                            i28 = 0;
                            iZze = 0;
                            i29 = iZzn2;
                            i30 = iZzn4;
                            i31 = iZzn3;
                            while (true) {
                                if (i28 < iZzb) {
                                    i29 = i29;
                                    break;
                                }
                                zZza = true;
                                while (true) {
                                    if (i26 != 0) {
                                        i37 = i26;
                                        break;
                                    }
                                    zZza = zzafkVar.zza();
                                    if (zZza) {
                                        i37 = 0;
                                        break;
                                    }
                                    int i7110 = i29;
                                    long j228 = zzafkVar.zzd;
                                    i26 = zzafkVar.zzc;
                                    j12 = j228;
                                    i29 = i7110;
                                    i31 = i31;
                                    iZzb = iZzb;
                                }
                                if (!zZza) {
                                    zzee.zze(str, "Unexpected end of chunk data");
                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i28);
                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i28);
                                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i28);
                                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i28);
                                    iZzb = i28;
                                    break;
                                }
                                i38 = i30;
                                if (zzenVar3 != null) {
                                    while (iZzn7 == 0) {
                                        if (i38 > 0) {
                                            iZzn7 = 0;
                                            break;
                                        }
                                        i38--;
                                        iZzn7 = zzenVar3.zzn();
                                        iZze = zzenVar3.zze();
                                    }
                                    iZzn7--;
                                }
                                int i7111 = iZze;
                                jArrCopyOf[i28] = j12;
                                long[] jArr124 = jArrCopyOf;
                                iZzc = zzafpVar.zzc();
                                iArrCopyOf[i28] = iZzc;
                                if (iZzc > i27) {
                                    i27 = iZzc;
                                }
                                zzafk zzafkVar8 = zzafkVar;
                                i30 = i38;
                                jArrCopyOf2[i28] = j13 + ((long) i7111);
                                if (zzenVar2 == null) {
                                    i39 = 1;
                                } else {
                                    i39 = 0;
                                }
                                iArrCopyOf2[i28] = i39;
                                if (i28 == iZzn6) {
                                    iArrCopyOf2[i28] = 1;
                                    i25--;
                                    if (i25 > 0) {
                                        zzenVar2.getClass();
                                        iZzn6 = zzenVar2.zzn() - 1;
                                    }
                                }
                                int[] iArr124 = iArrCopyOf2;
                                j13 += (long) i31;
                                iZzn8 = i29 - 1;
                                if (iZzn8 == 0) {
                                    if (iZzn > 0) {
                                        iZzn8 = zzenVar.zzn();
                                        iZze2 = zzenVar.zze();
                                        iZzn--;
                                    } else {
                                        iZze2 = i31;
                                        i29 = 0;
                                    }
                                    j12 += (long) iArrCopyOf[i28];
                                    i28++;
                                    zzafpVar = zzafpVar;
                                    iZze = i7111;
                                    i31 = iZze2;
                                    iArrCopyOf2 = iArr124;
                                    zzafkVar = zzafkVar8;
                                    i26 = i37 - 1;
                                    jArrCopyOf = jArr124;
                                    iZzb = iZzb;
                                } else {
                                    iZze2 = i31;
                                }
                                i29 = iZzn8;
                                j12 += (long) iArrCopyOf[i28];
                                i28++;
                                zzafpVar = zzafpVar;
                                iZze = i7111;
                                i31 = iZze2;
                                iArrCopyOf2 = iArr124;
                                zzafkVar = zzafkVar8;
                                i26 = i37 - 1;
                                jArrCopyOf = jArr124;
                                iZzb = iZzb;
                            }
                            long j229 = j13 + ((long) iZze);
                            if (zzenVar3 != null) {
                                z14 = true;
                                break;
                            }
                            i36 = i30;
                            while (true) {
                                if (i36 > 0) {
                                    z14 = true;
                                    break;
                                }
                                if (zzenVar3.zzn() != 0) {
                                    z14 = false;
                                    break;
                                }
                                zzenVar3.zze();
                                i36--;
                            }
                            if (i25 != 0) {
                                i32 = i29;
                                z15 = z14;
                                i33 = i25;
                                i34 = i26;
                                zzaggVar2 = zzaggVar2;
                                StringBuilder sbJ115 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                sbJ115.append(i32);
                                sbJ115.append(", remainingSamplesInChunk ");
                                sbJ115.append(i34);
                                sbJ115.append(", remainingTimestampDeltaChanges ");
                                sbJ115.append(iZzn);
                                sbJ115.append(", remainingSamplesAtTimestampOffset ");
                                sbJ115.append(iZzn7);
                                if (true != z15) {
                                    str11 = ", ctts invalid";
                                } else {
                                    str11 = "";
                                }
                                sbJ115.append(str11);
                                zzee.zze(str, sbJ115.toString());
                            } else if (i29 == 0) {
                                if (i26 != 0) {
                                    if (iZzn == 0) {
                                        if (iZzn7 == 0) {
                                            z15 = z14;
                                            i33 = 0;
                                            i34 = 0;
                                            iZzn = 0;
                                        } else if (z14) {
                                            i33 = 0;
                                            i34 = 0;
                                            iZzn = 0;
                                            z15 = false;
                                            iZzn7 = 0;
                                        } else {
                                            jArrCopyOf = jArrCopyOf;
                                            zzaggVar2 = zzaggVar2;
                                        }
                                        i32 = 0;
                                        zzaggVar2 = zzaggVar2;
                                        StringBuilder sbJ116 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                        sbJ116.append(i32);
                                        sbJ116.append(", remainingSamplesInChunk ");
                                        sbJ116.append(i34);
                                        sbJ116.append(", remainingTimestampDeltaChanges ");
                                        sbJ116.append(iZzn);
                                        sbJ116.append(", remainingSamplesAtTimestampOffset ");
                                        sbJ116.append(iZzn7);
                                        if (true != z15) {
                                            str11 = ", ctts invalid";
                                        } else {
                                            str11 = "";
                                        }
                                        sbJ116.append(str11);
                                        zzee.zze(str, sbJ116.toString());
                                    } else {
                                        i26 = 0;
                                    }
                                }
                                i25 = 0;
                                i32 = 0;
                                z15 = z14;
                                i33 = i25;
                                i34 = i26;
                                zzaggVar2 = zzaggVar2;
                                StringBuilder sbJ117 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                sbJ117.append(i32);
                                sbJ117.append(", remainingSamplesInChunk ");
                                sbJ117.append(i34);
                                sbJ117.append(", remainingTimestampDeltaChanges ");
                                sbJ117.append(iZzn);
                                sbJ117.append(", remainingSamplesAtTimestampOffset ");
                                sbJ117.append(iZzn7);
                                if (true != z15) {
                                    str11 = ", ctts invalid";
                                } else {
                                    str11 = "";
                                }
                                sbJ117.append(str11);
                                zzee.zze(str, sbJ117.toString());
                            } else {
                                i25 = 0;
                                i32 = i29;
                                z15 = z14;
                                i33 = i25;
                                i34 = i26;
                                zzaggVar2 = zzaggVar2;
                                StringBuilder sbJ118 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                sbJ118.append(i32);
                                sbJ118.append(", remainingSamplesInChunk ");
                                sbJ118.append(i34);
                                sbJ118.append(", remainingTimestampDeltaChanges ");
                                sbJ118.append(iZzn);
                                sbJ118.append(", remainingSamplesAtTimestampOffset ");
                                sbJ118.append(iZzn7);
                                if (true != z15) {
                                    str11 = ", ctts invalid";
                                } else {
                                    str11 = "";
                                }
                                sbJ118.append(str11);
                                zzee.zze(str, sbJ118.toString());
                            }
                            jArr3 = jArrCopyOf2;
                            j14 = j229;
                            iZzb = iZzb;
                            iArr = iArrCopyOf2;
                            iArr2 = iArrCopyOf;
                            jArr4 = jArrCopyOf;
                            i35 = i27;
                        } else {
                            jArrCopyOf = new long[iZzb];
                            iArrCopyOf = new int[iZzb];
                            jArrCopyOf2 = new long[iZzb];
                            i25 = iZzn5;
                            iArrCopyOf2 = new int[iZzb];
                            i26 = 0;
                            iZzn7 = 0;
                            j12 = 0;
                            j13 = 0;
                            i27 = 0;
                            i28 = 0;
                            iZze = 0;
                            i29 = iZzn2;
                            i30 = iZzn4;
                            i31 = iZzn3;
                            while (true) {
                                if (i28 < iZzb) {
                                    i29 = i29;
                                    break;
                                }
                                zZza = true;
                                while (true) {
                                    if (i26 != 0) {
                                        i37 = i26;
                                        break;
                                    }
                                    zZza = zzafkVar.zza();
                                    if (zZza) {
                                        i37 = 0;
                                        break;
                                    }
                                    int i7112 = i29;
                                    long j2210 = zzafkVar.zzd;
                                    i26 = zzafkVar.zzc;
                                    j12 = j2210;
                                    i29 = i7112;
                                    i31 = i31;
                                    iZzb = iZzb;
                                }
                                if (!zZza) {
                                    zzee.zze(str, "Unexpected end of chunk data");
                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i28);
                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i28);
                                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i28);
                                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i28);
                                    iZzb = i28;
                                    break;
                                }
                                i38 = i30;
                                if (zzenVar3 != null) {
                                    while (iZzn7 == 0) {
                                        if (i38 > 0) {
                                            iZzn7 = 0;
                                            break;
                                        }
                                        i38--;
                                        iZzn7 = zzenVar3.zzn();
                                        iZze = zzenVar3.zze();
                                    }
                                    iZzn7--;
                                }
                                int i7113 = iZze;
                                jArrCopyOf[i28] = j12;
                                long[] jArr125 = jArrCopyOf;
                                iZzc = zzafpVar.zzc();
                                iArrCopyOf[i28] = iZzc;
                                if (iZzc > i27) {
                                    i27 = iZzc;
                                }
                                zzafk zzafkVar9 = zzafkVar;
                                i30 = i38;
                                jArrCopyOf2[i28] = j13 + ((long) i7113);
                                if (zzenVar2 == null) {
                                    i39 = 1;
                                } else {
                                    i39 = 0;
                                }
                                iArrCopyOf2[i28] = i39;
                                if (i28 == iZzn6) {
                                    iArrCopyOf2[i28] = 1;
                                    i25--;
                                    if (i25 > 0) {
                                        zzenVar2.getClass();
                                        iZzn6 = zzenVar2.zzn() - 1;
                                    }
                                }
                                int[] iArr125 = iArrCopyOf2;
                                j13 += (long) i31;
                                iZzn8 = i29 - 1;
                                if (iZzn8 == 0) {
                                    if (iZzn > 0) {
                                        iZzn8 = zzenVar.zzn();
                                        iZze2 = zzenVar.zze();
                                        iZzn--;
                                    } else {
                                        iZze2 = i31;
                                        i29 = 0;
                                    }
                                    j12 += (long) iArrCopyOf[i28];
                                    i28++;
                                    zzafpVar = zzafpVar;
                                    iZze = i7113;
                                    i31 = iZze2;
                                    iArrCopyOf2 = iArr125;
                                    zzafkVar = zzafkVar9;
                                    i26 = i37 - 1;
                                    jArrCopyOf = jArr125;
                                    iZzb = iZzb;
                                } else {
                                    iZze2 = i31;
                                }
                                i29 = iZzn8;
                                j12 += (long) iArrCopyOf[i28];
                                i28++;
                                zzafpVar = zzafpVar;
                                iZze = i7113;
                                i31 = iZze2;
                                iArrCopyOf2 = iArr125;
                                zzafkVar = zzafkVar9;
                                i26 = i37 - 1;
                                jArrCopyOf = jArr125;
                                iZzb = iZzb;
                            }
                            long j2211 = j13 + ((long) iZze);
                            if (zzenVar3 != null) {
                                z14 = true;
                                break;
                            }
                            i36 = i30;
                            while (true) {
                                if (i36 > 0) {
                                    z14 = true;
                                    break;
                                }
                                if (zzenVar3.zzn() != 0) {
                                    z14 = false;
                                    break;
                                }
                                zzenVar3.zze();
                                i36--;
                            }
                            if (i25 != 0) {
                                i32 = i29;
                                z15 = z14;
                                i33 = i25;
                                i34 = i26;
                                zzaggVar2 = zzaggVar2;
                                StringBuilder sbJ119 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                sbJ119.append(i32);
                                sbJ119.append(", remainingSamplesInChunk ");
                                sbJ119.append(i34);
                                sbJ119.append(", remainingTimestampDeltaChanges ");
                                sbJ119.append(iZzn);
                                sbJ119.append(", remainingSamplesAtTimestampOffset ");
                                sbJ119.append(iZzn7);
                                if (true != z15) {
                                    str11 = ", ctts invalid";
                                } else {
                                    str11 = "";
                                }
                                sbJ119.append(str11);
                                zzee.zze(str, sbJ119.toString());
                            } else if (i29 == 0) {
                                if (i26 != 0) {
                                    if (iZzn == 0) {
                                        if (iZzn7 == 0) {
                                            z15 = z14;
                                            i33 = 0;
                                            i34 = 0;
                                            iZzn = 0;
                                        } else if (z14) {
                                            i33 = 0;
                                            i34 = 0;
                                            iZzn = 0;
                                            z15 = false;
                                            iZzn7 = 0;
                                        } else {
                                            jArrCopyOf = jArrCopyOf;
                                            zzaggVar2 = zzaggVar2;
                                        }
                                        i32 = 0;
                                        zzaggVar2 = zzaggVar2;
                                        StringBuilder sbJ1110 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                        sbJ1110.append(i32);
                                        sbJ1110.append(", remainingSamplesInChunk ");
                                        sbJ1110.append(i34);
                                        sbJ1110.append(", remainingTimestampDeltaChanges ");
                                        sbJ1110.append(iZzn);
                                        sbJ1110.append(", remainingSamplesAtTimestampOffset ");
                                        sbJ1110.append(iZzn7);
                                        if (true != z15) {
                                            str11 = ", ctts invalid";
                                        } else {
                                            str11 = "";
                                        }
                                        sbJ1110.append(str11);
                                        zzee.zze(str, sbJ1110.toString());
                                    } else {
                                        i26 = 0;
                                    }
                                }
                                i25 = 0;
                                i32 = 0;
                                z15 = z14;
                                i33 = i25;
                                i34 = i26;
                                zzaggVar2 = zzaggVar2;
                                StringBuilder sbJ1111 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                sbJ1111.append(i32);
                                sbJ1111.append(", remainingSamplesInChunk ");
                                sbJ1111.append(i34);
                                sbJ1111.append(", remainingTimestampDeltaChanges ");
                                sbJ1111.append(iZzn);
                                sbJ1111.append(", remainingSamplesAtTimestampOffset ");
                                sbJ1111.append(iZzn7);
                                if (true != z15) {
                                    str11 = ", ctts invalid";
                                } else {
                                    str11 = "";
                                }
                                sbJ1111.append(str11);
                                zzee.zze(str, sbJ1111.toString());
                            } else {
                                i25 = 0;
                                i32 = i29;
                                z15 = z14;
                                i33 = i25;
                                i34 = i26;
                                zzaggVar2 = zzaggVar2;
                                StringBuilder sbJ1112 = a.a.j("Inconsistent stbl box for track ", zzaggVar2.zza, ": remainingSynchronizationSamples ", i33, ", remainingSamplesAtTimestampDelta ");
                                sbJ1112.append(i32);
                                sbJ1112.append(", remainingSamplesInChunk ");
                                sbJ1112.append(i34);
                                sbJ1112.append(", remainingTimestampDeltaChanges ");
                                sbJ1112.append(iZzn);
                                sbJ1112.append(", remainingSamplesAtTimestampOffset ");
                                sbJ1112.append(iZzn7);
                                if (true != z15) {
                                    str11 = ", ctts invalid";
                                } else {
                                    str11 = "";
                                }
                                sbJ1112.append(str11);
                                zzee.zze(str, sbJ1112.toString());
                            }
                            jArr3 = jArrCopyOf2;
                            j14 = j2211;
                            iZzb = iZzb;
                            iArr = iArrCopyOf2;
                            iArr2 = iArrCopyOf;
                            jArr4 = jArrCopyOf;
                            i35 = i27;
                        }
                        jZzw = zzew.zzw(j14, 1000000L, zzaggVar2.zzc);
                        jArr5 = zzaggVar2.zzh;
                        if (jArr5 == null) {
                            zzew.zzS(jArr3, 1000000L, zzaggVar2.zzc);
                            zzagjVar = new zzagj(zzaggVar2, jArr4, iArr2, i35, jArr3, iArr, jZzw);
                        } else if (jArr5.length == 1) {
                            jArr6 = zzaggVar2.zzh;
                            length = jArr6.length;
                            if (length != 1) {
                                if (zzaggVar2.zzb == 1) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                iArr3 = new int[length];
                                iArr4 = new int[length];
                                jArr7 = zzaggVar2.zzi;
                                jArr7.getClass();
                                i40 = 0;
                                i41 = 0;
                                z17 = false;
                                i42 = 0;
                                while (true) {
                                    jArr8 = zzaggVar2.zzh;
                                    if (i40 < jArr8.length) {
                                        break;
                                        break;
                                    }
                                    long[] jArr1119 = jArr4;
                                    int[] iArr1111111114 = iArr2;
                                    j17 = jArr7[i40];
                                    if (j17 != -1) {
                                        boolean z211112 = z17;
                                        i48 = i42;
                                        long jZzw116 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                        i49 = 1;
                                        iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                        iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw116, z16, false);
                                        while (true) {
                                            i50 = iArr3[i40];
                                            i51 = iArr4[i40];
                                            if (i50 >= i51) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr3[i40] = i50 + 1;
                                            i49 = 1;
                                        }
                                        int i8111111113 = (i51 - i50) + i41;
                                        if (i48 != i50) {
                                            z20 = true;
                                        } else {
                                            z20 = false;
                                        }
                                        i42 = i51;
                                        i41 = i8111111113;
                                        z17 = z211112 | z20;
                                    }
                                    i40++;
                                    jArr4 = jArr1119;
                                    jArr7 = jArr7;
                                    iArr2 = iArr1111111114;
                                }
                                boolean z211113 = z17;
                                jArr9 = jArr4;
                                iArr5 = iArr2;
                                if (i41 != iZzb) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                z19 = z211113 | z18;
                                if (z19) {
                                    jArr10 = new long[i41];
                                } else {
                                    jArr10 = jArr9;
                                }
                                if (z19) {
                                    iArr6 = new int[i41];
                                } else {
                                    iArr6 = iArr5;
                                }
                                if (true == z19) {
                                    i35 = 0;
                                }
                                if (z19) {
                                    iArr7 = new int[i41];
                                } else {
                                    iArr7 = iArr;
                                }
                                jArr11 = new long[i41];
                                i43 = 0;
                                j15 = 0;
                                i44 = 0;
                                i45 = i35;
                                while (i43 < zzaggVar2.zzh.length) {
                                    j16 = zzaggVar2.zzi[i43];
                                    i46 = iArr3[i43];
                                    int[] iArr1111111115 = iArr3;
                                    i47 = iArr4[i43];
                                    int[] iArr1111111116 = iArr4;
                                    if (z19) {
                                        int i8111111114 = i47 - i46;
                                        System.arraycopy(jArr9, i46, jArr10, i44, i8111111114);
                                        iArr8 = iArr5;
                                        System.arraycopy(iArr8, i46, iArr6, i44, i8111111114);
                                        System.arraycopy(iArr, i46, iArr7, i44, i8111111114);
                                    } else {
                                        iArr8 = iArr5;
                                    }
                                    int i8111111115 = i45;
                                    while (i46 < i47) {
                                        int i8111111116 = i47;
                                        long[] jArr2111111 = jArr10;
                                        long[] jArr2111112 = jArr3;
                                        int[] iArr1111111117 = iArr;
                                        long j2118 = j15;
                                        jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                        if (!z19) {
                                        }
                                        i44++;
                                        i46++;
                                        jArr10 = jArr2111111;
                                        j15 = j2118;
                                        jArr3 = jArr2111112;
                                        iArr = iArr1111111117;
                                        i47 = i8111111116;
                                    }
                                    j15 += zzaggVar2.zzh[i43];
                                    i43++;
                                    iArr3 = iArr1111111115;
                                    iArr5 = iArr8;
                                    i45 = i8111111115;
                                    iArr4 = iArr1111111116;
                                }
                                zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                            } else if (jArr6[0] == 0) {
                                long[] jArr2111113 = zzaggVar2.zzi;
                                jArr2111113.getClass();
                                j18 = jArr2111113[0];
                                while (i52 < jArr3.length) {
                                    jArr3[i52] = zzew.zzw(jArr3[i52] - j18, 1000000L, zzaggVar2.zzc);
                                }
                                zzagjVar = new zzagj(zzaggVar2, jArr4, iArr2, i35, jArr3, iArr, zzew.zzw(j14 - j18, 1000000L, zzaggVar2.zzc));
                            } else {
                                length = 1;
                                if (zzaggVar2.zzb == 1) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                iArr3 = new int[length];
                                iArr4 = new int[length];
                                jArr7 = zzaggVar2.zzi;
                                jArr7.getClass();
                                i40 = 0;
                                i41 = 0;
                                z17 = false;
                                i42 = 0;
                                while (true) {
                                    jArr8 = zzaggVar2.zzh;
                                    if (i40 < jArr8.length) {
                                        break;
                                        break;
                                    }
                                    long[] jArr11110 = jArr4;
                                    int[] iArr1111111118 = iArr2;
                                    j17 = jArr7[i40];
                                    if (j17 != -1) {
                                        boolean z211114 = z17;
                                        i48 = i42;
                                        long jZzw117 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                        i49 = 1;
                                        iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                        iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw117, z16, false);
                                        while (true) {
                                            i50 = iArr3[i40];
                                            i51 = iArr4[i40];
                                            if (i50 >= i51) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr3[i40] = i50 + 1;
                                            i49 = 1;
                                        }
                                        int i8111111117 = (i51 - i50) + i41;
                                        if (i48 != i50) {
                                            z20 = true;
                                        } else {
                                            z20 = false;
                                        }
                                        i42 = i51;
                                        i41 = i8111111117;
                                        z17 = z211114 | z20;
                                    }
                                    i40++;
                                    jArr4 = jArr11110;
                                    jArr7 = jArr7;
                                    iArr2 = iArr1111111118;
                                }
                                boolean z211115 = z17;
                                jArr9 = jArr4;
                                iArr5 = iArr2;
                                if (i41 != iZzb) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                z19 = z211115 | z18;
                                if (z19) {
                                    jArr10 = new long[i41];
                                } else {
                                    jArr10 = jArr9;
                                }
                                if (z19) {
                                    iArr6 = new int[i41];
                                } else {
                                    iArr6 = iArr5;
                                }
                                if (true == z19) {
                                    i35 = 0;
                                }
                                if (z19) {
                                    iArr7 = new int[i41];
                                } else {
                                    iArr7 = iArr;
                                }
                                jArr11 = new long[i41];
                                i43 = 0;
                                j15 = 0;
                                i44 = 0;
                                i45 = i35;
                                while (i43 < zzaggVar2.zzh.length) {
                                    j16 = zzaggVar2.zzi[i43];
                                    i46 = iArr3[i43];
                                    int[] iArr1111111119 = iArr3;
                                    i47 = iArr4[i43];
                                    int[] iArr11111111110 = iArr4;
                                    if (z19) {
                                        int i8111111118 = i47 - i46;
                                        System.arraycopy(jArr9, i46, jArr10, i44, i8111111118);
                                        iArr8 = iArr5;
                                        System.arraycopy(iArr8, i46, iArr6, i44, i8111111118);
                                        System.arraycopy(iArr, i46, iArr7, i44, i8111111118);
                                    } else {
                                        iArr8 = iArr5;
                                    }
                                    int i8111111119 = i45;
                                    while (i46 < i47) {
                                        int i81111111110 = i47;
                                        long[] jArr2111114 = jArr10;
                                        long[] jArr2111115 = jArr3;
                                        int[] iArr11111111111 = iArr;
                                        long j2119 = j15;
                                        jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                        if (!z19) {
                                        }
                                        i44++;
                                        i46++;
                                        jArr10 = jArr2111114;
                                        j15 = j2119;
                                        jArr3 = jArr2111115;
                                        iArr = iArr11111111111;
                                        i47 = i81111111110;
                                    }
                                    j15 += zzaggVar2.zzh[i43];
                                    i43++;
                                    iArr3 = iArr1111111119;
                                    iArr5 = iArr8;
                                    i45 = i8111111119;
                                    iArr4 = iArr11111111110;
                                }
                                zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                            }
                        } else {
                            jArr6 = zzaggVar2.zzh;
                            length = jArr6.length;
                            if (length != 1) {
                                if (zzaggVar2.zzb == 1) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                iArr3 = new int[length];
                                iArr4 = new int[length];
                                jArr7 = zzaggVar2.zzi;
                                jArr7.getClass();
                                i40 = 0;
                                i41 = 0;
                                z17 = false;
                                i42 = 0;
                                while (true) {
                                    jArr8 = zzaggVar2.zzh;
                                    if (i40 < jArr8.length) {
                                        break;
                                        break;
                                    }
                                    long[] jArr11111 = jArr4;
                                    int[] iArr11111111112 = iArr2;
                                    j17 = jArr7[i40];
                                    if (j17 != -1) {
                                        boolean z211116 = z17;
                                        i48 = i42;
                                        long jZzw118 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                        i49 = 1;
                                        iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                        iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw118, z16, false);
                                        while (true) {
                                            i50 = iArr3[i40];
                                            i51 = iArr4[i40];
                                            if (i50 >= i51) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr3[i40] = i50 + 1;
                                            i49 = 1;
                                        }
                                        int i81111111111 = (i51 - i50) + i41;
                                        if (i48 != i50) {
                                            z20 = true;
                                        } else {
                                            z20 = false;
                                        }
                                        i42 = i51;
                                        i41 = i81111111111;
                                        z17 = z211116 | z20;
                                    }
                                    i40++;
                                    jArr4 = jArr11111;
                                    jArr7 = jArr7;
                                    iArr2 = iArr11111111112;
                                }
                                boolean z211117 = z17;
                                jArr9 = jArr4;
                                iArr5 = iArr2;
                                if (i41 != iZzb) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                z19 = z211117 | z18;
                                if (z19) {
                                    jArr10 = new long[i41];
                                } else {
                                    jArr10 = jArr9;
                                }
                                if (z19) {
                                    iArr6 = new int[i41];
                                } else {
                                    iArr6 = iArr5;
                                }
                                if (true == z19) {
                                    i35 = 0;
                                }
                                if (z19) {
                                    iArr7 = new int[i41];
                                } else {
                                    iArr7 = iArr;
                                }
                                jArr11 = new long[i41];
                                i43 = 0;
                                j15 = 0;
                                i44 = 0;
                                i45 = i35;
                                while (i43 < zzaggVar2.zzh.length) {
                                    j16 = zzaggVar2.zzi[i43];
                                    i46 = iArr3[i43];
                                    int[] iArr11111111113 = iArr3;
                                    i47 = iArr4[i43];
                                    int[] iArr11111111114 = iArr4;
                                    if (z19) {
                                        int i81111111112 = i47 - i46;
                                        System.arraycopy(jArr9, i46, jArr10, i44, i81111111112);
                                        iArr8 = iArr5;
                                        System.arraycopy(iArr8, i46, iArr6, i44, i81111111112);
                                        System.arraycopy(iArr, i46, iArr7, i44, i81111111112);
                                    } else {
                                        iArr8 = iArr5;
                                    }
                                    int i81111111113 = i45;
                                    while (i46 < i47) {
                                        int i81111111114 = i47;
                                        long[] jArr2111116 = jArr10;
                                        long[] jArr2111117 = jArr3;
                                        int[] iArr11111111115 = iArr;
                                        long j21110 = j15;
                                        jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                        if (!z19) {
                                        }
                                        i44++;
                                        i46++;
                                        jArr10 = jArr2111116;
                                        j15 = j21110;
                                        jArr3 = jArr2111117;
                                        iArr = iArr11111111115;
                                        i47 = i81111111114;
                                    }
                                    j15 += zzaggVar2.zzh[i43];
                                    i43++;
                                    iArr3 = iArr11111111113;
                                    iArr5 = iArr8;
                                    i45 = i81111111113;
                                    iArr4 = iArr11111111114;
                                }
                                zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                            } else if (jArr6[0] == 0) {
                                long[] jArr2111118 = zzaggVar2.zzi;
                                jArr2111118.getClass();
                                j18 = jArr2111118[0];
                                while (i52 < jArr3.length) {
                                    jArr3[i52] = zzew.zzw(jArr3[i52] - j18, 1000000L, zzaggVar2.zzc);
                                }
                                zzagjVar = new zzagj(zzaggVar2, jArr4, iArr2, i35, jArr3, iArr, zzew.zzw(j14 - j18, 1000000L, zzaggVar2.zzc));
                            } else {
                                length = 1;
                                if (zzaggVar2.zzb == 1) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                iArr3 = new int[length];
                                iArr4 = new int[length];
                                jArr7 = zzaggVar2.zzi;
                                jArr7.getClass();
                                i40 = 0;
                                i41 = 0;
                                z17 = false;
                                i42 = 0;
                                while (true) {
                                    jArr8 = zzaggVar2.zzh;
                                    if (i40 < jArr8.length) {
                                        break;
                                        break;
                                    }
                                    long[] jArr11112 = jArr4;
                                    int[] iArr11111111116 = iArr2;
                                    j17 = jArr7[i40];
                                    if (j17 != -1) {
                                        boolean z211118 = z17;
                                        i48 = i42;
                                        long jZzw119 = zzew.zzw(jArr8[i40], zzaggVar2.zzc, zzaggVar2.zzd);
                                        i49 = 1;
                                        iArr3[i40] = zzew.zzd(jArr3, j17, true, true);
                                        iArr4[i40] = zzew.zzb(jArr3, j17 + jZzw119, z16, false);
                                        while (true) {
                                            i50 = iArr3[i40];
                                            i51 = iArr4[i40];
                                            if (i50 >= i51) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr3[i40] = i50 + 1;
                                            i49 = 1;
                                        }
                                        int i81111111115 = (i51 - i50) + i41;
                                        if (i48 != i50) {
                                            z20 = true;
                                        } else {
                                            z20 = false;
                                        }
                                        i42 = i51;
                                        i41 = i81111111115;
                                        z17 = z211118 | z20;
                                    }
                                    i40++;
                                    jArr4 = jArr11112;
                                    jArr7 = jArr7;
                                    iArr2 = iArr11111111116;
                                }
                                boolean z211119 = z17;
                                jArr9 = jArr4;
                                iArr5 = iArr2;
                                if (i41 != iZzb) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                z19 = z211119 | z18;
                                if (z19) {
                                    jArr10 = new long[i41];
                                } else {
                                    jArr10 = jArr9;
                                }
                                if (z19) {
                                    iArr6 = new int[i41];
                                } else {
                                    iArr6 = iArr5;
                                }
                                if (true == z19) {
                                    i35 = 0;
                                }
                                if (z19) {
                                    iArr7 = new int[i41];
                                } else {
                                    iArr7 = iArr;
                                }
                                jArr11 = new long[i41];
                                i43 = 0;
                                j15 = 0;
                                i44 = 0;
                                i45 = i35;
                                while (i43 < zzaggVar2.zzh.length) {
                                    j16 = zzaggVar2.zzi[i43];
                                    i46 = iArr3[i43];
                                    int[] iArr11111111117 = iArr3;
                                    i47 = iArr4[i43];
                                    int[] iArr11111111118 = iArr4;
                                    if (z19) {
                                        int i81111111116 = i47 - i46;
                                        System.arraycopy(jArr9, i46, jArr10, i44, i81111111116);
                                        iArr8 = iArr5;
                                        System.arraycopy(iArr8, i46, iArr6, i44, i81111111116);
                                        System.arraycopy(iArr, i46, iArr7, i44, i81111111116);
                                    } else {
                                        iArr8 = iArr5;
                                    }
                                    int i81111111117 = i45;
                                    while (i46 < i47) {
                                        int i81111111118 = i47;
                                        long[] jArr2111119 = jArr10;
                                        long[] jArr21111110 = jArr3;
                                        int[] iArr11111111119 = iArr;
                                        long j21111 = j15;
                                        jArr11[i44] = zzew.zzw(j15, 1000000L, zzaggVar2.zzd) + zzew.zzw(Math.max(0L, jArr3[i46] - j16), 1000000L, zzaggVar2.zzc);
                                        if (!z19) {
                                        }
                                        i44++;
                                        i46++;
                                        jArr10 = jArr2111119;
                                        j15 = j21111;
                                        jArr3 = jArr21111110;
                                        iArr = iArr11111111119;
                                        i47 = i81111111118;
                                    }
                                    j15 += zzaggVar2.zzh[i43];
                                    i43++;
                                    iArr3 = iArr11111111117;
                                    iArr5 = iArr8;
                                    i45 = i81111111117;
                                    iArr4 = iArr11111111118;
                                }
                                zzagjVar = new zzagj(zzaggVar2, jArr10, iArr6, i45, jArr11, iArr7, zzew.zzw(j15, 1000000L, zzaggVar2.zzd));
                            }
                        }
                    }
                    arrayList3 = arrayList;
                    arrayList3.add(zzagjVar);
                } else {
                    arrayList3 = arrayList;
                }
            }
            i53 = i11 + 1;
            arrayList4 = arrayList3;
        }
        return arrayList4;
    }

    public static void zzd(zzen zzenVar) {
        int iZzc = zzenVar.zzc();
        zzenVar.zzG(4);
        if (zzenVar.zze() != 1751411826) {
            iZzc += 4;
        }
        zzenVar.zzF(iZzc);
    }

    private static int zze(int i10) {
        if (i10 == 1936684398) {
            return 1;
        }
        if (i10 == 1986618469) {
            return 2;
        }
        if (i10 == 1952807028 || i10 == 1935832172 || i10 == 1937072756 || i10 == 1668047728) {
            return 3;
        }
        return i10 == 1835365473 ? 5 : -1;
    }

    private static int zzf(zzen zzenVar) {
        int iZzk = zzenVar.zzk();
        int i10 = iZzk & ShapeTypes.VERTICAL_SCROLL;
        while ((iZzk & 128) == 128) {
            iZzk = zzenVar.zzk();
            i10 = (i10 << 7) | (iZzk & ShapeTypes.VERTICAL_SCROLL);
        }
        return i10;
    }

    private static int zzg(zzen zzenVar) {
        zzenVar.zzF(16);
        return zzenVar.zze();
    }

    private static Pair zzh(zzafh zzafhVar) {
        zzafi zzafiVarZzb = zzafhVar.zzb(1701606260);
        if (zzafiVarZzb == null) {
            return null;
        }
        zzen zzenVar = zzafiVarZzb.zza;
        zzenVar.zzF(8);
        int iZze = zzafj.zze(zzenVar.zze());
        int iZzn = zzenVar.zzn();
        long[] jArr = new long[iZzn];
        long[] jArr2 = new long[iZzn];
        for (int i10 = 0; i10 < iZzn; i10++) {
            jArr[i10] = iZze == 1 ? zzenVar.zzt() : zzenVar.zzs();
            jArr2[i10] = iZze == 1 ? zzenVar.zzr() : zzenVar.zze();
            if (zzenVar.zzy() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            zzenVar.zzG(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static Pair zzi(zzen zzenVar) {
        zzenVar.zzF(8);
        int iZze = zzafj.zze(zzenVar.zze());
        zzenVar.zzG(iZze == 0 ? 8 : 16);
        long jZzs = zzenVar.zzs();
        zzenVar.zzG(iZze == 0 ? 4 : 8);
        int iZzo = zzenVar.zzo();
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) (((iZzo >> 10) & 31) + 96));
        sb2.append((char) (((iZzo >> 5) & 31) + 96));
        sb2.append((char) ((iZzo & 31) + 96));
        return Pair.create(Long.valueOf(jZzs), sb2.toString());
    }

    private static Pair zzj(zzen zzenVar, int i10, int i11) throws zzbu {
        zzagh zzaghVar;
        Pair pairCreate;
        int i12;
        int i13;
        byte[] bArr;
        int iZzc = zzenVar.zzc();
        while (iZzc - i10 < i11) {
            zzenVar.zzF(iZzc);
            int iZze = zzenVar.zze();
            zzzy.zzb(iZze > 0, "childAtomSize must be positive");
            if (zzenVar.zze() == 1936289382) {
                int i14 = iZzc + 8;
                int i15 = -1;
                int i16 = 0;
                String strZzx = null;
                Integer numValueOf = null;
                while (i14 - iZzc < iZze) {
                    zzenVar.zzF(i14);
                    int iZze2 = zzenVar.zze();
                    int iZze3 = zzenVar.zze();
                    if (iZze3 == 1718775137) {
                        numValueOf = Integer.valueOf(zzenVar.zze());
                    } else if (iZze3 == 1935894637) {
                        zzenVar.zzG(4);
                        strZzx = zzenVar.zzx(4, zzfnh.zzc);
                    } else if (iZze3 == 1935894633) {
                        i15 = i14;
                        i16 = iZze2;
                    }
                    i14 += iZze2;
                }
                if ("cenc".equals(strZzx) || "cbc1".equals(strZzx) || "cens".equals(strZzx) || "cbcs".equals(strZzx)) {
                    zzzy.zzb(numValueOf != null, "frma atom is mandatory");
                    zzzy.zzb(i15 != -1, "schi atom is mandatory");
                    int i17 = i15 + 8;
                    while (true) {
                        if (i17 - i15 >= i16) {
                            zzaghVar = null;
                            break;
                        }
                        zzenVar.zzF(i17);
                        int iZze4 = zzenVar.zze();
                        if (zzenVar.zze() == 1952804451) {
                            int iZze5 = zzafj.zze(zzenVar.zze());
                            zzenVar.zzG(1);
                            if (iZze5 == 0) {
                                zzenVar.zzG(1);
                                i12 = 0;
                                i13 = 0;
                            } else {
                                int iZzk = zzenVar.zzk();
                                int i18 = iZzk & 240;
                                i12 = iZzk & 15;
                                i13 = i18 >> 4;
                            }
                            boolean z10 = zzenVar.zzk() == 1;
                            int iZzk2 = zzenVar.zzk();
                            byte[] bArr2 = new byte[16];
                            zzenVar.zzB(bArr2, 0, 16);
                            if (z10 && iZzk2 == 0) {
                                int iZzk3 = zzenVar.zzk();
                                byte[] bArr3 = new byte[iZzk3];
                                zzenVar.zzB(bArr3, 0, iZzk3);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            zzaghVar = new zzagh(z10, strZzx, iZzk2, bArr2, i13, i12, bArr);
                            break;
                        }
                        i17 += iZze4;
                    }
                    zzzy.zzb(zzaghVar != null, "tenc atom is mandatory");
                    int i19 = zzew.zza;
                    pairCreate = Pair.create(numValueOf, zzaghVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            iZzc += iZze;
        }
        return null;
    }

    private static zzafl zzk(zzen zzenVar, int i10) {
        zzenVar.zzF(i10 + 12);
        zzenVar.zzG(1);
        zzf(zzenVar);
        zzenVar.zzG(2);
        int iZzk = zzenVar.zzk();
        if ((iZzk & 128) != 0) {
            zzenVar.zzG(2);
        }
        if ((iZzk & 64) != 0) {
            zzenVar.zzG(zzenVar.zzk());
        }
        if ((iZzk & 32) != 0) {
            zzenVar.zzG(2);
        }
        zzenVar.zzG(1);
        zzf(zzenVar);
        String strZzd = zzbt.zzd(zzenVar.zzk());
        if ("audio/mpeg".equals(strZzd) || "audio/vnd.dts".equals(strZzd) || "audio/vnd.dts.hd".equals(strZzd)) {
            return new zzafl(strZzd, null, -1L, -1L);
        }
        zzenVar.zzG(4);
        long jZzs = zzenVar.zzs();
        long jZzs2 = zzenVar.zzs();
        zzenVar.zzG(1);
        int iZzf = zzf(zzenVar);
        byte[] bArr = new byte[iZzf];
        zzenVar.zzB(bArr, 0, iZzf);
        return new zzafl(strZzd, bArr, jZzs2 <= 0 ? -1L : jZzs2, jZzs > 0 ? jZzs : -1L);
    }

    private static ByteBuffer zzl() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x016d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0176  */
    /* JADX WARN: Code duplicated, block: B:104:0x0178  */
    /* JADX WARN: Code duplicated, block: B:107:0x0187  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:133:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:135:0x020d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0212  */
    /* JADX WARN: Code duplicated, block: B:138:0x0220  */
    /* JADX WARN: Code duplicated, block: B:140:0x0225  */
    /* JADX WARN: Code duplicated, block: B:142:0x024b  */
    /* JADX WARN: Code duplicated, block: B:143:0x024f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0260  */
    /* JADX WARN: Code duplicated, block: B:147:0x0265 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x0267  */
    /* JADX WARN: Code duplicated, block: B:151:0x027f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0285  */
    /* JADX WARN: Code duplicated, block: B:154:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:156:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:161:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:163:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:164:0x0344  */
    /* JADX WARN: Code duplicated, block: B:166:0x0351  */
    /* JADX WARN: Code duplicated, block: B:168:0x035f  */
    /* JADX WARN: Code duplicated, block: B:170:0x0367  */
    /* JADX WARN: Code duplicated, block: B:182:0x026b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0378 A[SYNTHETIC] */
    private static void zzm(zzen zzenVar, int i10, int i11, int i12, int i13, String str, boolean z10, zzx zzxVar, zzafn zzafnVar, int i14) throws zzbu {
        int iZzo;
        int iZzl;
        int iZze;
        int iZzn;
        String str2;
        String str3;
        int i15;
        String str4;
        zzafl zzaflVarZzk;
        String str5;
        List listZzp;
        int iZze2;
        boolean z11;
        int iZze3;
        int i16;
        int i17;
        int i18;
        String str6;
        byte[] bArr;
        int iZzk;
        int i19;
        zzaf zzafVarZzY;
        String str7;
        boolean z12;
        int i20 = i11;
        int i21 = i12;
        zzx zzxVarZzb = zzxVar;
        zzenVar.zzF(i20 + 16);
        if (z10) {
            iZzo = zzenVar.zzo();
            zzenVar.zzG(6);
        } else {
            zzenVar.zzG(8);
            iZzo = 0;
        }
        if (iZzo == 0 || iZzo == 1) {
            int iZzo2 = zzenVar.zzo();
            zzenVar.zzG(6);
            iZzl = zzenVar.zzl();
            zzenVar.zzF(zzenVar.zzc() - 4);
            iZze = zzenVar.zze();
            if (iZzo == 1) {
                zzenVar.zzG(16);
            }
            iZzn = iZzo2;
        } else {
            if (iZzo != 2) {
                return;
            }
            zzenVar.zzG(16);
            iZzl = (int) Math.round(Double.longBitsToDouble(zzenVar.zzr()));
            iZzn = zzenVar.zzn();
            zzenVar.zzG(20);
            iZze = 0;
        }
        int iZzc = zzenVar.zzc();
        int iIntValue = 1701733217;
        int i22 = i10;
        if (i22 == 1701733217) {
            Pair pairZzj = zzj(zzenVar, i20, i21);
            if (pairZzj != null) {
                iIntValue = ((Integer) pairZzj.first).intValue();
                zzxVarZzb = zzxVarZzb == null ? null : zzxVarZzb.zzb(((zzagh) pairZzj.second).zzb);
                zzafnVar.zza[i14] = (zzagh) pairZzj.second;
            }
            zzenVar.zzF(iZzc);
            i22 = iIntValue;
        }
        if (i22 == 1633889587) {
            str2 = "audio/ac3";
        } else {
            if (i22 != 1700998451) {
                if (i22 == 1633889588) {
                    str3 = "audio/ac4";
                    i15 = -1;
                } else if (i22 == 1685353315) {
                    str2 = "audio/vnd.dts";
                } else if (i22 == 1685353320 || i22 == 1685353324) {
                    str2 = "audio/vnd.dts.hd";
                } else if (i22 == 1685353317) {
                    str2 = "audio/vnd.dts.hd;profile=lbr";
                } else if (i22 == 1685353336) {
                    str2 = "audio/vnd.dts.uhd;profile=p2";
                } else if (i22 == 1935764850) {
                    str2 = "audio/3gpp";
                } else if (i22 == 1935767394) {
                    str2 = "audio/amr-wb";
                } else {
                    str3 = "audio/raw";
                    if (i22 == 1819304813 || i22 == 1936684916) {
                        i15 = 2;
                    } else if (i22 == 1953984371) {
                        i15 = 268435456;
                    } else if (i22 == 778924082 || i22 == 778924083) {
                        str2 = "audio/mpeg";
                    } else if (i22 == 1835557169) {
                        str2 = "audio/mha1";
                    } else if (i22 == 1835560241) {
                        str2 = "audio/mhm1";
                    } else if (i22 == 1634492771) {
                        str2 = "audio/alac";
                    } else if (i22 == 1634492791) {
                        str2 = "audio/g711-alaw";
                    } else if (i22 == 1970037111) {
                        str2 = "audio/g711-mlaw";
                    } else if (i22 == 1332770163) {
                        str2 = "audio/opus";
                    } else if (i22 == 1716281667) {
                        str2 = "audio/flac";
                    } else if (i22 == 1835823201) {
                        str2 = "audio/true-hd";
                    } else {
                        i15 = -1;
                        str3 = null;
                    }
                }
                str4 = str3;
                zzaflVarZzk = null;
                str5 = null;
                listZzp = null;
                while (iZzc - i20 < i21) {
                    zzenVar.zzF(iZzc);
                    iZze2 = zzenVar.zze();
                    if (iZze2 > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    String str8 = "childAtomSize must be positive";
                    zzzy.zzb(z11, "childAtomSize must be positive");
                    iZze3 = zzenVar.zze();
                    if (iZze3 == 1835557187) {
                        int i23 = iZze2 - 13;
                        byte[] bArr2 = new byte[i23];
                        zzenVar.zzF(iZzc + 13);
                        zzenVar.zzB(bArr2, 0, i23);
                        listZzp = zzfqk.zzp(bArr2);
                        i16 = i15;
                    } else {
                        if (iZze3 != 1702061171) {
                            if (!z10 && iZze3 == 2002876005) {
                                int iZzc2 = zzenVar.zzc();
                                if (iZzc2 >= iZzc) {
                                    str7 = null;
                                    z12 = true;
                                } else {
                                    str7 = null;
                                    z12 = false;
                                }
                                zzzy.zzb(z12, str7);
                                i17 = iZzc2;
                                while (true) {
                                    if (i17 - iZzc >= iZze2) {
                                        i16 = i15;
                                        i18 = -1;
                                        i17 = -1;
                                        break;
                                    }
                                    zzenVar.zzF(i17);
                                    int iZze4 = zzenVar.zze();
                                    i16 = i15;
                                    zzzy.zzb(iZze4 > 0, str8);
                                    String str9 = str8;
                                    if (zzenVar.zze() == 1702061171) {
                                        i18 = -1;
                                        break;
                                    } else {
                                        i17 += iZze4;
                                        i15 = i16;
                                        str8 = str9;
                                    }
                                }
                            } else {
                                i16 = i15;
                                if (iZze3 == 1684103987) {
                                    zzenVar.zzF(iZzc + 8);
                                    zzafVarZzY = zzyv.zzc(zzenVar, Integer.toString(i13), str, zzxVarZzb);
                                } else if (iZze3 == 1684366131) {
                                    zzenVar.zzF(iZzc + 8);
                                    zzafVarZzY = zzyv.zzd(zzenVar, Integer.toString(i13), str, zzxVarZzb);
                                } else if (iZze3 == 1684103988) {
                                    zzenVar.zzF(iZzc + 8);
                                    String string = Integer.toString(i13);
                                    zzenVar.zzG(1);
                                    iZzk = zzenVar.zzk() & 32;
                                    zzad zzadVar = new zzad();
                                    zzadVar.zzH(string);
                                    zzadVar.zzS("audio/ac4");
                                    zzadVar.zzw(2);
                                    if (1 != (iZzk >> 5)) {
                                        i19 = 44100;
                                    } else {
                                        i19 = 48000;
                                    }
                                    zzadVar.zzT(i19);
                                    zzadVar.zzB(zzxVarZzb);
                                    zzadVar.zzK(str);
                                    zzafVarZzY = zzadVar.zzY();
                                } else if (iZze3 == 1684892784) {
                                    if (iZze > 0) {
                                        throw zzbu.zza("Invalid sample rate for Dolby TrueHD MLP stream: " + iZze, null);
                                    }
                                    iZzl = iZze;
                                    iZzn = 2;
                                } else if (iZze3 == 1684305011) {
                                    zzad zzadVar2 = new zzad();
                                    zzadVar2.zzG(i13);
                                    zzadVar2.zzS(str4);
                                    zzadVar2.zzw(iZzn);
                                    zzadVar2.zzT(iZzl);
                                    zzadVar2.zzB(zzxVarZzb);
                                    zzadVar2.zzK(str);
                                    zzafnVar.zzb = zzadVar2.zzY();
                                } else if (iZze3 == 1682927731) {
                                    int i24 = iZze2 - 8;
                                    byte[] bArr3 = zza;
                                    byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i24);
                                    zzenVar.zzF(iZzc + 8);
                                    zzenVar.zzB(bArrCopyOf, bArr3.length, i24);
                                    listZzp = zzaas.zzc(bArrCopyOf);
                                } else if (iZze3 == 1684425825) {
                                    int i25 = iZze2 - 12;
                                    byte[] bArr4 = new byte[i25 + 4];
                                    bArr4[0] = 102;
                                    bArr4[1] = 76;
                                    bArr4[2] = 97;
                                    bArr4[3] = Field.INCLUDEPICTURE;
                                    zzenVar.zzF(iZzc + 12);
                                    zzenVar.zzB(bArr4, 4, i25);
                                    listZzp = zzfqk.zzp(bArr4);
                                } else if (iZze3 == 1634492771) {
                                    int i26 = iZze2 - 12;
                                    byte[] bArr5 = new byte[i26];
                                    zzenVar.zzF(iZzc + 12);
                                    zzenVar.zzB(bArr5, 0, i26);
                                    zzen zzenVar2 = new zzen(bArr5);
                                    zzenVar2.zzF(9);
                                    int iZzk2 = zzenVar2.zzk();
                                    zzenVar2.zzF(20);
                                    Pair pairCreate = Pair.create(Integer.valueOf(zzenVar2.zzn()), Integer.valueOf(iZzk2));
                                    iZzl = ((Integer) pairCreate.first).intValue();
                                    int iIntValue2 = ((Integer) pairCreate.second).intValue();
                                    listZzp = zzfqk.zzp(bArr5);
                                    iZzn = iIntValue2;
                                }
                                zzafnVar.zzb = zzafVarZzY;
                            }
                            iZzc += iZze2;
                            i20 = i11;
                            i21 = i12;
                            i15 = i16;
                        } else {
                            i16 = i15;
                            i17 = iZzc;
                            i18 = -1;
                        }
                        if (i17 != i18) {
                            zzaflVarZzk = zzk(zzenVar, i17);
                            str6 = zzaflVarZzk.zza;
                            bArr = zzaflVarZzk.zzb;
                            if (bArr != null) {
                                if ("audio/mp4a-latm".equals(str6)) {
                                    zzyr zzyrVarZza = zzys.zza(bArr);
                                    iZzl = zzyrVarZza.zza;
                                    iZzn = zzyrVarZza.zzb;
                                    str5 = zzyrVarZza.zzc;
                                }
                                listZzp = zzfqk.zzp(bArr);
                            }
                            str4 = str6;
                        }
                        iZzc += iZze2;
                        i20 = i11;
                        i21 = i12;
                        i15 = i16;
                    }
                    iZzc += iZze2;
                    i20 = i11;
                    i21 = i12;
                    i15 = i16;
                }
                int i27 = i15;
                if (zzafnVar.zzb == null || str4 == null) {
                }
                zzad zzadVar3 = new zzad();
                zzadVar3.zzG(i13);
                zzadVar3.zzS(str4);
                zzadVar3.zzx(str5);
                zzadVar3.zzw(iZzn);
                zzadVar3.zzT(iZzl);
                zzadVar3.zzN(i27);
                zzadVar3.zzI(listZzp);
                zzadVar3.zzB(zzxVarZzb);
                zzadVar3.zzK(str);
                if (zzaflVarZzk != null) {
                    zzadVar3.zzv(zzfsr.zzc(zzaflVarZzk.zzc));
                    zzadVar3.zzO(zzfsr.zzc(zzaflVarZzk.zzd));
                }
                zzafnVar.zzb = zzadVar3.zzY();
                return;
            }
            str2 = "audio/eac3";
        }
        str3 = str2;
        i15 = -1;
        str4 = str3;
        zzaflVarZzk = null;
        str5 = null;
        listZzp = null;
        while (iZzc - i20 < i21) {
            zzenVar.zzF(iZzc);
            iZze2 = zzenVar.zze();
            if (iZze2 > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            String str10 = "childAtomSize must be positive";
            zzzy.zzb(z11, "childAtomSize must be positive");
            iZze3 = zzenVar.zze();
            if (iZze3 == 1835557187) {
                int i28 = iZze2 - 13;
                byte[] bArr6 = new byte[i28];
                zzenVar.zzF(iZzc + 13);
                zzenVar.zzB(bArr6, 0, i28);
                listZzp = zzfqk.zzp(bArr6);
                i16 = i15;
            } else {
                if (iZze3 != 1702061171) {
                    if (!z10) {
                    }
                    i16 = i15;
                    if (iZze3 == 1684103987) {
                        zzenVar.zzF(iZzc + 8);
                        zzafVarZzY = zzyv.zzc(zzenVar, Integer.toString(i13), str, zzxVarZzb);
                    } else if (iZze3 == 1684366131) {
                        zzenVar.zzF(iZzc + 8);
                        zzafVarZzY = zzyv.zzd(zzenVar, Integer.toString(i13), str, zzxVarZzb);
                    } else {
                        if (iZze3 == 1684103988) {
                            zzenVar.zzF(iZzc + 8);
                            String string2 = Integer.toString(i13);
                            zzenVar.zzG(1);
                            iZzk = zzenVar.zzk() & 32;
                            zzad zzadVar4 = new zzad();
                            zzadVar4.zzH(string2);
                            zzadVar4.zzS("audio/ac4");
                            zzadVar4.zzw(2);
                            if (1 != (iZzk >> 5)) {
                                i19 = 44100;
                            } else {
                                i19 = 48000;
                            }
                            zzadVar4.zzT(i19);
                            zzadVar4.zzB(zzxVarZzb);
                            zzadVar4.zzK(str);
                            zzafVarZzY = zzadVar4.zzY();
                        } else if (iZze3 == 1684892784) {
                            if (iZze > 0) {
                                throw zzbu.zza("Invalid sample rate for Dolby TrueHD MLP stream: " + iZze, null);
                            }
                            iZzl = iZze;
                            iZzn = 2;
                        } else if (iZze3 == 1684305011) {
                            zzad zzadVar5 = new zzad();
                            zzadVar5.zzG(i13);
                            zzadVar5.zzS(str4);
                            zzadVar5.zzw(iZzn);
                            zzadVar5.zzT(iZzl);
                            zzadVar5.zzB(zzxVarZzb);
                            zzadVar5.zzK(str);
                            zzafnVar.zzb = zzadVar5.zzY();
                        } else if (iZze3 == 1682927731) {
                            int i29 = iZze2 - 8;
                            byte[] bArr7 = zza;
                            byte[] bArrCopyOf2 = Arrays.copyOf(bArr7, bArr7.length + i29);
                            zzenVar.zzF(iZzc + 8);
                            zzenVar.zzB(bArrCopyOf2, bArr7.length, i29);
                            listZzp = zzaas.zzc(bArrCopyOf2);
                        } else if (iZze3 == 1684425825) {
                            int i210 = iZze2 - 12;
                            byte[] bArr8 = new byte[i210 + 4];
                            bArr8[0] = 102;
                            bArr8[1] = 76;
                            bArr8[2] = 97;
                            bArr8[3] = Field.INCLUDEPICTURE;
                            zzenVar.zzF(iZzc + 12);
                            zzenVar.zzB(bArr8, 4, i210);
                            listZzp = zzfqk.zzp(bArr8);
                        } else if (iZze3 == 1634492771) {
                            int i211 = iZze2 - 12;
                            byte[] bArr9 = new byte[i211];
                            zzenVar.zzF(iZzc + 12);
                            zzenVar.zzB(bArr9, 0, i211);
                            zzen zzenVar3 = new zzen(bArr9);
                            zzenVar3.zzF(9);
                            int iZzk3 = zzenVar3.zzk();
                            zzenVar3.zzF(20);
                            Pair pairCreate2 = Pair.create(Integer.valueOf(zzenVar3.zzn()), Integer.valueOf(iZzk3));
                            iZzl = ((Integer) pairCreate2.first).intValue();
                            int iIntValue3 = ((Integer) pairCreate2.second).intValue();
                            listZzp = zzfqk.zzp(bArr9);
                            iZzn = iIntValue3;
                        }
                        iZzc += iZze2;
                        i20 = i11;
                        i21 = i12;
                        i15 = i16;
                    }
                    zzafnVar.zzb = zzafVarZzY;
                } else {
                    i16 = i15;
                    i17 = iZzc;
                    i18 = -1;
                }
                if (i17 != i18) {
                    zzaflVarZzk = zzk(zzenVar, i17);
                    str6 = zzaflVarZzk.zza;
                    bArr = zzaflVarZzk.zzb;
                    if (bArr != null) {
                        if ("audio/mp4a-latm".equals(str6)) {
                            zzyr zzyrVarZza2 = zzys.zza(bArr);
                            iZzl = zzyrVarZza2.zza;
                            iZzn = zzyrVarZza2.zzb;
                            str5 = zzyrVarZza2.zzc;
                        }
                        listZzp = zzfqk.zzp(bArr);
                    }
                    str4 = str6;
                }
                iZzc += iZze2;
                i20 = i11;
                i21 = i12;
                i15 = i16;
            }
            iZzc += iZze2;
            i20 = i11;
            i21 = i12;
            i15 = i16;
        }
        int i212 = i15;
        if (zzafnVar.zzb == null) {
        }
    }

    private static void zzn(zzen zzenVar, int i10, int i11, int i12, zzafn zzafnVar) {
        zzenVar.zzF(i11 + 16);
        zzenVar.zzv((char) 0);
        String strZzv = zzenVar.zzv((char) 0);
        if (strZzv != null) {
            zzad zzadVar = new zzad();
            zzadVar.zzG(i12);
            zzadVar.zzS(strZzv);
            zzafnVar.zzb = zzadVar.zzY();
        }
    }

    private static boolean zzo(long[] jArr, long j10, long j11, long j12) {
        int length = jArr.length;
        int i10 = length - 1;
        return jArr[0] <= j11 && j11 < jArr[zzew.zzf(4, 0, i10)] && jArr[zzew.zzf(length + (-4), 0, i10)] < j12 && j12 <= j10;
    }
}
