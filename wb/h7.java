package wb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class h7 implements Parcelable.Creator {
    public static void a(g7 g7Var, Parcel parcel) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.I0(parcel, 1, g7Var.f18009a);
        a.m.L0(parcel, 2, g7Var.f18010b);
        a.m.J0(parcel, 3, g7Var.f18011c);
        Long l10 = g7Var.d;
        if (l10 != null) {
            parcel.writeInt(524292);
            parcel.writeLong(l10.longValue());
        }
        a.m.L0(parcel, 6, g7Var.f18012e);
        a.m.L0(parcel, 7, g7Var.f18013f);
        Double d = g7Var.f18014g;
        if (d != null) {
            parcel.writeInt(524296);
            parcel.writeDouble(d.doubleValue());
        }
        a.m.T0(parcel, iQ0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        String strD = null;
        Long lValueOf = null;
        Float fValueOf = null;
        String strD2 = null;
        String strD3 = null;
        Double dValueOf = null;
        long jL = 0;
        int iK = 0;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iK = SafeParcelReader.k(parcel, i10);
                    break;
                case 2:
                    strD = SafeParcelReader.d(parcel, i10);
                    break;
                case 3:
                    jL = SafeParcelReader.l(parcel, i10);
                    break;
                case 4:
                    int iM = SafeParcelReader.m(parcel, i10);
                    if (iM != 0) {
                        SafeParcelReader.p(parcel, iM, 8);
                        lValueOf = Long.valueOf(parcel.readLong());
                    } else {
                        lValueOf = null;
                    }
                    break;
                case 5:
                    int iM2 = SafeParcelReader.m(parcel, i10);
                    if (iM2 != 0) {
                        SafeParcelReader.p(parcel, iM2, 4);
                        fValueOf = Float.valueOf(parcel.readFloat());
                    } else {
                        fValueOf = null;
                    }
                    break;
                case 6:
                    strD2 = SafeParcelReader.d(parcel, i10);
                    break;
                case 7:
                    strD3 = SafeParcelReader.d(parcel, i10);
                    break;
                case '\b':
                    int iM3 = SafeParcelReader.m(parcel, i10);
                    if (iM3 != 0) {
                        SafeParcelReader.p(parcel, iM3, 8);
                        dValueOf = Double.valueOf(parcel.readDouble());
                    } else {
                        dValueOf = null;
                    }
                    break;
                default:
                    SafeParcelReader.n(parcel, i10);
                    break;
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new g7(iK, strD, jL, lValueOf, fValueOf, strD2, strD3, dValueOf);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new g7[i10];
    }
}
