package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import java.util.List;
import t3.h;
import va.q;
import wa.h2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdkn extends zzbeq {
    private final Context zza;
    private final zzdgi zzb;
    private zzdhi zzc;
    private zzdgd zzd;

    public zzdkn(Context context, zzdgi zzdgiVar, zzdhi zzdhiVar, zzdgd zzdgdVar) {
        this.zza = context;
        this.zzb = zzdgiVar;
        this.zzc = zzdhiVar;
        this.zzd = zzdgdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final h2 zze() {
        return this.zzb.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final zzbdu zzf() {
        return this.zzd.zzc().zza();
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final zzbdx zzg(String str) {
        return (zzbdx) this.zzb.zzh().getOrDefault(str, null);
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final sb.a zzh() {
        return new sb.b(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final String zzi() {
        return this.zzb.zzz();
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final String zzj(String str) {
        return (String) this.zzb.zzi().getOrDefault(str, null);
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final List zzk() {
        h hVarZzh = this.zzb.zzh();
        h hVarZzi = this.zzb.zzi();
        String[] strArr = new String[hVarZzh.f16212c + hVarZzi.f16212c];
        int i10 = 0;
        for (int i11 = 0; i11 < hVarZzh.f16212c; i11++) {
            strArr[i10] = (String) hVarZzh.h(i11);
            i10++;
        }
        for (int i12 = 0; i12 < hVarZzi.f16212c; i12++) {
            strArr[i10] = (String) hVarZzi.h(i12);
            i10++;
        }
        return Arrays.asList(strArr);
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final void zzl() {
        zzdgd zzdgdVar = this.zzd;
        if (zzdgdVar != null) {
            zzdgdVar.zzb();
        }
        this.zzd = null;
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final void zzm() {
        String strZzB = this.zzb.zzB();
        if ("Google".equals(strZzB)) {
            zzbza.zzj("Illegal argument specified for omid partner name.");
            return;
        }
        if (TextUtils.isEmpty(strZzB)) {
            zzbza.zzj("Not starting OMID session. OM partner name has not been configured.");
            return;
        }
        zzdgd zzdgdVar = this.zzd;
        if (zzdgdVar != null) {
            zzdgdVar.zzt(strZzB, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final void zzn(String str) {
        zzdgd zzdgdVar = this.zzd;
        if (zzdgdVar != null) {
            zzdgdVar.zzE(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final void zzo() {
        zzdgd zzdgdVar = this.zzd;
        if (zzdgdVar != null) {
            zzdgdVar.zzH();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final void zzp(sb.a aVar) {
        zzdgd zzdgdVar;
        Object objI = sb.b.I(aVar);
        if (!(objI instanceof View) || this.zzb.zzu() == null || (zzdgdVar = this.zzd) == null) {
            return;
        }
        zzdgdVar.zzI((View) objI);
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final boolean zzq() {
        zzdgd zzdgdVar = this.zzd;
        return (zzdgdVar == null || zzdgdVar.zzV()) && this.zzb.zzq() != null && this.zzb.zzr() == null;
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final boolean zzr(sb.a aVar) {
        zzdhi zzdhiVar;
        Object objI = sb.b.I(aVar);
        if (!(objI instanceof ViewGroup) || (zzdhiVar = this.zzc) == null || !zzdhiVar.zzf((ViewGroup) objI)) {
            return false;
        }
        this.zzb.zzr().zzao(new zzdkm(this));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final boolean zzs() {
        sb.a aVarZzu = this.zzb.zzu();
        if (aVarZzu == null) {
            zzbza.zzj("Trying to start OMID session before creation.");
            return false;
        }
        q.B.f17178w.zzd(aVarZzu);
        if (this.zzb.zzq() == null) {
            return true;
        }
        this.zzb.zzq().zzd("onSdkLoaded", new t3.b());
        return true;
    }
}
