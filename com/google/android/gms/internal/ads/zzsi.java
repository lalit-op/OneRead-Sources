package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzsi implements zzfg {
    private final zzfg zza;
    private final int zzb;
    private final zzsh zzc;
    private final byte[] zzd;
    private int zze;

    public zzsi(zzfg zzfgVar, int i10, zzsh zzshVar) {
        zzdl.zzd(i10 > 0);
        this.zza = zzfgVar;
        this.zzb = i10;
        this.zzc = zzshVar;
        this.zzd = new byte[1];
        this.zze = i10;
    }

    @Override // com.google.android.gms.internal.ads.zzr
    public final int zza(byte[] bArr, int i10, int i11) {
        int i12 = this.zze;
        if (i12 == 0) {
            int i13 = 0;
            if (this.zza.zza(this.zzd, 0, 1) != -1) {
                int i14 = (this.zzd[0] & FunctionEval.FunctionID.EXTERNAL_FUNC) << 4;
                if (i14 != 0) {
                    byte[] bArr2 = new byte[i14];
                    int i15 = i14;
                    while (i15 > 0) {
                        int iZza = this.zza.zza(bArr2, i13, i15);
                        if (iZza != -1) {
                            i13 += iZza;
                            i15 -= iZza;
                        }
                    }
                    while (i14 > 0) {
                        int i16 = i14 - 1;
                        if (bArr2[i16] != 0) {
                            break;
                        }
                        i14 = i16;
                    }
                    if (i14 > 0) {
                        this.zzc.zza(new zzen(bArr2, i14));
                    }
                }
                i12 = this.zzb;
                this.zze = i12;
            }
            return -1;
        }
        int iZza2 = this.zza.zza(bArr, i10, Math.min(i12, i11));
        if (iZza2 != -1) {
            this.zze -= iZza2;
        }
        return iZza2;
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final long zzb(zzfl zzflVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final Uri zzc() {
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final void zzd() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final Map zze() {
        return this.zza.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final void zzf(zzgi zzgiVar) {
        zzgiVar.getClass();
        this.zza.zzf(zzgiVar);
    }
}
