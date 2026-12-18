package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class p implements Parcelable {
    public static final Parcelable.Creator<p> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3764c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3769i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Bundle f3770j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f3771k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3772l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bundle f3773m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Fragment f3774n;

    public static class a implements Parcelable.Creator<p> {
        @Override // android.os.Parcelable.Creator
        public final p createFromParcel(Parcel parcel) {
            return new p(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final p[] newArray(int i10) {
            return new p[i10];
        }
    }

    public p(Parcel parcel) {
        this.f3762a = parcel.readString();
        this.f3763b = parcel.readString();
        this.f3764c = parcel.readInt() != 0;
        this.d = parcel.readInt();
        this.f3765e = parcel.readInt();
        this.f3766f = parcel.readString();
        this.f3767g = parcel.readInt() != 0;
        this.f3768h = parcel.readInt() != 0;
        this.f3769i = parcel.readInt() != 0;
        this.f3770j = parcel.readBundle();
        this.f3771k = parcel.readInt() != 0;
        this.f3773m = parcel.readBundle();
        this.f3772l = parcel.readInt();
    }

    public p(Fragment fragment) {
        this.f3762a = fragment.getClass().getName();
        this.f3763b = fragment.d;
        this.f3764c = fragment.f3642l;
        this.d = fragment.f3650u;
        this.f3765e = fragment.f3651v;
        this.f3766f = fragment.f3652w;
        this.f3767g = fragment.f3654z;
        this.f3768h = fragment.f3641k;
        this.f3769i = fragment.f3653y;
        this.f3770j = fragment.f3635e;
        this.f3771k = fragment.x;
        this.f3772l = fragment.M.ordinal();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f3762a);
        sb2.append(" (");
        sb2.append(this.f3763b);
        sb2.append(")}:");
        if (this.f3764c) {
            sb2.append(" fromLayout");
        }
        int i10 = this.f3765e;
        if (i10 != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(i10));
        }
        String str = this.f3766f;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(str);
        }
        if (this.f3767g) {
            sb2.append(" retainInstance");
        }
        if (this.f3768h) {
            sb2.append(" removing");
        }
        if (this.f3769i) {
            sb2.append(" detached");
        }
        if (this.f3771k) {
            sb2.append(" hidden");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f3762a);
        parcel.writeString(this.f3763b);
        parcel.writeInt(this.f3764c ? 1 : 0);
        parcel.writeInt(this.d);
        parcel.writeInt(this.f3765e);
        parcel.writeString(this.f3766f);
        parcel.writeInt(this.f3767g ? 1 : 0);
        parcel.writeInt(this.f3768h ? 1 : 0);
        parcel.writeInt(this.f3769i ? 1 : 0);
        parcel.writeBundle(this.f3770j);
        parcel.writeInt(this.f3771k ? 1 : 0);
        parcel.writeBundle(this.f3773m);
        parcel.writeInt(this.f3772l);
    }
}
