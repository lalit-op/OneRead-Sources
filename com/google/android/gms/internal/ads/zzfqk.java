package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfqk extends zzfqf implements List, RandomAccess {
    private static final zzfsk zza = new zzfqi(zzfrt.zza, 0);

    public static zzfqh zzi() {
        return new zzfqh(4);
    }

    public static zzfqk zzj(Object[] objArr) {
        return zzk(objArr, objArr.length);
    }

    public static zzfqk zzk(Object[] objArr, int i10) {
        return i10 == 0 ? zzfrt.zza : new zzfrt(objArr, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzfqk zzl(Iterable iterable) {
        iterable.getClass();
        return zzm(iterable);
    }

    public static zzfqk zzm(Collection collection) {
        if (!(collection instanceof zzfqf)) {
            Object[] array = collection.toArray();
            int length = array.length;
            zzfrr.zzb(array, length);
            return zzk(array, length);
        }
        zzfqk zzfqkVarZzd = ((zzfqf) collection).zzd();
        if (!zzfqkVarZzd.zzf()) {
            return zzfqkVarZzd;
        }
        Object[] array2 = zzfqkVarZzd.toArray();
        return zzk(array2, array2.length);
    }

    public static zzfqk zzn(Object[] objArr) {
        if (objArr.length == 0) {
            return zzfrt.zza;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        int length = objArr2.length;
        zzfrr.zzb(objArr2, length);
        return zzk(objArr2, length);
    }

    public static zzfqk zzo() {
        return zzfrt.zza;
    }

    public static zzfqk zzp(Object obj) {
        Object[] objArr = {obj};
        zzfrr.zzb(objArr, 1);
        return zzk(objArr, 1);
    }

    public static zzfqk zzq(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        zzfrr.zzb(objArr, 2);
        return zzk(objArr, 2);
    }

    public static zzfqk zzr(Object obj, Object obj2, Object obj3) {
        Object[] objArr = {obj, obj2, obj3};
        zzfrr.zzb(objArr, 3);
        return zzk(objArr, 3);
    }

    public static zzfqk zzs(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5};
        zzfrr.zzb(objArr, 5);
        return zzk(objArr, 5);
    }

    public static zzfqk zzt(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Object[] objArr = {"3010", "3008", "1005", "1009", "2011", "2007"};
        zzfrr.zzb(objArr, 6);
        return zzk(objArr, 6);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzfqf, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i10 = 0; i10 < size; i10++) {
                        if (zzfnp.zza(get(i10), list.get(i10))) {
                        }
                    }
                    return true;
                }
                Iterator it = iterator();
                Iterator it2 = list.iterator();
                while (it.hasNext()) {
                    if (it2.hasNext() && zzfnp.zza(it.next(), it2.next())) {
                    }
                }
                if (!it2.hasNext()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i10 = 0; i10 < size; i10++) {
            iHashCode = (iHashCode * 31) + get(i10).hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.List
    public final int indexOf(@CheckForNull Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (obj.equals(get(i10))) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzfqf, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(@CheckForNull Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzfqf
    public int zza(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = get(i11);
        }
        return i10 + size;
    }

    @Override // com.google.android.gms.internal.ads.zzfqf
    @Deprecated
    public final zzfqk zzd() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfqf
    /* JADX INFO: renamed from: zze */
    public final zzfsj iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public zzfqk subList(int i10, int i11) {
        zzfnu.zzg(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? zzfrt.zza : new zzfqj(this, i10, i12);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: zzu, reason: merged with bridge method [inline-methods] */
    public final zzfsk listIterator(int i10) {
        zzfnu.zzb(i10, size(), "index");
        return isEmpty() ? zza : new zzfqi(this, i10);
    }
}
