package p9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class c extends h {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15298c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f15299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f15300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h[] f15301g;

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
        super("CHAP");
        String string = parcel.readString();
        int i10 = z.f13456a;
        this.f15297b = string;
        this.f15298c = parcel.readInt();
        this.d = parcel.readInt();
        this.f15299e = parcel.readLong();
        this.f15300f = parcel.readLong();
        int i11 = parcel.readInt();
        this.f15301g = new h[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            this.f15301g[i12] = (h) parcel.readParcelable(h.class.getClassLoader());
        }
    }

    public c(String str, int i10, int i11, long j10, long j11, h[] hVarArr) {
        super("CHAP");
        this.f15297b = str;
        this.f15298c = i10;
        this.d = i11;
        this.f15299e = j10;
        this.f15300f = j11;
        this.f15301g = hVarArr;
    }

    @Override // p9.h, android.os.Parcelable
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
        c cVar = (c) obj;
        return this.f15298c == cVar.f15298c && this.d == cVar.d && this.f15299e == cVar.f15299e && this.f15300f == cVar.f15300f && z.a(this.f15297b, cVar.f15297b) && Arrays.equals(this.f15301g, cVar.f15301g);
    }

    public final int hashCode() {
        int i10 = (((((((527 + this.f15298c) * 31) + this.d) * 31) + ((int) this.f15299e)) * 31) + ((int) this.f15300f)) * 31;
        String str = this.f15297b;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f15297b);
        parcel.writeInt(this.f15298c);
        parcel.writeInt(this.d);
        parcel.writeLong(this.f15299e);
        parcel.writeLong(this.f15300f);
        h[] hVarArr = this.f15301g;
        parcel.writeInt(hVarArr.length);
        for (h hVar : hVarArr) {
            parcel.writeParcelable(hVar, 0);
        }
    }
}
