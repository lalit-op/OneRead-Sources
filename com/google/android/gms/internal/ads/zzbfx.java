package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.dynamic.RemoteCreator;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbfx extends RemoteCreator {
    public zzbfx() {
        super("com.google.android.gms.ads.NativeAdViewHolderDelegateCreatorImpl");
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    public final /* synthetic */ Object getRemoteCreator(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegateCreator");
        return iInterfaceQueryLocalInterface instanceof zzbek ? (zzbek) iInterfaceQueryLocalInterface : new zzbei(iBinder);
    }

    public final zzbeh zza(View view, HashMap map, HashMap map2) {
        try {
            IBinder iBinderZze = ((zzbek) getRemoteCreatorInstance(view.getContext())).zze(new sb.b(view), new sb.b(map), new sb.b(map2));
            if (iBinderZze == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderZze.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegate");
            return iInterfaceQueryLocalInterface instanceof zzbeh ? (zzbeh) iInterfaceQueryLocalInterface : new zzbef(iBinderZze);
        } catch (RemoteException | RemoteCreator.RemoteCreatorException e4) {
            zzbza.zzk("Could not create remote NativeAdViewHolderDelegate.", e4);
            return null;
        }
    }
}
