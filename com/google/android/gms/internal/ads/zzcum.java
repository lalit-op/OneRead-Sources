package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcum extends zzczy implements wa.a {
    public zzcum(Set set) {
        super(set);
    }

    @Override // wa.a
    public final void onAdClicked() {
        zzp(new zzczx() { // from class: com.google.android.gms.internal.ads.zzcul
            @Override // com.google.android.gms.internal.ads.zzczx
            public final void zza(Object obj) {
                ((wa.a) obj).onAdClicked();
            }
        });
    }
}
