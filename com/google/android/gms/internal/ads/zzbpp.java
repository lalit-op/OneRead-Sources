package com.google.android.gms.internal.ads;

import ab.k;
import ab.q;
import ab.t;
import ab.x;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
final class zzbpp implements k, q, x, t, ab.c {
    final zzbnl zza;

    public zzbpp(zzbnl zzbnlVar) {
        this.zza = zzbnlVar;
    }

    @Override // ab.c
    public final void onAdClosed() {
        try {
            this.zza.zzf();
        } catch (RemoteException unused) {
        }
    }

    @Override // ab.x
    public final void onAdFailedToShow(String str) {
        try {
            zzbza.zzj("Mediated ad failed to show: " + str);
            this.zza.zzl(str);
        } catch (RemoteException unused) {
        }
    }

    @Override // ab.q
    public final void onAdFailedToShow(oa.a aVar) {
        try {
            zzbza.zzj("Mediated ad failed to show: Error Code = " + aVar.f15026a + ". Error Message = " + aVar.f15027b + " Error Domain = " + aVar.f15028c);
            this.zza.zzk(aVar.a());
        } catch (RemoteException unused) {
        }
    }

    @Override // ab.k, ab.q, ab.t
    public final void onAdLeftApplication() {
        try {
            this.zza.zzn();
        } catch (RemoteException unused) {
        }
    }

    @Override // ab.c
    public final void onAdOpened() {
        try {
            this.zza.zzp();
        } catch (RemoteException unused) {
        }
    }

    @Override // ab.x
    public final void onUserEarnedReward(fb.b bVar) {
        try {
            this.zza.zzt(new zzbvn(bVar));
        } catch (RemoteException unused) {
        }
    }

    @Override // ab.x, ab.t
    public final void onVideoComplete() {
        try {
            this.zza.zzv();
        } catch (RemoteException unused) {
        }
    }

    public final void onVideoMute() {
    }

    public final void onVideoPause() {
        try {
            this.zza.zzw();
        } catch (RemoteException unused) {
        }
    }

    public final void onVideoPlay() {
        try {
            this.zza.zzx();
        } catch (RemoteException unused) {
        }
    }

    @Override // ab.x
    public final void onVideoStart() {
        try {
            this.zza.zzy();
        } catch (RemoteException unused) {
        }
    }

    public final void onVideoUnmute() {
    }

    @Override // ab.c
    public final void reportAdClicked() {
        try {
            this.zza.zze();
        } catch (RemoteException unused) {
        }
    }

    @Override // ab.c
    public final void reportAdImpression() {
        try {
            this.zza.zzm();
        } catch (RemoteException unused) {
        }
    }
}
