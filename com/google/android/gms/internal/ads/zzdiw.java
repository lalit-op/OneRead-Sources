package com.google.android.gms.internal.ads;

import alldocumentreader.office.viewer.filereader.R;
import android.content.res.Resources;
import android.text.TextUtils;
import com.my.target.common.NavigationType;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONObject;
import va.q;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdiw {
    private final zzfuu zza;
    private final zzdjj zzb;
    private final zzdjo zzc;

    public zzdiw(zzfuu zzfuuVar, zzdjj zzdjjVar, zzdjo zzdjoVar) {
        this.zza = zzfuuVar;
        this.zzb = zzdjjVar;
        this.zzc = zzdjoVar;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0059  */
    public final zzfut zza(final zzeyo zzeyoVar, final zzeyc zzeycVar, final JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        zzfut zzfutVarZzm;
        final zzfut zzfutVarZzb = this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdiu
            @Override // java.util.concurrent.Callable
            public final Object call() throws zzeek {
                zzeyo zzeyoVar2 = zzeyoVar;
                zzeyc zzeycVar2 = zzeycVar;
                JSONObject jSONObject2 = jSONObject;
                zzdgi zzdgiVar = new zzdgi();
                zzdgiVar.zzX(jSONObject2.optInt("template_id", -1));
                zzdgiVar.zzJ(jSONObject2.optString("custom_template_id"));
                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("omid_settings");
                zzdgiVar.zzU(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("omid_partner_name") : null);
                zzeyx zzeyxVar = zzeyoVar2.zza.zza;
                if (!zzeyxVar.zzg.contains(Integer.toString(zzdgiVar.zzc()))) {
                    throw new zzeek(1, alldocumentreader.office.viewer.filereader.utils.d.b("Invalid template ID: ", zzdgiVar.zzc()));
                }
                if (zzdgiVar.zzc() == 3) {
                    if (zzdgiVar.zzz() == null) {
                        throw new zzeek(1, "No custom template id for custom template ad response.");
                    }
                    if (!zzeyxVar.zzh.contains(zzdgiVar.zzz())) {
                        throw new zzeek(1, "Unexpected custom template id in the response.");
                    }
                }
                zzdgiVar.zzV(jSONObject2.optDouble("rating", -1.0d));
                String strOptString = jSONObject2.optString("headline", null);
                if (zzeycVar2.zzN) {
                    q qVar = q.B;
                    h1 h1Var = qVar.f17160c;
                    Resources resourcesZzd = qVar.f17163g.zzd();
                    strOptString = alldocumentreader.office.viewer.filereader.utils.d.d(resourcesZzd != null ? resourcesZzd.getString(R.string.f336s7) : "Test Ad", " : ", strOptString);
                }
                zzdgiVar.zzW("headline", strOptString);
                zzdgiVar.zzW("body", jSONObject2.optString("body", null));
                zzdgiVar.zzW("call_to_action", jSONObject2.optString("call_to_action", null));
                zzdgiVar.zzW(NavigationType.STORE, jSONObject2.optString(NavigationType.STORE, null));
                zzdgiVar.zzW("price", jSONObject2.optString("price", null));
                zzdgiVar.zzW("advertiser", jSONObject2.optString("advertiser", null));
                return zzdgiVar;
            }
        });
        final zzfut zzfutVarZzf = this.zzb.zzf(jSONObject, "images");
        final zzfut zzfutVarZzg = this.zzb.zzg(jSONObject, "images", zzeycVar, zzeyoVar.zzb.zzb);
        final zzfut zzfutVarZze = this.zzb.zze(jSONObject, "secondary_image");
        final zzfut zzfutVarZze2 = this.zzb.zze(jSONObject, "app_icon");
        final zzfut zzfutVarZzd = this.zzb.zzd(jSONObject, "attribution");
        final zzfut zzfutVarZzh = this.zzb.zzh(jSONObject, zzeycVar, zzeyoVar.zzb.zzb);
        final zzfut zzfutVarZza = this.zzc.zza(jSONObject, "custom_assets");
        final zzdjj zzdjjVar = this.zzb;
        if (jSONObject.optBoolean("enable_omid") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("omid_settings")) != null) {
            final String strOptString = jSONObjectOptJSONObject.optString("omid_html");
            if (TextUtils.isEmpty(strOptString)) {
                zzfutVarZzm = zzfuj.zzh(null);
            } else {
                zzfutVarZzm = zzfuj.zzm(zzfuj.zzh(null), new zzftq() { // from class: com.google.android.gms.internal.ads.zzdiy
                    @Override // com.google.android.gms.internal.ads.zzftq
                    public final zzfut zza(Object obj) {
                        return zzdjjVar.zzc(strOptString, obj);
                    }
                }, zzbzn.zze);
            }
        } else {
            zzfutVarZzm = zzfuj.zzh(null);
        }
        final zzfut zzfutVar = zzfutVarZzm;
        ArrayList arrayList = new ArrayList();
        arrayList.add(zzfutVarZzb);
        arrayList.add(zzfutVarZzf);
        arrayList.add(zzfutVarZzg);
        arrayList.add(zzfutVarZze);
        arrayList.add(zzfutVarZze2);
        arrayList.add(zzfutVarZzd);
        arrayList.add(zzfutVarZzh);
        arrayList.add(zzfutVarZza);
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzeI)).booleanValue()) {
            arrayList.add(zzfutVar);
        }
        return zzfuj.zza(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzdiv
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                zzfut zzfutVar2 = zzfutVarZzb;
                zzfut zzfutVar3 = zzfutVarZzf;
                zzfut zzfutVar4 = zzfutVarZze2;
                zzfut zzfutVar5 = zzfutVarZze;
                zzfut zzfutVar6 = zzfutVarZzd;
                JSONObject jSONObject2 = jSONObject;
                zzfut zzfutVar7 = zzfutVarZzh;
                zzfut zzfutVar8 = zzfutVarZzg;
                zzfut zzfutVar9 = zzfutVar;
                zzfut zzfutVar10 = zzfutVarZza;
                zzdgi zzdgiVar = (zzdgi) zzfutVar2.get();
                zzdgiVar.zzO((List) zzfutVar3.get());
                zzdgiVar.zzL((zzbdx) zzfutVar4.get());
                zzdgiVar.zzP((zzbdx) zzfutVar5.get());
                zzdgiVar.zzI((zzbdp) zzfutVar6.get());
                zzdgiVar.zzR(zzdjj.zzj(jSONObject2));
                zzdgiVar.zzK(zzdjj.zzi(jSONObject2));
                zzcei zzceiVar = (zzcei) zzfutVar7.get();
                if (zzceiVar != null) {
                    zzdgiVar.zzaa(zzceiVar);
                    zzdgiVar.zzZ(zzceiVar.zzF());
                    zzdgiVar.zzY(zzceiVar.zzq());
                }
                zzcei zzceiVar2 = (zzcei) zzfutVar8.get();
                if (zzceiVar2 != null) {
                    zzdgiVar.zzN(zzceiVar2);
                    zzdgiVar.zzab(zzceiVar2.zzF());
                }
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzeI)).booleanValue()) {
                    zzdgiVar.zzT(zzfutVar9);
                } else {
                    zzcei zzceiVar3 = (zzcei) zzfutVar9.get();
                    if (zzceiVar3 != null) {
                        zzdgiVar.zzS(zzceiVar3);
                    }
                }
                for (zzdjn zzdjnVar : (List) zzfutVar10.get()) {
                    if (zzdjnVar.zza != 1) {
                        zzdgiVar.zzM(zzdjnVar.zzb, zzdjnVar.zzd);
                    } else {
                        zzdgiVar.zzW(zzdjnVar.zzb, zzdjnVar.zzc);
                    }
                }
                return zzdgiVar;
            }
        }, this.zza);
    }
}
