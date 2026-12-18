package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaib implements zzahn {
    private final zzen zza;
    private final zzaan zzb;
    private final String zzc;
    private zzabb zzd;
    private String zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private boolean zzi;
    private long zzj;
    private int zzk;
    private long zzl;

    public zzaib() {
        this(null);
    }

    public zzaib(String str) {
        this.zzf = 0;
        zzen zzenVar = new zzen(4);
        this.zza = zzenVar;
        zzenVar.zzH()[0] = -1;
        this.zzb = new zzaan();
        this.zzl = -9223372036854775807L;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zza(zzen zzenVar) {
        zzdl.zzb(this.zzd);
        while (zzenVar.zza() > 0) {
            int i10 = this.zzf;
            if (i10 == 0) {
                byte[] bArrZzH = zzenVar.zzH();
                int iZzc = zzenVar.zzc();
                int iZzd = zzenVar.zzd();
                while (true) {
                    if (iZzc >= iZzd) {
                        zzenVar.zzF(iZzd);
                        break;
                    }
                    byte b10 = bArrZzH[iZzc];
                    boolean z10 = (b10 & 255) == 255;
                    boolean z11 = this.zzi && (b10 & 224) == 224;
                    this.zzi = z10;
                    if (z11) {
                        zzenVar.zzF(iZzc + 1);
                        this.zzi = false;
                        this.zza.zzH()[1] = bArrZzH[iZzc];
                        this.zzg = 2;
                        this.zzf = 1;
                        break;
                        break;
                    }
                    iZzc++;
                }
            } else if (i10 != 1) {
                int iMin = Math.min(zzenVar.zza(), this.zzk - this.zzg);
                this.zzd.zzq(zzenVar, iMin);
                int i11 = this.zzg + iMin;
                this.zzg = i11;
                int i12 = this.zzk;
                if (i11 >= i12) {
                    long j10 = this.zzl;
                    if (j10 != -9223372036854775807L) {
                        this.zzd.zzs(j10, 1, i12, 0, null);
                        this.zzl += this.zzj;
                    }
                    this.zzg = 0;
                    this.zzf = 0;
                }
            } else {
                int iMin2 = Math.min(zzenVar.zza(), 4 - this.zzg);
                zzenVar.zzB(this.zza.zzH(), this.zzg, iMin2);
                int i13 = this.zzg + iMin2;
                this.zzg = i13;
                if (i13 >= 4) {
                    this.zza.zzF(0);
                    if (!this.zzb.zza(this.zza.zze())) {
                        this.zzg = 0;
                        this.zzf = 1;
                        break;
                    }
                    zzaan zzaanVar = this.zzb;
                    this.zzk = zzaanVar.zzc;
                    if (!this.zzh) {
                        this.zzj = (((long) zzaanVar.zzg) * 1000000) / ((long) zzaanVar.zzd);
                        zzad zzadVar = new zzad();
                        zzadVar.zzH(this.zze);
                        zzadVar.zzS(this.zzb.zzb);
                        zzadVar.zzL(4096);
                        zzadVar.zzw(this.zzb.zze);
                        zzadVar.zzT(this.zzb.zzd);
                        zzadVar.zzK(this.zzc);
                        this.zzd.zzk(zzadVar.zzY());
                        this.zzh = true;
                    }
                    this.zza.zzF(0);
                    this.zzd.zzq(this.zza, 4);
                    this.zzf = 2;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzb(zzzx zzzxVar, zzaiz zzaizVar) {
        zzaizVar.zzc();
        this.zze = zzaizVar.zzb();
        this.zzd = zzzxVar.zzv(zzaizVar.zza(), 1);
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzd(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.zzl = j10;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zze() {
        this.zzf = 0;
        this.zzg = 0;
        this.zzi = false;
        this.zzl = -9223372036854775807L;
    }
}
