package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.view.View;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzari extends zzasm {
    private final Activity zzi;
    private final View zzj;

    public zzari(zzaqx zzaqxVar, String str, String str2, zzamv zzamvVar, int i10, int i11, View view, Activity activity) {
        super(zzaqxVar, "igtIy1RPdtSwwFM0MzyB8nIIZ5v2CDGgVI3q8yVZqtR6IDXyW0WRS0Qe3gwz+vAY", "frdByYsbmru5qm4CvqXIK0tqT/G3yjsT+PIiwI69Mdg=", zzamvVar, i10, 62);
        this.zzj = view;
        this.zzi = activity;
    }

    @Override // com.google.android.gms.internal.ads.zzasm
    public final void zza() {
        if (this.zzj == null) {
            return;
        }
        boolean zBooleanValue = ((Boolean) u.d.f17802c.zzb(zzbar.zzci)).booleanValue();
        Object[] objArr = (Object[]) this.zzf.invoke(null, this.zzj, this.zzi, Boolean.valueOf(zBooleanValue));
        synchronized (this.zze) {
            this.zze.zzc(((Long) objArr[0]).longValue());
            this.zze.zze(((Long) objArr[1]).longValue());
            if (zBooleanValue) {
                this.zze.zzd((String) objArr[2]);
            }
        }
    }
}
