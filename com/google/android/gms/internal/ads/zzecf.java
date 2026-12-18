package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import java.util.concurrent.ExecutionException;
import wa.h2;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzecf implements zzeba {
    private final Context zza;
    private final zzcph zzb;
    private View zzc;
    private zzbno zzd;

    public zzecf(Context context, zzcph zzcphVar) {
        this.zza = context;
        this.zzb = zzcphVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzeba
    public final Object zza(zzeyo zzeyoVar, final zzeyc zzeycVar, final zzeaw zzeawVar) throws zzezc {
        final View view;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzhh)).booleanValue() && zzeycVar.zzah) {
            try {
                view = (View) sb.b.I(this.zzd.zze());
                boolean zZzf = this.zzd.zzf();
                if (view == null) {
                    throw new zzezc(new Exception("BannerRtbAdapterWrapper interscrollerView should not be null"));
                }
                if (zZzf) {
                    try {
                        view = (View) zzfuj.zzm(zzfuj.zzh(null), new zzftq() { // from class: com.google.android.gms.internal.ads.zzecb
                            @Override // com.google.android.gms.internal.ads.zzftq
                            public final zzfut zza(Object obj) {
                                return this.zza.zzc(view, zzeycVar, obj);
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
            view = this.zzc;
        }
        zzcol zzcolVarZza = this.zzb.zza(new zzcrb(zzeyoVar, zzeycVar, zzeawVar.zza), new zzcor(view, null, new zzcqk() { // from class: com.google.android.gms.internal.ads.zzecc
            @Override // com.google.android.gms.internal.ads.zzcqk
            public final h2 zza() throws zzezc {
                try {
                    return ((zzbpc) zzeawVar.zzb).zze();
                } catch (RemoteException e11) {
                    throw new zzezc(e11);
                }
            }
        }, (zzeyd) zzeycVar.zzv.get(0)));
        zzcolVarZza.zzg().zza(view);
        ((zzecq) zzeawVar.zzc).zzc(zzcolVarZza.zzi());
        return zzcolVarZza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzeba
    public final void zzb(zzeyo zzeyoVar, zzeyc zzeycVar, zzeaw zzeawVar) throws zzezc {
        try {
            ((zzbpc) zzeawVar.zzb).zzq(zzeycVar.zzaa);
            zzecd zzecdVar = null;
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzhh)).booleanValue() && zzeycVar.zzah) {
                ((zzbpc) zzeawVar.zzb).zzk(zzeycVar.zzV, zzeycVar.zzw.toString(), zzeyoVar.zza.zza.zzd, new sb.b(this.zza), new zzece(this, zzeawVar, zzecdVar), (zzbnl) zzeawVar.zzc, zzeyoVar.zza.zza.zze);
            } else {
                ((zzbpc) zzeawVar.zzb).zzj(zzeycVar.zzV, zzeycVar.zzw.toString(), zzeyoVar.zza.zza.zzd, new sb.b(this.zza), new zzece(this, zzeawVar, zzecdVar), (zzbnl) zzeawVar.zzc, zzeyoVar.zza.zza.zze);
            }
        } catch (RemoteException e4) {
            throw new zzezc(e4);
        }
    }

    public final /* synthetic */ zzfut zzc(View view, zzeyc zzeycVar, Object obj) {
        return zzfuj.zzh(zzcpy.zza(this.zza, view, zzeycVar));
    }
}
