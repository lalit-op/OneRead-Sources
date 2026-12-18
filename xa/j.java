package xa;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.ads.zzbzg;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iO = SafeParcelReader.o(parcel);
        g gVar = null;
        IBinder iBinderJ = null;
        IBinder iBinderJ2 = null;
        IBinder iBinderJ3 = null;
        IBinder iBinderJ4 = null;
        String strD = null;
        String strD2 = null;
        IBinder iBinderJ5 = null;
        String strD3 = null;
        zzbzg zzbzgVar = null;
        String strD4 = null;
        va.i iVar = null;
        IBinder iBinderJ6 = null;
        String strD5 = null;
        IBinder iBinderJ7 = null;
        IBinder iBinderJ8 = null;
        IBinder iBinderJ9 = null;
        IBinder iBinderJ10 = null;
        String strD6 = null;
        String strD7 = null;
        IBinder iBinderJ11 = null;
        IBinder iBinderJ12 = null;
        boolean zI = false;
        int iK = 0;
        int iK2 = 0;
        while (parcel.dataPosition() < iO) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    gVar = (g) SafeParcelReader.c(parcel, i10, g.CREATOR);
                    break;
                case 3:
                    iBinderJ = SafeParcelReader.j(parcel, i10);
                    break;
                case 4:
                    iBinderJ2 = SafeParcelReader.j(parcel, i10);
                    break;
                case 5:
                    iBinderJ3 = SafeParcelReader.j(parcel, i10);
                    break;
                case 6:
                    iBinderJ4 = SafeParcelReader.j(parcel, i10);
                    break;
                case 7:
                    strD = SafeParcelReader.d(parcel, i10);
                    break;
                case '\b':
                    zI = SafeParcelReader.i(parcel, i10);
                    break;
                case '\t':
                    strD2 = SafeParcelReader.d(parcel, i10);
                    break;
                case '\n':
                    iBinderJ5 = SafeParcelReader.j(parcel, i10);
                    break;
                case 11:
                    iK = SafeParcelReader.k(parcel, i10);
                    break;
                case '\f':
                    iK2 = SafeParcelReader.k(parcel, i10);
                    break;
                case '\r':
                    strD3 = SafeParcelReader.d(parcel, i10);
                    break;
                case 14:
                    zzbzgVar = (zzbzg) SafeParcelReader.c(parcel, i10, zzbzg.CREATOR);
                    break;
                case 15:
                default:
                    SafeParcelReader.n(parcel, i10);
                    break;
                case 16:
                    strD4 = SafeParcelReader.d(parcel, i10);
                    break;
                case 17:
                    iVar = (va.i) SafeParcelReader.c(parcel, i10, va.i.CREATOR);
                    break;
                case 18:
                    iBinderJ6 = SafeParcelReader.j(parcel, i10);
                    break;
                case 19:
                    strD5 = SafeParcelReader.d(parcel, i10);
                    break;
                case 20:
                    iBinderJ7 = SafeParcelReader.j(parcel, i10);
                    break;
                case 21:
                    iBinderJ8 = SafeParcelReader.j(parcel, i10);
                    break;
                case 22:
                    iBinderJ9 = SafeParcelReader.j(parcel, i10);
                    break;
                case 23:
                    iBinderJ10 = SafeParcelReader.j(parcel, i10);
                    break;
                case 24:
                    strD6 = SafeParcelReader.d(parcel, i10);
                    break;
                case 25:
                    strD7 = SafeParcelReader.d(parcel, i10);
                    break;
                case 26:
                    iBinderJ11 = SafeParcelReader.j(parcel, i10);
                    break;
                case 27:
                    iBinderJ12 = SafeParcelReader.j(parcel, i10);
                    break;
            }
        }
        SafeParcelReader.h(parcel, iO);
        return new AdOverlayInfoParcel(gVar, iBinderJ, iBinderJ2, iBinderJ3, iBinderJ4, strD, zI, strD2, iBinderJ5, iK, iK2, strD3, zzbzgVar, strD4, iVar, iBinderJ6, strD5, iBinderJ7, iBinderJ8, iBinderJ9, iBinderJ10, strD6, strD7, iBinderJ11, iBinderJ12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new AdOverlayInfoParcel[i10];
    }
}
