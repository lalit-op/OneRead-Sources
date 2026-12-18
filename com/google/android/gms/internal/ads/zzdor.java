package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.ads.AdSDKNotificationListener;
import com.google.android.gms.ads.nonagon.signalgeneration.v;
import java.util.regex.Pattern;
import va.q;
import wa.r2;
import wa.u;
import wa.z3;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdor implements zzczg, wa.a, zzcvi, zzcus {
    private final Context zza;
    private final zzezm zzb;
    private final zzdpi zzc;
    private final zzeyo zzd;
    private final zzeyc zze;
    private final zzeaf zzf;
    private Boolean zzg;
    private final boolean zzh = ((Boolean) u.d.f17802c.zzb(zzbar.zzgt)).booleanValue();

    public zzdor(Context context, zzezm zzezmVar, zzdpi zzdpiVar, zzeyo zzeyoVar, zzeyc zzeycVar, zzeaf zzeafVar) {
        this.zza = context;
        this.zzb = zzezmVar;
        this.zzc = zzdpiVar;
        this.zzd = zzeyoVar;
        this.zze = zzeycVar;
        this.zzf = zzeafVar;
    }

    private final zzdph zzf(String str) {
        zzdph zzdphVarZza = this.zzc.zza();
        zzdphVarZza.zze(this.zzd.zzb.zzb);
        zzdphVarZza.zzd(this.zze);
        zzdphVarZza.zzb("action", str);
        if (!this.zze.zzu.isEmpty()) {
            zzdphVarZza.zzb("ancn", (String) this.zze.zzu.get(0));
        }
        if (this.zze.zzaj) {
            q qVar = q.B;
            zzdphVarZza.zzb("device_connectivity", true != qVar.f17163g.zzx(this.zza) ? "offline" : "online");
            qVar.f17166j.getClass();
            zzdphVarZza.zzb("event_timestamp", String.valueOf(System.currentTimeMillis()));
            zzdphVarZza.zzb("offline_ad", "1");
        }
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzgC)).booleanValue()) {
            boolean z10 = v.d(this.zzd.zza.zza) != 1;
            zzdphVarZza.zzb("scar", String.valueOf(z10));
            if (z10) {
                z3 z3Var = this.zzd.zza.zza.zzd;
                zzdphVarZza.zzc("ragent", z3Var.f17838p);
                zzdphVarZza.zzc("rtype", v.a(v.b(z3Var)));
            }
        }
        return zzdphVarZza;
    }

    private final void zzg(zzdph zzdphVar) {
        if (!this.zze.zzaj) {
            zzdphVar.zzg();
            return;
        }
        String strZzf = zzdphVar.zzf();
        q.B.f17166j.getClass();
        this.zzf.zzd(new zzeah(System.currentTimeMillis(), this.zzd.zzb.zzb.zzb, strZzf, 2));
    }

    private final boolean zzh() {
        if (this.zzg == null) {
            synchronized (this) {
                try {
                    if (this.zzg == null) {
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
                        this.zzg = Boolean.valueOf(zMatches);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.zzg.booleanValue();
    }

    @Override // wa.a
    public final void onAdClicked() {
        if (this.zze.zzaj) {
            zzg(zzf("click"));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcus
    public final void zza(r2 r2Var) {
        r2 r2Var2;
        if (this.zzh) {
            zzdph zzdphVarZzf = zzf("ifts");
            zzdphVarZzf.zzb("reason", "adapter");
            int i10 = r2Var.f17767a;
            if (r2Var.f17769c.equals("com.google.android.gms.ads") && (r2Var2 = r2Var.d) != null && !r2Var2.f17769c.equals("com.google.android.gms.ads")) {
                r2Var = r2Var.d;
                i10 = r2Var.f17767a;
            }
            String str = r2Var.f17768b;
            if (i10 >= 0) {
                zzdphVarZzf.zzb("arec", String.valueOf(i10));
            }
            String strZza = this.zzb.zza(str);
            if (strZza != null) {
                zzdphVarZzf.zzb("areec", strZza);
            }
            zzdphVarZzf.zzg();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcus
    public final void zzb() {
        if (this.zzh) {
            zzdph zzdphVarZzf = zzf("ifts");
            zzdphVarZzf.zzb("reason", "blocked");
            zzdphVarZzf.zzg();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcus
    public final void zzc(zzded zzdedVar) {
        if (this.zzh) {
            zzdph zzdphVarZzf = zzf("ifts");
            zzdphVarZzf.zzb("reason", "exception");
            if (!TextUtils.isEmpty(zzdedVar.getMessage())) {
                zzdphVarZzf.zzb("msg", zzdedVar.getMessage());
            }
            zzdphVarZzf.zzg();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzczg
    public final void zzd() {
        if (zzh()) {
            zzf("adapter_shown").zzg();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzczg
    public final void zze() {
        if (zzh()) {
            zzf("adapter_impression").zzg();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcvi
    public final void zzl() {
        if (zzh() || this.zze.zzaj) {
            zzg(zzf(AdSDKNotificationListener.IMPRESSION_EVENT));
        }
    }
}
