package n9;

import a.j;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.o0;
import java.util.Arrays;
import ka.q;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class a implements k9.a.b {
    public static final Parcelable.Creator<a> CREATOR = new C0171a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14848c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f14850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f14851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f14852h;

    /* JADX INFO: renamed from: n9.a$a, reason: collision with other inner class name */
    public class C0171a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(int i10, String str, String str2, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f14846a = i10;
        this.f14847b = str;
        this.f14848c = str2;
        this.d = i11;
        this.f14849e = i12;
        this.f14850f = i13;
        this.f14851g = i14;
        this.f14852h = bArr;
    }

    public a(Parcel parcel) {
        this.f14846a = parcel.readInt();
        String string = parcel.readString();
        int i10 = z.f13456a;
        this.f14847b = string;
        this.f14848c = parcel.readString();
        this.d = parcel.readInt();
        this.f14849e = parcel.readInt();
        this.f14850f = parcel.readInt();
        this.f14851g = parcel.readInt();
        this.f14852h = parcel.createByteArray();
    }

    public static a l(q qVar) {
        int iC = qVar.c();
        String strP = qVar.p(qVar.c(), com.google.common.base.b.f8158a);
        String strO = qVar.o(qVar.c());
        int iC2 = qVar.c();
        int iC3 = qVar.c();
        int iC4 = qVar.c();
        int iC5 = qVar.c();
        int iC6 = qVar.c();
        byte[] bArr = new byte[iC6];
        qVar.b(0, iC6, bArr);
        return new a(iC, strP, strO, iC2, iC3, iC4, iC5, bArr);
    }

    @Override // k9.a.b
    public final void a(o0.a aVar) {
        aVar.a(this.f14846a, this.f14852h);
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
        return this.f14846a == aVar.f14846a && this.f14847b.equals(aVar.f14847b) && this.f14848c.equals(aVar.f14848c) && this.d == aVar.d && this.f14849e == aVar.f14849e && this.f14850f == aVar.f14850f && this.f14851g == aVar.f14851g && Arrays.equals(this.f14852h, aVar.f14852h);
    }

    @Override // k9.a.b
    public final /* synthetic */ j0 f() {
        return null;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f14852h) + ((((((((j.g(this.f14848c, j.g(this.f14847b, (this.f14846a + 527) * 31, 31), 31) + this.d) * 31) + this.f14849e) * 31) + this.f14850f) * 31) + this.f14851g) * 31);
    }

    @Override // k9.a.b
    public final /* synthetic */ byte[] q() {
        return null;
    }

    public final String toString() {
        String str = this.f14847b;
        int iF = j.f(str, 32);
        String str2 = this.f14848c;
        StringBuilder sb2 = new StringBuilder(j.f(str2, iF));
        sb2.append("Picture: mimeType=");
        sb2.append(str);
        sb2.append(", description=");
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f14846a);
        parcel.writeString(this.f14847b);
        parcel.writeString(this.f14848c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.f14849e);
        parcel.writeInt(this.f14850f);
        parcel.writeInt(this.f14851g);
        parcel.writeByteArray(this.f14852h);
    }
}
