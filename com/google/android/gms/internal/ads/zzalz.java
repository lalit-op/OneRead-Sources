package com.google.android.gms.internal.ads;

import a.i;
import a.j;

/* JADX INFO: loaded from: classes2.dex */
public final class zzalz extends zzgwj {
    private static final zzgwq zza = zzgwq.zzb(zzalz.class);

    public zzalz(zzgwk zzgwkVar, zzaly zzalyVar) {
        zzf(zzgwkVar, zzgwkVar.zzc(), zzalyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgwj, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // com.google.android.gms.internal.ads.zzgwj
    public final String toString() {
        String string = this.zzd.toString();
        return i.f(j.f(string, 7), "model(", string, ")");
    }
}
