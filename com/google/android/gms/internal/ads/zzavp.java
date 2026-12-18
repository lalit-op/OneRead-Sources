package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.gms.common.internal.k;
import oa.v;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzavp extends va.c {
    public zzavp(Context context, Looper looper, com.google.android.gms.common.internal.b.a aVar, com.google.android.gms.common.internal.b.InterfaceC0072b interfaceC0072b) {
        super(zzbub.zza(context), looper, ShapeTypes.RIBBON_2, aVar, interfaceC0072b, null);
    }

    @Override // com.google.android.gms.common.internal.b
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.cache.ICacheService");
        return iInterfaceQueryLocalInterface instanceof zzavs ? (zzavs) iInterfaceQueryLocalInterface : new zzavs(iBinder);
    }

    @Override // com.google.android.gms.common.internal.b
    public final lb.d[] getApiFeatures() {
        return v.f15079b;
    }

    @Override // com.google.android.gms.common.internal.b
    public final String getServiceDescriptor() {
        return "com.google.android.gms.ads.internal.cache.ICacheService";
    }

    @Override // com.google.android.gms.common.internal.b
    public final String getStartServiceAction() {
        return "com.google.android.gms.ads.service.CACHE";
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034 A[RETURN] */
    public final boolean zzp() {
        boolean z10;
        lb.d[] availableFeatures = getAvailableFeatures();
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzbG)).booleanValue()) {
            lb.d dVar = v.f15078a;
            int length = availableFeatures != null ? availableFeatures.length : 0;
            int i10 = 0;
            while (i10 < length) {
                if (k.a(availableFeatures[i10], dVar)) {
                    z10 = i10 >= 0;
                    if (z10) {
                        return true;
                    }
                } else {
                    i10++;
                }
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    public final zzavs zzq() {
        return (zzavs) super.getService();
    }
}
