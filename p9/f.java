package p9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class f extends h {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15309c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f15310e;

    public class a implements Parcelable.Creator<f> {
        @Override // android.os.Parcelable.Creator
        public final f createFromParcel(Parcel parcel) {
            return new f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final f[] newArray(int i10) {
            return new f[i10];
        }
    }

    public f(Parcel parcel) {
        super("GEOB");
        String string = parcel.readString();
        int i10 = z.f13456a;
        this.f15308b = string;
        this.f15309c = parcel.readString();
        this.d = parcel.readString();
        this.f15310e = parcel.createByteArray();
    }

    public f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f15308b = str;
        this.f15309c = str2;
        this.d = str3;
        this.f15310e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return z.a(this.f15308b, fVar.f15308b) && z.a(this.f15309c, fVar.f15309c) && z.a(this.d, fVar.d) && Arrays.equals(this.f15310e, fVar.f15310e);
    }

    public final int hashCode() {
        String str = this.f15308b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f15309c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        return Arrays.hashCode(this.f15310e) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // p9.h
    public final String toString() {
        String str = this.f15316a;
        int iF = a.j.f(str, 36);
        String str2 = this.f15308b;
        int iF2 = a.j.f(str2, iF);
        String str3 = this.f15309c;
        int iF3 = a.j.f(str3, iF2);
        String str4 = this.d;
        StringBuilder sbF = a.a.f(a.j.f(str4, iF3), str, ": mimeType=", str2, ", filename=");
        sbF.append(str3);
        sbF.append(", description=");
        sbF.append(str4);
        return sbF.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f15308b);
        parcel.writeString(this.f15309c);
        parcel.writeString(this.d);
        parcel.writeByteArray(this.f15310e);
    }
}
