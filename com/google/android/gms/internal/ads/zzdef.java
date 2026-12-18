package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import va.q;
import wa.u;
import xa.k;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdef implements zzcwc, k, zzcvi {
    sb.a zza;
    private final Context zzb;
    private final zzcei zzc;
    private final zzeyc zzd;
    private final zzbzg zze;
    private final zzawo zzf;

    public zzdef(Context context, zzcei zzceiVar, zzeyc zzeycVar, zzbzg zzbzgVar, zzawo zzawoVar) {
        this.zzb = context;
        this.zzc = zzceiVar;
        this.zzd = zzeycVar;
        this.zze = zzbzgVar;
        this.zzf = zzawoVar;
    }

    @Override // xa.k
    public final void zzb() {
        if (this.zza == null || this.zzc == null) {
            return;
        }
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzeH)).booleanValue()) {
            return;
        }
        this.zzc.zzd("onSdkImpression", new t3.b());
    }

    @Override // xa.k
    public final void zzbF() {
    }

    @Override // xa.k
    public final void zzbo() {
    }

    @Override // xa.k
    public final void zzby() {
    }

    @Override // xa.k
    public final void zze() {
    }

    @Override // xa.k
    public final void zzf(int i10) {
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzcvi
    public final void zzl() {
        if (this.zza == null || this.zzc == null) {
            return;
        }
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzeH)).booleanValue()) {
            this.zzc.zzd("onSdkImpression", new t3.b());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwc
    public final void zzn() {
        zzeas zzeasVar;
        zzear zzearVar;
        zzawo zzawoVar = this.zzf;
        if ((zzawoVar == zzawo.REWARD_BASED_VIDEO_AD || zzawoVar == zzawo.INTERSTITIAL || zzawoVar == zzawo.APP_OPEN) && this.zzd.zzU && this.zzc != null) {
            q qVar = q.B;
            if (qVar.f17178w.zze(this.zzb)) {
                zzbzg zzbzgVar = this.zze;
                String str = zzbzgVar.zzb + "." + zzbzgVar.zzc;
                String strZza = this.zzd.zzW.zza();
                if (this.zzd.zzW.zzb() == 1) {
                    zzearVar = zzear.VIDEO;
                    zzeasVar = zzeas.DEFINED_BY_JAVASCRIPT;
                } else {
                    zzeasVar = this.zzd.zzZ == 2 ? zzeas.UNSPECIFIED : zzeas.BEGIN_TO_RENDER;
                    zzearVar = zzear.HTML_DISPLAY;
                }
                sb.a aVarZza = qVar.f17178w.zza(str, this.zzc.zzG(), "", "javascript", strZza, zzeasVar, zzearVar, this.zzd.zzam);
                this.zza = aVarZza;
                if (aVarZza != null) {
                    View view = (View) this.zzc;
                    zzeap zzeapVar = qVar.f17178w;
                    zzeapVar.zzc(aVarZza, view);
                    this.zzc.zzap(this.zza);
                    zzeapVar.zzd(this.zza);
                    this.zzc.zzd("onSdkLoaded", new t3.b());
                }
            }
        }
    }
}
