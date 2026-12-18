package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.Bundle;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbmv extends zzcfy {
    private final vb.a zza;

    public zzbmv(vb.a aVar) {
        this.zza = aVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final int zzb(String str) {
        return this.zza.f17181a.zza(str);
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final long zzc() {
        return this.zza.f17181a.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final Bundle zzd(Bundle bundle) {
        return this.zza.f17181a.zzc(bundle, true);
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final String zze() {
        return this.zza.f17181a.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final String zzf() {
        return this.zza.f17181a.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final String zzg() {
        return this.zza.f17181a.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final String zzh() {
        return this.zza.f17181a.zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final String zzi() {
        return this.zza.f17181a.zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final List zzj(String str, String str2) {
        return this.zza.f17181a.zzq(str, str2);
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final Map zzk(String str, String str2, boolean z10) {
        return this.zza.f17181a.zzr(str, str2, z10);
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final void zzl(String str) {
        this.zza.f17181a.zzv(str);
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final void zzm(String str, String str2, Bundle bundle) {
        this.zza.f17181a.zzw(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final void zzn(String str) {
        this.zza.f17181a.zzx(str);
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final void zzo(String str, String str2, Bundle bundle) {
        this.zza.f17181a.zzz(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final void zzp(Bundle bundle) {
        this.zza.f17181a.zzc(bundle, false);
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final void zzq(Bundle bundle) {
        this.zza.f17181a.zzE(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final void zzr(Bundle bundle) {
        this.zza.f17181a.zzF(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final void zzs(sb.a aVar, String str, String str2) {
        this.zza.f17181a.zzH(aVar != null ? (Activity) sb.b.I(aVar) : null, str, str2);
    }

    @Override // com.google.android.gms.internal.ads.zzcfz
    public final void zzt(String str, String str2, sb.a aVar) {
        this.zza.f17181a.zzO(str, str2, aVar != null ? sb.b.I(aVar) : null, true);
    }
}
