package v9;

import a5.b;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.exoplayer2.h;
import java.util.ArrayList;
import java.util.Arrays;
import ka.z;
import n4.m;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f17094g = new a(new C0211a[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0211a f17095h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f17096i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f17097a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17099c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0211a[] f17101f;

    /* JADX INFO: renamed from: v9.a$a, reason: collision with other inner class name */
    public static final class C0211a implements h {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final m f17102h = new m(15);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f17103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f17104b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri[] f17105c;
        public final int[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long[] f17106e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f17107f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f17108g;

        public C0211a(long j10, int i10, int[] iArr, Uri[] uriArr, long[] jArr, long j11, boolean z10) {
            ka.a.c(iArr.length == uriArr.length);
            this.f17103a = j10;
            this.f17104b = i10;
            this.d = iArr;
            this.f17105c = uriArr;
            this.f17106e = jArr;
            this.f17107f = j11;
            this.f17108g = z10;
        }

        public static String b(int i10) {
            return Integer.toString(i10, 36);
        }

        public final int a(int i10) {
            int i11;
            int i12 = i10 + 1;
            while (true) {
                int[] iArr = this.d;
                if (i12 >= iArr.length || this.f17108g || (i11 = iArr[i12]) == 0 || i11 == 1) {
                    break;
                }
                i12++;
            }
            return i12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0211a.class != obj.getClass()) {
                return false;
            }
            C0211a c0211a = (C0211a) obj;
            return this.f17103a == c0211a.f17103a && this.f17104b == c0211a.f17104b && Arrays.equals(this.f17105c, c0211a.f17105c) && Arrays.equals(this.d, c0211a.d) && Arrays.equals(this.f17106e, c0211a.f17106e) && this.f17107f == c0211a.f17107f && this.f17108g == c0211a.f17108g;
        }

        public final int hashCode() {
            int i10 = this.f17104b * 31;
            long j10 = this.f17103a;
            int iHashCode = (Arrays.hashCode(this.f17106e) + ((Arrays.hashCode(this.d) + ((((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + Arrays.hashCode(this.f17105c)) * 31)) * 31)) * 31;
            long j11 = this.f17107f;
            return ((iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f17108g ? 1 : 0);
        }

        @Override // com.google.android.exoplayer2.h
        public final Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(b(0), this.f17103a);
            bundle.putInt(b(1), this.f17104b);
            bundle.putParcelableArrayList(b(2), new ArrayList<>(Arrays.asList(this.f17105c)));
            bundle.putIntArray(b(3), this.d);
            bundle.putLongArray(b(4), this.f17106e);
            bundle.putLong(b(5), this.f17107f);
            bundle.putBoolean(b(6), this.f17108g);
            return bundle;
        }
    }

    static {
        int iMax = Math.max(0, 0);
        int[] iArrCopyOf = Arrays.copyOf(new int[0], iMax);
        Arrays.fill(iArrCopyOf, 0, iMax, 0);
        int iMax2 = Math.max(0, 0);
        long[] jArrCopyOf = Arrays.copyOf(new long[0], iMax2);
        Arrays.fill(jArrCopyOf, 0, iMax2, -9223372036854775807L);
        f17095h = new C0211a(0L, 0, iArrCopyOf, (Uri[]) Arrays.copyOf(new Uri[0], 0), jArrCopyOf, 0L, false);
        f17096i = new b(15);
    }

    public a(C0211a[] c0211aArr, long j10, long j11, int i10) {
        this.f17099c = j10;
        this.d = j11;
        this.f17098b = c0211aArr.length + i10;
        this.f17101f = c0211aArr;
        this.f17100e = i10;
    }

    public static String b(int i10) {
        return Integer.toString(i10, 36);
    }

    public final C0211a a(int i10) {
        int i11 = this.f17100e;
        return i10 < i11 ? f17095h : this.f17101f[i10 - i11];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return z.a(this.f17097a, aVar.f17097a) && this.f17098b == aVar.f17098b && this.f17099c == aVar.f17099c && this.d == aVar.d && this.f17100e == aVar.f17100e && Arrays.equals(this.f17101f, aVar.f17101f);
    }

    public final int hashCode() {
        int i10 = this.f17098b * 31;
        Object obj = this.f17097a;
        return ((((((((i10 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f17099c)) * 31) + ((int) this.d)) * 31) + this.f17100e) * 31) + Arrays.hashCode(this.f17101f);
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (C0211a c0211a : this.f17101f) {
            arrayList.add(c0211a.toBundle());
        }
        bundle.putParcelableArrayList(b(1), arrayList);
        bundle.putLong(b(2), this.f17099c);
        bundle.putLong(b(3), this.d);
        bundle.putInt(b(4), this.f17100e);
        return bundle;
    }

    public final String toString() {
        char c4;
        StringBuilder sb2 = new StringBuilder("AdPlaybackState(adsId=");
        sb2.append(this.f17097a);
        sb2.append(", adResumePositionUs=");
        sb2.append(this.f17099c);
        sb2.append(", adGroups=[");
        int i10 = 0;
        while (true) {
            C0211a[] c0211aArr = this.f17101f;
            if (i10 >= c0211aArr.length) {
                sb2.append("])");
                return sb2.toString();
            }
            sb2.append("adGroup(timeUs=");
            sb2.append(c0211aArr[i10].f17103a);
            sb2.append(", ads=[");
            for (int i11 = 0; i11 < c0211aArr[i10].d.length; i11++) {
                sb2.append("ad(state=");
                int i12 = c0211aArr[i10].d[i11];
                if (i12 == 0) {
                    c4 = '_';
                } else if (i12 == 1) {
                    c4 = 'R';
                } else if (i12 == 2) {
                    c4 = 'S';
                } else if (i12 != 3) {
                    c4 = i12 != 4 ? '?' : '!';
                } else {
                    c4 = 'P';
                }
                sb2.append(c4);
                sb2.append(", durationUs=");
                sb2.append(c0211aArr[i10].f17106e[i11]);
                sb2.append(')');
                if (i11 < c0211aArr[i10].d.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i10 < c0211aArr.length - 1) {
                sb2.append(", ");
            }
            i10++;
        }
    }
}
