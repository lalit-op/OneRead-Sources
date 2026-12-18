package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbbs {
    private q3.d zza;
    private q3.b zzb;
    private q3.c zzc;
    private zzbbq zzd;

    public static boolean zzg(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        if (listQueryIntentActivities != null && resolveInfoResolveActivity != null) {
            for (int i10 = 0; i10 < listQueryIntentActivities.size(); i10++) {
                if (resolveInfoResolveActivity.activityInfo.name.equals(listQueryIntentActivities.get(i10).activityInfo.name)) {
                    return resolveInfoResolveActivity.activityInfo.packageName.equals(zzgxm.zza(context));
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    public final q3.d zza() {
        q3.d dVar;
        q3.b bVar = this.zzb;
        if (bVar == null) {
            dVar = null;
            this.zza = dVar;
        } else if (this.zza == null) {
            q3.a aVar = new q3.a();
            z.b bVar2 = bVar.f15390a;
            try {
                if (bVar2.u(aVar)) {
                    dVar = new q3.d(bVar2, aVar, bVar.f15391b);
                } else {
                    dVar = null;
                }
            } catch (RemoteException unused) {
            }
            this.zza = dVar;
        }
        return this.zza;
    }

    public final void zzb(Activity activity) {
        String strZza;
        if (this.zzb == null && (strZza = zzgxm.zza(activity)) != null) {
            zzgxn zzgxnVar = new zzgxn(this, null);
            this.zzc = zzgxnVar;
            zzgxnVar.setApplicationContext(activity.getApplicationContext());
            Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
            if (!TextUtils.isEmpty(strZza)) {
                intent.setPackage(strZza);
            }
            activity.bindService(intent, zzgxnVar, 33);
        }
    }

    public final void zzc(q3.b bVar) {
        this.zzb = bVar;
        bVar.getClass();
        try {
            bVar.f15390a.G();
        } catch (RemoteException unused) {
        }
        zzbbq zzbbqVar = this.zzd;
        if (zzbbqVar != null) {
            zzbbqVar.zza();
        }
    }

    public final void zzd() {
        this.zzb = null;
        this.zza = null;
    }

    public final void zze(zzbbq zzbbqVar) {
        this.zzd = zzbbqVar;
    }

    public final void zzf(Activity activity) {
        q3.c cVar = this.zzc;
        if (cVar == null) {
            return;
        }
        activity.unbindService(cVar);
        this.zzb = null;
        this.zza = null;
        this.zzc = null;
    }
}
