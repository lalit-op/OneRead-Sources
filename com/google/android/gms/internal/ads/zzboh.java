package com.google.android.gms.internal.ads;

import ab.c0;
import ab.m;
import ab.s;
import ab.v;
import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.common.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class zzboh implements m, s, v {
    private final zzbnl zza;
    private c0 zzb;
    private ra.e zzc;

    public zzboh(zzbnl zzbnlVar) {
        this.zza = zzbnlVar;
    }

    @Override // ab.m
    public final void onAdClicked(MediationBannerAdapter mediationBannerAdapter) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdClicked.");
        try {
            this.zza.zze();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.s
    public final void onAdClicked(MediationInterstitialAdapter mediationInterstitialAdapter) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdClicked.");
        try {
            this.zza.zze();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.v
    public final void onAdClicked(MediationNativeAdapter mediationNativeAdapter) {
        l.d("#008 Must be called on the main UI thread.");
        c0 c0Var = this.zzb;
        if (this.zzc == null) {
            if (c0Var == null) {
                zzbza.zzl("#007 Could not call remote method.", null);
                return;
            } else if (!c0Var.getOverrideClickHandling()) {
                zzbza.zze("Could not call onAdClicked since setOverrideClickHandling is not set to true");
                return;
            }
        }
        zzbza.zze("Adapter called onAdClicked.");
        try {
            this.zza.zze();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.m
    public final void onAdClosed(MediationBannerAdapter mediationBannerAdapter) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdClosed.");
        try {
            this.zza.zzf();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.s
    public final void onAdClosed(MediationInterstitialAdapter mediationInterstitialAdapter) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdClosed.");
        try {
            this.zza.zzf();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.v
    public final void onAdClosed(MediationNativeAdapter mediationNativeAdapter) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdClosed.");
        try {
            this.zza.zzf();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    public final void onAdFailedToLoad(MediationBannerAdapter mediationBannerAdapter, int i10) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdFailedToLoad with error. " + i10);
        try {
            this.zza.zzg(i10);
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.m
    public final void onAdFailedToLoad(MediationBannerAdapter mediationBannerAdapter, oa.a aVar) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdFailedToLoad with error. ErrorCode: " + aVar.f15026a + ". ErrorMessage: " + aVar.f15027b + ". ErrorDomain: " + aVar.f15028c);
        try {
            this.zza.zzh(aVar.a());
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.s
    public final void onAdFailedToLoad(MediationInterstitialAdapter mediationInterstitialAdapter, int i10) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdFailedToLoad with error " + i10 + ".");
        try {
            this.zza.zzg(i10);
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    public final void onAdFailedToLoad(MediationNativeAdapter mediationNativeAdapter, int i10) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdFailedToLoad with error " + i10 + ".");
        try {
            this.zza.zzg(i10);
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.v
    public final void onAdImpression(MediationNativeAdapter mediationNativeAdapter) {
        l.d("#008 Must be called on the main UI thread.");
        c0 c0Var = this.zzb;
        if (this.zzc == null) {
            if (c0Var == null) {
                zzbza.zzl("#007 Could not call remote method.", null);
                return;
            } else if (!c0Var.getOverrideImpressionRecording()) {
                zzbza.zze("Could not call onAdImpression since setOverrideImpressionRecording is not set to true");
                return;
            }
        }
        zzbza.zze("Adapter called onAdImpression.");
        try {
            this.zza.zzm();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.m
    public final void onAdLeftApplication(MediationBannerAdapter mediationBannerAdapter) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdLeftApplication.");
        try {
            this.zza.zzn();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.s
    public final void onAdLeftApplication(MediationInterstitialAdapter mediationInterstitialAdapter) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdLeftApplication.");
        try {
            this.zza.zzn();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.v
    public final void onAdLeftApplication(MediationNativeAdapter mediationNativeAdapter) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdLeftApplication.");
        try {
            this.zza.zzn();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.m
    public final void onAdLoaded(MediationBannerAdapter mediationBannerAdapter) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdLoaded.");
        try {
            this.zza.zzo();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.s
    public final void onAdLoaded(MediationInterstitialAdapter mediationInterstitialAdapter) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdLoaded.");
        try {
            this.zza.zzo();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.v
    public final void onAdLoaded(MediationNativeAdapter mediationNativeAdapter, c0 c0Var) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdLoaded.");
        this.zzb = c0Var;
        if (!(mediationNativeAdapter instanceof AdMobAdapter)) {
            oa.s sVar = new oa.s();
            sVar.b(new zzbnv());
            if (c0Var != null && c0Var.hasVideoContent()) {
                c0Var.zze(sVar);
            }
        }
        try {
            this.zza.zzo();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.m
    public final void onAdOpened(MediationBannerAdapter mediationBannerAdapter) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdOpened.");
        try {
            this.zza.zzp();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.s
    public final void onAdOpened(MediationInterstitialAdapter mediationInterstitialAdapter) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdOpened.");
        try {
            this.zza.zzp();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.v
    public final void onAdOpened(MediationNativeAdapter mediationNativeAdapter) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdOpened.");
        try {
            this.zza.zzp();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.v
    public final void onVideoEnd(MediationNativeAdapter mediationNativeAdapter) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onVideoEnd.");
        try {
            this.zza.zzv();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    public final ra.e zza() {
        return this.zzc;
    }

    public final c0 zzb() {
        return this.zzb;
    }

    @Override // ab.v
    public final void zzc(MediationNativeAdapter mediationNativeAdapter, ra.e eVar) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdLoaded with template id ".concat(String.valueOf(eVar.getCustomTemplateId())));
        this.zzc = eVar;
        try {
            this.zza.zzo();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.m
    public final void zzd(MediationBannerAdapter mediationBannerAdapter, String str, String str2) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAppEvent.");
        try {
            this.zza.zzq(str, str2);
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.v
    public final void zze(MediationNativeAdapter mediationNativeAdapter, ra.e eVar, String str) {
        if (!(eVar instanceof zzbes)) {
            zzbza.zzj("Unexpected native custom template ad type.");
            return;
        }
        try {
            this.zza.zzr(((zzbes) eVar).zza(), str);
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.s
    public final void onAdFailedToLoad(MediationInterstitialAdapter mediationInterstitialAdapter, oa.a aVar) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdFailedToLoad with error. ErrorCode: " + aVar.f15026a + ". ErrorMessage: " + aVar.f15027b + ". ErrorDomain: " + aVar.f15028c);
        try {
            this.zza.zzh(aVar.a());
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // ab.v
    public final void onAdFailedToLoad(MediationNativeAdapter mediationNativeAdapter, oa.a aVar) {
        l.d("#008 Must be called on the main UI thread.");
        zzbza.zze("Adapter called onAdFailedToLoad with error. ErrorCode: " + aVar.f15026a + ". ErrorMessage: " + aVar.f15027b + ". ErrorDomain: " + aVar.f15028c);
        try {
            this.zza.zzh(aVar.a());
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }
}
