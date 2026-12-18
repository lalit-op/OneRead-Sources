package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;
import wa.g4;
import wa.r2;
import wa.x1;
import xa.k;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeua implements zzcur, zzcwn, zzevq, k, zzcwz, zzcve, zzdcc {
    private final zzfaf zza;
    private final AtomicReference zzb = new AtomicReference();
    private final AtomicReference zzc = new AtomicReference();
    private final AtomicReference zzd = new AtomicReference();
    private final AtomicReference zze = new AtomicReference();
    private final AtomicReference zzf = new AtomicReference();
    private final AtomicReference zzg = new AtomicReference();
    private zzeua zzh = null;

    public zzeua(zzfaf zzfafVar) {
        this.zza = zzfafVar;
    }

    public static zzeua zzi(zzeua zzeuaVar) {
        zzeua zzeuaVar2 = new zzeua(zzeuaVar.zza);
        zzeuaVar2.zzh = zzeuaVar;
        return zzeuaVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzcur
    public final void zza(final r2 r2Var) {
        zzeua zzeuaVar = this.zzh;
        if (zzeuaVar != null) {
            zzeuaVar.zza(r2Var);
        } else {
            zzevh.zza(this.zzb, new zzevg() { // from class: com.google.android.gms.internal.ads.zzetl
                @Override // com.google.android.gms.internal.ads.zzevg
                public final void zza(Object obj) {
                    ((zzavb) obj).zzc(r2Var);
                }
            });
            zzevh.zza(this.zzb, new zzevg() { // from class: com.google.android.gms.internal.ads.zzetr
                @Override // com.google.android.gms.internal.ads.zzevg
                public final void zza(Object obj) {
                    ((zzavb) obj).zzb(r2Var.f17767a);
                }
            });
        }
    }

    @Override // xa.k
    public final void zzb() {
        zzeua zzeuaVar = this.zzh;
        if (zzeuaVar != null) {
            zzeuaVar.zzb();
            return;
        }
        zzevh.zza(this.zzf, new zzevg() { // from class: com.google.android.gms.internal.ads.zzett
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((k) obj).zzb();
            }
        });
        zzevh.zza(this.zzd, new zzevg() { // from class: com.google.android.gms.internal.ads.zzetu
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((zzavf) obj).zzf();
            }
        });
        zzevh.zza(this.zzd, new zzevg() { // from class: com.google.android.gms.internal.ads.zzetv
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((zzavf) obj).zze();
            }
        });
    }

    @Override // xa.k
    public final void zzbF() {
    }

    @Override // com.google.android.gms.internal.ads.zzevq
    public final void zzbG(zzevq zzevqVar) {
        this.zzh = (zzeua) zzevqVar;
    }

    @Override // xa.k
    public final void zzbo() {
    }

    @Override // xa.k
    public final void zzby() {
        zzeua zzeuaVar = this.zzh;
        if (zzeuaVar != null) {
            zzeuaVar.zzby();
        } else {
            zzevh.zza(this.zzf, new zzevg() { // from class: com.google.android.gms.internal.ads.zzetq
                @Override // com.google.android.gms.internal.ads.zzevg
                public final void zza(Object obj) {
                    ((k) obj).zzby();
                }
            });
        }
    }

    @Override // xa.k
    public final void zze() {
        zzeua zzeuaVar = this.zzh;
        if (zzeuaVar != null) {
            zzeuaVar.zze();
        } else {
            zzevh.zza(this.zzf, new zzevg() { // from class: com.google.android.gms.internal.ads.zzetx
                @Override // com.google.android.gms.internal.ads.zzevg
                public final void zza(Object obj) {
                    ((k) obj).zze();
                }
            });
        }
    }

    @Override // xa.k
    public final void zzf(final int i10) {
        zzeua zzeuaVar = this.zzh;
        if (zzeuaVar != null) {
            zzeuaVar.zzf(i10);
        } else {
            zzevh.zza(this.zzf, new zzevg() { // from class: com.google.android.gms.internal.ads.zzetp
                @Override // com.google.android.gms.internal.ads.zzevg
                public final void zza(Object obj) {
                    ((k) obj).zzf(i10);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwn
    public final void zzg() {
        zzeua zzeuaVar = this.zzh;
        if (zzeuaVar != null) {
            zzeuaVar.zzg();
        } else {
            zzevh.zza(this.zze, new zzevg() { // from class: com.google.android.gms.internal.ads.zzetz
                @Override // com.google.android.gms.internal.ads.zzevg
                public final void zza(Object obj) {
                    ((zzcwn) obj).zzg();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwz
    public final void zzh(final g4 g4Var) {
        zzeua zzeuaVar = this.zzh;
        if (zzeuaVar != null) {
            zzeuaVar.zzh(g4Var);
        } else {
            zzevh.zza(this.zzg, new zzevg() { // from class: com.google.android.gms.internal.ads.zzeto
                @Override // com.google.android.gms.internal.ads.zzevg
                public final void zza(Object obj) {
                    ((x1) obj).s(g4Var);
                }
            });
        }
    }

    public final void zzj() {
        zzeua zzeuaVar = this.zzh;
        if (zzeuaVar != null) {
            zzeuaVar.zzj();
            return;
        }
        this.zza.zza();
        zzevh.zza(this.zzc, new zzevg() { // from class: com.google.android.gms.internal.ads.zzetm
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((zzavc) obj).zza();
            }
        });
        zzevh.zza(this.zzd, new zzevg() { // from class: com.google.android.gms.internal.ads.zzetn
            @Override // com.google.android.gms.internal.ads.zzevg
            public final void zza(Object obj) {
                ((zzavf) obj).zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcve
    public final void zzk(final r2 r2Var) {
        zzeua zzeuaVar = this.zzh;
        if (zzeuaVar != null) {
            zzeuaVar.zzk(r2Var);
        } else {
            zzevh.zza(this.zzd, new zzevg() { // from class: com.google.android.gms.internal.ads.zzetw
                @Override // com.google.android.gms.internal.ads.zzevg
                public final void zza(Object obj) {
                    ((zzavf) obj).zzd(r2Var);
                }
            });
        }
    }

    public final void zzl(final zzauy zzauyVar) {
        zzeua zzeuaVar = this.zzh;
        if (zzeuaVar != null) {
            zzeuaVar.zzl(zzauyVar);
        } else {
            zzevh.zza(this.zzb, new zzevg() { // from class: com.google.android.gms.internal.ads.zzets
                @Override // com.google.android.gms.internal.ads.zzevg
                public final void zza(Object obj) {
                    ((zzavb) obj).zzd(zzauyVar);
                }
            });
        }
    }

    public final void zzn(k kVar) {
        this.zzf.set(kVar);
    }

    public final void zzo(x1 x1Var) {
        this.zzg.set(x1Var);
    }

    public final void zzp(zzavb zzavbVar) {
        this.zzb.set(zzavbVar);
    }

    public final void zzq(zzavf zzavfVar) {
        this.zzd.set(zzavfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzdcc
    public final void zzr() {
        zzeua zzeuaVar = this.zzh;
        if (zzeuaVar != null) {
            zzeuaVar.zzr();
        } else {
            zzevh.zza(this.zzd, new zzevg() { // from class: com.google.android.gms.internal.ads.zzety
                @Override // com.google.android.gms.internal.ads.zzevg
                public final void zza(Object obj) {
                    ((zzavf) obj).zzb();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdcc
    public final void zzs() {
    }
}
