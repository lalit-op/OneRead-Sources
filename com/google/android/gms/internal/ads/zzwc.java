package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class zzwc extends zzwh {
    public static final /* synthetic */ int zzb = 0;
    private static final zzfrs zzc = zzfrs.zzb(new Comparator() { // from class: com.google.android.gms.internal.ads.zzvi
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Integer num = (Integer) obj;
            Integer num2 = (Integer) obj2;
            int i10 = zzwc.zzb;
            if (num.intValue() == -1) {
                return num2.intValue() == -1 ? 0 : -1;
            }
            if (num2.intValue() == -1) {
                return 1;
            }
            return num.intValue() - num2.intValue();
        }
    });
    private static final zzfrs zzd = zzfrs.zzb(new Comparator() { // from class: com.google.android.gms.internal.ads.zzvj
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int i10 = zzwc.zzb;
            return 0;
        }
    });
    public final Context zza;
    private final Object zze;
    private final boolean zzf;
    private zzvq zzg;
    private zzvv zzh;
    private zzk zzi;
    private final zzux zzj;

    @Deprecated
    public zzwc() {
        zzvq zzvqVar = zzvq.zzD;
        throw null;
    }

    public zzwc(Context context) {
        zzux zzuxVar = new zzux();
        zzvq zzvqVarZzd = zzvq.zzd(context);
        this.zze = new Object();
        this.zza = context != null ? context.getApplicationContext() : null;
        this.zzj = zzuxVar;
        this.zzg = zzvqVarZzd;
        this.zzi = zzk.zza;
        boolean z10 = false;
        if (context != null && zzew.zzY(context)) {
            z10 = true;
        }
        this.zzf = z10;
        if (!z10 && context != null && zzew.zza >= 32) {
            this.zzh = zzvv.zza(context);
        }
        if (this.zzg.zzP && context == null) {
            zzee.zze("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static int zza(zzaf zzafVar, String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(zzafVar.zzd)) {
            return 4;
        }
        String strZzf = zzf(str);
        String strZzf2 = zzf(zzafVar.zzd);
        if (strZzf2 == null || strZzf == null) {
            return (z10 && strZzf2 == null) ? 1 : 0;
        }
        if (strZzf2.startsWith(strZzf) || strZzf.startsWith(strZzf2)) {
            return 3;
        }
        return zzew.zzai(strZzf2, "-")[0].equals(zzew.zzai(strZzf, "-")[0]) ? 2 : 0;
    }

    public static String zzf(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    public static /* synthetic */ boolean zzk(zzwc zzwcVar, zzaf zzafVar) {
        boolean z10;
        byte b10;
        zzvv zzvvVar;
        zzvv zzvvVar2;
        synchronized (zzwcVar.zze) {
            z10 = true;
            if (zzwcVar.zzg.zzP && !zzwcVar.zzf && zzafVar.zzz > 2) {
                String str = zzafVar.zzm;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                            b10 = 2;
                            break;
                        case "audio/ac3":
                            b10 = 0;
                            break;
                        case "audio/ac4":
                            b10 = 3;
                            break;
                        case "audio/eac3":
                            b10 = 1;
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    if ((b10 != 0 && b10 != 1 && b10 != 2 && b10 != 3) || (zzew.zza >= 32 && (zzvvVar = zzwcVar.zzh) != null && zzvvVar.zzg())) {
                    }
                }
                if (zzew.zza < 32 || (zzvvVar2 = zzwcVar.zzh) == null || !zzvvVar2.zzg() || !zzvvVar2.zze() || !zzwcVar.zzh.zzf() || !zzwcVar.zzh.zzd(zzwcVar.zzi, zzafVar)) {
                    z10 = false;
                }
            }
        }
        return z10;
    }

    public static boolean zzm(int i10, boolean z10) {
        int i11 = i10 & 7;
        if (i11 != 4) {
            return z10 && i11 == 3;
        }
        return true;
    }

    private static void zzs(zzur zzurVar, zzcu zzcuVar, Map map) {
        for (int i10 = 0; i10 < zzurVar.zzc; i10++) {
            if (((zzcr) zzcuVar.zzB.get(zzurVar.zzb(i10))) != null) {
                throw null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzt() {
        boolean z10;
        zzvv zzvvVar;
        synchronized (this.zze) {
            z10 = false;
            if (this.zzg.zzP && !this.zzf && zzew.zza >= 32 && (zzvvVar = this.zzh) != null && zzvvVar.zzg()) {
                z10 = true;
            }
        }
        if (z10) {
            zzr();
        }
    }

    private static final Pair zzu(int i10, zzwg zzwgVar, int[][][] iArr, zzvx zzvxVar, Comparator comparator) {
        RandomAccess randomAccessZzp;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 2; i11++) {
            if (i10 == zzwgVar.zzc(i11)) {
                zzur zzurVarZzd = zzwgVar.zzd(i11);
                for (int i12 = 0; i12 < zzurVarZzd.zzc; i12++) {
                    zzcp zzcpVarZzb = zzurVarZzd.zzb(i12);
                    List listZza = zzvxVar.zza(i11, zzcpVarZzb, iArr[i11][i12]);
                    int i13 = zzcpVarZzb.zzb;
                    int i14 = 1;
                    boolean[] zArr = new boolean[1];
                    int i15 = 0;
                    while (i15 <= 0) {
                        zzvy zzvyVar = (zzvy) listZza.get(i15);
                        int iZzb = zzvyVar.zzb();
                        if (!zArr[i15] && iZzb != 0) {
                            if (iZzb == i14) {
                                randomAccessZzp = zzfqk.zzp(zzvyVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(zzvyVar);
                                for (int i16 = i15 + 1; i16 <= 0; i16++) {
                                    zzvy zzvyVar2 = (zzvy) listZza.get(i16);
                                    if (zzvyVar2.zzb() == 2 && zzvyVar.zzc(zzvyVar2)) {
                                        arrayList2.add(zzvyVar2);
                                        zArr[i16] = true;
                                    }
                                }
                                randomAccessZzp = arrayList2;
                            }
                            arrayList.add(randomAccessZzp);
                        }
                        i15++;
                        i14 = 1;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i17 = 0; i17 < list.size(); i17++) {
            iArr2[i17] = ((zzvy) list.get(i17)).zzc;
        }
        zzvy zzvyVar3 = (zzvy) list.get(0);
        return Pair.create(new zzwd(zzvyVar3.zzb, iArr2, 0), Integer.valueOf(zzvyVar3.zza));
    }

    @Override // com.google.android.gms.internal.ads.zzwh
    public final Pair zzb(zzwg zzwgVar, int[][][] iArr, final int[] iArr2, zzss zzssVar, zzcn zzcnVar) {
        final zzvq zzvqVar;
        int i10;
        final boolean z10;
        final String str;
        int[] iArr3;
        int length;
        zzvv zzvvVar;
        int[][][] iArr4 = iArr;
        synchronized (this.zze) {
            zzvqVar = this.zzg;
            if (zzvqVar.zzP && zzew.zza >= 32 && (zzvvVar = this.zzh) != null) {
                Looper looperMyLooper = Looper.myLooper();
                zzdl.zzb(looperMyLooper);
                zzvvVar.zzb(this, looperMyLooper);
            }
        }
        int i11 = 2;
        zzwd[] zzwdVarArr = new zzwd[2];
        Pair pairZzu = zzu(2, zzwgVar, iArr4, new zzvx() { // from class: com.google.android.gms.internal.ads.zzve
            /* JADX WARN: Code duplicated, block: B:22:0x0040  */
            @Override // com.google.android.gms.internal.ads.zzvx
            public final List zza(int i12, zzcp zzcpVar, int[] iArr5) {
                int i13;
                int i14;
                int i15;
                zzvq zzvqVar2 = zzvqVar;
                int[] iArr6 = iArr2;
                int i16 = zzwc.zzb;
                int i17 = iArr6[i12];
                int i18 = zzvqVar2.zzl;
                int i19 = zzvqVar2.zzm;
                boolean z11 = zzvqVar2.zzn;
                int i20 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                if (i18 == Integer.MAX_VALUE) {
                    i20 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                } else if (i19 != Integer.MAX_VALUE) {
                    int i21 = 0;
                    int i22 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                    while (true) {
                        int i23 = zzcpVar.zzb;
                        if (i21 > 0) {
                            break;
                        }
                        zzaf zzafVarZzb = zzcpVar.zzb(i21);
                        int i24 = zzafVarZzb.zzr;
                        if (i24 > 0 && (i13 = zzafVarZzb.zzs) > 0) {
                            if (z11) {
                                if ((i24 > i13) != (i18 > i19)) {
                                    i15 = i18;
                                    i14 = i19;
                                } else {
                                    i14 = i18;
                                    i15 = i19;
                                }
                            } else {
                                i14 = i18;
                                i15 = i19;
                            }
                            int i25 = i24 * i15;
                            int i26 = i13 * i14;
                            Point point = i25 >= i26 ? new Point(i14, zzew.zze(i26, i24)) : new Point(zzew.zze(i25, i13), i15);
                            int i27 = zzafVarZzb.zzr;
                            int i28 = zzafVarZzb.zzs;
                            int i29 = i27 * i28;
                            if (i27 >= ((int) (point.x * 0.98f)) && i28 >= ((int) (point.y * 0.98f)) && i29 < i22) {
                                i22 = i29;
                            }
                        }
                        i21++;
                    }
                    i20 = i22;
                }
                zzfqh zzfqhVarZzi = zzfqk.zzi();
                int i30 = 0;
                while (true) {
                    int i31 = zzcpVar.zzb;
                    if (i30 > 0) {
                        return zzfqhVarZzi.zzi();
                    }
                    int iZza = zzcpVar.zzb(i30).zza();
                    zzfqhVarZzi.zzf(new zzwb(i12, zzcpVar, i30, zzvqVar2, iArr5[i30], i17, i20 == Integer.MAX_VALUE || (iZza != -1 && iZza <= i20)));
                    i30++;
                }
            }
        }, new Comparator() { // from class: com.google.android.gms.internal.ads.zzvf
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                List list = (List) obj;
                List list2 = (List) obj2;
                zzfpz zzfpzVarZzj = zzfpz.zzj();
                zzvz zzvzVar = new Comparator() { // from class: com.google.android.gms.internal.ads.zzvz
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        return zzwb.zzd((zzwb) obj3, (zzwb) obj4);
                    }
                };
                zzfpz zzfpzVarZzb = zzfpzVarZzj.zzc((zzwb) Collections.max(list, zzvzVar), (zzwb) Collections.max(list2, zzvzVar), zzvzVar).zzb(list.size(), list2.size());
                zzwa zzwaVar = new Comparator() { // from class: com.google.android.gms.internal.ads.zzwa
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        return zzwb.zza((zzwb) obj3, (zzwb) obj4);
                    }
                };
                return zzfpzVarZzb.zzc((zzwb) Collections.max(list, zzwaVar), (zzwb) Collections.max(list2, zzwaVar), zzwaVar).zza();
            }
        });
        if (pairZzu != null) {
            zzwdVarArr[((Integer) pairZzu.second).intValue()] = (zzwd) pairZzu.first;
        }
        int i12 = 0;
        while (true) {
            i10 = 1;
            if (i12 >= 2) {
                z10 = false;
                break;
            }
            if (zzwgVar.zzc(i12) == 2 && zzwgVar.zzd(i12).zzc > 0) {
                z10 = true;
                break;
            }
            i12++;
        }
        Pair pairZzu2 = zzu(1, zzwgVar, iArr4, new zzvx() { // from class: com.google.android.gms.internal.ads.zzvc
            @Override // com.google.android.gms.internal.ads.zzvx
            public final List zza(int i13, zzcp zzcpVar, int[] iArr5) {
                final zzwc zzwcVar = this.zza;
                zzvq zzvqVar2 = zzvqVar;
                boolean z11 = z10;
                zzfnv zzfnvVar = new zzfnv() { // from class: com.google.android.gms.internal.ads.zzvb
                    @Override // com.google.android.gms.internal.ads.zzfnv
                    public final boolean zza(Object obj) {
                        return zzwc.zzk(zzwcVar, (zzaf) obj);
                    }
                };
                zzfqh zzfqhVarZzi = zzfqk.zzi();
                int i14 = 0;
                while (true) {
                    int i15 = zzcpVar.zzb;
                    if (i14 > 0) {
                        return zzfqhVarZzi.zzi();
                    }
                    zzfqhVarZzi.zzf(new zzvk(i13, zzcpVar, i14, zzvqVar2, iArr5[i14], z11, zzfnvVar));
                    i14++;
                }
            }
        }, new Comparator() { // from class: com.google.android.gms.internal.ads.zzvd
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((zzvk) Collections.max((List) obj)).zza((zzvk) Collections.max((List) obj2));
            }
        });
        if (pairZzu2 != null) {
            zzwdVarArr[((Integer) pairZzu2.second).intValue()] = (zzwd) pairZzu2.first;
        }
        if (pairZzu2 == null) {
            str = null;
        } else {
            Object obj = pairZzu2.first;
            str = ((zzwd) obj).zza.zzb(((zzwd) obj).zzb[0]).zzd;
        }
        int i13 = 3;
        Pair pairZzu3 = zzu(3, zzwgVar, iArr4, new zzvx() { // from class: com.google.android.gms.internal.ads.zzvg
            @Override // com.google.android.gms.internal.ads.zzvx
            public final List zza(int i14, zzcp zzcpVar, int[] iArr5) {
                zzvq zzvqVar2 = zzvqVar;
                String str2 = str;
                int i15 = zzwc.zzb;
                zzfqh zzfqhVarZzi = zzfqk.zzi();
                int i16 = 0;
                while (true) {
                    int i17 = zzcpVar.zzb;
                    if (i16 > 0) {
                        return zzfqhVarZzi.zzi();
                    }
                    zzfqhVarZzi.zzf(new zzvw(i14, zzcpVar, i16, zzvqVar2, iArr5[i16], str2));
                    i16++;
                }
            }
        }, new Comparator() { // from class: com.google.android.gms.internal.ads.zzvh
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ((zzvw) ((List) obj2).get(0)).zza((zzvw) ((List) obj3).get(0));
            }
        });
        if (pairZzu3 != null) {
            zzwdVarArr[((Integer) pairZzu3.second).intValue()] = (zzwd) pairZzu3.first;
        }
        int i14 = 0;
        while (i14 < i11) {
            int iZzc = zzwgVar.zzc(i14);
            if (iZzc != i11 && iZzc != i10 && iZzc != i13) {
                zzur zzurVarZzd = zzwgVar.zzd(i14);
                int[][] iArr5 = iArr4[i14];
                int i15 = 0;
                zzcp zzcpVar = null;
                int i16 = 0;
                zzvl zzvlVar = null;
                while (i15 < zzurVarZzd.zzc) {
                    zzcp zzcpVarZzb = zzurVarZzd.zzb(i15);
                    int[] iArr6 = iArr5[i15];
                    zzvl zzvlVar2 = zzvlVar;
                    int i17 = 0;
                    while (true) {
                        int i18 = zzcpVarZzb.zzb;
                        if (i17 <= 0) {
                            if (zzm(iArr6[i17], zzvqVar.zzQ)) {
                                zzvl zzvlVar3 = new zzvl(zzcpVarZzb.zzb(i17), iArr6[i17]);
                                if (zzvlVar2 == null || zzvlVar3.compareTo(zzvlVar2) > 0) {
                                    i16 = i17;
                                    zzvlVar2 = zzvlVar3;
                                    zzcpVar = zzcpVarZzb;
                                }
                            }
                            i17++;
                        }
                    }
                    i15++;
                    zzvlVar = zzvlVar2;
                }
                zzwdVarArr[i14] = zzcpVar == null ? null : new zzwd(zzcpVar, new int[]{i16}, 0);
            }
            i14++;
            iArr4 = iArr;
            i11 = 2;
            i10 = 1;
            i13 = 3;
        }
        HashMap map = new HashMap();
        for (int i19 = 0; i19 < 2; i19++) {
            zzs(zzwgVar.zzd(i19), zzvqVar, map);
        }
        zzs(zzwgVar.zze(), zzvqVar, map);
        for (int i20 = 0; i20 < 2; i20++) {
            if (((zzcr) map.get(Integer.valueOf(zzwgVar.zzc(i20)))) != null) {
                throw null;
            }
        }
        int i21 = 0;
        for (int i22 = 2; i21 < i22; i22 = 2) {
            zzur zzurVarZzd2 = zzwgVar.zzd(i21);
            if (zzvqVar.zzg(i21, zzurVarZzd2)) {
                if (zzvqVar.zze(i21, zzurVarZzd2) != null) {
                    throw null;
                }
                zzwdVarArr[i21] = null;
            }
            i21++;
        }
        int i23 = 0;
        for (int i24 = 2; i23 < i24; i24 = 2) {
            int iZzc2 = zzwgVar.zzc(i23);
            if (zzvqVar.zzf(i23) || zzvqVar.zzC.contains(Integer.valueOf(iZzc2))) {
                zzwdVarArr[i23] = null;
            }
            i23++;
        }
        zzux zzuxVar = this.zzj;
        zzws zzwsVarZzp = zzp();
        zzfqk zzfqkVarZzf = zzuy.zzf(zzwdVarArr);
        int i25 = 2;
        zzwe[] zzweVarArr = new zzwe[2];
        int i26 = 0;
        while (i26 < i25) {
            zzwd zzwdVar = zzwdVarArr[i26];
            if (zzwdVar != null && (length = (iArr3 = zzwdVar.zzb).length) != 0) {
                zzweVarArr[i26] = length == 1 ? new zzwf(zzwdVar.zza, iArr3[0], 0, 0, null) : zzuxVar.zza(zzwdVar.zza, iArr3, 0, zzwsVarZzp, (zzfqk) zzfqkVarZzf.get(i26));
            }
            i26++;
            i25 = 2;
        }
        zzkp[] zzkpVarArr = new zzkp[i25];
        for (int i27 = 0; i27 < i25; i27++) {
            zzkpVarArr[i27] = (zzvqVar.zzf(i27) || zzvqVar.zzC.contains(Integer.valueOf(zzwgVar.zzc(i27))) || (zzwgVar.zzc(i27) != -2 && zzweVarArr[i27] == null)) ? null : zzkp.zza;
        }
        return Pair.create(zzkpVarArr, zzweVarArr);
    }

    public final zzvq zzc() {
        zzvq zzvqVar;
        synchronized (this.zze) {
            zzvqVar = this.zzg;
        }
        return zzvqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzwk
    public final void zzh() {
        zzvv zzvvVar;
        synchronized (this.zze) {
            if (zzew.zza >= 32 && (zzvvVar = this.zzh) != null) {
                zzvvVar.zzc();
            }
        }
        super.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzwk
    public final void zzi(zzk zzkVar) {
        boolean z10;
        synchronized (this.zze) {
            z10 = !this.zzi.equals(zzkVar);
            this.zzi = zzkVar;
        }
        if (z10) {
            zzt();
        }
    }

    public final void zzj(zzvo zzvoVar) {
        boolean z10;
        zzvq zzvqVar = new zzvq(zzvoVar);
        synchronized (this.zze) {
            z10 = !this.zzg.equals(zzvqVar);
            this.zzg = zzvqVar;
        }
        if (z10) {
            if (zzvqVar.zzP && this.zza == null) {
                zzee.zze("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            zzr();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwk
    public final boolean zzl() {
        return true;
    }
}
