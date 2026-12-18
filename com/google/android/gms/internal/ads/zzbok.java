package com.google.android.gms.internal.ads;

import ab.c0;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import oa.s;
import wa.h2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbok extends zzbnt {
    private final c0 zza;

    public zzbok(c0 c0Var) {
        this.zza = c0Var;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final boolean zzA() {
        return this.zza.getOverrideClickHandling();
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final boolean zzB() {
        return this.zza.getOverrideImpressionRecording();
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final double zze() {
        if (this.zza.getStarRating() != null) {
            return this.zza.getStarRating().doubleValue();
        }
        return -1.0d;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final float zzf() {
        return this.zza.getMediaContentAspectRatio();
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final float zzg() {
        return this.zza.getCurrentTime();
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final float zzh() {
        return this.zza.getDuration();
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final Bundle zzi() {
        return this.zza.getExtras();
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final h2 zzj() {
        h2 h2Var;
        if (this.zza.zzb() == null) {
            return null;
        }
        s sVarZzb = this.zza.zzb();
        synchronized (sVarZzb.f15070a) {
            h2Var = sVarZzb.f15071b;
        }
        return h2Var;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final zzbdp zzk() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final zzbdx zzl() {
        ra.c icon = this.zza.getIcon();
        if (icon != null) {
            return new zzbdj(icon.getDrawable(), icon.getUri(), icon.getScale(), icon.zzb(), icon.zza());
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final sb.a zzm() {
        View adChoicesContent = this.zza.getAdChoicesContent();
        if (adChoicesContent == null) {
            return null;
        }
        return new sb.b(adChoicesContent);
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final sb.a zzn() {
        View viewZza = this.zza.zza();
        if (viewZza == null) {
            return null;
        }
        return new sb.b(viewZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final sb.a zzo() {
        Object objZzc = this.zza.zzc();
        if (objZzc == null) {
            return null;
        }
        return new sb.b(objZzc);
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final String zzp() {
        return this.zza.getAdvertiser();
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final String zzq() {
        return this.zza.getBody();
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final String zzr() {
        return this.zza.getCallToAction();
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final String zzs() {
        return this.zza.getHeadline();
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final String zzt() {
        return this.zza.getPrice();
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final String zzu() {
        return this.zza.getStore();
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final List zzv() {
        List<ra.c> images = this.zza.getImages();
        ArrayList arrayList = new ArrayList();
        if (images != null) {
            for (ra.c cVar : images) {
                arrayList.add(new zzbdj(cVar.getDrawable(), cVar.getUri(), cVar.getScale(), cVar.zzb(), cVar.zza()));
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final void zzw(sb.a aVar) {
        this.zza.handleClick((View) sb.b.I(aVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final void zzx() {
        this.zza.recordImpression();
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final void zzy(sb.a aVar, sb.a aVar2, sb.a aVar3) {
        this.zza.trackViews((View) sb.b.I(aVar), (HashMap) sb.b.I(aVar2), (HashMap) sb.b.I(aVar3));
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final void zzz(sb.a aVar) {
        this.zza.untrackView((View) sb.b.I(aVar));
    }
}
