package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import wa.n0;
import wa.s2;

/* JADX INFO: loaded from: classes2.dex */
final class zzbgd implements Runnable {
    final /* synthetic */ AdManagerAdView zza;
    final /* synthetic */ n0 zzb;
    final /* synthetic */ zzbge zzc;

    public zzbgd(zzbge zzbgeVar, AdManagerAdView adManagerAdView, n0 n0Var) {
        this.zzc = zzbgeVar;
        this.zza = adManagerAdView;
        this.zzb = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        AdManagerAdView adManagerAdView = this.zza;
        n0 n0Var = this.zzb;
        s2 s2Var = adManagerAdView.f7019a;
        s2Var.getClass();
        try {
            sb.a aVarZzn = n0Var.zzn();
            if (aVarZzn != null && ((View) sb.b.I(aVarZzn)).getParent() == null) {
                s2Var.f17788l.addView((View) sb.b.I(aVarZzn));
                s2Var.f17785i = n0Var;
                z10 = true;
            } else {
                z10 = false;
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
        if (z10) {
            zzbge.zzc(this.zzc);
            throw null;
        }
        zzbza.zzj("Could not bind.");
    }
}
