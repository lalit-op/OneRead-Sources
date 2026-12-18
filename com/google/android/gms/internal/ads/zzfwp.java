package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfwp {
    private final zzgll zza;
    private final List zzb;
    private final zzggl zzc = zzggl.zza;

    private zzfwp(zzgll zzgllVar, List list) {
        this.zza = zzgllVar;
        this.zzb = list;
    }

    public static final zzfwp zza(zzgll zzgllVar) throws GeneralSecurityException {
        if (zzgllVar == null || zzgllVar.zza() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        return new zzfwp(zzgllVar, zzg(zzgllVar));
    }

    public static final zzfwp zzb(zzfwh zzfwhVar) {
        zzgcx zzgcxVar = new zzgcx(zzgea.zza(zzfwhVar.zza()));
        zzfwm zzfwmVar = new zzfwm();
        zzfwk zzfwkVar = new zzfwk(zzgcxVar, null);
        zzfwkVar.zzd();
        zzfwkVar.zze();
        zzfwmVar.zza(zzfwkVar);
        return zzfwmVar.zzb();
    }

    private static zzgdz zze(zzglk zzglkVar) {
        try {
            return zzgdz.zza(zzglkVar.zzc().zzg(), zzglkVar.zzc().zzf(), zzglkVar.zzc().zzc(), zzglkVar.zzf(), zzglkVar.zzf() == zzgme.RAW ? null : Integer.valueOf(zzglkVar.zza()));
        } catch (GeneralSecurityException e4) {
            throw new zzgej("Creating a protokey serialization failed", e4);
        }
    }

    @Nullable
    private static Object zzf(zzglk zzglkVar, Class cls) throws GeneralSecurityException {
        try {
            return zzfxf.zzg(zzglkVar.zzc(), cls);
        } catch (GeneralSecurityException e4) {
            if (e4.getMessage().contains("No key manager found for key type ") || e4.getMessage().contains(" not supported by key manager of type ")) {
                return null;
            }
            throw e4;
        }
    }

    private static List zzg(zzgll zzgllVar) {
        zzfwg zzfwgVar;
        ArrayList arrayList = new ArrayList(zzgllVar.zza());
        for (zzglk zzglkVar : zzgllVar.zzi()) {
            int iZza = zzglkVar.zza();
            try {
                zzfvx zzfvxVarZza = zzgdf.zzb().zza(zze(zzglkVar), zzfxg.zza());
                int iZzk = zzglkVar.zzk() - 2;
                if (iZzk == 1) {
                    zzfwgVar = zzfwg.zza;
                } else if (iZzk == 2) {
                    zzfwgVar = zzfwg.zzb;
                } else {
                    if (iZzk != 3) {
                        throw new GeneralSecurityException("Unknown key status");
                    }
                    zzfwgVar = zzfwg.zzc;
                }
                arrayList.add(new zzfwo(zzfvxVarZza, zzfwgVar, iZza, iZza == zzgllVar.zzc(), null));
            } catch (GeneralSecurityException unused) {
                arrayList.add(null);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Nullable
    private static final Object zzh(zzfvx zzfvxVar, Class cls) {
        try {
            return zzfxf.zzf(zzfvxVar, cls);
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    public final String toString() {
        return zzfxh.zza(this.zza).toString();
    }

    public final zzgll zzc() {
        return this.zza;
    }

    public final Object zzd(Class cls) throws GeneralSecurityException {
        Class clsZze = zzfxf.zze(cls);
        if (clsZze == null) {
            throw new GeneralSecurityException("No wrapper found for ".concat(cls.getName()));
        }
        zzfxh.zzb(this.zza);
        zzfww zzfwwVar = new zzfww(clsZze, null);
        zzfwwVar.zzc(this.zzc);
        for (int i10 = 0; i10 < this.zza.zza(); i10++) {
            zzglk zzglkVarZze = this.zza.zze(i10);
            if (zzglkVarZze.zzk() == 3) {
                Object objZzf = zzf(zzglkVarZze, clsZze);
                Object objZzh = this.zzb.get(i10) != null ? zzh(((zzfwo) this.zzb.get(i10)).zza(), clsZze) : null;
                if (zzglkVarZze.zza() == this.zza.zzc()) {
                    zzfwwVar.zzb(objZzh, objZzf, zzglkVarZze);
                } else {
                    zzfwwVar.zza(objZzh, objZzf, zzglkVarZze);
                }
            }
        }
        return zzfxf.zzk(zzfwwVar.zzd(), cls);
    }
}
