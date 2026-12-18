package la;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class p implements com.google.android.exoplayer2.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13902c;
    public final float d;

    public p(int i10, int i11, int i12, float f10) {
        this.f13900a = i10;
        this.f13901b = i11;
        this.f13902c = i12;
        this.d = f10;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f13900a == pVar.f13900a && this.f13901b == pVar.f13901b && this.f13902c == pVar.f13902c && this.d == pVar.d;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.d) + ((((((217 + this.f13900a) * 31) + this.f13901b) * 31) + this.f13902c) * 31);
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a(0), this.f13900a);
        bundle.putInt(a(1), this.f13901b);
        bundle.putInt(a(2), this.f13902c);
        bundle.putFloat(a(3), this.d);
        return bundle;
    }
}
