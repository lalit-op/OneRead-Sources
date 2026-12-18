package la;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.google.android.exoplayer2.h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h8.b f13806f = new h8.b(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13809c;
    public final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13810e;

    public b(int i10, int i11, int i12, byte[] bArr) {
        this.f13807a = i10;
        this.f13808b = i11;
        this.f13809c = i12;
        this.d = bArr;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f13807a == bVar.f13807a && this.f13808b == bVar.f13808b && this.f13809c == bVar.f13809c && Arrays.equals(this.d, bVar.d);
    }

    public final int hashCode() {
        if (this.f13810e == 0) {
            this.f13810e = Arrays.hashCode(this.d) + ((((((527 + this.f13807a) * 31) + this.f13808b) * 31) + this.f13809c) * 31);
        }
        return this.f13810e;
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a(0), this.f13807a);
        bundle.putInt(a(1), this.f13808b);
        bundle.putInt(a(2), this.f13809c);
        bundle.putByteArray(a(3), this.d);
        return bundle;
    }

    public final String toString() {
        boolean z10 = this.d != null;
        StringBuilder sb2 = new StringBuilder(55);
        sb2.append("ColorInfo(");
        sb2.append(this.f13807a);
        sb2.append(", ");
        sb2.append(this.f13808b);
        sb2.append(", ");
        sb2.append(this.f13809c);
        sb2.append(", ");
        sb2.append(z10);
        sb2.append(")");
        return sb2.toString();
    }
}
