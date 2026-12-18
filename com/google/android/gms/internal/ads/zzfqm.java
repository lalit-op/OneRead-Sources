package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfqm {
    Object[] zza;
    int zzb;
    zzfql zzc;

    public zzfqm() {
        this(4);
    }

    public zzfqm(int i10) {
        this.zza = new Object[i10 + i10];
        this.zzb = 0;
    }

    private final void zzd(int i10) {
        Object[] objArr = this.zza;
        int length = objArr.length;
        int i11 = i10 + i10;
        if (i11 > length) {
            this.zza = Arrays.copyOf(objArr, zzfqe.zze(length, i11));
        }
    }

    public final zzfqm zza(Object obj, Object obj2) {
        zzd(this.zzb + 1);
        zzfpj.zzb(obj, obj2);
        Object[] objArr = this.zza;
        int i10 = this.zzb;
        int i11 = i10 + i10;
        objArr[i11] = obj;
        objArr[i11 + 1] = obj2;
        this.zzb = i10 + 1;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzfqm zzb(Iterable iterable) {
        if (iterable instanceof Collection) {
            zzd(iterable.size() + this.zzb);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zza(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public final zzfqn zzc() {
        zzfql zzfqlVar = this.zzc;
        if (zzfqlVar != null) {
            throw zzfqlVar.zza();
        }
        zzfry zzfryVarZzi = zzfry.zzi(this.zzb, this.zza, this);
        zzfql zzfqlVar2 = this.zzc;
        if (zzfqlVar2 == null) {
            return zzfryVarZzi;
        }
        throw zzfqlVar2.zza();
    }
}
