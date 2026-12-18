package com.google.android.gms.internal.ads;

import ab.x;
import android.os.RemoteException;
import com.google.android.gms.common.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbvm implements x {
    private final zzbnl zza;

    public zzbvm(zzbnl zzbnlVar) {
        this.zza = zzbnlVar;
    }

    @Override // ab.c
    public final void onAdClosed() {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdClosed.");
        try {
            this.zza.zzf();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.x
    public final void onAdFailedToShow(String str) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdFailedToShow.");
        zzbza.zzj("Mediation ad failed to show: ".concat(String.valueOf(str)));
        try {
            this.zza.zzl(str);
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.x
    public final void onAdFailedToShow(oa.a aVar) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdFailedToShow.");
        zzbza.zzj("Mediation ad failed to show: Error Code = " + aVar.f15026a + ". Error Message = " + aVar.f15027b + " Error Domain = " + aVar.f15028c);
        try {
            this.zza.zzk(aVar.a());
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.c
    public final void onAdOpened() {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdOpened.");
        try {
            this.zza.zzp();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.x
    public final void onUserEarnedReward(fb.b bVar) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onUserEarnedReward.");
        try {
            this.zza.zzt(new zzbvn(bVar));
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.x, ab.t
    public final void onVideoComplete() {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onVideoComplete.");
        try {
            this.zza.zzu();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.x
    public final void onVideoStart() {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onVideoStart.");
        try {
            this.zza.zzy();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.c
    public final void reportAdClicked() {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called reportAdClicked.");
        try {
            this.zza.zze();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.c
    public final void reportAdImpression() {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called reportAdImpression.");
        try {
            this.zza.zzm();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }
}
