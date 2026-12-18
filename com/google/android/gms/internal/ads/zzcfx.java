package com.google.android.gms.internal.ads;

import wa.e4;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcfx {
    public final int zza;
    public final int zzb;
    private final int zzc;

    private zzcfx(int i10, int i11, int i12) {
        this.zzc = i10;
        this.zzb = i11;
        this.zza = i12;
    }

    public static zzcfx zza() {
        return new zzcfx(0, 0, 0);
    }

    public static zzcfx zzb(int i10, int i11) {
        return new zzcfx(1, i10, i11);
    }

    public static zzcfx zzc(e4 e4Var) {
        if (e4Var.d) {
            return new zzcfx(3, 0, 0);
        }
        if (e4Var.f17666i) {
            return new zzcfx(2, 0, 0);
        }
        return e4Var.f17665h ? zza() : zzb(e4Var.f17663f, e4Var.f17661c);
    }

    public static zzcfx zzd() {
        return new zzcfx(5, 0, 0);
    }

    public static zzcfx zze() {
        return new zzcfx(4, 0, 0);
    }

    public final boolean zzf() {
        return this.zzc == 0;
    }

    public final boolean zzg() {
        return this.zzc == 2;
    }

    public final boolean zzh() {
        return this.zzc == 5;
    }

    public final boolean zzi() {
        return this.zzc == 3;
    }

    public final boolean zzj() {
        return this.zzc == 4;
    }
}
