package com.google.android.gms.internal.ads;

import android.os.Parcelable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.concurrent.GuardedBy;
import va.q;
import wa.k4;
import wa.u;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
final class zzfak implements zzfaj {

    @GuardedBy("this")
    private final ConcurrentHashMap zza;
    private final zzfaq zzb;
    private final zzfam zzc = new zzfam();

    public zzfak(zzfaq zzfaqVar) {
        this.zza = new ConcurrentHashMap(zzfaqVar.zzd);
        this.zzb = zzfaqVar;
    }

    private final void zzf() {
        Parcelable.Creator<zzfaq> creator = zzfaq.CREATOR;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzfU)).booleanValue()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.zzb.zzb);
            sb2.append(" PoolCollection");
            sb2.append(this.zzc.zzb());
            int i10 = 0;
            for (Map.Entry entry : this.zza.entrySet()) {
                i10++;
                sb2.append(i10);
                sb2.append(". ");
                sb2.append(entry.getValue());
                sb2.append("#");
                sb2.append(((zzfat) entry.getKey()).hashCode());
                sb2.append("    ");
                for (int i11 = 0; i11 < ((zzfai) entry.getValue()).zzb(); i11++) {
                    sb2.append("[O]");
                }
                for (int iZzb = ((zzfai) entry.getValue()).zzb(); iZzb < this.zzb.zzd; iZzb++) {
                    sb2.append("[ ]");
                }
                sb2.append("\n");
                sb2.append(((zzfai) entry.getValue()).zzg());
                sb2.append("\n");
            }
            while (i10 < this.zzb.zzc) {
                i10++;
                sb2.append(i10);
                sb2.append(".\n");
            }
            zzbza.zze(sb2.toString());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfaj
    public final zzfaq zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfaj
    public final synchronized zzfas zzb(zzfat zzfatVar) {
        zzfas zzfasVarZze;
        zzfai zzfaiVar = (zzfai) this.zza.get(zzfatVar);
        if (zzfaiVar != null) {
            zzfasVarZze = zzfaiVar.zze();
            if (zzfasVarZze == null) {
                this.zzc.zze();
            }
            zzfbg zzfbgVarZzf = zzfaiVar.zzf();
            if (zzfasVarZze != null) {
                zzawt zzawtVarZza = zzawz.zza();
                zzawr zzawrVarZza = zzaws.zza();
                zzawrVarZza.zzd(2);
                zzawv zzawvVarZza = zzaww.zza();
                zzawvVarZza.zza(zzfbgVarZzf.zza);
                zzawvVarZza.zzb(zzfbgVarZzf.zzb);
                zzawrVarZza.zza(zzawvVarZza);
                zzawtVarZza.zza(zzawrVarZza);
                zzfasVarZze.zza.zzb().zzc().zze((zzawz) zzawtVarZza.zzal());
            }
            zzf();
        } else {
            this.zzc.zzf();
            zzf();
            zzfasVarZze = null;
        }
        return zzfasVarZze;
    }

    @Override // com.google.android.gms.internal.ads.zzfaj
    @Deprecated
    public final zzfat zzc(z3 z3Var, String str, k4 k4Var) {
        return new zzfau(z3Var, str, new zzbtr(this.zzb.zza).zza().zzk, this.zzb.zzf, k4Var);
    }

    @Override // com.google.android.gms.internal.ads.zzfaj
    public final synchronized boolean zzd(zzfat zzfatVar, zzfas zzfasVar) {
        boolean zZzh;
        zzfai zzfaiVar = (zzfai) this.zza.get(zzfatVar);
        q.B.f17166j.getClass();
        zzfasVar.zzd = System.currentTimeMillis();
        if (zzfaiVar == null) {
            zzfaq zzfaqVar = this.zzb;
            zzfaiVar = new zzfai(zzfaqVar.zzd, zzfaqVar.zze * 1000);
            int size = this.zza.size();
            zzfaq zzfaqVar2 = this.zzb;
            if (size == zzfaqVar2.zzc) {
                int i10 = zzfaqVar2.zzg;
                int i11 = i10 - 1;
                zzfat zzfatVar2 = null;
                if (i10 == 0) {
                    throw null;
                }
                long jZzc = Long.MAX_VALUE;
                if (i11 == 0) {
                    for (Map.Entry entry : this.zza.entrySet()) {
                        if (((zzfai) entry.getValue()).zzc() < jZzc) {
                            jZzc = ((zzfai) entry.getValue()).zzc();
                            zzfatVar2 = (zzfat) entry.getKey();
                        }
                    }
                    if (zzfatVar2 != null) {
                        this.zza.remove(zzfatVar2);
                    }
                } else if (i11 == 1) {
                    for (Map.Entry entry2 : this.zza.entrySet()) {
                        if (((zzfai) entry2.getValue()).zzd() < jZzc) {
                            jZzc = ((zzfai) entry2.getValue()).zzd();
                            zzfatVar2 = (zzfat) entry2.getKey();
                        }
                    }
                    if (zzfatVar2 != null) {
                        this.zza.remove(zzfatVar2);
                    }
                } else if (i11 == 2) {
                    int iZza = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                    for (Map.Entry entry3 : this.zza.entrySet()) {
                        if (((zzfai) entry3.getValue()).zza() < iZza) {
                            iZza = ((zzfai) entry3.getValue()).zza();
                            zzfatVar2 = (zzfat) entry3.getKey();
                        }
                    }
                    if (zzfatVar2 != null) {
                        this.zza.remove(zzfatVar2);
                    }
                }
                this.zzc.zzg();
            }
            this.zza.put(zzfatVar, zzfaiVar);
            this.zzc.zzd();
        }
        zZzh = zzfaiVar.zzh(zzfasVar);
        this.zzc.zzc();
        zzfal zzfalVarZza = this.zzc.zza();
        zzfbg zzfbgVarZzf = zzfaiVar.zzf();
        zzawt zzawtVarZza = zzawz.zza();
        zzawr zzawrVarZza = zzaws.zza();
        zzawrVarZza.zzd(2);
        zzawx zzawxVarZza = zzawy.zza();
        zzawxVarZza.zza(zzfalVarZza.zza);
        zzawxVarZza.zzb(zzfalVarZza.zzb);
        zzawxVarZza.zzc(zzfbgVarZzf.zzb);
        zzawrVarZza.zzc(zzawxVarZza);
        zzawtVarZza.zza(zzawrVarZza);
        zzfasVar.zza.zzb().zzc().zzf((zzawz) zzawtVarZza.zzal());
        zzf();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzfaj
    public final synchronized boolean zze(zzfat zzfatVar) {
        zzfai zzfaiVar = (zzfai) this.zza.get(zzfatVar);
        if (zzfaiVar != null) {
            return zzfaiVar.zzb() < this.zzb.zzd;
        }
        return true;
    }
}
