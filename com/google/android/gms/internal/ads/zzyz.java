package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzyz {
    public final List zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final float zze;
    public final String zzf;

    private zzyz(List list, int i10, int i11, int i12, float f10, String str) {
        this.zza = list;
        this.zzb = i10;
        this.zzc = i11;
        this.zzd = i12;
        this.zze = f10;
        this.zzf = str;
    }

    public static zzyz zza(zzen zzenVar) throws zzbu {
        String strZza;
        int i10;
        int i11;
        float f10;
        try {
            zzenVar.zzG(4);
            int iZzk = (zzenVar.zzk() & 3) + 1;
            if (iZzk == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iZzk2 = zzenVar.zzk() & 31;
            for (int i12 = 0; i12 < iZzk2; i12++) {
                arrayList.add(zzb(zzenVar));
            }
            int iZzk3 = zzenVar.zzk();
            for (int i13 = 0; i13 < iZzk3; i13++) {
                arrayList.add(zzb(zzenVar));
            }
            if (iZzk2 > 0) {
                zzaaq zzaaqVarZzd = zzaar.zzd((byte[]) arrayList.get(0), iZzk + 1, ((byte[]) arrayList.get(0)).length);
                int i14 = zzaaqVarZzd.zze;
                int i15 = zzaaqVarZzd.zzf;
                float f11 = zzaaqVarZzd.zzg;
                strZza = zzdn.zza(zzaaqVarZzd.zza, zzaaqVarZzd.zzb, zzaaqVarZzd.zzc);
                i10 = i14;
                i11 = i15;
                f10 = f11;
            } else {
                strZza = null;
                i10 = -1;
                i11 = -1;
                f10 = 1.0f;
            }
            return new zzyz(arrayList, iZzk, i10, i11, f10, strZza);
        } catch (ArrayIndexOutOfBoundsException e4) {
            throw zzbu.zza("Error parsing AVC config", e4);
        }
    }

    private static byte[] zzb(zzen zzenVar) {
        int iZzo = zzenVar.zzo();
        int iZzc = zzenVar.zzc();
        zzenVar.zzG(iZzo);
        return zzdn.zzc(zzenVar.zzH(), iZzc, iZzo);
    }
}
