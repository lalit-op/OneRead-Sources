package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzmv {
    public static final /* synthetic */ int zza = 0;
    private static final Class zzb;
    private static final zznk zzc;
    private static final zznk zzd;
    private static final zznk zze;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zzb = cls;
        zzc = zzX(false);
        zzd = zzX(true);
        zze = new zznm();
    }

    public static zznk zzA() {
        return zze;
    }

    public static Object zzB(Object obj, int i10, int i11, Object obj2, zznk zznkVar) {
        if (obj2 == null) {
            obj2 = zznkVar.zzc(obj);
        }
        zznkVar.zzf(obj2, i10, i11);
        return obj2;
    }

    public static void zzC(zznk zznkVar, Object obj, Object obj2) {
        zznkVar.zzh(obj, zznkVar.zze(zznkVar.zzd(obj), zznkVar.zzd(obj2)));
    }

    public static void zzD(Class cls) {
        Class cls2;
        if (!zzlb.class.isAssignableFrom(cls) && (cls2 = zzb) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zzE(int i10, List list, zzoc zzocVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzocVar.zzc(i10, list, z10);
    }

    public static void zzF(int i10, List list, zzoc zzocVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzocVar.zze(i10, list);
    }

    public static void zzG(int i10, List list, zzoc zzocVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzocVar.zzg(i10, list, z10);
    }

    public static void zzH(int i10, List list, zzoc zzocVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzocVar.zzj(i10, list, z10);
    }

    public static void zzI(int i10, List list, zzoc zzocVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzocVar.zzl(i10, list, z10);
    }

    public static void zzJ(int i10, List list, zzoc zzocVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzocVar.zzn(i10, list, z10);
    }

    public static void zzK(int i10, List list, zzoc zzocVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzocVar.zzp(i10, list, z10);
    }

    public static void zzL(int i10, List list, zzoc zzocVar, zzmt zzmtVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((zzkj) zzocVar).zzq(i10, list.get(i11), zzmtVar);
        }
    }

    public static void zzM(int i10, List list, zzoc zzocVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzocVar.zzs(i10, list, z10);
    }

    public static void zzN(int i10, List list, zzoc zzocVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzocVar.zzu(i10, list, z10);
    }

    public static void zzO(int i10, List list, zzoc zzocVar, zzmt zzmtVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((zzkj) zzocVar).zzv(i10, list.get(i11), zzmtVar);
        }
    }

    public static void zzP(int i10, List list, zzoc zzocVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzocVar.zzx(i10, list, z10);
    }

    public static void zzQ(int i10, List list, zzoc zzocVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzocVar.zzz(i10, list, z10);
    }

    public static void zzR(int i10, List list, zzoc zzocVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzocVar.zzB(i10, list, z10);
    }

    public static void zzS(int i10, List list, zzoc zzocVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzocVar.zzD(i10, list, z10);
    }

    public static void zzT(int i10, List list, zzoc zzocVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzocVar.zzG(i10, list);
    }

    public static void zzU(int i10, List list, zzoc zzocVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzocVar.zzI(i10, list, z10);
    }

    public static void zzV(int i10, List list, zzoc zzocVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzocVar.zzK(i10, list, z10);
    }

    public static boolean zzW(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private static zznk zzX(boolean z10) {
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
            return (zznk) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static int zza(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzki.zzx(i10 << 3) + 1) * size;
    }

    public static int zzb(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzx = zzki.zzx(i10 << 3) * size;
        for (int i11 = 0; i11 < list.size(); i11++) {
            int iZzd = ((zzka) list.get(i11)).zzd();
            iZzx += zzki.zzx(iZzd) + iZzd;
        }
        return iZzx;
    }

    public static int zzc(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzki.zzx(i10 << 3) * size) + zzd(list);
    }

    public static int zzd(List list) {
        int iZzu;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzlc) {
            zzlc zzlcVar = (zzlc) list;
            iZzu = 0;
            while (i10 < size) {
                iZzu += zzki.zzu(zzlcVar.zze(i10));
                i10++;
            }
        } else {
            iZzu = 0;
            while (i10 < size) {
                iZzu += zzki.zzu(((Integer) list.get(i10)).intValue());
                i10++;
            }
        }
        return iZzu;
    }

    public static int zze(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzki.zzx(i10 << 3) + 4) * size;
    }

    public static int zzf(List list) {
        return list.size() * 4;
    }

    public static int zzg(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzki.zzx(i10 << 3) + 8) * size;
    }

    public static int zzh(List list) {
        return list.size() * 8;
    }

    public static int zzi(int i10, List list, zzmt zzmtVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzt = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iZzt += zzki.zzt(i10, (zzmi) list.get(i11), zzmtVar);
        }
        return iZzt;
    }

    public static int zzj(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzki.zzx(i10 << 3) * size) + zzk(list);
    }

    public static int zzk(List list) {
        int iZzu;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzlc) {
            zzlc zzlcVar = (zzlc) list;
            iZzu = 0;
            while (i10 < size) {
                iZzu += zzki.zzu(zzlcVar.zze(i10));
                i10++;
            }
        } else {
            iZzu = 0;
            while (i10 < size) {
                iZzu += zzki.zzu(((Integer) list.get(i10)).intValue());
                i10++;
            }
        }
        return iZzu;
    }

    public static int zzl(int i10, List list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        return (zzki.zzx(i10 << 3) * list.size()) + zzm(list);
    }

    public static int zzm(List list) {
        int iZzy;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzlx) {
            zzlx zzlxVar = (zzlx) list;
            iZzy = 0;
            while (i10 < size) {
                iZzy += zzki.zzy(zzlxVar.zza(i10));
                i10++;
            }
        } else {
            iZzy = 0;
            while (i10 < size) {
                iZzy += zzki.zzy(((Long) list.get(i10)).longValue());
                i10++;
            }
        }
        return iZzy;
    }

    public static int zzn(int i10, Object obj, zzmt zzmtVar) {
        if (!(obj instanceof zzlo)) {
            return zzki.zzx(i10 << 3) + zzki.zzv((zzmi) obj, zzmtVar);
        }
        int i11 = zzki.zzb;
        int iZza = ((zzlo) obj).zza();
        return zzki.zzx(i10 << 3) + zzki.zzx(iZza) + iZza;
    }

    public static int zzo(int i10, List list, zzmt zzmtVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzx = zzki.zzx(i10 << 3) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            if (obj instanceof zzlo) {
                int iZza = ((zzlo) obj).zza();
                iZzx = zzki.zzx(iZza) + iZza + iZzx;
            } else {
                iZzx = zzki.zzv((zzmi) obj, zzmtVar) + iZzx;
            }
        }
        return iZzx;
    }

    public static int zzp(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzki.zzx(i10 << 3) * size) + zzq(list);
    }

    public static int zzq(List list) {
        int iZzx;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzlc) {
            zzlc zzlcVar = (zzlc) list;
            iZzx = 0;
            while (i10 < size) {
                int iZze = zzlcVar.zze(i10);
                iZzx += zzki.zzx((iZze >> 31) ^ (iZze + iZze));
                i10++;
            }
        } else {
            iZzx = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iZzx += zzki.zzx((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
        }
        return iZzx;
    }

    public static int zzr(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzki.zzx(i10 << 3) * size) + zzs(list);
    }

    public static int zzs(List list) {
        int iZzy;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzlx) {
            zzlx zzlxVar = (zzlx) list;
            iZzy = 0;
            while (i10 < size) {
                long jZza = zzlxVar.zza(i10);
                iZzy += zzki.zzy((jZza >> 63) ^ (jZza + jZza));
                i10++;
            }
        } else {
            iZzy = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iZzy += zzki.zzy((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
        }
        return iZzy;
    }

    public static int zzt(int i10, List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int i12 = zzki.zzb;
        boolean z10 = list instanceof zzlq;
        int iZzx = zzki.zzx(i10 << 3) * size;
        if (z10) {
            zzlq zzlqVar = (zzlq) list;
            while (i11 < size) {
                Object objZzf = zzlqVar.zzf(i11);
                if (objZzf instanceof zzka) {
                    int iZzd = ((zzka) objZzf).zzd();
                    iZzx = zzki.zzx(iZzd) + iZzd + iZzx;
                } else {
                    iZzx = zzki.zzw((String) objZzf) + iZzx;
                }
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                if (obj instanceof zzka) {
                    int iZzd2 = ((zzka) obj).zzd();
                    iZzx = zzki.zzx(iZzd2) + iZzd2 + iZzx;
                } else {
                    iZzx = zzki.zzw((String) obj) + iZzx;
                }
                i11++;
            }
        }
        return iZzx;
    }

    public static int zzu(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzki.zzx(i10 << 3) * size) + zzv(list);
    }

    public static int zzv(List list) {
        int iZzx;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzlc) {
            zzlc zzlcVar = (zzlc) list;
            iZzx = 0;
            while (i10 < size) {
                iZzx += zzki.zzx(zzlcVar.zze(i10));
                i10++;
            }
        } else {
            iZzx = 0;
            while (i10 < size) {
                iZzx += zzki.zzx(((Integer) list.get(i10)).intValue());
                i10++;
            }
        }
        return iZzx;
    }

    public static int zzw(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzki.zzx(i10 << 3) * size) + zzx(list);
    }

    public static int zzx(List list) {
        int iZzy;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzlx) {
            zzlx zzlxVar = (zzlx) list;
            iZzy = 0;
            while (i10 < size) {
                iZzy += zzki.zzy(zzlxVar.zza(i10));
                i10++;
            }
        } else {
            iZzy = 0;
            while (i10 < size) {
                iZzy += zzki.zzy(((Long) list.get(i10)).longValue());
                i10++;
            }
        }
        return iZzy;
    }

    public static zznk zzy() {
        return zzc;
    }

    public static zznk zzz() {
        return zzd;
    }
}
