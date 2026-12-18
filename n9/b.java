package n9;

import a.j;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.o0;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class b implements k9.a.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14854b;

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

    public b(Parcel parcel) {
        String string = parcel.readString();
        int i10 = z.f13456a;
        this.f14853a = string;
        this.f14854b = parcel.readString();
    }

    public b(String str, String str2) {
        this.f14853a = str;
        this.f14854b = str2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    @Override // k9.a.b
    public final void a(o0.a aVar) {
        byte b10;
        String str = this.f14853a;
        str.getClass();
        switch (str) {
            case "ALBUM":
                b10 = 0;
                break;
            case "TITLE":
                b10 = 1;
                break;
            case "DESCRIPTION":
                b10 = 2;
                break;
            case "ALBUMARTIST":
                b10 = 3;
                break;
            case "ARTIST":
                b10 = 4;
                break;
            default:
                b10 = -1;
                break;
        }
        String str2 = this.f14854b;
        if (b10 == 0) {
            aVar.f6443c = str2;
            return;
        }
        if (b10 == 1) {
            aVar.f6441a = str2;
            return;
        }
        if (b10 == 2) {
            aVar.f6446g = str2;
        } else if (b10 == 3) {
            aVar.d = str2;
        } else {
            if (b10 != 4) {
                return;
            }
            aVar.f6442b = str2;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f14853a.equals(bVar.f14853a) && this.f14854b.equals(bVar.f14854b);
    }

    @Override // k9.a.b
    public final /* synthetic */ j0 f() {
        return null;
    }

    public final int hashCode() {
        return this.f14854b.hashCode() + j.g(this.f14853a, 527, 31);
    }

    @Override // k9.a.b
    public final /* synthetic */ byte[] q() {
        return null;
    }

    public final String toString() {
        String str = this.f14853a;
        int iF = j.f(str, 5);
        String str2 = this.f14854b;
        StringBuilder sb2 = new StringBuilder(j.f(str2, iF));
        sb2.append("VC: ");
        sb2.append(str);
        sb2.append("=");
        sb2.append(str2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f14853a);
        parcel.writeString(this.f14854b);
    }
}
