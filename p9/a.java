package p9;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.o0;
import java.util.Arrays;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h {
    public static final Parcelable.Creator<a> CREATOR = new C0178a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15294c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f15295e;

    /* JADX INFO: renamed from: p9.a$a, reason: collision with other inner class name */
    public class C0178a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(Parcel parcel) {
        super("APIC");
        String string = parcel.readString();
        int i10 = z.f13456a;
        this.f15293b = string;
        this.f15294c = parcel.readString();
        this.d = parcel.readInt();
        this.f15295e = parcel.createByteArray();
    }

    public a(String str, String str2, int i10, byte[] bArr) {
        super("APIC");
        this.f15293b = str;
        this.f15294c = str2;
        this.d = i10;
        this.f15295e = bArr;
    }

    @Override // p9.h, k9.a.b
    public final void a(o0.a aVar) {
        aVar.a(this.d, this.f15295e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.d == aVar.d && z.a(this.f15293b, aVar.f15293b) && z.a(this.f15294c, aVar.f15294c) && Arrays.equals(this.f15295e, aVar.f15295e);
    }

    public final int hashCode() {
        int i10 = (527 + this.d) * 31;
        String str = this.f15293b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f15294c;
        return Arrays.hashCode(this.f15295e) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // p9.h
    public final String toString() {
        String str = this.f15316a;
        int iF = a.j.f(str, 25);
        String str2 = this.f15293b;
        int iF2 = a.j.f(str2, iF);
        String str3 = this.f15294c;
        StringBuilder sbF = a.a.f(a.j.f(str3, iF2), str, ": mimeType=", str2, ", description=");
        sbF.append(str3);
        return sbF.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f15293b);
        parcel.writeString(this.f15294c);
        parcel.writeInt(this.d);
        parcel.writeByteArray(this.f15295e);
    }
}
