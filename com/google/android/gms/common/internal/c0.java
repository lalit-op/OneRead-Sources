package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements Parcelable.Creator<b0> {
    @Override // android.os.Parcelable.Creator
    public final b0 createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        int iK = 0;
        Account account = null;
        GoogleSignInAccount googleSignInAccount = null;
        int iK2 = 0;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            char c4 = (char) i10;
            if (c4 == 1) {
                iK = SafeParcelReader.k(parcel, i10);
            } else if (c4 == 2) {
                account = (Account) SafeParcelReader.c(parcel, i10, Account.CREATOR);
            } else if (c4 == 3) {
                iK2 = SafeParcelReader.k(parcel, i10);
            } else if (c4 != 4) {
                SafeParcelReader.n(parcel, i10);
            } else {
                googleSignInAccount = (GoogleSignInAccount) SafeParcelReader.c(parcel, i10, GoogleSignInAccount.CREATOR);
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new b0(iK, account, iK2, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ b0[] newArray(int i10) {
        return new b0[i10];
    }
}
