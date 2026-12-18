package va;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzblv;
import com.google.android.gms.internal.ads.zzblz;
import com.google.android.gms.internal.ads.zzbmc;
import com.google.android.gms.internal.ads.zzbmf;
import com.google.android.gms.internal.ads.zzbyd;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzbzg;
import com.google.android.gms.internal.ads.zzbzn;
import com.google.android.gms.internal.ads.zzbzq;
import com.google.android.gms.internal.ads.zzckq;
import com.google.android.gms.internal.ads.zzfeb;
import com.google.android.gms.internal.ads.zzfec;
import com.google.android.gms.internal.ads.zzfep;
import com.google.android.gms.internal.ads.zzftq;
import com.google.android.gms.internal.ads.zzfuj;
import com.google.android.gms.internal.ads.zzfut;
import com.google.android.gms.internal.ads.zzfuu;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONException;
import org.json.JSONObject;
import wa.u;
import ya.x0;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f17116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f17117b = 0;

    public final void a(Context context, zzbzg zzbzgVar, boolean z10, zzbyd zzbydVar, String str, String str2, zzckq zzckqVar, final zzfep zzfepVar) {
        PackageInfo packageInfoB;
        q qVar = q.B;
        qVar.f17166j.getClass();
        if (SystemClock.elapsedRealtime() - this.f17117b < 5000) {
            zzbza.zzj("Not retrying to fetch app settings");
            return;
        }
        qb.e eVar = qVar.f17166j;
        eVar.getClass();
        this.f17117b = SystemClock.elapsedRealtime();
        if (zzbydVar != null) {
            long jZza = zzbydVar.zza();
            eVar.getClass();
            if (System.currentTimeMillis() - jZza <= ((Long) u.d.f17802c.zzb(zzbar.zzdF)).longValue() && zzbydVar.zzi()) {
                return;
            }
        }
        if (context == null) {
            zzbza.zzj("Context not provided to fetch application settings");
            return;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            zzbza.zzj("App settings could not be fetched. Required parameters missing");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        this.f17116a = applicationContext;
        final zzfec zzfecVarZza = zzfeb.zza(context, 4);
        zzfecVarZza.zzh();
        zzbmf zzbmfVarZza = qVar.f17172p.zza(this.f17116a, zzbzgVar, zzfepVar);
        zzblz zzblzVar = zzbmc.zza;
        zzblv zzblvVarZza = zzbmfVarZza.zza("google.afma.config.fetchAppSettings", zzblzVar, zzblzVar);
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("app_id", str);
            } else if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("ad_unit_id", str2);
            }
            jSONObject.put("is_init", z10);
            jSONObject.put("pn", context.getPackageName());
            jSONObject.put("experiment_ids", TextUtils.join(",", zzbar.zza()));
            try {
                ApplicationInfo applicationInfo = this.f17116a.getApplicationInfo();
                if (applicationInfo != null && (packageInfoB = rb.c.a(context).b(0, applicationInfo.packageName)) != null) {
                    jSONObject.put("version", packageInfoB.versionCode);
                }
            } catch (PackageManager.NameNotFoundException unused) {
                x0.a("Error fetching PackageInfo.");
            }
            zzfut zzfutVarZzb = zzblvVarZza.zzb(jSONObject);
            zzftq zzftqVar = new zzftq() { // from class: va.d
                @Override // com.google.android.gms.internal.ads.zzftq
                public final zzfut zza(Object obj) throws JSONException {
                    JSONObject jSONObject2 = (JSONObject) obj;
                    boolean zOptBoolean = jSONObject2.optBoolean("isSuccessful", false);
                    if (zOptBoolean) {
                        q.B.f17163g.zzh().j(jSONObject2.getString("appSettingsJson"));
                    }
                    zzfec zzfecVar = zzfecVarZza;
                    zzfecVar.zzf(zOptBoolean);
                    zzfepVar.zzb(zzfecVar.zzl());
                    return zzfuj.zzh(null);
                }
            };
            zzfuu zzfuuVar = zzbzn.zzf;
            zzfut zzfutVarZzm = zzfuj.zzm(zzfutVarZzb, zzftqVar, zzfuuVar);
            if (zzckqVar != null) {
                zzfutVarZzb.zzc(zzckqVar, zzfuuVar);
            }
            zzbzq.zza(zzfutVarZzm, "ConfigLoader.maybeFetchNewAppSettings");
        } catch (Exception e4) {
            zzbza.zzh("Error requesting application settings", e4);
            zzfecVarZza.zzg(e4);
            zzfecVarZza.zzf(false);
            zzfepVar.zzb(zzfecVarZza.zzl());
        }
    }
}
