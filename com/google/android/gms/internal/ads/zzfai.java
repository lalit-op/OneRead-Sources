package com.google.android.gms.internal.ads;

import java.util.LinkedList;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
final class zzfai {
    private final int zzb;
    private final int zzc;
    private final LinkedList zza = new LinkedList();
    private final zzfbh zzd = new zzfbh();

    public zzfai(int i10, int i11) {
        this.zzb = i10;
        this.zzc = i11;
    }

    private final void zzi() {
        while (!this.zza.isEmpty()) {
            zzfas zzfasVar = (zzfas) this.zza.getFirst();
            q.B.f17166j.getClass();
            if (System.currentTimeMillis() - zzfasVar.zzd < this.zzc) {
                return;
            }
            this.zzd.zzg();
            this.zza.remove();
        }
    }

    public final int zza() {
        return this.zzd.zza();
    }

    public final int zzb() {
        zzi();
        return this.zza.size();
    }

    public final long zzc() {
        return this.zzd.zzb();
    }

    public final long zzd() {
        return this.zzd.zzc();
    }

    public final zzfas zze() {
        this.zzd.zzf();
        zzi();
        if (this.zza.isEmpty()) {
            return null;
        }
        zzfas zzfasVar = (zzfas) this.zza.remove();
        if (zzfasVar != null) {
            this.zzd.zzh();
        }
        return zzfasVar;
    }

    public final zzfbg zzf() {
        return this.zzd.zzd();
    }

    public final String zzg() {
        return this.zzd.zze();
    }

    public final boolean zzh(zzfas zzfasVar) {
        this.zzd.zzf();
        zzi();
        if (this.zza.size() == this.zzb) {
            return false;
        }
        this.zza.add(zzfasVar);
        return true;
    }
}
