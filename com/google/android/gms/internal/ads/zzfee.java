package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import va.q;
import wa.r2;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfee implements zzfec {
    private final Context zza;
    private final int zzo;
    private long zzb = 0;
    private long zzc = -1;
    private boolean zzd = false;
    private int zzp = 2;
    private int zzq = 2;
    private int zze = 0;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";
    private String zzl = "";
    private boolean zzm = false;
    private boolean zzn = false;

    public zzfee(Context context, int i10) {
        this.zza = context;
        this.zzo = i10;
    }

    public final synchronized zzfee zzH(int i10) {
        this.zzp = i10;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfec
    public final /* bridge */ /* synthetic */ zzfec zza(r2 r2Var) {
        zzq(r2Var);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfec
    public final /* bridge */ /* synthetic */ zzfec zzb(zzeyn zzeynVar) {
        zzr(zzeynVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfec
    public final /* bridge */ /* synthetic */ zzfec zzc(String str) {
        zzs(str);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfec
    public final /* bridge */ /* synthetic */ zzfec zzd(String str) {
        zzt(str);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfec
    public final /* bridge */ /* synthetic */ zzfec zze(String str) {
        zzu(str);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfec
    public final /* bridge */ /* synthetic */ zzfec zzf(boolean z10) {
        zzv(z10);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfec
    public final /* bridge */ /* synthetic */ zzfec zzg(Throwable th2) {
        zzw(th2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfec
    public final /* bridge */ /* synthetic */ zzfec zzh() {
        zzx();
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfec
    public final /* bridge */ /* synthetic */ zzfec zzi() {
        zzy();
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfec
    public final synchronized boolean zzj() {
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzfec
    public final boolean zzk() {
        return !TextUtils.isEmpty(this.zzh);
    }

    @Override // com.google.android.gms.internal.ads.zzfec
    public final synchronized zzfeg zzl() {
        zzfef zzfefVar = null;
        if (this.zzm) {
            return null;
        }
        this.zzm = true;
        if (!this.zzn) {
            zzx();
        }
        if (this.zzc < 0) {
            zzy();
        }
        return new zzfeg(this, zzfefVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfec
    public final /* bridge */ /* synthetic */ zzfec zzm(int i10) {
        zzH(i10);
        return this;
    }

    public final synchronized zzfee zzq(r2 r2Var) {
        IBinder iBinder = r2Var.f17770e;
        if (iBinder == null) {
            return this;
        }
        zzcuh zzcuhVar = (zzcuh) iBinder;
        String strZzk = zzcuhVar.zzk();
        if (!TextUtils.isEmpty(strZzk)) {
            this.zzf = strZzk;
        }
        String strZzi = zzcuhVar.zzi();
        if (!TextUtils.isEmpty(strZzi)) {
            this.zzg = strZzi;
        }
        return this;
    }

    public final synchronized zzfee zzr(zzeyn zzeynVar) {
        if (!TextUtils.isEmpty(zzeynVar.zzb.zzb)) {
            this.zzf = zzeynVar.zzb.zzb;
        }
        for (zzeyc zzeycVar : zzeynVar.zza) {
            if (!TextUtils.isEmpty(zzeycVar.zzac)) {
                this.zzg = zzeycVar.zzac;
                break;
            }
        }
        return this;
    }

    public final synchronized zzfee zzs(String str) {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzib)).booleanValue()) {
            this.zzl = str;
        }
        return this;
    }

    public final synchronized zzfee zzt(String str) {
        this.zzh = str;
        return this;
    }

    public final synchronized zzfee zzu(String str) {
        this.zzi = str;
        return this;
    }

    public final synchronized zzfee zzv(boolean z10) {
        this.zzd = z10;
        return this;
    }

    public final synchronized zzfee zzw(Throwable th2) {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzib)).booleanValue()) {
            this.zzk = zzbsf.zzd(th2);
            this.zzj = (String) zzfoh.zzc(zzfng.zzc('\n')).zzd(zzbsf.zzc(th2)).iterator().next();
        }
        return this;
    }

    public final synchronized zzfee zzx() {
        Configuration configuration;
        q qVar = q.B;
        this.zze = qVar.f17161e.g(this.zza);
        Resources resources = this.zza.getResources();
        int i10 = 2;
        if (resources != null && (configuration = resources.getConfiguration()) != null) {
            i10 = configuration.orientation == 2 ? 4 : 3;
        }
        this.zzq = i10;
        qVar.f17166j.getClass();
        this.zzb = SystemClock.elapsedRealtime();
        this.zzn = true;
        return this;
    }

    public final synchronized zzfee zzy() {
        q.B.f17166j.getClass();
        this.zzc = SystemClock.elapsedRealtime();
        return this;
    }
}
