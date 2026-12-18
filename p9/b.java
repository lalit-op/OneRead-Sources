package p9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class b extends h {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f15296b;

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

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Parcel parcel) {
        String string = parcel.readString();
        int i10 = z.f13456a;
        super(string);
        this.f15296b = parcel.createByteArray();
    }

    public b(String str, byte[] bArr) {
        super(str);
        this.f15296b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f15316a.equals(bVar.f15316a) && Arrays.equals(this.f15296b, bVar.f15296b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f15296b) + a.j.g(this.f15316a, 527, 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f15316a);
        parcel.writeByteArray(this.f15296b);
    }
}
