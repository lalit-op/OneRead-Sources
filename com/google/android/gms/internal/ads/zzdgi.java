package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.View;
import com.my.target.common.NavigationType;
import java.util.Collections;
import java.util.List;
import t3.h;
import wa.h2;
import wa.y2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdgi {
    private int zza;
    private h2 zzb;
    private zzbdp zzc;
    private View zzd;
    private List zze;
    private y2 zzg;
    private Bundle zzh;
    private zzcei zzi;
    private zzcei zzj;
    private zzcei zzk;
    private sb.a zzl;
    private View zzm;
    private zzfut zzn;
    private View zzo;
    private sb.a zzp;
    private double zzq;
    private zzbdx zzr;
    private zzbdx zzs;
    private String zzt;
    private float zzw;
    private String zzx;
    private final h zzu = new h();
    private final h zzv = new h();
    private List zzf = Collections.emptyList();

    public static zzdgi zzad(zzbnq zzbnqVar) {
        try {
            zzdgh zzdghVarZzah = zzah(zzbnqVar.zzg(), null);
            zzbdp zzbdpVarZzh = zzbnqVar.zzh();
            View view = (View) zzaj(zzbnqVar.zzj());
            String strZzo = zzbnqVar.zzo();
            List listZzr = zzbnqVar.zzr();
            String strZzm = zzbnqVar.zzm();
            Bundle bundleZzf = zzbnqVar.zzf();
            String strZzn = zzbnqVar.zzn();
            View view2 = (View) zzaj(zzbnqVar.zzk());
            sb.a aVarZzl = zzbnqVar.zzl();
            String strZzq = zzbnqVar.zzq();
            String strZzp = zzbnqVar.zzp();
            double dZze = zzbnqVar.zze();
            zzbdx zzbdxVarZzi = zzbnqVar.zzi();
            zzdgi zzdgiVar = new zzdgi();
            zzdgiVar.zza = 2;
            zzdgiVar.zzb = zzdghVarZzah;
            zzdgiVar.zzc = zzbdpVarZzh;
            zzdgiVar.zzd = view;
            zzdgiVar.zzW("headline", strZzo);
            zzdgiVar.zze = listZzr;
            zzdgiVar.zzW("body", strZzm);
            zzdgiVar.zzh = bundleZzf;
            zzdgiVar.zzW("call_to_action", strZzn);
            zzdgiVar.zzm = view2;
            zzdgiVar.zzp = aVarZzl;
            zzdgiVar.zzW(NavigationType.STORE, strZzq);
            zzdgiVar.zzW("price", strZzp);
            zzdgiVar.zzq = dZze;
            zzdgiVar.zzr = zzbdxVarZzi;
            return zzdgiVar;
        } catch (RemoteException e4) {
            zzbza.zzk("Failed to get native ad from app install ad mapper", e4);
            return null;
        }
    }

    public static zzdgi zzae(zzbnr zzbnrVar) {
        try {
            zzdgh zzdghVarZzah = zzah(zzbnrVar.zzf(), null);
            zzbdp zzbdpVarZzg = zzbnrVar.zzg();
            View view = (View) zzaj(zzbnrVar.zzi());
            String strZzo = zzbnrVar.zzo();
            List listZzp = zzbnrVar.zzp();
            String strZzm = zzbnrVar.zzm();
            Bundle bundleZze = zzbnrVar.zze();
            String strZzn = zzbnrVar.zzn();
            View view2 = (View) zzaj(zzbnrVar.zzj());
            sb.a aVarZzk = zzbnrVar.zzk();
            String strZzl = zzbnrVar.zzl();
            zzbdx zzbdxVarZzh = zzbnrVar.zzh();
            zzdgi zzdgiVar = new zzdgi();
            zzdgiVar.zza = 1;
            zzdgiVar.zzb = zzdghVarZzah;
            zzdgiVar.zzc = zzbdpVarZzg;
            zzdgiVar.zzd = view;
            zzdgiVar.zzW("headline", strZzo);
            zzdgiVar.zze = listZzp;
            zzdgiVar.zzW("body", strZzm);
            zzdgiVar.zzh = bundleZze;
            zzdgiVar.zzW("call_to_action", strZzn);
            zzdgiVar.zzm = view2;
            zzdgiVar.zzp = aVarZzk;
            zzdgiVar.zzW("advertiser", strZzl);
            zzdgiVar.zzs = zzbdxVarZzh;
            return zzdgiVar;
        } catch (RemoteException e4) {
            zzbza.zzk("Failed to get native ad from content ad mapper", e4);
            return null;
        }
    }

    public static zzdgi zzaf(zzbnq zzbnqVar) {
        try {
            return zzai(zzah(zzbnqVar.zzg(), null), zzbnqVar.zzh(), (View) zzaj(zzbnqVar.zzj()), zzbnqVar.zzo(), zzbnqVar.zzr(), zzbnqVar.zzm(), zzbnqVar.zzf(), zzbnqVar.zzn(), (View) zzaj(zzbnqVar.zzk()), zzbnqVar.zzl(), zzbnqVar.zzq(), zzbnqVar.zzp(), zzbnqVar.zze(), zzbnqVar.zzi(), null, 0.0f);
        } catch (RemoteException e4) {
            zzbza.zzk("Failed to get native ad assets from app install ad mapper", e4);
            return null;
        }
    }

    public static zzdgi zzag(zzbnr zzbnrVar) {
        try {
            return zzai(zzah(zzbnrVar.zzf(), null), zzbnrVar.zzg(), (View) zzaj(zzbnrVar.zzi()), zzbnrVar.zzo(), zzbnrVar.zzp(), zzbnrVar.zzm(), zzbnrVar.zze(), zzbnrVar.zzn(), (View) zzaj(zzbnrVar.zzj()), zzbnrVar.zzk(), null, null, -1.0d, zzbnrVar.zzh(), zzbnrVar.zzl(), 0.0f);
        } catch (RemoteException e4) {
            zzbza.zzk("Failed to get native ad assets from content ad mapper", e4);
            return null;
        }
    }

    private static zzdgh zzah(h2 h2Var, zzbnu zzbnuVar) {
        if (h2Var == null) {
            return null;
        }
        return new zzdgh(h2Var, zzbnuVar);
    }

    private static zzdgi zzai(h2 h2Var, zzbdp zzbdpVar, View view, String str, List list, String str2, Bundle bundle, String str3, View view2, sb.a aVar, String str4, String str5, double d, zzbdx zzbdxVar, String str6, float f10) {
        zzdgi zzdgiVar = new zzdgi();
        zzdgiVar.zza = 6;
        zzdgiVar.zzb = h2Var;
        zzdgiVar.zzc = zzbdpVar;
        zzdgiVar.zzd = view;
        zzdgiVar.zzW("headline", str);
        zzdgiVar.zze = list;
        zzdgiVar.zzW("body", str2);
        zzdgiVar.zzh = bundle;
        zzdgiVar.zzW("call_to_action", str3);
        zzdgiVar.zzm = view2;
        zzdgiVar.zzp = aVar;
        zzdgiVar.zzW(NavigationType.STORE, str4);
        zzdgiVar.zzW("price", str5);
        zzdgiVar.zzq = d;
        zzdgiVar.zzr = zzbdxVar;
        zzdgiVar.zzW("advertiser", str6);
        zzdgiVar.zzQ(f10);
        return zzdgiVar;
    }

    private static Object zzaj(sb.a aVar) {
        if (aVar == null) {
            return null;
        }
        return sb.b.I(aVar);
    }

    public static zzdgi zzs(zzbnu zzbnuVar) {
        try {
            return zzai(zzah(zzbnuVar.zzj(), zzbnuVar), zzbnuVar.zzk(), (View) zzaj(zzbnuVar.zzm()), zzbnuVar.zzs(), zzbnuVar.zzv(), zzbnuVar.zzq(), zzbnuVar.zzi(), zzbnuVar.zzr(), (View) zzaj(zzbnuVar.zzn()), zzbnuVar.zzo(), zzbnuVar.zzu(), zzbnuVar.zzt(), zzbnuVar.zze(), zzbnuVar.zzl(), zzbnuVar.zzp(), zzbnuVar.zzf());
        } catch (RemoteException e4) {
            zzbza.zzk("Failed to get native ad assets from unified ad mapper", e4);
            return null;
        }
    }

    public final synchronized String zzA() {
        return zzE("headline");
    }

    public final synchronized String zzB() {
        return this.zzx;
    }

    public final synchronized String zzC() {
        return zzE("price");
    }

    public final synchronized String zzD() {
        return zzE(NavigationType.STORE);
    }

    public final synchronized String zzE(String str) {
        return (String) this.zzv.getOrDefault(str, null);
    }

    public final synchronized List zzF() {
        return this.zze;
    }

    public final synchronized List zzG() {
        return this.zzf;
    }

    public final synchronized void zzH() {
        zzcei zzceiVar = this.zzi;
        if (zzceiVar != null) {
            zzceiVar.destroy();
            this.zzi = null;
        }
        zzcei zzceiVar2 = this.zzj;
        if (zzceiVar2 != null) {
            zzceiVar2.destroy();
            this.zzj = null;
        }
        zzcei zzceiVar3 = this.zzk;
        if (zzceiVar3 != null) {
            zzceiVar3.destroy();
            this.zzk = null;
        }
        this.zzl = null;
        this.zzu.clear();
        this.zzv.clear();
        this.zzb = null;
        this.zzc = null;
        this.zzd = null;
        this.zze = null;
        this.zzh = null;
        this.zzm = null;
        this.zzo = null;
        this.zzp = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
    }

    public final synchronized void zzI(zzbdp zzbdpVar) {
        this.zzc = zzbdpVar;
    }

    public final synchronized void zzJ(String str) {
        this.zzt = str;
    }

    public final synchronized void zzK(y2 y2Var) {
        this.zzg = y2Var;
    }

    public final synchronized void zzL(zzbdx zzbdxVar) {
        this.zzr = zzbdxVar;
    }

    public final synchronized void zzM(String str, zzbdj zzbdjVar) {
        try {
            if (zzbdjVar == null) {
                this.zzu.remove(str);
            } else {
                this.zzu.put(str, zzbdjVar);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void zzN(zzcei zzceiVar) {
        this.zzj = zzceiVar;
    }

    public final synchronized void zzO(List list) {
        this.zze = list;
    }

    public final synchronized void zzP(zzbdx zzbdxVar) {
        this.zzs = zzbdxVar;
    }

    public final synchronized void zzQ(float f10) {
        this.zzw = f10;
    }

    public final synchronized void zzR(List list) {
        this.zzf = list;
    }

    public final synchronized void zzS(zzcei zzceiVar) {
        this.zzk = zzceiVar;
    }

    public final synchronized void zzT(zzfut zzfutVar) {
        this.zzn = zzfutVar;
    }

    public final synchronized void zzU(String str) {
        this.zzx = str;
    }

    public final synchronized void zzV(double d) {
        this.zzq = d;
    }

    public final synchronized void zzW(String str, String str2) {
        try {
            if (str2 == null) {
                this.zzv.remove(str);
            } else {
                this.zzv.put(str, str2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void zzX(int i10) {
        this.zza = i10;
    }

    public final synchronized void zzY(h2 h2Var) {
        this.zzb = h2Var;
    }

    public final synchronized void zzZ(View view) {
        this.zzm = view;
    }

    public final synchronized double zza() {
        return this.zzq;
    }

    public final synchronized void zzaa(zzcei zzceiVar) {
        this.zzi = zzceiVar;
    }

    public final synchronized void zzab(View view) {
        this.zzo = view;
    }

    public final synchronized void zzac(sb.a aVar) {
        this.zzl = aVar;
    }

    public final synchronized float zzb() {
        return this.zzw;
    }

    public final synchronized int zzc() {
        return this.zza;
    }

    public final synchronized Bundle zzd() {
        if (this.zzh == null) {
            this.zzh = new Bundle();
        }
        return this.zzh;
    }

    public final synchronized View zze() {
        return this.zzd;
    }

    public final synchronized View zzf() {
        return this.zzm;
    }

    public final synchronized View zzg() {
        return this.zzo;
    }

    public final synchronized h zzh() {
        return this.zzu;
    }

    public final synchronized h zzi() {
        return this.zzv;
    }

    public final synchronized h2 zzj() {
        return this.zzb;
    }

    public final synchronized y2 zzk() {
        return this.zzg;
    }

    public final synchronized zzbdp zzl() {
        return this.zzc;
    }

    public final zzbdx zzm() {
        List list = this.zze;
        if (list != null && !list.isEmpty()) {
            Object obj = this.zze.get(0);
            if (obj instanceof IBinder) {
                return zzbdw.zzg((IBinder) obj);
            }
        }
        return null;
    }

    public final synchronized zzbdx zzn() {
        return this.zzr;
    }

    public final synchronized zzbdx zzo() {
        return this.zzs;
    }

    public final synchronized zzcei zzp() {
        return this.zzj;
    }

    public final synchronized zzcei zzq() {
        return this.zzk;
    }

    public final synchronized zzcei zzr() {
        return this.zzi;
    }

    public final synchronized sb.a zzt() {
        return this.zzp;
    }

    public final synchronized sb.a zzu() {
        return this.zzl;
    }

    public final synchronized zzfut zzv() {
        return this.zzn;
    }

    public final synchronized String zzw() {
        return zzE("advertiser");
    }

    public final synchronized String zzx() {
        return zzE("body");
    }

    public final synchronized String zzy() {
        return zzE("call_to_action");
    }

    public final synchronized String zzz() {
        return this.zzt;
    }
}
