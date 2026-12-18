package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.JsonReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import oa.p;
import va.q;
import wa.a4;
import wa.u;
import wa.z3;
import ya.h1;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdqo extends zzbio {
    private final zzdqr zza;
    private final zzdqm zzb;
    private final Map zzc = new HashMap();

    public zzdqo(zzdqr zzdqrVar, zzdqm zzdqmVar) {
        this.zza = zzdqrVar;
        this.zzb = zzdqmVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    private static z3 zzc(Map map) {
        a4 a4Var = new a4();
        String str = (String) map.get("ad_request");
        if (str == null) {
            return a4Var.a();
        }
        JsonReader jsonReader = new JsonReader(new StringReader(Uri.decode(str)));
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                switch (jsonReader.nextName()) {
                    case "extras":
                        jsonReader.beginObject();
                        Bundle bundle = new Bundle();
                        while (jsonReader.hasNext()) {
                            bundle.putString(jsonReader.nextName(), jsonReader.nextString());
                        }
                        jsonReader.endObject();
                        a4Var.f17634a = bundle;
                        break;
                    case "keywords":
                        jsonReader.beginArray();
                        ArrayList arrayList = new ArrayList();
                        while (jsonReader.hasNext()) {
                            arrayList.add(jsonReader.nextString());
                        }
                        jsonReader.endArray();
                        a4Var.f17635b = arrayList;
                        break;
                    case "isTestDevice":
                        a4Var.f17636c = jsonReader.nextBoolean();
                        break;
                    case "tagForChildDirectedTreatment":
                        if (!jsonReader.nextBoolean()) {
                            a4Var.d = 0;
                            break;
                        } else {
                            a4Var.d = 1;
                            break;
                        }
                        break;
                    case "tagForUnderAgeOfConsent":
                        if (!jsonReader.nextBoolean()) {
                            a4Var.f17640h = 0;
                            break;
                        } else {
                            a4Var.f17640h = 1;
                            break;
                        }
                        break;
                    case "maxAdContentRating":
                        String strNextString = jsonReader.nextString();
                        if (!p.f15057e.contains(strNextString)) {
                            break;
                        } else {
                            a4Var.f17641i = strNextString;
                            break;
                        }
                        break;
                    case "httpTimeoutMillis":
                        a4Var.f17643k = jsonReader.nextInt();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
        } catch (IOException unused) {
            zzbza.zze("Ad Request json was malformed, parsing ended early.");
        }
        z3 z3VarA = a4Var.a();
        Bundle bundle2 = z3VarA.f17835m;
        Bundle bundle3 = bundle2.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle3 == null) {
            bundle3 = z3VarA.f17826c;
            bundle2.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundle3);
        }
        return new z3(z3VarA.f17824a, z3VarA.f17825b, bundle3, z3VarA.d, z3VarA.f17827e, z3VarA.f17828f, z3VarA.f17829g, z3VarA.f17830h, z3VarA.f17831i, z3VarA.f17832j, z3VarA.f17833k, z3VarA.f17834l, z3VarA.f17835m, z3VarA.f17836n, z3VarA.f17837o, z3VarA.f17838p, z3VarA.f17839q, z3VarA.f17840r, z3VarA.f17841s, z3VarA.t, z3VarA.f17842u, z3VarA.f17843v, z3VarA.f17844w, z3VarA.x);
    }

    @Override // com.google.android.gms.internal.ads.zzbip
    public final void zze() {
        this.zzc.clear();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.zzbip
    public final void zzf(String str) {
        byte b10;
        zzbaj zzbajVar = zzbar.zziO;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            x0.a("Received H5 gmsg: ".concat(String.valueOf(str)));
            Uri uri = Uri.parse(str);
            h1 h1Var = q.B.f17160c;
            HashMap mapI = h1.i(uri);
            String str2 = (String) mapI.get("action");
            if (TextUtils.isEmpty(str2)) {
                zzbza.zze("H5 gmsg did not contain an action");
                return;
            }
            int iHashCode = str2.hashCode();
            byte b11 = -1;
            if (iHashCode != 579053441) {
                if (iHashCode == 871091088 && str2.equals("initialize")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            } else if (str2.equals("dispose_all")) {
                b10 = 1;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                this.zzc.clear();
                this.zzb.zza();
                return;
            }
            if (b10 == 1) {
                Iterator it = this.zzc.values().iterator();
                while (it.hasNext()) {
                    ((zzdqh) it.next()).zza();
                }
                this.zzc.clear();
                return;
            }
            String str3 = (String) mapI.get("obj_id");
            try {
                str3.getClass();
                long j10 = Long.parseLong(str3);
                switch (str2.hashCode()) {
                    case -1790951212:
                        if (str2.equals("show_interstitial_ad")) {
                            b11 = 2;
                        }
                        break;
                    case -1266374734:
                        if (str2.equals("show_rewarded_ad")) {
                            b11 = 5;
                        }
                        break;
                    case -257098725:
                        if (str2.equals("load_rewarded_ad")) {
                            b11 = 4;
                        }
                        break;
                    case 393881811:
                        if (str2.equals("create_interstitial_ad")) {
                            b11 = 0;
                        }
                        break;
                    case 585513149:
                        if (str2.equals("load_interstitial_ad")) {
                            b11 = 1;
                        }
                        break;
                    case 1671767583:
                        if (str2.equals("dispose")) {
                            b11 = 6;
                        }
                        break;
                    case 2109237041:
                        if (str2.equals("create_rewarded_ad")) {
                            b11 = 3;
                        }
                        break;
                }
                zzbap zzbapVar = uVar.f17802c;
                switch (b11) {
                    case 0:
                        if (this.zzc.size() < ((Integer) zzbapVar.zzb(zzbar.zziP)).intValue()) {
                            Map map = this.zzc;
                            Long lValueOf = Long.valueOf(j10);
                            if (!map.containsKey(lValueOf)) {
                                String str4 = (String) mapI.get("ad_unit");
                                if (!TextUtils.isEmpty(str4)) {
                                    zzdqi zzdqiVarZzb = this.zza.zzb();
                                    zzdqiVarZzb.zzb(j10);
                                    zzdqiVarZzb.zza(str4);
                                    this.zzc.put(lValueOf, zzdqiVarZzb.zzc().zza());
                                    this.zzb.zzh(j10);
                                    x0.a("Created H5 interstitial #" + j10 + " with ad unit " + str4);
                                } else {
                                    zzbza.zzj("Could not create H5 ad, missing ad unit id");
                                    this.zzb.zzi(j10);
                                }
                            } else {
                                zzbza.zze("Could not create H5 ad, object ID already exists");
                                this.zzb.zzi(j10);
                            }
                        } else {
                            zzbza.zzj("Could not create H5 ad, too many existing objects");
                            this.zzb.zzi(j10);
                        }
                        break;
                    case 1:
                        zzdqh zzdqhVar = (zzdqh) this.zzc.get(Long.valueOf(j10));
                        if (zzdqhVar != null) {
                            zzdqhVar.zzb(zzc(mapI));
                        } else {
                            zzbza.zze("Could not load H5 ad, object ID does not exist");
                            this.zzb.zzf(j10);
                        }
                        break;
                    case 2:
                        zzdqh zzdqhVar2 = (zzdqh) this.zzc.get(Long.valueOf(j10));
                        if (zzdqhVar2 != null) {
                            zzdqhVar2.zzc();
                        } else {
                            zzbza.zze("Could not show H5 ad, object ID does not exist");
                            this.zzb.zzf(j10);
                        }
                        break;
                    case 3:
                        if (this.zzc.size() < ((Integer) zzbapVar.zzb(zzbar.zziP)).intValue()) {
                            Map map2 = this.zzc;
                            Long lValueOf2 = Long.valueOf(j10);
                            if (!map2.containsKey(lValueOf2)) {
                                String str5 = (String) mapI.get("ad_unit");
                                if (!TextUtils.isEmpty(str5)) {
                                    zzdqi zzdqiVarZzb2 = this.zza.zzb();
                                    zzdqiVarZzb2.zzb(j10);
                                    zzdqiVarZzb2.zza(str5);
                                    this.zzc.put(lValueOf2, zzdqiVarZzb2.zzc().zzb());
                                    this.zzb.zzh(j10);
                                    x0.a("Created H5 rewarded #" + j10 + " with ad unit " + str5);
                                } else {
                                    zzbza.zzj("Could not create H5 ad, missing ad unit id");
                                    this.zzb.zzi(j10);
                                }
                            } else {
                                zzbza.zze("Could not create H5 ad, object ID already exists");
                                this.zzb.zzi(j10);
                            }
                        } else {
                            zzbza.zzj("Could not create H5 ad, too many existing objects");
                            this.zzb.zzi(j10);
                        }
                        break;
                    case 4:
                        zzdqh zzdqhVar3 = (zzdqh) this.zzc.get(Long.valueOf(j10));
                        if (zzdqhVar3 != null) {
                            zzdqhVar3.zzb(zzc(mapI));
                        } else {
                            zzbza.zze("Could not load H5 ad, object ID does not exist");
                            this.zzb.zzq(j10);
                        }
                        break;
                    case 5:
                        zzdqh zzdqhVar4 = (zzdqh) this.zzc.get(Long.valueOf(j10));
                        if (zzdqhVar4 != null) {
                            zzdqhVar4.zzc();
                        } else {
                            zzbza.zze("Could not show H5 ad, object ID does not exist");
                            this.zzb.zzq(j10);
                        }
                        break;
                    case 6:
                        Map map3 = this.zzc;
                        Long lValueOf3 = Long.valueOf(j10);
                        zzdqh zzdqhVar5 = (zzdqh) map3.get(lValueOf3);
                        if (zzdqhVar5 != null) {
                            zzdqhVar5.zza();
                            this.zzc.remove(lValueOf3);
                            x0.a("Disposed H5 ad #" + j10);
                        } else {
                            zzbza.zze("Could not dispose H5 ad, object ID does not exist");
                        }
                        break;
                    default:
                        zzbza.zze("H5 gmsg contained invalid action: ".concat(str2));
                        break;
                }
            } catch (NullPointerException | NumberFormatException unused) {
                zzbza.zze("H5 gmsg did not contain a valid object id: ".concat(String.valueOf(str3)));
            }
        }
    }
}
