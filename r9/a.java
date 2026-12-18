package r9;

import android.os.Parcel;
import android.os.Parcelable;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {
    public static final Parcelable.Creator<a> CREATOR = new C0189a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f15771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f15773c;

    /* JADX INFO: renamed from: r9.a$a, reason: collision with other inner class name */
    public class C0189a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(long j10, byte[] bArr, long j11) {
        this.f15771a = j11;
        this.f15772b = j10;
        this.f15773c = bArr;
    }

    public a(Parcel parcel) {
        this.f15771a = parcel.readLong();
        this.f15772b = parcel.readLong();
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i10 = z.f13456a;
        this.f15773c = bArrCreateByteArray;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f15771a);
        parcel.writeLong(this.f15772b);
        parcel.writeByteArray(this.f15773c);
    }
}
