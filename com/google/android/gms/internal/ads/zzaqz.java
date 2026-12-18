package com.google.android.gms.internal.ads;

import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
final class zzaqz {
    static zzfvw zza;

    /* JADX WARN: Code duplicated, block: B:21:0x004d  */
    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:52:0x011d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0035 A[EXC_TOP_SPLITTER, PHI: r0
  0x0035: PHI (r0v7 java.lang.String) = (r0v5 java.lang.String), (r0v3 java.lang.String) binds: [B:16:0x0033, B:8:0x0019] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f6 A[SYNTHETIC] */
    public static boolean zza(zzaqx zzaqxVar) throws GeneralSecurityException {
        Method methodZzj;
        zzfvw zzfvwVar;
        if (zza != null) {
            return true;
        }
        String str = (String) u.d.f17802c.zzb(zzbar.zzcN);
        if (str == null || str.length() == 0) {
            str = null;
            if (zzaqxVar != null && (methodZzj = zzaqxVar.zzj("L2vZ2OO3rwdvrPw7w8gxoc6uBumpVgtFZaDCD4UMQe7ip3FstmhcWfdbGlrdar2/", "ZBu/zDVJcH0s7e1wI2CAP7CbHihYO+AvFuVQbZgL9s8=")) != null) {
                str = (String) methodZzj.invoke(null, new Object[0]);
            }
            if (str != null) {
                try {
                    zzfwp zzfwpVarZza = zzfwt.zza(zzaoh.zzb(str, true));
                    for (zzglg zzglgVar : zzgbf.zza.zzd()) {
                        if (!zzglgVar.zzf().isEmpty()) {
                            throw new GeneralSecurityException("Missing type_url.");
                        }
                        if (!zzglgVar.zze().isEmpty()) {
                            throw new GeneralSecurityException("Missing primitive_name.");
                        }
                        if (!zzglgVar.zzd().isEmpty()) {
                            throw new GeneralSecurityException("Missing catalogue_name.");
                        }
                        if (zzglgVar.zzd().equals("TinkAead") && !zzglgVar.zzd().equals("TinkMac") && !zzglgVar.zzd().equals("TinkHybridDecrypt") && !zzglgVar.zzd().equals("TinkHybridEncrypt") && !zzglgVar.zzd().equals("TinkPublicKeySign") && !zzglgVar.zzd().equals("TinkPublicKeyVerify") && !zzglgVar.zzd().equals("TinkStreamingAead") && !zzglgVar.zzd().equals("TinkDeterministicAead")) {
                            zzfvr zzfvrVarZza = zzfxf.zza(zzglgVar.zzd());
                            zzfxf.zzp(zzfvrVarZza.zza());
                            zzglgVar.zzf();
                            zzglgVar.zze();
                            zzglgVar.zza();
                            zzfxf.zzn(zzfvrVarZza.zzb(), zzglgVar.zzg());
                        }
                    }
                    zzgbj.zzd();
                    zzfvwVar = (zzfvw) zzfwpVarZza.zzd(zzfvw.class);
                    zza = zzfvwVar;
                    if (zzfvwVar != null) {
                        return true;
                    }
                } catch (IllegalArgumentException | GeneralSecurityException unused) {
                }
            }
        } else {
            zzfwp zzfwpVarZza2 = zzfwt.zza(zzaoh.zzb(str, true));
            while (r0.hasNext()) {
                if (!zzglgVar.zzf().isEmpty()) {
                    throw new GeneralSecurityException("Missing type_url.");
                }
                if (!zzglgVar.zze().isEmpty()) {
                    throw new GeneralSecurityException("Missing primitive_name.");
                }
                if (!zzglgVar.zzd().isEmpty()) {
                    throw new GeneralSecurityException("Missing catalogue_name.");
                }
                if (zzglgVar.zzd().equals("TinkAead")) {
                }
            }
            zzgbj.zzd();
            zzfvwVar = (zzfvw) zzfwpVarZza2.zzd(zzfvw.class);
            zza = zzfvwVar;
            if (zzfvwVar != null) {
                return true;
            }
        }
        return false;
    }
}
