package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import wa.n0;
import wa.v3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbge extends zzbfh {
    private final ra.f zza;

    public zzbge(ra.f fVar) {
    }

    public static /* bridge */ /* synthetic */ ra.f zzc(zzbge zzbgeVar) {
        zzbgeVar.getClass();
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbfi
    public final void zze(n0 n0Var, sb.a aVar) {
        if (n0Var == null || aVar == null) {
            return;
        }
        AdManagerAdView adManagerAdView = new AdManagerAdView((Context) sb.b.I(aVar));
        try {
            if (n0Var.zzi() instanceof v3) {
                v3 v3Var = (v3) n0Var.zzi();
                adManagerAdView.setAdListener(v3Var != null ? v3Var.f17808a : null);
            }
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
        try {
            if (n0Var.zzj() instanceof zzatt) {
                zzatt zzattVar = (zzatt) n0Var.zzj();
                adManagerAdView.setAppEventListener(zzattVar != null ? zzattVar.zzb() : null);
            }
        } catch (RemoteException e10) {
            zzbza.zzh("", e10);
        }
        zzbyt.zza.post(new zzbgd(this, adManagerAdView, n0Var));
    }
}
