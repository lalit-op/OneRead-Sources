package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfiw extends va.c {
    private final int zze;

    public zzfiw(Context context, Looper looper, com.google.android.gms.common.internal.b.a aVar, com.google.android.gms.common.internal.b.InterfaceC0072b interfaceC0072b, int i10) {
        super(context, looper, ShapeTypes.ACCENT_BORDER_CALLOUT_3, aVar, interfaceC0072b, null);
        this.zze = i10;
    }

    @Override // com.google.android.gms.common.internal.b
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.gass.internal.IGassService");
        return iInterfaceQueryLocalInterface instanceof zzfjb ? (zzfjb) iInterfaceQueryLocalInterface : new zzfjb(iBinder);
    }

    @Override // com.google.android.gms.common.internal.b
    public final int getMinApkVersion() {
        return this.zze;
    }

    @Override // com.google.android.gms.common.internal.b
    public final String getServiceDescriptor() {
        return "com.google.android.gms.gass.internal.IGassService";
    }

    @Override // com.google.android.gms.common.internal.b
    public final String getStartServiceAction() {
        return "com.google.android.gms.gass.START";
    }

    public final zzfjb zzp() {
        return (zzfjb) super.getService();
    }
}
