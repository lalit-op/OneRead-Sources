package g4;

import android.graphics.Color;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    static {
        new ThreadLocal();
    }

    public static int a(double d, double d10, double d11) {
        double d12 = (((-0.4986d) * d11) + (((-1.5372d) * d10) + (3.2406d * d))) / 100.0d;
        double d13 = ((0.0415d * d11) + ((1.8758d * d10) + ((-0.9689d) * d))) / 100.0d;
        double d14 = ((1.057d * d11) + (((-0.204d) * d10) + (0.0557d * d))) / 100.0d;
        double dPow = d12 > 0.0031308d ? (Math.pow(d12, 0.4166666666666667d) * 1.055d) - 0.055d : d12 * 12.92d;
        double dPow2 = d13 > 0.0031308d ? (Math.pow(d13, 0.4166666666666667d) * 1.055d) - 0.055d : d13 * 12.92d;
        double dPow3 = d14 > 0.0031308d ? (Math.pow(d14, 0.4166666666666667d) * 1.055d) - 0.055d : d14 * 12.92d;
        int iRound = (int) Math.round(dPow * 255.0d);
        int i10 = 0;
        if (iRound < 0) {
            iRound = 0;
        } else if (iRound > 255) {
            iRound = FunctionEval.FunctionID.EXTERNAL_FUNC;
        }
        int iRound2 = (int) Math.round(dPow2 * 255.0d);
        if (iRound2 < 0) {
            iRound2 = 0;
        } else if (iRound2 > 255) {
            iRound2 = FunctionEval.FunctionID.EXTERNAL_FUNC;
        }
        int iRound3 = (int) Math.round(dPow3 * 255.0d);
        if (iRound3 >= 0) {
            i10 = iRound3 > 255 ? FunctionEval.FunctionID.EXTERNAL_FUNC : iRound3;
        }
        return Color.rgb(iRound, iRound2, i10);
    }

    public static int b(int i10, int i11) {
        int iAlpha = Color.alpha(i11);
        int iAlpha2 = Color.alpha(i10);
        int i12 = 255 - (((255 - iAlpha2) * (255 - iAlpha)) / FunctionEval.FunctionID.EXTERNAL_FUNC);
        return Color.argb(i12, c(Color.red(i10), iAlpha2, Color.red(i11), iAlpha, i12), c(Color.green(i10), iAlpha2, Color.green(i11), iAlpha, i12), c(Color.blue(i10), iAlpha2, Color.blue(i11), iAlpha, i12));
    }

    public static int c(int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            return 0;
        }
        return (((255 - i11) * (i12 * i13)) + ((i10 * FunctionEval.FunctionID.EXTERNAL_FUNC) * i11)) / (i14 * FunctionEval.FunctionID.EXTERNAL_FUNC);
    }

    public static int d(int i10, int i11) {
        if (i11 < 0 || i11 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i10 & 16777215) | (i11 << 24);
    }
}
