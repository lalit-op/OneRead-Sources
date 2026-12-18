package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.openxml4j.opc.ContentTypes;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgvi extends zzgqm implements zzgrx {
    private static final zzgvi zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private zzgpe zzg;
    private zzgpe zzh;

    static {
        zzgvi zzgviVar = new zzgvi();
        zzb = zzgviVar;
        zzgqm.zzaT(zzgvi.class, zzgviVar);
    }

    private zzgvi() {
        zzgpe zzgpeVar = zzgpe.zzb;
        this.zzg = zzgpeVar;
        this.zzh = zzgpeVar;
    }

    public static zzgvg zza() {
        return (zzgvg) zzb.zzaA();
    }

    public static /* synthetic */ void zzd(zzgvi zzgviVar, String str) {
        zzgviVar.zzd |= 2;
        zzgviVar.zzf = ContentTypes.IMAGE_PNG;
    }

    public static /* synthetic */ void zze(zzgvi zzgviVar, zzgpe zzgpeVar) {
        zzgpeVar.getClass();
        zzgviVar.zzd |= 4;
        zzgviVar.zzg = zzgpeVar;
    }

    public static /* synthetic */ void zzf(zzgvi zzgviVar, int i10) {
        zzgviVar.zze = 1;
        zzgviVar.zzd = 1 | zzgviVar.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zzd", "zze", zzgvh.zza, "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzgvi();
        }
        zzgub zzgubVar = null;
        if (i11 == 4) {
            return new zzgvg(zzgubVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
