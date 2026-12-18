package p9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class k extends h {
    public static final Parcelable.Creator<k> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f15324c;

    public class a implements Parcelable.Creator<k> {
        @Override // android.os.Parcelable.Creator
        public final k createFromParcel(Parcel parcel) {
            return new k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final k[] newArray(int i10) {
            return new k[i10];
        }
    }

    public k(Parcel parcel) {
        super("PRIV");
        String string = parcel.readString();
        int i10 = z.f13456a;
        this.f15323b = string;
        this.f15324c = parcel.createByteArray();
    }

    public k(String str, byte[] bArr) {
        super("PRIV");
        this.f15323b = str;
        this.f15324c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return z.a(this.f15323b, kVar.f15323b) && Arrays.equals(this.f15324c, kVar.f15324c);
    }

    public final int hashCode() {
        String str = this.f15323b;
        return Arrays.hashCode(this.f15324c) + ((527 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // p9.h
    public final String toString() {
        String str = this.f15316a;
        int iF = a.j.f(str, 8);
        String str2 = this.f15323b;
        return a.i.f(a.j.f(str2, iF), str, ": owner=", str2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f15323b);
        parcel.writeByteArray(this.f15324c);
    }
}
