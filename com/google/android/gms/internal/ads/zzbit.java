package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.common.internal.l;
import wa.q;
import wa.s;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbit {
    private final Context zza;
    private final sa.b zzb;
    private zzbip zzc;

    public zzbit(Context context, sa.b bVar) {
        l.h(context);
        l.h(bVar);
        this.zza = context;
        this.zzb = bVar;
        zzbar.zzc(context);
    }

    public static final boolean zzc(String str) {
        zzbaj zzbajVar = zzbar.zziO;
        u uVar = u.d;
        if (!((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            return false;
        }
        l.h(str);
        if (str.length() > ((Integer) uVar.f17802c.zzb(zzbar.zziQ)).intValue()) {
            zzbza.zze("H5 GMSG exceeds max length");
            return false;
        }
        Uri uri = Uri.parse(str);
        return "gmsg".equals(uri.getScheme()) && "mobileads.google.com".equals(uri.getHost()) && "/h5ads".equals(uri.getPath());
    }

    private final void zzd() {
        if (this.zzc != null) {
            return;
        }
        q qVar = s.f17771f.f17773b;
        Context context = this.zza;
        zzbnc zzbncVar = new zzbnc();
        sa.b bVar = this.zzb;
        qVar.getClass();
        this.zzc = (zzbip) new wa.f(context, zzbncVar, bVar).d(context, false);
    }

    public final void zza() {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zziO)).booleanValue()) {
            zzd();
            zzbip zzbipVar = this.zzc;
            if (zzbipVar != null) {
                try {
                    zzbipVar.zze();
                } catch (RemoteException e4) {
                    zzbza.zzl("#007 Could not call remote method.", e4);
                }
            }
        }
    }

    public final boolean zzb(String str) {
        if (!zzc(str)) {
            return false;
        }
        zzd();
        zzbip zzbipVar = this.zzc;
        if (zzbipVar == null) {
            return false;
        }
        try {
            zzbipVar.zzf(str);
            return true;
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
            return true;
        }
    }
}
