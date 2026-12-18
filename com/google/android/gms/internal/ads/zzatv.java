package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzatv {
    int zza;
    private final Object zzb = new Object();
    private final List zzc = new LinkedList();

    public final zzatu zza(boolean z10) {
        synchronized (this.zzb) {
            zzatu zzatuVar = null;
            if (this.zzc.isEmpty()) {
                zzbza.zze("Queue empty");
                return null;
            }
            int i10 = 0;
            if (this.zzc.size() < 2) {
                zzatu zzatuVar2 = (zzatu) this.zzc.get(0);
                if (z10) {
                    this.zzc.remove(0);
                } else {
                    zzatuVar2.zzi();
                }
                return zzatuVar2;
            }
            int i11 = Integer.MIN_VALUE;
            int i12 = 0;
            for (zzatu zzatuVar3 : this.zzc) {
                int iZzb = zzatuVar3.zzb();
                if (iZzb > i11) {
                    i10 = i12;
                }
                int i13 = iZzb > i11 ? iZzb : i11;
                if (iZzb > i11) {
                    zzatuVar = zzatuVar3;
                }
                i12++;
                i11 = i13;
            }
            this.zzc.remove(i10);
            return zzatuVar;
        }
    }

    public final void zzb(zzatu zzatuVar) {
        synchronized (this.zzb) {
            if (this.zzc.size() >= 10) {
                zzbza.zze("Queue is full, current size = " + this.zzc.size());
                this.zzc.remove(0);
            }
            int i10 = this.zza;
            this.zza = i10 + 1;
            zzatuVar.zzj(i10);
            zzatuVar.zzn();
            this.zzc.add(zzatuVar);
        }
    }

    public final boolean zzc(zzatu zzatuVar) {
        synchronized (this.zzb) {
            try {
                Iterator it = this.zzc.iterator();
                while (it.hasNext()) {
                    zzatu zzatuVar2 = (zzatu) it.next();
                    q qVar = q.B;
                    if (qVar.f17163g.zzh().zzM()) {
                        if (!qVar.f17163g.zzh().zzN() && !zzatuVar.equals(zzatuVar2) && zzatuVar2.zzf().equals(zzatuVar.zzf())) {
                            it.remove();
                            return true;
                        }
                    } else if (!zzatuVar.equals(zzatuVar2) && zzatuVar2.zzd().equals(zzatuVar.zzd())) {
                        it.remove();
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean zzd(zzatu zzatuVar) {
        synchronized (this.zzb) {
            return this.zzc.contains(zzatuVar);
        }
    }
}
