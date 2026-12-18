package l9;

import a.j;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.o0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements k9.a.b {
    public static final Parcelable.Creator<a> CREATOR = new C0157a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13800b;

    /* JADX INFO: renamed from: l9.a$a, reason: collision with other inner class name */
    public class C0157a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            String string = parcel.readString();
            string.getClass();
            return new a(parcel.readInt(), string);
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(int i10, String str) {
        this.f13799a = i10;
        this.f13800b = str;
    }

    @Override // k9.a.b
    public final /* synthetic */ void a(o0.a aVar) {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // k9.a.b
    public final /* synthetic */ j0 f() {
        return null;
    }

    @Override // k9.a.b
    public final /* synthetic */ byte[] q() {
        return null;
    }

    public final String toString() {
        String str = this.f13800b;
        StringBuilder sb2 = new StringBuilder(j.f(str, 33));
        sb2.append("Ait(controlCode=");
        sb2.append(this.f13799a);
        sb2.append(",url=");
        sb2.append(str);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f13800b);
        parcel.writeInt(this.f13799a);
    }
}
