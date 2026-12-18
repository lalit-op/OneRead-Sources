package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgjj extends zzgqm implements zzgrx {
    private static final zzgjj zzb;
    private zzgjs zzd;
    private zzgjd zze;
    private int zzf;

    static {
        zzgjj zzgjjVar = new zzgjj();
        zzb = zzgjjVar;
        zzgqm.zzaT(zzgjj.class, zzgjjVar);
    }

    private zzgjj() {
    }

    public static zzgji zzc() {
        return (zzgji) zzb.zzaA();
    }

    public static zzgjj zze() {
        return zzb;
    }

    public static /* synthetic */ void zzg(zzgjj zzgjjVar, zzgjs zzgjsVar) {
        zzgjsVar.getClass();
        zzgjjVar.zzd = zzgjsVar;
    }

    public static /* synthetic */ void zzh(zzgjj zzgjjVar, zzgjd zzgjdVar) {
        zzgjdVar.getClass();
        zzgjjVar.zze = zzgjdVar;
    }

    public final zzgjd zza() {
        zzgjd zzgjdVar = this.zze;
        return zzgjdVar == null ? zzgjd.zzd() : zzgjdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgqm
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgqm.zzaQ(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\t\u0003\f", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzgjj();
        }
        zzgjh zzgjhVar = null;
        if (i11 == 4) {
            return new zzgji(zzgjhVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgjs zzf() {
        zzgjs zzgjsVar = this.zzd;
        return zzgjsVar == null ? zzgjs.zzd() : zzgjsVar;
    }

    public final int zzi() {
        int i10 = this.zzf;
        int i11 = 2;
        if (i10 != 0) {
            if (i10 == 1) {
                i11 = 3;
            } else if (i10 != 2) {
                i11 = i10 != 3 ? 0 : 5;
            } else {
                i11 = 4;
            }
        }
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }
}
