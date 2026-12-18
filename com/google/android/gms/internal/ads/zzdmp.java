package com.google.android.gms.internal.ads;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import java.util.Map;
import java.util.concurrent.Executor;
import wa.u;
import xa.r;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdmp {
    private final zzcum zza;
    private final zzdca zzb;
    private final zzcvv zzc;
    private final zzcwi zzd;
    private final zzcwu zze;
    private final zzczi zzf;
    private final Executor zzg;
    private final zzdbw zzh;
    private final zzcng zzi;
    private final va.b zzj;
    private final zzbwb zzk;
    private final zzapw zzl;
    private final zzcyz zzm;
    private final zzeaf zzn;
    private final zzfff zzo;
    private final zzdpi zzp;
    private final zzfdk zzq;

    public zzdmp(zzcum zzcumVar, zzcvv zzcvvVar, zzcwi zzcwiVar, zzcwu zzcwuVar, zzczi zzcziVar, Executor executor, zzdbw zzdbwVar, zzcng zzcngVar, va.b bVar, zzbwb zzbwbVar, zzapw zzapwVar, zzcyz zzcyzVar, zzeaf zzeafVar, zzfff zzfffVar, zzdpi zzdpiVar, zzfdk zzfdkVar, zzdca zzdcaVar) {
        this.zza = zzcumVar;
        this.zzc = zzcvvVar;
        this.zzd = zzcwiVar;
        this.zze = zzcwuVar;
        this.zzf = zzcziVar;
        this.zzg = executor;
        this.zzh = zzdbwVar;
        this.zzi = zzcngVar;
        this.zzj = bVar;
        this.zzk = zzbwbVar;
        this.zzl = zzapwVar;
        this.zzm = zzcyzVar;
        this.zzn = zzeafVar;
        this.zzo = zzfffVar;
        this.zzp = zzdpiVar;
        this.zzq = zzfdkVar;
        this.zzb = zzdcaVar;
    }

    public static final zzfut zzj(zzcei zzceiVar, String str, String str2) {
        final zzbzs zzbzsVar = new zzbzs();
        zzceiVar.zzN().zzA(new zzcft() { // from class: com.google.android.gms.internal.ads.zzdmn
            @Override // com.google.android.gms.internal.ads.zzcft
            public final void zza(boolean z10) {
                zzbzs zzbzsVar2 = zzbzsVar;
                if (z10) {
                    zzbzsVar2.zzd(null);
                } else {
                    zzbzsVar2.zze(new Exception("Ad Web View failed to load."));
                }
            }
        });
        zzceiVar.zzab(str, str2, null);
        return zzbzsVar;
    }

    public final /* synthetic */ void zzc() {
        this.zza.onAdClicked();
    }

    public final /* synthetic */ void zzd(String str, String str2) {
        this.zzf.zzbz(str, str2);
    }

    public final /* synthetic */ void zze() {
        this.zzc.zzb();
    }

    public final void zzf(View view) {
        this.zzj.f17112b = true;
    }

    public final /* synthetic */ void zzg(zzcei zzceiVar, zzcei zzceiVar2, Map map) {
        this.zzi.zzh(zzceiVar);
    }

    public final boolean zzh(View view, MotionEvent motionEvent) {
        this.zzj.f17112b = true;
        if (view == null) {
            return false;
        }
        view.performClick();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzi(final zzcei zzceiVar, boolean z10, zzbhr zzbhrVar) {
        zzaps zzapsVarZzc;
        zzceiVar.zzN().zzM(new wa.a() { // from class: com.google.android.gms.internal.ads.zzdmg
            @Override // wa.a
            public final void onAdClicked() {
                this.zza.zzc();
            }
        }, this.zzd, this.zze, new zzbgk() { // from class: com.google.android.gms.internal.ads.zzdmh
            @Override // com.google.android.gms.internal.ads.zzbgk
            public final void zzbz(String str, String str2) {
                this.zza.zzd(str, str2);
            }
        }, new r() { // from class: com.google.android.gms.internal.ads.zzdmi
            @Override // xa.r
            public final void zzg() {
                this.zza.zze();
            }
        }, z10, zzbhrVar, this.zzj, new zzdmo(this), this.zzk, this.zzn, this.zzo, this.zzp, this.zzq, null, this.zzb, null, null);
        zzceiVar.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.gms.internal.ads.zzdmj
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                this.zza.zzh(view, motionEvent);
                return false;
            }
        });
        zzceiVar.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzdmk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.zza.zzf(view);
            }
        });
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzcj)).booleanValue() && (zzapsVarZzc = this.zzl.zzc()) != null) {
            zzapsVarZzc.zzo((View) zzceiVar);
        }
        this.zzh.zzm(zzceiVar, this.zzg);
        this.zzh.zzm(new zzatf() { // from class: com.google.android.gms.internal.ads.zzdml
            @Override // com.google.android.gms.internal.ads.zzatf
            public final void zzc(zzate zzateVar) {
                zzcfv zzcfvVarZzN = zzceiVar.zzN();
                Rect rect = zzateVar.zzd;
                zzcfvVarZzN.zzp(rect.left, rect.top, false);
            }
        }, this.zzg);
        this.zzh.zza((View) zzceiVar);
        zzceiVar.zzad("/trackActiveViewUnit", new zzbhp() { // from class: com.google.android.gms.internal.ads.zzdmm
            @Override // com.google.android.gms.internal.ads.zzbhp
            public final void zza(Object obj, Map map) {
                this.zza.zzg(zzceiVar, (zzcei) obj, map);
            }
        });
        this.zzi.zzi(zzceiVar);
    }
}
