package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import wa.g4;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcwx extends zzczy implements zzcvi, zzcwn {
    private final zzeyc zzb;
    private final AtomicBoolean zzc;

    public zzcwx(Set set, zzeyc zzeycVar) {
        super(set);
        this.zzc = new AtomicBoolean();
        this.zzb = zzeycVar;
    }

    private final void zzb() {
        g4 g4Var;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzhg)).booleanValue() && this.zzc.compareAndSet(false, true) && (g4Var = this.zzb.zzaf) != null && g4Var.f17681a == 3) {
            zzp(new zzczx() { // from class: com.google.android.gms.internal.ads.zzcww
                @Override // com.google.android.gms.internal.ads.zzczx
                public final void zza(Object obj) {
                    this.zza.zza((zzcwz) obj);
                }
            });
        }
    }

    public final /* synthetic */ void zza(zzcwz zzcwzVar) {
        zzcwzVar.zzh(this.zzb.zzaf);
    }

    @Override // com.google.android.gms.internal.ads.zzcwn
    public final void zzg() {
        if (this.zzb.zzb == 1) {
            zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcvi
    public final void zzl() {
        int i10 = this.zzb.zzb;
        if (i10 == 2 || i10 == 5 || i10 == 4 || i10 == 6 || i10 == 7) {
            zzb();
        }
    }
}
