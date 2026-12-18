package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeem implements zzftq {
    private final zzfda zza;
    private final zzcuq zzb;
    private final zzffb zzc;
    private final zzfff zzd;
    private final Executor zze;
    private final ScheduledExecutorService zzf;
    private final zzcqp zzg;
    private final zzeeh zzh;
    private final zzeay zzi;
    private final Context zzj;
    private final zzfen zzk;

    public zzeem(Context context, zzfda zzfdaVar, zzeeh zzeehVar, zzcuq zzcuqVar, zzffb zzffbVar, zzfff zzfffVar, zzcqp zzcqpVar, Executor executor, ScheduledExecutorService scheduledExecutorService, zzeay zzeayVar, zzfen zzfenVar) {
        this.zzj = context;
        this.zza = zzfdaVar;
        this.zzh = zzeehVar;
        this.zzb = zzcuqVar;
        this.zzc = zzffbVar;
        this.zzd = zzfffVar;
        this.zzg = zzcqpVar;
        this.zze = executor;
        this.zzf = scheduledExecutorService;
        this.zzi = zzeayVar;
        this.zzk = zzfenVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    @Override // com.google.android.gms.internal.ads.zzftq
    public final zzfut zza(Object obj) {
        int i10;
        final zzeyo zzeyoVar = (zzeyo) obj;
        zzbaj zzbajVar = zzbar.zzfa;
        u uVar = u.d;
        String strZza = "No fill.";
        String str = true != ((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() ? "No ad config." : "No fill.";
        int i11 = zzeyoVar.zzb.zzb.zze;
        if (i11 == 0) {
            strZza = str;
        } else if (i11 < 200 || i11 >= 300) {
            strZza = (i11 < 300 || i11 >= 400) ? alldocumentreader.office.viewer.filereader.utils.d.b("Received error HTTP response code: ", i11) : "No location header to follow redirect or too many redirects.";
        } else if (((Boolean) uVar.f17802c.zzb(zzbar.zzeZ)).booleanValue()) {
            strZza = str;
        }
        zzeyf zzeyfVar = zzeyoVar.zzb.zzb;
        zzeye zzeyeVar = zzeyfVar.zzi;
        if (zzeyeVar != null) {
            strZza = zzeyeVar.zza();
        }
        this.zzi.zzg(zzeyfVar);
        if (((Boolean) uVar.f17802c.zzb(zzbar.zzhG)).booleanValue() && (i10 = zzeyoVar.zzb.zzb.zze) != 0 && (i10 < 200 || i10 >= 300)) {
            return zzfuj.zzg(new zzeek(3, strZza));
        }
        zzfcf zzfcfVarZza = zzfck.zzc(zzfuj.zzg(new zzeek(3, strZza)), zzfcu.RENDER_CONFIG_INIT, this.zza).zza();
        for (zzeyc zzeycVar : zzeyoVar.zzb.zza) {
            this.zzi.zzd(zzeycVar);
            Iterator it = zzeycVar.zza.iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.zzi.zze(zzeycVar, 0L, zzezx.zzd(1, null, null));
                    break;
                }
                zzeat zzeatVarZza = this.zzg.zza(zzeycVar.zzb, (String) it.next());
                if (zzeatVarZza != null && zzeatVarZza.zzb(zzeyoVar, zzeycVar)) {
                    break;
                }
            }
        }
        this.zzb.zzm(new zzcmn(zzeyoVar, this.zzd, this.zzc), this.zze);
        int i12 = 0;
        for (final zzeyc zzeycVar2 : zzeyoVar.zzb.zza) {
            for (String str2 : zzeycVar2.zza) {
                final zzeat zzeatVarZza2 = this.zzg.zza(zzeycVar2.zzb, str2);
                if (zzeatVarZza2 != null && zzeatVarZza2.zzb(zzeyoVar, zzeycVar2)) {
                    zzfcfVarZza = this.zza.zzb(zzfcu.RENDER_CONFIG_WATERFALL, zzfcfVarZza).zzh("render-config-" + i12 + "-" + str2).zzc(Throwable.class, new zzftq() { // from class: com.google.android.gms.internal.ads.zzeel
                        @Override // com.google.android.gms.internal.ads.zzftq
                        public final zzfut zza(Object obj2) {
                            return this.zza.zzb(zzeycVar2, zzeyoVar, zzeatVarZza2, (Throwable) obj2);
                        }
                    }).zza();
                    break;
                }
            }
            i12++;
        }
        return zzfcfVarZza;
    }

    public final /* synthetic */ zzfut zzb(zzeyc zzeycVar, zzeyo zzeyoVar, zzeat zzeatVar, Throwable th2) {
        zzfec zzfecVarZza = zzfeb.zza(this.zzj, 12);
        zzfecVarZza.zzd(zzeycVar.zzF);
        zzfecVarZza.zzh();
        zzeeh zzeehVar = this.zzh;
        zzfut zzfutVarZzn = zzfuj.zzn(zzeatVar.zza(zzeyoVar, zzeycVar), zzeycVar.zzS, TimeUnit.MILLISECONDS, this.zzf);
        zzeehVar.zze(zzeyoVar, zzeycVar, zzfutVarZzn, this.zzc);
        zzfem.zza(zzfutVarZzn, this.zzk, zzfecVarZza);
        return zzfutVarZzn;
    }
}
