package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import va.q;
import ya.s;

/* JADX INFO: loaded from: classes2.dex */
public final class zzemh implements zzepn {
    private final zzfuu zza;

    public zzemh(zzfuu zzfuuVar) {
        this.zza = zzfuuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 20;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzemg
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str;
                q qVar = q.B;
                s sVar = qVar.f17169m;
                synchronized (sVar.f19214a) {
                    str = sVar.f19216c;
                }
                return new zzemi(str, qVar.f17169m.h());
            }
        });
    }
}
