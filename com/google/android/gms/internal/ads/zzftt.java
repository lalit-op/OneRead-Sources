package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzftt extends zzfti {

    @CheckForNull
    private List zza;

    public zzftt(zzfqf zzfqfVar, boolean z10) {
        super(zzfqfVar, true, true);
        List listEmptyList = zzfqfVar.isEmpty() ? Collections.emptyList() : zzfqy.zza(zzfqfVar.size());
        for (int i10 = 0; i10 < zzfqfVar.size(); i10++) {
            listEmptyList.add(null);
        }
        this.zza = listEmptyList;
    }

    public abstract Object zzH(List list);

    @Override // com.google.android.gms.internal.ads.zzfti
    public final void zzg(int i10, Object obj) {
        List list = this.zza;
        if (list != null) {
            list.set(i10, new zzfts(obj));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfti
    public final void zzv() {
        List list = this.zza;
        if (list != null) {
            zzd(zzH(list));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfti
    public final void zzz(int i10) {
        super.zzz(i10);
        this.zza = null;
    }
}
