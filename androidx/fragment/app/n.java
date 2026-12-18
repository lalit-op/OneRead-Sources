package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class n implements Parcelable {
    public static final Parcelable.Creator<n> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<p> f3753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<String> f3754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b[] f3755c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3756e;

    public static class a implements Parcelable.Creator<n> {
        @Override // android.os.Parcelable.Creator
        public final n createFromParcel(Parcel parcel) {
            return new n(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final n[] newArray(int i10) {
            return new n[i10];
        }
    }

    public n() {
        this.d = null;
    }

    public n(Parcel parcel) {
        this.d = null;
        this.f3753a = parcel.createTypedArrayList(p.CREATOR);
        this.f3754b = parcel.createStringArrayList();
        this.f3755c = (b[]) parcel.createTypedArray(b.CREATOR);
        this.d = parcel.readString();
        this.f3756e = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeTypedList(this.f3753a);
        parcel.writeStringList(this.f3754b);
        parcel.writeTypedArray(this.f3755c, i10);
        parcel.writeString(this.d);
        parcel.writeInt(this.f3756e);
    }
}
