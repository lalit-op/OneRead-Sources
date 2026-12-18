package p9;

import android.os.Parcel;
import android.os.Parcelable;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class e extends h {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15307c;
    public final String d;

    public class a implements Parcelable.Creator<e> {
        @Override // android.os.Parcelable.Creator
        public final e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final e[] newArray(int i10) {
            return new e[i10];
        }
    }

    public e(Parcel parcel) {
        super("COMM");
        String string = parcel.readString();
        int i10 = z.f13456a;
        this.f15306b = string;
        this.f15307c = parcel.readString();
        this.d = parcel.readString();
    }

    public e(String str, String str2, String str3) {
        super("COMM");
        this.f15306b = str;
        this.f15307c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return z.a(this.f15307c, eVar.f15307c) && z.a(this.f15306b, eVar.f15306b) && z.a(this.d, eVar.d);
    }

    public final int hashCode() {
        String str = this.f15306b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f15307c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p9.h
    public final String toString() {
        String str = this.f15316a;
        int iF = a.j.f(str, 25);
        String str2 = this.f15306b;
        int iF2 = a.j.f(str2, iF);
        String str3 = this.f15307c;
        StringBuilder sbF = a.a.f(a.j.f(str3, iF2), str, ": language=", str2, ", description=");
        sbF.append(str3);
        return sbF.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f15316a);
        parcel.writeString(this.f15306b);
        parcel.writeString(this.d);
    }
}
