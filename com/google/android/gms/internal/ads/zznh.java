package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zznh {
    final /* synthetic */ zzni zza;
    private final String zzb;
    private int zzc;
    private long zzd;
    private zzss zze;
    private boolean zzf;
    private boolean zzg;

    public zznh(zzni zzniVar, String str, int i10, zzss zzssVar) {
        this.zza = zzniVar;
        this.zzb = str;
        this.zzc = i10;
        this.zzd = zzssVar == null ? -1L : zzssVar.zzd;
        if (zzssVar == null || !zzssVar.zzb()) {
            return;
        }
        this.zze = zzssVar;
    }

    public final void zzg(int i10, zzss zzssVar) {
        if (this.zzd == -1 && i10 == this.zzc && zzssVar != null) {
            this.zzd = zzssVar.zzd;
        }
    }

    public final boolean zzj(int i10, zzss zzssVar) {
        if (zzssVar == null) {
            return i10 == this.zzc;
        }
        zzss zzssVar2 = this.zze;
        if (zzssVar2 == null) {
            return !zzssVar.zzb() && zzssVar.zzd == this.zzd;
        }
        return zzssVar.zzd == zzssVar2.zzd && zzssVar.zzb == zzssVar2.zzb && zzssVar.zzc == zzssVar2.zzc;
    }

    public final boolean zzk(zzlc zzlcVar) {
        zzss zzssVar = zzlcVar.zzd;
        if (zzssVar == null) {
            return this.zzc != zzlcVar.zzc;
        }
        long j10 = this.zzd;
        if (j10 == -1) {
            return false;
        }
        if (zzssVar.zzd > j10) {
            return true;
        }
        if (this.zze == null) {
            return false;
        }
        int iZza = zzlcVar.zzb.zza(zzssVar.zza);
        int iZza2 = zzlcVar.zzb.zza(this.zze.zza);
        zzss zzssVar2 = zzlcVar.zzd;
        if (zzssVar2.zzd < this.zze.zzd || iZza < iZza2) {
            return false;
        }
        if (iZza > iZza2) {
            return true;
        }
        boolean zZzb = zzssVar2.zzb();
        zzss zzssVar3 = zzlcVar.zzd;
        if (!zZzb) {
            int i10 = zzssVar3.zze;
            return i10 == -1 || i10 > this.zze.zzb;
        }
        int i11 = zzssVar3.zzb;
        int i12 = zzssVar3.zzc;
        zzss zzssVar4 = this.zze;
        int i13 = zzssVar4.zzb;
        if (i11 <= i13) {
            return i11 == i13 && i12 > zzssVar4.zzc;
        }
        return true;
    }

    public final boolean zzl(zzcn zzcnVar, zzcn zzcnVar2) {
        int i10 = this.zzc;
        if (i10 < zzcnVar.zzc()) {
            zzcnVar.zze(i10, this.zza.zzc, 0L);
            int i11 = this.zza.zzc.zzo;
            while (true) {
                if (i11 > this.zza.zzc.zzp) {
                    i10 = -1;
                    break;
                }
                int iZza = zzcnVar2.zza(zzcnVar.zzf(i11));
                if (iZza != -1) {
                    i10 = zzcnVar2.zzd(iZza, this.zza.zzd, false).zzd;
                    break;
                }
                i11++;
            }
        } else if (i10 >= zzcnVar2.zzc()) {
            i10 = -1;
            break;
        }
        this.zzc = i10;
        if (i10 == -1) {
            return false;
        }
        zzss zzssVar = this.zze;
        return zzssVar == null || zzcnVar2.zza(zzssVar.zza) != -1;
    }
}
