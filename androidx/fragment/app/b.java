package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f3674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<String> f3675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f3676c;
    public final int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CharSequence f3682j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3683k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CharSequence f3684l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<String> f3685m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList<String> f3686n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f3687o;

    public static class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public final b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final b[] newArray(int i10) {
            return new b[i10];
        }
    }

    public b(Parcel parcel) {
        this.f3674a = parcel.createIntArray();
        this.f3675b = parcel.createStringArrayList();
        this.f3676c = parcel.createIntArray();
        this.d = parcel.createIntArray();
        this.f3677e = parcel.readInt();
        this.f3678f = parcel.readInt();
        this.f3679g = parcel.readString();
        this.f3680h = parcel.readInt();
        this.f3681i = parcel.readInt();
        this.f3682j = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f3683k = parcel.readInt();
        this.f3684l = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f3685m = parcel.createStringArrayList();
        this.f3686n = parcel.createStringArrayList();
        this.f3687o = parcel.readInt() != 0;
    }

    public b(androidx.fragment.app.a aVar) {
        int size = aVar.f3775a.size();
        this.f3674a = new int[size * 5];
        if (!aVar.f3781h) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f3675b = new ArrayList<>(size);
        this.f3676c = new int[size];
        this.d = new int[size];
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            q.a aVar2 = aVar.f3775a.get(i10);
            int i12 = i11 + 1;
            this.f3674a[i11] = aVar2.f3790a;
            ArrayList<String> arrayList = this.f3675b;
            Fragment fragment = aVar2.f3791b;
            arrayList.add(fragment != null ? fragment.d : null);
            int[] iArr = this.f3674a;
            int i13 = i12 + 1;
            iArr[i12] = aVar2.f3792c;
            int i14 = i13 + 1;
            iArr[i13] = aVar2.d;
            int i15 = i14 + 1;
            iArr[i14] = aVar2.f3793e;
            iArr[i15] = aVar2.f3794f;
            this.f3676c[i10] = aVar2.f3795g.ordinal();
            this.d[i10] = aVar2.f3796h.ordinal();
            i10++;
            i11 = i15 + 1;
        }
        this.f3677e = aVar.f3779f;
        this.f3678f = aVar.f3780g;
        this.f3679g = aVar.f3782i;
        this.f3680h = aVar.f3671s;
        this.f3681i = aVar.f3783j;
        this.f3682j = aVar.f3784k;
        this.f3683k = aVar.f3785l;
        this.f3684l = aVar.f3786m;
        this.f3685m = aVar.f3787n;
        this.f3686n = aVar.f3788o;
        this.f3687o = aVar.f3789p;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f3674a);
        parcel.writeStringList(this.f3675b);
        parcel.writeIntArray(this.f3676c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.f3677e);
        parcel.writeInt(this.f3678f);
        parcel.writeString(this.f3679g);
        parcel.writeInt(this.f3680h);
        parcel.writeInt(this.f3681i);
        TextUtils.writeToParcel(this.f3682j, parcel, 0);
        parcel.writeInt(this.f3683k);
        TextUtils.writeToParcel(this.f3684l, parcel, 0);
        parcel.writeStringList(this.f3685m);
        parcel.writeStringList(this.f3686n);
        parcel.writeInt(this.f3687o ? 1 : 0);
    }
}
