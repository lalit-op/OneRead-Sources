package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;
import ya.z0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeni implements zzepn {
    private final zzfuu zza;
    private final zzeyx zzb;
    private final PackageInfo zzc;
    private final z0 zzd;

    public zzeni(zzfuu zzfuuVar, zzeyx zzeyxVar, PackageInfo packageInfo, z0 z0Var) {
        this.zza = zzfuuVar;
        this.zzb = zzeyxVar;
        this.zzc = packageInfo;
        this.zzd = z0Var;
    }

    public static /* synthetic */ zzenj zzc(final zzeni zzeniVar) {
        final ArrayList arrayList = zzeniVar.zzb.zzg;
        if (arrayList == null) {
            return new zzenj() { // from class: com.google.android.gms.internal.ads.zzene
                @Override // com.google.android.gms.internal.ads.zzepm
                public final void zzh(Object obj) {
                }
            };
        }
        return arrayList.isEmpty() ? new zzenj() { // from class: com.google.android.gms.internal.ads.zzenf
            @Override // com.google.android.gms.internal.ads.zzepm
            public final void zzh(Object obj) {
                ((Bundle) obj).putInt("native_version", 0);
            }
        } : new zzenj() { // from class: com.google.android.gms.internal.ads.zzeng
            @Override // com.google.android.gms.internal.ads.zzepm
            public final void zzh(Object obj) {
                this.zza.zzd(arrayList, (Bundle) obj);
            }
        };
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 26;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzenh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzeni.zzc(this.zza);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:63:0x011b  */
    public final /* synthetic */ void zzd(ArrayList arrayList, Bundle bundle) {
        JSONArray jSONArrayOptJSONArray;
        String str;
        bundle.putInt("native_version", 3);
        bundle.putStringArrayList("native_templates", arrayList);
        bundle.putStringArrayList("native_custom_templates", this.zzb.zzh);
        String str2 = "landscape";
        if (this.zzb.zzi.zza > 3) {
            bundle.putBoolean("enable_native_media_orientation", true);
            int i10 = this.zzb.zzi.zzh;
            if (i10 == 1) {
                str = "any";
            } else if (i10 == 2) {
                str = "landscape";
            } else if (i10 != 3) {
                str = i10 != 4 ? "unknown" : "square";
            } else {
                str = "portrait";
            }
            if (!"unknown".equals(str)) {
                bundle.putString("native_media_orientation", str);
            }
        }
        int i11 = this.zzb.zzi.zzc;
        if (i11 == 0) {
            str2 = "any";
        } else if (i11 == 1) {
            str2 = "portrait";
        } else if (i11 != 2) {
            str2 = "unknown";
        }
        if (!"unknown".equals(str2)) {
            bundle.putString("native_image_orientation", str2);
        }
        bundle.putBoolean("native_multiple_images", this.zzb.zzi.zzd);
        bundle.putBoolean("use_custom_mute", this.zzb.zzi.zzg);
        zzbdl zzbdlVar = this.zzb.zzi;
        if (zzbdlVar.zzi != 0) {
            bundle.putBoolean("sccg_tap", zzbdlVar.zzj);
            bundle.putInt("sccg_dir", this.zzb.zzi.zzi);
        }
        PackageInfo packageInfo = this.zzc;
        int i12 = packageInfo == null ? 0 : packageInfo.versionCode;
        if (i12 > this.zzd.zza()) {
            this.zzd.zzs();
            this.zzd.d(i12);
        }
        JSONObject jSONObjectZzp = this.zzd.zzp();
        String string = null;
        if (jSONObjectZzp != null && (jSONArrayOptJSONArray = jSONObjectZzp.optJSONArray(this.zzb.zzf)) != null) {
            string = jSONArrayOptJSONArray.toString();
        }
        if (!TextUtils.isEmpty(string)) {
            bundle.putString("native_advanced_settings", string);
        }
        int i13 = this.zzb.zzk;
        if (i13 > 1) {
            bundle.putInt("max_num_ads", i13);
        }
        zzbjx zzbjxVar = this.zzb.zzb;
        if (zzbjxVar != null) {
            if (TextUtils.isEmpty(zzbjxVar.zzc)) {
                String str3 = "p";
                if (zzbjxVar.zza >= 2) {
                    int i14 = zzbjxVar.zzd;
                    if (i14 == 2 || i14 != 3) {
                        str3 = "l";
                    }
                } else {
                    int i15 = zzbjxVar.zzb;
                    if (i15 == 1) {
                        str3 = "l";
                    } else if (i15 != 2) {
                        zzbza.zzg("Instream ad video aspect ratio " + i15 + " is wrong.");
                        str3 = "l";
                    }
                }
                bundle.putString("ia_var", str3);
            } else {
                bundle.putString("ad_tag", zzbjxVar.zzc);
            }
            bundle.putBoolean("instr", true);
        }
        if (this.zzb.zza() != null) {
            bundle.putBoolean("has_delayed_banner_listener", true);
        }
    }
}
