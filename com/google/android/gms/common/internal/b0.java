package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends nb.a {
    public static final Parcelable.Creator<b0> CREATOR = new c0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Account f7251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7252c;
    public final GoogleSignInAccount d;

    public b0(int i10, Account account, int i11, GoogleSignInAccount googleSignInAccount) {
        this.f7250a = i10;
        this.f7251b = account;
        this.f7252c = i11;
        this.d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 1, this.f7250a);
        a.m.K0(parcel, 2, this.f7251b, i10);
        a.m.I0(parcel, 3, this.f7252c);
        a.m.K0(parcel, 4, this.d, i10);
        a.m.T0(parcel, iQ0);
    }
}
