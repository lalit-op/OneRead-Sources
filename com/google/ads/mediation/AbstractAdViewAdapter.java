package com.google.ads.mediation;

import ab.b0;
import ab.d0;
import ab.f;
import ab.m;
import ab.v;
import ab.z;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbci;
import com.google.android.gms.internal.ads.zzbdl;
import com.google.android.gms.internal.ads.zzbgc;
import com.google.android.gms.internal.ads.zzbgf;
import com.google.android.gms.internal.ads.zzbyp;
import com.google.android.gms.internal.ads.zzbyt;
import com.google.android.gms.internal.ads.zzbza;
import db.b;
import java.util.Date;
import java.util.Iterator;
import java.util.Set;
import oa.d;
import oa.e;
import oa.t;
import wa.d3;
import wa.e3;
import wa.f3;
import wa.h2;
import wa.j0;
import wa.k3;
import wa.n0;
import wa.n2;
import wa.s;
import wa.s2;
import wa.t3;
import wa.u;
import wa.v3;
import za.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractAdViewAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, MediationNativeAdapter, b0, d0 {
    public static final String AD_UNIT_ID_PARAMETER = "pubid";
    private d adLoader;
    protected AdView mAdView;
    protected a mInterstitialAd;

    public e buildAdRequest(Context context, f fVar, Bundle bundle, Bundle bundle2) {
        e.a aVar = new e.a();
        Date birthday = fVar.getBirthday();
        n2 n2Var = aVar.f15035a;
        if (birthday != null) {
            n2Var.f17722g = birthday;
        }
        int gender = fVar.getGender();
        if (gender != 0) {
            n2Var.f17724i = gender;
        }
        Set<String> keywords = fVar.getKeywords();
        if (keywords != null) {
            Iterator<String> it = keywords.iterator();
            while (it.hasNext()) {
                n2Var.f17717a.add(it.next());
            }
        }
        if (fVar.isTesting()) {
            zzbyt zzbytVar = s.f17771f.f17772a;
            n2Var.d.add(zzbyt.zzz(context));
        }
        if (fVar.taggedForChildDirectedTreatment() != -1) {
            n2Var.f17726k = fVar.taggedForChildDirectedTreatment() != 1 ? 0 : 1;
        }
        n2Var.f17727l = fVar.isDesignedForFamilies();
        aVar.a(buildExtrasBundle(bundle, bundle2));
        return new e(aVar);
    }

    public abstract Bundle buildExtrasBundle(Bundle bundle, Bundle bundle2);

    public String getAdUnitId(Bundle bundle) {
        return bundle.getString("pubid");
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public View getBannerView() {
        return this.mAdView;
    }

    public a getInterstitialAd() {
        return this.mInterstitialAd;
    }

    @Override // ab.d0
    public h2 getVideoController() {
        h2 h2Var;
        AdView adView = this.mAdView;
        if (adView == null) {
            return null;
        }
        oa.s sVar = adView.f7019a.f17780c;
        synchronized (sVar.f15070a) {
            h2Var = sVar.f15071b;
        }
        return h2Var;
    }

    public d.a newAdLoader(Context context, String str) {
        return new d.a(context, str);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0041 A[Catch: RemoteException -> 0x0045, TRY_LEAVE, TryCatch #0 {RemoteException -> 0x0045, blocks: (B:10:0x003d, B:12:0x0041), top: B:24:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0038  */
    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, ab.g, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onDestroy() {
        n0 n0Var;
        AdView adView = this.mAdView;
        if (adView != null) {
            zzbar.zzc(adView.getContext());
            if (((Boolean) zzbci.zze.zze()).booleanValue()) {
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzjt)).booleanValue()) {
                    zzbyp.zzb.execute(new oa.u(adView, 0));
                } else {
                    s2 s2Var = adView.f7019a;
                    s2Var.getClass();
                    try {
                        n0Var = s2Var.f17785i;
                        if (n0Var != null) {
                            n0Var.zzx();
                        }
                    } catch (RemoteException e4) {
                        zzbza.zzl("#007 Could not call remote method.", e4);
                    }
                }
            } else {
                s2 s2Var2 = adView.f7019a;
                s2Var2.getClass();
                n0Var = s2Var2.f17785i;
                if (n0Var != null) {
                    n0Var.zzx();
                }
            }
            this.mAdView = null;
        }
        if (this.mInterstitialAd != null) {
            this.mInterstitialAd = null;
        }
        if (this.adLoader != null) {
            this.adLoader = null;
        }
    }

    @Override // ab.b0
    public void onImmersiveModeUpdated(boolean z10) {
        a aVar = this.mInterstitialAd;
        if (aVar != null) {
            aVar.setImmersiveMode(z10);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, ab.g, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onPause() {
        AdView adView = this.mAdView;
        if (adView != null) {
            zzbar.zzc(adView.getContext());
            if (((Boolean) zzbci.zzg.zze()).booleanValue()) {
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzju)).booleanValue()) {
                    zzbyp.zzb.execute(new d3(adView, 4));
                    return;
                }
            }
            s2 s2Var = adView.f7019a;
            s2Var.getClass();
            try {
                n0 n0Var = s2Var.f17785i;
                if (n0Var != null) {
                    n0Var.zzz();
                }
            } catch (RemoteException e4) {
                zzbza.zzl("#007 Could not call remote method.", e4);
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, ab.g, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onResume() {
        AdView adView = this.mAdView;
        if (adView != null) {
            zzbar.zzc(adView.getContext());
            if (((Boolean) zzbci.zzh.zze()).booleanValue()) {
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzjs)).booleanValue()) {
                    zzbyp.zzb.execute(new k3(adView, 2));
                    return;
                }
            }
            s2 s2Var = adView.f7019a;
            s2Var.getClass();
            try {
                n0 n0Var = s2Var.f17785i;
                if (n0Var != null) {
                    n0Var.zzB();
                }
            } catch (RemoteException e4) {
                zzbza.zzl("#007 Could not call remote method.", e4);
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(Context context, m mVar, Bundle bundle, oa.f fVar, f fVar2, Bundle bundle2) {
        AdView adView = new AdView(context);
        this.mAdView = adView;
        adView.setAdSize(new oa.f(fVar.f15046a, fVar.f15047b));
        this.mAdView.setAdUnitId(getAdUnitId(bundle));
        this.mAdView.setAdListener(new zzb(this, mVar));
        this.mAdView.a(buildAdRequest(context, fVar2, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(Context context, ab.s sVar, Bundle bundle, f fVar, Bundle bundle2) {
        a.load(context, getAdUnitId(bundle), buildAdRequest(context, fVar, bundle2, bundle), new zzc(this, sVar));
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void requestNativeAd(Context context, v vVar, Bundle bundle, z zVar, Bundle bundle2) {
        d dVar;
        zze zzeVar = new zze(this, vVar);
        d.a aVarNewAdLoader = newAdLoader(context, bundle.getString("pubid"));
        aVarNewAdLoader.getClass();
        try {
            aVarNewAdLoader.f15033b.zzl(new v3(zzeVar));
        } catch (RemoteException e4) {
            zzbza.zzk("Failed to set AdListener.", e4);
        }
        j0 j0Var = aVarNewAdLoader.f15033b;
        try {
            j0Var.zzo(new zzbdl(zVar.getNativeAdOptions()));
        } catch (RemoteException e10) {
            zzbza.zzk("Failed to specify native ad options", e10);
        }
        b nativeAdRequestOptions = zVar.getNativeAdRequestOptions();
        try {
            boolean z10 = nativeAdRequestOptions.f10353a;
            boolean z11 = nativeAdRequestOptions.f10355c;
            int i10 = nativeAdRequestOptions.d;
            t tVar = nativeAdRequestOptions.f10356e;
            j0Var.zzo(new zzbdl(4, z10, -1, z11, i10, tVar != null ? new t3(tVar) : null, nativeAdRequestOptions.f10357f, nativeAdRequestOptions.f10354b, nativeAdRequestOptions.f10359h, nativeAdRequestOptions.f10358g));
        } catch (RemoteException e11) {
            zzbza.zzk("Failed to specify native ad options", e11);
        }
        if (zVar.isUnifiedNativeAdRequested()) {
            try {
                j0Var.zzk(new zzbgf(zzeVar));
            } catch (RemoteException e12) {
                zzbza.zzk("Failed to add google native ad listener", e12);
            }
        }
        if (zVar.zzb()) {
            for (String str : zVar.zza().keySet()) {
                zzbgc zzbgcVar = new zzbgc(zzeVar, true != ((Boolean) zVar.zza().get(str)).booleanValue() ? null : zzeVar);
                try {
                    j0Var.zzh(str, zzbgcVar.zze(), zzbgcVar.zzd());
                } catch (RemoteException e13) {
                    zzbza.zzk("Failed to add custom template ad listener", e13);
                }
            }
        }
        Context context2 = aVarNewAdLoader.f15032a;
        try {
            dVar = new d(context2, j0Var.zze());
        } catch (RemoteException e14) {
            zzbza.zzh("Failed to build AdLoader.", e14);
            dVar = new d(context2, new e3(new f3()));
        }
        this.adLoader = dVar;
        dVar.a(buildAdRequest(context, zVar, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        a aVar = this.mInterstitialAd;
        if (aVar != null) {
            aVar.show(null);
        }
    }
}
