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
public final class zzbvq extends gb.a {
    private final String zza;
    private final zzbuw zzb;
    private final Context zzc;
    private final zzbvo zzd;
    private i zze;
    private fb.a zzf;
    private n zzg;

    public zzbvq(Context context, String str) {
        this.zza = str;
        this.zzc = context.getApplicationContext();
        q qVar = s.f17771f.f17773b;
        zzbnc zzbncVar = new zzbnc();
        qVar.getClass();
        this.zzb = (zzbuw) new p(context, str, zzbncVar).d(context, false);
        this.zzd = new zzbvo();
    }

    @Override // gb.a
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

    @Override // gb.a
    public final String getAdUnitId() {
        return this.zza;
    }

    @Override // gb.a
    public final i getFullScreenContentCallback() {
        return this.zze;
    }

    @Override // gb.a
    public final fb.a getOnAdMetadataChangedListener() {
        return this.zzf;
    }

    @Override // gb.a
    public final n getOnPaidEventListener() {
        return this.zzg;
    }

    @Override // gb.a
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

    @Override // gb.a
    public final fb.b getRewardItem() {
        try {
            zzbuw zzbuwVar = this.zzb;
            zzbut zzbutVarZzd = zzbuwVar != null ? zzbuwVar.zzd() : null;
            if (zzbutVarZzd != null) {
                return new zzbvg(zzbutVarZzd);
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
        return fb.b.S;
    }

    @Override // gb.a
    public final void setFullScreenContentCallback(i iVar) {
        this.zze = iVar;
        this.zzd.zzb(iVar);
    }

    @Override // gb.a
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

    @Override // gb.a
    public final void setOnAdMetadataChangedListener(fb.a aVar) {
        this.zzf = aVar;
        try {
            zzbuw zzbuwVar = this.zzb;
            if (zzbuwVar != null) {
                zzbuwVar.zzi(new m3(aVar));
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // gb.a
    public final void setOnPaidEventListener(n nVar) {
        this.zzg = nVar;
        try {
            zzbuw zzbuwVar = this.zzb;
            if (zzbuwVar != null) {
                zzbuwVar.zzj(new n3(nVar));
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // gb.a
    public final void setServerSideVerificationOptions(fb.e eVar) {
        try {
            zzbuw zzbuwVar = this.zzb;
            if (zzbuwVar != null) {
                zzbuwVar.zzl(new zzbvk(eVar));
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // gb.a
    public final void show(Activity activity, o oVar) {
        this.zzd.zzc(oVar);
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

    public final void zza(o2 o2Var, gb.b bVar) {
        try {
            zzbuw zzbuwVar = this.zzb;
            if (zzbuwVar != null) {
                zzbuwVar.zzg(d4.a(this.zzc, o2Var), new zzbvp(bVar, this));
            }
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }
}
