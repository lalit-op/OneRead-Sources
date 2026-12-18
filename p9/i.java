package p9;

import android.os.Parcel;
import android.os.Parcelable;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class i extends h {
    public static final Parcelable.Creator<i> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15318c;
    public final String d;

    public class a implements Parcelable.Creator<i> {
        @Override // android.os.Parcelable.Creator
        public final i createFromParcel(Parcel parcel) {
            return new i(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final i[] newArray(int i10) {
            return new i[i10];
        }
    }

    public i(Parcel parcel) {
        super("----");
        String string = parcel.readString();
        int i10 = z.f13456a;
        this.f15317b = string;
        this.f15318c = parcel.readString();
        this.d = parcel.readString();
    }

    public i(String str, String str2, String str3) {
        super("----");
        this.f15317b = str;
        this.f15318c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return z.a(this.f15318c, iVar.f15318c) && z.a(this.f15317b, iVar.f15317b) && z.a(this.d, iVar.d);
    }

    public final int hashCode() {
        String str = this.f15317b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f15318c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p9.h
    public final String toString() {
        String str = this.f15316a;
        int iF = a.j.f(str, 23);
        String str2 = this.f15317b;
        int iF2 = a.j.f(str2, iF);
        String str3 = this.f15318c;
        StringBuilder sbF = a.a.f(a.j.f(str3, iF2), str, ": domain=", str2, ", description=");
        sbF.append(str3);
        return sbF.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f15316a);
        parcel.writeString(this.f15317b);
        parcel.writeString(this.d);
    }
}
