package wb;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends nb.a {
    public static final Parcelable.Creator<s> CREATOR = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f18298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18299c;
    public final long d;

    public s(String str, q qVar, String str2, long j10) {
        this.f18297a = str;
        this.f18298b = qVar;
        this.f18299c = str2;
        this.d = j10;
    }

    public s(s sVar, long j10) {
        com.google.android.gms.common.internal.l.h(sVar);
        this.f18297a = sVar.f18297a;
        this.f18298b = sVar.f18298b;
        this.f18299c = sVar.f18299c;
        this.d = j10;
    }

    public final String toString() {
        return "origin=" + this.f18299c + ",name=" + this.f18297a + ",params=" + String.valueOf(this.f18298b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        t.a(this, parcel, i10);
    }
}
