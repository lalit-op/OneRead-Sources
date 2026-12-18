package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes.dex */
public final class e extends nb.a {
    public static final Parcelable.Creator<e> CREATOR = new z0();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Scope[] f7284o = new Scope[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final lb.d[] f7285p = new lb.d[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7288c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IBinder f7289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Scope[] f7290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bundle f7291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Account f7292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public lb.d[] f7293i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public lb.d[] f7294j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f7295k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f7296l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7297m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f7298n;

    public e(int i10, int i11, int i12, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, lb.d[] dVarArr, lb.d[] dVarArr2, boolean z10, int i13, boolean z11, String str2) {
        scopeArr = scopeArr == null ? f7284o : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        lb.d[] dVarArr3 = f7285p;
        dVarArr = dVarArr == null ? dVarArr3 : dVarArr;
        dVarArr2 = dVarArr2 == null ? dVarArr3 : dVarArr2;
        this.f7286a = i10;
        this.f7287b = i11;
        this.f7288c = i12;
        if ("com.google.android.gms".equals(str)) {
            this.d = "com.google.android.gms";
        } else {
            this.d = str;
        }
        if (i10 < 2) {
            Account accountZzb = null;
            if (iBinder != null) {
                int i14 = h.a.f7309a;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                h h1Var = iInterfaceQueryLocalInterface instanceof h ? (h) iInterfaceQueryLocalInterface : new h1(iBinder);
                int i15 = a.f7244b;
                if (h1Var != null) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            accountZzb = h1Var.zzb();
                        } catch (RemoteException unused) {
                            Log.w("AccountAccessor", "Remote account accessor probably died");
                        }
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    } catch (Throwable th2) {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        throw th2;
                    }
                }
            }
            this.f7292h = accountZzb;
        } else {
            this.f7289e = iBinder;
            this.f7292h = account;
        }
        this.f7290f = scopeArr;
        this.f7291g = bundle;
        this.f7293i = dVarArr;
        this.f7294j = dVarArr2;
        this.f7295k = z10;
        this.f7296l = i13;
        this.f7297m = z11;
        this.f7298n = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        z0.a(this, parcel, i10);
    }
}
