package m9;

import a.j;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.o0;
import java.util.Arrays;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class a implements k9.a.b {
    public static final Parcelable.Creator<a> CREATOR;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j0 f14404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j0 f14405h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f14408c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f14409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14410f;

    /* JADX INFO: renamed from: m9.a$a, reason: collision with other inner class name */
    public class C0163a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    static {
        j0.a aVar = new j0.a();
        aVar.f6205k = "application/id3";
        f14404g = aVar.a();
        j0.a aVar2 = new j0.a();
        aVar2.f6205k = "application/x-scte35";
        f14405h = aVar2.a();
        CREATOR = new C0163a();
    }

    public a(Parcel parcel) {
        String string = parcel.readString();
        int i10 = z.f13456a;
        this.f14406a = string;
        this.f14407b = parcel.readString();
        this.f14408c = parcel.readLong();
        this.d = parcel.readLong();
        this.f14409e = parcel.createByteArray();
    }

    public a(String str, String str2, long j10, long j11, byte[] bArr) {
        this.f14406a = str;
        this.f14407b = str2;
        this.f14408c = j10;
        this.d = j11;
        this.f14409e = bArr;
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
        return this.f14408c == aVar.f14408c && this.d == aVar.d && z.a(this.f14406a, aVar.f14406a) && z.a(this.f14407b, aVar.f14407b) && Arrays.equals(this.f14409e, aVar.f14409e);
    }

    @Override // k9.a.b
    public final j0 f() {
        String str = this.f14406a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f14405h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f14404g;
            default:
                return null;
        }
    }

    public final int hashCode() {
        if (this.f14410f == 0) {
            String str = this.f14406a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f14407b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j10 = this.f14408c;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.d;
            this.f14410f = Arrays.hashCode(this.f14409e) + ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31);
        }
        return this.f14410f;
    }

    @Override // k9.a.b
    public final byte[] q() {
        if (f() != null) {
            return this.f14409e;
        }
        return null;
    }

    public final String toString() {
        String str = this.f14406a;
        int iF = j.f(str, 79);
        String str2 = this.f14407b;
        StringBuilder sb2 = new StringBuilder(j.f(str2, iF));
        sb2.append("EMSG: scheme=");
        sb2.append(str);
        sb2.append(", id=");
        sb2.append(this.d);
        sb2.append(", durationMs=");
        sb2.append(this.f14408c);
        sb2.append(", value=");
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f14406a);
        parcel.writeString(this.f14407b);
        parcel.writeLong(this.f14408c);
        parcel.writeLong(this.d);
        parcel.writeByteArray(this.f14409e);
    }
}
