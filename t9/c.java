package t9;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Comparable<c>, Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16289c;

    public class a implements Parcelable.Creator<c> {
        @Override // android.os.Parcelable.Creator
        public final c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c(Parcel parcel) {
        this.f16287a = parcel.readInt();
        this.f16288b = parcel.readInt();
        this.f16289c = parcel.readInt();
    }

    @Override // java.lang.Comparable
    public final int compareTo(c cVar) {
        c cVar2 = cVar;
        int i10 = this.f16287a - cVar2.f16287a;
        if (i10 != 0) {
            return i10;
        }
        int i11 = this.f16288b - cVar2.f16288b;
        return i11 == 0 ? this.f16289c - cVar2.f16289c : i11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f16287a == cVar.f16287a && this.f16288b == cVar.f16288b && this.f16289c == cVar.f16289c;
    }

    public final int hashCode() {
        return (((this.f16287a * 31) + this.f16288b) * 31) + this.f16289c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(35);
        sb2.append(this.f16287a);
        sb2.append(".");
        sb2.append(this.f16288b);
        sb2.append(".");
        sb2.append(this.f16289c);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f16287a);
        parcel.writeInt(this.f16288b);
        parcel.writeInt(this.f16289c);
    }
}
