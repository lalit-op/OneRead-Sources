package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.ParametersAreNonnullByDefault;
import wa.g4;
import wa.x1;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzeie implements zzcwz {
    private final AtomicReference zza = new AtomicReference();

    public final void zza(x1 x1Var) {
        this.zza.set(x1Var);
    }

    @Override // com.google.android.gms.internal.ads.zzcwz
    public final void zzh(final g4 g4Var) {
        zzevh.zza(this.zza, new zzevg() { // from class: com.google.android.gms.internal.ads.zzeid
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((x1) obj).s(g4Var);
            }
        });
    }
}
