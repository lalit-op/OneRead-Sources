package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfe extends zzfa {
    private zzfl zza;
    private byte[] zzb;
    private int zzc;
    private int zzd;

    public zzfe() {
        super(false);
    }

    @Override // com.google.android.gms.internal.ads.zzr
    public final int zza(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.zzd;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        System.arraycopy(zzew.zzH(this.zzb), this.zzc, bArr, i10, iMin);
        this.zzc += iMin;
        this.zzd -= iMin;
        zzg(iMin);
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final long zzb(zzfl zzflVar) throws zzbu, zzfh {
        zzi(zzflVar);
        this.zza = zzflVar;
        Uri uri = zzflVar.zza;
        String scheme = uri.getScheme();
        zzdl.zze("data".equals(scheme), "Unsupported scheme: ".concat(String.valueOf(scheme)));
        String[] strArrZzah = zzew.zzah(uri.getSchemeSpecificPart(), ",");
        if (strArrZzah.length != 2) {
            throw zzbu.zzb("Unexpected URI format: ".concat(String.valueOf(uri)), null);
        }
        String str = strArrZzah[1];
        if (strArrZzah[0].contains(";base64")) {
            try {
                this.zzb = Base64.decode(str, 0);
            } catch (IllegalArgumentException e4) {
                throw zzbu.zzb("Error while parsing Base64 encoded string: ".concat(String.valueOf(str)), e4);
            }
        } else {
            this.zzb = zzew.zzab(URLDecoder.decode(str, zzfnh.zza.name()));
        }
        long j10 = zzflVar.zzf;
        int length = this.zzb.length;
        if (j10 > length) {
            this.zzb = null;
            throw new zzfh(2008);
        }
        int i10 = (int) j10;
        this.zzc = i10;
        int i11 = length - i10;
        this.zzd = i11;
        long j11 = zzflVar.zzg;
        if (j11 != -1) {
            this.zzd = (int) Math.min(i11, j11);
        }
        zzj(zzflVar);
        long j12 = zzflVar.zzg;
        return j12 != -1 ? j12 : this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final Uri zzc() {
        zzfl zzflVar = this.zza;
        if (zzflVar != null) {
            return zzflVar.zza;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final void zzd() {
        if (this.zzb != null) {
            this.zzb = null;
            zzh();
        }
        this.zza = null;
    }
}
