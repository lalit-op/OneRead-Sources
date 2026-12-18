package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzasb extends zzasm {
    public zzasb(zzaqx zzaqxVar, String str, String str2, zzamv zzamvVar, int i10, int i11) {
        super(zzaqxVar, "bXRNTWf8pTJMV81ptuODaUT8St7h/kbg9zRX7vuGaRSfPUSYi9ha6NvG/sFrxBFp", "+jZivRPpfg3QAF/dHEFIfvkp2rKh7j4ILi27Wnexdh0=", zzamvVar, i10, 73);
    }

    @Override // com.google.android.gms.internal.ads.zzasm
    public final void zza() {
        try {
            int i10 = 1;
            boolean zBooleanValue = ((Boolean) this.zzf.invoke(null, this.zzb.zzb())).booleanValue();
            zzamv zzamvVar = this.zze;
            if (true == zBooleanValue) {
                i10 = 2;
            }
            zzamvVar.zzaf(i10);
        } catch (InvocationTargetException unused) {
            this.zze.zzaf(3);
        }
    }
}
