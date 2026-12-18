package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.View;
import com.google.android.gms.dynamic.RemoteCreator;
import com.google.android.gms.internal.base.zac;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends RemoteCreator<z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0 f7310a = new h0();

    public h0() {
        super("com.google.android.gms.common.ui.SignInButtonCreatorImpl");
    }

    public static View a(int i10, int i11, Context context) throws RemoteCreator.RemoteCreatorException {
        h0 h0Var = f7310a;
        try {
            f0 f0Var = new f0(1, i10, i11, null);
            sb.b bVar = new sb.b(context);
            z remoteCreatorInstance = h0Var.getRemoteCreatorInstance(context);
            Parcel parcelZaa = remoteCreatorInstance.zaa();
            zac.zad(parcelZaa, bVar);
            zac.zac(parcelZaa, f0Var);
            Parcel parcelZab = remoteCreatorInstance.zab(2, parcelZaa);
            sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcelZab.readStrongBinder());
            parcelZab.recycle();
            return (View) sb.b.I(aVarR);
        } catch (Exception e4) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("Could not get button with size ");
            sb2.append(i10);
            sb2.append(" and color ");
            sb2.append(i11);
            throw new RemoteCreator.RemoteCreatorException(sb2.toString(), e4);
        }
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    public final /* synthetic */ z getRemoteCreator(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ISignInButtonCreator");
        return iInterfaceQueryLocalInterface instanceof z ? (z) iInterfaceQueryLocalInterface : new z(iBinder);
    }
}
