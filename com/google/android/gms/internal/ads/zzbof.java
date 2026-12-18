package com.google.android.gms.internal.ads;

import ab.a0;
import ab.b0;
import ab.c0;
import ab.d0;
import ab.g;
import ab.h;
import ab.i;
import ab.l;
import ab.n;
import ab.o;
import ab.p;
import ab.r;
import ab.u;
import ab.w;
import ab.y;
import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wa.e4;
import wa.h2;
import wa.s;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbof extends zzbnh {
    private final Object zza;
    private zzboh zzb;
    private zzbuo zzc;
    private sb.a zzd;
    private View zze;
    private p zzf;
    private c0 zzg;
    private w zzh;
    private o zzi;
    private h zzj;
    private final String zzk = "";

    public zzbof(ab.a aVar) {
        this.zza = aVar;
    }

    public zzbof(g gVar) {
        this.zza = gVar;
    }

    private final Bundle zzU(z3 z3Var) {
        Bundle bundle;
        Bundle bundle2 = z3Var.f17835m;
        return (bundle2 == null || (bundle = bundle2.getBundle(this.zza.getClass().getName())) == null) ? new Bundle() : bundle;
    }

    private final Bundle zzV(String str, z3 z3Var, String str2) throws RemoteException {
        zzbza.zze("Server parameters: ".concat(String.valueOf(str)));
        try {
            Bundle bundle = new Bundle();
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle2 = new Bundle();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    bundle2.putString(next, jSONObject.getString(next));
                }
                bundle = bundle2;
            }
            if (this.zza instanceof AdMobAdapter) {
                bundle.putString("adJson", str2);
                if (z3Var != null) {
                    bundle.putInt("tagForChildDirectedTreatment", z3Var.f17829g);
                }
            }
            bundle.remove("max_ad_content_rating");
            return bundle;
        } catch (Throwable th2) {
            throw androidx.appcompat.widget.wps.fc.codec.a.d("", th2);
        }
    }

    private static final boolean zzW(z3 z3Var) {
        if (z3Var.f17828f) {
            return true;
        }
        zzbyt zzbytVar = s.f17771f.f17772a;
        return zzbyt.zzs();
    }

    private static final String zzX(String str, z3 z3Var) {
        String str2 = z3Var.f17842u;
        try {
            return new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
            return str2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzA(sb.a aVar, z3 z3Var, String str, zzbnl zzbnlVar) throws RemoteException {
        if (!(this.zza instanceof ab.a)) {
            zzbza.zzj(ab.a.class.getCanonicalName() + " #009 Class mismatch: " + this.zza.getClass().getCanonicalName());
            throw new RemoteException();
        }
        zzbza.zze("Requesting rewarded ad from adapter.");
        try {
            ab.a aVar2 = (ab.a) this.zza;
            zzbod zzbodVar = new zzbod(this, zzbnlVar);
            Context context = (Context) sb.b.I(aVar);
            Bundle bundleZzV = zzV(str, z3Var, null);
            Bundle bundleZzU = zzU(z3Var);
            boolean zZzW = zzW(z3Var);
            Location location = z3Var.f17833k;
            int i10 = z3Var.f17829g;
            int i11 = z3Var.t;
            zzX(str, z3Var);
            aVar2.loadRewardedAd(new y(context, "", bundleZzV, bundleZzU, zZzW, i10, i11, ""), zzbodVar);
        } catch (Exception e4) {
            zzbza.zzh("", e4);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzB(z3 z3Var, String str, String str2) throws RemoteException {
        Object obj = this.zza;
        if (obj instanceof ab.a) {
            zzA(this.zzd, z3Var, str, new zzboi((ab.a) obj, this.zzc));
            return;
        }
        zzbza.zzj(ab.a.class.getCanonicalName() + " #009 Class mismatch: " + this.zza.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzC(sb.a aVar, z3 z3Var, String str, zzbnl zzbnlVar) throws RemoteException {
        if (!(this.zza instanceof ab.a)) {
            zzbza.zzj(ab.a.class.getCanonicalName() + " #009 Class mismatch: " + this.zza.getClass().getCanonicalName());
            throw new RemoteException();
        }
        zzbza.zze("Requesting rewarded interstitial ad from adapter.");
        try {
            ab.a aVar2 = (ab.a) this.zza;
            zzbod zzbodVar = new zzbod(this, zzbnlVar);
            Context context = (Context) sb.b.I(aVar);
            Bundle bundleZzV = zzV(str, z3Var, null);
            Bundle bundleZzU = zzU(z3Var);
            boolean zZzW = zzW(z3Var);
            Location location = z3Var.f17833k;
            int i10 = z3Var.f17829g;
            int i11 = z3Var.t;
            zzX(str, z3Var);
            aVar2.loadRewardedInterstitialAd(new y(context, "", bundleZzV, bundleZzU, zZzW, i10, i11, ""), zzbodVar);
        } catch (Exception e4) {
            zzbza.zzh("", e4);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzD(sb.a aVar) {
        Object obj = this.zza;
        if (obj instanceof a0) {
            ((a0) obj).a();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzE() throws RemoteException {
        Object obj = this.zza;
        if (obj instanceof g) {
            try {
                ((g) obj).onPause();
            } catch (Throwable th2) {
                throw androidx.appcompat.widget.wps.fc.codec.a.d("", th2);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzF() throws RemoteException {
        Object obj = this.zza;
        if (obj instanceof g) {
            try {
                ((g) obj).onResume();
            } catch (Throwable th2) {
                throw androidx.appcompat.widget.wps.fc.codec.a.d("", th2);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzG(boolean z10) {
        Object obj = this.zza;
        if (obj instanceof b0) {
            try {
                ((b0) obj).onImmersiveModeUpdated(z10);
                return;
            } catch (Throwable th2) {
                zzbza.zzh("", th2);
                return;
            }
        }
        zzbza.zze(b0.class.getCanonicalName() + " #009 Class mismatch: " + this.zza.getClass().getCanonicalName());
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzH(sb.a aVar) throws RemoteException {
        if (this.zza instanceof ab.a) {
            zzbza.zze("Show app open ad from adapter.");
            h hVar = this.zzj;
            if (hVar == null) {
                zzbza.zzg("Can not show null mediation app open ad.");
                throw new RemoteException();
            }
            hVar.a();
            return;
        }
        zzbza.zzj(ab.a.class.getCanonicalName() + " #009 Class mismatch: " + this.zza.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzI() throws RemoteException {
        if (this.zza instanceof MediationInterstitialAdapter) {
            zzbza.zze("Showing interstitial from adapter.");
            try {
                ((MediationInterstitialAdapter) this.zza).showInterstitial();
                return;
            } catch (Throwable th2) {
                throw androidx.appcompat.widget.wps.fc.codec.a.d("", th2);
            }
        }
        zzbza.zzj(MediationInterstitialAdapter.class.getCanonicalName() + " #009 Class mismatch: " + this.zza.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzJ(sb.a aVar) throws RemoteException {
        Object obj = this.zza;
        if ((obj instanceof ab.a) || (obj instanceof MediationInterstitialAdapter)) {
            if (obj instanceof MediationInterstitialAdapter) {
                zzI();
                return;
            }
            zzbza.zze("Show interstitial ad from adapter.");
            p pVar = this.zzf;
            if (pVar != null) {
                pVar.showAd((Context) sb.b.I(aVar));
                return;
            } else {
                zzbza.zzg("Can not show null mediation interstitial ad.");
                throw new RemoteException();
            }
        }
        zzbza.zzj(MediationInterstitialAdapter.class.getCanonicalName() + " or " + ab.a.class.getCanonicalName() + " #009 Class mismatch: " + this.zza.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzK(sb.a aVar) throws RemoteException {
        if (this.zza instanceof ab.a) {
            zzbza.zze("Show rewarded ad from adapter.");
            w wVar = this.zzh;
            if (wVar != null) {
                wVar.showAd((Context) sb.b.I(aVar));
                return;
            } else {
                zzbza.zzg("Can not show null mediation rewarded ad.");
                throw new RemoteException();
            }
        }
        zzbza.zzj(ab.a.class.getCanonicalName() + " #009 Class mismatch: " + this.zza.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzL() throws RemoteException {
        if (this.zza instanceof ab.a) {
            w wVar = this.zzh;
            if (wVar != null) {
                wVar.showAd((Context) sb.b.I(this.zzd));
                return;
            } else {
                zzbza.zzg("Can not show null mediated rewarded ad.");
                throw new RemoteException();
            }
        }
        zzbza.zzj(ab.a.class.getCanonicalName() + " #009 Class mismatch: " + this.zza.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final boolean zzM() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final boolean zzN() throws RemoteException {
        if (this.zza instanceof ab.a) {
            return this.zzc != null;
        }
        zzbza.zzj(ab.a.class.getCanonicalName() + " #009 Class mismatch: " + this.zza.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final zzbnq zzO() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final zzbnr zzP() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final Bundle zze() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final Bundle zzf() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final Bundle zzg() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final h2 zzh() {
        Object obj = this.zza;
        if (obj instanceof d0) {
            try {
                return ((d0) obj).getVideoController();
            } catch (Throwable th2) {
                zzbza.zzh("", th2);
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final zzber zzi() {
        zzboh zzbohVar = this.zzb;
        if (zzbohVar == null) {
            return null;
        }
        ra.e eVarZza = zzbohVar.zza();
        if (eVarZza instanceof zzbes) {
            return ((zzbes) eVarZza).zza();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final zzbno zzj() {
        o oVar = this.zzi;
        if (oVar != null) {
            return new zzbog(oVar);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final zzbnu zzk() {
        c0 c0Var;
        c0 c0VarZzb;
        Object obj = this.zza;
        if (!(obj instanceof MediationNativeAdapter)) {
            if (!(obj instanceof ab.a) || (c0Var = this.zzg) == null) {
                return null;
            }
            return new zzbok(c0Var);
        }
        zzboh zzbohVar = this.zzb;
        if (zzbohVar == null || (c0VarZzb = zzbohVar.zzb()) == null) {
            return null;
        }
        return new zzbok(c0VarZzb);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final zzbpq zzl() {
        Object obj = this.zza;
        if (obj instanceof ab.a) {
            return zzbpq.zza(((ab.a) obj).getVersionInfo());
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final zzbpq zzm() {
        Object obj = this.zza;
        if (obj instanceof ab.a) {
            return zzbpq.zza(((ab.a) obj).getSDKVersionInfo());
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final sb.a zzn() throws RemoteException {
        Object obj = this.zza;
        if (obj instanceof MediationBannerAdapter) {
            try {
                return new sb.b(((MediationBannerAdapter) obj).getBannerView());
            } catch (Throwable th2) {
                throw androidx.appcompat.widget.wps.fc.codec.a.d("", th2);
            }
        }
        if (obj instanceof ab.a) {
            return new sb.b(this.zze);
        }
        zzbza.zzj(MediationBannerAdapter.class.getCanonicalName() + " or " + ab.a.class.getCanonicalName() + " #009 Class mismatch: " + this.zza.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzo() throws RemoteException {
        Object obj = this.zza;
        if (obj instanceof g) {
            try {
                ((g) obj).onDestroy();
            } catch (Throwable th2) {
                throw androidx.appcompat.widget.wps.fc.codec.a.d("", th2);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzp(sb.a aVar, z3 z3Var, String str, zzbuo zzbuoVar, String str2) throws RemoteException {
        Object obj = this.zza;
        if (obj instanceof ab.a) {
            this.zzd = aVar;
            this.zzc = zzbuoVar;
            zzbuoVar.zzl(new sb.b(obj));
            return;
        }
        zzbza.zzj(ab.a.class.getCanonicalName() + " #009 Class mismatch: " + this.zza.getClass().getCanonicalName());
        throw new RemoteException();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzq(sb.a aVar, zzbjp zzbjpVar, List list) throws RemoteException {
        byte b10;
        AdFormat adFormat;
        if (!(this.zza instanceof ab.a)) {
            throw new RemoteException();
        }
        zzbnz zzbnzVar = new zzbnz(this, zzbjpVar);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzbjv zzbjvVar = (zzbjv) it.next();
            switch (zzbjvVar.zza) {
                case "banner":
                    b10 = 0;
                    break;
                case "native":
                    b10 = 4;
                    break;
                case "rewarded":
                    b10 = 2;
                    break;
                case "interstitial":
                    b10 = 1;
                    break;
                case "app_open":
                    b10 = 5;
                    break;
                case "rewarded_interstitial":
                    b10 = 3;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 == 0) {
                adFormat = AdFormat.BANNER;
            } else if (b10 == 1) {
                adFormat = AdFormat.INTERSTITIAL;
            } else if (b10 == 2) {
                adFormat = AdFormat.REWARDED;
            } else if (b10 == 3) {
                adFormat = AdFormat.REWARDED_INTERSTITIAL;
            } else if (b10 != 4) {
                adFormat = b10 != 5 ? null : AdFormat.APP_OPEN_AD;
            } else {
                adFormat = AdFormat.NATIVE;
            }
            if (adFormat != null) {
                arrayList.add(new n(zzbjvVar.zzb));
            }
        }
        ((ab.a) this.zza).initialize((Context) sb.b.I(aVar), zzbnzVar, arrayList);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzr(sb.a aVar, zzbuo zzbuoVar, List list) throws RemoteException {
        zzbza.zzj("Could not initialize rewarded video adapter.");
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzs(z3 z3Var, String str) throws RemoteException {
        zzB(z3Var, str, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzt(sb.a aVar, z3 z3Var, String str, zzbnl zzbnlVar) throws RemoteException {
        if (!(this.zza instanceof ab.a)) {
            zzbza.zzj(ab.a.class.getCanonicalName() + " #009 Class mismatch: " + this.zza.getClass().getCanonicalName());
            throw new RemoteException();
        }
        zzbza.zze("Requesting app open ad from adapter.");
        try {
            ab.a aVar2 = (ab.a) this.zza;
            zzboe zzboeVar = new zzboe(this, zzbnlVar);
            Context context = (Context) sb.b.I(aVar);
            Bundle bundleZzV = zzV(str, z3Var, null);
            Bundle bundleZzU = zzU(z3Var);
            boolean zZzW = zzW(z3Var);
            Location location = z3Var.f17833k;
            int i10 = z3Var.f17829g;
            int i11 = z3Var.t;
            zzX(str, z3Var);
            aVar2.loadAppOpenAd(new i(context, "", bundleZzV, bundleZzU, zZzW, i10, i11, ""), zzboeVar);
        } catch (Exception e4) {
            zzbza.zzh("", e4);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzu(sb.a aVar, e4 e4Var, z3 z3Var, String str, zzbnl zzbnlVar) throws RemoteException {
        zzv(aVar, e4Var, z3Var, str, null, zzbnlVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzv(sb.a aVar, e4 e4Var, z3 z3Var, String str, String str2, zzbnl zzbnlVar) throws RemoteException {
        oa.f fVar;
        Object obj = this.zza;
        if (!(obj instanceof MediationBannerAdapter) && !(obj instanceof ab.a)) {
            zzbza.zzj(MediationBannerAdapter.class.getCanonicalName() + " or " + ab.a.class.getCanonicalName() + " #009 Class mismatch: " + this.zza.getClass().getCanonicalName());
            throw new RemoteException();
        }
        zzbza.zze("Requesting banner ad from adapter.");
        boolean z10 = e4Var.f17671n;
        int i10 = e4Var.f17660b;
        int i11 = e4Var.f17662e;
        if (z10) {
            oa.f fVar2 = new oa.f(i11, i10);
            fVar2.d = true;
            fVar2.f15049e = i10;
            fVar = fVar2;
        } else {
            fVar = new oa.f(i11, i10, e4Var.f17659a);
        }
        Object obj2 = this.zza;
        if (obj2 instanceof MediationBannerAdapter) {
            try {
                MediationBannerAdapter mediationBannerAdapter = (MediationBannerAdapter) obj2;
                List list = z3Var.f17827e;
                HashSet hashSet = list != null ? new HashSet(list) : null;
                long j10 = z3Var.f17825b;
                zzbnx zzbnxVar = new zzbnx(j10 == -1 ? null : new Date(j10), z3Var.d, hashSet, z3Var.f17833k, zzW(z3Var), z3Var.f17829g, z3Var.f17840r, z3Var.t, zzX(str, z3Var));
                Bundle bundle = z3Var.f17835m;
                mediationBannerAdapter.requestBannerAd((Context) sb.b.I(aVar), new zzboh(zzbnlVar), zzV(str, z3Var, str2), fVar, zzbnxVar, bundle != null ? bundle.getBundle(mediationBannerAdapter.getClass().getName()) : null);
                return;
            } catch (Throwable th2) {
                throw androidx.appcompat.widget.wps.fc.codec.a.d("", th2);
            }
        }
        if (obj2 instanceof ab.a) {
            try {
                zzboa zzboaVar = new zzboa(this, zzbnlVar);
                Context context = (Context) sb.b.I(aVar);
                Bundle bundleZzV = zzV(str, z3Var, str2);
                Bundle bundleZzU = zzU(z3Var);
                boolean zZzW = zzW(z3Var);
                Location location = z3Var.f17833k;
                int i12 = z3Var.f17829g;
                int i13 = z3Var.t;
                zzX(str, z3Var);
                ((ab.a) obj2).loadBannerAd(new l(context, "", bundleZzV, bundleZzU, zZzW, i12, i13, fVar, this.zzk), zzboaVar);
            } catch (Throwable th3) {
                throw androidx.appcompat.widget.wps.fc.codec.a.d("", th3);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzw(sb.a aVar, e4 e4Var, z3 z3Var, String str, String str2, zzbnl zzbnlVar) throws RemoteException {
        if (!(this.zza instanceof ab.a)) {
            zzbza.zzj(ab.a.class.getCanonicalName() + " #009 Class mismatch: " + this.zza.getClass().getCanonicalName());
            throw new RemoteException();
        }
        zzbza.zze("Requesting interscroller ad from adapter.");
        try {
            ab.a aVar2 = (ab.a) this.zza;
            zzbny zzbnyVar = new zzbny(this, zzbnlVar, aVar2);
            Context context = (Context) sb.b.I(aVar);
            Bundle bundleZzV = zzV(str, z3Var, str2);
            Bundle bundleZzU = zzU(z3Var);
            boolean zZzW = zzW(z3Var);
            Location location = z3Var.f17833k;
            int i10 = z3Var.f17829g;
            int i11 = z3Var.t;
            zzX(str, z3Var);
            int i12 = e4Var.f17662e;
            int i13 = e4Var.f17660b;
            oa.f fVar = new oa.f(i12, i13);
            fVar.f15050f = true;
            fVar.f15051g = i13;
            aVar2.loadInterscrollerAd(new l(context, "", bundleZzV, bundleZzU, zZzW, i10, i11, fVar, ""), zzbnyVar);
        } catch (Exception e4) {
            zzbza.zzh("", e4);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzx(sb.a aVar, z3 z3Var, String str, zzbnl zzbnlVar) throws RemoteException {
        zzy(aVar, z3Var, str, null, zzbnlVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzy(sb.a aVar, z3 z3Var, String str, String str2, zzbnl zzbnlVar) throws RemoteException {
        Object obj = this.zza;
        if (!(obj instanceof MediationInterstitialAdapter) && !(obj instanceof ab.a)) {
            zzbza.zzj(MediationInterstitialAdapter.class.getCanonicalName() + " or " + ab.a.class.getCanonicalName() + " #009 Class mismatch: " + this.zza.getClass().getCanonicalName());
            throw new RemoteException();
        }
        zzbza.zze("Requesting interstitial ad from adapter.");
        Object obj2 = this.zza;
        if (obj2 instanceof MediationInterstitialAdapter) {
            try {
                MediationInterstitialAdapter mediationInterstitialAdapter = (MediationInterstitialAdapter) obj2;
                List list = z3Var.f17827e;
                HashSet hashSet = list != null ? new HashSet(list) : null;
                long j10 = z3Var.f17825b;
                zzbnx zzbnxVar = new zzbnx(j10 == -1 ? null : new Date(j10), z3Var.d, hashSet, z3Var.f17833k, zzW(z3Var), z3Var.f17829g, z3Var.f17840r, z3Var.t, zzX(str, z3Var));
                Bundle bundle = z3Var.f17835m;
                mediationInterstitialAdapter.requestInterstitialAd((Context) sb.b.I(aVar), new zzboh(zzbnlVar), zzV(str, z3Var, str2), zzbnxVar, bundle != null ? bundle.getBundle(mediationInterstitialAdapter.getClass().getName()) : null);
                return;
            } catch (Throwable th2) {
                throw androidx.appcompat.widget.wps.fc.codec.a.d("", th2);
            }
        }
        if (obj2 instanceof ab.a) {
            try {
                zzbob zzbobVar = new zzbob(this, zzbnlVar);
                Context context = (Context) sb.b.I(aVar);
                Bundle bundleZzV = zzV(str, z3Var, str2);
                Bundle bundleZzU = zzU(z3Var);
                boolean zZzW = zzW(z3Var);
                Location location = z3Var.f17833k;
                int i10 = z3Var.f17829g;
                int i11 = z3Var.t;
                zzX(str, z3Var);
                ((ab.a) obj2).loadInterstitialAd(new r(context, "", bundleZzV, bundleZzU, zZzW, i10, i11, this.zzk), zzbobVar);
            } catch (Throwable th3) {
                throw androidx.appcompat.widget.wps.fc.codec.a.d("", th3);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzz(sb.a aVar, z3 z3Var, String str, String str2, zzbnl zzbnlVar, zzbdl zzbdlVar, List list) throws RemoteException {
        Object obj = this.zza;
        if (!(obj instanceof MediationNativeAdapter) && !(obj instanceof ab.a)) {
            zzbza.zzj(MediationNativeAdapter.class.getCanonicalName() + " or " + ab.a.class.getCanonicalName() + " #009 Class mismatch: " + this.zza.getClass().getCanonicalName());
            throw new RemoteException();
        }
        zzbza.zze("Requesting native ad from adapter.");
        Object obj2 = this.zza;
        if (obj2 instanceof MediationNativeAdapter) {
            try {
                MediationNativeAdapter mediationNativeAdapter = (MediationNativeAdapter) obj2;
                List list2 = z3Var.f17827e;
                HashSet hashSet = list2 != null ? new HashSet(list2) : null;
                long j10 = z3Var.f17825b;
                zzboj zzbojVar = new zzboj(j10 == -1 ? null : new Date(j10), z3Var.d, hashSet, z3Var.f17833k, zzW(z3Var), z3Var.f17829g, zzbdlVar, list, z3Var.f17840r, z3Var.t, zzX(str, z3Var));
                Bundle bundle = z3Var.f17835m;
                Bundle bundle2 = bundle != null ? bundle.getBundle(mediationNativeAdapter.getClass().getName()) : null;
                this.zzb = new zzboh(zzbnlVar);
                mediationNativeAdapter.requestNativeAd((Context) sb.b.I(aVar), this.zzb, zzV(str, z3Var, str2), zzbojVar, bundle2);
                return;
            } catch (Throwable th2) {
                throw androidx.appcompat.widget.wps.fc.codec.a.d("", th2);
            }
        }
        if (obj2 instanceof ab.a) {
            try {
                zzboc zzbocVar = new zzboc(this, zzbnlVar);
                Context context = (Context) sb.b.I(aVar);
                Bundle bundleZzV = zzV(str, z3Var, str2);
                Bundle bundleZzU = zzU(z3Var);
                boolean zZzW = zzW(z3Var);
                Location location = z3Var.f17833k;
                int i10 = z3Var.f17829g;
                int i11 = z3Var.t;
                zzX(str, z3Var);
                ((ab.a) obj2).loadNativeAd(new u(context, "", bundleZzV, bundleZzU, zZzW, i10, i11, this.zzk), zzbocVar);
            } catch (Throwable th3) {
                throw androidx.appcompat.widget.wps.fc.codec.a.d("", th3);
            }
        }
    }
}
