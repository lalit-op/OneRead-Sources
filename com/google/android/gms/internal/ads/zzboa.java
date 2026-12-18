package com.google.android.gms.internal.ads;

import ab.j;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
final class zzboa implements ab.e {
    final /* synthetic */ zzbnl zza;
    final /* synthetic */ zzbof zzb;

    public zzboa(zzbof zzbofVar, zzbnl zzbnlVar) {
        this.zzb = zzbofVar;
        this.zza = zzbnlVar;
    }

    public final void onFailure(String str) {
        onFailure(new oa.a(0, str, "undefined", null));
    }

    @Override // ab.e
    public final /* bridge */ /* synthetic */ Object onSuccess(Object obj) {
        j jVar = (j) obj;
        try {
            this.zzb.zze = jVar.getView();
            this.zza.zzo();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
        return new zzbnw(this.zza);
    }

    @Override // ab.e
    public final void onFailure(oa.a aVar) {
        try {
            String canonicalName = this.zzb.zza.getClass().getCanonicalName();
            int i10 = aVar.f15026a;
            int i11 = aVar.f15026a;
            String str = aVar.f15027b;
            zzbza.zze(canonicalName + "failed to loaded mediation ad: ErrorCode = " + i10 + ". ErrorMessage = " + str + ". ErrorDomain = " + aVar.f15028c);
            this.zza.zzh(aVar.a());
            this.zza.zzi(i11, str);
            this.zza.zzg(i11);
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }
}
