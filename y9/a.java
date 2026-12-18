package y9;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements com.google.android.exoplayer2.h {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f19047r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final h8.b f19048s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f19049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f19050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f19051c;
    public final Bitmap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f19052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f19054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f19055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f19056i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f19057j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f19058k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f19059l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f19060m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f19061n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f19062o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f19063p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f19064q;

    /* JADX INFO: renamed from: y9.a$a, reason: collision with other inner class name */
    public static final class C0223a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CharSequence f19065a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Bitmap f19066b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Layout.Alignment f19067c = null;
        public Layout.Alignment d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f19068e = -3.4028235E38f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f19069f = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f19070g = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f19071h = -3.4028235E38f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f19072i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f19073j = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f19074k = -3.4028235E38f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f19075l = -3.4028235E38f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f19076m = -3.4028235E38f;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f19077n = false;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f19078o = -16777216;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f19079p = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public float f19080q;

        public final a a() {
            return new a(this.f19065a, this.f19067c, this.d, this.f19066b, this.f19068e, this.f19069f, this.f19070g, this.f19071h, this.f19072i, this.f19073j, this.f19074k, this.f19075l, this.f19076m, this.f19077n, this.f19078o, this.f19079p, this.f19080q);
        }
    }

    static {
        C0223a c0223a = new C0223a();
        c0223a.f19065a = "";
        f19047r = c0223a.a();
        f19048s = new h8.b(11);
    }

    public a(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f10, int i10, int i11, float f11, int i12, int i13, float f12, float f13, float f14, boolean z10, int i14, int i15, float f15) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            ka.a.c(bitmap == null);
        }
        this.f19049a = charSequence instanceof Spanned ? SpannedString.valueOf(charSequence) : charSequence != null ? charSequence.toString() : null;
        this.f19050b = alignment;
        this.f19051c = alignment2;
        this.d = bitmap;
        this.f19052e = f10;
        this.f19053f = i10;
        this.f19054g = i11;
        this.f19055h = f11;
        this.f19056i = i12;
        this.f19057j = f13;
        this.f19058k = f14;
        this.f19059l = z10;
        this.f19060m = i14;
        this.f19061n = i13;
        this.f19062o = f12;
        this.f19063p = i15;
        this.f19064q = f15;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (TextUtils.equals(this.f19049a, aVar.f19049a) && this.f19050b == aVar.f19050b && this.f19051c == aVar.f19051c) {
            Bitmap bitmap = aVar.d;
            Bitmap bitmap2 = this.d;
            if (bitmap2 != null ? !(bitmap == null || !bitmap2.sameAs(bitmap)) : bitmap == null) {
                if (this.f19052e == aVar.f19052e && this.f19053f == aVar.f19053f && this.f19054g == aVar.f19054g && this.f19055h == aVar.f19055h && this.f19056i == aVar.f19056i && this.f19057j == aVar.f19057j && this.f19058k == aVar.f19058k && this.f19059l == aVar.f19059l && this.f19060m == aVar.f19060m && this.f19061n == aVar.f19061n && this.f19062o == aVar.f19062o && this.f19063p == aVar.f19063p && this.f19064q == aVar.f19064q) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19049a, this.f19050b, this.f19051c, this.d, Float.valueOf(this.f19052e), Integer.valueOf(this.f19053f), Integer.valueOf(this.f19054g), Float.valueOf(this.f19055h), Integer.valueOf(this.f19056i), Float.valueOf(this.f19057j), Float.valueOf(this.f19058k), Boolean.valueOf(this.f19059l), Integer.valueOf(this.f19060m), Integer.valueOf(this.f19061n), Float.valueOf(this.f19062o), Integer.valueOf(this.f19063p), Float.valueOf(this.f19064q)});
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence(a(0), this.f19049a);
        bundle.putSerializable(a(1), this.f19050b);
        bundle.putSerializable(a(2), this.f19051c);
        bundle.putParcelable(a(3), this.d);
        bundle.putFloat(a(4), this.f19052e);
        bundle.putInt(a(5), this.f19053f);
        bundle.putInt(a(6), this.f19054g);
        bundle.putFloat(a(7), this.f19055h);
        bundle.putInt(a(8), this.f19056i);
        bundle.putInt(a(9), this.f19061n);
        bundle.putFloat(a(10), this.f19062o);
        bundle.putFloat(a(11), this.f19057j);
        bundle.putFloat(a(12), this.f19058k);
        bundle.putBoolean(a(14), this.f19059l);
        bundle.putInt(a(13), this.f19060m);
        bundle.putInt(a(15), this.f19063p);
        bundle.putFloat(a(16), this.f19064q);
        return bundle;
    }
}
