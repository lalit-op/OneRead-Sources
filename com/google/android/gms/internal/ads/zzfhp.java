package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.Executor;
import zb.g;
import zb.h;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfhp {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzf = 1;
    private final Context zzb;
    private final Executor zzc;
    private final g zzd;
    private final boolean zze;

    public zzfhp(Context context, Executor executor, g gVar, boolean z10) {
        this.zzb = context;
        this.zzc = executor;
        this.zzd = gVar;
        this.zze = z10;
    }

    public static zzfhp zza(final Context context, Executor executor, boolean z10) {
        final h hVar = new h();
        executor.execute(z10 ? new Runnable() { // from class: com.google.android.gms.internal.ads.zzfhl
            @Override // java.lang.Runnable
            public final void run() {
                hVar.b(zzfjr.zzb(context, "GLAS", null));
            }
        } : new Runnable() { // from class: com.google.android.gms.internal.ads.zzfhm
            @Override // java.lang.Runnable
            public final void run() {
                hVar.b(zzfjr.zzc());
            }
        });
        return new zzfhp(context, executor, hVar.f19910a, z10);
    }

    public static void zzg(int i10) {
        zzf = i10;
    }

    private final g zzh(final int i10, long j10, Exception exc, String str, Map map, String str2) {
        if (!this.zze) {
            return this.zzd.h(this.zzc, new zb.a() { // from class: com.google.android.gms.internal.ads.zzfhn
                @Override // zb.a
                public final Object then(g gVar) {
                    return Boolean.valueOf(gVar.o());
                }
            });
        }
        final zzamh zzamhVarZza = zzaml.zza();
        zzamhVarZza.zza(this.zzb.getPackageName());
        zzamhVarZza.zze(j10);
        zzamhVarZza.zzg(zzf);
        if (exc != null) {
            zzamhVarZza.zzf(zzfol.zza(exc));
            zzamhVarZza.zzd(exc.getClass().getName());
        }
        if (str2 != null) {
            zzamhVarZza.zzb(str2);
        }
        if (str != null) {
            zzamhVarZza.zzc(str);
        }
        return this.zzd.h(this.zzc, new zb.a() { // from class: com.google.android.gms.internal.ads.zzfho
            @Override // zb.a
            public final Object then(g gVar) {
                zzamh zzamhVar = zzamhVarZza;
                int i11 = i10;
                if (!gVar.o()) {
                    return Boolean.FALSE;
                }
                zzfjq zzfjqVarZza = ((zzfjr) gVar.l()).zza(((zzaml) zzamhVar.zzal()).zzax());
                zzfjqVarZza.zza(i11);
                zzfjqVarZza.zzc();
                return Boolean.TRUE;
            }
        });
    }

    public final g zzb(int i10, String str) {
        return zzh(i10, 0L, null, null, null, str);
    }

    public final g zzc(int i10, long j10, Exception exc) {
        return zzh(i10, j10, exc, null, null, null);
    }

    public final g zzd(int i10, long j10) {
        return zzh(i10, j10, null, null, null, null);
    }

    public final g zze(int i10, long j10, String str) {
        return zzh(i10, j10, null, null, null, str);
    }

    public final g zzf(int i10, long j10, String str, Map map) {
        return zzh(i10, j10, null, str, null, null);
    }
}
