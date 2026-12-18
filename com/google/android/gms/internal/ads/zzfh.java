package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class zzfh extends IOException {
    public final int zza;

    public zzfh(int i10) {
        this.zza = i10;
    }

    public zzfh(String str, int i10) {
        super(str);
        this.zza = i10;
    }

    public zzfh(String str, Throwable th2, int i10) {
        super(str, th2);
        this.zza = i10;
    }

    public zzfh(Throwable th2, int i10) {
        super(th2);
        this.zza = i10;
    }
}
