package com.google.android.gms.internal.ads;

import ab.d0;
import ab.h;
import ab.i;
import ab.l;
import ab.n;
import ab.p;
import ab.r;
import ab.u;
import ab.w;
import ab.y;
import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import wa.e4;
import wa.h2;
import wa.s;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbpo extends zzbpb {
    private final RtbAdapter zza;
    private p zzb;
    private w zzc;
    private h zzd;
    private String zze = "";

    public zzbpo(RtbAdapter rtbAdapter) {
        this.zza = rtbAdapter;
    }

    private final Bundle zzv(z3 z3Var) {
        Bundle bundle;
        Bundle bundle2 = z3Var.f17835m;
        return (bundle2 == null || (bundle = bundle2.getBundle(this.zza.getClass().getName())) == null) ? new Bundle() : bundle;
    }

    private static final Bundle zzw(String str) throws RemoteException {
        zzbza.zzj("Server parameters: ".concat(String.valueOf(str)));
        try {
            Bundle bundle = new Bundle();
            if (str == null) {
                return bundle;
            }
            JSONObject jSONObject = new JSONObject(str);
            Bundle bundle2 = new Bundle();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle2.putString(next, jSONObject.getString(next));
            }
            return bundle2;
        } catch (JSONException e4) {
            zzbza.zzh("", e4);
            throw new RemoteException();
        }
    }

    private static final boolean zzx(z3 z3Var) {
        if (z3Var.f17828f) {
            return true;
        }
        zzbyt zzbytVar = s.f17771f.f17772a;
        return zzbyt.zzs();
    }

    private static final String zzy(String str, z3 z3Var) {
        String str2 = z3Var.f17842u;
        try {
            return new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
            return str2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final h2 zze() {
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

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final zzbpq zzf() {
        return zzbpq.zza(this.zza.getVersionInfo());
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final zzbpq zzg() {
        return zzbpq.zza(this.zza.getSDKVersionInfo());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzh(sb.a aVar, String str, Bundle bundle, Bundle bundle2, e4 e4Var, zzbpf zzbpfVar) throws RemoteException {
        byte b10;
        try {
            zzbpm zzbpmVar = new zzbpm(this, zzbpfVar);
            RtbAdapter rtbAdapter = this.zza;
            switch (str) {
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
            if (b10 != 0 && b10 != 1 && b10 != 2 && b10 != 3 && b10 != 4 && b10 != 5) {
                throw new IllegalArgumentException("Internal Error");
            }
            n nVar = new n(bundle2);
            ArrayList arrayList = new ArrayList();
            arrayList.add(nVar);
            Context context = (Context) sb.b.I(aVar);
            new oa.f(e4Var.f17662e, e4Var.f17660b, e4Var.f17659a);
            rtbAdapter.collectSignals(new cb.a(context, arrayList), zzbpmVar);
        } catch (Throwable th2) {
            throw androidx.appcompat.widget.wps.fc.codec.a.d("Error generating signals for RTB", th2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzi(String str, String str2, z3 z3Var, sb.a aVar, zzbon zzbonVar, zzbnl zzbnlVar) throws RemoteException {
        try {
            zzbpl zzbplVar = new zzbpl(this, zzbonVar, zzbnlVar);
            RtbAdapter rtbAdapter = this.zza;
            Context context = (Context) sb.b.I(aVar);
            Bundle bundleZzw = zzw(str2);
            Bundle bundleZzv = zzv(z3Var);
            boolean zZzx = zzx(z3Var);
            Location location = z3Var.f17833k;
            int i10 = z3Var.f17829g;
            int i11 = z3Var.t;
            zzy(str2, z3Var);
            rtbAdapter.loadRtbAppOpenAd(new i(context, str, bundleZzw, bundleZzv, zZzx, i10, i11, this.zze), zzbplVar);
        } catch (Throwable th2) {
            throw androidx.appcompat.widget.wps.fc.codec.a.d("Adapter failed to render app open ad.", th2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzj(String str, String str2, z3 z3Var, sb.a aVar, zzboq zzboqVar, zzbnl zzbnlVar, e4 e4Var) throws RemoteException {
        try {
            zzbph zzbphVar = new zzbph(this, zzboqVar, zzbnlVar);
            RtbAdapter rtbAdapter = this.zza;
            Context context = (Context) sb.b.I(aVar);
            Bundle bundleZzw = zzw(str2);
            Bundle bundleZzv = zzv(z3Var);
            boolean zZzx = zzx(z3Var);
            Location location = z3Var.f17833k;
            int i10 = z3Var.f17829g;
            int i11 = z3Var.t;
            zzy(str2, z3Var);
            rtbAdapter.loadRtbBannerAd(new l(context, str, bundleZzw, bundleZzv, zZzx, i10, i11, new oa.f(e4Var.f17662e, e4Var.f17660b, e4Var.f17659a), this.zze), zzbphVar);
        } catch (Throwable th2) {
            throw androidx.appcompat.widget.wps.fc.codec.a.d("Adapter failed to render banner ad.", th2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzk(String str, String str2, z3 z3Var, sb.a aVar, zzboq zzboqVar, zzbnl zzbnlVar, e4 e4Var) throws RemoteException {
        try {
            zzbpi zzbpiVar = new zzbpi(this, zzboqVar, zzbnlVar);
            RtbAdapter rtbAdapter = this.zza;
            Context context = (Context) sb.b.I(aVar);
            Bundle bundleZzw = zzw(str2);
            Bundle bundleZzv = zzv(z3Var);
            boolean zZzx = zzx(z3Var);
            Location location = z3Var.f17833k;
            int i10 = z3Var.f17829g;
            int i11 = z3Var.t;
            zzy(str2, z3Var);
            rtbAdapter.loadRtbInterscrollerAd(new l(context, str, bundleZzw, bundleZzv, zZzx, i10, i11, new oa.f(e4Var.f17662e, e4Var.f17660b, e4Var.f17659a), this.zze), zzbpiVar);
        } catch (Throwable th2) {
            throw androidx.appcompat.widget.wps.fc.codec.a.d("Adapter failed to render interscroller ad.", th2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzl(String str, String str2, z3 z3Var, sb.a aVar, zzbot zzbotVar, zzbnl zzbnlVar) throws RemoteException {
        try {
            zzbpj zzbpjVar = new zzbpj(this, zzbotVar, zzbnlVar);
            RtbAdapter rtbAdapter = this.zza;
            Context context = (Context) sb.b.I(aVar);
            Bundle bundleZzw = zzw(str2);
            Bundle bundleZzv = zzv(z3Var);
            boolean zZzx = zzx(z3Var);
            Location location = z3Var.f17833k;
            int i10 = z3Var.f17829g;
            int i11 = z3Var.t;
            zzy(str2, z3Var);
            rtbAdapter.loadRtbInterstitialAd(new r(context, str, bundleZzw, bundleZzv, zZzx, i10, i11, this.zze), zzbpjVar);
        } catch (Throwable th2) {
            throw androidx.appcompat.widget.wps.fc.codec.a.d("Adapter failed to render interstitial ad.", th2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzm(String str, String str2, z3 z3Var, sb.a aVar, zzbow zzbowVar, zzbnl zzbnlVar) throws RemoteException {
        zzn(str, str2, z3Var, aVar, zzbowVar, zzbnlVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzn(String str, String str2, z3 z3Var, sb.a aVar, zzbow zzbowVar, zzbnl zzbnlVar, zzbdl zzbdlVar) throws RemoteException {
        try {
            zzbpk zzbpkVar = new zzbpk(this, zzbowVar, zzbnlVar);
            RtbAdapter rtbAdapter = this.zza;
            Context context = (Context) sb.b.I(aVar);
            Bundle bundleZzw = zzw(str2);
            Bundle bundleZzv = zzv(z3Var);
            boolean zZzx = zzx(z3Var);
            Location location = z3Var.f17833k;
            int i10 = z3Var.f17829g;
            int i11 = z3Var.t;
            zzy(str2, z3Var);
            rtbAdapter.loadRtbNativeAd(new u(context, str, bundleZzw, bundleZzv, zZzx, i10, i11, this.zze), zzbpkVar);
        } catch (Throwable th2) {
            throw androidx.appcompat.widget.wps.fc.codec.a.d("Adapter failed to render native ad.", th2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzo(String str, String str2, z3 z3Var, sb.a aVar, zzboz zzbozVar, zzbnl zzbnlVar) throws RemoteException {
        try {
            zzbpn zzbpnVar = new zzbpn(this, zzbozVar, zzbnlVar);
            RtbAdapter rtbAdapter = this.zza;
            Context context = (Context) sb.b.I(aVar);
            Bundle bundleZzw = zzw(str2);
            Bundle bundleZzv = zzv(z3Var);
            boolean zZzx = zzx(z3Var);
            Location location = z3Var.f17833k;
            int i10 = z3Var.f17829g;
            int i11 = z3Var.t;
            zzy(str2, z3Var);
            rtbAdapter.loadRtbRewardedInterstitialAd(new y(context, str, bundleZzw, bundleZzv, zZzx, i10, i11, this.zze), zzbpnVar);
        } catch (Throwable th2) {
            throw androidx.appcompat.widget.wps.fc.codec.a.d("Adapter failed to render rewarded interstitial ad.", th2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzp(String str, String str2, z3 z3Var, sb.a aVar, zzboz zzbozVar, zzbnl zzbnlVar) throws RemoteException {
        try {
            zzbpn zzbpnVar = new zzbpn(this, zzbozVar, zzbnlVar);
            RtbAdapter rtbAdapter = this.zza;
            Context context = (Context) sb.b.I(aVar);
            Bundle bundleZzw = zzw(str2);
            Bundle bundleZzv = zzv(z3Var);
            boolean zZzx = zzx(z3Var);
            Location location = z3Var.f17833k;
            int i10 = z3Var.f17829g;
            int i11 = z3Var.t;
            zzy(str2, z3Var);
            rtbAdapter.loadRtbRewardedAd(new y(context, str, bundleZzw, bundleZzv, zZzx, i10, i11, this.zze), zzbpnVar);
        } catch (Throwable th2) {
            throw androidx.appcompat.widget.wps.fc.codec.a.d("Adapter failed to render rewarded ad.", th2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzq(String str) {
        this.zze = str;
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final boolean zzr(sb.a aVar) {
        h hVar = this.zzd;
        if (hVar == null) {
            return false;
        }
        try {
            hVar.a();
            return true;
        } catch (Throwable th2) {
            zzbza.zzh("", th2);
            return true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final boolean zzs(sb.a aVar) {
        p pVar = this.zzb;
        if (pVar == null) {
            return false;
        }
        try {
            pVar.showAd((Context) sb.b.I(aVar));
            return true;
        } catch (Throwable th2) {
            zzbza.zzh("", th2);
            return true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final boolean zzt(sb.a aVar) {
        w wVar = this.zzc;
        if (wVar == null) {
            return false;
        }
        try {
            wVar.showAd((Context) sb.b.I(aVar));
            return true;
        } catch (Throwable th2) {
            zzbza.zzh("", th2);
            return true;
        }
    }
}
