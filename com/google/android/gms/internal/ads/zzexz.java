package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.l;
import java.util.regex.Pattern;
import javax.annotation.concurrent.GuardedBy;
import va.q;
import wa.e2;
import wa.q0;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzexz extends zzbuf {
    private final zzexp zza;
    private final zzexf zzb;
    private final zzeyp zzc;

    @GuardedBy("this")
    private zzdlu zzd;

    @GuardedBy("this")
    private boolean zze = false;

    public zzexz(zzexp zzexpVar, zzexf zzexfVar, zzeyp zzeypVar) {
        this.zza = zzexpVar;
        this.zzb = zzexfVar;
        this.zzc = zzeypVar;
    }

    private final synchronized boolean zzy() {
        zzdlu zzdluVar = this.zzd;
        return (zzdluVar == null || zzdluVar.zze()) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final Bundle zzb() {
        l.d("getAdMetadata can only be called from the UI thread.");
        zzdlu zzdluVar = this.zzd;
        return zzdluVar != null ? zzdluVar.zza() : new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final synchronized e2 zzc() {
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzgp)).booleanValue()) {
            return null;
        }
        zzdlu zzdluVar = this.zzd;
        if (zzdluVar == null) {
            return null;
        }
        return zzdluVar.zzl();
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final synchronized String zzd() {
        zzdlu zzdluVar = this.zzd;
        if (zzdluVar == null || zzdluVar.zzl() == null) {
            return null;
        }
        return zzdluVar.zzl().zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final void zze() {
        zzf(null);
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final synchronized void zzf(sb.a aVar) {
        l.d("destroy must be called on the main UI thread.");
        Context context = null;
        this.zzb.zzb(null);
        if (this.zzd != null) {
            if (aVar != null) {
                context = (Context) sb.b.I(aVar);
            }
            this.zzd.zzm().zza(context);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031 A[Catch: all -> 0x0063, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0019, B:12:0x0022, B:13:0x002b, B:15:0x0031, B:19:0x0045), top: B:25:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[DONT_GENERATE] */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x0043, please report this as an issue */
    @Override // com.google.android.gms.internal.ads.zzbug
    public final synchronized void zzg(zzbuk zzbukVar) {
        l.d("loadAd must be called on the main UI thread.");
        String str = zzbukVar.zzb;
        String str2 = (String) u.d.f17802c.zzb(zzbar.zzeV);
        if (str2 == null || str == null) {
            if (zzy()) {
                if (!((Boolean) u.d.f17802c.zzb(zzbar.zzeX)).booleanValue()) {
                    return;
                }
            }
            zzexh zzexhVar = new zzexh(null);
            this.zzd = null;
            this.zza.zzj(1);
            this.zza.zzb(zzbukVar.zza, zzbukVar.zzb, zzexhVar, new zzexx(this));
            return;
        }
        try {
            if (Pattern.matches(str2, str)) {
                return;
            }
        } catch (RuntimeException e4) {
            q.B.f17163g.zzu(e4, "NonagonUtil.isPatternMatched");
        }
        if (zzy()) {
            if (!((Boolean) u.d.f17802c.zzb(zzbar.zzeX)).booleanValue()) {
                return;
            }
        }
        zzexh zzexhVar2 = new zzexh(null);
        this.zzd = null;
        this.zza.zzj(1);
        this.zza.zzb(zzbukVar.zza, zzbukVar.zzb, zzexhVar2, new zzexx(this));
        return;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final void zzh() {
        zzi(null);
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final synchronized void zzi(sb.a aVar) {
        l.d("pause must be called on the main UI thread.");
        if (this.zzd != null) {
            this.zzd.zzm().zzb(aVar == null ? null : (Context) sb.b.I(aVar));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final void zzj() {
        zzk(null);
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final synchronized void zzk(sb.a aVar) {
        l.d("resume must be called on the main UI thread.");
        if (this.zzd != null) {
            this.zzd.zzm().zzc(aVar == null ? null : (Context) sb.b.I(aVar));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final void zzl(q0 q0Var) {
        l.d("setAdMetadataListener can only be called from the UI thread.");
        if (q0Var == null) {
            this.zzb.zzb(null);
        } else {
            this.zzb.zzb(new zzexy(this, q0Var));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final synchronized void zzm(String str) {
        l.d("#008 Must be called on the main UI thread.: setCustomData");
        this.zzc.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final synchronized void zzn(boolean z10) {
        l.d("setImmersiveMode must be called on the main UI thread.");
        this.zze = z10;
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final void zzo(zzbuj zzbujVar) {
        l.d("setRewardedVideoAdListener can only be called from the UI thread.");
        this.zzb.zzf(zzbujVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final synchronized void zzp(String str) {
        l.d("setUserId must be called on the main UI thread.");
        this.zzc.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final synchronized void zzq() {
        zzr(null);
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final synchronized void zzr(sb.a aVar) {
        l.d("showAd must be called on the main UI thread.");
        if (this.zzd != null) {
            Activity activity = null;
            if (aVar != null) {
                Object objI = sb.b.I(aVar);
                if (objI instanceof Activity) {
                    activity = (Activity) objI;
                }
            }
            this.zzd.zzh(this.zze, activity);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final boolean zzs() {
        l.d("isLoaded must be called on the main UI thread.");
        return zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final boolean zzt() {
        zzdlu zzdluVar = this.zzd;
        return zzdluVar != null && zzdluVar.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzbug
    public final void zzu(zzbue zzbueVar) {
        l.d("#008 Must be called on the main UI thread.: setRewardedAdSkuListener");
        this.zzb.zzg(zzbueVar);
    }
}
