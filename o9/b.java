package o9;

import a.j;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.o0;
import java.util.List;
import java.util.Map;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class b implements k9.a.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15020c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f15021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15022f;

    public class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public final b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final b[] newArray(int i10) {
            return new b[i10];
        }
    }

    public b(int i10, String str, String str2, String str3, boolean z10, int i11) {
        ka.a.c(i11 == -1 || i11 > 0);
        this.f15018a = i10;
        this.f15019b = str;
        this.f15020c = str2;
        this.d = str3;
        this.f15021e = z10;
        this.f15022f = i11;
    }

    public b(Parcel parcel) {
        this.f15018a = parcel.readInt();
        this.f15019b = parcel.readString();
        this.f15020c = parcel.readString();
        this.d = parcel.readString();
        int i10 = z.f13456a;
        this.f15021e = parcel.readInt() != 0;
        this.f15022f = parcel.readInt();
    }

    public static b l(Map<String, List<String>> map) {
        boolean z10;
        int i10;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i11;
        List<String> list = map.get("icy-br");
        boolean z11 = true;
        int i12 = -1;
        if (list != null) {
            String str4 = list.get(0);
            try {
                i11 = Integer.parseInt(str4) * 1000;
                if (i11 > 0) {
                    z10 = true;
                } else {
                    try {
                        String strValueOf = String.valueOf(str4);
                        Log.w("IcyHeaders", strValueOf.length() != 0 ? "Invalid bitrate: ".concat(strValueOf) : new String("Invalid bitrate: "));
                        z10 = false;
                        i11 = -1;
                    } catch (NumberFormatException unused) {
                        String strValueOf2 = String.valueOf(str4);
                        Log.w("IcyHeaders", strValueOf2.length() != 0 ? "Invalid bitrate header: ".concat(strValueOf2) : new String("Invalid bitrate header: "));
                        i10 = i11;
                        z10 = false;
                    }
                }
                i10 = i11;
            } catch (NumberFormatException unused2) {
                i11 = -1;
            }
        } else {
            z10 = false;
            i10 = -1;
        }
        List<String> list2 = map.get("icy-genre");
        if (list2 != null) {
            str = list2.get(0);
            z10 = true;
        } else {
            str = null;
        }
        List<String> list3 = map.get("icy-name");
        if (list3 != null) {
            str2 = list3.get(0);
            z10 = true;
        } else {
            str2 = null;
        }
        List<String> list4 = map.get("icy-url");
        if (list4 != null) {
            str3 = list4.get(0);
            z10 = true;
        } else {
            str3 = null;
        }
        List<String> list5 = map.get("icy-pub");
        if (list5 != null) {
            zEquals = list5.get(0).equals("1");
            z10 = true;
        } else {
            zEquals = false;
        }
        List<String> list6 = map.get("icy-metaint");
        if (list6 != null) {
            String str5 = list6.get(0);
            try {
                int i13 = Integer.parseInt(str5);
                if (i13 > 0) {
                    i12 = i13;
                } else {
                    try {
                        String strValueOf3 = String.valueOf(str5);
                        Log.w("IcyHeaders", strValueOf3.length() != 0 ? "Invalid metadata interval: ".concat(strValueOf3) : new String("Invalid metadata interval: "));
                        z11 = z10;
                    } catch (NumberFormatException unused3) {
                        i12 = i13;
                        String strValueOf4 = String.valueOf(str5);
                        Log.w("IcyHeaders", strValueOf4.length() != 0 ? "Invalid metadata interval: ".concat(strValueOf4) : new String("Invalid metadata interval: "));
                    }
                }
                z10 = z11;
            } catch (NumberFormatException unused4) {
            }
        }
        if (z10) {
            return new b(i10, str, str2, str3, zEquals, i12);
        }
        return null;
    }

    @Override // k9.a.b
    public final void a(o0.a aVar) {
        String str = this.f15020c;
        if (str != null) {
            aVar.E = str;
        }
        String str2 = this.f15019b;
        if (str2 != null) {
            aVar.C = str2;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f15018a == bVar.f15018a && z.a(this.f15019b, bVar.f15019b) && z.a(this.f15020c, bVar.f15020c) && z.a(this.d, bVar.d) && this.f15021e == bVar.f15021e && this.f15022f == bVar.f15022f;
    }

    @Override // k9.a.b
    public final /* synthetic */ j0 f() {
        return null;
    }

    public final int hashCode() {
        int i10 = (527 + this.f15018a) * 31;
        String str = this.f15019b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f15020c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f15021e ? 1 : 0)) * 31) + this.f15022f;
    }

    @Override // k9.a.b
    public final /* synthetic */ byte[] q() {
        return null;
    }

    public final String toString() {
        String str = this.f15020c;
        int iF = j.f(str, 80);
        String str2 = this.f15019b;
        StringBuilder sbF = a.a.f(j.f(str2, iF), "IcyHeaders: name=\"", str, "\", genre=\"", str2);
        sbF.append("\", bitrate=");
        sbF.append(this.f15018a);
        sbF.append(", metadataInterval=");
        sbF.append(this.f15022f);
        return sbF.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f15018a);
        parcel.writeString(this.f15019b);
        parcel.writeString(this.f15020c);
        parcel.writeString(this.d);
        int i11 = z.f13456a;
        parcel.writeInt(this.f15021e ? 1 : 0);
        parcel.writeInt(this.f15022f);
    }
}
