package p9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class j extends h {
    public static final Parcelable.Creator<j> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15320c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f15321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f15322f;

    public class a implements Parcelable.Creator<j> {
        @Override // android.os.Parcelable.Creator
        public final j createFromParcel(Parcel parcel) {
            return new j(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final j[] newArray(int i10) {
            return new j[i10];
        }
    }

    public j(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f15319b = i10;
        this.f15320c = i11;
        this.d = i12;
        this.f15321e = iArr;
        this.f15322f = iArr2;
    }

    public j(Parcel parcel) {
        super("MLLT");
        this.f15319b = parcel.readInt();
        this.f15320c = parcel.readInt();
        this.d = parcel.readInt();
        int[] iArrCreateIntArray = parcel.createIntArray();
        int i10 = z.f13456a;
        this.f15321e = iArrCreateIntArray;
        this.f15322f = parcel.createIntArray();
    }

    @Override // p9.h, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f15319b == jVar.f15319b && this.f15320c == jVar.f15320c && this.d == jVar.d && Arrays.equals(this.f15321e, jVar.f15321e) && Arrays.equals(this.f15322f, jVar.f15322f);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f15322f) + ((Arrays.hashCode(this.f15321e) + ((((((527 + this.f15319b) * 31) + this.f15320c) * 31) + this.d) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f15319b);
        parcel.writeInt(this.f15320c);
        parcel.writeInt(this.d);
        parcel.writeIntArray(this.f15321e);
        parcel.writeIntArray(this.f15322f);
    }
}
