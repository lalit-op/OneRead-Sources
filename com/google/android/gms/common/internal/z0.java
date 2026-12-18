package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes.dex */
public final class z0 implements Parcelable.Creator {
    public static void a(e eVar, Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 1, eVar.f7286a);
        a.m.I0(parcel, 2, eVar.f7287b);
        a.m.I0(parcel, 3, eVar.f7288c);
        a.m.L0(parcel, 4, eVar.d);
        a.m.H0(parcel, 5, eVar.f7289e);
        a.m.O0(parcel, 6, eVar.f7290f, i10);
        a.m.F0(parcel, 7, eVar.f7291g);
        a.m.K0(parcel, 8, eVar.f7292h, i10);
        a.m.O0(parcel, 10, eVar.f7293i, i10);
        a.m.O0(parcel, 11, eVar.f7294j, i10);
        a.m.E0(parcel, 12, eVar.f7295k);
        a.m.I0(parcel, 13, eVar.f7296l);
        a.m.E0(parcel, 14, eVar.f7297m);
        a.m.L0(parcel, 15, eVar.f7298n);
        a.m.T0(parcel, iQ0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        Scope[] scopeArr = e.f7284o;
        Bundle bundle = new Bundle();
        lb.d[] dVarArr = e.f7285p;
        lb.d[] dVarArr2 = dVarArr;
        String strD = null;
        IBinder iBinderJ = null;
        Account account = null;
        String strD2 = null;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        boolean zI = false;
        int iK4 = 0;
        boolean zI2 = false;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iK = SafeParcelReader.k(parcel, i10);
                    break;
                case 2:
                    iK2 = SafeParcelReader.k(parcel, i10);
                    break;
                case 3:
                    iK3 = SafeParcelReader.k(parcel, i10);
                    break;
                case 4:
                    strD = SafeParcelReader.d(parcel, i10);
                    break;
                case 5:
                    iBinderJ = SafeParcelReader.j(parcel, i10);
                    break;
                case 6:
                    scopeArr = (Scope[]) SafeParcelReader.g(parcel, i10, Scope.CREATOR);
                    break;
                case 7:
                    bundle = SafeParcelReader.a(parcel, i10);
                    break;
                case '\b':
                    account = (Account) SafeParcelReader.c(parcel, i10, Account.CREATOR);
                    break;
                case '\t':
                default:
                    SafeParcelReader.n(parcel, i10);
                    break;
                case '\n':
                    dVarArr = (lb.d[]) SafeParcelReader.g(parcel, i10, lb.d.CREATOR);
                    break;
                case 11:
                    dVarArr2 = (lb.d[]) SafeParcelReader.g(parcel, i10, lb.d.CREATOR);
                    break;
                case '\f':
                    zI = SafeParcelReader.i(parcel, i10);
                    break;
                case '\r':
                    iK4 = SafeParcelReader.k(parcel, i10);
                    break;
                case 14:
                    zI2 = SafeParcelReader.i(parcel, i10);
                    break;
                case 15:
                    strD2 = SafeParcelReader.d(parcel, i10);
                    break;
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new e(iK, iK2, iK3, strD, iBinderJ, scopeArr, bundle, account, dVarArr, dVarArr2, zI, iK4, zI2, strD2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new e[i10];
    }
}
