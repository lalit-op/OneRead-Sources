package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzarw extends zzasm {
    private final zzaqp zzi;

    public zzarw(zzaqx zzaqxVar, String str, String str2, zzamv zzamvVar, int i10, int i11, zzaqp zzaqpVar) {
        super(zzaqxVar, "E/THkPkgF+0BLHsbSftuamH1/Y9ilZlsoBNC4vnGArx/OuP8nuKuPE26WAshquqV", "JjKXzosN///CnCEigOfT12TbYoIG/MWslFVGA2m/k1w=", zzamvVar, i10, 94);
        this.zzi = zzaqpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzasm
    public final void zza() {
        int iIntValue = ((Integer) this.zzf.invoke(null, this.zzi.zza())).intValue();
        synchronized (this.zze) {
            this.zze.zzae(zzanj.zza(iIntValue));
        }
    }
}
