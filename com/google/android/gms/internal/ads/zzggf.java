package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
final class zzggf implements zzfxc {
    private static final Logger zza = Logger.getLogger(zzggf.class.getName());
    private static final byte[] zzb = {0};
    private static final zzggf zzc = new zzggf();

    public static void zze() {
        zzfxf.zzp(zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzfxc
    public final Class zza() {
        return zzfws.class;
    }

    @Override // com.google.android.gms.internal.ads.zzfxc
    public final Class zzb() {
        return zzfws.class;
    }

    @Override // com.google.android.gms.internal.ads.zzfxc
    public final /* bridge */ /* synthetic */ Object zzc(zzfxb zzfxbVar) throws GeneralSecurityException {
        Iterator it = zzfxbVar.zzd().iterator();
        while (it.hasNext()) {
            for (zzfwx zzfwxVar : (List) it.next()) {
                if (zzfwxVar.zzb() instanceof zzggb) {
                    zzggb zzggbVar = (zzggb) zzfwxVar.zzb();
                    zzgoj zzgojVarZzb = zzgoj.zzb(zzfwxVar.zzg());
                    if (!zzgojVarZzb.equals(zzggbVar.zzb())) {
                        String strValueOf = String.valueOf(zzggbVar.zza());
                        String string = zzggbVar.zzb().toString();
                        throw new GeneralSecurityException(alldocumentreader.office.viewer.filereader.utils.d.e(a.a.l("Mac Key with parameters ", strValueOf, " has wrong output prefix (", string, ") instead of ("), zzgojVarZzb.toString(), ")"));
                    }
                }
            }
        }
        return new zzgge(zzfxbVar, null);
    }
}
