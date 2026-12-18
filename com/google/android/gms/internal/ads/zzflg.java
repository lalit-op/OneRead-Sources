package com.google.android.gms.internal.ads;

import android.os.IBinder;

/* JADX INFO: loaded from: classes2.dex */
final class zzflg extends zzflz {
    private final IBinder zza;
    private final String zzb;
    private final int zzc;
    private final float zzd;
    private final int zze;
    private final String zzf;

    public /* synthetic */ zzflg(IBinder iBinder, boolean z10, String str, int i10, float f10, int i11, String str2, int i12, String str3, zzflf zzflfVar) {
        this.zza = iBinder;
        this.zzb = str;
        this.zzc = i10;
        this.zzd = f10;
        this.zze = i12;
        this.zzf = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzflz) {
            zzflz zzflzVar = (zzflz) obj;
            if (this.zza.equals(zzflzVar.zze())) {
                zzflzVar.zzi();
                String str = this.zzb;
                if (str != null ? str.equals(zzflzVar.zzg()) : zzflzVar.zzg() == null) {
                    if (this.zzc == zzflzVar.zzc() && Float.floatToIntBits(this.zzd) == Float.floatToIntBits(zzflzVar.zza())) {
                        zzflzVar.zzb();
                        zzflzVar.zzh();
                        if (this.zze == zzflzVar.zzd()) {
                            String str2 = this.zzf;
                            String strZzf = zzflzVar.zzf();
                            if (str2 != null ? str2.equals(strZzf) : strZzf == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        String str = this.zzb;
        int iHashCode2 = ((((((((((iHashCode * 1000003) ^ 1237) * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.zzc) * 1000003) ^ Float.floatToIntBits(this.zzd)) * 583896283) ^ this.zze) * 1000003;
        String str2 = this.zzf;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String string = this.zza.toString();
        String str = this.zzb;
        int i10 = this.zzc;
        float f10 = this.zzd;
        int i11 = this.zze;
        String str2 = this.zzf;
        StringBuilder sbL = a.a.l("OverlayDisplayShowRequest{windowToken=", string, ", stableSessionToken=false, appId=", str, ", layoutGravity=");
        sbL.append(i10);
        sbL.append(", layoutVerticalMargin=");
        sbL.append(f10);
        sbL.append(", displayMode=0, sessionToken=null, windowWidthPx=");
        sbL.append(i11);
        sbL.append(", adFieldEnifd=");
        sbL.append(str2);
        sbL.append("}");
        return sbL.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzflz
    public final float zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzflz
    public final int zzb() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzflz
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzflz
    public final int zzd() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzflz
    public final IBinder zze() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzflz
    public final String zzf() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzflz
    public final String zzg() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzflz
    public final String zzh() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzflz
    public final boolean zzi() {
        return false;
    }
}
