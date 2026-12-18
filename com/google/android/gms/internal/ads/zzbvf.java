package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import javax.annotation.ParametersAreNonnullByDefault;
import oa.i;
import oa.n;
import oa.o;
import wa.d4;
import wa.e2;
import wa.m3;
import wa.n3;
import wa.o2;
import wa.p;
import wa.q;
import wa.s;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbvf extends fb.c {
    private final String zza;
    private final zzbuw zzb;
    private final Context zzc;
    private final zzbvo zzd;
    private fb.a zze;
    private n zzf;
    private i zzg;

    public zzbvf(Context context, String str) {
        this.zzc = context.getApplicationContext();
        this.zza = str;
        q qVar = s.f17771f.f17773b;
        zzbnc zzbncVar = new zzbnc();
        qVar.getClass();
        this.zzb = (zzbuw) new p(context, str, zzbncVar).d(context, false);
        this.zzd = new zzbvo();
    }

    @Override // fb.c
    public final Bundle getAdMetadata() {
        try {
            zzbuw zzbuwVar = this.zzb;
            if (zzbuwVar != null) {
                return zzbuwVar.zzb();
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
        return new Bundle();
    }

    @Override // fb.c
    public final String getAdUnitId() {
        return this.zza;
    }

    @Override // fb.c
    public final i getFullScreenContentCallback() {
        return this.zzg;
    }

    @Override // fb.c
    public final fb.a getOnAdMetadataChangedListener() {
        return this.zze;
    }

    @Override // fb.c
    public final n getOnPaidEventListener() {
        return this.zzf;
    }

    @Override // fb.c
    public final oa.q getResponseInfo() {
        e2 e2VarZzc = null;
        try {
            zzbuw zzbuwVar = this.zzb;
            if (zzbuwVar != null) {
                e2VarZzc = zzbuwVar.zzc();
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
        return new oa.q(e2VarZzc);
    }

    @Override // fb.c
    public final fb.b getRewardItem() {
        rb.a aVar = fb.b.S;
        try {
            zzbuw zzbuwVar = this.zzb;
            zzbut zzbutVarZzd = zzbuwVar != null ? zzbuwVar.zzd() : null;
            return zzbutVarZzd == null ? aVar : new zzbvg(zzbutVarZzd);
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
            return aVar;
        }
    }

    @Override // fb.c
    public final void setFullScreenContentCallback(i iVar) {
        this.zzg = iVar;
        this.zzd.zzb(iVar);
    }

    @Override // fb.c
    public final void setImmersiveMode(boolean z10) {
        try {
            zzbuw zzbuwVar = this.zzb;
            if (zzbuwVar != null) {
                zzbuwVar.zzh(z10);
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // fb.c
    public final void setOnAdMetadataChangedListener(fb.a aVar) {
        try {
            this.zze = aVar;
            zzbuw zzbuwVar = this.zzb;
            if (zzbuwVar != null) {
                zzbuwVar.zzi(new m3(aVar));
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // fb.c
    public final void setOnPaidEventListener(n nVar) {
        try {
            this.zzf = nVar;
            zzbuw zzbuwVar = this.zzb;
            if (zzbuwVar != null) {
                zzbuwVar.zzj(new n3(nVar));
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // fb.c
    public final void setServerSideVerificationOptions(fb.e eVar) {
    }

    @Override // fb.c
    public final void show(Activity activity, o oVar) {
        this.zzd.zzc(oVar);
        if (activity == null) {
            zzbza.zzj("The activity for show is null, will proceed with show using the context provided when loading the ad.");
        }
        try {
            zzbuw zzbuwVar = this.zzb;
            if (zzbuwVar != null) {
                zzbuwVar.zzk(this.zzd);
                this.zzb.zzm(new sb.b(activity));
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    public final void zza(o2 o2Var, fb.d dVar) {
        try {
            zzbuw zzbuwVar = this.zzb;
            if (zzbuwVar != null) {
                zzbuwVar.zzf(d4.a(this.zzc, o2Var), new zzbvj(dVar, this));
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }
}
