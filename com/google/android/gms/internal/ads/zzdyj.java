package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.ads.AdSDKNotificationListener;
import java.util.regex.Pattern;
import va.q;
import wa.r2;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdyj implements zzczg, wa.a, zzcvi, zzcus {
    private final Context zza;
    private final zzezm zzb;
    private final zzeyo zzc;
    private final zzeyc zzd;
    private final zzeaf zze;
    private Boolean zzf;
    private final boolean zzg = ((Boolean) u.d.f17802c.zzb(zzbar.zzgt)).booleanValue();
    private final zzfdk zzh;
    private final String zzi;

    public zzdyj(Context context, zzezm zzezmVar, zzeyo zzeyoVar, zzeyc zzeycVar, zzeaf zzeafVar, zzfdk zzfdkVar, String str) {
        this.zza = context;
        this.zzb = zzezmVar;
        this.zzc = zzeyoVar;
        this.zzd = zzeycVar;
        this.zze = zzeafVar;
        this.zzh = zzfdkVar;
        this.zzi = str;
    }

    private final zzfdj zzf(String str) {
        zzfdj zzfdjVarZzb = zzfdj.zzb(str);
        zzfdjVarZzb.zzh(this.zzc, null);
        zzfdjVarZzb.zzf(this.zzd);
        zzfdjVarZzb.zza("request_id", this.zzi);
        if (!this.zzd.zzu.isEmpty()) {
            zzfdjVarZzb.zza("ancn", (String) this.zzd.zzu.get(0));
        }
        if (this.zzd.zzaj) {
            q qVar = q.B;
            zzfdjVarZzb.zza("device_connectivity", true != qVar.f17163g.zzx(this.zza) ? "offline" : "online");
            qVar.f17166j.getClass();
            zzfdjVarZzb.zza("event_timestamp", String.valueOf(System.currentTimeMillis()));
            zzfdjVarZzb.zza("offline_ad", "1");
        }
        return zzfdjVarZzb;
    }

    private final void zzg(zzfdj zzfdjVar) {
        if (!this.zzd.zzaj) {
            this.zzh.zzb(zzfdjVar);
            return;
        }
        String strZza = this.zzh.zza(zzfdjVar);
        q.B.f17166j.getClass();
        this.zze.zzd(new zzeah(System.currentTimeMillis(), this.zzc.zzb.zzb.zzb, strZza, 2));
    }

    private final boolean zzh() {
        if (this.zzf == null) {
            synchronized (this) {
                try {
                    if (this.zzf == null) {
                        String str = (String) u.d.f17802c.zzb(zzbar.zzbm);
                        h1 h1Var = q.B.f17160c;
                        String strA = h1.A(this.zza);
                        boolean zMatches = false;
                        if (str != null) {
                            try {
                                zMatches = Pattern.matches(str, strA);
                            } catch (RuntimeException e4) {
                                q.B.f17163g.zzu(e4, "CsiActionsListener.isPatternMatched");
                            }
                        }
                        this.zzf = Boolean.valueOf(zMatches);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.zzf.booleanValue();
    }

    @Override // wa.a
    public final void onAdClicked() {
        if (this.zzd.zzaj) {
            zzg(zzf("click"));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcus
    public final void zza(r2 r2Var) {
        r2 r2Var2;
        if (this.zzg) {
            int i10 = r2Var.f17767a;
            if (r2Var.f17769c.equals("com.google.android.gms.ads") && (r2Var2 = r2Var.d) != null && !r2Var2.f17769c.equals("com.google.android.gms.ads")) {
                r2Var = r2Var.d;
                i10 = r2Var.f17767a;
            }
            String strZza = this.zzb.zza(r2Var.f17768b);
            zzfdj zzfdjVarZzf = zzf("ifts");
            zzfdjVarZzf.zza("reason", "adapter");
            if (i10 >= 0) {
                zzfdjVarZzf.zza("arec", String.valueOf(i10));
            }
            if (strZza != null) {
                zzfdjVarZzf.zza("areec", strZza);
            }
            this.zzh.zzb(zzfdjVarZzf);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcus
    public final void zzb() {
        if (this.zzg) {
            zzfdk zzfdkVar = this.zzh;
            zzfdj zzfdjVarZzf = zzf("ifts");
            zzfdjVarZzf.zza("reason", "blocked");
            zzfdkVar.zzb(zzfdjVarZzf);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcus
    public final void zzc(zzded zzdedVar) {
        if (this.zzg) {
            zzfdj zzfdjVarZzf = zzf("ifts");
            zzfdjVarZzf.zza("reason", "exception");
            if (!TextUtils.isEmpty(zzdedVar.getMessage())) {
                zzfdjVarZzf.zza("msg", zzdedVar.getMessage());
            }
            this.zzh.zzb(zzfdjVarZzf);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzczg
    public final void zzd() {
        if (zzh()) {
            this.zzh.zzb(zzf("adapter_shown"));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzczg
    public final void zze() {
        if (zzh()) {
            this.zzh.zzb(zzf("adapter_impression"));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcvi
    public final void zzl() {
        if (zzh() || this.zzd.zzaj) {
            zzg(zzf(AdSDKNotificationListener.IMPRESSION_EVENT));
        }
    }
}
