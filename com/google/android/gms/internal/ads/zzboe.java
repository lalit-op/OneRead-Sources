package com.google.android.gms.internal.ads;

import ab.h;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
final class zzboe implements ab.e {
    final /* synthetic */ zzbnl zza;
    final /* synthetic */ zzbof zzb;

    public zzboe(zzbof zzbofVar, zzbnl zzbnlVar) {
        this.zzb = zzbofVar;
        this.zza = zzbnlVar;
    }

    public final void onFailure(String str) {
        try {
            zzbza.zze(this.zzb.zza.getClass().getCanonicalName() + "failed to loaded mediation ad: " + str);
            this.zza.zzi(0, str);
            this.zza.zzg(0);
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // ab.e
    public final void onFailure(oa.a aVar) {
        try {
            String canonicalName = this.zzb.zza.getClass().getCanonicalName();
            int i10 = aVar.f15026a;
            int i11 = aVar.f15026a;
            String str = aVar.f15027b;
            zzbza.zze(canonicalName + "failed to load mediation ad: ErrorCode = " + i10 + ". ErrorMessage = " + str + ". ErrorDomain = " + aVar.f15028c);
            this.zza.zzh(aVar.a());
            this.zza.zzi(i11, str);
            this.zza.zzg(i11);
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // ab.e
    public final /* bridge */ /* synthetic */ Object onSuccess(Object obj) {
        try {
            this.zzb.zzj = (h) obj;
            this.zza.zzo();
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
        return new zzbnw(this.zza);
    }
}
