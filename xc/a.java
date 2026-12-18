package xc;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import t3.h;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends q4.a {
    public static final Parcelable.Creator<a> CREATOR = new C0218a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h<String, Bundle> f18772c;

    /* JADX INFO: renamed from: xc.a$a, reason: collision with other inner class name */
    public static class C0218a implements Parcelable.ClassLoaderCreator<a> {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i10) {
            return new a[i10];
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new a(parcel, classLoader);
        }
    }

    public a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i10 = parcel.readInt();
        String[] strArr = new String[i10];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[i10];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f18772c = new h<>(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            this.f18772c.put(strArr[i11], bundleArr[i11]);
        }
    }

    public a(Parcelable parcelable) {
        super(parcelable);
        this.f18772c = new h<>();
    }

    public final String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f18772c + "}";
    }

    @Override // q4.a, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f15396a, i10);
        h<String, Bundle> hVar = this.f18772c;
        int i11 = hVar.f16212c;
        parcel.writeInt(i11);
        String[] strArr = new String[i11];
        Bundle[] bundleArr = new Bundle[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            strArr[i12] = hVar.h(i12);
            bundleArr[i12] = hVar.l(i12);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }
}
