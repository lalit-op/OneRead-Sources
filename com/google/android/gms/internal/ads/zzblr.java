package com.google.android.gms.internal.ads;

import android.content.Context;
import javax.annotation.ParametersAreNonnullByDefault;
import va.q;
import ya.h1;
import ya.o0;
import ya.x;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzblr {
    private final Context zzb;
    private final String zzc;
    private final zzbzg zzd;
    private final zzfep zze;
    private final x zzf;
    private final x zzg;
    private zzblq zzh;
    private final Object zza = new Object();
    private int zzi = 1;

    public zzblr(Context context, zzbzg zzbzgVar, String str, x xVar, x xVar2, zzfep zzfepVar) {
        this.zzc = str;
        this.zzb = context.getApplicationContext();
        this.zzd = zzbzgVar;
        this.zze = zzfepVar;
        this.zzf = xVar;
        this.zzg = xVar2;
    }

    public final zzbll zzb(zzapw zzapwVar) {
        synchronized (this.zza) {
            synchronized (this.zza) {
                zzblq zzblqVar = this.zzh;
                if (zzblqVar != null && this.zzi == 0) {
                    zzblqVar.zzi(new zzbzw() { // from class: com.google.android.gms.internal.ads.zzbkw
                        @Override // com.google.android.gms.internal.ads.zzbzw
                        public final void zza(Object obj) {
                            this.zza.zzk((zzbkm) obj);
                        }
                    }, new zzbzu() { // from class: com.google.android.gms.internal.ads.zzbkx
                        @Override // com.google.android.gms.internal.ads.zzbzu
                        public final void zza() {
                        }
                    });
                }
            }
            zzblq zzblqVar2 = this.zzh;
            if (zzblqVar2 != null && zzblqVar2.zze() != -1) {
                int i10 = this.zzi;
                if (i10 == 0) {
                    return this.zzh.zza();
                }
                if (i10 != 1) {
                    return this.zzh.zza();
                }
                this.zzi = 2;
                zzd(null);
                return this.zzh.zza();
            }
            this.zzi = 2;
            zzblq zzblqVarZzd = zzd(null);
            this.zzh = zzblqVarZzd;
            return zzblqVarZzd.zza();
        }
    }

    public final zzblq zzd(zzapw zzapwVar) {
        zzfec zzfecVarZza = zzfeb.zza(this.zzb, 6);
        zzfecVarZza.zzh();
        final zzblq zzblqVar = new zzblq(this.zzg);
        final zzapw zzapwVar2 = null;
        zzbzn.zze.execute(new Runnable(zzapwVar2, zzblqVar) { // from class: com.google.android.gms.internal.ads.zzbky
            public final /* synthetic */ zzblq zzb;

            {
                this.zzb = zzblqVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzj(null, this.zzb);
            }
        });
        zzblqVar.zzi(new zzblg(this, zzblqVar, zzfecVarZza), new zzblh(this, zzblqVar, zzfecVarZza));
        return zzblqVar;
    }

    public final /* synthetic */ void zzi(zzblq zzblqVar, final zzbkm zzbkmVar) {
        synchronized (this.zza) {
            if (zzblqVar.zze() != -1 && zzblqVar.zze() != 1) {
                zzblqVar.zzg();
                zzbzn.zze.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzblb
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzbkmVar.zzc();
                    }
                });
                x0.a("Could not receive loaded message in a timely manner. Rejecting.");
            }
        }
    }

    public final void zzj(zzapw zzapwVar, zzblq zzblqVar) {
        try {
            zzbku zzbkuVar = new zzbku(this.zzb, this.zzd, null, null);
            zzbkuVar.zzk(new zzbla(this, zzblqVar, zzbkuVar));
            zzbkuVar.zzq("/jsLoaded", new zzblc(this, zzblqVar, zzbkuVar));
            o0 o0Var = new o0();
            zzbld zzbldVar = new zzbld(this, null, zzbkuVar, o0Var);
            o0Var.f19203a = zzbldVar;
            zzbkuVar.zzq("/requestReload", zzbldVar);
            if (this.zzc.endsWith(".js")) {
                zzbkuVar.zzh(this.zzc);
            } else if (this.zzc.startsWith("<html>")) {
                zzbkuVar.zzf(this.zzc);
            } else {
                zzbkuVar.zzg(this.zzc);
            }
            h1.f19160i.postDelayed(new zzblf(this, zzblqVar, zzbkuVar), 60000L);
        } catch (Throwable th2) {
            zzbza.zzh("Error creating webview.", th2);
            q.B.f17163g.zzu(th2, "SdkJavascriptFactory.loadJavascriptEngine");
            zzblqVar.zzg();
        }
    }

    public final /* synthetic */ void zzk(zzbkm zzbkmVar) {
        if (zzbkmVar.zzi()) {
            this.zzi = 1;
        }
    }
}
