package u3;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f16438b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f16439c = {"standard", "accelerate", "decelerate", "linear"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16440a = "identity";

    public static class a extends c {
        public final double d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final double f16441e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final double f16442f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final double f16443g;

        public a(String str) {
            this.f16440a = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.d = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i10 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i10);
            this.f16441e = Double.parseDouble(str.substring(i10, iIndexOf3).trim());
            int i11 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i11);
            this.f16442f = Double.parseDouble(str.substring(i11, iIndexOf4).trim());
            int i12 = iIndexOf4 + 1;
            this.f16443g = Double.parseDouble(str.substring(i12, str.indexOf(41, i12)).trim());
        }

        @Override // u3.c
        public final double a(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double d10 = 0.5d;
            double d11 = 0.5d;
            while (d10 > 0.01d) {
                d10 *= 0.5d;
                d11 = d(d11) < d ? d11 + d10 : d11 - d10;
            }
            double d12 = d11 - d10;
            double d13 = d(d12);
            double d14 = d11 + d10;
            double d15 = d(d14);
            double dE = e(d12);
            return (((d - d13) * (e(d14) - dE)) / (d15 - d13)) + dE;
        }

        @Override // u3.c
        public final double b(double d) {
            double d10 = 0.5d;
            double d11 = 0.5d;
            while (d10 > 1.0E-4d) {
                d10 *= 0.5d;
                d11 = d(d11) < d ? d11 + d10 : d11 - d10;
            }
            double d12 = d11 - d10;
            double d13 = d11 + d10;
            return (e(d13) - e(d12)) / (d(d13) - d(d12));
        }

        public final double d(double d) {
            double d10 = 1.0d - d;
            double d11 = 3.0d * d10;
            double d12 = d * d * d;
            return androidx.appcompat.widget.wps.fc.codec.a.c(this.f16442f, d11 * d * d, this.d * d10 * d11 * d, d12);
        }

        public final double e(double d) {
            double d10 = 1.0d - d;
            double d11 = 3.0d * d10;
            double d12 = d * d * d;
            return androidx.appcompat.widget.wps.fc.codec.a.c(this.f16443g, d11 * d * d, this.f16441e * d10 * d11 * d, d12);
        }
    }

    public static c c(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new a(str);
        }
        switch (str) {
            case "accelerate":
                return new a("cubic(0.4, 0.05, 0.8, 0.7)");
            case "decelerate":
                return new a("cubic(0.0, 0.0, 0.2, 0.95)");
            case "linear":
                return new a("cubic(1, 1, 0, 0)");
            case "standard":
                return new a("cubic(0.4, 0.0, 0.2, 1)");
            default:
                Log.e("ConstraintSet", "transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f16439c));
                return f16438b;
        }
    }

    public double a(double d) {
        return d;
    }

    public double b(double d) {
        return 1.0d;
    }

    public final String toString() {
        return this.f16440a;
    }
}
