package d3;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NumberFormat f10164a = NumberFormat.getNumberInstance();

    public static ArrayList a(double d, double d10, int i10) {
        boolean z10;
        double d11;
        double d12;
        double[] dArr;
        NumberFormat numberFormat = f10164a;
        numberFormat.setMaximumFractionDigits(5);
        ArrayList arrayList = new ArrayList();
        if (Math.abs(d - d10) < 1.0000000116860974E-7d) {
            double dB = b(d / ((double) i10));
            dArr = new double[]{dB, Math.ceil(d10 / dB) * dB, dB};
        } else {
            if (d > d10) {
                d12 = d;
                d11 = d10;
                z10 = true;
            } else {
                z10 = false;
                d11 = d;
                d12 = d10;
            }
            double dB2 = b(Math.abs(d11 - d12) / ((double) i10));
            double dFloor = Math.floor(d11 / dB2) * dB2;
            double dCeil = Math.ceil(d12 / dB2) * dB2;
            dArr = new double[3];
            if (z10) {
                dArr[0] = dCeil;
                dArr[1] = dFloor;
                dArr[2] = dB2 * (-1.0d);
            } else {
                dArr[0] = dFloor;
                dArr[1] = dCeil;
                dArr[2] = dB2;
            }
        }
        int i11 = ((int) ((dArr[1] - dArr[0]) / dArr[2])) + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            double dDoubleValue = (((double) i12) * dArr[2]) + dArr[0];
            try {
                dDoubleValue = numberFormat.parse(numberFormat.format(dDoubleValue)).doubleValue();
            } catch (ParseException unused) {
            }
            arrayList.add(Double.valueOf(dDoubleValue));
        }
        return arrayList;
    }

    public static double b(double d) {
        int iFloor = (int) Math.floor(Math.log10(d));
        double dPow = Math.pow(10.0d, -iFloor) * d;
        if (dPow > 5.0d) {
            dPow = 10.0d;
        } else if (dPow > 2.0d) {
            dPow = 5.0d;
        } else if (dPow > 1.0d) {
            dPow = 2.0d;
        }
        return Math.pow(10.0d, iFloor) * dPow;
    }
}
