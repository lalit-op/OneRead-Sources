package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzbzn;
import com.google.android.gms.internal.ads.zzduf;
import com.google.android.gms.internal.ads.zzfbv;
import com.google.android.gms.internal.ads.zzfuu;
import com.google.android.gms.internal.ads.zzgwy;
import com.google.android.gms.internal.ads.zzgxg;
import com.google.android.gms.internal.ads.zzgxl;

/* JADX INFO: loaded from: classes.dex */
public final class m implements zzgwy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzgxl f7165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zzgxl f7166b;

    public m(zzfbv zzfbvVar, zzduf zzdufVar) {
        this.f7165a = zzfbvVar;
        this.f7166b = zzdufVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    public final Object zzb() {
        zzfuu zzfuuVar = zzbzn.zza;
        zzgxg.zzb(zzfuuVar);
        return new l(zzfuuVar, ((zzduf) this.f7166b).zzb());
    }
}
