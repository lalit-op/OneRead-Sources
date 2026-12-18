package androidx.appcompat.widget.wps.ss.util.format;

import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;

/* JADX INFO: loaded from: classes.dex */
public class FractionalFormat extends Format {
    private short mode;
    private int units;
    private short ONE_DIGIT = 1;
    private short TWO_DIGIT = 2;
    private short THREE_DIGIT = 3;
    private short UNITS = 4;

    public FractionalFormat(String str) {
        int i10;
        short s10;
        this.units = 1;
        this.mode = (short) -1;
        if ("# ?/?".equals(str)) {
            s10 = this.ONE_DIGIT;
        } else if ("# ??/??".equals(str)) {
            s10 = this.TWO_DIGIT;
        } else {
            if (!"# ???/???".equals(str)) {
                if ("# ?/2".equals(str)) {
                    this.mode = this.UNITS;
                    this.units = 2;
                    return;
                }
                if ("# ?/4".equals(str)) {
                    this.mode = this.UNITS;
                    this.units = 4;
                    return;
                }
                if ("# ?/8".equals(str)) {
                    this.mode = this.UNITS;
                    i10 = 8;
                } else if ("# ??/16".equals(str)) {
                    this.mode = this.UNITS;
                    i10 = 16;
                } else if ("# ?/10".equals(str)) {
                    this.mode = this.UNITS;
                    i10 = 10;
                } else {
                    if (!"# ??/100".equals(str)) {
                        return;
                    }
                    this.mode = this.UNITS;
                    i10 = 100;
                }
                this.units = i10;
                return;
            }
            s10 = this.THREE_DIGIT;
        }
        this.mode = s10;
    }

    public static String a(double d, int i10) {
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15 = (long) d;
        byte b10 = d < 0.0d ? (byte) -1 : (byte) 1;
        double dAbs = Math.abs(d) - j15;
        long j16 = 0;
        if (dAbs > 1.0E-5d) {
            double d10 = dAbs;
            double d11 = 1.0E-5d;
            j11 = 0;
            long j17 = 0;
            long j18 = 1;
            while (true) {
                double d12 = 1.0d / d10;
                long j19 = (long) (d12 + d11);
                double d13 = d12 - j19;
                if (j11 > j16) {
                    j18 = (j19 * j18) + j17;
                }
                long j20 = j18;
                double d14 = j20;
                j12 = (long) ((d14 / dAbs) + 0.5d);
                j10 = j15;
                double dAbs2 = Math.abs((d14 / j12) - dAbs);
                long j21 = i10;
                if (j12 > j21) {
                    if (j11 <= j16) {
                        if (Math.abs((1 / j21) - dAbs) <= dAbs) {
                            j12 = j21;
                            j11 = 1;
                            break;
                        }
                        j11 = 0;
                        j12 = 1;
                        break;
                    }
                    double d15 = j11;
                    long j22 = (long) ((d15 / dAbs) + 0.5d);
                    Math.abs((d15 / j22) - dAbs);
                    j12 = j22;
                    break;
                }
                if (dAbs2 <= 1.0E-5d || d13 < d11) {
                    j11 = j20;
                    break;
                }
                d11 = 1.0E-5d / dAbs2;
                j15 = j10;
                j18 = j20;
                d10 = d13;
                j16 = 0;
                j17 = j11;
                j11 = j18;
            }
        } else {
            j10 = j15;
            j11 = 1;
            j12 = 0;
        }
        if (j11 == j12) {
            j14 = j10 + 1;
            j13 = 0;
            j11 = 0;
            j12 = 0;
        } else {
            j13 = 0;
            if (j12 == 0) {
                j11 = 0;
            }
            j14 = j10;
        }
        if (b10 < 0) {
            if (j14 == j13) {
                j11 = -j11;
            } else {
                j14 = -j14;
            }
        }
        String strConcat = j14 != j13 ? "".concat(String.valueOf(j14)) : "";
        if (j11 == j13 || j12 == j13) {
            return strConcat;
        }
        return strConcat.concat(" " + j11 + PackagingURIHelper.FORWARD_SLASH_STRING + j12);
    }

    @Override // java.text.Format
    public Object clone() {
        return null;
    }

    public final String format(double d) {
        int i10;
        short s10 = this.mode;
        if (s10 == this.ONE_DIGIT) {
            i10 = 9;
        } else if (s10 == this.TWO_DIGIT) {
            i10 = 99;
        } else {
            if (s10 != this.THREE_DIGIT) {
                if (s10 != this.UNITS) {
                    throw new RuntimeException("Unexpected Case");
                }
                int i11 = this.units;
                long j10 = (long) d;
                long jRound = Math.round((d - j10) * ((double) i11));
                String strConcat = j10 != 0 ? "".concat(String.valueOf(j10)) : "";
                if (jRound == 0) {
                    return strConcat;
                }
                return strConcat.concat(" " + jRound + PackagingURIHelper.FORWARD_SLASH_STRING + i11);
            }
            i10 = 999;
        }
        return a(d, i10);
    }

    @Override // java.text.Format
    public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        if (!(obj instanceof Number)) {
            throw new IllegalArgumentException("Can only handle Numbers");
        }
        stringBuffer.append(format(((Number) obj).doubleValue()));
        return stringBuffer;
    }

    @Override // java.text.Format
    public Object parseObject(String str) {
        return null;
    }

    @Override // java.text.Format
    public Object parseObject(String str, ParsePosition parsePosition) {
        return null;
    }
}
