package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import wa.a0;
import wa.b1;
import wa.d0;
import wa.g4;
import wa.r2;
import wa.u;
import wa.u0;
import wa.x1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeib implements pa.d, zzcxj, zzcwc, zzcur, zzcvi, wa.a, zzcuo, zzcwz, zzcve, zzdcc {
    private final zzfdk zzj;
    private final AtomicReference zzb = new AtomicReference();
    private final AtomicReference zzc = new AtomicReference();
    private final AtomicReference zzd = new AtomicReference();
    private final AtomicReference zze = new AtomicReference();
    private final AtomicReference zzf = new AtomicReference();
    private final AtomicBoolean zzg = new AtomicBoolean(true);
    private final AtomicBoolean zzh = new AtomicBoolean(false);
    private final AtomicBoolean zzi = new AtomicBoolean(false);
    final BlockingQueue zza = new ArrayBlockingQueue(((Integer) u.d.f17802c.zzb(zzbar.zzic)).intValue());

    public zzeib(zzfdk zzfdkVar) {
        this.zzj = zzfdkVar;
    }

    private final void zzu() {
        if (this.zzh.get() && this.zzi.get()) {
            for (final Pair pair : this.zza) {
                zzevh.zza(this.zzc, new zzevg() { // from class: com.google.android.gms.internal.ads.zzehs
                    @Override // com.google.android.gms.internal.ads.zzevg
                    public final void zza(Object obj) {
                        Pair pair2 = pair;
                        ((u0) obj).zzc((String) pair2.first, (String) pair2.second);
                    }
                });
            }
            this.zza.clear();
            this.zzg.set(false);
        }
    }

    @Override // wa.a
    public final void onAdClicked() {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzjf)).booleanValue()) {
            return;
        }
        zzevh.zza(this.zzb, zzeht.zza);
    }

    @Override // pa.d
    public final synchronized void onAppEvent(final String str, final String str2) {
        if (!this.zzg.get()) {
            zzevh.zza(this.zzc, new zzevg() { // from class: com.google.android.gms.internal.ads.zzeho
                @Override // com.google.android.gms.internal.ads.zzevg
                public final void zza(Object obj) {
                    ((u0) obj).zzc(str, str2);
                }
            });
            return;
        }
        if (!this.zza.offer(new Pair(str, str2))) {
            zzbza.zze("The queue for app events is full, dropping the new event.");
            zzfdk zzfdkVar = this.zzj;
            if (zzfdkVar != null) {
                zzfdj zzfdjVarZzb = zzfdj.zzb("dae_action");
                zzfdjVarZzb.zza("dae_name", str);
                zzfdjVarZzb.zza("dae_data", str2);
                zzfdkVar.zzb(zzfdjVarZzb);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcur
    public final void zza(final r2 r2Var) {
        zzevh.zza(this.zzb, new zzevg() { // from class: com.google.android.gms.internal.ads.zzehv
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((a0) obj).zzf(r2Var);
            }
        });
        zzevh.zza(this.zzb, new zzevg() { // from class: com.google.android.gms.internal.ads.zzehw
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((a0) obj).zze(r2Var.f17767a);
            }
        });
        zzevh.zza(this.zze, new zzevg() { // from class: com.google.android.gms.internal.ads.zzehx
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((d0) obj).zzb(r2Var);
            }
        });
        this.zzg.set(false);
        this.zza.clear();
    }

    @Override // com.google.android.gms.internal.ads.zzcxj
    public final void zzb(zzeyo zzeyoVar) {
        this.zzg.set(true);
        this.zzi.set(false);
    }

    @Override // com.google.android.gms.internal.ads.zzcxj
    public final void zzbA(zzbtn zzbtnVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzcuo
    public final void zzbr() {
    }

    public final synchronized a0 zzc() {
        return (a0) this.zzb.get();
    }

    public final synchronized u0 zzd() {
        return (u0) this.zzc.get();
    }

    public final void zze(a0 a0Var) {
        this.zzb.set(a0Var);
    }

    public final void zzf(d0 d0Var) {
        this.zze.set(d0Var);
    }

    public final void zzg(x1 x1Var) {
        this.zzd.set(x1Var);
    }

    @Override // com.google.android.gms.internal.ads.zzcwz
    public final void zzh(final g4 g4Var) {
        zzevh.zza(this.zzd, new zzevg() { // from class: com.google.android.gms.internal.ads.zzehq
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((x1) obj).s(g4Var);
            }
        });
    }

    public final void zzi(u0 u0Var) {
        this.zzc.set(u0Var);
        this.zzh.set(true);
        zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzcuo
    public final void zzj() {
        zzevh.zza(this.zzb, new zzevg() { // from class: com.google.android.gms.internal.ads.zzeia
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((a0) obj).zzd();
            }
        });
        zzevh.zza(this.zzf, new zzevg() { // from class: com.google.android.gms.internal.ads.zzehj
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((b1) obj).zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcve
    public final void zzk(final r2 r2Var) {
        zzevh.zza(this.zzf, new zzevg() { // from class: com.google.android.gms.internal.ads.zzehp
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((b1) obj).zzd(r2Var);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcvi
    public final void zzl() {
        zzevh.zza(this.zzb, new zzevg() { // from class: com.google.android.gms.internal.ads.zzehi
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((a0) obj).zzg();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcuo
    public final void zzm() {
        zzevh.zza(this.zzb, new zzevg() { // from class: com.google.android.gms.internal.ads.zzehr
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((a0) obj).zzh();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcwc
    public final synchronized void zzn() {
        zzevh.zza(this.zzb, new zzevg() { // from class: com.google.android.gms.internal.ads.zzehy
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((a0) obj).zzi();
            }
        });
        zzevh.zza(this.zze, new zzevg() { // from class: com.google.android.gms.internal.ads.zzehz
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((d0) obj).zzc();
            }
        });
        this.zzi.set(true);
        zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzcuo
    public final void zzo() {
        zzevh.zza(this.zzb, new zzevg() { // from class: com.google.android.gms.internal.ads.zzehl
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((a0) obj).zzj();
            }
        });
        zzevh.zza(this.zzf, new zzevg() { // from class: com.google.android.gms.internal.ads.zzehm
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((b1) obj).zzf();
            }
        });
        zzevh.zza(this.zzf, new zzevg() { // from class: com.google.android.gms.internal.ads.zzehn
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((b1) obj).zze();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcuo
    public final void zzp(zzbud zzbudVar, String str, String str2) {
    }

    @Override // com.google.android.gms.internal.ads.zzcuo
    public final void zzq() {
    }

    @Override // com.google.android.gms.internal.ads.zzdcc
    public final void zzr() {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzjf)).booleanValue()) {
            zzevh.zza(this.zzb, zzeht.zza);
        }
        zzevh.zza(this.zzf, new zzevg() { // from class: com.google.android.gms.internal.ads.zzehu
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((b1) obj).zzb();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdcc
    public final void zzs() {
        zzevh.zza(this.zzb, new zzevg() { // from class: com.google.android.gms.internal.ads.zzehk
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((a0) obj).zzk();
            }
        });
    }

    public final void zzt(b1 b1Var) {
        this.zzf.set(b1Var);
    }
}
