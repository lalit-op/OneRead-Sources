package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Comparator<C0058b>, Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0058b[] f6055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6057c;
    public final int d;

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

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.b$b, reason: collision with other inner class name */
    public static final class C0058b implements Parcelable {
        public static final Parcelable.Creator<C0058b> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6058a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final UUID f6059b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f6060c;
        public final String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f6061e;

        /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.b$b$a */
        public class a implements Parcelable.Creator<C0058b> {
            @Override // android.os.Parcelable.Creator
            public final C0058b createFromParcel(Parcel parcel) {
                return new C0058b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final C0058b[] newArray(int i10) {
                return new C0058b[i10];
            }
        }

        public C0058b() {
            throw null;
        }

        public C0058b(Parcel parcel) {
            this.f6059b = new UUID(parcel.readLong(), parcel.readLong());
            this.f6060c = parcel.readString();
            String string = parcel.readString();
            int i10 = z.f13456a;
            this.d = string;
            this.f6061e = parcel.createByteArray();
        }

        public C0058b(UUID uuid, String str, String str2, byte[] bArr) {
            uuid.getClass();
            this.f6059b = uuid;
            this.f6060c = str;
            str2.getClass();
            this.d = str2;
            this.f6061e = bArr;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof C0058b)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            C0058b c0058b = (C0058b) obj;
            return z.a(this.f6060c, c0058b.f6060c) && z.a(this.d, c0058b.d) && z.a(this.f6059b, c0058b.f6059b) && Arrays.equals(this.f6061e, c0058b.f6061e);
        }

        public final int hashCode() {
            if (this.f6058a == 0) {
                int iHashCode = this.f6059b.hashCode() * 31;
                String str = this.f6060c;
                this.f6058a = Arrays.hashCode(this.f6061e) + a.j.g(this.d, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
            }
            return this.f6058a;
        }

        public final boolean l(UUID uuid) {
            UUID uuid2 = com.google.android.exoplayer2.i.f6151a;
            UUID uuid3 = this.f6059b;
            return uuid2.equals(uuid3) || uuid.equals(uuid3);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            UUID uuid = this.f6059b;
            parcel.writeLong(uuid.getMostSignificantBits());
            parcel.writeLong(uuid.getLeastSignificantBits());
            parcel.writeString(this.f6060c);
            parcel.writeString(this.d);
            parcel.writeByteArray(this.f6061e);
        }
    }

    public b() {
        throw null;
    }

    public b(Parcel parcel) {
        this.f6057c = parcel.readString();
        C0058b[] c0058bArr = (C0058b[]) parcel.createTypedArray(C0058b.CREATOR);
        int i10 = z.f13456a;
        this.f6055a = c0058bArr;
        this.d = c0058bArr.length;
    }

    public b(String str, boolean z10, C0058b... c0058bArr) {
        this.f6057c = str;
        c0058bArr = z10 ? (C0058b[]) c0058bArr.clone() : c0058bArr;
        this.f6055a = c0058bArr;
        this.d = c0058bArr.length;
        Arrays.sort(c0058bArr, this);
    }

    @Override // java.util.Comparator
    public final int compare(C0058b c0058b, C0058b c0058b2) {
        C0058b c0058b3 = c0058b;
        C0058b c0058b4 = c0058b2;
        UUID uuid = com.google.android.exoplayer2.i.f6151a;
        if (uuid.equals(c0058b3.f6059b)) {
            return uuid.equals(c0058b4.f6059b) ? 0 : 1;
        }
        return c0058b3.f6059b.compareTo(c0058b4.f6059b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return z.a(this.f6057c, bVar.f6057c) && Arrays.equals(this.f6055a, bVar.f6055a);
    }

    public final int hashCode() {
        if (this.f6056b == 0) {
            String str = this.f6057c;
            this.f6056b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f6055a);
        }
        return this.f6056b;
    }

    public final b l(String str) {
        return z.a(this.f6057c, str) ? this : new b(str, false, this.f6055a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f6057c);
        parcel.writeTypedArray(this.f6055a, 0);
    }
}
