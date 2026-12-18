package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzedz implements zzeat {
    private static Bundle zzd(Bundle bundle) {
        return bundle == null ? new Bundle() : new Bundle(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzeat
    public final zzfut zza(zzeyo zzeyoVar, zzeyc zzeycVar) {
        String strOptString = zzeycVar.zzw.optString("pubid", "");
        zzeyx zzeyxVar = zzeyoVar.zza.zza;
        zzeyv zzeyvVar = new zzeyv();
        zzeyvVar.zzp(zzeyxVar);
        zzeyvVar.zzs(strOptString);
        Bundle bundleZzd = zzd(zzeyxVar.zzd.f17835m);
        Bundle bundleZzd2 = zzd(bundleZzd.getBundle("com.google.ads.mediation.admob.AdMobAdapter"));
        bundleZzd2.putInt("gw", 1);
        String strOptString2 = zzeycVar.zzw.optString("mad_hac", null);
        if (strOptString2 != null) {
            bundleZzd2.putString("mad_hac", strOptString2);
        }
        String strOptString3 = zzeycVar.zzw.optString("adJson", null);
        if (strOptString3 != null) {
            bundleZzd2.putString("_ad", strOptString3);
        }
        bundleZzd2.putBoolean("_noRefresh", true);
        Iterator<String> itKeys = zzeycVar.zzE.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString4 = zzeycVar.zzE.optString(next, null);
            if (next != null) {
                bundleZzd2.putString(next, strOptString4);
            }
        }
        bundleZzd.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundleZzd2);
        z3 z3Var = zzeyxVar.zzd;
        zzeyvVar.zzE(new z3(z3Var.f17824a, z3Var.f17825b, bundleZzd2, z3Var.d, z3Var.f17827e, z3Var.f17828f, z3Var.f17829g, z3Var.f17830h, z3Var.f17831i, z3Var.f17832j, z3Var.f17833k, z3Var.f17834l, bundleZzd, z3Var.f17836n, z3Var.f17837o, z3Var.f17838p, z3Var.f17839q, z3Var.f17840r, z3Var.f17841s, z3Var.t, z3Var.f17842u, z3Var.f17843v, z3Var.f17844w, z3Var.x));
        zzeyx zzeyxVarZzG = zzeyvVar.zzG();
        Bundle bundle = new Bundle();
        zzeyf zzeyfVar = zzeyoVar.zzb.zzb;
        Bundle bundle2 = new Bundle();
        bundle2.putStringArrayList("nofill_urls", new ArrayList<>(zzeyfVar.zza));
        bundle2.putInt("refresh_interval", zzeyfVar.zzc);
        bundle2.putString("gws_query_id", zzeyfVar.zzb);
        bundle.putBundle("parent_common_config", bundle2);
        String str = zzeyoVar.zza.zza.zzf;
        Bundle bundle3 = new Bundle();
        bundle3.putString("initial_ad_unit_id", str);
        bundle3.putString("allocation_id", zzeycVar.zzx);
        bundle3.putStringArrayList("click_urls", new ArrayList<>(zzeycVar.zzc));
        bundle3.putStringArrayList("imp_urls", new ArrayList<>(zzeycVar.zzd));
        bundle3.putStringArrayList("manual_tracking_urls", new ArrayList<>(zzeycVar.zzq));
        bundle3.putStringArrayList("fill_urls", new ArrayList<>(zzeycVar.zzn));
        bundle3.putStringArrayList("video_start_urls", new ArrayList<>(zzeycVar.zzh));
        bundle3.putStringArrayList("video_reward_urls", new ArrayList<>(zzeycVar.zzi));
        bundle3.putStringArrayList("video_complete_urls", new ArrayList<>(zzeycVar.zzj));
        bundle3.putString("transaction_id", zzeycVar.zzk);
        bundle3.putString("valid_from_timestamp", zzeycVar.zzl);
        bundle3.putBoolean("is_closable_area_disabled", zzeycVar.zzQ);
        bundle3.putString("recursive_server_response_data", zzeycVar.zzap);
        if (zzeycVar.zzm != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt("rb_amount", zzeycVar.zzm.zzb);
            bundle4.putString("rb_type", zzeycVar.zzm.zza);
            bundle3.putParcelableArray("rewards", new Bundle[]{bundle4});
        }
        bundle.putBundle("parent_ad_config", bundle3);
        return zzc(zzeyxVarZzG, bundle, zzeycVar, zzeyoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzeat
    public final boolean zzb(zzeyo zzeyoVar, zzeyc zzeycVar) {
        return !TextUtils.isEmpty(zzeycVar.zzw.optString("pubid", ""));
    }

    public abstract zzfut zzc(zzeyx zzeyxVar, Bundle bundle, zzeyc zzeycVar, zzeyo zzeyoVar);
}
