package r9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends r9.b {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<c> f15792a;

    public class a implements Parcelable.Creator<f> {
        @Override // android.os.Parcelable.Creator
        public final f createFromParcel(Parcel parcel) {
            return new f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final f[] newArray(int i10) {
            return new f[i10];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f15793a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f15794b;

        public b(int i10, long j10) {
            this.f15793a = i10;
            this.f15794b = j10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f15795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f15796b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f15797c;
        public final boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f15798e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List<b> f15799f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f15800g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f15801h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f15802i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f15803j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f15804k;

        public c(long j10, boolean z10, boolean z11, boolean z12, ArrayList arrayList, long j11, boolean z13, long j12, int i10, int i11, int i12) {
            this.f15795a = j10;
            this.f15796b = z10;
            this.f15797c = z11;
            this.d = z12;
            this.f15799f = Collections.unmodifiableList(arrayList);
            this.f15798e = j11;
            this.f15800g = z13;
            this.f15801h = j12;
            this.f15802i = i10;
            this.f15803j = i11;
            this.f15804k = i12;
        }

        public c(Parcel parcel) {
            this.f15795a = parcel.readLong();
            this.f15796b = parcel.readByte() == 1;
            this.f15797c = parcel.readByte() == 1;
            this.d = parcel.readByte() == 1;
            int i10 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(new b(parcel.readInt(), parcel.readLong()));
            }
            this.f15799f = Collections.unmodifiableList(arrayList);
            this.f15798e = parcel.readLong();
            this.f15800g = parcel.readByte() == 1;
            this.f15801h = parcel.readLong();
            this.f15802i = parcel.readInt();
            this.f15803j = parcel.readInt();
            this.f15804k = parcel.readInt();
        }
    }

    public f(Parcel parcel) {
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(new c(parcel));
        }
        this.f15792a = Collections.unmodifiableList(arrayList);
    }

    public f(ArrayList arrayList) {
        this.f15792a = Collections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        List<c> list = this.f15792a;
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            c cVar = list.get(i11);
            parcel.writeLong(cVar.f15795a);
            parcel.writeByte(cVar.f15796b ? (byte) 1 : (byte) 0);
            parcel.writeByte(cVar.f15797c ? (byte) 1 : (byte) 0);
            parcel.writeByte(cVar.d ? (byte) 1 : (byte) 0);
            List<b> list2 = cVar.f15799f;
            int size2 = list2.size();
            parcel.writeInt(size2);
            for (int i12 = 0; i12 < size2; i12++) {
                b bVar = list2.get(i12);
                parcel.writeInt(bVar.f15793a);
                parcel.writeLong(bVar.f15794b);
            }
            parcel.writeLong(cVar.f15798e);
            parcel.writeByte(cVar.f15800g ? (byte) 1 : (byte) 0);
            parcel.writeLong(cVar.f15801h);
            parcel.writeInt(cVar.f15802i);
            parcel.writeInt(cVar.f15803j);
            parcel.writeInt(cVar.f15804k);
        }
    }
}
