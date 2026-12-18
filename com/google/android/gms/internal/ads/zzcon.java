package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.Executor;
import wa.e4;
import wa.h2;
import wa.n0;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
final class zzcon extends zzcok {
    private final Context zzc;
    private final View zzd;
    private final zzcei zze;
    private final zzeyd zzf;
    private final zzcqk zzg;
    private final zzdgt zzh;
    private final zzdce zzi;
    private final zzgws zzj;
    private final Executor zzk;
    private e4 zzl;

    public zzcon(zzcql zzcqlVar, Context context, zzeyd zzeydVar, View view, zzcei zzceiVar, zzcqk zzcqkVar, zzdgt zzdgtVar, zzdce zzdceVar, zzgws zzgwsVar, Executor executor) {
        super(zzcqlVar);
        this.zzc = context;
        this.zzd = view;
        this.zze = zzceiVar;
        this.zzf = zzeydVar;
        this.zzg = zzcqkVar;
        this.zzh = zzdgtVar;
        this.zzi = zzdceVar;
        this.zzj = zzgwsVar;
        this.zzk = executor;
    }

    public static void zzi(zzcon zzconVar) {
        zzdgt zzdgtVar = zzconVar.zzh;
        if (zzdgtVar.zze() == null) {
            return;
        }
        try {
            zzdgtVar.zze().zze((n0) zzconVar.zzj.zzb(), new sb.b(zzconVar.zzc));
        } catch (RemoteException e4) {
            zzbza.zzh("RemoteException when notifyAdLoad is called", e4);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcok
    public final int zza() {
        zzbaj zzbajVar = zzbar.zzhh;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() && this.zzb.zzah) {
            if (!((Boolean) uVar.f17802c.zzb(zzbar.zzhi)).booleanValue()) {
                return 0;
            }
        }
        return this.zza.zzb.zzb.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzcok
    public final View zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcok
    public final h2 zzd() {
        try {
            return this.zzg.zza();
        } catch (zzezc unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcok
    public final zzeyd zze() {
        e4 e4Var = this.zzl;
        if (e4Var != null) {
            return zzezb.zzb(e4Var);
        }
        zzeyc zzeycVar = this.zzb;
        if (zzeycVar.zzad) {
            for (String str : zzeycVar.zza) {
                if (str == null || !str.contains("FirstParty")) {
                }
            }
            return new zzeyd(this.zzd.getWidth(), this.zzd.getHeight(), false);
        }
        return (zzeyd) this.zzb.zzs.get(0);
    }

    @Override // com.google.android.gms.internal.ads.zzcok
    public final zzeyd zzf() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzcok
    public final void zzg() {
        this.zzi.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzcok
    public final void zzh(ViewGroup viewGroup, e4 e4Var) {
        zzcei zzceiVar;
        if (viewGroup == null || (zzceiVar = this.zze) == null) {
            return;
        }
        zzceiVar.zzag(zzcfx.zzc(e4Var));
        viewGroup.setMinimumHeight(e4Var.f17661c);
        viewGroup.setMinimumWidth(e4Var.f17663f);
        this.zzl = e4Var;
    }

    @Override // com.google.android.gms.internal.ads.zzcqm
    public final void zzj() {
        this.zzk.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcom
            @Override // java.lang.Runnable
            public final void run() {
                zzcon.zzi(this.zza);
            }
        });
        super.zzj();
    }
}
