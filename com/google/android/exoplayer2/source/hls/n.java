package com.google.android.exoplayer2.source.hls;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.o0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n implements k9.a.b {
    public static final Parcelable.Creator<n> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<b> f6639c;

    public class a implements Parcelable.Creator<n> {
        @Override // android.os.Parcelable.Creator
        public final n createFromParcel(Parcel parcel) {
            return new n(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final n[] newArray(int i10) {
            return new n[i10];
        }
    }

    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6641b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f6642c;
        public final String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f6643e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f6644f;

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

        public b(int i10, int i11, String str, String str2, String str3, String str4) {
            this.f6640a = i10;
            this.f6641b = i11;
            this.f6642c = str;
            this.d = str2;
            this.f6643e = str3;
            this.f6644f = str4;
        }

        public b(Parcel parcel) {
            this.f6640a = parcel.readInt();
            this.f6641b = parcel.readInt();
            this.f6642c = parcel.readString();
            this.d = parcel.readString();
            this.f6643e = parcel.readString();
            this.f6644f = parcel.readString();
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
            return this.f6640a == bVar.f6640a && this.f6641b == bVar.f6641b && TextUtils.equals(this.f6642c, bVar.f6642c) && TextUtils.equals(this.d, bVar.d) && TextUtils.equals(this.f6643e, bVar.f6643e) && TextUtils.equals(this.f6644f, bVar.f6644f);
        }

        public final int hashCode() {
            int i10 = ((this.f6640a * 31) + this.f6641b) * 31;
            String str = this.f6642c;
            int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.d;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f6643e;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f6644f;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f6640a);
            parcel.writeInt(this.f6641b);
            parcel.writeString(this.f6642c);
            parcel.writeString(this.d);
            parcel.writeString(this.f6643e);
            parcel.writeString(this.f6644f);
        }
    }

    public n(Parcel parcel) {
        this.f6637a = parcel.readString();
        this.f6638b = parcel.readString();
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add((b) parcel.readParcelable(b.class.getClassLoader()));
        }
        this.f6639c = Collections.unmodifiableList(arrayList);
    }

    public n(String str, String str2, List<b> list) {
        this.f6637a = str;
        this.f6638b = str2;
        this.f6639c = Collections.unmodifiableList(new ArrayList(list));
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
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return TextUtils.equals(this.f6637a, nVar.f6637a) && TextUtils.equals(this.f6638b, nVar.f6638b) && this.f6639c.equals(nVar.f6639c);
    }

    @Override // k9.a.b
    public final /* synthetic */ j0 f() {
        return null;
    }

    public final int hashCode() {
        String str = this.f6637a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f6638b;
        return this.f6639c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // k9.a.b
    public final /* synthetic */ byte[] q() {
        return null;
    }

    public final String toString() {
        String string;
        String str = this.f6637a;
        if (str != null) {
            int iF = a.j.f(str, 5);
            String str2 = this.f6638b;
            StringBuilder sbF = a.a.f(a.j.f(str2, iF), " [", str, ", ", str2);
            sbF.append("]");
            string = sbF.toString();
        } else {
            string = "";
        }
        String strValueOf = String.valueOf(string);
        return strValueOf.length() != 0 ? "HlsTrackMetadataEntry".concat(strValueOf) : new String("HlsTrackMetadataEntry");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f6637a);
        parcel.writeString(this.f6638b);
        List<b> list = this.f6639c;
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeParcelable(list.get(i11), 0);
        }
    }
}
