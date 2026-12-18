package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
final class zzdfa implements zzbhp {
    private final WeakReference zza;

    public /* synthetic */ zzdfa(zzdff zzdffVar, zzdez zzdezVar) {
        this.zza = new WeakReference(zzdffVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbhp
    public final void zza(Object obj, Map map) {
        zzdff zzdffVar = (zzdff) this.zza.get();
        if (zzdffVar != null && "_ac".equals((String) map.get("eventName"))) {
            zzdffVar.zzh.onAdClicked();
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzjf)).booleanValue()) {
                zzdffVar.zzi.zzr();
                if (TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                    return;
                }
                zzdffVar.zzi.zzs();
            }
        }
    }
}
