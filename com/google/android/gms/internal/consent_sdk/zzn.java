package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import cd.a;
import cd.d;

/* JADX INFO: loaded from: classes2.dex */
final class zzn {
    private final Application zza;
    private final zzb zzb;
    private final zzam zzc;

    public zzn(Application application, zzb zzbVar, zzam zzamVar) {
        this.zza = application;
        this.zzb = zzbVar;
        this.zzc = zzamVar;
    }

    public final zzbu zzd(Activity activity, d dVar) {
        a aVar;
        a aVar2 = dVar.f5102b;
        if (aVar2 == null) {
            a.C0046a c0046a = new a.C0046a(this.zza);
            aVar = new a(zzbx.zzb() || c0046a.f5099a.contains(zzbx.zza(c0046a.f5100b)), c0046a);
        } else {
            aVar = aVar2;
        }
        return zzo.zza(new zzo(this, activity, aVar, dVar, null));
    }
}
