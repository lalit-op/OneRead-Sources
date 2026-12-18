package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzgro implements zzgsq {
    private static final zzgru zza = new zzgrm();
    private final zzgru zzb;

    public zzgro() {
        zzgru zzgruVar;
        zzgru[] zzgruVarArr = new zzgru[2];
        zzgruVarArr[0] = zzgqh.zza();
        try {
            zzgruVar = (zzgru) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            zzgruVar = zza;
        }
        zzgruVarArr[1] = zzgruVar;
        zzgrn zzgrnVar = new zzgrn(zzgruVarArr);
        zzgqw.zzf(zzgrnVar, "messageInfoFactory");
        this.zzb = zzgrnVar;
    }

    private static boolean zzb(zzgrt zzgrtVar) {
        return zzgrtVar.zzc() == 1;
    }

    @Override // com.google.android.gms.internal.ads.zzgsq
    public final zzgsp zza(Class cls) {
        zzgsb zzgsbVarZza;
        zzgrk zzgrkVarZzd;
        zzgtg zzgtgVarZzA;
        zzgpz zzgpzVarZza;
        zzgrr zzgrrVarZza;
        zzgtg zzgtgVarZzz;
        zzgpz zzgpzVarZza2;
        zzgsr.zzG(cls);
        zzgrt zzgrtVarZzb = this.zzb.zzb(cls);
        if (zzgrtVarZzb.zzb()) {
            if (zzgqm.class.isAssignableFrom(cls)) {
                zzgtgVarZzz = zzgsr.zzB();
                zzgpzVarZza2 = zzgqb.zzb();
            } else {
                zzgtgVarZzz = zzgsr.zzz();
                zzgpzVarZza2 = zzgqb.zza();
            }
            return zzgsa.zzc(zzgtgVarZzz, zzgpzVarZza2, zzgrtVarZzb.zza());
        }
        if (zzgqm.class.isAssignableFrom(cls)) {
            boolean zZzb = zzb(zzgrtVarZzb);
            zzgsbVarZza = zzgsc.zzb();
            zzgrkVarZzd = zzgrk.zze();
            zzgtgVarZzA = zzgsr.zzB();
            zzgpzVarZza = zZzb ? zzgqb.zzb() : null;
            zzgrrVarZza = zzgrs.zzb();
        } else {
            boolean zZzb2 = zzb(zzgrtVarZzb);
            zzgsbVarZza = zzgsc.zza();
            zzgrkVarZzd = zzgrk.zzd();
            if (zZzb2) {
                zzgtgVarZzA = zzgsr.zzz();
                zzgpzVarZza = zzgqb.zza();
            } else {
                zzgtgVarZzA = zzgsr.zzA();
                zzgpzVarZza = null;
            }
            zzgrrVarZza = zzgrs.zza();
        }
        return zzgrz.zzl(cls, zzgrtVarZzb, zzgsbVarZza, zzgrkVarZzd, zzgtgVarZzA, zzgpzVarZza, zzgrrVarZza);
    }
}
