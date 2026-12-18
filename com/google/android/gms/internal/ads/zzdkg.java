package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.google.android.gms.common.internal.l;
import java.util.Collections;
import va.q;
import wa.h2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdkg extends zzbjz implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, zzbdi {
    private View zza;
    private h2 zzb;
    private zzdgd zzc;
    private boolean zzd = false;
    private boolean zze = false;

    public zzdkg(zzdgd zzdgdVar, zzdgi zzdgiVar) {
        this.zza = zzdgiVar.zzf();
        this.zzb = zzdgiVar.zzj();
        this.zzc = zzdgdVar;
        if (zzdgiVar.zzr() != null) {
            zzdgiVar.zzr().zzam(this);
        }
    }

    private final void zzg() {
        View view;
        zzdgd zzdgdVar = this.zzc;
        if (zzdgdVar == null || (view = this.zza) == null) {
            return;
        }
        zzdgdVar.zzA(view, Collections.emptyMap(), Collections.emptyMap(), zzdgd.zzW(this.zza));
    }

    private final void zzh() {
        View view = this.zza;
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.zza);
        }
    }

    private static final void zzi(zzbkd zzbkdVar, int i10) {
        try {
            zzbkdVar.zze(i10);
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        zzg();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzbka
    public final h2 zzb() {
        l.d("#008 Must be called on the main UI thread.");
        if (!this.zzd) {
            return this.zzb;
        }
        zzbza.zzg("getVideoController: Instream ad should not be used after destroyed");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbka
    public final zzbdu zzc() {
        l.d("#008 Must be called on the main UI thread.");
        if (this.zzd) {
            zzbza.zzg("getVideoController: Instream ad should not be used after destroyed");
            return null;
        }
        zzdgd zzdgdVar = this.zzc;
        if (zzdgdVar == null || zzdgdVar.zzc() == null) {
            return null;
        }
        return zzdgdVar.zzc().zza();
    }

    @Override // com.google.android.gms.internal.ads.zzbka
    public final void zzd() {
        l.d("#008 Must be called on the main UI thread.");
        zzh();
        zzdgd zzdgdVar = this.zzc;
        if (zzdgdVar != null) {
            zzdgdVar.zzb();
        }
        this.zzc = null;
        this.zza = null;
        this.zzb = null;
        this.zzd = true;
    }

    @Override // com.google.android.gms.internal.ads.zzbka
    public final void zze(sb.a aVar) {
        l.d("#008 Must be called on the main UI thread.");
        zzf(aVar, new zzdkf(this));
    }

    @Override // com.google.android.gms.internal.ads.zzbka
    public final void zzf(sb.a aVar, zzbkd zzbkdVar) {
        l.d("#008 Must be called on the main UI thread.");
        if (this.zzd) {
            zzbza.zzg("Instream ad can not be shown after destroy().");
            zzi(zzbkdVar, 2);
            return;
        }
        View view = this.zza;
        if (view == null || this.zzb == null) {
            zzbza.zzg("Instream internal error: ".concat(view == null ? "can not get video view." : "can not get video controller."));
            zzi(zzbkdVar, 0);
            return;
        }
        if (this.zze) {
            zzbza.zzg("Instream ad should not be used again.");
            zzi(zzbkdVar, 1);
            return;
        }
        this.zze = true;
        zzh();
        ((ViewGroup) sb.b.I(aVar)).addView(this.zza, new ViewGroup.LayoutParams(-1, -1));
        q qVar = q.B;
        zzcaa zzcaaVar = qVar.A;
        zzcaa.zza(this.zza, this);
        zzcaa zzcaaVar2 = qVar.A;
        zzcaa.zzb(this.zza, this);
        zzg();
        try {
            zzbkdVar.zzf();
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }
}
