package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import javax.annotation.concurrent.GuardedBy;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcpz implements zzcwc, zzcvi {
    private final Context zza;
    private final zzcei zzb;
    private final zzeyc zzc;
    private final zzbzg zzd;

    @GuardedBy("this")
    private sb.a zze;

    @GuardedBy("this")
    private boolean zzf;

    public zzcpz(Context context, zzcei zzceiVar, zzeyc zzeycVar, zzbzg zzbzgVar) {
        this.zza = context;
        this.zzb = zzceiVar;
        this.zzc = zzeycVar;
        this.zzd = zzbzgVar;
    }

    private final synchronized void zza() {
        zzear zzearVar;
        zzeas zzeasVar;
        if (this.zzc.zzU) {
            if (this.zzb == null) {
                return;
            }
            q qVar = q.B;
            if (qVar.f17178w.zze(this.zza)) {
                zzbzg zzbzgVar = this.zzd;
                String str = zzbzgVar.zzb + "." + zzbzgVar.zzc;
                String strZza = this.zzc.zzW.zza();
                if (this.zzc.zzW.zzb() == 1) {
                    zzearVar = zzear.VIDEO;
                    zzeasVar = zzeas.DEFINED_BY_JAVASCRIPT;
                } else {
                    zzearVar = zzear.HTML_DISPLAY;
                    zzeasVar = this.zzc.zzf == 1 ? zzeas.ONE_PIXEL : zzeas.BEGIN_TO_RENDER;
                }
                sb.a aVarZza = qVar.f17178w.zza(str, this.zzb.zzG(), "", "javascript", strZza, zzeasVar, zzearVar, this.zzc.zzam);
                this.zze = aVarZza;
                Object obj = this.zzb;
                if (aVarZza != null) {
                    qVar.f17178w.zzc(aVarZza, (View) obj);
                    this.zzb.zzap(this.zze);
                    qVar.f17178w.zzd(this.zze);
                    this.zzf = true;
                    this.zzb.zzd("onSdkLoaded", new t3.b());
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcvi
    public final synchronized void zzl() {
        zzcei zzceiVar;
        if (!this.zzf) {
            zza();
        }
        if (!this.zzc.zzU || this.zze == null || (zzceiVar = this.zzb) == null) {
            return;
        }
        zzceiVar.zzd("onSdkImpression", new t3.b());
    }

    @Override // com.google.android.gms.internal.ads.zzcwc
    public final synchronized void zzn() {
        if (this.zzf) {
            return;
        }
        zza();
    }
}
