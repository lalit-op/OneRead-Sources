package l1;

import a.i;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import w1.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Matrix f13706a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RectF f13707b = new RectF();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Path f13708c = new Path();

    public static double a(double d, double d10) {
        double dAcos = (Math.acos(d / Math.sqrt((d10 * d10) + (d * d))) * 180.0d) / 3.141592653589793d;
        return d10 < 0.0d ? 360.0d - dAcos : dAcos;
    }

    public static Path b(e eVar, Rect rect) {
        int iRound;
        int iRound2;
        int iE;
        int iE2;
        int i10;
        Path path = f13708c;
        path.reset();
        int i11 = eVar.f17411k;
        Matrix matrix = f13706a;
        switch (i11) {
            case 240:
                path.addOval(new RectF(28.0f, 22.0f, 688.0f, 238.0f), Path.Direction.CCW);
                path.moveTo(0.0f, 130.0f);
                path.arcTo(new RectF(0.0f, 0.0f, 716.0f, 260.0f), 180.0f, 180.0f);
                path.arcTo(new RectF(258.0f, 444.0f, 458.0f, 536.0f), 30.0f, 150.0f);
                path.close();
                matrix.reset();
                matrix.postScale(rect.width() / 716.0f, rect.height() / 536.0f);
                path.transform(matrix);
                path.offset(rect.left, rect.top);
                return path;
            case 241:
                path.moveTo(5131482.0f, 1736961.0f);
                path.lineTo(6143269.0f, 1432030.0f);
                path.lineTo(6515568.0f, 2076873.0f);
                path.lineTo(5745593.0f, 2800638.0f);
                path.cubicTo(5857203.0f, 3212114.0f, 5857203.0f, 3645892.0f, 5745592.0f, 4057368.0f);
                path.lineTo(6515568.0f, 4781127.0f);
                path.lineTo(6143269.0f, 5425970.0f);
                path.lineTo(5131482.0f, 5121039.0f);
                path.cubicTo(4830937.0f, 5423437.0f, 4455271.0f, 5640328.0f, 4043114.0f, 5749407.0f);
                path.lineTo(3801303.0f, 6778110.0f);
                path.lineTo(3056697.0f, 6778110.0f);
                path.lineTo(2814884.0f, 5749410.0f);
                path.cubicTo(2402727.0f, 5640330.0f, 2027062.0f, 5423438.0f, 1726518.0f, 5121040.0f);
                path.lineTo(714731.0f, 5425970.0f);
                path.lineTo(342432.0f, 4781127.0f);
                path.lineTo(1112407.0f, 4057362.0f);
                path.cubicTo(1000796.0f, 3645886.0f, 1000796.0f, 3212108.0f, 1112407.0f, 2800632.0f);
                path.lineTo(342432.0f, 2076873.0f);
                path.lineTo(714731.0f, 1432030.0f);
                path.lineTo(1726518.0f, 1736961.0f);
                path.cubicTo(2027063.0f, 1434563.0f, 2402729.0f, 1217673.0f, 2814886.0f, 1108594.0f);
                path.lineTo(3056697.0f, 79890.0f);
                path.lineTo(3801303.0f, 79890.0f);
                path.lineTo(4043116.0f, 1108590.0f);
                path.cubicTo(4455273.0f, 1217671.0f, 4830938.0f, 1434562.0f, 5131482.0f, 1736961.0f);
                path.close();
                matrix.reset();
                matrix.postScale(rect.width() / 6858000.0f, rect.height() / 6858000.0f);
                path.transform(matrix);
                path.offset(rect.left, rect.top);
                return path;
            case 242:
                path.moveTo(4056564.0f, 911200.0f);
                path.lineTo(4501105.0f, 538168.0f);
                path.lineTo(4856239.0f, 836163.0f);
                path.lineTo(4566066.0f, 1338725.0f);
                path.cubicTo(4772395.0f, 1570831.0f, 4929267.0f, 1842544.0f, 5027111.0f, 2137283.0f);
                path.lineTo(5607429.0f, 2137269.0f);
                path.lineTo(5687931.0f, 2593823.0f);
                path.lineTo(5142605.0f, 2792288.0f);
                path.cubicTo(5151467.0f, 3102716.0f, 5096985.0f, 3411694.0f, 4982485.0f, 3700369.0f);
                path.lineTo(5427044.0f, 4073378.0f);
                path.lineTo(5195245.0f, 4474864.0f);
                path.lineTo(4649930.0f, 4276370.0f);
                path.cubicTo(4457179.0f, 4519870.0f, 4216835.0f, 4721542.0f, 3943563.0f, 4869081.0f);
                path.lineTo(4044350.0f, 5440580.0f);
                path.lineTo(3608711.0f, 5599139.0f);
                path.lineTo(3318566.0f, 5096561.0f);
                path.cubicTo(3014392.0f, 5159194.0f, 2700646.0f, 5159194.0f, 2396472.0f, 5096561.0f);
                path.lineTo(2106329.0f, 5599139.0f);
                path.lineTo(1670690.0f, 5440580.0f);
                path.lineTo(1771476.0f, 4869081.0f);
                path.cubicTo(1498205.0f, 4721541.0f, 1257861.0f, 4519869.0f, 1065110.0f, 4276369.0f);
                path.lineTo(519795.0f, 4474864.0f);
                path.lineTo(287996.0f, 4073378.0f);
                path.lineTo(732555.0f, 3700369.0f);
                path.cubicTo(618055.0f, 3411694.0f, 563574.0f, 3102715.0f, 572436.0f, 2792288.0f);
                path.lineTo(27109.0f, 2593823.0f);
                path.lineTo(107611.0f, 2137269.0f);
                path.lineTo(687928.0f, 2137283.0f);
                path.cubicTo(785773.0f, 1842544.0f, 942647.0f, 1570832.0f, 1148976.0f, 1338726.0f);
                path.lineTo(858801.0f, 836163.0f);
                path.lineTo(1213935.0f, 538168.0f);
                path.lineTo(1658476.0f, 911200.0f);
                path.cubicTo(1922884.0f, 748311.0f, 2217710.0f, 641003.0f, 2524962.0f, 595826.0f);
                path.lineTo(2625719.0f, 24319.0f);
                path.lineTo(3089321.0f, 24319.0f);
                path.lineTo(3190077.0f, 595823.0f);
                path.cubicTo(3497329.0f, 641001.0f, 3792154.0f, 748309.0f, 4056562.0f, 911199.0f);
                path.cubicTo(4056563.0f, 911199.0f, 4056563.0f, 911200.0f, 4056564.0f, 911200.0f);
                path.close();
                matrix.reset();
                matrix.postScale(rect.width() / 5715040.0f, rect.height() / 5715040.0f);
                path.transform(matrix);
                path.offset(rect.left, rect.top);
                return path;
            case 243:
                eVar.f17402f = true;
                Float[] fArr = eVar.f17412l;
                if (fArr == null || fArr.length != 5) {
                    float f10 = 100 * 0.125f;
                    iRound = Math.round(f10);
                    iRound2 = Math.round(f10);
                    iE = 20;
                    iE2 = 340;
                    i10 = -180;
                } else {
                    float f11 = 100;
                    iRound = i.e(fArr[0], f11);
                    iE = i.e(fArr[1], 1.6666666f);
                    iE2 = i.e(fArr[2], 1.6666666f);
                    i10 = -i.e(fArr[3], 1.6666666f);
                    iRound2 = i.e(fArr[4], f11);
                }
                int i12 = 50 - iRound2;
                double d = i12;
                double d10 = (((double) iE2) * 3.141592653589793d) / 180.0d;
                double dSin = Math.sin(d10) * d;
                double dCos = Math.cos(d10) * d;
                double d11 = (((double) (iE + iE2)) * 3.141592653589793d) / 180.0d;
                double dTan = Math.tan(d11);
                double d12 = dSin - (dTan * dCos);
                double dSqrt = Math.sqrt(Math.pow(iRound2, 2.0d) / (Math.pow(dTan, 2.0d) + 1.0d));
                int i13 = iRound / 2;
                double dSqrt2 = Math.sqrt(Math.pow(i13, 2.0d) / (Math.pow(dTan, 2.0d) + 1.0d));
                if (iE2 > 90 && iE2 < 270) {
                    dSqrt = -dSqrt;
                    dSqrt2 = -dSqrt2;
                }
                double d13 = dCos + dSqrt2;
                double d14 = dSqrt;
                double dA = a(d13, (dTan * d13) + d12);
                double d15 = dCos - dSqrt2;
                double dA2 = a(d15, (dTan * d15) + d12);
                RectF rectF = f13707b;
                float f12 = (iRound2 - i13) - 50;
                float f13 = i12 + i13;
                rectF.set(f12, f12, f13, f13);
                double d16 = i10;
                path.arcTo(rectF, i10, ((float) ((dA - d16) + 360.0d)) % 360.0f);
                double d17 = dCos + d14;
                path.lineTo((float) d17, (float) ((d17 * dTan) + d12));
                path.lineTo((float) (Math.cos(d11) * d), (float) (Math.sin(d11) * d));
                double d18 = dCos - d14;
                path.lineTo((float) d18, (float) ((dTan * d18) + d12));
                float f14 = (iRound2 + i13) - 50;
                float f15 = i12 - i13;
                rectF.set(f14, f14, f15, f15);
                path.arcTo(rectF, (float) dA2, ((float) ((d16 - dA2) - 360.0d)) % 360.0f);
                path.close();
                Matrix matrix2 = new Matrix();
                matrix2.postScale(rect.width() / 100.0f, rect.height() / 100.0f);
                path.transform(matrix2);
                path.offset(rect.centerX(), rect.centerY());
                return path;
            case 244:
            default:
                return null;
            case 245:
                path.moveTo(rect.right, rect.bottom);
                path.lineTo(rect.left, rect.bottom);
                int i14 = rect.left;
                path.arcTo(new RectF(i14, rect.top, (rect.width() * 2) + i14, (rect.height() * 2) + rect.top), 180.0f, 90.0f);
                path.close();
                return path;
            case 246:
                path.moveTo(0.0f, 3600000.0f);
                path.cubicTo(400000.0f, 2000000.0f, 1300000.0f, 950000.0f, 2700000.0f, 450000.0f);
                path.lineTo(2649297.0f, 0.0f);
                path.lineTo(3600000.0f, 720000.0f);
                path.lineTo(2852109.0f, 1800000.0f);
                path.lineTo(2801406.0f, 1350000.0f);
                path.cubicTo(1533802.0f, 1550000.0f, 600000.0f, 2300000.0f, 0.0f, 3600000.0f);
                path.close();
                matrix.reset();
                matrix.postScale(rect.width() / 3600000.0f, rect.height() / 3600000.0f);
                path.transform(matrix);
                path.offset(rect.left, rect.top);
                return path;
        }
    }
}
