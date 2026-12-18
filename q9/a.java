package q9;

import a.j;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.o0;
import java.util.Arrays;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class a implements k9.a.b {
    public static final Parcelable.Creator<a> CREATOR = new C0180a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f15508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15509c;
    public final int d;

    /* JADX INFO: renamed from: q9.a$a, reason: collision with other inner class name */
    public class C0180a implements Parcelable.Creator<a> {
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
        String string = parcel.readString();
        int i10 = z.f13456a;
        this.f15507a = string;
        this.f15508b = parcel.createByteArray();
        this.f15509c = parcel.readInt();
        this.d = parcel.readInt();
    }

    public a(String str, byte[] bArr, int i10, int i11) {
        this.f15507a = str;
        this.f15508b = bArr;
        this.f15509c = i10;
        this.d = i11;
    }

    @Override // k9.a.b
    public final /* synthetic */ void a(o0.a aVar) {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f15507a.equals(aVar.f15507a) && Arrays.equals(this.f15508b, aVar.f15508b) && this.f15509c == aVar.f15509c && this.d == aVar.d;
    }

    @Override // k9.a.b
    public final /* synthetic */ j0 f() {
        return null;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f15508b) + j.g(this.f15507a, 527, 31)) * 31) + this.f15509c) * 31) + this.d;
    }

    @Override // k9.a.b
    public final /* synthetic */ byte[] q() {
        return null;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f15507a);
        return strValueOf.length() != 0 ? "mdta: key=".concat(strValueOf) : new String("mdta: key=");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f15507a);
        parcel.writeByteArray(this.f15508b);
        parcel.writeInt(this.f15509c);
        parcel.writeInt(this.d);
    }
}
