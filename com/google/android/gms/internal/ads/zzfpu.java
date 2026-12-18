package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
final class zzfpu extends AbstractMap implements Serializable {
    private static final Object zzd = new Object();

    @CheckForNull
    transient int[] zza;

    @CheckForNull
    transient Object[] zzb;

    @CheckForNull
    transient Object[] zzc;

    @CheckForNull
    private transient Object zze;
    private transient int zzf;
    private transient int zzg;

    @CheckForNull
    private transient Set zzh;

    @CheckForNull
    private transient Set zzi;

    @CheckForNull
    private transient Collection zzj;

    public zzfpu() {
        zzl(3);
    }

    public zzfpu(int i10) {
        zzl(8);
    }

    public static /* synthetic */ int zzb(zzfpu zzfpuVar) {
        int i10 = zzfpuVar.zzg;
        zzfpuVar.zzg = i10 - 1;
        return i10;
    }

    public static /* synthetic */ Object zzi(zzfpu zzfpuVar) {
        Object obj = zzfpuVar.zze;
        obj.getClass();
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzo() {
        return (1 << (this.zzf & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzp(@CheckForNull Object obj) {
        if (zzn()) {
            return -1;
        }
        int iZzb = zzfqc.zzb(obj);
        int iZzo = zzo();
        Object obj2 = this.zze;
        obj2.getClass();
        int iZzc = zzfpv.zzc(obj2, iZzb & iZzo);
        if (iZzc != 0) {
            int i10 = ~iZzo;
            int i11 = iZzb & i10;
            do {
                int i12 = iZzc - 1;
                int[] iArr = this.zza;
                iArr.getClass();
                int i13 = iArr[i12];
                if ((i13 & i10) == i11) {
                    Object[] objArr = this.zzb;
                    objArr.getClass();
                    if (zzfnp.zza(obj, objArr[i12])) {
                        return i12;
                    }
                }
                iZzc = i13 & iZzo;
            } while (iZzc != 0);
        }
        return -1;
    }

    private final int zzq(int i10, int i11, int i12, int i13) {
        int i14 = i11 - 1;
        Object objZzd = zzfpv.zzd(i11);
        if (i13 != 0) {
            zzfpv.zze(objZzd, i12 & i14, i13 + 1);
        }
        Object obj = this.zze;
        obj.getClass();
        int[] iArr = this.zza;
        iArr.getClass();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iZzc = zzfpv.zzc(obj, i15);
            while (iZzc != 0) {
                int i16 = iZzc - 1;
                int i17 = iArr[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int iZzc2 = zzfpv.zzc(objZzd, i19);
                zzfpv.zze(objZzd, i19, iZzc);
                iArr[i16] = ((~i14) & i18) | (iZzc2 & i14);
                iZzc = i17 & i10;
            }
        }
        this.zze = objZzd;
        zzs(i14);
        return i14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzr(@CheckForNull Object obj) {
        if (zzn()) {
            return zzd;
        }
        int iZzo = zzo();
        Object obj2 = this.zze;
        obj2.getClass();
        int[] iArr = this.zza;
        iArr.getClass();
        Object[] objArr = this.zzb;
        objArr.getClass();
        int iZzb = zzfpv.zzb(obj, null, iZzo, obj2, iArr, objArr, null);
        if (iZzb == -1) {
            return zzd;
        }
        Object[] objArr2 = this.zzc;
        objArr2.getClass();
        Object obj3 = objArr2[iZzb];
        zzm(iZzb, iZzo);
        this.zzg--;
        zzk();
        return obj3;
    }

    private final void zzs(int i10) {
        this.zzf = ((32 - Integer.numberOfLeadingZeros(i10)) & 31) | (this.zzf & (-32));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (zzn()) {
            return;
        }
        zzk();
        Map mapZzj = zzj();
        if (mapZzj == null) {
            Object[] objArr = this.zzb;
            objArr.getClass();
            Arrays.fill(objArr, 0, this.zzg, (Object) null);
            Object[] objArr2 = this.zzc;
            objArr2.getClass();
            Arrays.fill(objArr2, 0, this.zzg, (Object) null);
            Object obj = this.zze;
            obj.getClass();
            if (obj instanceof byte[]) {
                Arrays.fill((byte[]) obj, (byte) 0);
            } else if (obj instanceof short[]) {
                Arrays.fill((short[]) obj, (short) 0);
            } else {
                Arrays.fill((int[]) obj, 0);
            }
            int[] iArr = this.zza;
            iArr.getClass();
            Arrays.fill(iArr, 0, this.zzg, 0);
        } else {
            this.zzf = zzfsr.zzb(size(), 3, 1073741823);
            mapZzj.clear();
            this.zze = null;
        }
        this.zzg = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(@CheckForNull Object obj) {
        Map mapZzj = zzj();
        if (mapZzj != null) {
            return mapZzj.containsKey(obj);
        }
        return zzp(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(@CheckForNull Object obj) {
        Map mapZzj = zzj();
        if (mapZzj != null) {
            return mapZzj.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.zzg; i10++) {
            Object[] objArr = this.zzc;
            objArr.getClass();
            if (zzfnp.zza(obj, objArr[i10])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.zzi;
        if (set != null) {
            return set;
        }
        zzfpp zzfppVar = new zzfpp(this);
        this.zzi = zzfppVar;
        return zzfppVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final Object get(@CheckForNull Object obj) {
        Map mapZzj = zzj();
        if (mapZzj != null) {
            return mapZzj.get(obj);
        }
        int iZzp = zzp(obj);
        if (iZzp == -1) {
            return null;
        }
        Object[] objArr = this.zzc;
        objArr.getClass();
        return objArr[iZzp];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.zzh;
        if (set != null) {
            return set;
        }
        zzfpr zzfprVar = new zzfpr(this);
        this.zzh = zzfprVar;
        return zzfprVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0077 A[EDGE_INSN: B:15:0x0077->B:37:0x00f2 BREAK  A[LOOP:0: B:18:0x008e->B:44:0x014b]] */
    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final Object put(Object obj, Object obj2) {
        int iMin;
        if (zzn()) {
            zzfnu.zzi(zzn(), "Arrays already allocated");
            int i10 = this.zzf;
            int iMax = Math.max(i10 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.zze = zzfpv.zzd(iMax2);
            zzs(iMax2 - 1);
            this.zza = new int[i10];
            this.zzb = new Object[i10];
            this.zzc = new Object[i10];
        }
        Map mapZzj = zzj();
        if (mapZzj != null) {
            return mapZzj.put(obj, obj2);
        }
        int[] iArr = this.zza;
        iArr.getClass();
        Object[] objArr = this.zzb;
        objArr.getClass();
        Object[] objArr2 = this.zzc;
        objArr2.getClass();
        int i11 = this.zzg;
        int i12 = i11 + 1;
        int iZzb = zzfqc.zzb(obj);
        int iZzo = zzo();
        int i13 = iZzb & iZzo;
        Object obj3 = this.zze;
        obj3.getClass();
        int iZzc = zzfpv.zzc(obj3, i13);
        if (iZzc != 0) {
            int i14 = ~iZzo;
            int i15 = iZzb & i14;
            int i16 = 0;
            while (true) {
                int i17 = iZzc - 1;
                int i18 = iArr[i17];
                int i19 = i18 & i14;
                if (i19 == i15 && zzfnp.zza(obj, objArr[i17])) {
                    Object obj4 = objArr2[i17];
                    objArr2[i17] = obj2;
                    return obj4;
                }
                int i20 = i18 & iZzo;
                i16++;
                if (i20 == 0) {
                    if (i16 < 9) {
                        if (i12 <= iZzo) {
                            iArr[i17] = (i12 & iZzo) | i19;
                            break;
                        }
                        iZzo = zzq(iZzo, zzfpv.zza(iZzo), iZzb, i11);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(zzo() + 1, 1.0f);
                    int iZze = zze();
                    while (iZze >= 0) {
                        Object[] objArr3 = this.zzb;
                        objArr3.getClass();
                        Object obj5 = objArr3[iZze];
                        Object[] objArr4 = this.zzc;
                        objArr4.getClass();
                        linkedHashMap.put(obj5, objArr4[iZze]);
                        iZze = zzf(iZze);
                    }
                    this.zze = linkedHashMap;
                    this.zza = null;
                    this.zzb = null;
                    this.zzc = null;
                    zzk();
                    return linkedHashMap.put(obj, obj2);
                }
                iZzc = i20;
            }
        } else {
            if (i12 > iZzo) {
                iZzo = zzq(iZzo, zzfpv.zza(iZzo), iZzb, i11);
                break;
            }
            Object obj6 = this.zze;
            obj6.getClass();
            zzfpv.zze(obj6, i13, i12);
        }
        int[] iArr2 = this.zza;
        iArr2.getClass();
        int length = iArr2.length;
        if (i12 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            int[] iArr3 = this.zza;
            iArr3.getClass();
            this.zza = Arrays.copyOf(iArr3, iMin);
            Object[] objArr5 = this.zzb;
            objArr5.getClass();
            this.zzb = Arrays.copyOf(objArr5, iMin);
            Object[] objArr6 = this.zzc;
            objArr6.getClass();
            this.zzc = Arrays.copyOf(objArr6, iMin);
        }
        int i21 = (~iZzo) & iZzb;
        int[] iArr4 = this.zza;
        iArr4.getClass();
        iArr4[i11] = i21;
        Object[] objArr7 = this.zzb;
        objArr7.getClass();
        objArr7[i11] = obj;
        Object[] objArr8 = this.zzc;
        objArr8.getClass();
        objArr8[i11] = obj2;
        this.zzg = i12;
        zzk();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final Object remove(@CheckForNull Object obj) {
        Map mapZzj = zzj();
        if (mapZzj != null) {
            return mapZzj.remove(obj);
        }
        Object objZzr = zzr(obj);
        if (objZzr == zzd) {
            return null;
        }
        return objZzr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapZzj = zzj();
        return mapZzj != null ? mapZzj.size() : this.zzg;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.zzj;
        if (collection != null) {
            return collection;
        }
        zzfpt zzfptVar = new zzfpt(this);
        this.zzj = zzfptVar;
        return zzfptVar;
    }

    public final int zze() {
        return isEmpty() ? -1 : 0;
    }

    public final int zzf(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.zzg) {
            return i11;
        }
        return -1;
    }

    @CheckForNull
    public final Map zzj() {
        Object obj = this.zze;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void zzk() {
        this.zzf += 32;
    }

    public final void zzl(int i10) {
        this.zzf = zzfsr.zzb(8, 1, 1073741823);
    }

    public final void zzm(int i10, int i11) {
        Object obj = this.zze;
        obj.getClass();
        int[] iArr = this.zza;
        iArr.getClass();
        Object[] objArr = this.zzb;
        objArr.getClass();
        Object[] objArr2 = this.zzc;
        objArr2.getClass();
        int size = size() - 1;
        if (i10 >= size) {
            objArr[i10] = null;
            objArr2[i10] = null;
            iArr[i10] = 0;
            return;
        }
        Object obj2 = objArr[size];
        objArr[i10] = obj2;
        objArr2[i10] = objArr2[size];
        objArr[size] = null;
        objArr2[size] = null;
        iArr[i10] = iArr[size];
        iArr[size] = 0;
        int iZzb = zzfqc.zzb(obj2) & i11;
        int iZzc = zzfpv.zzc(obj, iZzb);
        int i12 = size + 1;
        if (iZzc == i12) {
            zzfpv.zze(obj, iZzb, i10 + 1);
            return;
        }
        while (true) {
            int i13 = iZzc - 1;
            int i14 = iArr[i13];
            int i15 = i14 & i11;
            if (i15 == i12) {
                iArr[i13] = ((i10 + 1) & i11) | (i14 & (~i11));
                return;
            }
            iZzc = i15;
        }
    }

    public final boolean zzn() {
        return this.zze == null;
    }
}
