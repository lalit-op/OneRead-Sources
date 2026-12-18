package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
public final class zzccj implements zzbhp {
    @Override // com.google.android.gms.internal.ads.zzbhp
    public final void zza(Object obj, Map map) {
        zzcbj zzcbjVar = (zzcbj) obj;
        zzcfe zzcfeVarZzq = zzcbjVar.zzq();
        if (zzcfeVarZzq == null) {
            try {
                zzcfe zzcfeVar = new zzcfe(zzcbjVar, Float.parseFloat((String) map.get("duration")), "1".equals(map.get("customControlsAllowed")), "1".equals(map.get("clickToExpandAllowed")));
                zzcbjVar.zzC(zzcfeVar);
                zzcfeVarZzq = zzcfeVar;
            } catch (NullPointerException e4) {
                e = e4;
                zzbza.zzh("Unable to parse videoMeta message.", e);
                q.B.f17163g.zzu(e, "VideoMetaGmsgHandler.onGmsg");
                return;
            } catch (NumberFormatException e10) {
                e = e10;
                zzbza.zzh("Unable to parse videoMeta message.", e);
                q.B.f17163g.zzu(e, "VideoMetaGmsgHandler.onGmsg");
                return;
            }
        }
        float f10 = Float.parseFloat((String) map.get("duration"));
        boolean zEquals = "1".equals(map.get("muted"));
        float f11 = Float.parseFloat((String) map.get("currentTime"));
        int i10 = Integer.parseInt((String) map.get("playbackState"));
        if (i10 < 0 || i10 > 3) {
            i10 = 0;
        }
        String str = (String) map.get("aspectRatio");
        float f12 = TextUtils.isEmpty(str) ? 0.0f : Float.parseFloat(str);
        if (zzbza.zzm(3)) {
            zzbza.zze("Video Meta GMSG: currentTime : " + f11 + " , duration : " + f10 + " , isMuted : " + zEquals + " , playbackState : " + i10 + " , aspectRatio : " + str);
        }
        zzcfeVarZzq.zzc(f11, f10, i10, zEquals, f12);
    }
}
