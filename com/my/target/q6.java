package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes2.dex */
public class q6 extends i1 {
    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    public final void a(NetworkInfo networkInfo) {
        String typeName;
        if (networkInfo.getType() == 0) {
            if (networkInfo.getSubtypeName() != null) {
                typeName = networkInfo.getSubtypeName();
            } else {
                typeName = "";
            }
        } else if (networkInfo.getTypeName() != null) {
            typeName = networkInfo.getTypeName();
        } else {
            typeName = "";
        }
        addParam("connection_type", typeName);
    }

    @Override // com.my.target.i1
    @SuppressLint({"MissingPermission"})
    public synchronized void collectData(Context context) {
        removeAll();
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo != null) {
                addParam("connection", activeNetworkInfo.getTypeName());
                a(activeNetworkInfo);
            }
        } catch (Throwable unused) {
            c9.a("NetworkInfoDataProvider: No permissions for access to network state");
        }
    }
}
