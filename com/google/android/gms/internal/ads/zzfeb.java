package com.google.android.gms.internal.ads;

import android.content.Context;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zzfeb {
    public static zzfec zza(Context context, int i10) {
        zzbbw zzbbwVar;
        if (zzfep.zza()) {
            int i11 = i10 - 2;
            if (i11 != 20 && i11 != 21) {
                switch (i11) {
                    case 2:
                    case 3:
                    case 6:
                    case 7:
                    case 8:
                        zzbbwVar = zzbcd.zzc;
                        break;
                    case 4:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        zzbbwVar = zzbcd.zzd;
                        break;
                    case 5:
                        zzbbwVar = zzbcd.zzb;
                        break;
                }
            } else {
                zzbbwVar = zzbcd.zze;
            }
            if (((Boolean) zzbbwVar.zze()).booleanValue()) {
                return new zzfee(context, i10);
            }
        }
        return new zzfey();
    }

    public static zzfec zzb(Context context, int i10, int i11, z3 z3Var) {
        zzfec zzfecVarZza = zza(context, i10);
        if (!(zzfecVarZza instanceof zzfee)) {
            return zzfecVarZza;
        }
        zzfecVarZza.zzh();
        zzfecVarZza.zzm(i11);
        if (zzfem.zze(z3Var.f17838p)) {
            zzfecVarZza.zze(z3Var.f17838p);
        }
        return zzfecVarZza;
    }
}
