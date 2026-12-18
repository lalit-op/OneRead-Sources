package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.util.concurrent.Executor;
import wa.u;
import ya.k0;
import ya.x0;
import ya.z0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdhi {
    static final ImageView.ScaleType zza = ImageView.ScaleType.CENTER_INSIDE;
    private final z0 zzb;
    private final zzeyx zzc;
    private final zzdgn zzd;
    private final zzdgi zze;
    private final zzdhu zzf;
    private final zzdic zzg;
    private final Executor zzh;
    private final Executor zzi;
    private final zzbdl zzj;
    private final zzdgf zzk;

    public zzdhi(z0 z0Var, zzeyx zzeyxVar, zzdgn zzdgnVar, zzdgi zzdgiVar, zzdhu zzdhuVar, zzdic zzdicVar, Executor executor, Executor executor2, zzdgf zzdgfVar) {
        this.zzb = z0Var;
        this.zzc = zzeyxVar;
        this.zzj = zzeyxVar.zzi;
        this.zzd = zzdgnVar;
        this.zze = zzdgiVar;
        this.zzf = zzdhuVar;
        this.zzg = zzdicVar;
        this.zzh = executor;
        this.zzi = executor2;
        this.zzk = zzdgfVar;
    }

    private static void zzg(RelativeLayout.LayoutParams layoutParams, int i10) {
        if (i10 == 0) {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        } else if (i10 == 2) {
            layoutParams.addRule(12);
            layoutParams.addRule(11);
        } else if (i10 != 3) {
            layoutParams.addRule(10);
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(12);
            layoutParams.addRule(9);
        }
    }

    private final boolean zzh(ViewGroup viewGroup, boolean z10) {
        View viewZzf = z10 ? this.zze.zzf() : this.zze.zzg();
        if (viewZzf == null) {
            return false;
        }
        viewGroup.removeAllViews();
        if (viewZzf.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewZzf.getParent()).removeView(viewZzf);
        }
        viewGroup.addView(viewZzf, ((Boolean) u.d.f17802c.zzb(zzbar.zzds)).booleanValue() ? new FrameLayout.LayoutParams(-1, -1, 17) : new FrameLayout.LayoutParams(-2, -2, 17));
        return true;
    }

    public final /* synthetic */ void zza(ViewGroup viewGroup) {
        zzdgi zzdgiVar = this.zze;
        if (zzdgiVar.zzf() != null) {
            boolean z10 = viewGroup != null;
            if (zzdgiVar.zzc() == 2 || zzdgiVar.zzc() == 1) {
                this.zzb.p(this.zzc.zzf, String.valueOf(zzdgiVar.zzc()), z10);
            } else if (zzdgiVar.zzc() == 6) {
                this.zzb.p(this.zzc.zzf, "2", z10);
                this.zzb.p(this.zzc.zzf, "1", z10);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0190  */
    public final void zzb(zzdie zzdieVar) {
        ViewGroup viewGroup;
        View viewZze;
        final ViewGroup viewGroup2;
        zzbdu zzbduVarZza;
        Drawable drawable;
        ImageView.ScaleType scaleType;
        if (!this.zzd.zzf() && !this.zzd.zze()) {
            viewGroup = null;
            break;
        }
        String[] strArr = {"1098", "3011"};
        int i10 = 0;
        while (true) {
            if (i10 >= 2) {
                viewGroup = null;
                break;
            }
            View viewZzg = zzdieVar.zzg(strArr[i10]);
            if (viewZzg != null && (viewZzg instanceof ViewGroup)) {
                viewGroup = (ViewGroup) viewZzg;
                break;
            }
            i10++;
        }
        Context context = zzdieVar.zzf().getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        zzdgi zzdgiVar = this.zze;
        if (zzdgiVar.zze() != null) {
            viewZze = zzdgiVar.zze();
            zzbdl zzbdlVar = this.zzj;
            if (zzbdlVar != null && viewGroup == null) {
                zzg(layoutParams, zzbdlVar.zze);
                viewZze.setLayoutParams(layoutParams);
            }
        } else if (zzdgiVar.zzl() instanceof zzbdg) {
            zzbdg zzbdgVar = (zzbdg) zzdgiVar.zzl();
            if (viewGroup == null) {
                zzg(layoutParams, zzbdgVar.zzc());
            }
            View zzbdhVar = new zzbdh(context, zzbdgVar, layoutParams);
            zzbdhVar.setContentDescription((CharSequence) u.d.f17802c.zzb(zzbar.zzdq));
            viewZze = zzbdhVar;
        } else {
            viewZze = null;
        }
        if (viewZze != null) {
            if (viewZze.getParent() instanceof ViewGroup) {
                ((ViewGroup) viewZze.getParent()).removeView(viewZze);
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(viewZze);
            } else {
                com.google.android.gms.ads.formats.zza zzaVar = new com.google.android.gms.ads.formats.zza(zzdieVar.zzf().getContext());
                zzaVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                zzaVar.addView(viewZze);
                FrameLayout frameLayoutZzh = zzdieVar.zzh();
                if (frameLayoutZzh != null) {
                    frameLayoutZzh.addView(zzaVar);
                }
            }
            zzdieVar.zzq(zzdieVar.zzk(), viewZze, true);
        }
        zzfqk zzfqkVar = zzdhe.zza;
        int size = zzfqkVar.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                viewGroup2 = null;
                break;
            }
            View viewZzg2 = zzdieVar.zzg((String) zzfqkVar.get(i11));
            i11++;
            if (viewZzg2 instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) viewZzg2;
                break;
            }
        }
        this.zzi.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdhf
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza(viewGroup2);
            }
        });
        if (viewGroup2 == null) {
            return;
        }
        if (zzh(viewGroup2, true)) {
            zzdgi zzdgiVar2 = this.zze;
            if (zzdgiVar2.zzr() != null) {
                zzdgiVar2.zzr().zzao(new zzdhh(zzdieVar, viewGroup2));
                return;
            }
            return;
        }
        zzbaj zzbajVar = zzbar.zziT;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() && zzh(viewGroup2, false)) {
            zzdgi zzdgiVar3 = this.zze;
            if (zzdgiVar3.zzp() != null) {
                zzdgiVar3.zzp().zzao(new zzdhh(zzdieVar, viewGroup2));
                return;
            }
            return;
        }
        viewGroup2.removeAllViews();
        View viewZzf = zzdieVar.zzf();
        Context context2 = viewZzf != null ? viewZzf.getContext() : null;
        if (context2 == null || (zzbduVarZza = this.zzk.zza()) == null) {
            return;
        }
        try {
            sb.a aVarZzi = zzbduVarZza.zzi();
            if (aVarZzi == null || (drawable = (Drawable) sb.b.I(aVarZzi)) == null) {
                return;
            }
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            sb.a aVarZzj = zzdieVar.zzj();
            if (aVarZzj == null) {
                scaleType = zza;
            } else if (((Boolean) uVar.f17802c.zzb(zzbar.zzfK)).booleanValue()) {
                scaleType = (ImageView.ScaleType) sb.b.I(aVarZzj);
            } else {
                scaleType = zza;
            }
            imageView.setScaleType(scaleType);
            imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            viewGroup2.addView(imageView);
        } catch (RemoteException unused) {
            zzbza.zzj("Could not get main image drawable");
        }
    }

    public final void zzc(zzdie zzdieVar) {
        if (zzdieVar == null || this.zzf == null || zzdieVar.zzh() == null || !this.zzd.zzg()) {
            return;
        }
        try {
            zzdieVar.zzh().addView(this.zzf.zza());
        } catch (zzcet e4) {
            x0.b("web view can not be obtained", e4);
        }
    }

    public final void zzd(zzdie zzdieVar) {
        if (zzdieVar == null) {
            return;
        }
        Context context = zzdieVar.zzf().getContext();
        if (k0.g(context, this.zzd.zza)) {
            if (!(context instanceof Activity)) {
                zzbza.zze("Activity context is needed for policy validator.");
                return;
            }
            if (this.zzg == null || zzdieVar.zzh() == null) {
                return;
            }
            try {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                windowManager.addView(this.zzg.zza(zzdieVar.zzh(), windowManager), k0.a());
            } catch (zzcet e4) {
                x0.b("web view can not be obtained", e4);
            }
        }
    }

    public final void zze(final zzdie zzdieVar) {
        this.zzh.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdhg
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzb(zzdieVar);
            }
        });
    }

    public final boolean zzf(ViewGroup viewGroup) {
        return zzh(viewGroup, true);
    }
}
