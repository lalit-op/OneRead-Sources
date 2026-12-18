package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbix extends va.c {
    public zzbix(Context context, Looper looper, com.google.android.gms.common.internal.b.a aVar, com.google.android.gms.common.internal.b.InterfaceC0072b interfaceC0072b) {
        super(zzbub.zza(context), looper, ShapeTypes.ACTION_BUTTON_BACK_PREVIOUS, aVar, interfaceC0072b, null);
    }

    @Override // com.google.android.gms.common.internal.b
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
        return iInterfaceQueryLocalInterface instanceof zzbje ? (zzbje) iInterfaceQueryLocalInterface : new zzbje(iBinder);
    }

    @Override // com.google.android.gms.common.internal.b
    public final String getServiceDescriptor() {
        return "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService";
    }

    @Override // com.google.android.gms.common.internal.b
    public final String getStartServiceAction() {
        return "com.google.android.gms.ads.service.HTTP";
    }

    public final zzbje zzp() {
        return (zzbje) super.getService();
    }
}
