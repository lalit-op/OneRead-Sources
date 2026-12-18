package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcay {
    private final Context zza;
    private final zzcbj zzb;
    private final ViewGroup zzc;
    private zzcax zzd;

    public zzcay(Context context, ViewGroup viewGroup, zzcei zzceiVar) {
        this.zza = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zzc = viewGroup;
        this.zzb = zzceiVar;
        this.zzd = null;
    }

    public final zzcax zza() {
        return this.zzd;
    }

    public final void zzb(int i10, int i11, int i12, int i13) {
        l.d("The underlay may only be modified from the UI thread.");
        zzcax zzcaxVar = this.zzd;
        if (zzcaxVar != null) {
            zzcaxVar.zzF(i10, i11, i12, i13);
        }
    }

    public final void zzc(int i10, int i11, int i12, int i13, int i14, boolean z10, zzcbi zzcbiVar, Integer num) {
        if (this.zzd != null) {
            return;
        }
        zzbbb.zza(this.zzb.zzm().zza(), this.zzb.zzk(), "vpr2");
        Context context = this.zza;
        zzcbj zzcbjVar = this.zzb;
        zzcax zzcaxVar = new zzcax(context, zzcbjVar, i14, z10, zzcbjVar.zzm().zza(), zzcbiVar, num);
        this.zzd = zzcaxVar;
        this.zzc.addView(zzcaxVar, 0, new ViewGroup.LayoutParams(-1, -1));
        this.zzd.zzF(i10, i11, i12, i13);
        this.zzb.zzz(false);
    }

    public final void zzd() {
        l.d("onDestroy must be called from the UI thread.");
        zzcax zzcaxVar = this.zzd;
        if (zzcaxVar != null) {
            zzcaxVar.zzo();
            this.zzc.removeView(this.zzd);
            this.zzd = null;
        }
    }

    public final void zze() {
        l.d("onPause must be called from the UI thread.");
        zzcax zzcaxVar = this.zzd;
        if (zzcaxVar != null) {
            zzcaxVar.zzu();
        }
    }

    public final void zzf(int i10) {
        zzcax zzcaxVar = this.zzd;
        if (zzcaxVar != null) {
            zzcaxVar.zzC(i10);
        }
    }
}
