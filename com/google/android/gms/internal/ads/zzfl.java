package com.google.android.gms.internal.ads;

import a.j;
import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfl {
    public final Uri zza;
    public final int zzb;
    public final byte[] zzc;
    public final Map zzd;

    @Deprecated
    public final long zze;
    public final long zzf;
    public final long zzg;
    public final String zzh;
    public final int zzi;

    static {
        zzbh.zzb("media3.datasource");
    }

    public zzfl(Uri uri) {
        this(uri, 0L, 1, null, Collections.emptyMap(), 0L, -1L, null, 0, null);
    }

    private zzfl(Uri uri, long j10, int i10, byte[] bArr, Map map, long j11, long j12, String str, int i11, Object obj) {
        long j13 = j10 + j11;
        boolean z10 = false;
        zzdl.zzd(j13 >= 0);
        zzdl.zzd(j11 >= 0);
        if (j12 > 0) {
            z10 = true;
        } else if (j12 == -1) {
            j12 = -1;
            z10 = true;
        }
        zzdl.zzd(z10);
        this.zza = uri;
        this.zzb = 1;
        this.zzc = null;
        this.zzd = Collections.unmodifiableMap(new HashMap(map));
        this.zzf = j11;
        this.zze = j13;
        this.zzg = j12;
        this.zzh = null;
        this.zzi = i11;
    }

    @Deprecated
    public zzfl(Uri uri, byte[] bArr, long j10, long j11, long j12, String str, int i10) {
        this(uri, j10 - j11, 1, null, Collections.emptyMap(), j11, j12, null, i10, null);
    }

    public static String zza(int i10) {
        return "GET";
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        long j10 = this.zzf;
        long j11 = this.zzg;
        int i10 = this.zzi;
        StringBuilder sb2 = new StringBuilder("DataSpec[GET ");
        sb2.append(strValueOf);
        sb2.append(", ");
        sb2.append(j10);
        sb2.append(", ");
        sb2.append(j11);
        sb2.append(", null, ");
        return j.j(sb2, i10, "]");
    }

    public final boolean zzb(int i10) {
        return (this.zzi & i10) == i10;
    }
}
