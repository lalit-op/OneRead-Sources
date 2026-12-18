package com.google.android.gms.internal.ads;

import zb.g;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfkz {
    public static zzfut zza(g gVar) {
        final zzfky zzfkyVar = new zzfky(gVar);
        gVar.c(zzfva.zzb(), new zb.c() { // from class: com.google.android.gms.internal.ads.zzfkx
            @Override // zb.c
            public final void onComplete(g gVar2) {
                zzfky zzfkyVar2 = zzfkyVar;
                if (gVar2.m()) {
                    zzfkyVar2.cancel(false);
                    return;
                }
                if (gVar2.o()) {
                    zzfkyVar2.zzd(gVar2.l());
                    return;
                }
                Exception excK = gVar2.k();
                if (excK == null) {
                    throw new IllegalStateException();
                }
                zzfkyVar2.zze(excK);
            }
        });
        return zzfkyVar;
    }
}
