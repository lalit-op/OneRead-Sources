package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzgsr {
    private static final Class zza;
    private static final zzgtg zzb;
    private static final zzgtg zzc;
    private static final zzgtg zzd;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zza = cls;
        zzb = zzab(false);
        zzc = zzab(true);
        zzd = new zzgti();
    }

    public static zzgtg zzA() {
        return zzc;
    }

    public static zzgtg zzB() {
        return zzd;
    }

    public static Object zzC(Object obj, int i10, List list, zzgqq zzgqqVar, Object obj2, zzgtg zzgtgVar) {
        if (zzgqqVar == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                int iIntValue = ((Integer) list.get(i12)).intValue();
                if (zzgqqVar.zza(iIntValue)) {
                    if (i12 != i11) {
                        list.set(i11, Integer.valueOf(iIntValue));
                    }
                    i11++;
                } else {
                    obj2 = zzD(obj, i10, iIntValue, obj2, zzgtgVar);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
                return obj2;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (!zzgqqVar.zza(iIntValue2)) {
                    obj2 = zzD(obj, i10, iIntValue2, obj2, zzgtgVar);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    public static Object zzD(Object obj, int i10, int i11, Object obj2, zzgtg zzgtgVar) {
        if (obj2 == null) {
            obj2 = zzgtgVar.zzc(obj);
        }
        zzgtgVar.zzl(obj2, i10, i11);
        return obj2;
    }

    public static void zzE(zzgpz zzgpzVar, Object obj, Object obj2) {
        zzgpzVar.zza(obj2);
        throw null;
    }

    public static void zzF(zzgtg zzgtgVar, Object obj, Object obj2) {
        zzgtgVar.zzo(obj, zzgtgVar.zze(zzgtgVar.zzd(obj), zzgtgVar.zzd(obj2)));
    }

    public static void zzG(Class cls) {
        Class cls2;
        if (!zzgqm.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static boolean zzH(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void zzI(zzgrr zzgrrVar, Object obj, Object obj2, long j10) {
        zzgtq.zzv(obj, j10, zzgrr.zzc(zzgtq.zzh(obj, j10), zzgtq.zzh(obj2, j10)));
    }

    public static void zzJ(int i10, List list, zzgpu zzgpuVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgpuVar.zzc(i10, list, z10);
    }

    public static void zzK(int i10, List list, zzgpu zzgpuVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgpuVar.zze(i10, list);
    }

    public static void zzL(int i10, List list, zzgpu zzgpuVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgpuVar.zzg(i10, list, z10);
    }

    public static void zzM(int i10, List list, zzgpu zzgpuVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgpuVar.zzj(i10, list, z10);
    }

    public static void zzN(int i10, List list, zzgpu zzgpuVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgpuVar.zzl(i10, list, z10);
    }

    public static void zzO(int i10, List list, zzgpu zzgpuVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgpuVar.zzn(i10, list, z10);
    }

    public static void zzP(int i10, List list, zzgpu zzgpuVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgpuVar.zzp(i10, list, z10);
    }

    public static void zzQ(int i10, List list, zzgpu zzgpuVar, zzgsp zzgspVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            zzgpuVar.zzq(i10, list.get(i11), zzgspVar);
        }
    }

    public static void zzR(int i10, List list, zzgpu zzgpuVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgpuVar.zzs(i10, list, z10);
    }

    public static void zzS(int i10, List list, zzgpu zzgpuVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgpuVar.zzu(i10, list, z10);
    }

    public static void zzT(int i10, List list, zzgpu zzgpuVar, zzgsp zzgspVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            zzgpuVar.zzv(i10, list.get(i11), zzgspVar);
        }
    }

    public static void zzU(int i10, List list, zzgpu zzgpuVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgpuVar.zzx(i10, list, z10);
    }

    public static void zzV(int i10, List list, zzgpu zzgpuVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgpuVar.zzz(i10, list, z10);
    }

    public static void zzW(int i10, List list, zzgpu zzgpuVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgpuVar.zzB(i10, list, z10);
    }

    public static void zzX(int i10, List list, zzgpu zzgpuVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgpuVar.zzD(i10, list, z10);
    }

    public static void zzY(int i10, List list, zzgpu zzgpuVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgpuVar.zzG(i10, list);
    }

    public static void zzZ(int i10, List list, zzgpu zzgpuVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgpuVar.zzI(i10, list, z10);
    }

    public static int zza(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzgpt.zzE(i10 << 3) + 1) * size;
    }

    public static void zzaa(int i10, List list, zzgpu zzgpuVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgpuVar.zzK(i10, list, z10);
    }

    private static zzgtg zzab(boolean z10) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (zzgtg) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static int zzb(List list) {
        return list.size();
    }

    public static int zzc(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzD = zzgpt.zzD(i10) * size;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iZzD += zzgpt.zzw((zzgpe) list.get(i11));
        }
        return iZzD;
    }

    public static int zzd(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzgpt.zzD(i10) * size) + zze(list);
    }

    public static int zze(List list) {
        int iZzy;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgqn) {
            zzgqn zzgqnVar = (zzgqn) list;
            iZzy = 0;
            while (i10 < size) {
                iZzy += zzgpt.zzy(zzgqnVar.zze(i10));
                i10++;
            }
        } else {
            iZzy = 0;
            while (i10 < size) {
                iZzy += zzgpt.zzy(((Integer) list.get(i10)).intValue());
                i10++;
            }
        }
        return iZzy;
    }

    public static int zzf(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzgpt.zzE(i10 << 3) + 4) * size;
    }

    public static int zzg(List list) {
        return list.size() * 4;
    }

    public static int zzh(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzgpt.zzE(i10 << 3) + 8) * size;
    }

    public static int zzi(List list) {
        return list.size() * 8;
    }

    public static int zzj(int i10, List list, zzgsp zzgspVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzx = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iZzx += zzgpt.zzx(i10, (zzgrw) list.get(i11), zzgspVar);
        }
        return iZzx;
    }

    public static int zzk(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzgpt.zzD(i10) * size) + zzl(list);
    }

    public static int zzl(List list) {
        int iZzy;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgqn) {
            zzgqn zzgqnVar = (zzgqn) list;
            iZzy = 0;
            while (i10 < size) {
                iZzy += zzgpt.zzy(zzgqnVar.zze(i10));
                i10++;
            }
        } else {
            iZzy = 0;
            while (i10 < size) {
                iZzy += zzgpt.zzy(((Integer) list.get(i10)).intValue());
                i10++;
            }
        }
        return iZzy;
    }

    public static int zzm(int i10, List list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        return (zzgpt.zzD(i10) * list.size()) + zzn(list);
    }

    public static int zzn(List list) {
        int iZzF;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgrl) {
            zzgrl zzgrlVar = (zzgrl) list;
            iZzF = 0;
            while (i10 < size) {
                iZzF += zzgpt.zzF(zzgrlVar.zze(i10));
                i10++;
            }
        } else {
            iZzF = 0;
            while (i10 < size) {
                iZzF += zzgpt.zzF(((Long) list.get(i10)).longValue());
                i10++;
            }
        }
        return iZzF;
    }

    public static int zzo(int i10, Object obj, zzgsp zzgspVar) {
        if (!(obj instanceof zzgrc)) {
            return zzgpt.zzE(i10 << 3) + zzgpt.zzA((zzgrw) obj, zzgspVar);
        }
        int i11 = zzgpt.zzf;
        int iZza = ((zzgrc) obj).zza();
        return zzgpt.zzE(i10 << 3) + zzgpt.zzE(iZza) + iZza;
    }

    public static int zzp(int i10, List list, zzgsp zzgspVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzD = zzgpt.zzD(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            iZzD = (obj instanceof zzgrc ? zzgpt.zzz((zzgrc) obj) : zzgpt.zzA((zzgrw) obj, zzgspVar)) + iZzD;
        }
        return iZzD;
    }

    public static int zzq(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzgpt.zzD(i10) * size) + zzr(list);
    }

    public static int zzr(List list) {
        int iZzE;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgqn) {
            zzgqn zzgqnVar = (zzgqn) list;
            iZzE = 0;
            while (i10 < size) {
                int iZze = zzgqnVar.zze(i10);
                iZzE += zzgpt.zzE((iZze >> 31) ^ (iZze + iZze));
                i10++;
            }
        } else {
            iZzE = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iZzE += zzgpt.zzE((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
        }
        return iZzE;
    }

    public static int zzs(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzgpt.zzD(i10) * size) + zzt(list);
    }

    public static int zzt(List list) {
        int iZzF;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgrl) {
            zzgrl zzgrlVar = (zzgrl) list;
            iZzF = 0;
            while (i10 < size) {
                long jZze = zzgrlVar.zze(i10);
                iZzF += zzgpt.zzF((jZze >> 63) ^ (jZze + jZze));
                i10++;
            }
        } else {
            iZzF = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iZzF += zzgpt.zzF((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
        }
        return iZzF;
    }

    public static int zzu(int i10, List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        boolean z10 = list instanceof zzgre;
        int iZzD = zzgpt.zzD(i10) * size;
        if (z10) {
            zzgre zzgreVar = (zzgre) list;
            while (i11 < size) {
                Object objZzf = zzgreVar.zzf(i11);
                iZzD = (objZzf instanceof zzgpe ? zzgpt.zzw((zzgpe) objZzf) : zzgpt.zzC((String) objZzf)) + iZzD;
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                iZzD = (obj instanceof zzgpe ? zzgpt.zzw((zzgpe) obj) : zzgpt.zzC((String) obj)) + iZzD;
                i11++;
            }
        }
        return iZzD;
    }

    public static int zzv(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzgpt.zzD(i10) * size) + zzw(list);
    }

    public static int zzw(List list) {
        int iZzE;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgqn) {
            zzgqn zzgqnVar = (zzgqn) list;
            iZzE = 0;
            while (i10 < size) {
                iZzE += zzgpt.zzE(zzgqnVar.zze(i10));
                i10++;
            }
        } else {
            iZzE = 0;
            while (i10 < size) {
                iZzE += zzgpt.zzE(((Integer) list.get(i10)).intValue());
                i10++;
            }
        }
        return iZzE;
    }

    public static int zzx(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzgpt.zzD(i10) * size) + zzy(list);
    }

    public static int zzy(List list) {
        int iZzF;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgrl) {
            zzgrl zzgrlVar = (zzgrl) list;
            iZzF = 0;
            while (i10 < size) {
                iZzF += zzgpt.zzF(zzgrlVar.zze(i10));
                i10++;
            }
        } else {
            iZzF = 0;
            while (i10 < size) {
                iZzF += zzgpt.zzF(((Long) list.get(i10)).longValue());
                i10++;
            }
        }
        return iZzF;
    }

    public static zzgtg zzz() {
        return zzb;
    }
}
