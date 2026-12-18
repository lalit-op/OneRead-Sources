package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.google.ads.ADRequestList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wa.s;
import wa.u;
import ya.v0;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcci implements zzbhp {
    private boolean zza;

    private static int zzb(Context context, Map map, String str, int i10) {
        String str2 = (String) map.get(str);
        if (str2 != null) {
            try {
                zzbyt zzbytVar = s.f17771f.f17772a;
                i10 = zzbyt.zzy(context, Integer.parseInt(str2));
            } catch (NumberFormatException unused) {
                zzbza.zzj("Could not parse " + str + " in a video GMSG: " + str2);
            }
        }
        if (x0.c()) {
            StringBuilder sbL = a.a.l("Parse pixels for ", str, ", got string ", str2, ", int ");
            sbL.append(i10);
            sbL.append(".");
            x0.a(sbL.toString());
        }
        return i10;
    }

    private static void zzc(zzcax zzcaxVar, Map map) {
        String str = (String) map.get("minBufferMs");
        String str2 = (String) map.get("maxBufferMs");
        String str3 = (String) map.get("bufferForPlaybackMs");
        String str4 = (String) map.get("bufferForPlaybackAfterRebufferMs");
        String str5 = (String) map.get("socketReceiveBufferSize");
        if (str != null) {
            try {
                zzcaxVar.zzB(Integer.parseInt(str));
            } catch (NumberFormatException unused) {
                zzbza.zzj(String.format("Could not parse buffer parameters in loadControl video GMSG: (%s, %s)", str, str2));
                return;
            }
        }
        if (str2 != null) {
            zzcaxVar.zzA(Integer.parseInt(str2));
        }
        if (str3 != null) {
            zzcaxVar.zzy(Integer.parseInt(str3));
        }
        if (str4 != null) {
            zzcaxVar.zzz(Integer.parseInt(str4));
        }
        if (str5 != null) {
            zzcaxVar.zzD(Integer.parseInt(str5));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbhp
    public final void zza(Object obj, Map map) {
        int iMin;
        int iZzg;
        int iMin2;
        int i10;
        zzcbj zzcbjVar = (zzcbj) obj;
        Integer numValueOf = null;
        Integer numValueOf2 = map.containsKey("playerId") ? Integer.valueOf(Integer.parseInt((String) map.get("playerId"))) : null;
        Integer numZzl = (zzcbjVar.zzo() == null || zzcbjVar.zzo().zza() == null) ? null : zzcbjVar.zzo().zza().zzl();
        if (numValueOf2 != null && numZzl != null && !numValueOf2.equals(numZzl)) {
            zzbza.zzi(String.format(Locale.US, "Event intended for player %s, but sent to player %d - event ignored", numValueOf2, numZzl));
            return;
        }
        String str = (String) map.get("action");
        if (str == null) {
            zzbza.zzj("Action missing from video GMSG.");
            return;
        }
        if (zzbza.zzm(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            zzbza.zze("Video GMSG: " + str + " " + jSONObject.toString());
        }
        if ("background".equals(str)) {
            String str2 = (String) map.get("color");
            if (TextUtils.isEmpty(str2)) {
                zzbza.zzj("Color parameter missing from background video GMSG.");
                return;
            }
            try {
                zzcbjVar.setBackgroundColor(Color.parseColor(str2));
                return;
            } catch (IllegalArgumentException unused) {
                zzbza.zzj("Invalid color parameter in background video GMSG.");
                return;
            }
        }
        if ("playerBackground".equals(str)) {
            String str3 = (String) map.get("color");
            if (TextUtils.isEmpty(str3)) {
                zzbza.zzj("Color parameter missing from playerBackground video GMSG.");
                return;
            }
            try {
                zzcbjVar.zzB(Color.parseColor(str3));
                return;
            } catch (IllegalArgumentException unused2) {
                zzbza.zzj("Invalid color parameter in playerBackground video GMSG.");
                return;
            }
        }
        if ("decoderProps".equals(str)) {
            String str4 = (String) map.get("mimeTypes");
            if (str4 == null) {
                zzbza.zzj("No MIME types specified for decoder properties inspection.");
                HashMap map2 = new HashMap();
                map2.put("event", "decoderProps");
                map2.put("error", "missingMimeTypes");
                zzcbjVar.zzd("onVideoEvent", map2);
                return;
            }
            HashMap map3 = new HashMap();
            for (String str5 : str4.split(",")) {
                map3.put(str5, v0.a(str5.trim()));
            }
            HashMap map4 = new HashMap();
            map4.put("event", "decoderProps");
            map4.put("mimeTypes", map3);
            zzcbjVar.zzd("onVideoEvent", map4);
            return;
        }
        zzcay zzcayVarZzo = zzcbjVar.zzo();
        if (zzcayVarZzo == null) {
            zzbza.zzj("Could not get underlay container for a video GMSG.");
            return;
        }
        boolean zEquals = "new".equals(str);
        boolean zEquals2 = "position".equals(str);
        if (zEquals || zEquals2) {
            Context context = zzcbjVar.getContext();
            int iZzb = zzb(context, map, "x", 0);
            int iZzb2 = zzb(context, map, "y", 0);
            int iZzb3 = zzb(context, map, "w", -1);
            zzbaj zzbajVar = zzbar.zzdt;
            u uVar = u.d;
            if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                iMin = iZzb3 == -1 ? zzcbjVar.zzh() : Math.min(iZzb3, zzcbjVar.zzh());
            } else {
                if (x0.c()) {
                    StringBuilder sbJ = a.a.j("Calculate width with original width ", iZzb3, ", videoHost.getVideoBoundingWidth() ", zzcbjVar.zzh(), ", x ");
                    sbJ.append(iZzb);
                    sbJ.append(".");
                    x0.a(sbJ.toString());
                }
                iMin = Math.min(iZzb3, zzcbjVar.zzh() - iZzb);
            }
            int iZzb4 = zzb(context, map, ADRequestList.ORDER_H, -1);
            try {
                if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                    iZzg = zzcbjVar.zzg();
                    if (iZzb4 == -1) {
                        iMin2 = iZzg;
                    }
                    i10 = Integer.parseInt((String) map.get("player"));
                    boolean z10 = Boolean.parseBoolean((String) map.get("spherical"));
                    if (zEquals || zzcayVarZzo.zza() != null) {
                        zzcayVarZzo.zzb(iZzb, iZzb2, iMin, iMin2);
                        return;
                    }
                    zzcayVarZzo.zzc(iZzb, iZzb2, iMin, iMin2, i10, z10, new zzcbi((String) map.get("flags")), numValueOf2);
                    zzcax zzcaxVarZza = zzcayVarZzo.zza();
                    if (zzcaxVarZza != null) {
                        zzc(zzcaxVarZza, map);
                        return;
                    }
                    return;
                }
                if (x0.c()) {
                    StringBuilder sbJ2 = a.a.j("Calculate height with original height ", iZzb4, ", videoHost.getVideoBoundingHeight() ", zzcbjVar.zzg(), ", y ");
                    sbJ2.append(iZzb2);
                    sbJ2.append(".");
                    x0.a(sbJ2.toString());
                }
                iZzg = zzcbjVar.zzg() - iZzb2;
                i10 = Integer.parseInt((String) map.get("player"));
            } catch (NumberFormatException unused3) {
                i10 = 0;
            }
            iMin2 = Math.min(iZzb4, iZzg);
            boolean z11 = Boolean.parseBoolean((String) map.get("spherical"));
            if (zEquals) {
            }
            zzcayVarZzo.zzb(iZzb, iZzb2, iMin, iMin2);
            return;
        }
        zzcfe zzcfeVarZzq = zzcbjVar.zzq();
        if (zzcfeVarZzq != null) {
            if ("timeupdate".equals(str)) {
                String str6 = (String) map.get("currentTime");
                if (str6 == null) {
                    zzbza.zzj("currentTime parameter missing from timeupdate video GMSG.");
                    return;
                }
                try {
                    zzcfeVarZzq.zzt(Float.parseFloat(str6));
                    return;
                } catch (NumberFormatException unused4) {
                    zzbza.zzj("Could not parse currentTime parameter from timeupdate video GMSG: ".concat(str6));
                    return;
                }
            }
            if ("skip".equals(str)) {
                zzcfeVarZzq.zzu();
                return;
            }
        }
        zzcax zzcaxVarZza2 = zzcayVarZzo.zza();
        if (zzcaxVarZza2 == null) {
            HashMap map5 = new HashMap();
            map5.put("event", "no_video_view");
            zzcbjVar.zzd("onVideoEvent", map5);
            return;
        }
        if ("click".equals(str)) {
            Context context2 = zzcbjVar.getContext();
            int iZzb5 = zzb(context2, map, "x", 0);
            float fZzb = zzb(context2, map, "y", 0);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, iZzb5, fZzb, 0);
            zzcaxVarZza2.zzx(motionEventObtain);
            motionEventObtain.recycle();
            return;
        }
        if ("currentTime".equals(str)) {
            String str7 = (String) map.get("time");
            if (str7 == null) {
                zzbza.zzj("Time parameter missing from currentTime video GMSG.");
                return;
            }
            try {
                zzcaxVarZza2.zzw((int) (Float.parseFloat(str7) * 1000.0f));
                return;
            } catch (NumberFormatException unused5) {
                zzbza.zzj("Could not parse time parameter from currentTime video GMSG: ".concat(str7));
                return;
            }
        }
        if ("hide".equals(str)) {
            zzcaxVarZza2.setVisibility(4);
            return;
        }
        if ("load".equals(str)) {
            zzcaxVarZza2.zzr();
            return;
        }
        if ("loadControl".equals(str)) {
            zzc(zzcaxVarZza2, map);
            return;
        }
        if ("muted".equals(str)) {
            if (Boolean.parseBoolean((String) map.get("muted"))) {
                zzcaxVarZza2.zzs();
                return;
            } else {
                zzcaxVarZza2.zzI();
                return;
            }
        }
        if ("pause".equals(str)) {
            zzcaxVarZza2.zzu();
            return;
        }
        if ("play".equals(str)) {
            zzcaxVarZza2.zzv();
            return;
        }
        if ("show".equals(str)) {
            zzcaxVarZza2.setVisibility(0);
            return;
        }
        if ("src".equals(str)) {
            String str8 = (String) map.get("src");
            if (map.containsKey("periodicReportIntervalMs")) {
                try {
                    numValueOf = Integer.valueOf(Integer.parseInt((String) map.get("periodicReportIntervalMs")));
                } catch (NumberFormatException unused6) {
                    zzbza.zzj("Video gmsg invalid numeric parameter 'periodicReportIntervalMs': ".concat(String.valueOf((String) map.get("periodicReportIntervalMs"))));
                }
            }
            String[] strArr = {str8};
            String str9 = (String) map.get("demuxed");
            if (str9 != null) {
                try {
                    JSONArray jSONArray = new JSONArray(str9);
                    String[] strArr2 = new String[jSONArray.length()];
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        strArr2[i11] = jSONArray.getString(i11);
                    }
                    strArr = strArr2;
                } catch (JSONException unused7) {
                    zzbza.zzj("Malformed demuxed URL list for playback: ".concat(str9));
                    strArr = new String[]{str8};
                }
            }
            if (numValueOf != null) {
                zzcbjVar.zzA(numValueOf.intValue());
            }
            zzcaxVarZza2.zzE(str8, strArr);
            return;
        }
        if ("touchMove".equals(str)) {
            Context context3 = zzcbjVar.getContext();
            zzcaxVarZza2.zzH(zzb(context3, map, "dx", 0), zzb(context3, map, "dy", 0));
            if (this.zza) {
                return;
            }
            zzcbjVar.zzu();
            this.zza = true;
            return;
        }
        if (!"volume".equals(str)) {
            if ("watermark".equals(str)) {
                zzcaxVarZza2.zzn();
                return;
            } else {
                zzbza.zzj("Unknown video action: ".concat(str));
                return;
            }
        }
        String str10 = (String) map.get("volume");
        if (str10 == null) {
            zzbza.zzj("Level parameter missing from volume video GMSG.");
            return;
        }
        try {
            zzcaxVarZza2.zzG(Float.parseFloat(str10));
        } catch (NumberFormatException unused8) {
            zzbza.zzj("Could not parse volume parameter from volume video GMSG: ".concat(str10));
        }
    }
}
