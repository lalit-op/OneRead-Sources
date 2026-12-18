package p9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import com.google.android.exoplayer2.o0;
import java.util.ArrayList;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class l extends h {
    public static final Parcelable.Creator<l> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15326c;

    public class a implements Parcelable.Creator<l> {
        @Override // android.os.Parcelable.Creator
        public final l createFromParcel(Parcel parcel) {
            return new l(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final l[] newArray(int i10) {
            return new l[i10];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l(Parcel parcel) {
        String string = parcel.readString();
        int i10 = z.f13456a;
        super(string);
        this.f15325b = parcel.readString();
        this.f15326c = parcel.readString();
    }

    public l(String str, String str2, String str3) {
        super(str);
        this.f15325b = str2;
        this.f15326c = str3;
    }

    public static ArrayList l(String str) {
        String strSubstring;
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                strSubstring = str.substring(8, 10);
            } else {
                if (str.length() < 7) {
                    if (str.length() >= 4) {
                        strSubstring = str.substring(0, 4);
                    }
                    return arrayList;
                }
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                strSubstring = str.substring(5, 7);
            }
            arrayList.add(Integer.valueOf(Integer.parseInt(strSubstring)));
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:93:0x0130  */
    @Override // p9.h, k9.a.b
    public final void a(o0.a aVar) {
        byte b10;
        String str = this.f15316a;
        str.getClass();
        switch (str) {
            case "TAL":
                b10 = 0;
                break;
            case "TCM":
                b10 = 1;
                break;
            case "TDA":
                b10 = 2;
                break;
            case "TP1":
                b10 = 3;
                break;
            case "TP2":
                b10 = 4;
                break;
            case "TP3":
                b10 = 5;
                break;
            case "TRK":
                b10 = 6;
                break;
            case "TT2":
                b10 = 7;
                break;
            case "TXT":
                b10 = 8;
                break;
            case "TYE":
                b10 = 9;
                break;
            case "TALB":
                b10 = 10;
                break;
            case "TCOM":
                b10 = 11;
                break;
            case "TDAT":
                b10 = 12;
                break;
            case "TDRC":
                b10 = 13;
                break;
            case "TDRL":
                b10 = 14;
                break;
            case "TEXT":
                b10 = 15;
                break;
            case "TIT2":
                b10 = 16;
                break;
            case "TPE1":
                b10 = 17;
                break;
            case "TPE2":
                b10 = 18;
                break;
            case "TPE3":
                b10 = 19;
                break;
            case "TRCK":
                b10 = 20;
                break;
            case "TYER":
                b10 = 21;
                break;
            default:
                b10 = -1;
                break;
        }
        String str2 = this.f15326c;
        try {
            switch (b10) {
                case 0:
                case 10:
                    aVar.f6443c = str2;
                    break;
                case 1:
                case 11:
                    aVar.f6462y = str2;
                    break;
                case 2:
                case 12:
                    int i10 = Integer.parseInt(str2.substring(2, 4));
                    int i11 = Integer.parseInt(str2.substring(0, 2));
                    aVar.f6458s = Integer.valueOf(i10);
                    aVar.t = Integer.valueOf(i11);
                    break;
                case 3:
                case 17:
                    aVar.f6442b = str2;
                    break;
                case 4:
                case 18:
                    aVar.d = str2;
                    break;
                case 5:
                case 19:
                    aVar.f6463z = str2;
                    break;
                case 6:
                case 20:
                    int i12 = z.f13456a;
                    String[] strArrSplit = str2.split(PackagingURIHelper.FORWARD_SLASH_STRING, -1);
                    int i13 = Integer.parseInt(strArrSplit[0]);
                    Integer numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    aVar.f6453n = Integer.valueOf(i13);
                    aVar.f6454o = numValueOf;
                    break;
                case 7:
                case 16:
                    aVar.f6441a = str2;
                    break;
                case 8:
                case 15:
                    aVar.x = str2;
                    break;
                case 9:
                case 21:
                    aVar.f6457r = Integer.valueOf(Integer.parseInt(str2));
                    break;
                case 13:
                    ArrayList arrayListL = l(str2);
                    int size = arrayListL.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                aVar.t = (Integer) arrayListL.get(2);
                            }
                        }
                        aVar.f6458s = (Integer) arrayListL.get(1);
                    }
                    aVar.f6457r = (Integer) arrayListL.get(0);
                    break;
                case 14:
                    ArrayList arrayListL2 = l(str2);
                    int size2 = arrayListL2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                aVar.f6461w = (Integer) arrayListL2.get(2);
                            }
                        }
                        aVar.f6460v = (Integer) arrayListL2.get(1);
                    }
                    aVar.f6459u = (Integer) arrayListL2.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return z.a(this.f15316a, lVar.f15316a) && z.a(this.f15325b, lVar.f15325b) && z.a(this.f15326c, lVar.f15326c);
    }

    public final int hashCode() {
        int iG = a.j.g(this.f15316a, 527, 31);
        String str = this.f15325b;
        int iHashCode = (iG + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f15326c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p9.h
    public final String toString() {
        String str = this.f15316a;
        int iF = a.j.f(str, 22);
        String str2 = this.f15325b;
        int iF2 = a.j.f(str2, iF);
        String str3 = this.f15326c;
        StringBuilder sbF = a.a.f(a.j.f(str3, iF2), str, ": description=", str2, ": value=");
        sbF.append(str3);
        return sbF.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f15316a);
        parcel.writeString(this.f15325b);
        parcel.writeString(this.f15326c);
    }
}
