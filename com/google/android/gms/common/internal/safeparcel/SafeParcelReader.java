package com.google.android.gms.common.internal.safeparcel;

import a.a;
import alldocumentreader.office.viewer.filereader.utils.d;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class SafeParcelReader {

    public static class ParseException extends RuntimeException {
        public ParseException(String str, Parcel parcel) {
            super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
        }
    }

    public static Bundle a(Parcel parcel, int i10) {
        int iM = m(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iM);
        return bundle;
    }

    public static byte[] b(Parcel parcel, int i10) {
        int iM = m(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iM);
        return bArrCreateByteArray;
    }

    public static <T extends Parcelable> T c(Parcel parcel, int i10, Parcelable.Creator<T> creator) {
        int iM = m(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM == 0) {
            return null;
        }
        T tCreateFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iM);
        return tCreateFromParcel;
    }

    public static String d(Parcel parcel, int i10) {
        int iM = m(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iM);
        return string;
    }

    public static String[] e(Parcel parcel, int i10) {
        int iM = m(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iM);
        return strArrCreateStringArray;
    }

    public static ArrayList<String> f(Parcel parcel, int i10) {
        int iM = m(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iM);
        return arrayListCreateStringArrayList;
    }

    public static <T> T[] g(Parcel parcel, int i10, Parcelable.Creator<T> creator) {
        int iM = m(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iM);
        return tArr;
    }

    public static void h(Parcel parcel, int i10) {
        if (parcel.dataPosition() != i10) {
            throw new ParseException(d.b("Overread allowed size end=", i10), parcel);
        }
    }

    public static boolean i(Parcel parcel, int i10) {
        q(parcel, i10, 4);
        return parcel.readInt() != 0;
    }

    public static IBinder j(Parcel parcel, int i10) {
        int iM = m(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iM == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iM);
        return strongBinder;
    }

    public static int k(Parcel parcel, int i10) {
        q(parcel, i10, 4);
        return parcel.readInt();
    }

    public static long l(Parcel parcel, int i10) {
        q(parcel, i10, 8);
        return parcel.readLong();
    }

    public static int m(Parcel parcel, int i10) {
        return (i10 & (-65536)) != -65536 ? (char) (i10 >> 16) : parcel.readInt();
    }

    public static void n(Parcel parcel, int i10) {
        parcel.setDataPosition(parcel.dataPosition() + m(parcel, i10));
    }

    public static int o(Parcel parcel) {
        int i10 = parcel.readInt();
        int iM = m(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (((char) i10) != 20293) {
            throw new ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i10))), parcel);
        }
        int i11 = iM + iDataPosition;
        if (i11 < iDataPosition || i11 > parcel.dataSize()) {
            throw new ParseException(d.c("Size read is invalid start=", iDataPosition, " end=", i11), parcel);
        }
        return i11;
    }

    public static void p(Parcel parcel, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        throw new ParseException(d.e(a.j("Expected size ", i11, " got ", i10, " (0x"), Integer.toHexString(i10), ")"), parcel);
    }

    public static void q(Parcel parcel, int i10, int i11) {
        int iM = m(parcel, i10);
        if (iM == i11) {
            return;
        }
        throw new ParseException(d.e(a.j("Expected size ", i11, " got ", iM, " (0x"), Integer.toHexString(iM), ")"), parcel);
    }
}
