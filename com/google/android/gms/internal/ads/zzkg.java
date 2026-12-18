package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zzkg {
    private final zzno zza;
    private final zzkf zze;
    private final zzlb zzh;
    private final zzdv zzi;
    private boolean zzj;
    private zzgi zzk;
    private zzum zzl = new zzum(0);
    private final IdentityHashMap zzc = new IdentityHashMap();
    private final Map zzd = new HashMap();
    private final List zzb = new ArrayList();
    private final HashMap zzf = new HashMap();
    private final Set zzg = new HashSet();

    public zzkg(zzkf zzkfVar, zzlb zzlbVar, zzdv zzdvVar, zzno zznoVar) {
        this.zza = zznoVar;
        this.zze = zzkfVar;
        this.zzh = zzlbVar;
        this.zzi = zzdvVar;
    }

    private final void zzp(int i10, int i11) {
        while (i10 < this.zzb.size()) {
            ((zzke) this.zzb.get(i10)).zzd += i11;
            i10++;
        }
    }

    private final void zzq(zzke zzkeVar) {
        zzkd zzkdVar = (zzkd) this.zzf.get(zzkeVar);
        if (zzkdVar != null) {
            zzkdVar.zza.zzi(zzkdVar.zzb);
        }
    }

    private final void zzr() {
        Iterator it = this.zzg.iterator();
        while (it.hasNext()) {
            zzke zzkeVar = (zzke) it.next();
            if (zzkeVar.zzc.isEmpty()) {
                zzq(zzkeVar);
                it.remove();
            }
        }
    }

    private final void zzs(zzke zzkeVar) {
        if (zzkeVar.zze && zzkeVar.zzc.isEmpty()) {
            zzkd zzkdVar = (zzkd) this.zzf.remove(zzkeVar);
            zzkdVar.getClass();
            zzkdVar.zza.zzp(zzkdVar.zzb);
            zzkdVar.zza.zzs(zzkdVar.zzc);
            zzkdVar.zza.zzr(zzkdVar.zzc);
            this.zzg.remove(zzkeVar);
        }
    }

    private final void zzt(zzke zzkeVar) {
        zzsn zzsnVar = zzkeVar.zza;
        zzst zzstVar = new zzst() { // from class: com.google.android.gms.internal.ads.zzjw
            @Override // com.google.android.gms.internal.ads.zzst
            public final void zza(zzsu zzsuVar, zzcn zzcnVar) {
                this.zza.zze(zzsuVar, zzcnVar);
            }
        };
        zzkc zzkcVar = new zzkc(this, zzkeVar);
        this.zzf.put(zzkeVar, new zzkd(zzsnVar, zzstVar, zzkcVar));
        zzsnVar.zzh(new Handler(zzew.zzE(), null), zzkcVar);
        zzsnVar.zzg(new Handler(zzew.zzE(), null), zzkcVar);
        zzsnVar.zzm(zzstVar, this.zzk, this.zza);
    }

    private final void zzu(int i10, int i11) {
        while (true) {
            i11--;
            if (i11 < i10) {
                return;
            }
            zzke zzkeVar = (zzke) this.zzb.remove(i11);
            this.zzd.remove(zzkeVar.zzb);
            zzp(i11, -zzkeVar.zza.zzB().zzc());
            zzkeVar.zze = true;
            if (this.zzj) {
                zzs(zzkeVar);
            }
        }
    }

    public final int zza() {
        return this.zzb.size();
    }

    public final zzcn zzb() {
        if (this.zzb.isEmpty()) {
            return zzcn.zza;
        }
        int iZzc = 0;
        for (int i10 = 0; i10 < this.zzb.size(); i10++) {
            zzke zzkeVar = (zzke) this.zzb.get(i10);
            zzkeVar.zzd = iZzc;
            iZzc += zzkeVar.zza.zzB().zzc();
        }
        return new zzkl(this.zzb, this.zzl, null);
    }

    public final /* synthetic */ void zze(zzsu zzsuVar, zzcn zzcnVar) {
        this.zze.zzh();
    }

    public final void zzf(zzgi zzgiVar) {
        zzdl.zzf(!this.zzj);
        this.zzk = zzgiVar;
        for (int i10 = 0; i10 < this.zzb.size(); i10++) {
            zzke zzkeVar = (zzke) this.zzb.get(i10);
            zzt(zzkeVar);
            this.zzg.add(zzkeVar);
        }
        this.zzj = true;
    }

    public final void zzg() {
        for (zzkd zzkdVar : this.zzf.values()) {
            try {
                zzkdVar.zza.zzp(zzkdVar.zzb);
            } catch (RuntimeException e4) {
                zzee.zzc("MediaSourceList", "Failed to release child source.", e4);
            }
            zzkdVar.zza.zzs(zzkdVar.zzc);
            zzkdVar.zza.zzr(zzkdVar.zzc);
        }
        this.zzf.clear();
        this.zzg.clear();
        this.zzj = false;
    }

    public final void zzh(zzsq zzsqVar) {
        zzke zzkeVar = (zzke) this.zzc.remove(zzsqVar);
        zzkeVar.getClass();
        zzkeVar.zza.zzF(zzsqVar);
        zzkeVar.zzc.remove(((zzsk) zzsqVar).zza);
        if (!this.zzc.isEmpty()) {
            zzr();
        }
        zzs(zzkeVar);
    }

    public final boolean zzi() {
        return this.zzj;
    }

    public final zzcn zzj(int i10, List list, zzum zzumVar) {
        if (!list.isEmpty()) {
            this.zzl = zzumVar;
            for (int i11 = i10; i11 < list.size() + i10; i11++) {
                zzke zzkeVar = (zzke) list.get(i11 - i10);
                if (i11 > 0) {
                    zzke zzkeVar2 = (zzke) this.zzb.get(i11 - 1);
                    zzkeVar.zzc(zzkeVar2.zza.zzB().zzc() + zzkeVar2.zzd);
                } else {
                    zzkeVar.zzc(0);
                }
                zzp(i11, zzkeVar.zza.zzB().zzc());
                this.zzb.add(i11, zzkeVar);
                this.zzd.put(zzkeVar.zzb, zzkeVar);
                if (this.zzj) {
                    zzt(zzkeVar);
                    if (this.zzc.isEmpty()) {
                        this.zzg.add(zzkeVar);
                    } else {
                        zzq(zzkeVar);
                    }
                }
            }
        }
        return zzb();
    }

    public final zzcn zzk(int i10, int i11, int i12, zzum zzumVar) {
        zzdl.zzd(zza() >= 0);
        this.zzl = null;
        return zzb();
    }

    public final zzcn zzl(int i10, int i11, zzum zzumVar) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= i11 && i11 <= zza()) {
            z10 = true;
        }
        zzdl.zzd(z10);
        this.zzl = zzumVar;
        zzu(i10, i11);
        return zzb();
    }

    public final zzcn zzm(List list, zzum zzumVar) {
        zzu(0, this.zzb.size());
        return zzj(this.zzb.size(), list, zzumVar);
    }

    public final zzcn zzn(zzum zzumVar) {
        int iZza = zza();
        if (zzumVar.zzc() != iZza) {
            zzumVar = zzumVar.zzf().zzg(0, iZza);
        }
        this.zzl = zzumVar;
        return zzb();
    }

    public final zzsq zzo(zzss zzssVar, zzwt zzwtVar, long j10) {
        Object obj = zzssVar.zza;
        int i10 = zzkl.zzc;
        Object obj2 = ((Pair) obj).first;
        zzss zzssVarZzc = zzssVar.zzc(((Pair) obj).second);
        zzke zzkeVar = (zzke) this.zzd.get(obj2);
        zzkeVar.getClass();
        this.zzg.add(zzkeVar);
        zzkd zzkdVar = (zzkd) this.zzf.get(zzkeVar);
        if (zzkdVar != null) {
            zzkdVar.zza.zzk(zzkdVar.zzb);
        }
        zzkeVar.zzc.add(zzssVarZzc);
        zzsk zzskVarZzG = zzkeVar.zza.zzH(zzssVarZzc, zzwtVar, j10);
        this.zzc.put(zzskVarZzG, zzkeVar);
        zzr();
        return zzskVarZzG;
    }
}
