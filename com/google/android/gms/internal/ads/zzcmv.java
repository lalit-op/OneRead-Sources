package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.concurrent.GuardedBy;
import va.q;
import wa.r2;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcmv implements zzcuo, zzcwc, zzcvi, wa.a, zzcve {
    private final Context zza;
    private final Executor zzb;
    private final Executor zzc;
    private final ScheduledExecutorService zzd;
    private final zzeyo zze;
    private final zzeyc zzf;
    private final zzffb zzg;
    private final zzezg zzh;
    private final zzapw zzi;
    private final zzbbt zzj;
    private final zzfen zzk;
    private final WeakReference zzl;
    private final WeakReference zzm;
    private final zzctr zzn;

    @GuardedBy("this")
    private boolean zzo;
    private final AtomicBoolean zzp = new AtomicBoolean();
    private final zzbbv zzq;

    public zzcmv(Context context, Executor executor, Executor executor2, ScheduledExecutorService scheduledExecutorService, zzeyo zzeyoVar, zzeyc zzeycVar, zzffb zzffbVar, zzezg zzezgVar, View view, zzcei zzceiVar, zzapw zzapwVar, zzbbt zzbbtVar, zzbbv zzbbvVar, zzfen zzfenVar, zzctr zzctrVar, byte[] bArr) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = executor2;
        this.zzd = scheduledExecutorService;
        this.zze = zzeyoVar;
        this.zzf = zzeycVar;
        this.zzg = zzffbVar;
        this.zzh = zzezgVar;
        this.zzi = zzapwVar;
        this.zzl = new WeakReference(view);
        this.zzm = new WeakReference(zzceiVar);
        this.zzj = zzbbtVar;
        this.zzq = zzbbvVar;
        this.zzk = zzfenVar;
        this.zzn = zzctrVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzs() {
        int i10;
        zzbaj zzbajVar = zzbar.zzda;
        u uVar = u.d;
        String strZzh = ((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() ? this.zzi.zzc().zzh(this.zza, (View) this.zzl.get(), null) : null;
        if ((((Boolean) uVar.f17802c.zzb(zzbar.zzal)).booleanValue() && this.zze.zzb.zzb.zzg) || !((Boolean) zzbcj.zzh.zze()).booleanValue()) {
            zzezg zzezgVar = this.zzh;
            zzffb zzffbVar = this.zzg;
            zzeyo zzeyoVar = this.zze;
            zzeyc zzeycVar = this.zzf;
            zzezgVar.zza(zzffbVar.zzd(zzeyoVar, zzeycVar, false, strZzh, null, zzeycVar.zzd));
            return;
        }
        if (((Boolean) zzbcj.zzg.zze()).booleanValue() && ((i10 = this.zzf.zzb) == 1 || i10 == 2 || i10 == 5)) {
        }
        zzfuj.zzq((zzfua) zzfuj.zzn(zzfua.zzv(zzfuj.zzh(null)), ((Long) uVar.f17802c.zzb(zzbar.zzaP)).longValue(), TimeUnit.MILLISECONDS, this.zzd), new zzcmu(this, strZzh), this.zzb);
    }

    private final void zzt(final int i10, final int i11) {
        View view;
        if (i10 <= 0 || !((view = (View) this.zzl.get()) == null || view.getHeight() == 0 || view.getWidth() == 0)) {
            zzs();
        } else {
            this.zzd.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmo
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzi(i10, i11);
                }
            }, i11, TimeUnit.MILLISECONDS);
        }
    }

    @Override // wa.a
    public final void onAdClicked() {
        if (!(((Boolean) u.d.f17802c.zzb(zzbar.zzal)).booleanValue() && this.zze.zzb.zzb.zzg) && ((Boolean) zzbcj.zzd.zze()).booleanValue()) {
            zzfuj.zzq(zzfuj.zze(zzfua.zzv(this.zzj.zza()), Throwable.class, new zzfnj() { // from class: com.google.android.gms.internal.ads.zzcmp
                @Override // com.google.android.gms.internal.ads.zzfnj
                public final Object apply(Object obj) {
                    return "failure_click_attok";
                }
            }, zzbzn.zzf), new zzcmt(this), this.zzb);
            return;
        }
        zzezg zzezgVar = this.zzh;
        zzffb zzffbVar = this.zzg;
        zzeyo zzeyoVar = this.zze;
        zzeyc zzeycVar = this.zzf;
        zzezgVar.zzc(zzffbVar.zzc(zzeyoVar, zzeycVar, zzeycVar.zzc), true == q.B.f17163g.zzx(this.zza) ? 2 : 1);
    }

    @Override // com.google.android.gms.internal.ads.zzcuo
    public final void zzbr() {
        zzezg zzezgVar = this.zzh;
        zzffb zzffbVar = this.zzg;
        zzeyo zzeyoVar = this.zze;
        zzeyc zzeycVar = this.zzf;
        zzezgVar.zza(zzffbVar.zzc(zzeyoVar, zzeycVar, zzeycVar.zzh));
    }

    public final /* synthetic */ void zzg() {
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcms
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzs();
            }
        });
    }

    public final /* synthetic */ void zzh(int i10, int i11) {
        zzt(i10 - 1, i11);
    }

    public final /* synthetic */ void zzi(final int i10, final int i11) {
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmq
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzh(i10, i11);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcuo
    public final void zzj() {
    }

    @Override // com.google.android.gms.internal.ads.zzcve
    public final void zzk(r2 r2Var) {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzbo)).booleanValue()) {
            this.zzh.zza(this.zzg.zzc(this.zze, this.zzf, zzffb.zzf(2, r2Var.f17767a, this.zzf.zzp)));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcvi
    public final void zzl() {
        if (this.zzp.compareAndSet(false, true)) {
            zzbaj zzbajVar = zzbar.zzdh;
            u uVar = u.d;
            int iIntValue = ((Integer) uVar.f17802c.zzb(zzbajVar)).intValue();
            if (iIntValue > 0) {
                zzt(iIntValue, ((Integer) uVar.f17802c.zzb(zzbar.zzdi)).intValue());
                return;
            }
            if (((Boolean) uVar.f17802c.zzb(zzbar.zzdg)).booleanValue()) {
                this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmr
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zzg();
                    }
                });
            } else {
                zzs();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcuo
    public final void zzm() {
    }

    @Override // com.google.android.gms.internal.ads.zzcwc
    public final synchronized void zzn() {
        zzezg zzezgVar;
        List listZzc;
        zzctr zzctrVar;
        if (this.zzo) {
            ArrayList arrayList = new ArrayList(this.zzf.zzd);
            arrayList.addAll(this.zzf.zzg);
            zzezgVar = this.zzh;
            listZzc = this.zzg.zzd(this.zze, this.zzf, true, null, null, arrayList);
        } else {
            zzezg zzezgVar2 = this.zzh;
            zzffb zzffbVar = this.zzg;
            zzeyo zzeyoVar = this.zze;
            zzeyc zzeycVar = this.zzf;
            zzezgVar2.zza(zzffbVar.zzc(zzeyoVar, zzeycVar, zzeycVar.zzn));
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzde)).booleanValue() && (zzctrVar = this.zzn) != null) {
                this.zzh.zza(this.zzg.zzc(this.zzn.zzc(), this.zzn.zzb(), zzffb.zzg(zzctrVar.zzb().zzn, zzctrVar.zza().zzf())));
            }
            zzezgVar = this.zzh;
            zzffb zzffbVar2 = this.zzg;
            zzeyo zzeyoVar2 = this.zze;
            zzeyc zzeycVar2 = this.zzf;
            listZzc = zzffbVar2.zzc(zzeyoVar2, zzeycVar2, zzeycVar2.zzg);
        }
        zzezgVar.zza(listZzc);
        this.zzo = true;
    }

    @Override // com.google.android.gms.internal.ads.zzcuo
    public final void zzo() {
    }

    @Override // com.google.android.gms.internal.ads.zzcuo
    public final void zzp(zzbud zzbudVar, String str, String str2) {
        zzezg zzezgVar = this.zzh;
        zzffb zzffbVar = this.zzg;
        zzeyc zzeycVar = this.zzf;
        zzezgVar.zza(zzffbVar.zze(zzeycVar, zzeycVar.zzi, zzbudVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcuo
    public final void zzq() {
        zzezg zzezgVar = this.zzh;
        zzffb zzffbVar = this.zzg;
        zzeyo zzeyoVar = this.zze;
        zzeyc zzeycVar = this.zzf;
        zzezgVar.zza(zzffbVar.zzc(zzeyoVar, zzeycVar, zzeycVar.zzj));
    }
}
