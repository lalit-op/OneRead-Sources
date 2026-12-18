package xa;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbrb;
import com.google.android.gms.internal.ads.zzdcc;
import wa.u;

/* JADX INFO: loaded from: classes.dex */
public final class q extends zzbrb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AdOverlayInfoParcel f18767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Activity f18768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18769c = false;
    public boolean d = false;

    public q(Activity activity, AdOverlayInfoParcel adOverlayInfoParcel) {
        this.f18767a = adOverlayInfoParcel;
        this.f18768b = activity;
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final boolean zzE() {
        return false;
    }

    public final synchronized void zzb() {
        if (this.d) {
            return;
        }
        k kVar = this.f18767a.f7035c;
        if (kVar != null) {
            kVar.zzf(4);
        }
        this.d = true;
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzg(int i10, int i11, Intent intent) {
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzh() {
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzj(sb.a aVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzk(Bundle bundle) {
        k kVar;
        boolean zBooleanValue = ((Boolean) u.d.f17802c.zzb(zzbar.zzid)).booleanValue();
        Activity activity = this.f18768b;
        if (zBooleanValue) {
            activity.requestWindowFeature(1);
        }
        boolean z10 = false;
        if (bundle != null && bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false)) {
            z10 = true;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.f18767a;
        if (adOverlayInfoParcel == null) {
            activity.finish();
            return;
        }
        if (z10) {
            activity.finish();
            return;
        }
        if (bundle == null) {
            wa.a aVar = adOverlayInfoParcel.f7034b;
            if (aVar != null) {
                aVar.onAdClicked();
            }
            zzdcc zzdccVar = adOverlayInfoParcel.f7054y;
            if (zzdccVar != null) {
                zzdccVar.zzr();
            }
            if (activity.getIntent() != null && activity.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true) && (kVar = adOverlayInfoParcel.f7035c) != null) {
                kVar.zzb();
            }
        }
        a aVar2 = va.q.B.f17158a;
        g gVar = adOverlayInfoParcel.f7033a;
        if (a.b(activity, gVar, adOverlayInfoParcel.f7040i, gVar.f18753i)) {
            return;
        }
        activity.finish();
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzl() {
        if (this.f18768b.isFinishing()) {
            zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzn() {
        k kVar = this.f18767a.f7035c;
        if (kVar != null) {
            kVar.zzbo();
        }
        if (this.f18768b.isFinishing()) {
            zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzo() {
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzp() {
        if (this.f18769c) {
            this.f18768b.finish();
            return;
        }
        this.f18769c = true;
        k kVar = this.f18767a.f7035c;
        if (kVar != null) {
            kVar.zzbF();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzq(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.f18769c);
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzr() {
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzs() {
        if (this.f18768b.isFinishing()) {
            zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzt() {
        k kVar = this.f18767a.f7035c;
        if (kVar != null) {
            kVar.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzv() {
    }
}
