package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeqi implements zzepn {
    private final Executor zza;
    private final String zzb;
    private final PackageInfo zzc;
    private final zzbya zzd;

    public zzeqi(zzbya zzbyaVar, Executor executor, String str, PackageInfo packageInfo, int i10, byte[] bArr) {
        this.zzd = zzbyaVar;
        this.zza = executor;
        this.zzb = str;
        this.zzc = packageInfo;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 41;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return zzfuj.zzf(zzfuj.zzl(zzfuj.zzh(this.zzb), new zzfnj() { // from class: com.google.android.gms.internal.ads.zzeqg
            @Override // com.google.android.gms.internal.ads.zzfnj
            public final Object apply(Object obj) {
                return new zzeqj((String) obj);
            }
        }, this.zza), Throwable.class, new zzftq() { // from class: com.google.android.gms.internal.ads.zzeqh
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) {
                return this.zza.zzc((Throwable) obj);
            }
        }, this.zza);
    }

    public final /* synthetic */ zzfut zzc(Throwable th2) {
        return zzfuj.zzh(new zzeqj(this.zzb));
    }
}
