package l5;

import alldocumentreader.office.viewer.filereader.utils.d;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    public final SparseIntArray d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f13739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f13741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f13742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13743i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13744j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13745k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new t3.b(), new t3.b(), new t3.b());
    }

    public b(Parcel parcel, int i10, int i11, String str, t3.b<String, Method> bVar, t3.b<String, Method> bVar2, t3.b<String, Class> bVar3) {
        super(bVar, bVar2, bVar3);
        this.d = new SparseIntArray();
        this.f13743i = -1;
        this.f13745k = -1;
        this.f13739e = parcel;
        this.f13740f = i10;
        this.f13741g = i11;
        this.f13744j = i10;
        this.f13742h = str;
    }

    @Override // l5.a
    public final b a() {
        Parcel parcel = this.f13739e;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.f13744j;
        if (i10 == this.f13740f) {
            i10 = this.f13741g;
        }
        return new b(parcel, iDataPosition, i10, d.e(new StringBuilder(), this.f13742h, "  "), this.f13736a, this.f13737b, this.f13738c);
    }

    @Override // l5.a
    public final boolean e() {
        return this.f13739e.readInt() != 0;
    }

    @Override // l5.a
    public final byte[] f() {
        Parcel parcel = this.f13739e;
        int i10 = parcel.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        parcel.readByteArray(bArr);
        return bArr;
    }

    @Override // l5.a
    public final CharSequence g() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f13739e);
    }

    @Override // l5.a
    public final boolean h(int i10) {
        while (this.f13744j < this.f13741g) {
            int i11 = this.f13745k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            int i12 = this.f13744j;
            Parcel parcel = this.f13739e;
            parcel.setDataPosition(i12);
            int i13 = parcel.readInt();
            this.f13745k = parcel.readInt();
            this.f13744j += i13;
        }
        return this.f13745k == i10;
    }

    @Override // l5.a
    public final int i() {
        return this.f13739e.readInt();
    }

    @Override // l5.a
    public final <T extends Parcelable> T j() {
        return (T) this.f13739e.readParcelable(b.class.getClassLoader());
    }

    @Override // l5.a
    public final String k() {
        return this.f13739e.readString();
    }

    @Override // l5.a
    public final void m(int i10) {
        u();
        this.f13743i = i10;
        this.d.put(i10, this.f13739e.dataPosition());
        q(0);
        q(i10);
    }

    @Override // l5.a
    public final void n(boolean z10) {
        this.f13739e.writeInt(z10 ? 1 : 0);
    }

    @Override // l5.a
    public final void o(byte[] bArr) {
        Parcel parcel = this.f13739e;
        if (bArr == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
    }

    @Override // l5.a
    public final void p(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f13739e, 0);
    }

    @Override // l5.a
    public final void q(int i10) {
        this.f13739e.writeInt(i10);
    }

    @Override // l5.a
    public final void r(Parcelable parcelable) {
        this.f13739e.writeParcelable(parcelable, 0);
    }

    @Override // l5.a
    public final void s(String str) {
        this.f13739e.writeString(str);
    }

    public final void u() {
        int i10 = this.f13743i;
        if (i10 >= 0) {
            int i11 = this.d.get(i10);
            Parcel parcel = this.f13739e;
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i11);
            parcel.writeInt(iDataPosition - i11);
            parcel.setDataPosition(iDataPosition);
        }
    }
}
