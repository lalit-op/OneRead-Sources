package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfjm extends Exception {
    private final int zza;

    public zzfjm(int i10, String str) {
        super(str);
        this.zza = i10;
    }

    public zzfjm(int i10, Throwable th2) {
        super(th2);
        this.zza = i10;
    }

    public final int zza() {
        return this.zza;
    }
}
