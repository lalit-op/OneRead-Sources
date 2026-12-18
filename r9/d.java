package r9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d extends r9.b {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f15777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15779c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f15780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f15781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f15782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<b> f15783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f15784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f15785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f15786k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f15787l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f15788m;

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

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f15789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f15790b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f15791c;

        public b(int i10, long j10, long j11) {
            this.f15789a = i10;
            this.f15790b = j10;
            this.f15791c = j11;
        }
    }

    public d(long j10, boolean z10, boolean z11, boolean z12, boolean z13, long j11, long j12, List<b> list, boolean z14, long j13, int i10, int i11, int i12) {
        this.f15777a = j10;
        this.f15778b = z10;
        this.f15779c = z11;
        this.d = z12;
        this.f15780e = z13;
        this.f15781f = j11;
        this.f15782g = j12;
        this.f15783h = Collections.unmodifiableList(list);
        this.f15784i = z14;
        this.f15785j = j13;
        this.f15786k = i10;
        this.f15787l = i11;
        this.f15788m = i12;
    }

    public d(Parcel parcel) {
        this.f15777a = parcel.readLong();
        this.f15778b = parcel.readByte() == 1;
        this.f15779c = parcel.readByte() == 1;
        this.d = parcel.readByte() == 1;
        this.f15780e = parcel.readByte() == 1;
        this.f15781f = parcel.readLong();
        this.f15782g = parcel.readLong();
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(new b(parcel.readInt(), parcel.readLong(), parcel.readLong()));
        }
        this.f15783h = Collections.unmodifiableList(arrayList);
        this.f15784i = parcel.readByte() == 1;
        this.f15785j = parcel.readLong();
        this.f15786k = parcel.readInt();
        this.f15787l = parcel.readInt();
        this.f15788m = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f15777a);
        parcel.writeByte(this.f15778b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f15779c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f15780e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f15781f);
        parcel.writeLong(this.f15782g);
        List<b> list = this.f15783h;
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = list.get(i11);
            parcel.writeInt(bVar.f15789a);
            parcel.writeLong(bVar.f15790b);
            parcel.writeLong(bVar.f15791c);
        }
        parcel.writeByte(this.f15784i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f15785j);
        parcel.writeInt(this.f15786k);
        parcel.writeInt(this.f15787l);
        parcel.writeInt(this.f15788m);
    }
}
