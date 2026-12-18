package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import wa.e4;
import wa.h2;
import wa.u;
import ya.i0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzebz implements zzeba {
    private final Context zza;
    private final zzcph zzb;
    private final Executor zzc;

    public zzebz(Context context, zzcph zzcphVar, Executor executor) {
        this.zza = context;
        this.zzb = zzcphVar;
        this.zzc = executor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzeba
    public final Object zza(zzeyo zzeyoVar, final zzeyc zzeycVar, zzeaw zzeawVar) throws zzezc {
        final View viewZza;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzhh)).booleanValue() && zzeycVar.zzah) {
            zzbno zzbnoVarZzc = ((zzezs) zzeawVar.zzb).zzc();
            if (zzbnoVarZzc == null) {
                zzbza.zzg("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad.");
                throw new zzezc(new Exception("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad."));
            }
            try {
                viewZza = (View) sb.b.I(zzbnoVarZzc.zze());
                boolean zZzf = zzbnoVarZzc.zzf();
                if (viewZza == null) {
                    throw new zzezc(new Exception("BannerAdapterWrapper interscrollerView should not be null"));
                }
                if (zZzf) {
                    try {
                        viewZza = (View) zzfuj.zzm(zzfuj.zzh(null), new zzftq() { // from class: com.google.android.gms.internal.ads.zzeby
                            @Override // com.google.android.gms.internal.ads.zzftq
                            public final zzfut zza(Object obj) {
                                return this.zza.zzc(viewZza, zzeycVar, obj);
                            }
                        }, zzbzn.zze).get();
                    } catch (InterruptedException | ExecutionException e4) {
                        throw new zzezc(e4);
                    }
                }
            } catch (RemoteException e10) {
                throw new zzezc(e10);
            }
        } else {
            viewZza = ((zzezs) zzeawVar.zzb).zza();
        }
        zzcph zzcphVar = this.zzb;
        zzcrb zzcrbVar = new zzcrb(zzeyoVar, zzeycVar, zzeawVar.zza);
        final zzezs zzezsVar = (zzezs) zzeawVar.zzb;
        zzcol zzcolVarZza = zzcphVar.zza(zzcrbVar, new zzcor(viewZza, null, new zzcqk() { // from class: com.google.android.gms.internal.ads.zzebx
            @Override // com.google.android.gms.internal.ads.zzcqk
            public final h2 zza() {
                return zzezsVar.zzb();
            }
        }, (zzeyd) zzeycVar.zzv.get(0)));
        zzcolVarZza.zzg().zza(viewZza);
        zzcolVarZza.zzd().zzm(new zzcmm((zzezs) zzeawVar.zzb), this.zzc);
        ((zzecq) zzeawVar.zzc).zzc(zzcolVarZza.zzj());
        return zzcolVarZza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzeba
    public final void zzb(zzeyo zzeyoVar, zzeyc zzeycVar, zzeaw zzeawVar) throws zzezc {
        e4 e4VarZza;
        e4 e4Var = zzeyoVar.zza.zza.zze;
        boolean z10 = e4Var.f17671n;
        int i10 = e4Var.f17660b;
        int i11 = e4Var.f17662e;
        if (z10) {
            Context context = this.zza;
            oa.f fVar = new oa.f(i11, i10);
            fVar.d = true;
            fVar.f15049e = i10;
            e4VarZza = new e4(fVar, context);
        } else {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzhh)).booleanValue() && zzeycVar.zzah) {
                Context context2 = this.zza;
                oa.f fVar2 = new oa.f(i11, i10);
                fVar2.f15050f = true;
                fVar2.f15051g = i10;
                e4VarZza = new e4(fVar2, context2);
            } else {
                e4VarZza = zzezb.zza(this.zza, zzeycVar.zzv);
            }
        }
        e4 e4Var2 = e4VarZza;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzhh)).booleanValue() && zzeycVar.zzah) {
            ((zzezs) zzeawVar.zzb).zzn(this.zza, e4Var2, zzeyoVar.zza.zza.zzd, zzeycVar.zzw.toString(), i0.j(zzeycVar.zzt), (zzbnl) zzeawVar.zzc);
        } else {
            ((zzezs) zzeawVar.zzb).zzm(this.zza, e4Var2, zzeyoVar.zza.zza.zzd, zzeycVar.zzw.toString(), i0.j(zzeycVar.zzt), (zzbnl) zzeawVar.zzc);
        }
    }

    public final /* synthetic */ zzfut zzc(View view, zzeyc zzeycVar, Object obj) {
        return zzfuj.zzh(zzcpy.zza(this.zza, view, zzeycVar));
    }
}
