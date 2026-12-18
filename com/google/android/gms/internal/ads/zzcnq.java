package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcnq implements zzatf {
    private zzcei zza;
    private final Executor zzb;
    private final zzcnc zzc;
    private final qb.c zzd;
    private boolean zze = false;
    private boolean zzf = false;
    private final zzcnf zzg = new zzcnf();

    public zzcnq(Executor executor, zzcnc zzcncVar, qb.c cVar) {
        this.zzb = executor;
        this.zzc = zzcncVar;
        this.zzd = cVar;
    }

    private final void zzg() {
        try {
            final JSONObject jSONObjectZzb = this.zzc.zzb(this.zzg);
            if (this.zza != null) {
                this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcnp
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zzd(jSONObjectZzb);
                    }
                });
            }
        } catch (JSONException e4) {
            x0.b("Failed to call video active view js", e4);
        }
    }

    public final void zza() {
        this.zze = false;
    }

    public final void zzb() {
        this.zze = true;
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzatf
    public final void zzc(zzate zzateVar) {
        zzcnf zzcnfVar = this.zzg;
        zzcnfVar.zza = this.zzf ? false : zzateVar.zzj;
        zzcnfVar.zzd = this.zzd.a();
        this.zzg.zzf = zzateVar;
        if (this.zze) {
            zzg();
        }
    }

    public final /* synthetic */ void zzd(JSONObject jSONObject) {
        this.zza.zzl("AFMA_updateActiveView", jSONObject);
    }

    public final void zze(boolean z10) {
        this.zzf = z10;
    }

    public final void zzf(zzcei zzceiVar) {
        this.zza = zzceiVar;
    }
}
