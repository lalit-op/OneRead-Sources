package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import va.q;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcnc implements zzbly {
    private final Context zza;
    private final zzatb zzb;
    private final PowerManager zzc;

    public zzcnc(Context context, zzatb zzatbVar) {
        this.zza = context;
        this.zzb = zzatbVar;
        this.zzc = (PowerManager) context.getSystemService("power");
    }

    @Override // com.google.android.gms.internal.ads.zzbly
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final JSONObject zzb(zzcnf zzcnfVar) throws JSONException {
        JSONObject jSONObject;
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        zzate zzateVar = zzcnfVar.zzf;
        if (zzateVar == null) {
            jSONObject = new JSONObject();
        } else {
            if (this.zzb.zzd() == null) {
                throw new JSONException("Active view Info cannot be null.");
            }
            boolean z10 = zzateVar.zza;
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObjectPut = jSONObject3.put("afmaVersion", this.zzb.zzb()).put("activeViewJSON", this.zzb.zzd()).put("timestamp", zzcnfVar.zzd).put("adFormat", this.zzb.zza()).put("hashCode", this.zzb.zzc()).put("isMraid", false).put("isStopped", false).put("isPaused", zzcnfVar.zzb).put("isNative", this.zzb.zze()).put("isScreenOn", this.zzc.isInteractive());
            q qVar = q.B;
            JSONObject jSONObjectPut2 = jSONObjectPut.put("appMuted", qVar.f17164h.d()).put("appVolume", qVar.f17164h.a());
            AudioManager audioManager = (AudioManager) this.zza.getApplicationContext().getSystemService("audio");
            float f10 = 0.0f;
            if (audioManager != null) {
                int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                int streamVolume = audioManager.getStreamVolume(3);
                if (streamMaxVolume != 0) {
                    f10 = streamVolume / streamMaxVolume;
                }
            }
            jSONObjectPut2.put("deviceVolume", f10);
            zzbaj zzbajVar = zzbar.zzfl;
            u uVar = u.d;
            if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                AudioManager audioManager2 = (AudioManager) this.zza.getApplicationContext().getSystemService("audio");
                Integer numValueOf = audioManager2 == null ? null : Integer.valueOf(audioManager2.getMode());
                if (numValueOf != null) {
                    jSONObject3.put("audioMode", numValueOf);
                }
            }
            Rect rect = new Rect();
            Display defaultDisplay = ((WindowManager) this.zza.getSystemService("window")).getDefaultDisplay();
            rect.right = defaultDisplay.getWidth();
            rect.bottom = defaultDisplay.getHeight();
            jSONObject3.put("windowVisibility", zzateVar.zzb).put("isAttachedToWindow", z10).put("viewBox", new JSONObject().put("top", zzateVar.zzc.top).put("bottom", zzateVar.zzc.bottom).put("left", zzateVar.zzc.left).put("right", zzateVar.zzc.right)).put("adBox", new JSONObject().put("top", zzateVar.zzd.top).put("bottom", zzateVar.zzd.bottom).put("left", zzateVar.zzd.left).put("right", zzateVar.zzd.right)).put("globalVisibleBox", new JSONObject().put("top", zzateVar.zze.top).put("bottom", zzateVar.zze.bottom).put("left", zzateVar.zze.left).put("right", zzateVar.zze.right)).put("globalVisibleBoxVisible", zzateVar.zzf).put("localVisibleBox", new JSONObject().put("top", zzateVar.zzg.top).put("bottom", zzateVar.zzg.bottom).put("left", zzateVar.zzg.left).put("right", zzateVar.zzg.right)).put("localVisibleBoxVisible", zzateVar.zzh).put("hitBox", new JSONObject().put("top", zzateVar.zzi.top).put("bottom", zzateVar.zzi.bottom).put("left", zzateVar.zzi.left).put("right", zzateVar.zzi.right)).put("screenDensity", this.zza.getResources().getDisplayMetrics().density);
            jSONObject3.put("isVisible", zzcnfVar.zza);
            if (((Boolean) uVar.f17802c.zzb(zzbar.zzbi)).booleanValue()) {
                JSONArray jSONArray2 = new JSONArray();
                List<Rect> list = zzateVar.zzk;
                if (list != null) {
                    for (Rect rect2 : list) {
                        jSONArray2.put(new JSONObject().put("top", rect2.top).put("bottom", rect2.bottom).put("left", rect2.left).put("right", rect2.right));
                    }
                }
                jSONObject3.put("scrollableContainerBoxes", jSONArray2);
            }
            if (!TextUtils.isEmpty(zzcnfVar.zze)) {
                jSONObject3.put("doneReasonCode", "u");
            }
            jSONObject = jSONObject3;
        }
        jSONArray.put(jSONObject);
        jSONObject2.put("units", jSONArray);
        return jSONObject2;
    }
}
