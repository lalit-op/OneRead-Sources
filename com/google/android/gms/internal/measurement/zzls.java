package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzls extends zzlw {
    private static final Class zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzls() {
        super(null);
    }

    public /* synthetic */ zzls(zzlr zzlrVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzlw
    public final void zza(Object obj, long j10) {
        Object objUnmodifiableList;
        List list = (List) zznu.zzf(obj, j10);
        if (list instanceof zzlq) {
            objUnmodifiableList = ((zzlq) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzmp) && (list instanceof zzli)) {
                zzli zzliVar = (zzli) list;
                if (zzliVar.zzc()) {
                    zzliVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zznu.zzs(obj, j10, objUnmodifiableList);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0094 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:34:0x009c  */
    @Override // com.google.android.gms.internal.measurement.zzlw
    public final void zzb(Object obj, Object obj2, long j10) {
        List list;
        List list2;
        int size;
        List listZzd;
        List list3 = (List) zznu.zzf(obj2, j10);
        int size2 = list3.size();
        List list4 = (List) zznu.zzf(obj, j10);
        if (!list4.isEmpty()) {
            if (!zza.isAssignableFrom(list4.getClass())) {
                if (list4 instanceof zznp) {
                    zzlp zzlpVar = new zzlp(list4.size() + size2);
                    zzlpVar.addAll(zzlpVar.size(), (zznp) list4);
                    list = zzlpVar;
                } else {
                    boolean z10 = list4 instanceof zzmp;
                    list2 = list4;
                    if (z10) {
                        boolean z11 = list4 instanceof zzli;
                        list2 = list4;
                        if (z11) {
                            zzli zzliVar = (zzli) list4;
                            list2 = list4;
                            if (!zzliVar.zzc()) {
                                listZzd = zzliVar.zzd(list4.size() + size2);
                            }
                        }
                    }
                }
                size = list2.size();
                int size3 = list3.size();
                if (size > 0 && size3 > 0) {
                    list2.addAll(list3);
                }
                if (size > 0) {
                    list3 = list2;
                }
                zznu.zzs(obj, j10, list3);
            }
            ArrayList arrayList = new ArrayList(list4.size() + size2);
            arrayList.addAll(list4);
            list = arrayList;
            zznu.zzs(obj, j10, list);
            list2 = list;
            size = list2.size();
            int size4 = list3.size();
            if (size > 0) {
                list2.addAll(list3);
            }
            if (size > 0) {
                list3 = list2;
            }
            zznu.zzs(obj, j10, list3);
        }
        if (list4 instanceof zzlq) {
            listZzd = new zzlp(size2);
        } else {
            listZzd = ((list4 instanceof zzmp) && (list4 instanceof zzli)) ? ((zzli) list4).zzd(size2) : new ArrayList(size2);
        }
        zznu.zzs(obj, j10, listZzd);
        list2 = listZzd;
        size = list2.size();
        int size5 = list3.size();
        if (size > 0) {
            list2.addAll(list3);
        }
        if (size > 0) {
            list3 = list2;
        }
        zznu.zzs(obj, j10, list3);
    }
}
