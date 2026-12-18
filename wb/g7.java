package wb;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class g7 extends nb.a {
    public static final Parcelable.Creator<g7> CREATOR = new h7();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18011c;
    public final Long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f18012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f18013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Double f18014g;

    public g7(int i10, String str, long j10, Long l10, Float f10, String str2, String str3, Double d) {
        this.f18009a = i10;
        this.f18010b = str;
        this.f18011c = j10;
        this.d = l10;
        if (i10 == 1) {
            this.f18014g = f10 != null ? Double.valueOf(f10.doubleValue()) : null;
        } else {
            this.f18014g = d;
        }
        this.f18012e = str2;
        this.f18013f = str3;
    }

    public g7(long j10, Object obj, String str, String str2) {
        com.google.android.gms.common.internal.l.e(str);
        this.f18009a = 2;
        this.f18010b = str;
        this.f18011c = j10;
        this.f18013f = str2;
        if (obj == null) {
            this.d = null;
            this.f18014g = null;
            this.f18012e = null;
            return;
        }
        if (obj instanceof Long) {
            this.d = (Long) obj;
            this.f18014g = null;
            this.f18012e = null;
        } else if (obj instanceof String) {
            this.d = null;
            this.f18014g = null;
            this.f18012e = (String) obj;
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("User attribute given of un-supported type");
            }
            this.d = null;
            this.f18014g = (Double) obj;
            this.f18012e = null;
        }
    }

    public g7(i7 i7Var) {
        this(i7Var.d, i7Var.f18058e, i7Var.f18057c, i7Var.f18056b);
    }

    public final Object s() {
        Long l10 = this.d;
        if (l10 != null) {
            return l10;
        }
        Double d = this.f18014g;
        if (d != null) {
            return d;
        }
        String str = this.f18012e;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        h7.a(this, parcel);
    }
}
