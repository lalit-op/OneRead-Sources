package q9;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.o0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements k9.a.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f15510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f15512c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f15513e;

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

    public b(long j10, long j11, long j12, long j13, long j14) {
        this.f15510a = j10;
        this.f15511b = j11;
        this.f15512c = j12;
        this.d = j13;
        this.f15513e = j14;
    }

    public b(Parcel parcel) {
        this.f15510a = parcel.readLong();
        this.f15511b = parcel.readLong();
        this.f15512c = parcel.readLong();
        this.d = parcel.readLong();
        this.f15513e = parcel.readLong();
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
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f15510a == bVar.f15510a && this.f15511b == bVar.f15511b && this.f15512c == bVar.f15512c && this.d == bVar.d && this.f15513e == bVar.f15513e;
    }

    @Override // k9.a.b
    public final /* synthetic */ j0 f() {
        return null;
    }

    public final int hashCode() {
        long j10 = this.f15510a;
        long j11 = this.f15511b;
        int i10 = (((int) (j11 ^ (j11 >>> 32))) + ((((int) (j10 ^ (j10 >>> 32))) + 527) * 31)) * 31;
        long j12 = this.f15512c;
        int i11 = (((int) (j12 ^ (j12 >>> 32))) + i10) * 31;
        long j13 = this.d;
        int i12 = (((int) (j13 ^ (j13 >>> 32))) + i11) * 31;
        long j14 = this.f15513e;
        return ((int) ((j14 >>> 32) ^ j14)) + i12;
    }

    @Override // k9.a.b
    public final /* synthetic */ byte[] q() {
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(218);
        sb2.append("Motion photo metadata: photoStartPosition=");
        sb2.append(this.f15510a);
        sb2.append(", photoSize=");
        sb2.append(this.f15511b);
        sb2.append(", photoPresentationTimestampUs=");
        sb2.append(this.f15512c);
        sb2.append(", videoStartPosition=");
        sb2.append(this.d);
        sb2.append(", videoSize=");
        sb2.append(this.f15513e);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f15510a);
        parcel.writeLong(this.f15511b);
        parcel.writeLong(this.f15512c);
        parcel.writeLong(this.d);
        parcel.writeLong(this.f15513e);
    }
}
