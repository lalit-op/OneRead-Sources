package androidx.appcompat.widget.wps.java.awt.geom;

/* JADX INFO: loaded from: classes.dex */
public abstract class r implements androidx.appcompat.widget.wps.java.awt.b, Cloneable {
    public static int a(double[] dArr, double[] dArr2) {
        double d = dArr[2];
        double d10 = dArr[1];
        double d11 = dArr[0];
        if (d != 0.0d) {
            double d12 = (d10 * d10) - ((4.0d * d) * d11);
            if (d12 < 0.0d) {
                return 0;
            }
            double dSqrt = Math.sqrt(d12);
            if (d10 < 0.0d) {
                dSqrt = -dSqrt;
            }
            double d13 = (d10 + dSqrt) / (-2.0d);
            dArr2[0] = d13 / d;
            if (d13 != 0.0d) {
                dArr2[1] = d11 / d13;
                return 2;
            }
        } else {
            if (d10 == 0.0d) {
                return -1;
            }
            dArr2[0] = (-d11) / d10;
        }
        return 1;
    }
}
