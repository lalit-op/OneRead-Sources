package com.google.android.gms.internal.ads;

import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
final class zzftn extends zzftk {
    private zzftn() {
        super(null);
    }

    public /* synthetic */ zzftn(zzftm zzftmVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzftk
    public final int zza(zzfto zzftoVar) {
        int i10;
        synchronized (zzftoVar) {
            i10 = zzftoVar.remaining - 1;
            zzftoVar.remaining = i10;
        }
        return i10;
    }

    @Override // com.google.android.gms.internal.ads.zzftk
    public final void zzb(zzfto zzftoVar, @CheckForNull Set set, Set set2) {
        synchronized (zzftoVar) {
            if (zzftoVar.seenExceptions == null) {
                zzftoVar.seenExceptions = set2;
            }
        }
    }
}
