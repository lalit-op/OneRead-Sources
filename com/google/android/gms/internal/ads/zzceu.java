package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.TrafficStats;
import android.os.StrictMode;
import javax.annotation.ParametersAreNonnullByDefault;
import va.k;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzceu {
    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.internal.ads.zzcei, java.lang.Object] */
    public static final zzcei zza(final Context context, final zzcfx zzcfxVar, final String str, final boolean z10, final boolean z11, final zzapw zzapwVar, final zzbbt zzbbtVar, final zzbzg zzbzgVar, zzbbj zzbbjVar, final k kVar, final va.a aVar, final zzawe zzaweVar, final zzeyc zzeycVar, final zzeyf zzeyfVar) throws zzcet {
        zzbar.zzc(context);
        try {
            final zzbbj zzbbjVar2 = null;
            zzfok zzfokVar = new zzfok(context, zzcfxVar, str, z10, z11, zzapwVar, zzbbtVar, zzbzgVar, zzbbjVar2, kVar, aVar, zzaweVar, zzeycVar, zzeyfVar) { // from class: com.google.android.gms.internal.ads.zzceq
                public final /* synthetic */ Context zza;
                public final /* synthetic */ zzcfx zzb;
                public final /* synthetic */ String zzc;
                public final /* synthetic */ boolean zzd;
                public final /* synthetic */ boolean zze;
                public final /* synthetic */ zzapw zzf;
                public final /* synthetic */ zzbbt zzg;
                public final /* synthetic */ zzbzg zzh;
                public final /* synthetic */ k zzi;
                public final /* synthetic */ va.a zzj;
                public final /* synthetic */ zzawe zzk;
                public final /* synthetic */ zzeyc zzl;
                public final /* synthetic */ zzeyf zzm;

                {
                    this.zzi = kVar;
                    this.zzj = aVar;
                    this.zzk = zzaweVar;
                    this.zzl = zzeycVar;
                    this.zzm = zzeyfVar;
                }

                @Override // com.google.android.gms.internal.ads.zzfok
                public final Object zza() {
                    Context context2 = this.zza;
                    zzcfx zzcfxVar2 = this.zzb;
                    String str2 = this.zzc;
                    boolean z12 = this.zzd;
                    boolean z13 = this.zze;
                    zzapw zzapwVar2 = this.zzf;
                    zzbbt zzbbtVar2 = this.zzg;
                    zzbzg zzbzgVar2 = this.zzh;
                    k kVar2 = this.zzi;
                    va.a aVar2 = this.zzj;
                    zzawe zzaweVar2 = this.zzk;
                    zzeyc zzeycVar2 = this.zzl;
                    zzeyf zzeyfVar2 = this.zzm;
                    try {
                        TrafficStats.setThreadStatsTag(264);
                        int i10 = zzcfb.zza;
                        zzcex zzcexVar = new zzcex(new zzcfb(new zzcfw(context2), zzcfxVar2, str2, z12, z13, zzapwVar2, zzbbtVar2, zzbzgVar2, null, kVar2, aVar2, zzaweVar2, zzeycVar2, zzeyfVar2));
                        q.B.f17161e.getClass();
                        zzcexVar.setWebViewClient(new zzcfm(zzcexVar, zzaweVar2, z13));
                        zzcexVar.setWebChromeClient(new zzceh(zzcexVar));
                        return zzcexVar;
                    } finally {
                        TrafficStats.clearThreadStatsTag();
                    }
                }
            };
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                return zzfokVar.zza();
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        } catch (Throwable th2) {
            throw new zzcet("Webview initialization failed.", th2);
        }
    }
}
