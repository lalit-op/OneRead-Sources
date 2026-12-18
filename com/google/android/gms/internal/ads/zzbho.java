package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import com.google.ads.ADRequestList;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import va.q;
import wa.u;
import ya.l0;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbho {
    public static final zzbhp zza = new zzbhp() { // from class: com.google.android.gms.internal.ads.zzbgt
        @Override // com.google.android.gms.internal.ads.zzbhp
        public final void zza(Object obj, Map map) {
            zzcfj zzcfjVar = (zzcfj) obj;
            zzbhp zzbhpVar = zzbho.zza;
            String str = (String) map.get("urls");
            if (TextUtils.isEmpty(str)) {
                zzbza.zzj("URLs missing in canOpenURLs GMSG.");
                return;
            }
            String[] strArrSplit = str.split(",");
            HashMap map2 = new HashMap();
            PackageManager packageManager = zzcfjVar.getContext().getPackageManager();
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split(";", 2);
                boolean z10 = true;
                if (packageManager.resolveActivity(new Intent(strArrSplit2.length > 1 ? strArrSplit2[1].trim() : "android.intent.action.VIEW", Uri.parse(strArrSplit2[0].trim())), 65536) == null) {
                    z10 = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z10);
                map2.put(str2, boolValueOf);
                x0.a("/canOpenURLs;" + str2 + ";" + boolValueOf);
            }
            ((zzbki) zzcfjVar).zzd("openableURLs", map2);
        }
    };
    public static final zzbhp zzb = new zzbhp() { // from class: com.google.android.gms.internal.ads.zzbgu
        @Override // com.google.android.gms.internal.ads.zzbhp
        public final void zza(Object obj, Map map) {
            zzcfj zzcfjVar = (zzcfj) obj;
            zzbhp zzbhpVar = zzbho.zza;
            if (!((Boolean) u.d.f17802c.zzb(zzbar.zzhC)).booleanValue()) {
                zzbza.zzj("canOpenAppGmsgHandler disabled.");
                return;
            }
            String str = (String) map.get("package_name");
            if (TextUtils.isEmpty(str)) {
                zzbza.zzj("Package name missing in canOpenApp GMSG.");
                return;
            }
            HashMap map2 = new HashMap();
            Boolean boolValueOf = Boolean.valueOf(zzcfjVar.getContext().getPackageManager().getLaunchIntentForPackage(str) != null);
            map2.put(str, boolValueOf);
            x0.a("/canOpenApp;" + str + ";" + boolValueOf);
            ((zzbki) zzcfjVar).zzd("openableApp", map2);
        }
    };
    public static final zzbhp zzc = new zzbhp() { // from class: com.google.android.gms.internal.ads.zzbgm
        @Override // com.google.android.gms.internal.ads.zzbhp
        public final void zza(Object obj, Map map) {
            zzbho.zzc((zzcfj) obj, map);
        }
    };
    public static final zzbhp zzd = new zzbhg();
    public static final zzbhp zze = new zzbhh();
    public static final zzbhp zzf = new zzbhp() { // from class: com.google.android.gms.internal.ads.zzbgs
        @Override // com.google.android.gms.internal.ads.zzbhp
        public final void zza(Object obj, Map map) {
            zzcfj zzcfjVar = (zzcfj) obj;
            zzbhp zzbhpVar = zzbho.zza;
            String str = (String) map.get("u");
            if (str == null) {
                zzbza.zzj("URL missing from httpTrack GMSG.");
            } else {
                new l0(zzcfjVar.getContext(), ((zzcfr) zzcfjVar).zzn().zza, str).zzb();
            }
        }
    };
    public static final zzbhp zzg = new zzbhi();
    public static final zzbhp zzh = new zzbhj();
    public static final zzbhp zzi = new zzbhp() { // from class: com.google.android.gms.internal.ads.zzbgr
        @Override // com.google.android.gms.internal.ads.zzbhp
        public final void zza(Object obj, Map map) {
            zzcfq zzcfqVar = (zzcfq) obj;
            zzbhp zzbhpVar = zzbho.zza;
            String str = (String) map.get("tx");
            String str2 = (String) map.get("ty");
            String str3 = (String) map.get("td");
            try {
                int i10 = Integer.parseInt(str);
                int i11 = Integer.parseInt(str2);
                int i12 = Integer.parseInt(str3);
                zzapw zzapwVarZzI = zzcfqVar.zzI();
                if (zzapwVarZzI != null) {
                    zzapwVarZzI.zzc().zzl(i10, i11, i12);
                }
            } catch (NumberFormatException unused) {
                zzbza.zzj("Could not parse touch parameters from gmsg.");
            }
        }
    };
    public static final zzbhp zzj = new zzbhk();
    public static final zzbhp zzk = new zzbhl();
    public static final zzbhp zzl = new zzcci();
    public static final zzbhp zzm = new zzccj();
    public static final zzbhp zzn = new zzbgl();
    public static final zzbid zzo = new zzbid();
    public static final zzbhp zzp = new zzbhm();
    public static final zzbhp zzq = new zzbhn();
    public static final zzbhp zzr = new zzbgv();
    public static final zzbhp zzs = new zzbgw();
    public static final zzbhp zzt = new zzbgx();
    public static final zzbhp zzu = new zzbgy();
    public static final zzbhp zzv = new zzbgz();
    public static final zzbhp zzw = new zzbha();
    public static final zzbhp zzx = new zzbhb();
    public static final zzbhp zzy = new zzbhc();
    public static final zzbhp zzz = new zzbhd();
    public static final zzbhp zzA = new zzbhe();

    public static zzbhp zza(final zzdcc zzdccVar) {
        return new zzbhp() { // from class: com.google.android.gms.internal.ads.zzbgq
            @Override // com.google.android.gms.internal.ads.zzbhp
            public final void zza(Object obj, Map map) {
                zzcei zzceiVar = (zzcei) obj;
                zzbho.zzd(map, zzdccVar);
                String str = (String) map.get("u");
                if (str == null) {
                    zzbza.zzj("URL missing from click GMSG.");
                } else {
                    zzfuj.zzq(zzbho.zzb(zzceiVar, str), new zzbhf(zzceiVar), zzbzn.zza);
                }
            }
        };
    }

    public static zzfut zzb(zzcei zzceiVar, String str) {
        Uri uriZza = Uri.parse(str);
        try {
            zzapw zzapwVarZzI = zzceiVar.zzI();
            if (zzapwVarZzI != null && zzapwVarZzI.zzf(uriZza)) {
                uriZza = zzapwVarZzI.zza(uriZza, zzceiVar.getContext(), zzceiVar.zzF(), zzceiVar.zzi());
            }
        } catch (zzapx unused) {
            zzbza.zzj("Unable to append parameter to URL: ".concat(str));
        }
        final String strZzb = zzbxh.zzb(uriZza, zzceiVar.getContext());
        long jLongValue = ((Long) zzbcj.zze.zze()).longValue();
        if (jLongValue <= 0 || jLongValue > 230500000) {
            return zzfuj.zzh(strZzb);
        }
        zzfua zzfuaVarZzv = zzfua.zzv(zzceiVar.zzR());
        zzbgn zzbgnVar = new zzfnj() { // from class: com.google.android.gms.internal.ads.zzbgn
            @Override // com.google.android.gms.internal.ads.zzfnj
            public final Object apply(Object obj) {
                Throwable th2 = (Throwable) obj;
                zzbhp zzbhpVar = zzbho.zza;
                if (!((Boolean) zzbcj.zzk.zze()).booleanValue()) {
                    return "failure_click_attok";
                }
                q.B.f17163g.zzu(th2, "prepareClickUrl.attestation1");
                return "failure_click_attok";
            }
        };
        zzfuu zzfuuVar = zzbzn.zzf;
        return zzfuj.zze(zzfuj.zzl(zzfuj.zze(zzfuaVarZzv, Throwable.class, zzbgnVar, zzfuuVar), new zzfnj() { // from class: com.google.android.gms.internal.ads.zzbgo
            /* JADX WARN: Code duplicated, block: B:16:0x004f  */
            /* JADX WARN: Code duplicated, block: B:19:0x0059  */
            /* JADX WARN: Code duplicated, block: B:21:0x0067  */
            @Override // com.google.android.gms.internal.ads.zzfnj
            public final Object apply(Object obj) {
                String str2;
                String str3;
                Uri uri;
                String strReplace = strZzb;
                String str4 = (String) obj;
                zzbhp zzbhpVar = zzbho.zza;
                if (str4 != null) {
                    if (((Boolean) zzbcj.zzf.zze()).booleanValue()) {
                        String[] strArr = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
                        String host = Uri.parse(strReplace).getHost();
                        for (int i10 = 0; i10 < 3; i10++) {
                            if (host.endsWith(strArr[i10])) {
                                str2 = (String) zzbcj.zza.zze();
                                str3 = (String) zzbcj.zzb.zze();
                                if (!TextUtils.isEmpty(str2)) {
                                    strReplace = strReplace.replace(str2, str4);
                                }
                                if (!TextUtils.isEmpty(str3)) {
                                    uri = Uri.parse(strReplace);
                                    if (!TextUtils.isEmpty(uri.getQueryParameter(str3))) {
                                        break;
                                    }
                                    return uri.buildUpon().appendQueryParameter(str3, str4).toString();
                                }
                                break;
                            }
                        }
                    } else {
                        str2 = (String) zzbcj.zza.zze();
                        str3 = (String) zzbcj.zzb.zze();
                        if (!TextUtils.isEmpty(str2)) {
                            strReplace = strReplace.replace(str2, str4);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            uri = Uri.parse(strReplace);
                            if (!TextUtils.isEmpty(uri.getQueryParameter(str3))) {
                                return uri.buildUpon().appendQueryParameter(str3, str4).toString();
                            }
                        }
                    }
                }
                return strReplace;
            }
        }, zzfuuVar), Throwable.class, new zzfnj() { // from class: com.google.android.gms.internal.ads.zzbgp
            @Override // com.google.android.gms.internal.ads.zzfnj
            public final Object apply(Object obj) {
                String str2 = strZzb;
                Throwable th2 = (Throwable) obj;
                zzbhp zzbhpVar = zzbho.zza;
                if (((Boolean) zzbcj.zzk.zze()).booleanValue()) {
                    q.B.f17163g.zzu(th2, "prepareClickUrl.attestation2");
                }
                return str2;
            }
        }, zzfuuVar);
    }

    public static void zzc(zzcfj zzcfjVar, Map map) {
        JSONException jSONException;
        String str;
        Intent uri;
        PackageManager packageManager = zzcfjVar.getContext().getPackageManager();
        try {
            try {
                JSONArray jSONArray = new JSONObject((String) map.get("data")).getJSONArray("intents");
                JSONObject jSONObject = new JSONObject();
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                        String strOptString = jSONObject2.optString(FacebookMediationAdapter.KEY_ID);
                        String strOptString2 = jSONObject2.optString("u");
                        String strOptString3 = jSONObject2.optString("i");
                        String strOptString4 = jSONObject2.optString(ADRequestList.ORDER_M);
                        String strOptString5 = jSONObject2.optString("p");
                        String strOptString6 = jSONObject2.optString("c");
                        String strOptString7 = jSONObject2.optString("intent_url");
                        ResolveInfo resolveInfoResolveActivity = null;
                        if (TextUtils.isEmpty(strOptString7)) {
                            uri = null;
                        } else {
                            try {
                                uri = Intent.parseUri(strOptString7, 0);
                            } catch (URISyntaxException e4) {
                                zzbza.zzh("Error parsing the url: ".concat(String.valueOf(strOptString7)), e4);
                                uri = null;
                            }
                        }
                        if (uri == null) {
                            uri = new Intent();
                            if (!TextUtils.isEmpty(strOptString2)) {
                                uri.setData(Uri.parse(strOptString2));
                            }
                            if (!TextUtils.isEmpty(strOptString3)) {
                                uri.setAction(strOptString3);
                            }
                            if (!TextUtils.isEmpty(strOptString4)) {
                                uri.setType(strOptString4);
                            }
                            if (!TextUtils.isEmpty(strOptString5)) {
                                uri.setPackage(strOptString5);
                            }
                            if (!TextUtils.isEmpty(strOptString6)) {
                                String[] strArrSplit = strOptString6.split(PackagingURIHelper.FORWARD_SLASH_STRING, 2);
                                if (strArrSplit.length == 2) {
                                    uri.setComponent(new ComponentName(strArrSplit[0], strArrSplit[1]));
                                }
                            }
                        }
                        Intent intent = uri;
                        try {
                            resolveInfoResolveActivity = packageManager.resolveActivity(intent, 65536);
                        } catch (NullPointerException e10) {
                            q.B.f17163g.zzu(e10, intent.toString());
                        }
                        try {
                            jSONObject.put(strOptString, resolveInfoResolveActivity != null);
                        } catch (JSONException e11) {
                            jSONException = e11;
                            str = "Error constructing openable urls response.";
                            zzbza.zzh(str, jSONException);
                        }
                    } catch (JSONException e12) {
                        jSONException = e12;
                        str = "Error parsing the intent data.";
                    }
                }
                ((zzbki) zzcfjVar).zze("openableIntents", jSONObject);
            } catch (JSONException unused) {
                ((zzbki) zzcfjVar).zze("openableIntents", new JSONObject());
            }
        } catch (JSONException unused2) {
            ((zzbki) zzcfjVar).zze("openableIntents", new JSONObject());
        }
    }

    public static void zzd(Map map, zzdcc zzdccVar) {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzje)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals("1") && zzdccVar != null) {
            zzdccVar.zzr();
        }
    }
}
