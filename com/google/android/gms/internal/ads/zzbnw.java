package com.google.android.gms.internal.ads;

import ab.k;
import ab.q;
import ab.t;
import android.os.RemoteException;
import com.google.android.gms.common.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbnw implements k, q, t, ab.c {
    private final zzbnl zza;

    public zzbnw(zzbnl zzbnlVar) {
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

    @Override // ab.q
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

    @Override // ab.k, ab.q, ab.t
    public final void onAdLeftApplication() {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdLeftApplication.");
        try {
            this.zza.zzn();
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

    @Override // ab.t
    public final void onVideoComplete() {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onVideoComplete.");
        try {
            this.zza.zzu();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    public final void onVideoMute() {
    }

    public final void onVideoPause() {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onVideoPause.");
        try {
            this.zza.zzw();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    public final void onVideoPlay() {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onVideoPlay.");
        try {
            this.zza.zzx();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    public final void onVideoUnmute() {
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
