package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class zzecr extends zzbun implements zzcvy {

    @GuardedBy("this")
    private zzbuo zza;

    @GuardedBy("this")
    private zzcvx zzb;

    @GuardedBy("this")
    private zzdcn zzc;

    @Override // com.google.android.gms.internal.ads.zzcvy
    public final synchronized void zza(zzcvx zzcvxVar) {
        this.zzb = zzcvxVar;
    }

    public final synchronized void zzc(zzbuo zzbuoVar) {
        this.zza = zzbuoVar;
    }

    public final synchronized void zzd(zzdcn zzdcnVar) {
        this.zzc = zzdcnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final synchronized void zze(sb.a aVar) {
        zzbuo zzbuoVar = this.zza;
        if (zzbuoVar != null) {
            ((zzefm) zzbuoVar).zzb.onAdClicked();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final synchronized void zzf(sb.a aVar) {
        zzbuo zzbuoVar = this.zza;
        if (zzbuoVar != null) {
            zzbuoVar.zzf(aVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final synchronized void zzg(sb.a aVar, int i10) {
        zzcvx zzcvxVar = this.zzb;
        if (zzcvxVar != null) {
            zzcvxVar.zza(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final synchronized void zzh(sb.a aVar) {
        zzbuo zzbuoVar = this.zza;
        if (zzbuoVar != null) {
            ((zzefm) zzbuoVar).zzc.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final synchronized void zzi(sb.a aVar) {
        zzcvx zzcvxVar = this.zzb;
        if (zzcvxVar != null) {
            zzcvxVar.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final synchronized void zzj(sb.a aVar) {
        zzbuo zzbuoVar = this.zza;
        if (zzbuoVar != null) {
            ((zzefm) zzbuoVar).zza.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final synchronized void zzk(sb.a aVar, int i10) {
        zzdcn zzdcnVar = this.zzc;
        if (zzdcnVar != null) {
            zzbza.zzj("Fail to initialize adapter ".concat(String.valueOf(((zzefl) zzdcnVar).zzc.zza)));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final synchronized void zzl(sb.a aVar) {
        zzdcn zzdcnVar = this.zzc;
        if (zzdcnVar != null) {
            Executor executor = ((zzefl) zzdcnVar).zzd.zzb;
            final zzeyo zzeyoVar = ((zzefl) zzdcnVar).zza;
            final zzeyc zzeycVar = ((zzefl) zzdcnVar).zzb;
            final zzeaw zzeawVar = ((zzefl) zzdcnVar).zzc;
            final zzefl zzeflVar = (zzefl) zzdcnVar;
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzefk
                @Override // java.lang.Runnable
                public final void run() {
                    zzefl zzeflVar2 = zzeflVar;
                    zzeyo zzeyoVar2 = zzeyoVar;
                    zzeyc zzeycVar2 = zzeycVar;
                    zzeaw zzeawVar2 = zzeawVar;
                    zzefn zzefnVar = zzeflVar2.zzd;
                    zzefn.zze(zzeyoVar2, zzeycVar2, zzeawVar2);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final synchronized void zzm(sb.a aVar, zzbup zzbupVar) {
        zzbuo zzbuoVar = this.zza;
        if (zzbuoVar != null) {
            ((zzefm) zzbuoVar).zzd.zza(zzbupVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final synchronized void zzn(sb.a aVar) {
        zzbuo zzbuoVar = this.zza;
        if (zzbuoVar != null) {
            ((zzefm) zzbuoVar).zzc.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final synchronized void zzo(sb.a aVar) {
        zzbuo zzbuoVar = this.zza;
        if (zzbuoVar != null) {
            ((zzefm) zzbuoVar).zzd.zzc();
        }
    }
}
