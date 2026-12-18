package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdqm {
    private final zzbim zza;

    public zzdqm(zzbim zzbimVar) {
        this.zza = zzbimVar;
    }

    private final void zzs(zzdql zzdqlVar) {
        String strZza = zzdql.zza(zzdqlVar);
        zzbza.zzi("Dispatching AFMA event on publisher webview: ".concat(strZza));
        this.zza.zzb(strZza);
    }

    public final void zza() {
        zzs(new zzdql("initialize", null));
    }

    public final void zzb(long j10) {
        zzdql zzdqlVar = new zzdql("interstitial", null);
        zzdqlVar.zza = Long.valueOf(j10);
        zzdqlVar.zzc = "onAdClicked";
        this.zza.zzb(zzdql.zza(zzdqlVar));
    }

    public final void zzc(long j10) {
        zzdql zzdqlVar = new zzdql("interstitial", null);
        zzdqlVar.zza = Long.valueOf(j10);
        zzdqlVar.zzc = "onAdClosed";
        zzs(zzdqlVar);
    }

    public final void zzd(long j10, int i10) {
        zzdql zzdqlVar = new zzdql("interstitial", null);
        zzdqlVar.zza = Long.valueOf(j10);
        zzdqlVar.zzc = "onAdFailedToLoad";
        zzdqlVar.zzd = Integer.valueOf(i10);
        zzs(zzdqlVar);
    }

    public final void zze(long j10) {
        zzdql zzdqlVar = new zzdql("interstitial", null);
        zzdqlVar.zza = Long.valueOf(j10);
        zzdqlVar.zzc = "onAdLoaded";
        zzs(zzdqlVar);
    }

    public final void zzf(long j10) {
        zzdql zzdqlVar = new zzdql("interstitial", null);
        zzdqlVar.zza = Long.valueOf(j10);
        zzdqlVar.zzc = "onNativeAdObjectNotAvailable";
        zzs(zzdqlVar);
    }

    public final void zzg(long j10) {
        zzdql zzdqlVar = new zzdql("interstitial", null);
        zzdqlVar.zza = Long.valueOf(j10);
        zzdqlVar.zzc = "onAdOpened";
        zzs(zzdqlVar);
    }

    public final void zzh(long j10) {
        zzdql zzdqlVar = new zzdql("creation", null);
        zzdqlVar.zza = Long.valueOf(j10);
        zzdqlVar.zzc = "nativeObjectCreated";
        zzs(zzdqlVar);
    }

    public final void zzi(long j10) {
        zzdql zzdqlVar = new zzdql("creation", null);
        zzdqlVar.zza = Long.valueOf(j10);
        zzdqlVar.zzc = "nativeObjectNotCreated";
        zzs(zzdqlVar);
    }

    public final void zzj(long j10) {
        zzdql zzdqlVar = new zzdql("rewarded", null);
        zzdqlVar.zza = Long.valueOf(j10);
        zzdqlVar.zzc = "onAdClicked";
        zzs(zzdqlVar);
    }

    public final void zzk(long j10) {
        zzdql zzdqlVar = new zzdql("rewarded", null);
        zzdqlVar.zza = Long.valueOf(j10);
        zzdqlVar.zzc = "onRewardedAdClosed";
        zzs(zzdqlVar);
    }

    public final void zzl(long j10, zzbut zzbutVar) {
        zzdql zzdqlVar = new zzdql("rewarded", null);
        zzdqlVar.zza = Long.valueOf(j10);
        zzdqlVar.zzc = "onUserEarnedReward";
        zzdqlVar.zze = zzbutVar.zzf();
        zzdqlVar.zzf = Integer.valueOf(zzbutVar.zze());
        zzs(zzdqlVar);
    }

    public final void zzm(long j10, int i10) {
        zzdql zzdqlVar = new zzdql("rewarded", null);
        zzdqlVar.zza = Long.valueOf(j10);
        zzdqlVar.zzc = "onRewardedAdFailedToLoad";
        zzdqlVar.zzd = Integer.valueOf(i10);
        zzs(zzdqlVar);
    }

    public final void zzn(long j10, int i10) {
        zzdql zzdqlVar = new zzdql("rewarded", null);
        zzdqlVar.zza = Long.valueOf(j10);
        zzdqlVar.zzc = "onRewardedAdFailedToShow";
        zzdqlVar.zzd = Integer.valueOf(i10);
        zzs(zzdqlVar);
    }

    public final void zzo(long j10) {
        zzdql zzdqlVar = new zzdql("rewarded", null);
        zzdqlVar.zza = Long.valueOf(j10);
        zzdqlVar.zzc = "onAdImpression";
        zzs(zzdqlVar);
    }

    public final void zzp(long j10) {
        zzdql zzdqlVar = new zzdql("rewarded", null);
        zzdqlVar.zza = Long.valueOf(j10);
        zzdqlVar.zzc = "onRewardedAdLoaded";
        zzs(zzdqlVar);
    }

    public final void zzq(long j10) {
        zzdql zzdqlVar = new zzdql("rewarded", null);
        zzdqlVar.zza = Long.valueOf(j10);
        zzdqlVar.zzc = "onNativeAdObjectNotAvailable";
        zzs(zzdqlVar);
    }

    public final void zzr(long j10) {
        zzdql zzdqlVar = new zzdql("rewarded", null);
        zzdqlVar.zza = Long.valueOf(j10);
        zzdqlVar.zzc = "onRewardedAdOpened";
        zzs(zzdqlVar);
    }
}
