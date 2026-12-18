package q9;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.o0;

/* JADX INFO: loaded from: classes.dex */
public final class d implements k9.a.b {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f15518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15519b;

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

    public d(float f10, int i10) {
        this.f15518a = f10;
        this.f15519b = i10;
    }

    public d(Parcel parcel) {
        this.f15518a = parcel.readFloat();
        this.f15519b = parcel.readInt();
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
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f15518a == dVar.f15518a && this.f15519b == dVar.f15519b;
    }

    @Override // k9.a.b
    public final /* synthetic */ j0 f() {
        return null;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f15518a).hashCode() + 527) * 31) + this.f15519b;
    }

    @Override // k9.a.b
    public final /* synthetic */ byte[] q() {
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(73);
        sb2.append("smta: captureFrameRate=");
        sb2.append(this.f15518a);
        sb2.append(", svcTemporalLayerCount=");
        sb2.append(this.f15519b);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.f15518a);
        parcel.writeInt(this.f15519b);
    }
}
