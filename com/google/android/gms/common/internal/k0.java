package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f7324a;

    public k0(IBinder iBinder) {
        this.f7324a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f7324a;
    }

    @Override // com.google.android.gms.common.internal.i
    public final void c(s0 s0Var, e eVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(s0Var.asBinder());
            parcelObtain.writeInt(1);
            z0.a(eVar, parcelObtain, 0);
            this.f7324a.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
