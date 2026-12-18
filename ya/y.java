package ya;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f19239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f19240c;
    public final double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19241e;

    public y(String str, double d, double d10, double d11, int i10) {
        this.f19238a = str;
        this.f19240c = d;
        this.f19239b = d10;
        this.d = d11;
        this.f19241e = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return com.google.android.gms.common.internal.k.a(this.f19238a, yVar.f19238a) && this.f19239b == yVar.f19239b && this.f19240c == yVar.f19240c && this.f19241e == yVar.f19241e && Double.compare(this.d, yVar.d) == 0;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19238a, Double.valueOf(this.f19239b), Double.valueOf(this.f19240c), Double.valueOf(this.d), Integer.valueOf(this.f19241e)});
    }

    public final String toString() {
        com.google.android.gms.common.internal.k.a aVar = new com.google.android.gms.common.internal.k.a(this);
        aVar.a(this.f19238a, "name");
        aVar.a(Double.valueOf(this.f19240c), "minBound");
        aVar.a(Double.valueOf(this.f19239b), "maxBound");
        aVar.a(Double.valueOf(this.d), "percent");
        aVar.a(Integer.valueOf(this.f19241e), "count");
        return aVar.toString();
    }
}
