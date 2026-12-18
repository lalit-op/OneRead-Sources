package com.google.android.gms.internal.ads;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
final class zztq implements zzxc, zzsh {
    final /* synthetic */ zztv zza;
    private final Uri zzc;
    private final zzgh zzd;
    private final zztl zze;
    private final zzzx zzf;
    private final zzdo zzg;
    private volatile boolean zzi;
    private long zzk;
    private zzabb zzm;
    private boolean zzn;
    private final zzaau zzh = new zzaau();
    private boolean zzj = true;
    private final long zzb = zzsj.zza();
    private zzfl zzl = zzi(0);

    public zztq(zztv zztvVar, Uri uri, zzfg zzfgVar, zztl zztlVar, zzzx zzzxVar, zzdo zzdoVar) {
        this.zza = zztvVar;
        this.zzc = uri;
        this.zzd = new zzgh(zzfgVar);
        this.zze = zztlVar;
        this.zzf = zzzxVar;
        this.zzg = zzdoVar;
    }

    public static /* bridge */ /* synthetic */ void zzf(zztq zztqVar, long j10, long j11) {
        zztqVar.zzh.zza = j10;
        zztqVar.zzk = j11;
        zztqVar.zzj = true;
        zztqVar.zzn = false;
    }

    private final zzfl zzi(long j10) {
        zzfj zzfjVar = new zzfj();
        zzfjVar.zzd(this.zzc);
        zzfjVar.zzc(j10);
        zzfjVar.zza(6);
        zzfjVar.zzb(zztv.zzb);
        return zzfjVar.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzsh
    public final void zza(zzen zzenVar) {
        long jMax = !this.zzn ? this.zzk : Math.max(zztv.zzq(this.zza, true), this.zzk);
        int iZza = zzenVar.zza();
        zzabb zzabbVar = this.zzm;
        zzabbVar.getClass();
        zzaaz.zzb(zzabbVar, zzenVar, iZza);
        zzabbVar.zzs(jMax, 1, iZza, 0, null);
        this.zzn = true;
    }

    @Override // com.google.android.gms.internal.ads.zzxc
    public final void zzg() {
        this.zzi = true;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x01c5 */
    @Override // com.google.android.gms.internal.ads.zzxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzh() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 524
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztq.zzh():void");
    }
}
