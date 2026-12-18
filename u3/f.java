package u3;

import a.i;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f16449a = new float[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f16450b = new double[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double[] f16451c;
    public int d;

    public final void a(double d, float f10) {
        int length = this.f16449a.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.f16450b, d);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f16450b = Arrays.copyOf(this.f16450b, length);
        this.f16449a = Arrays.copyOf(this.f16449a, length);
        this.f16451c = new double[length];
        double[] dArr = this.f16450b;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.f16450b[iBinarySearch] = d;
        this.f16449a[iBinarySearch] = f10;
    }

    public final double b(double d) {
        if (d <= 0.0d) {
            d = 1.0E-5d;
        } else if (d >= 1.0d) {
            d = 0.999999d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f16450b, d);
        if (iBinarySearch > 0 || iBinarySearch == 0) {
            return 0.0d;
        }
        int i10 = (-iBinarySearch) - 1;
        float[] fArr = this.f16449a;
        float f10 = fArr[i10];
        int i11 = i10 - 1;
        float f11 = fArr[i11];
        double d10 = f10 - f11;
        double[] dArr = this.f16450b;
        double d11 = dArr[i10];
        double d12 = dArr[i11];
        double d13 = d10 / (d11 - d12);
        return (((double) f11) - (d13 * d12)) + (d * d13);
    }

    public final double c(double d) {
        double d10;
        if (d < 0.0d) {
            d10 = 0.0d;
        } else {
            d10 = d > 1.0d ? 1.0d : d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f16450b, d10);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return 0.0d;
        }
        int i10 = (-iBinarySearch) - 1;
        float[] fArr = this.f16449a;
        float f10 = fArr[i10];
        int i11 = i10 - 1;
        float f11 = fArr[i11];
        double d11 = f10 - f11;
        double[] dArr = this.f16450b;
        double d12 = dArr[i10];
        double d13 = dArr[i11];
        double d14 = d11 / (d12 - d13);
        return i.a(d10, d13, ((double) f11) - (d14 * d13), this.f16451c[i11]) + ((((d10 * d10) - (d13 * d13)) * d14) / 2.0d);
    }

    public final double d(double d) {
        double dAbs;
        int i10 = this.d;
        double dC = c(d);
        switch (i10) {
            case 1:
                return Math.signum(0.5d - (dC % 1.0d));
            case 2:
                dAbs = Math.abs((((dC * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((dC * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                dAbs = ((dC * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(dC * 6.283185307179586d);
            case 6:
                double dAbs2 = 1.0d - Math.abs(((dC * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                break;
            default:
                return Math.sin(dC * 6.283185307179586d);
        }
        return 1.0d - dAbs;
    }

    public final String toString() {
        return "pos =" + Arrays.toString(this.f16450b) + " period=" + Arrays.toString(this.f16449a);
    }
}
