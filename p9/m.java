package p9;

import android.os.Parcel;
import android.os.Parcelable;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class m extends h {
    public static final Parcelable.Creator<m> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15328c;

    public class a implements Parcelable.Creator<m> {
        @Override // android.os.Parcelable.Creator
        public final m createFromParcel(Parcel parcel) {
            return new m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final m[] newArray(int i10) {
            return new m[i10];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m(Parcel parcel) {
        String string = parcel.readString();
        int i10 = z.f13456a;
        super(string);
        this.f15327b = parcel.readString();
        this.f15328c = parcel.readString();
    }

    public m(String str, String str2, String str3) {
        super(str);
        this.f15327b = str2;
        this.f15328c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        return this.f15316a.equals(mVar.f15316a) && z.a(this.f15327b, mVar.f15327b) && z.a(this.f15328c, mVar.f15328c);
    }

    public final int hashCode() {
        int iG = a.j.g(this.f15316a, 527, 31);
        String str = this.f15327b;
        int iHashCode = (iG + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f15328c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p9.h
    public final String toString() {
        String str = this.f15316a;
        int iF = a.j.f(str, 6);
        String str2 = this.f15328c;
        return a.i.f(a.j.f(str2, iF), str, ": url=", str2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f15316a);
        parcel.writeString(this.f15327b);
        parcel.writeString(this.f15328c);
    }
}
