package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes2.dex */
final class zzma implements zzmu {
    private static final zzmg zza = new zzly();
    private final zzmg zzb;

    public zzma() {
        zzmg zzmgVar;
        zzmg[] zzmgVarArr = new zzmg[2];
        zzmgVarArr[0] = zzkw.zza();
        try {
            zzmgVar = (zzmg) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            zzmgVar = zza;
        }
        zzmgVarArr[1] = zzmgVar;
        zzlz zzlzVar = new zzlz(zzmgVarArr);
        byte[] bArr = zzlj.zzd;
        this.zzb = zzlzVar;
    }

    private static boolean zzb(zzmf zzmfVar) {
        return zzmfVar.zzc() == 1;
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final zzmt zza(Class cls) {
        zzmn zzmnVarZza;
        zzlw zzlwVarZzc;
        zznk zznkVarZzz;
        zzko zzkoVarZza;
        zzmd zzmdVarZza;
        zznk zznkVarZzy;
        zzko zzkoVarZza2;
        zzmv.zzD(cls);
        zzmf zzmfVarZzb = this.zzb.zzb(cls);
        if (zzmfVarZzb.zzb()) {
            if (zzlb.class.isAssignableFrom(cls)) {
                zznkVarZzy = zzmv.zzA();
                zzkoVarZza2 = zzkq.zzb();
            } else {
                zznkVarZzy = zzmv.zzy();
                zzkoVarZza2 = zzkq.zza();
            }
            return zzmm.zzc(zznkVarZzy, zzkoVarZza2, zzmfVarZzb.zza());
        }
        if (zzlb.class.isAssignableFrom(cls)) {
            boolean zZzb = zzb(zzmfVarZzb);
            zzmnVarZza = zzmo.zzb();
            zzlwVarZzc = zzlw.zzd();
            zznkVarZzz = zzmv.zzA();
            zzkoVarZza = zZzb ? zzkq.zzb() : null;
            zzmdVarZza = zzme.zzb();
        } else {
            boolean zZzb2 = zzb(zzmfVarZzb);
            zzmnVarZza = zzmo.zza();
            zzlwVarZzc = zzlw.zzc();
            if (zZzb2) {
                zznkVarZzz = zzmv.zzy();
                zzkoVarZza = zzkq.zza();
            } else {
                zznkVarZzz = zzmv.zzz();
                zzkoVarZza = null;
            }
            zzmdVarZza = zzme.zza();
        }
        return zzml.zzl(cls, zzmfVarZzb, zzmnVarZza, zzlwVarZzc, zznkVarZzz, zzkoVarZza, zzmdVarZza);
    }
}
