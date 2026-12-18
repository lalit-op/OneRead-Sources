package r9;

import android.os.Parcel;
import android.os.Parcelable;
import ka.q;

/* JADX INFO: loaded from: classes.dex */
public final class g extends b {
    public static final Parcelable.Creator<g> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f15805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15806b;

    public class a implements Parcelable.Creator<g> {
        @Override // android.os.Parcelable.Creator
        public final g createFromParcel(Parcel parcel) {
            return new g(parcel.readLong(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final g[] newArray(int i10) {
            return new g[i10];
        }
    }

    public g(long j10, long j11) {
        this.f15805a = j10;
        this.f15806b = j11;
    }

    public static long l(long j10, q qVar) {
        long jR = qVar.r();
        if ((128 & jR) != 0) {
            return 8589934591L & ((((jR & 1) << 32) | qVar.s()) + j10);
        }
        return -9223372036854775807L;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f15805a);
        parcel.writeLong(this.f15806b);
    }
}
