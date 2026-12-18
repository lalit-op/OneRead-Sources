package p9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class d extends h {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15303c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f15304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h[] f15305f;

    public class a implements Parcelable.Creator<d> {
        @Override // android.os.Parcelable.Creator
        public final d createFromParcel(Parcel parcel) {
            return new d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final d[] newArray(int i10) {
            return new d[i10];
        }
    }

    public d(Parcel parcel) {
        super("CTOC");
        String string = parcel.readString();
        int i10 = z.f13456a;
        this.f15302b = string;
        this.f15303c = parcel.readByte() != 0;
        this.d = parcel.readByte() != 0;
        this.f15304e = parcel.createStringArray();
        int i11 = parcel.readInt();
        this.f15305f = new h[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            this.f15305f[i12] = (h) parcel.readParcelable(h.class.getClassLoader());
        }
    }

    public d(String str, boolean z10, boolean z11, String[] strArr, h[] hVarArr) {
        super("CTOC");
        this.f15302b = str;
        this.f15303c = z10;
        this.d = z11;
        this.f15304e = strArr;
        this.f15305f = hVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f15303c == dVar.f15303c && this.d == dVar.d && z.a(this.f15302b, dVar.f15302b) && Arrays.equals(this.f15304e, dVar.f15304e) && Arrays.equals(this.f15305f, dVar.f15305f);
    }

    public final int hashCode() {
        int i10 = (((527 + (this.f15303c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31;
        String str = this.f15302b;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f15302b);
        parcel.writeByte(this.f15303c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f15304e);
        h[] hVarArr = this.f15305f;
        parcel.writeInt(hVarArr.length);
        for (h hVar : hVarArr) {
            parcel.writeParcelable(hVar, 0);
        }
    }
}
