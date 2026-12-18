package o9;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.o0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c implements k9.a.b {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f15023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15025c;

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
        byte[] bArrCreateByteArray = parcel.createByteArray();
        bArrCreateByteArray.getClass();
        this.f15023a = bArrCreateByteArray;
        this.f15024b = parcel.readString();
        this.f15025c = parcel.readString();
    }

    public c(String str, byte[] bArr, String str2) {
        this.f15023a = bArr;
        this.f15024b = str;
        this.f15025c = str2;
    }

    @Override // k9.a.b
    public final void a(o0.a aVar) {
        String str = this.f15024b;
        if (str != null) {
            aVar.f6441a = str;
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
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f15023a, ((c) obj).f15023a);
    }

    @Override // k9.a.b
    public final /* synthetic */ j0 f() {
        return null;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f15023a);
    }

    @Override // k9.a.b
    public final /* synthetic */ byte[] q() {
        return null;
    }

    public final String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f15024b, this.f15025c, Integer.valueOf(this.f15023a.length));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeByteArray(this.f15023a);
        parcel.writeString(this.f15024b);
        parcel.writeString(this.f15025c);
    }
}
