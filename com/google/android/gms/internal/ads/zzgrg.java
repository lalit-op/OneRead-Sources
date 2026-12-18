package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzgrg extends zzgrk {
    private static final Class zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzgrg() {
        super(null);
    }

    public /* synthetic */ zzgrg(zzgrf zzgrfVar) {
        super(null);
    }

    private static List zzf(Object obj, long j10, int i10) {
        List list;
        List listZzd;
        List list2 = (List) zzgtq.zzh(obj, j10);
        if (list2.isEmpty()) {
            if (list2 instanceof zzgre) {
                listZzd = new zzgrd(i10);
            } else {
                listZzd = ((list2 instanceof zzgsd) && (list2 instanceof zzgqv)) ? ((zzgqv) list2).zzd(i10) : new ArrayList(i10);
            }
            zzgtq.zzv(obj, j10, listZzd);
            return listZzd;
        }
        if (zza.isAssignableFrom(list2.getClass())) {
            ArrayList arrayList = new ArrayList(list2.size() + i10);
            arrayList.addAll(list2);
            list = arrayList;
        } else {
            if (!(list2 instanceof zzgtl)) {
                if (!(list2 instanceof zzgsd) || !(list2 instanceof zzgqv)) {
                    return list2;
                }
                zzgqv zzgqvVar = (zzgqv) list2;
                if (zzgqvVar.zzc()) {
                    return list2;
                }
                zzgqv zzgqvVarZzd = zzgqvVar.zzd(list2.size() + i10);
                zzgtq.zzv(obj, j10, zzgqvVarZzd);
                return zzgqvVarZzd;
            }
            zzgrd zzgrdVar = new zzgrd(list2.size() + i10);
            zzgrdVar.addAll(zzgrdVar.size(), (zzgtl) list2);
            list = zzgrdVar;
        }
        zzgtq.zzv(obj, j10, list);
        return list;
    }

    @Override // com.google.android.gms.internal.ads.zzgrk
    public final List zza(Object obj, long j10) {
        return zzf(obj, j10, 10);
    }

    @Override // com.google.android.gms.internal.ads.zzgrk
    public final void zzb(Object obj, long j10) {
        Object objUnmodifiableList;
        List list = (List) zzgtq.zzh(obj, j10);
        if (list instanceof zzgre) {
            objUnmodifiableList = ((zzgre) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzgsd) && (list instanceof zzgqv)) {
                zzgqv zzgqvVar = (zzgqv) list;
                if (zzgqvVar.zzc()) {
                    zzgqvVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzgtq.zzv(obj, j10, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.ads.zzgrk
    public final void zzc(Object obj, Object obj2, long j10) {
        List list = (List) zzgtq.zzh(obj2, j10);
        List listZzf = zzf(obj, j10, list.size());
        int size = listZzf.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listZzf.addAll(list);
        }
        if (size > 0) {
            list = listZzf;
        }
        zzgtq.zzv(obj, j10, list);
    }
}
